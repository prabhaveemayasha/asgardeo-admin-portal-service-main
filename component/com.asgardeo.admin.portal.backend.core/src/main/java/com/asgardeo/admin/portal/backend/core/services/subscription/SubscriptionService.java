/*
 * Copyright (c) 2022-2023, WSO2 LLC. (http://www.wso2.com). All Rights Reserved.
 *
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.core.services.subscription;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.asgardeo.admin.portal.backend.core.constants.ApiConstants;
import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;
import com.asgardeo.admin.portal.backend.core.model.grpc.TierDetails;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetSubscriptionRequest;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetSubscriptionResponse;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetTierDetailRequest;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetTierDetailResponse;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetTiersRequest;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetTiersResponse;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.Subscription;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionMetadata;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionServiceGrpc;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.Tier;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.UpdateSubscriptionRequest;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.UpdateSubscriptionResponse;
import io.grpc.Grpc;
import io.grpc.ManagedChannel;
import io.grpc.Metadata;
import io.grpc.StatusRuntimeException;
import io.grpc.TlsChannelCredentials;
import io.grpc.stub.MetadataUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

import javax.net.ssl.KeyManager;
import javax.net.ssl.TrustManager;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_INVALID_TIER_REQUEST_FOR_SUPER_TENANT;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_GETTING_SUBSCRIPTION;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.CORRELATION_ID_KEY;
import static io.grpc.Metadata.ASCII_STRING_MARSHALLER;

/**
 * Service class for subscription service.
 */
@Service
public class SubscriptionService {

    private static final Logger log = LogManager.getLogger(SubscriptionService.class);

    protected KeyManager[] keyManagers;
    protected TrustManager[] trustManagers;

    @Value("${subscription.service.url:#{null}}")
    protected String subscriptionServiceUrl;

    @Autowired(required = false)
    @Qualifier("KeyManagersForRPCChannels")
    public void setKeyManagersForRPCChannels(KeyManager[] keyManagers) {

        this.keyManagers = keyManagers;
    }

    @Autowired(required = false)
    @Qualifier("TrustManagersForRPCChannels")
    public void setTrustManagersForRPCChannels(TrustManager[] trustManagers) {

        this.trustManagers = trustManagers;
    }

    /**
     * Get tier details for the given tenant.
     *
     * @param tenantDomain Tenant domain.
     * @return Tier details
     * @throws AdminPortalServerException If an error occurred while retrieving tier details.
     */
    public TierDetails getSubscriptionTierInfo(String tenantDomain) throws AdminPortalServerException {

        Tier tier = getTierDetails(tenantDomain);
        TierDetails tierDetails = new TierDetails();
        tierDetails.setUuid(tier.getUuid());
        tierDetails.setName(tier.getName());
        return tierDetails;
    }

    public SubscriptionDetails getSubscriptionTierMetaDataInfo(String tenantDomain) throws AdminPortalServerException {

        Tier tier = getTierDetails(tenantDomain);
        String mauQutoa = tier.getSubscriptionMetadata(0).getAttributeValue();
        String spCount = tier.getSubscriptionMetadata(1).getAttributeValue();
        String idpCount = tier.getSubscriptionMetadata(2).getAttributeValue();
        String subOrgCount = tier.getSubscriptionMetadata(3).getAttributeValue();
        String supportLevel = tier.getSubscriptionMetadata(5).getAttributeValue();
        String useCase = tier.getSubscriptionMetadata(4).getAttributeValue();
        return new SubscriptionDetails(mauQutoa, spCount, idpCount, subOrgCount, supportLevel, useCase);
    }

    public GetTiersResponse getTiers() {

        ManagedChannel channel = initRPCChannel();
        SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub = generateSubscriptionServiceBlockingStub(channel);
        GetTiersRequest request = GetTiersRequest.newBuilder().setIsDefault(true).build();
        GetTiersResponse tiers = stub.getTiers(request);
        shutdownRPCChannel(channel);
        return tiers;
    }

    public GetSubscriptionResponse getSubscriptionByOrgHandle(String orgHandle) {

        ManagedChannel channel = initRPCChannel();
        SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub = generateSubscriptionServiceBlockingStub(channel);
        GetSubscriptionRequest request = GetSubscriptionRequest.newBuilder().setIdentifier(orgHandle).build();
        GetSubscriptionResponse subscription = stub.getSubscriptionByOrgHandle(request);
        shutdownRPCChannel(channel);
        return subscription;
    }

