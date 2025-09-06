/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions;

import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@jakarta.annotation.Generated(
    value = "by gRPC proto compiler (version 1.4.0)",
    comments = "Source: SubscriptionService.proto")
public final class SubscriptionServiceGrpc {

  private SubscriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService";

  // Static method descriptors that strictly reflect the proto.
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetTiersRequest,
      GetTiersResponse> METHOD_GET_TIERS =
      io.grpc.MethodDescriptor.<GetTiersRequest, GetTiersResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getTiers"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTiersRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTiersResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetTierDetailRequest,
      GetTierDetailResponse> METHOD_GET_TIER_DETAILS_BY_ORG_ID =
      io.grpc.MethodDescriptor.<GetTierDetailRequest, GetTierDetailResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getTierDetailsByOrgId"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierDetailRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierDetailResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetTierDetailRequest,
      GetTierDetailResponse> METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE =
      io.grpc.MethodDescriptor.<GetTierDetailRequest, GetTierDetailResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getTierDetailsByOrgHandle"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierDetailRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierDetailResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetSubscriptionRequest,
      GetSubscriptionResponse> METHOD_GET_SUBSCRIPTION =
      io.grpc.MethodDescriptor.<GetSubscriptionRequest, GetSubscriptionResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscription"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetSubscriptionRequest,
      GetSubscriptionResponse> METHOD_GET_SUBSCRIPTION_BY_ORG_ID =
      io.grpc.MethodDescriptor.<GetSubscriptionRequest, GetSubscriptionResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionByOrgId"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetSubscriptionRequest,
      GetSubscriptionResponse> METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE =
      io.grpc.MethodDescriptor.<GetSubscriptionRequest, GetSubscriptionResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionByOrgHandle"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetSubscriptionByStatusRequest,
      GetSubscriptionByStatusResponse> METHOD_GET_SUBSCRIPTIONS_BY_STATUS =
      io.grpc.MethodDescriptor.<GetSubscriptionByStatusRequest, GetSubscriptionByStatusResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionsByStatus"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionByStatusRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetSubscriptionByStatusResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<SubscriptionTierMappingRequest,
      SubscriptionTierMappingResponse> METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID =
      io.grpc.MethodDescriptor.<SubscriptionTierMappingRequest, SubscriptionTierMappingResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionTierMappingByOrgId"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<SubscriptionTierMappingRequest,
      SubscriptionTierMappingResponse> METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME =
      io.grpc.MethodDescriptor.<SubscriptionTierMappingRequest, SubscriptionTierMappingResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionTierMappingByOrgIdAndAttributeName"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<SubscriptionTierMappingRequest,
      SubscriptionTierMappingResponse> METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME =
      io.grpc.MethodDescriptor.<SubscriptionTierMappingRequest, SubscriptionTierMappingResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionTierMappingByOrgHandleAndAttributeName"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<SubscriptionTierMappingsRequest,
      SubscriptionTierMappingsResponse> METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS =
      io.grpc.MethodDescriptor.<SubscriptionTierMappingsRequest, SubscriptionTierMappingsResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionTierMappings"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingsRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingsResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<SubscriptionTierMappingsRequest,
      SubscriptionTierMappingsResponse> METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS =
      io.grpc.MethodDescriptor.<SubscriptionTierMappingsRequest, SubscriptionTierMappingsResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getSubscriptionTierMappingsByAttributeNameListAndStatus"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingsRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              SubscriptionTierMappingsResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<CreateTierRequest,
      CreateTierResponse> METHOD_CREATE_TIER =
      io.grpc.MethodDescriptor.<CreateTierRequest, CreateTierResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "createTier"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateTierRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateTierResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<UpdateTierRequest,
      UpdateTierResponse> METHOD_UPDATE_TIER =
      io.grpc.MethodDescriptor.<UpdateTierRequest, UpdateTierResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "updateTier"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateTierRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateTierResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<CreateSubscriptionRequest,
      CreateSubscriptionResponse> METHOD_CREATE_SUBSCRIPTION =
      io.grpc.MethodDescriptor.<CreateSubscriptionRequest, CreateSubscriptionResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "createSubscription"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateSubscriptionResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<ValidateSubscriptionUpgradeRequest,
      ValidateSubscriptionUpgradeResponse> METHOD_VALIDATE_SUBSCRIPTION_UPGRADE =
      io.grpc.MethodDescriptor.<ValidateSubscriptionUpgradeRequest, ValidateSubscriptionUpgradeResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "validateSubscriptionUpgrade"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              ValidateSubscriptionUpgradeRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              ValidateSubscriptionUpgradeResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<UpdateSubscriptionRequest,
      UpdateSubscriptionResponse> METHOD_UPDATE_SUBSCRIPTION =
      io.grpc.MethodDescriptor.<UpdateSubscriptionRequest, UpdateSubscriptionResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "updateSubscription"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateSubscriptionResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<DeleteSubscriptionRequest,
      com.google.protobuf.Empty> METHOD_DELETE_SUBSCRIPTION =
      io.grpc.MethodDescriptor.<DeleteSubscriptionRequest, com.google.protobuf.Empty>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "deleteSubscription"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              DeleteSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              com.google.protobuf.Empty.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<DeleteSubscriptionRequest,
      com.google.protobuf.Empty> METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID =
      io.grpc.MethodDescriptor.<DeleteSubscriptionRequest, com.google.protobuf.Empty>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "deleteSubscriptionByOrgId"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              DeleteSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              com.google.protobuf.Empty.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<DeleteSubscriptionRequest,
      com.google.protobuf.Empty> METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE =
      io.grpc.MethodDescriptor.<DeleteSubscriptionRequest, com.google.protobuf.Empty>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "deleteSubscriptionByOrgHandle"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              DeleteSubscriptionRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              com.google.protobuf.Empty.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<CreateAttributeRequest,
      CreateAttributeResponse> METHOD_CREATE_ATTRIBUTE =
      io.grpc.MethodDescriptor.<CreateAttributeRequest, CreateAttributeResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "createAttribute"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateAttributeRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              CreateAttributeResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<UpdateAttributeRequest,
      UpdateAttributeResponse> METHOD_UPDATE_ATTRIBUTE =
      io.grpc.MethodDescriptor.<UpdateAttributeRequest, UpdateAttributeResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "updateAttribute"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateAttributeRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              UpdateAttributeResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<OrganizationResourceUsageRequest,
      OrganizationResourceUsageResponse> METHOD_GET_ORGANIZATION_RESOURCE_USAGE =
      io.grpc.MethodDescriptor.<OrganizationResourceUsageRequest, OrganizationResourceUsageResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "GetOrganizationResourceUsage"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              OrganizationResourceUsageRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              OrganizationResourceUsageResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetOrgHandleRequest,
      GetOrgHandleResponse> METHOD_GET_ORG_HANDLE_BY_ORG_ID =
      io.grpc.MethodDescriptor.<GetOrgHandleRequest, GetOrgHandleResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getOrgHandleByOrgId"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetOrgHandleRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetOrgHandleResponse.getDefaultInstance()))
          .build();
  @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/1901")
  public static final io.grpc.MethodDescriptor<GetTierMetadataRequest,
      GetTierMetadataResponse> METHOD_GET_TIER_METADATA =
      io.grpc.MethodDescriptor.<GetTierMetadataRequest, GetTierMetadataResponse>newBuilder()
          .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          .setFullMethodName(generateFullMethodName(
              "com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionService", "getTierMetadata"))
          .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierMetadataRequest.getDefaultInstance()))
          .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              GetTierMetadataResponse.getDefaultInstance()))
          .build();

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SubscriptionServiceStub newStub(io.grpc.Channel channel) {
    return new SubscriptionServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SubscriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new SubscriptionServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SubscriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new SubscriptionServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class SubscriptionServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTiers(GetTiersRequest request,
                         io.grpc.stub.StreamObserver<GetTiersResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_TIERS, responseObserver);
    }

    /**
     * <pre>
     * The organization id is available in the billing service.
     * </pre>
     */
    public void getTierDetailsByOrgId(GetTierDetailRequest request,
                                      io.grpc.stub.StreamObserver<GetTierDetailResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_TIER_DETAILS_BY_ORG_ID, responseObserver);
    }

    /**
     */
    public void getTierDetailsByOrgHandle(GetTierDetailRequest request,
                                          io.grpc.stub.StreamObserver<GetTierDetailResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE, responseObserver);
    }

    /**
     * <pre>
     * Get a subscription by providing the subscription uuid.
     * </pre>
     */
    public void getSubscription(GetSubscriptionRequest request,
                                io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION, responseObserver);
    }

    /**
     */
    public void getSubscriptionByOrgId(GetSubscriptionRequest request,
                                       io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_BY_ORG_ID, responseObserver);
    }

    /**
     */
    public void getSubscriptionByOrgHandle(GetSubscriptionRequest request,
                                           io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE, responseObserver);
    }

    /**
     * <pre>
     * Get subscriptions list by active or inactive status.
     * </pre>
     */
    public void getSubscriptionsByStatus(GetSubscriptionByStatusRequest request,
                                         io.grpc.stub.StreamObserver<GetSubscriptionByStatusResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTIONS_BY_STATUS, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgId(SubscriptionTierMappingRequest request,
                                                  io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgIdAndAttributeName(SubscriptionTierMappingRequest request,
                                                                  io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgHandleAndAttributeName(SubscriptionTierMappingRequest request,
                                                                      io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappings(SubscriptionTierMappingsRequest request,
                                            io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingsByAttributeNameListAndStatus(SubscriptionTierMappingsRequest request,
                                                                        io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS, responseObserver);
    }

    /**
     */
    public void createTier(CreateTierRequest request,
                           io.grpc.stub.StreamObserver<CreateTierResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_CREATE_TIER, responseObserver);
    }

    /**
     */
    public void updateTier(UpdateTierRequest request,
                           io.grpc.stub.StreamObserver<UpdateTierResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_UPDATE_TIER, responseObserver);
    }

    /**
     */
    public void createSubscription(CreateSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<CreateSubscriptionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_CREATE_SUBSCRIPTION, responseObserver);
    }

    /**
     */
    public void validateSubscriptionUpgrade(ValidateSubscriptionUpgradeRequest request,
                                            io.grpc.stub.StreamObserver<ValidateSubscriptionUpgradeResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_VALIDATE_SUBSCRIPTION_UPGRADE, responseObserver);
    }

    /**
     */
    public void updateSubscription(UpdateSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<UpdateSubscriptionResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_UPDATE_SUBSCRIPTION, responseObserver);
    }

    /**
     * <pre>
     * Delete a subscription by providing the subscription id.
     * </pre>
     */
    public void deleteSubscription(DeleteSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_DELETE_SUBSCRIPTION, responseObserver);
    }

    /**
     */
    public void deleteSubscriptionByOrgId(DeleteSubscriptionRequest request,
                                          io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID, responseObserver);
    }

    /**
     */
    public void deleteSubscriptionByOrgHandle(DeleteSubscriptionRequest request,
                                              io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE, responseObserver);
    }

    /**
     */
    public void createAttribute(CreateAttributeRequest request,
                                io.grpc.stub.StreamObserver<CreateAttributeResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_CREATE_ATTRIBUTE, responseObserver);
    }

    /**
     */
    public void updateAttribute(UpdateAttributeRequest request,
                                io.grpc.stub.StreamObserver<UpdateAttributeResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_UPDATE_ATTRIBUTE, responseObserver);
    }

    /**
     * <pre>
     * Service to summarize the active user count in a given organization.
     * </pre>
     */
    public void getOrganizationResourceUsage(OrganizationResourceUsageRequest request,
                                             io.grpc.stub.StreamObserver<OrganizationResourceUsageResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_ORGANIZATION_RESOURCE_USAGE, responseObserver);
    }

    /**
     * <pre>
     * Get the organization handle by providing the organization id.
     * </pre>
     */
    public void getOrgHandleByOrgId(GetOrgHandleRequest request,
                                    io.grpc.stub.StreamObserver<GetOrgHandleResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_ORG_HANDLE_BY_ORG_ID, responseObserver);
    }

    /**
     * <pre>
     * Get the default subscription metadata available for the tier by providing the tier uuid.
     * </pre>
     */
    public void getTierMetadata(GetTierMetadataRequest request,
                                io.grpc.stub.StreamObserver<GetTierMetadataResponse> responseObserver) {
      asyncUnimplementedUnaryCall(METHOD_GET_TIER_METADATA, responseObserver);
    }

    @Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            METHOD_GET_TIERS,
            asyncUnaryCall(
              new MethodHandlers<
                GetTiersRequest,
                GetTiersResponse>(
                  this, METHODID_GET_TIERS)))
          .addMethod(
            METHOD_GET_TIER_DETAILS_BY_ORG_ID,
            asyncUnaryCall(
              new MethodHandlers<
                GetTierDetailRequest,
                GetTierDetailResponse>(
                  this, METHODID_GET_TIER_DETAILS_BY_ORG_ID)))
          .addMethod(
            METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE,
            asyncUnaryCall(
              new MethodHandlers<
                GetTierDetailRequest,
                GetTierDetailResponse>(
                  this, METHODID_GET_TIER_DETAILS_BY_ORG_HANDLE)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION,
            asyncUnaryCall(
              new MethodHandlers<
                GetSubscriptionRequest,
                GetSubscriptionResponse>(
                  this, METHODID_GET_SUBSCRIPTION)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_BY_ORG_ID,
            asyncUnaryCall(
              new MethodHandlers<
                GetSubscriptionRequest,
                GetSubscriptionResponse>(
                  this, METHODID_GET_SUBSCRIPTION_BY_ORG_ID)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE,
            asyncUnaryCall(
              new MethodHandlers<
                GetSubscriptionRequest,
                GetSubscriptionResponse>(
                  this, METHODID_GET_SUBSCRIPTION_BY_ORG_HANDLE)))
          .addMethod(
            METHOD_GET_SUBSCRIPTIONS_BY_STATUS,
            asyncUnaryCall(
              new MethodHandlers<
                GetSubscriptionByStatusRequest,
                GetSubscriptionByStatusResponse>(
                  this, METHODID_GET_SUBSCRIPTIONS_BY_STATUS)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID,
            asyncUnaryCall(
              new MethodHandlers<
                SubscriptionTierMappingRequest,
                SubscriptionTierMappingResponse>(
                  this, METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME,
            asyncUnaryCall(
              new MethodHandlers<
                SubscriptionTierMappingRequest,
                SubscriptionTierMappingResponse>(
                  this, METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME,
            asyncUnaryCall(
              new MethodHandlers<
                SubscriptionTierMappingRequest,
                SubscriptionTierMappingResponse>(
                  this, METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS,
            asyncUnaryCall(
              new MethodHandlers<
                SubscriptionTierMappingsRequest,
                SubscriptionTierMappingsResponse>(
                  this, METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS)))
          .addMethod(
            METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS,
            asyncUnaryCall(
              new MethodHandlers<
                SubscriptionTierMappingsRequest,
                SubscriptionTierMappingsResponse>(
                  this, METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS)))
          .addMethod(
            METHOD_CREATE_TIER,
            asyncUnaryCall(
              new MethodHandlers<
                CreateTierRequest,
                CreateTierResponse>(
                  this, METHODID_CREATE_TIER)))
          .addMethod(
            METHOD_UPDATE_TIER,
            asyncUnaryCall(
              new MethodHandlers<
                UpdateTierRequest,
                UpdateTierResponse>(
                  this, METHODID_UPDATE_TIER)))
          .addMethod(
            METHOD_CREATE_SUBSCRIPTION,
            asyncUnaryCall(
              new MethodHandlers<
                CreateSubscriptionRequest,
                CreateSubscriptionResponse>(
                  this, METHODID_CREATE_SUBSCRIPTION)))
          .addMethod(
            METHOD_VALIDATE_SUBSCRIPTION_UPGRADE,
            asyncUnaryCall(
              new MethodHandlers<
                ValidateSubscriptionUpgradeRequest,
                ValidateSubscriptionUpgradeResponse>(
                  this, METHODID_VALIDATE_SUBSCRIPTION_UPGRADE)))
          .addMethod(
            METHOD_UPDATE_SUBSCRIPTION,
            asyncUnaryCall(
              new MethodHandlers<
                UpdateSubscriptionRequest,
                UpdateSubscriptionResponse>(
                  this, METHODID_UPDATE_SUBSCRIPTION)))
          .addMethod(
            METHOD_DELETE_SUBSCRIPTION,
            asyncUnaryCall(
              new MethodHandlers<
                DeleteSubscriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_SUBSCRIPTION)))
          .addMethod(
            METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID,
            asyncUnaryCall(
              new MethodHandlers<
                DeleteSubscriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_SUBSCRIPTION_BY_ORG_ID)))
          .addMethod(
            METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE,
            asyncUnaryCall(
              new MethodHandlers<
                DeleteSubscriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_SUBSCRIPTION_BY_ORG_HANDLE)))
          .addMethod(
            METHOD_CREATE_ATTRIBUTE,
            asyncUnaryCall(
              new MethodHandlers<
                CreateAttributeRequest,
                CreateAttributeResponse>(
                  this, METHODID_CREATE_ATTRIBUTE)))
          .addMethod(
            METHOD_UPDATE_ATTRIBUTE,
            asyncUnaryCall(
              new MethodHandlers<
                UpdateAttributeRequest,
                UpdateAttributeResponse>(
                  this, METHODID_UPDATE_ATTRIBUTE)))
          .addMethod(
            METHOD_GET_ORGANIZATION_RESOURCE_USAGE,
            asyncUnaryCall(
              new MethodHandlers<
                OrganizationResourceUsageRequest,
                OrganizationResourceUsageResponse>(
                  this, METHODID_GET_ORGANIZATION_RESOURCE_USAGE)))
          .addMethod(
            METHOD_GET_ORG_HANDLE_BY_ORG_ID,
            asyncUnaryCall(
              new MethodHandlers<
                GetOrgHandleRequest,
                GetOrgHandleResponse>(
                  this, METHODID_GET_ORG_HANDLE_BY_ORG_ID)))
          .addMethod(
            METHOD_GET_TIER_METADATA,
            asyncUnaryCall(
              new MethodHandlers<
                GetTierMetadataRequest,
                GetTierMetadataResponse>(
                  this, METHODID_GET_TIER_METADATA)))
          .build();
    }
  }

  /**
   */
  public static final class SubscriptionServiceStub extends io.grpc.stub.AbstractStub<SubscriptionServiceStub> {
    private SubscriptionServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SubscriptionServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected SubscriptionServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTiers(GetTiersRequest request,
                         io.grpc.stub.StreamObserver<GetTiersResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_TIERS, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * The organization id is available in the billing service.
     * </pre>
     */
    public void getTierDetailsByOrgId(GetTierDetailRequest request,
                                      io.grpc.stub.StreamObserver<GetTierDetailResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_DETAILS_BY_ORG_ID, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getTierDetailsByOrgHandle(GetTierDetailRequest request,
                                          io.grpc.stub.StreamObserver<GetTierDetailResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Get a subscription by providing the subscription uuid.
     * </pre>
     */
    public void getSubscription(GetSubscriptionRequest request,
                                io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionByOrgId(GetSubscriptionRequest request,
                                       io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_BY_ORG_ID, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionByOrgHandle(GetSubscriptionRequest request,
                                           io.grpc.stub.StreamObserver<GetSubscriptionResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Get subscriptions list by active or inactive status.
     * </pre>
     */
    public void getSubscriptionsByStatus(GetSubscriptionByStatusRequest request,
                                         io.grpc.stub.StreamObserver<GetSubscriptionByStatusResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTIONS_BY_STATUS, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgId(SubscriptionTierMappingRequest request,
                                                  io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgIdAndAttributeName(SubscriptionTierMappingRequest request,
                                                                  io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingByOrgHandleAndAttributeName(SubscriptionTierMappingRequest request,
                                                                      io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappings(SubscriptionTierMappingsRequest request,
                                            io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubscriptionTierMappingsByAttributeNameListAndStatus(SubscriptionTierMappingsRequest request,
                                                                        io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTier(CreateTierRequest request,
                           io.grpc.stub.StreamObserver<CreateTierResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_CREATE_TIER, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTier(UpdateTierRequest request,
                           io.grpc.stub.StreamObserver<UpdateTierResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_UPDATE_TIER, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createSubscription(CreateSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<CreateSubscriptionResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_CREATE_SUBSCRIPTION, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void validateSubscriptionUpgrade(ValidateSubscriptionUpgradeRequest request,
                                            io.grpc.stub.StreamObserver<ValidateSubscriptionUpgradeResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_VALIDATE_SUBSCRIPTION_UPGRADE, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateSubscription(UpdateSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<UpdateSubscriptionResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_UPDATE_SUBSCRIPTION, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Delete a subscription by providing the subscription id.
     * </pre>
     */
    public void deleteSubscription(DeleteSubscriptionRequest request,
                                   io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteSubscriptionByOrgId(DeleteSubscriptionRequest request,
                                          io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteSubscriptionByOrgHandle(DeleteSubscriptionRequest request,
                                              io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createAttribute(CreateAttributeRequest request,
                                io.grpc.stub.StreamObserver<CreateAttributeResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_CREATE_ATTRIBUTE, getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateAttribute(UpdateAttributeRequest request,
                                io.grpc.stub.StreamObserver<UpdateAttributeResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_UPDATE_ATTRIBUTE, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Service to summarize the active user count in a given organization.
     * </pre>
     */
    public void getOrganizationResourceUsage(OrganizationResourceUsageRequest request,
                                             io.grpc.stub.StreamObserver<OrganizationResourceUsageResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_ORGANIZATION_RESOURCE_USAGE, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Get the organization handle by providing the organization id.
     * </pre>
     */
    public void getOrgHandleByOrgId(GetOrgHandleRequest request,
                                    io.grpc.stub.StreamObserver<GetOrgHandleResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_ORG_HANDLE_BY_ORG_ID, getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Get the default subscription metadata available for the tier by providing the tier uuid.
     * </pre>
     */
    public void getTierMetadata(GetTierMetadataRequest request,
                                io.grpc.stub.StreamObserver<GetTierMetadataResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_METADATA, getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SubscriptionServiceBlockingStub extends io.grpc.stub.AbstractStub<SubscriptionServiceBlockingStub> {
    private SubscriptionServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SubscriptionServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected SubscriptionServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public GetTiersResponse getTiers(GetTiersRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_TIERS, getCallOptions(), request);
    }

    /**
     * <pre>
     * The organization id is available in the billing service.
     * </pre>
     */
    public GetTierDetailResponse getTierDetailsByOrgId(GetTierDetailRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_TIER_DETAILS_BY_ORG_ID, getCallOptions(), request);
    }

    /**
     */
    public GetTierDetailResponse getTierDetailsByOrgHandle(GetTierDetailRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE, getCallOptions(), request);
    }

    /**
     * <pre>
     * Get a subscription by providing the subscription uuid.
     * </pre>
     */
    public GetSubscriptionResponse getSubscription(GetSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION, getCallOptions(), request);
    }

    /**
     */
    public GetSubscriptionResponse getSubscriptionByOrgId(GetSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_BY_ORG_ID, getCallOptions(), request);
    }

    /**
     */
    public GetSubscriptionResponse getSubscriptionByOrgHandle(GetSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions(), request);
    }

    /**
     * <pre>
     * Get subscriptions list by active or inactive status.
     * </pre>
     */
    public GetSubscriptionByStatusResponse getSubscriptionsByStatus(GetSubscriptionByStatusRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTIONS_BY_STATUS, getCallOptions(), request);
    }

    /**
     */
    public SubscriptionTierMappingResponse getSubscriptionTierMappingByOrgId(SubscriptionTierMappingRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID, getCallOptions(), request);
    }

    /**
     */
    public SubscriptionTierMappingResponse getSubscriptionTierMappingByOrgIdAndAttributeName(
            SubscriptionTierMappingRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME, getCallOptions(), request);
    }

    /**
     */
    public SubscriptionTierMappingResponse getSubscriptionTierMappingByOrgHandleAndAttributeName(
            SubscriptionTierMappingRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME, getCallOptions(), request);
    }

    /**
     */
    public SubscriptionTierMappingsResponse getSubscriptionTierMappings(SubscriptionTierMappingsRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS, getCallOptions(), request);
    }

    /**
     */
    public SubscriptionTierMappingsResponse getSubscriptionTierMappingsByAttributeNameListAndStatus(
            SubscriptionTierMappingsRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS, getCallOptions(), request);
    }

    /**
     */
    public CreateTierResponse createTier(CreateTierRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_CREATE_TIER, getCallOptions(), request);
    }

    /**
     */
    public UpdateTierResponse updateTier(UpdateTierRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_UPDATE_TIER, getCallOptions(), request);
    }

    /**
     */
    public CreateSubscriptionResponse createSubscription(CreateSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_CREATE_SUBSCRIPTION, getCallOptions(), request);
    }

    /**
     */
    public ValidateSubscriptionUpgradeResponse validateSubscriptionUpgrade(ValidateSubscriptionUpgradeRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_VALIDATE_SUBSCRIPTION_UPGRADE, getCallOptions(), request);
    }

    /**
     */
    public UpdateSubscriptionResponse updateSubscription(UpdateSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_UPDATE_SUBSCRIPTION, getCallOptions(), request);
    }

    /**
     * <pre>
     * Delete a subscription by providing the subscription id.
     * </pre>
     */
    public com.google.protobuf.Empty deleteSubscription(DeleteSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_DELETE_SUBSCRIPTION, getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty deleteSubscriptionByOrgId(DeleteSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID, getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty deleteSubscriptionByOrgHandle(DeleteSubscriptionRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions(), request);
    }

    /**
     */
    public CreateAttributeResponse createAttribute(CreateAttributeRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_CREATE_ATTRIBUTE, getCallOptions(), request);
    }

    /**
     */
    public UpdateAttributeResponse updateAttribute(UpdateAttributeRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_UPDATE_ATTRIBUTE, getCallOptions(), request);
    }

    /**
     * <pre>
     * Service to summarize the active user count in a given organization.
     * </pre>
     */
    public OrganizationResourceUsageResponse getOrganizationResourceUsage(OrganizationResourceUsageRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_ORGANIZATION_RESOURCE_USAGE, getCallOptions(), request);
    }

    /**
     * <pre>
     * Get the organization handle by providing the organization id.
     * </pre>
     */
    public GetOrgHandleResponse getOrgHandleByOrgId(GetOrgHandleRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_ORG_HANDLE_BY_ORG_ID, getCallOptions(), request);
    }

    /**
     * <pre>
     * Get the default subscription metadata available for the tier by providing the tier uuid.
     * </pre>
     */
    public GetTierMetadataResponse getTierMetadata(GetTierMetadataRequest request) {
      return blockingUnaryCall(
          getChannel(), METHOD_GET_TIER_METADATA, getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SubscriptionServiceFutureStub extends io.grpc.stub.AbstractStub<SubscriptionServiceFutureStub> {
    private SubscriptionServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SubscriptionServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @Override
    protected SubscriptionServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<GetTiersResponse> getTiers(
        GetTiersRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_TIERS, getCallOptions()), request);
    }

    /**
     * <pre>
     * The organization id is available in the billing service.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<GetTierDetailResponse> getTierDetailsByOrgId(
        GetTierDetailRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_DETAILS_BY_ORG_ID, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<GetTierDetailResponse> getTierDetailsByOrgHandle(
        GetTierDetailRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE, getCallOptions()), request);
    }

    /**
     * <pre>
     * Get a subscription by providing the subscription uuid.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<GetSubscriptionResponse> getSubscription(
        GetSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<GetSubscriptionResponse> getSubscriptionByOrgId(
        GetSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_BY_ORG_ID, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<GetSubscriptionResponse> getSubscriptionByOrgHandle(
        GetSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions()), request);
    }

    /**
     * <pre>
     * Get subscriptions list by active or inactive status.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<GetSubscriptionByStatusResponse> getSubscriptionsByStatus(
        GetSubscriptionByStatusRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTIONS_BY_STATUS, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<SubscriptionTierMappingResponse> getSubscriptionTierMappingByOrgId(
        SubscriptionTierMappingRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<SubscriptionTierMappingResponse> getSubscriptionTierMappingByOrgIdAndAttributeName(
        SubscriptionTierMappingRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<SubscriptionTierMappingResponse> getSubscriptionTierMappingByOrgHandleAndAttributeName(
        SubscriptionTierMappingRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<SubscriptionTierMappingsResponse> getSubscriptionTierMappings(
        SubscriptionTierMappingsRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<SubscriptionTierMappingsResponse> getSubscriptionTierMappingsByAttributeNameListAndStatus(
        SubscriptionTierMappingsRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<CreateTierResponse> createTier(
        CreateTierRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_CREATE_TIER, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<UpdateTierResponse> updateTier(
        UpdateTierRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_UPDATE_TIER, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<CreateSubscriptionResponse> createSubscription(
        CreateSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_CREATE_SUBSCRIPTION, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ValidateSubscriptionUpgradeResponse> validateSubscriptionUpgrade(
        ValidateSubscriptionUpgradeRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_VALIDATE_SUBSCRIPTION_UPGRADE, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<UpdateSubscriptionResponse> updateSubscription(
        UpdateSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_UPDATE_SUBSCRIPTION, getCallOptions()), request);
    }

    /**
     * <pre>
     * Delete a subscription by providing the subscription id.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteSubscription(
        DeleteSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteSubscriptionByOrgId(
        DeleteSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteSubscriptionByOrgHandle(
        DeleteSubscriptionRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<CreateAttributeResponse> createAttribute(
        CreateAttributeRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_CREATE_ATTRIBUTE, getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<UpdateAttributeResponse> updateAttribute(
        UpdateAttributeRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_UPDATE_ATTRIBUTE, getCallOptions()), request);
    }

    /**
     * <pre>
     * Service to summarize the active user count in a given organization.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<OrganizationResourceUsageResponse> getOrganizationResourceUsage(
        OrganizationResourceUsageRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_ORGANIZATION_RESOURCE_USAGE, getCallOptions()), request);
    }

    /**
     * <pre>
     * Get the organization handle by providing the organization id.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<GetOrgHandleResponse> getOrgHandleByOrgId(
        GetOrgHandleRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_ORG_HANDLE_BY_ORG_ID, getCallOptions()), request);
    }

    /**
     * <pre>
     * Get the default subscription metadata available for the tier by providing the tier uuid.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<GetTierMetadataResponse> getTierMetadata(
        GetTierMetadataRequest request) {
      return futureUnaryCall(
          getChannel().newCall(METHOD_GET_TIER_METADATA, getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TIERS = 0;
  private static final int METHODID_GET_TIER_DETAILS_BY_ORG_ID = 1;
  private static final int METHODID_GET_TIER_DETAILS_BY_ORG_HANDLE = 2;
  private static final int METHODID_GET_SUBSCRIPTION = 3;
  private static final int METHODID_GET_SUBSCRIPTION_BY_ORG_ID = 4;
  private static final int METHODID_GET_SUBSCRIPTION_BY_ORG_HANDLE = 5;
  private static final int METHODID_GET_SUBSCRIPTIONS_BY_STATUS = 6;
  private static final int METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID = 7;
  private static final int METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME = 8;
  private static final int METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME = 9;
  private static final int METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS = 10;
  private static final int METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS = 11;
  private static final int METHODID_CREATE_TIER = 12;
  private static final int METHODID_UPDATE_TIER = 13;
  private static final int METHODID_CREATE_SUBSCRIPTION = 14;
  private static final int METHODID_VALIDATE_SUBSCRIPTION_UPGRADE = 15;
  private static final int METHODID_UPDATE_SUBSCRIPTION = 16;
  private static final int METHODID_DELETE_SUBSCRIPTION = 17;
  private static final int METHODID_DELETE_SUBSCRIPTION_BY_ORG_ID = 18;
  private static final int METHODID_DELETE_SUBSCRIPTION_BY_ORG_HANDLE = 19;
  private static final int METHODID_CREATE_ATTRIBUTE = 20;
  private static final int METHODID_UPDATE_ATTRIBUTE = 21;
  private static final int METHODID_GET_ORGANIZATION_RESOURCE_USAGE = 22;
  private static final int METHODID_GET_ORG_HANDLE_BY_ORG_ID = 23;
  private static final int METHODID_GET_TIER_METADATA = 24;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SubscriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SubscriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TIERS:
          serviceImpl.getTiers((GetTiersRequest) request,
              (io.grpc.stub.StreamObserver<GetTiersResponse>) responseObserver);
          break;
        case METHODID_GET_TIER_DETAILS_BY_ORG_ID:
          serviceImpl.getTierDetailsByOrgId((GetTierDetailRequest) request,
              (io.grpc.stub.StreamObserver<GetTierDetailResponse>) responseObserver);
          break;
        case METHODID_GET_TIER_DETAILS_BY_ORG_HANDLE:
          serviceImpl.getTierDetailsByOrgHandle((GetTierDetailRequest) request,
              (io.grpc.stub.StreamObserver<GetTierDetailResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION:
          serviceImpl.getSubscription((GetSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<GetSubscriptionResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_BY_ORG_ID:
          serviceImpl.getSubscriptionByOrgId((GetSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<GetSubscriptionResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_BY_ORG_HANDLE:
          serviceImpl.getSubscriptionByOrgHandle((GetSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<GetSubscriptionResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTIONS_BY_STATUS:
          serviceImpl.getSubscriptionsByStatus((GetSubscriptionByStatusRequest) request,
              (io.grpc.stub.StreamObserver<GetSubscriptionByStatusResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID:
          serviceImpl.getSubscriptionTierMappingByOrgId((SubscriptionTierMappingRequest) request,
              (io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME:
          serviceImpl.getSubscriptionTierMappingByOrgIdAndAttributeName((SubscriptionTierMappingRequest) request,
              (io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME:
          serviceImpl.getSubscriptionTierMappingByOrgHandleAndAttributeName((SubscriptionTierMappingRequest) request,
              (io.grpc.stub.StreamObserver<SubscriptionTierMappingResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS:
          serviceImpl.getSubscriptionTierMappings((SubscriptionTierMappingsRequest) request,
              (io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS:
          serviceImpl.getSubscriptionTierMappingsByAttributeNameListAndStatus((SubscriptionTierMappingsRequest) request,
              (io.grpc.stub.StreamObserver<SubscriptionTierMappingsResponse>) responseObserver);
          break;
        case METHODID_CREATE_TIER:
          serviceImpl.createTier((CreateTierRequest) request,
              (io.grpc.stub.StreamObserver<CreateTierResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TIER:
          serviceImpl.updateTier((UpdateTierRequest) request,
              (io.grpc.stub.StreamObserver<UpdateTierResponse>) responseObserver);
          break;
        case METHODID_CREATE_SUBSCRIPTION:
          serviceImpl.createSubscription((CreateSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<CreateSubscriptionResponse>) responseObserver);
          break;
        case METHODID_VALIDATE_SUBSCRIPTION_UPGRADE:
          serviceImpl.validateSubscriptionUpgrade((ValidateSubscriptionUpgradeRequest) request,
              (io.grpc.stub.StreamObserver<ValidateSubscriptionUpgradeResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SUBSCRIPTION:
          serviceImpl.updateSubscription((UpdateSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<UpdateSubscriptionResponse>) responseObserver);
          break;
        case METHODID_DELETE_SUBSCRIPTION:
          serviceImpl.deleteSubscription((DeleteSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_SUBSCRIPTION_BY_ORG_ID:
          serviceImpl.deleteSubscriptionByOrgId((DeleteSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_SUBSCRIPTION_BY_ORG_HANDLE:
          serviceImpl.deleteSubscriptionByOrgHandle((DeleteSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_ATTRIBUTE:
          serviceImpl.createAttribute((CreateAttributeRequest) request,
              (io.grpc.stub.StreamObserver<CreateAttributeResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ATTRIBUTE:
          serviceImpl.updateAttribute((UpdateAttributeRequest) request,
              (io.grpc.stub.StreamObserver<UpdateAttributeResponse>) responseObserver);
          break;
        case METHODID_GET_ORGANIZATION_RESOURCE_USAGE:
          serviceImpl.getOrganizationResourceUsage((OrganizationResourceUsageRequest) request,
              (io.grpc.stub.StreamObserver<OrganizationResourceUsageResponse>) responseObserver);
          break;
        case METHODID_GET_ORG_HANDLE_BY_ORG_ID:
          serviceImpl.getOrgHandleByOrgId((GetOrgHandleRequest) request,
              (io.grpc.stub.StreamObserver<GetOrgHandleResponse>) responseObserver);
          break;
        case METHODID_GET_TIER_METADATA:
          serviceImpl.getTierMetadata((GetTierMetadataRequest) request,
              (io.grpc.stub.StreamObserver<GetTierMetadataResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @Override
    @SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static final class SubscriptionServiceDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier {
    @Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return SubscriptionServiceOuterClass.getDescriptor();
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (SubscriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SubscriptionServiceDescriptorSupplier())
              .addMethod(METHOD_GET_TIERS)
              .addMethod(METHOD_GET_TIER_DETAILS_BY_ORG_ID)
              .addMethod(METHOD_GET_TIER_DETAILS_BY_ORG_HANDLE)
              .addMethod(METHOD_GET_SUBSCRIPTION)
              .addMethod(METHOD_GET_SUBSCRIPTION_BY_ORG_ID)
              .addMethod(METHOD_GET_SUBSCRIPTION_BY_ORG_HANDLE)
              .addMethod(METHOD_GET_SUBSCRIPTIONS_BY_STATUS)
              .addMethod(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID)
              .addMethod(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_ID_AND_ATTRIBUTE_NAME)
              .addMethod(METHOD_GET_SUBSCRIPTION_TIER_MAPPING_BY_ORG_HANDLE_AND_ATTRIBUTE_NAME)
              .addMethod(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS)
              .addMethod(METHOD_GET_SUBSCRIPTION_TIER_MAPPINGS_BY_ATTRIBUTE_NAME_LIST_AND_STATUS)
              .addMethod(METHOD_CREATE_TIER)
              .addMethod(METHOD_UPDATE_TIER)
              .addMethod(METHOD_CREATE_SUBSCRIPTION)
              .addMethod(METHOD_VALIDATE_SUBSCRIPTION_UPGRADE)
              .addMethod(METHOD_UPDATE_SUBSCRIPTION)
              .addMethod(METHOD_DELETE_SUBSCRIPTION)
              .addMethod(METHOD_DELETE_SUBSCRIPTION_BY_ORG_ID)
              .addMethod(METHOD_DELETE_SUBSCRIPTION_BY_ORG_HANDLE)
              .addMethod(METHOD_CREATE_ATTRIBUTE)
              .addMethod(METHOD_UPDATE_ATTRIBUTE)
              .addMethod(METHOD_GET_ORGANIZATION_RESOURCE_USAGE)
              .addMethod(METHOD_GET_ORG_HANDLE_BY_ORG_ID)
              .addMethod(METHOD_GET_TIER_METADATA)
              .build();
        }
      }
    }
    return result;
  }
}
