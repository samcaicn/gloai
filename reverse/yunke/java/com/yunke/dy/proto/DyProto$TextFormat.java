package com.yunke.dy.proto;
public final class DyProto$TextFormat extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextFormatOrBuilder {
    public static final int BOLD_FIELD_NUMBER = 2;
    public static final int COLOR_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$TextFormat DEFAULT_INSTANCE = None;
    public static final int FONTSIZE_FIELD_NUMBER = 6;
    public static final int ITALICANGLE_FIELD_NUMBER = 5;
    public static final int ITALIC_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int USEHEIGHLIGHTCOLOR_FIELD_NUMBER = 7;
    public static final int USEREMOTECLOR_FIELD_NUMBER = 8;
    public static final int WEIGHT_FIELD_NUMBER = 4;
    private boolean bold_;
    private String color_;
    private int fontSize_;
    private int italicAngle_;
    private boolean italic_;
    private boolean useHeighLightColor_;
    private boolean useRemoteClor_;
    private int weight_;

    static DyProto$TextFormat()
    {
        com.yunke.dy.proto.DyProto$TextFormat v0_1 = new com.yunke.dy.proto.DyProto$TextFormat();
        com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextFormat, v0_1);
        return;
    }

    private DyProto$TextFormat()
    {
        this.color_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearBold();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearColor();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearFontSize();
        return;
    }

    private void clearBold()
    {
        this.bold_ = 0;
        return;
    }

    private void clearColor()
    {
        this.color_ = com.yunke.dy.proto.DyProto$TextFormat.getDefaultInstance().getColor();
        return;
    }

    private void clearFontSize()
    {
        this.fontSize_ = 0;
        return;
    }

    private void clearItalic()
    {
        this.italic_ = 0;
        return;
    }

    private void clearItalicAngle()
    {
        this.italicAngle_ = 0;
        return;
    }

    private void clearUseHeighLightColor()
    {
        this.useHeighLightColor_ = 0;
        return;
    }

    private void clearUseRemoteClor()
    {
        this.useRemoteClor_ = 0;
        return;
    }

    private void clearWeight()
    {
        this.weight_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearItalic();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearItalicAngle();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearUseHeighLightColor();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearUseRemoteClor();
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextFormat getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$TextFormat p0)
    {
        p0.clearWeight();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$TextFormat p0, boolean p1)
    {
        p0.setBold(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$TextFormat p0, String p1)
    {
        p0.setColor(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$TextFormat p0, com.google.protobuf.ByteString p1)
    {
        p0.setColorBytes(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$TextFormat p0, int p1)
    {
        p0.setFontSize(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$TextFormat p0, boolean p1)
    {
        p0.setItalic(p1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$TextFormat p0, int p1)
    {
        p0.setItalicAngle(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextFormat$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat$Builder) com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextFormat$Builder newBuilder(com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat$Builder) com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$TextFormat p0, boolean p1)
    {
        p0.setUseHeighLightColor(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$TextFormat p0, boolean p1)
    {
        p0.setUseRemoteClor(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextFormat parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextFormat) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$TextFormat p0, int p1)
    {
        p0.setWeight(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextFormat r()
    {
        return com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE;
    }

    private void setBold(boolean p1)
    {
        this.bold_ = p1;
        return;
    }

    private void setColor(String p1)
    {
        p1.getClass();
        this.color_ = p1;
        return;
    }

    private void setColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.color_ = p1.toStringUtf8();
        return;
    }

    private void setFontSize(int p1)
    {
        this.fontSize_ = p1;
        return;
    }

    private void setItalic(boolean p1)
    {
        this.italic_ = p1;
        return;
    }

    private void setItalicAngle(int p1)
    {
        this.italicAngle_ = p1;
        return;
    }

    private void setUseHeighLightColor(boolean p1)
    {
        this.useHeighLightColor_ = p1;
        return;
    }

    private void setUseRemoteClor(boolean p1)
    {
        this.useRemoteClor_ = p1;
        return;
    }

    private void setWeight(int p1)
    {
        this.weight_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p9, Object p10, Object p11)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p9.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_9 = new com.yunke.dy.proto.DyProto$TextFormat;
                v8_9();
                return v8_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_8 = new com.yunke.dy.proto.DyProto$TextFormat$Builder;
                v8_8(0);
                return v8_8;
            case 3:
                String v2 = "italic_";
                String v4 = "italicAngle_";
                String v6 = "useHeighLightColor_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE, "      Ȉ", new Object[] {"color_", "useRemoteClor_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_1 = com.yunke.dy.proto.DyProto$TextFormat.PARSER;
                if (v8_1 != null) {
                    return v8_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_2 = com.yunke.dy.proto.DyProto$TextFormat.PARSER;
                    if (v8_2 == null) {
                        v8_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v8_2(com.yunke.dy.proto.DyProto$TextFormat.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextFormat.PARSER = v8_2;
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

    public boolean getBold()
    {
        return this.bold_;
    }

    public String getColor()
    {
        return this.color_;
    }

    public com.google.protobuf.ByteString getColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.color_);
    }

    public int getFontSize()
    {
        return this.fontSize_;
    }

    public boolean getItalic()
    {
        return this.italic_;
    }

    public int getItalicAngle()
    {
        return this.italicAngle_;
    }

    public boolean getUseHeighLightColor()
    {
        return this.useHeighLightColor_;
    }

    public boolean getUseRemoteClor()
    {
        return this.useRemoteClor_;
    }

    public int getWeight()
    {
        return this.weight_;
    }
}
