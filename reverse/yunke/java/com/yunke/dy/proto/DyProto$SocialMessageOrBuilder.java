package com.yunke.dy.proto;
public interface DyProto$SocialMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract long getAction();

    public abstract com.yunke.dy.proto.DyProto$Common getCommon();

    public abstract long getFollowCount();

    public abstract com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon();

    public abstract String getShareTarget();

    public abstract com.google.protobuf.ByteString getShareTargetBytes();

    public abstract long getShareType();

    public abstract com.yunke.dy.proto.DyProto$User getUser();

    public abstract boolean hasCommon();

    public abstract boolean hasPublicAreaCommon();

    public abstract boolean hasUser();
}
