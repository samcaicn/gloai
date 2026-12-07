package com.yunke.dy.proto;
public interface DyProto$MemberMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract long getAction();

    public abstract String getActionDescription();

    public abstract com.google.protobuf.ByteString getActionDescriptionBytes();

    public abstract com.yunke.dy.proto.DyProto$Text getAnchorDisplayText();

    public abstract long getAnchorEnterTipType();

    public abstract com.yunke.dy.proto.DyProto$Image getBackgroundImage();

    public abstract com.yunke.dy.proto.DyProto$Image getBackgroundImageV2();

    public abstract com.yunke.dy.proto.DyProto$Common getCommon();

    public abstract com.yunke.dy.proto.DyProto$EffectConfig getEffectConfig();

    public abstract com.yunke.dy.proto.DyProto$EffectConfig getEnterEffectConfig();

    public abstract long getEnterType();

    public abstract boolean getIsSetToAdmin();

    public abstract boolean getIsTopUser();

    public abstract long getMemberCount();

    public abstract com.yunke.dy.proto.DyProto$User getOperator();

    public abstract String getPopStr();

    public abstract com.google.protobuf.ByteString getPopStrBytes();

    public abstract com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon();

    public abstract long getRankScore();

    public abstract long getTopUserNo();

    public abstract com.yunke.dy.proto.DyProto$User getUser();

    public abstract long getUserEnterTipType();

    public abstract long getUserId();

    public abstract boolean hasAnchorDisplayText();

    public abstract boolean hasBackgroundImage();

    public abstract boolean hasBackgroundImageV2();

    public abstract boolean hasCommon();

    public abstract boolean hasEffectConfig();

    public abstract boolean hasEnterEffectConfig();

    public abstract boolean hasOperator();

    public abstract boolean hasPublicAreaCommon();

    public abstract boolean hasUser();
}
