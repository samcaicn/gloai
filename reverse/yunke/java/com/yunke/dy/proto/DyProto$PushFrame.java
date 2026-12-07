package com.yunke.dy.proto;
public final class DyProto$PushFrame extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$PushFrameOrBuilder {
    private static final com.yunke.dy.proto.DyProto$PushFrame DEFAULT_INSTANCE = None;
    public static final int HEADERSLIST_FIELD_NUMBER = 5;
    public static final int LOGID_FIELD_NUMBER = 2;
    public static final int METHOD_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PAYLOADENCODING_FIELD_NUMBER = 6;
    public static final int PAYLOADTYPE_FIELD_NUMBER = 7;
    public static final int PAYLOAD_FIELD_NUMBER = 8;
    public static final int SEQID_FIELD_NUMBER = 1;
    public static final int SERVICE_FIELD_NUMBER = 3;
    private com.google.protobuf.Internal$ProtobufList headersList_;
    private long logId_;
    private long method_;
    private String payloadEncoding_;
    private String payloadType_;
    private com.google.protobuf.ByteString payload_;
    private long seqId_;
    private long service_;

    static DyProto$PushFrame()
    {
        com.yunke.dy.proto.DyProto$PushFrame v0_1 = new com.yunke.dy.proto.DyProto$PushFrame();
        com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$PushFrame, v0_1);
        return;
    }

    private DyProto$PushFrame()
    {
        this.headersList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.payloadEncoding_ = "";
        this.payloadType_ = "";
        this.payload_ = com.google.protobuf.ByteString.EMPTY;
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$PushFrame p0, Iterable p1)
    {
        p0.addAllHeadersList(p1);
        return;
    }

    private void addAllHeadersList(Iterable p1)
    {
        this.ensureHeadersListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.headersList_);
        return;
    }

    private void addHeadersList(int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p2.getClass();
        this.ensureHeadersListIsMutable();
        this.headersList_.add(p1, p2);
        return;
    }

    private void addHeadersList(com.yunke.dy.proto.DyProto$HeadersList p1)
    {
        p1.getClass();
        this.ensureHeadersListIsMutable();
        this.headersList_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$PushFrame p0, int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p0.addHeadersList(p1, p2);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$PushFrame p0, com.yunke.dy.proto.DyProto$HeadersList p1)
    {
        p0.addHeadersList(p1);
        return;
    }

    private void clearHeadersList()
    {
        this.headersList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearLogId()
    {
        this.logId_ = 0;
        return;
    }

    private void clearMethod()
    {
        this.method_ = 0;
        return;
    }

    private void clearPayload()
    {
        this.payload_ = com.yunke.dy.proto.DyProto$PushFrame.getDefaultInstance().getPayload();
        return;
    }

    private void clearPayloadEncoding()
    {
        this.payloadEncoding_ = com.yunke.dy.proto.DyProto$PushFrame.getDefaultInstance().getPayloadEncoding();
        return;
    }

    private void clearPayloadType()
    {
        this.payloadType_ = com.yunke.dy.proto.DyProto$PushFrame.getDefaultInstance().getPayloadType();
        return;
    }

    private void clearSeqId()
    {
        this.seqId_ = 0;
        return;
    }

    private void clearService()
    {
        this.service_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearHeadersList();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearLogId();
        return;
    }

    private void ensureHeadersListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.headersList_;
        if (!v0_0.isModifiable()) {
            this.headersList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearMethod();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearPayload();
        return;
    }

    public static com.yunke.dy.proto.DyProto$PushFrame getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearPayloadEncoding();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearPayloadType();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearSeqId();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$PushFrame p0)
    {
        p0.clearService();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$PushFrame p0, int p1)
    {
        p0.removeHeadersList(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$PushFrame p0, int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p0.setHeadersList(p1, p2);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$PushFrame p0, long p1)
    {
        p0.setLogId(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PushFrame$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame$Builder) com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$PushFrame$Builder newBuilder(com.yunke.dy.proto.DyProto$PushFrame p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame$Builder) com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$PushFrame p0, long p1)
    {
        p0.setMethod(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$PushFrame p0, com.google.protobuf.ByteString p1)
    {
        p0.setPayload(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PushFrame parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$PushFrame p0, String p1)
    {
        p0.setPayloadEncoding(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$PushFrame p0, com.google.protobuf.ByteString p1)
    {
        p0.setPayloadEncodingBytes(p1);
        return;
    }

    private void removeHeadersList(int p1)
    {
        this.ensureHeadersListIsMutable();
        this.headersList_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$PushFrame p0, String p1)
    {
        p0.setPayloadType(p1);
        return;
    }

    private void setHeadersList(int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p2.getClass();
        this.ensureHeadersListIsMutable();
        this.headersList_.set(p1, p2);
        return;
    }

    private void setLogId(long p1)
    {
        this.logId_ = p1;
        return;
    }

    private void setMethod(long p1)
    {
        this.method_ = p1;
        return;
    }

    private void setPayload(com.google.protobuf.ByteString p1)
    {
        p1.getClass();
        this.payload_ = p1;
        return;
    }

    private void setPayloadEncoding(String p1)
    {
        p1.getClass();
        this.payloadEncoding_ = p1;
        return;
    }

    private void setPayloadEncodingBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.payloadEncoding_ = p1.toStringUtf8();
        return;
    }

    private void setPayloadType(String p1)
    {
        p1.getClass();
        this.payloadType_ = p1;
        return;
    }

    private void setPayloadTypeBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.payloadType_ = p1.toStringUtf8();
        return;
    }

    private void setSeqId(long p1)
    {
        this.seqId_ = p1;
        return;
    }

    private void setService(long p1)
    {
        this.service_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$PushFrame p0, com.google.protobuf.ByteString p1)
    {
        p0.setPayloadTypeBytes(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$PushFrame p0, long p1)
    {
        p0.setSeqId(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$PushFrame p0, long p1)
    {
        p0.setService(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$PushFrame w()
    {
        return com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p10, Object p11, Object p12)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p10.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_9 = new com.yunke.dy.proto.DyProto$PushFrame;
                v9_9();
                return v9_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_8 = new com.yunke.dy.proto.DyProto$PushFrame$Builder;
                v9_8(0);
                return v9_8;
            case 3:
                String v2 = "service_";
                String v4 = "headersList_";
                String v6 = "payloadEncoding_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE, "     ȈȈ\n", new Object[] {"seqId_", "payload_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_1 = com.yunke.dy.proto.DyProto$PushFrame.PARSER;
                if (v9_1 != null) {
                    return v9_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_2 = com.yunke.dy.proto.DyProto$PushFrame.PARSER;
                    if (v9_2 == null) {
                        v9_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v9_2(com.yunke.dy.proto.DyProto$PushFrame.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$PushFrame.PARSER = v9_2;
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

    public com.yunke.dy.proto.DyProto$HeadersList getHeadersList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.headersList_.get(p1));
    }

    public int getHeadersListCount()
    {
        return this.headersList_.size();
    }

    public java.util.List getHeadersListList()
    {
        return this.headersList_;
    }

    public com.yunke.dy.proto.DyProto$HeadersListOrBuilder getHeadersListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersListOrBuilder) this.headersList_.get(p1));
    }

    public java.util.List getHeadersListOrBuilderList()
    {
        return this.headersList_;
    }

    public long getLogId()
    {
        return this.logId_;
    }

    public long getMethod()
    {
        return this.method_;
    }

    public com.google.protobuf.ByteString getPayload()
    {
        return this.payload_;
    }

    public String getPayloadEncoding()
    {
        return this.payloadEncoding_;
    }

    public com.google.protobuf.ByteString getPayloadEncodingBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.payloadEncoding_);
    }

    public String getPayloadType()
    {
        return this.payloadType_;
    }

    public com.google.protobuf.ByteString getPayloadTypeBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.payloadType_);
    }

    public long getSeqId()
    {
        return this.seqId_;
    }

    public long getService()
    {
        return this.service_;
    }
}
