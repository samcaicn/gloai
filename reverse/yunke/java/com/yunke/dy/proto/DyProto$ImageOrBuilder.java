package com.yunke.dy.proto;
public interface DyProto$ImageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract String getAvgColor();

    public abstract com.google.protobuf.ByteString getAvgColorBytes();

    public abstract com.yunke.dy.proto.DyProto$ImageContent getContent();

    public abstract com.yunke.dy.proto.DyProto$NinePatchSetting getFlexSettingList();

    public abstract long getHeight();

    public abstract int getImageType();

    public abstract boolean getIsAnimated();

    public abstract String getOpenWebUrl();

    public abstract com.google.protobuf.ByteString getOpenWebUrlBytes();

    public abstract com.yunke.dy.proto.DyProto$NinePatchSetting getTextSettingList();

    public abstract String getUri();

    public abstract com.google.protobuf.ByteString getUriBytes();

    public abstract String getUrlListList(int p0);

    public abstract com.google.protobuf.ByteString getUrlListListBytes(int p0);

    public abstract int getUrlListListCount();

    public abstract java.util.List getUrlListListList();

    public abstract long getWidth();

    public abstract boolean hasContent();

    public abstract boolean hasFlexSettingList();

    public abstract boolean hasTextSettingList();
}
