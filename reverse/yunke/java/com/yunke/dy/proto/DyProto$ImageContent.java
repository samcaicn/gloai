package com.yunke.dy.proto;
public final class DyProto$ImageContent extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$ImageContentOrBuilder {
    public static final int ALTERNATIVETEXT_FIELD_NUMBER = 4;
    private static final com.yunke.dy.proto.DyProto$ImageContent DEFAULT_INSTANCE = None;
    public static final int FONTCOLOR_FIELD_NUMBER = 2;
    public static final int LEVEL_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser PARSER;
    private String alternativeText_;
    private String fontColor_;
    private long level_;
    private String name_;

    static DyProto$ImageContent()
    {
        com.yunke.dy.proto.DyProto$ImageContent v0_1 = new com.yunke.dy.proto.DyProto$ImageContent();
        com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$ImageContent, v0_1);
        return;
    }

    private DyProto$ImageContent()
    {
        this.name_ = "";
        this.fontColor_ = "";
        this.alternativeText_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$ImageContent p0)
    {
        p0.clearAlternativeText();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$ImageContent p0)
    {
        p0.clearFontColor();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$ImageContent p0)
    {
        p0.clearLevel();
        return;
    }

    private void clearAlternativeText()
    {
        this.alternativeText_ = com.yunke.dy.proto.DyProto$ImageContent.getDefaultInstance().getAlternativeText();
        return;
    }

    private void clearFontColor()
    {
        this.fontColor_ = com.yunke.dy.proto.DyProto$ImageContent.getDefaultInstance().getFontColor();
        return;
    }

    private void clearLevel()
    {
        this.level_ = 0;
        return;
    }

    private void clearName()
    {
        this.name_ = com.yunke.dy.proto.DyProto$ImageContent.getDefaultInstance().getName();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$ImageContent p0)
    {
        p0.clearName();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$ImageContent p0, String p1)
    {
        p0.setAlternativeText(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$ImageContent p0, com.google.protobuf.ByteString p1)
    {
        p0.setAlternativeTextBytes(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$ImageContent p0, String p1)
    {
        p0.setFontColor(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$ImageContent getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$ImageContent p0, com.google.protobuf.ByteString p1)
    {
        p0.setFontColorBytes(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$ImageContent p0, long p1)
    {
        p0.setLevel(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$ImageContent p0, String p1)
    {
        p0.setName(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$ImageContent p0, com.google.protobuf.ByteString p1)
    {
        p0.setNameBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$ImageContent l()
    {
        return com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$ImageContent$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent$Builder) com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$ImageContent$Builder newBuilder(com.yunke.dy.proto.DyProto$ImageContent p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent$Builder) com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ImageContent parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ImageContent) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE.getParserForType();
    }

    private void setAlternativeText(String p1)
    {
        p1.getClass();
        this.alternativeText_ = p1;
        return;
    }

    private void setAlternativeTextBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.alternativeText_ = p1.toStringUtf8();
        return;
    }

    private void setFontColor(String p1)
    {
        p1.getClass();
        this.fontColor_ = p1;
        return;
    }

    private void setFontColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.fontColor_ = p1.toStringUtf8();
        return;
    }

    private void setLevel(long p1)
    {
        this.level_ = p1;
        return;
    }

    private void setName(String p1)
    {
        p1.getClass();
        this.name_ = p1;
        return;
    }

    private void setNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.name_ = p1.toStringUtf8();
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$ImageContent;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$ImageContent$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE, "      ȈȈȈ", new Object[] {"name_", "fontColor_", "level_", "alternativeText_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$ImageContent.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$ImageContent.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$ImageContent.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$ImageContent.PARSER = v0_2;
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

    public String getAlternativeText()
    {
        return this.alternativeText_;
    }

    public com.google.protobuf.ByteString getAlternativeTextBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.alternativeText_);
    }

    public String getFontColor()
    {
        return this.fontColor_;
    }

    public com.google.protobuf.ByteString getFontColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.fontColor_);
    }

    public long getLevel()
    {
        return this.level_;
    }

    public String getName()
    {
        return this.name_;
    }

    public com.google.protobuf.ByteString getNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.name_);
    }
}
