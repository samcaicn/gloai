package com.yunke.dy.proto;
public interface DyProto$EpisodeChatMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract long getAgreeMsgId();

    public abstract String getColorValueList(int p0);

    public abstract com.google.protobuf.ByteString getColorValueListBytes(int p0);

    public abstract int getColorValueListCount();

    public abstract java.util.List getColorValueListList();

    public abstract com.yunke.dy.proto.DyProto$Message getCommon();

    public abstract String getContent();

    public abstract com.google.protobuf.ByteString getContentBytes();

    public abstract com.yunke.dy.proto.DyProto$Image getGiftImage();

    public abstract com.yunke.dy.proto.DyProto$User getUser();

    public abstract boolean getVisibleToSende();

    public abstract boolean hasCommon();

    public abstract boolean hasGiftImage();

    public abstract boolean hasUser();
}
