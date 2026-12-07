package com.yunke.dy.proto;
public interface DyProto$PushFrameOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract com.yunke.dy.proto.DyProto$HeadersList getHeadersList(int p0);

    public abstract int getHeadersListCount();

    public abstract java.util.List getHeadersListList();

    public abstract long getLogId();

    public abstract long getMethod();

    public abstract com.google.protobuf.ByteString getPayload();

    public abstract String getPayloadEncoding();

    public abstract com.google.protobuf.ByteString getPayloadEncodingBytes();

    public abstract String getPayloadType();

    public abstract com.google.protobuf.ByteString getPayloadTypeBytes();

    public abstract long getSeqId();

    public abstract long getService();
}
