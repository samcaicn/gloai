package com.yunke.dy.proto;
public final class DyProto$TextEffectDetail extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextEffectDetailOrBuilder {
    public static final int BACKGROUND_FIELD_NUMBER = 3;
    private static final com.yunke.dy.proto.DyProto$TextEffectDetail DEFAULT_INSTANCE = None;
    public static final int DURATION_FIELD_NUMBER = 5;
    public static final int HEIGHT_FIELD_NUMBER = 9;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int SHADOWCOLOR_FIELD_NUMBER = 13;
    public static final int SHADOWDX_FIELD_NUMBER = 10;
    public static final int SHADOWDY_FIELD_NUMBER = 11;
    public static final int SHADOWRADIUS_FIELD_NUMBER = 12;
    public static final int START_FIELD_NUMBER = 4;
    public static final int STROKECOLOR_FIELD_NUMBER = 14;
    public static final int STROKEWIDTH_FIELD_NUMBER = 15;
    public static final int TEXTFONTSIZE_FIELD_NUMBER = 2;
    public static final int TEXT_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 8;
    public static final int X_FIELD_NUMBER = 6;
    public static final int Y_FIELD_NUMBER = 7;
    private com.yunke.dy.proto.DyProto$Image background_;
    private int bitField0_;
    private int duration_;
    private int height_;
    private String shadowColor_;
    private int shadowDx_;
    private int shadowDy_;
    private int shadowRadius_;
    private int start_;
    private String strokeColor_;
    private int strokeWidth_;
    private int textFontSize_;
    private com.yunke.dy.proto.DyProto$Text text_;
    private int width_;
    private int x_;
    private int y_;

