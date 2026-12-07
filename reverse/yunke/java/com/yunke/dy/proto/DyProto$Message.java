package com.yunke.dy.proto;
public final class DyProto$Message extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$MessageOrBuilder {
    private static final com.yunke.dy.proto.DyProto$Message DEFAULT_INSTANCE = None;
    public static final int METHOD_FIELD_NUMBER = 1;
    public static final int MSGID_FIELD_NUMBER = 3;
    public static final int MSGTYPE_FIELD_NUMBER = 4;
    public static final int NEEDWRDSSTORE_FIELD_NUMBER = 6;
    public static final int OFFSET_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    public static final int WRDSSUBKEY_FIELD_NUMBER = 8;
    public static final int WRDSVERSION_FIELD_NUMBER = 7;
    private String method_;
    private long msgId_;
    private int msgType_;
    private boolean needWrdsStore_;
    private long offset_;
    private com.google.protobuf.ByteString payload_;
    private String wrdsSubKey_;
    private long wrdsVersion_;

    static DyProto$Message()
    {
        com.yunke.dy.proto.DyProto$Message v0_1 = new com.yunke.dy.proto.DyProto$Message();
        com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Message, v0_1);
        return;
    }

    private DyProto$Message()
    {
        this.method_ = "";
        this.payload_ = com.google.protobuf.ByteString.EMPTY;
        this.wrdsSubKey_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearMethod();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearMsgId();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearMsgType();
        return;
    }

    private void clearMethod()
    {
        this.method_ = com.yunke.dy.proto.DyProto$Message.getDefaultInstance().getMethod();
        return;
    }

    private void clearMsgId()
    {
        this.msgId_ = 0;
        return;
    }

    private void clearMsgType()
    {
        this.msgType_ = 0;
        return;
    }

    private void clearNeedWrdsStore()
    {
        this.needWrdsStore_ = 0;
        return;
    }

    private void clearOffset()
    {
        this.offset_ = 0;
        return;
    }

    private void clearPayload()
    {
        this.payload_ = com.yunke.dy.proto.DyProto$Message.getDefaultInstance().getPayload();
        return;
    }

    private void clearWrdsSubKey()
    {
        this.wrdsSubKey_ = com.yunke.dy.proto.DyProto$Message.getDefaultInstance().getWrdsSubKey();
        return;
    }

    private void clearWrdsVersion()
    {
        this.wrdsVersion_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearNeedWrdsStore();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearOffset();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearPayload();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearWrdsSubKey();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Message getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Message p0)
    {
        p0.clearWrdsVersion();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Message p0, String p1)
    {
        p0.setMethod(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Message p0, com.google.protobuf.ByteString p1)
    {
        p0.setMethodBytes(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Message p0, long p1)
    {
        p0.setMsgId(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Message p0, int p1)
    {
        p0.setMsgType(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Message p0, boolean p1)
    {
        p0.setNeedWrdsStore(p1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Message p0, long p1)
    {
        p0.setOffset(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Message$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Message$Builder) com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Message$Builder newBuilder(com.yunke.dy.proto.DyProto$Message p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message$Builder) com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Message p0, com.google.protobuf.ByteString p1)
    {
        p0.setPayload(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$Message p0, String p1)
    {
        p0.setWrdsSubKey(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Message parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Message parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Message) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$Message p0, com.google.protobuf.ByteString p1)
    {
        p0.setWrdsSubKeyBytes(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$Message p0, long p1)
    {
        p0.setWrdsVersion(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Message s()
    {
        return com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE;
    }

    private void setMethod(String p1)
    {
        p1.getClass();
        this.method_ = p1;
        return;
    }

    private void setMethodBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.method_ = p1.toStringUtf8();
        return;
    }

    private void setMsgId(long p1)
    {
        this.msgId_ = p1;
        return;
    }

    private void setMsgType(int p1)
    {
        this.msgType_ = p1;
        return;
    }

    private void setNeedWrdsStore(boolean p1)
    {
        this.needWrdsStore_ = p1;
        return;
    }

    private void setOffset(long p1)
    {
        this.offset_ = p1;
        return;
    }

    private void setPayload(com.google.protobuf.ByteString p1)
    {
        p1.getClass();
        this.payload_ = p1;
        return;
    }

    private void setWrdsSubKey(String p1)
    {
        p1.getClass();
        this.wrdsSubKey_ = p1;
        return;
    }

    private void setWrdsSubKeyBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.wrdsSubKey_ = p1.toStringUtf8();
        return;
    }

    private void setWrdsVersion(long p1)
    {
        this.wrdsVersion_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p9, Object p10, Object p11)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p9.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_9 = new com.yunke.dy.proto.DyProto$Message;
                v8_9();
                return v8_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_8 = new com.yunke.dy.proto.DyProto$Message$Builder;
                v8_8(0);
                return v8_8;
            case 3:
                String v2 = "msgId_";
                String v4 = "offset_";
                String v6 = "wrdsVersion_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE, "      Ȉ\nȈ", new Object[] {"method_", "wrdsSubKey_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_1 = com.yunke.dy.proto.DyProto$Message.PARSER;
                if (v8_1 != null) {
                    return v8_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_2 = com.yunke.dy.proto.DyProto$Message.PARSER;
                    if (v8_2 == null) {
                        v8_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v8_2(com.yunke.dy.proto.DyProto$Message.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Message.PARSER = v8_2;
                    }
                    return v8_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_10 = new UnsupportedOperationException;
                v8_10();
                throw v8_10;
        }
    }

    public String getMethod()
    {
        return this.method_;
    }

    public com.google.protobuf.ByteString getMethodBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.method_);
    }

    public long getMsgId()
    {
        return this.msgId_;
    }

    public int getMsgType()
    {
        return this.msgType_;
    }

    public boolean getNeedWrdsStore()
    {
        return this.needWrdsStore_;
    }

    public long getOffset()
    {
        return this.offset_;
    }

    public com.google.protobuf.ByteString getPayload()
    {
        return this.payload_;
    }

    public String getWrdsSubKey()
    {
        return this.wrdsSubKey_;
    }

    public com.google.protobuf.ByteString getWrdsSubKeyBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.wrdsSubKey_);
    }

    public long getWrdsVersion()
    {
        return this.wrdsVersion_;
    }
}
