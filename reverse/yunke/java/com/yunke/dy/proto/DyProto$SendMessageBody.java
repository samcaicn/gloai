package com.yunke.dy.proto;
public final class DyProto$SendMessageBody extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$SendMessageBodyOrBuilder {
    public static final int CLIENTMESSAGEID_FIELD_NUMBER = 8;
    public static final int CONTENT_FIELD_NUMBER = 4;
    public static final int CONVERSATIONID_FIELD_NUMBER = 1;
    public static final int CONVERSATIONSHORTID_FIELD_NUMBER = 3;
    public static final int CONVERSATIONTYPE_FIELD_NUMBER = 2;
    private static final com.yunke.dy.proto.DyProto$SendMessageBody DEFAULT_INSTANCE = None;
    public static final int EXT_FIELD_NUMBER = 5;
    public static final int MESSAGETYPE_FIELD_NUMBER = 6;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int TICKET_FIELD_NUMBER = 7;
    private String clientMessageId_;
    private String content_;
    private String conversationId_;
    private long conversationShortId_;
    private int conversationType_;
    private com.google.protobuf.Internal$ProtobufList ext_;
    private int messageType_;
    private String ticket_;

    static DyProto$SendMessageBody()
    {
        com.yunke.dy.proto.DyProto$SendMessageBody v0_1 = new com.yunke.dy.proto.DyProto$SendMessageBody();
        com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$SendMessageBody, v0_1);
        return;
    }

    private DyProto$SendMessageBody()
    {
        this.conversationId_ = "";
        this.content_ = "";
        this.ext_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.ticket_ = "";
        this.clientMessageId_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$SendMessageBody p0, Iterable p1)
    {
        p0.addAllExt(p1);
        return;
    }

    private void addAllExt(Iterable p1)
    {
        this.ensureExtIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.ext_);
        return;
    }

    private void addExt(int p1, com.yunke.dy.proto.DyProto$ExtList p2)
    {
        p2.getClass();
        this.ensureExtIsMutable();
        this.ext_.add(p1, p2);
        return;
    }

    private void addExt(com.yunke.dy.proto.DyProto$ExtList p1)
    {
        p1.getClass();
        this.ensureExtIsMutable();
        this.ext_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$SendMessageBody p0, int p1, com.yunke.dy.proto.DyProto$ExtList p2)
    {
        p0.addExt(p1, p2);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$SendMessageBody p0, com.yunke.dy.proto.DyProto$ExtList p1)
    {
        p0.addExt(p1);
        return;
    }

    private void clearClientMessageId()
    {
        this.clientMessageId_ = com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance().getClientMessageId();
        return;
    }

    private void clearContent()
    {
        this.content_ = com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance().getContent();
        return;
    }

    private void clearConversationId()
    {
        this.conversationId_ = com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance().getConversationId();
        return;
    }

    private void clearConversationShortId()
    {
        this.conversationShortId_ = 0;
        return;
    }

    private void clearConversationType()
    {
        this.conversationType_ = 0;
        return;
    }

    private void clearExt()
    {
        this.ext_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearMessageType()
    {
        this.messageType_ = 0;
        return;
    }

    private void clearTicket()
    {
        this.ticket_ = com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance().getTicket();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearClientMessageId();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearContent();
        return;
    }

    private void ensureExtIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.ext_;
        if (!v0_0.isModifiable()) {
            this.ext_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearConversationId();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearConversationShortId();
        return;
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearConversationType();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearExt();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearMessageType();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$SendMessageBody p0)
    {
        p0.clearTicket();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$SendMessageBody p0, int p1)
    {
        p0.removeExt(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$SendMessageBody p0, String p1)
    {
        p0.setClientMessageId(p1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$SendMessageBody p0, com.google.protobuf.ByteString p1)
    {
        p0.setClientMessageIdBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody$Builder) com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody$Builder newBuilder(com.yunke.dy.proto.DyProto$SendMessageBody p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody$Builder) com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$SendMessageBody p0, String p1)
    {
        p0.setContent(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$SendMessageBody p0, com.google.protobuf.ByteString p1)
    {
        p0.setContentBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SendMessageBody parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$SendMessageBody p0, String p1)
    {
        p0.setConversationId(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$SendMessageBody p0, com.google.protobuf.ByteString p1)
    {
        p0.setConversationIdBytes(p1);
        return;
    }

    private void removeExt(int p1)
    {
        this.ensureExtIsMutable();
        this.ext_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$SendMessageBody p0, long p1)
    {
        p0.setConversationShortId(p1);
        return;
    }

    private void setClientMessageId(String p1)
    {
        p1.getClass();
        this.clientMessageId_ = p1;
        return;
    }

    private void setClientMessageIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.clientMessageId_ = p1.toStringUtf8();
        return;
    }

    private void setContent(String p1)
    {
        p1.getClass();
        this.content_ = p1;
        return;
    }

    private void setContentBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.content_ = p1.toStringUtf8();
        return;
    }

    private void setConversationId(String p1)
    {
        p1.getClass();
        this.conversationId_ = p1;
        return;
    }

    private void setConversationIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.conversationId_ = p1.toStringUtf8();
        return;
    }

    private void setConversationShortId(long p1)
    {
        this.conversationShortId_ = p1;
        return;
    }

    private void setConversationType(int p1)
    {
        this.conversationType_ = p1;
        return;
    }

    private void setExt(int p1, com.yunke.dy.proto.DyProto$ExtList p2)
    {
        p2.getClass();
        this.ensureExtIsMutable();
        this.ext_.set(p1, p2);
        return;
    }

    private void setMessageType(int p1)
    {
        this.messageType_ = p1;
        return;
    }

    private void setTicket(String p1)
    {
        p1.getClass();
        this.ticket_ = p1;
        return;
    }

    private void setTicketBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.ticket_ = p1.toStringUtf8();
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$SendMessageBody p0, int p1)
    {
        p0.setConversationType(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$SendMessageBody p0, int p1, com.yunke.dy.proto.DyProto$ExtList p2)
    {
        p0.setExt(p1, p2);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$SendMessageBody p0, int p1)
    {
        p0.setMessageType(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$SendMessageBody p0, String p1)
    {
        p0.setTicket(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$SendMessageBody p0, com.google.protobuf.ByteString p1)
    {
        p0.setTicketBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$SendMessageBody y()
    {
        return com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p10, Object p11, Object p12)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p10.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_9 = new com.yunke.dy.proto.DyProto$SendMessageBody;
                v9_9();
                return v9_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_8 = new com.yunke.dy.proto.DyProto$SendMessageBody$Builder;
                v9_8(0);
                return v9_8;
            case 3:
                String v2 = "conversationShortId_";
                String v4 = "ext_";
                String v6 = "messageType_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE, "     ȈȈȈȈ", new Object[] {"conversationId_", "clientMessageId_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_1 = com.yunke.dy.proto.DyProto$SendMessageBody.PARSER;
                if (v9_1 != null) {
                    return v9_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_2 = com.yunke.dy.proto.DyProto$SendMessageBody.PARSER;
                    if (v9_2 == null) {
                        v9_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v9_2(com.yunke.dy.proto.DyProto$SendMessageBody.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$SendMessageBody.PARSER = v9_2;
                    }
                    return v9_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_10 = new UnsupportedOperationException;
                v9_10();
                throw v9_10;
        }
    }

    public String getClientMessageId()
    {
        return this.clientMessageId_;
    }

    public com.google.protobuf.ByteString getClientMessageIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.clientMessageId_);
    }

    public String getContent()
    {
        return this.content_;
    }

    public com.google.protobuf.ByteString getContentBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.content_);
    }

    public String getConversationId()
    {
        return this.conversationId_;
    }

    public com.google.protobuf.ByteString getConversationIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.conversationId_);
    }

    public long getConversationShortId()
    {
        return this.conversationShortId_;
    }

    public int getConversationType()
    {
        return this.conversationType_;
    }

    public com.yunke.dy.proto.DyProto$ExtList getExt(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$ExtList) this.ext_.get(p1));
    }

    public int getExtCount()
    {
        return this.ext_.size();
    }

    public java.util.List getExtList()
    {
        return this.ext_;
    }

    public com.yunke.dy.proto.DyProto$ExtListOrBuilder getExtOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$ExtListOrBuilder) this.ext_.get(p1));
    }

    public java.util.List getExtOrBuilderList()
    {
        return this.ext_;
    }

    public int getMessageType()
    {
        return this.messageType_;
    }

    public String getTicket()
    {
        return this.ticket_;
    }

    public com.google.protobuf.ByteString getTicketBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.ticket_);
    }
}
