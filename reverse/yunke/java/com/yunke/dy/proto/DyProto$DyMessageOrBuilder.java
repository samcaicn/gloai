package com.yunke.dy.proto;
public interface DyProto$DyMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract boolean containsRouteParams(String p0);

    public abstract String getCursor();

    public abstract com.google.protobuf.ByteString getCursorBytes();

    public abstract long getFetchInterval();

    public abstract int getFetchType();

    public abstract long getHeartbeatDuration();

    public abstract boolean getHistoryNoMore();

    public abstract String getInternalExt();

    public abstract com.google.protobuf.ByteString getInternalExtBytes();

    public abstract String getLiveCursor();

    public abstract com.google.protobuf.ByteString getLiveCursorBytes();

    public abstract com.yunke.dy.proto.DyProto$Message getMessagesList(int p0);

    public abstract int getMessagesListCount();

    public abstract java.util.List getMessagesListList();

    public abstract boolean getNeedAck();

    public abstract long getNow();

    public abstract String getPushServer();

    public abstract com.google.protobuf.ByteString getPushServerBytes();

    public abstract java.util.Map getRouteParams();

    public abstract int getRouteParamsCount();

    public abstract java.util.Map getRouteParamsMap();

    public abstract String getRouteParamsOrDefault(String p0, String p1);

    public abstract String getRouteParamsOrThrow(String p0);
}