    static DyProto$TextEffectDetail()
    {
        com.yunke.dy.proto.DyProto$TextEffectDetail v0_1 = new com.yunke.dy.proto.DyProto$TextEffectDetail();
        com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextEffectDetail, v0_1);
        return;
    }

    private DyProto$TextEffectDetail()
    {
        this.shadowColor_ = "";
        this.strokeColor_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$TextEffectDetail p0, String p1)
    {
        p0.setStrokeColor(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.google.protobuf.ByteString p1)
    {
        p0.setStrokeColorBytes(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setStrokeWidth(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.setText(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setTextFontSize(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setWidth(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setX(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setY(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextEffectDetail I()
    {
        return com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearBackground();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearDuration();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearHeight();
        return;
    }

    private void clearBackground()
    {
        this.background_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearDuration()
    {
        this.duration_ = 0;
        return;
    }

    private void clearHeight()
    {
        this.height_ = 0;
        return;
    }

    private void clearShadowColor()
    {
        this.shadowColor_ = com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance().getShadowColor();
        return;
    }

    private void clearShadowDx()
    {
        this.shadowDx_ = 0;
        return;
    }

    private void clearShadowDy()
    {
        this.shadowDy_ = 0;
        return;
    }

    private void clearShadowRadius()
    {
        this.shadowRadius_ = 0;
        return;
    }

    private void clearStart()
    {
        this.start_ = 0;
        return;
    }

    private void clearStrokeColor()
    {
        this.strokeColor_ = com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance().getStrokeColor();
        return;
    }

    private void clearStrokeWidth()
    {
        this.strokeWidth_ = 0;
        return;
    }

    private void clearText()
    {
        this.text_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearTextFontSize()
    {
        this.textFontSize_ = 0;
        return;
    }

    private void clearWidth()
    {
        this.width_ = 0;
        return;
    }

    private void clearX()
    {
        this.x_ = 0;
        return;
    }

    private void clearY()
    {
        this.y_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearShadowColor();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearShadowDx();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearShadowDy();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearShadowRadius();
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearStart();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearStrokeColor();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearStrokeWidth();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearText();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearTextFontSize();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearWidth();
        return;
    }

    private void mergeBackground(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.background_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.background_ = p3;
        } else {
            this.background_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.background_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergeText(com.yunke.dy.proto.DyProto$Text p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Text$Builder v0_0 = this.text_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Text.getDefaultInstance())) {
            this.text_ = p3;
        } else {
            this.text_ = ((com.yunke.dy.proto.DyProto$Text) ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.newBuilder(this.text_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearX();
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail$Builder) com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail$Builder newBuilder(com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail$Builder) com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$TextEffectDetail p0)
    {
        p0.clearY();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBackground(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffectDetail parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffectDetail) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.mergeText(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBackground(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setDuration(p1);
        return;
    }

    private void setBackground(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.background_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setDuration(int p1)
    {
        this.duration_ = p1;
        return;
    }

    private void setHeight(int p1)
    {
        this.height_ = p1;
        return;
    }

    private void setShadowColor(String p1)
    {
        p1.getClass();
        this.shadowColor_ = p1;
        return;
    }

    private void setShadowColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.shadowColor_ = p1.toStringUtf8();
        return;
    }

    private void setShadowDx(int p1)
    {
        this.shadowDx_ = p1;
        return;
    }

    private void setShadowDy(int p1)
    {
        this.shadowDy_ = p1;
        return;
    }

    private void setShadowRadius(int p1)
    {
        this.shadowRadius_ = p1;
        return;
    }

    private void setStart(int p1)
    {
        this.start_ = p1;
        return;
    }

    private void setStrokeColor(String p1)
    {
        p1.getClass();
        this.strokeColor_ = p1;
        return;
    }

    private void setStrokeColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.strokeColor_ = p1.toStringUtf8();
        return;
    }

    private void setStrokeWidth(int p1)
    {
        this.strokeWidth_ = p1;
        return;
    }

    private void setText(com.yunke.dy.proto.DyProto$Text p1)
    {
        p1.getClass();
        this.text_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setTextFontSize(int p1)
    {
        this.textFontSize_ = p1;
        return;
    }

    private void setWidth(int p1)
    {
        this.width_ = p1;
        return;
    }

    private void setX(int p1)
    {
        this.x_ = p1;
        return;
    }

    private void setY(int p1)
    {
        this.y_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setHeight(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$TextEffectDetail p0, String p1)
    {
        p0.setShadowColor(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$TextEffectDetail p0, com.google.protobuf.ByteString p1)
    {
        p0.setShadowColorBytes(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setShadowDx(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setShadowDy(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setShadowRadius(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$TextEffectDetail p0, int p1)
    {
        p0.setStart(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p19, Object p20, Object p21)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p19.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$TextEffectDetail();
            case 2:
                return new com.yunke.dy.proto.DyProto$TextEffectDetail$Builder(0);
            case 3:
                String v4 = "textFontSize_";
                String v6 = "start_";
                String v8 = "x_";
                String v10 = "width_";
                String v12 = "shadowDx_";
                String v14 = "shadowRadius_";
                String v16 = "strokeColor_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE, "     ဉ ဉ\t\n\rȈȈ", new Object[] {"bitField0_", "strokeWidth_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextEffectDetail.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextEffectDetail.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$TextEffectDetail.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextEffectDetail.PARSER = v0_2;
                    }
                    return v0_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public com.yunke.dy.proto.DyProto$Image getBackground()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.background_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public int getDuration()
    {
        return this.duration_;
    }

    public int getHeight()
    {
        return this.height_;
    }

    public String getShadowColor()
    {
        return this.shadowColor_;
    }

    public com.google.protobuf.ByteString getShadowColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.shadowColor_);
    }

    public int getShadowDx()
    {
        return this.shadowDx_;
    }

    public int getShadowDy()
    {
        return this.shadowDy_;
    }

    public int getShadowRadius()
    {
        return this.shadowRadius_;
    }

    public int getStart()
    {
        return this.start_;
    }

    public String getStrokeColor()
    {
        return this.strokeColor_;
    }

    public com.google.protobuf.ByteString getStrokeColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.strokeColor_);
    }

    public int getStrokeWidth()
    {
        return this.strokeWidth_;
    }

    public com.yunke.dy.proto.DyProto$Text getText()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = this.text_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Text.getDefaultInstance();
        }
        return v0_1;
    }

    public int getTextFontSize()
    {
        return this.textFontSize_;
    }

    public int getWidth()
    {
        return this.width_;
    }

    public int getX()
    {
        return this.x_;
    }

    public int getY()
    {
        return this.y_;
    }

    public boolean hasBackground()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasText()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
