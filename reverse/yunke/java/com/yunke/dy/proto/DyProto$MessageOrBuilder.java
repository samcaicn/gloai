package com.yunke.dy.proto;
public interface DyProto$MessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract String getMethod();

    public abstract com.google.protobuf.ByteString getMethodBytes();

    public abstract long getMsgId();

    public abstract int getMsgType();

    public abstract boolean getNeedWrdsStore();

    public abstract long getOffset();

    public abstract com.google.protobuf.ByteString getPayload();

    public abstract String getWrdsSubKey();

    public abstract com.google.protobuf.ByteString getWrdsSubKeyBytes();

    public abstract long getWrdsVersion();
}
