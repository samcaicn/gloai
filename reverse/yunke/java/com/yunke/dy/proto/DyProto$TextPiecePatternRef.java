package com.yunke.dy.proto;
public final class DyProto$TextPiecePatternRef extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextPiecePatternRefOrBuilder {
    public static final int DEFAULTPATTERN_FIELD_NUMBER = 2;
    private static final com.yunke.dy.proto.DyProto$TextPiecePatternRef DEFAULT_INSTANCE = None;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser PARSER;
    private String defaultPattern_;
    private String key_;

    static DyProto$TextPiecePatternRef()
    {
        com.yunke.dy.proto.DyProto$TextPiecePatternRef v0_1 = new com.yunke.dy.proto.DyProto$TextPiecePatternRef();
        com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextPiecePatternRef, v0_1);
        return;
    }

    private DyProto$TextPiecePatternRef()
    {
        this.key_ = "";
        this.defaultPattern_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0)
    {
        p0.clearDefaultPattern();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0)
    {
        p0.clearKey();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0, String p1)
    {
        p0.setDefaultPattern(p1);
        return;
    }

    private void clearDefaultPattern()
    {
        this.defaultPattern_ = com.yunke.dy.proto.DyProto$TextPiecePatternRef.getDefaultInstance().getDefaultPattern();
        return;
    }

    private void clearKey()
    {
        this.key_ = com.yunke.dy.proto.DyProto$TextPiecePatternRef.getDefaultInstance().getKey();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0, com.google.protobuf.ByteString p1)
    {
        p0.setDefaultPatternBytes(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0, String p1)
    {
        p0.setKey(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$TextPiecePatternRef p0, com.google.protobuf.ByteString p1)
    {
        p0.setKeyBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextPiecePatternRef g()
    {
        return com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder) com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder newBuilder(com.yunke.dy.proto.DyProto$TextPiecePatternRef p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder) com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiecePatternRef parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE.getParserForType();
    }

    private void setDefaultPattern(String p1)
    {
        p1.getClass();
        this.defaultPattern_ = p1;
        return;
    }

    private void setDefaultPatternBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.defaultPattern_ = p1.toStringUtf8();
        return;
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

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$TextPiecePatternRef;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE, "      ȈȈ", new Object[] {"key_", "defaultPattern_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextPiecePatternRef.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextPiecePatternRef.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$TextPiecePatternRef.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextPiecePatternRef.PARSER = v0_2;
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

    public String getDefaultPattern()
    {
        return this.defaultPattern_;
    }

    public com.google.protobuf.ByteString getDefaultPatternBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.defaultPattern_);
    }

    public String getKey()
    {
        return this.key_;
    }

    public com.google.protobuf.ByteString getKeyBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.key_);
    }
}
