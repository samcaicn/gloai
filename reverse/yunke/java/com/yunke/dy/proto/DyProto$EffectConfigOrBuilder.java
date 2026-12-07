package com.yunke.dy.proto;
public interface DyProto$EffectConfigOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract boolean containsExtraMap(String p0);

    public abstract long getAlignment();

    public abstract long getAlignmentOffset();

    public abstract long getAnimAssetId();

    public abstract com.yunke.dy.proto.DyProto$Image getAnimatedBadge();

    public abstract long getAvatarPos();

    public abstract com.yunke.dy.proto.DyProto$Image getBadge();

    public abstract long getCenterAnimAssetId();

    public abstract String getDressId();

    public abstract com.google.protobuf.ByteString getDressIdBytes();

    public abstract com.yunke.dy.proto.DyProto$Image getDynamicImage();

    public abstract java.util.Map getExtraMap();

    public abstract int getExtraMapCount();

    public abstract java.util.Map getExtraMapMap();

    public abstract String getExtraMapOrDefault(String p0, String p1);

    public abstract String getExtraMapOrThrow(String p0);

    public abstract long getFlexSettingArrayList(int p0);

    public abstract int getFlexSettingArrayListCount();

    public abstract java.util.List getFlexSettingArrayListList();

    public abstract boolean getHasSweepLight();

    public abstract com.yunke.dy.proto.DyProto$Image getIcon();

    public abstract long getMaxWaitTime();

    public abstract long getMp4AnimAssetId();

    public abstract long getPriority();

    public abstract int getStayTime();

    public abstract com.yunke.dy.proto.DyProto$Text getText();

    public abstract long getTextFlexSettingArrayList(int p0);

    public abstract int getTextFlexSettingArrayListCount();

    public abstract java.util.List getTextFlexSettingArrayListList();

    public abstract com.yunke.dy.proto.DyProto$Image getTextIcon();

    public abstract com.yunke.dy.proto.DyProto$Image getTextIconOverlay();

    public abstract long getType();

    public abstract boolean hasAnimatedBadge();

    public abstract boolean hasBadge();

    public abstract boolean hasDynamicImage();

    public abstract boolean hasIcon();

    public abstract boolean hasText();

    public abstract boolean hasTextIcon();

    public abstract boolean hasTextIconOverlay();
}