    public UpdateSubscriptionResponse updateSubscription(String orgUUID, String orgHandle, String newTierUUID,
                                                         String currentSubscriptionUUID, long billingTimestamp,
                                                         String billingAccountEmail,
                                                         List<SubscriptionMetadata> requestedSubscriptionDetails) {

        Subscription subscription = Subscription.newBuilder()
                .setOrgId(orgUUID)
                .setOrgHandle(orgHandle)
                .setTierUuid(newTierUUID)
                .setUuid(currentSubscriptionUUID)
                .setBillingDate(billingTimestamp)
                .setBillingAccountEmail(billingAccountEmail)
                .setIsActive(true)
                .addAllSubscriptionMetadata(requestedSubscriptionDetails)
                .build();

        UpdateSubscriptionRequest request =
                UpdateSubscriptionRequest.newBuilder().setSubscription(subscription).build();

        ManagedChannel channel = initRPCChannel();
        SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub = generateSubscriptionServiceBlockingStub(channel);
        UpdateSubscriptionResponse response = stub.updateSubscription(request);
        shutdownRPCChannel(channel);
        return response;
    }

    private Tier getTierDetails(String tenantDomain) throws AdminPortalServerException {

        if (ApiConstants.SUPER_TENANT_DOMAIN.equals(tenantDomain)) {
            log.warn("Subscription tier cannot be retrieved for the super tenant");
            throw new AdminPortalServerException(ERROR_CODE_INVALID_TIER_REQUEST_FOR_SUPER_TENANT.getCode(),
                    tenantDomain);
        }
        if (log.isDebugEnabled()) {
            log.debug("Started retrieving tier details for tenant: " + tenantDomain);
        }
        ManagedChannel channel = null;
        try {
            channel = initRPCChannel();
            SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub =
                    generateSubscriptionServiceBlockingStub(channel);
            GetTierDetailRequest request = GetTierDetailRequest.newBuilder()
                    .setOrgIdentifier(tenantDomain)
                    .build();
            GetTierDetailResponse response = stub.getTierDetailsByOrgHandle(request);
            if (response == null) {
                log.error("Error retrieving the tier details of the organization: " + tenantDomain);
                throw new AdminPortalServerException(ERROR_GETTING_SUBSCRIPTION.getMessage(),
                        ERROR_GETTING_SUBSCRIPTION.getCode());
            }
            return response.getTier();
        } catch (StatusRuntimeException e) {
            log.error("Error retrieving the tier details of the organization: " + tenantDomain, e.getCause());
            throw new AdminPortalServerException(ERROR_GETTING_SUBSCRIPTION.getMessage(),
                    ERROR_GETTING_SUBSCRIPTION.getCode());
        } finally {
            if (channel != null) {
                shutdownRPCChannel(channel);
            }
        }
    }

    private ManagedChannel initRPCChannel() {

        if (log.isDebugEnabled()) {
            log.debug("Initiating gRPC connection channel.");
        }
        TlsChannelCredentials.Builder tlsBuilder = TlsChannelCredentials.newBuilder();
        tlsBuilder.keyManager(keyManagers);
        tlsBuilder.trustManager(trustManagers);
        return Grpc.newChannelBuilder(subscriptionServiceUrl, tlsBuilder.build()).build();
    }

    private SubscriptionServiceGrpc.SubscriptionServiceBlockingStub generateSubscriptionServiceBlockingStub
            (ManagedChannel channel) {

        SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub = SubscriptionServiceGrpc.newBlockingStub(channel);
        // Setting request Metadata to the stub.
        Metadata metadata = new Metadata();
        Metadata.Key<String> correlationIdKey = Metadata.Key.of(CORRELATION_ID_KEY, ASCII_STRING_MARSHALLER);
        metadata.put(correlationIdKey, APIUtils.getCorrelationID());
        return stub.withInterceptors(MetadataUtils.newAttachHeadersInterceptor(metadata));
    }

    private void shutdownRPCChannel(ManagedChannel channel) {

        channel.shutdown();
        if (log.isDebugEnabled()) {
            log.debug("gRPC connection channel is shutdown.");
        }
    }
}
