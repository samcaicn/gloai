package com.yunke.dy.proto;
public interface DyProto$PreMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract String getAa();

    public abstract com.google.protobuf.ByteString getAaBytes();

    public abstract String getAccess();

    public abstract com.google.protobuf.ByteString getAccessBytes();

    public abstract int getAuthType();

    public abstract String getBiz();

    public abstract com.google.protobuf.ByteString getBizBytes();

    public abstract String getBuildNumber();

    public abstract com.google.protobuf.ByteString getBuildNumberBytes();

    public abstract int getCmd();

    public abstract String getDevicePlatform();

    public abstract com.google.protobuf.ByteString getDevicePlatformBytes();

    public abstract com.yunke.dy.proto.DyProto$HeadersList getHeaders(int p0);

    public abstract int getHeadersCount();

    public abstract java.util.List getHeadersList();

    public abstract int getInboxType();

    public abstract int getRefer();

    public abstract String getSdkVersion();

    public abstract com.google.protobuf.ByteString getSdkVersionBytes();

    public abstract com.yunke.dy.proto.DyProto$SendMessageBody getSendMessageBody();

    public abstract int getSequenceId();

    public abstract String getToken();

    public abstract com.google.protobuf.ByteString getTokenBytes();

    public abstract boolean hasSendMessageBody();
}
