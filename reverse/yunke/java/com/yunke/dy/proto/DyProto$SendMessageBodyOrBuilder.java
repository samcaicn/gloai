package com.yunke.dy.proto;
public interface DyProto$SendMessageBodyOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract String getClientMessageId();

    public abstract com.google.protobuf.ByteString getClientMessageIdBytes();

    public abstract String getContent();

    public abstract com.google.protobuf.ByteString getContentBytes();

    public abstract String getConversationId();

    public abstract com.google.protobuf.ByteString getConversationIdBytes();

    public abstract long getConversationShortId();

    public abstract int getConversationType();

    public abstract com.yunke.dy.proto.DyProto$ExtList getExt(int p0);

    public abstract int getExtCount();

    public abstract java.util.List getExtList();

    public abstract int getMessageType();

    public abstract String getTicket();

    public abstract com.google.protobuf.ByteString getTicketBytes();
}
