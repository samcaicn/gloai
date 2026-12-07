package com.yunke.dy.proto;
public final class DyProto$HeadersList extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$HeadersListOrBuilder {
    private static final com.yunke.dy.proto.DyProto$HeadersList DEFAULT_INSTANCE = None;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String key_;
    private String value_;

    static DyProto$HeadersList()
    {
        com.yunke.dy.proto.DyProto$HeadersList v0_1 = new com.yunke.dy.proto.DyProto$HeadersList();
        com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$HeadersList, v0_1);
        return;
    }

    private DyProto$HeadersList()
    {
        this.key_ = "";
        this.value_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$HeadersList p0)
    {
        p0.clearKey();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$HeadersList p0)
    {
        p0.clearValue();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$HeadersList p0, String p1)
    {
        p0.setKey(p1);
        return;
    }

    private void clearKey()
    {
        this.key_ = com.yunke.dy.proto.DyProto$HeadersList.getDefaultInstance().getKey();
        return;
    }

    private void clearValue()
    {
        this.value_ = com.yunke.dy.proto.DyProto$HeadersList.getDefaultInstance().getValue();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$HeadersList p0, com.google.protobuf.ByteString p1)
    {
        p0.setKeyBytes(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$HeadersList p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$HeadersList p0, com.google.protobuf.ByteString p1)
    {
        p0.setValueBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$HeadersList g()
    {
        return com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$HeadersList getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$HeadersList$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList$Builder) com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$HeadersList$Builder newBuilder(com.yunke.dy.proto.DyProto$HeadersList p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList$Builder) com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$HeadersList parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE.getParserForType();
    }

    private void setKey(String p1)
    {
        p1.getClass();
        this.key_ = p1;
        return;
    }

    private void setKeyBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.key_ = p1.toStringUtf8();
        return;
    }

    private void setValue(String p1)
    {
        p1.getClass();
        this.value_ = p1;
        return;
    }

    private void setValueBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.value_ = p1.toStringUtf8();
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$HeadersList;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$HeadersList$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE, "      ȈȈ", new Object[] {"key_", "value_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$HeadersList.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$HeadersList.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$HeadersList.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$HeadersList.PARSER = v0_2;
                    }
                    return v0_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_11 = new UnsupportedOperationException;
                v0_11();
                throw v0_11;
        }
    }

    public String getKey()
    {
        return this.key_;
    }

    public com.google.protobuf.ByteString getKeyBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.key_);
    }

    public String getValue()
    {
        return this.value_;
    }

    public com.google.protobuf.ByteString getValueBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.value_);
    }
}
