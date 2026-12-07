package com.yunke.dy.proto;
public final class DyProto$TextPiece extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextPieceOrBuilder {
    private static final com.yunke.dy.proto.DyProto$TextPiece DEFAULT_INSTANCE = None;
    public static final int FORMAT_FIELD_NUMBER = 2;
    public static final int GIFTVALUE_FIELD_NUMBER = 5;
    public static final int HEARTVALUE_FIELD_NUMBER = 6;
    public static final int IMAGEVALUE_FIELD_NUMBER = 8;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PATTERNREFVALUE_FIELD_NUMBER = 7;
    public static final int STRINGVALUE_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int USERVALUE_FIELD_NUMBER = 4;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$TextFormat format_;
    private com.yunke.dy.proto.DyProto$TextPieceGift giftValue_;
    private com.yunke.dy.proto.DyProto$TextPieceHeart heartValue_;
    private com.yunke.dy.proto.DyProto$TextPieceImage imageValue_;
    private com.yunke.dy.proto.DyProto$TextPiecePatternRef patternRefValue_;
    private String stringValue_;
    private boolean type_;
    private com.yunke.dy.proto.DyProto$TextPieceUser userValue_;

    static DyProto$TextPiece()
    {
        com.yunke.dy.proto.DyProto$TextPiece v0_1 = new com.yunke.dy.proto.DyProto$TextPiece();
        com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextPiece, v0_1);
        return;
    }

    private DyProto$TextPiece()
    {
        this.stringValue_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearFormat();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearGiftValue();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearHeartValue();
        return;
    }

    private void clearFormat()
    {
        this.format_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearGiftValue()
    {
        this.giftValue_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearHeartValue()
    {
        this.heartValue_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearImageValue()
    {
        this.imageValue_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearPatternRefValue()
    {
        this.patternRefValue_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearStringValue()
    {
        this.stringValue_ = com.yunke.dy.proto.DyProto$TextPiece.getDefaultInstance().getStringValue();
        return;
    }

    private void clearType()
    {
        this.type_ = 0;
        return;
    }

    private void clearUserValue()
    {
        this.userValue_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearImageValue();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearPatternRefValue();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearStringValue();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearType();
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPiece getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$TextPiece p0)
    {
        p0.clearUserValue();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p0.mergeFormat(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceGift p1)
    {
        p0.mergeGiftValue(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceHeart p1)
    {
        p0.mergeHeartValue(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceImage p1)
    {
        p0.mergeImageValue(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPiecePatternRef p1)
    {
        p0.mergePatternRefValue(p1);
        return;
    }

    private void mergeFormat(com.yunke.dy.proto.DyProto$TextFormat p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextFormat$Builder v0_0 = this.format_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextFormat.getDefaultInstance())) {
            this.format_ = p3;
        } else {
            this.format_ = ((com.yunke.dy.proto.DyProto$TextFormat) ((com.yunke.dy.proto.DyProto$TextFormat$Builder) com.yunke.dy.proto.DyProto$TextFormat.newBuilder(this.format_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeGiftValue(com.yunke.dy.proto.DyProto$TextPieceGift p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextPieceGift$Builder v0_0 = this.giftValue_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextPieceGift.getDefaultInstance())) {
            this.giftValue_ = p3;
        } else {
            this.giftValue_ = ((com.yunke.dy.proto.DyProto$TextPieceGift) ((com.yunke.dy.proto.DyProto$TextPieceGift$Builder) com.yunke.dy.proto.DyProto$TextPieceGift.newBuilder(this.giftValue_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeHeartValue(com.yunke.dy.proto.DyProto$TextPieceHeart p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextPieceHeart$Builder v0_0 = this.heartValue_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextPieceHeart.getDefaultInstance())) {
            this.heartValue_ = p3;
        } else {
            this.heartValue_ = ((com.yunke.dy.proto.DyProto$TextPieceHeart) ((com.yunke.dy.proto.DyProto$TextPieceHeart$Builder) com.yunke.dy.proto.DyProto$TextPieceHeart.newBuilder(this.heartValue_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeImageValue(com.yunke.dy.proto.DyProto$TextPieceImage p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextPieceImage$Builder v0_0 = this.imageValue_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextPieceImage.getDefaultInstance())) {
            this.imageValue_ = p3;
        } else {
            this.imageValue_ = ((com.yunke.dy.proto.DyProto$TextPieceImage) ((com.yunke.dy.proto.DyProto$TextPieceImage$Builder) com.yunke.dy.proto.DyProto$TextPieceImage.newBuilder(this.imageValue_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void mergePatternRefValue(com.yunke.dy.proto.DyProto$TextPiecePatternRef p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder v0_0 = this.patternRefValue_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextPiecePatternRef.getDefaultInstance())) {
            this.patternRefValue_ = p3;
        } else {
            this.patternRefValue_ = ((com.yunke.dy.proto.DyProto$TextPiecePatternRef) ((com.yunke.dy.proto.DyProto$TextPiecePatternRef$Builder) com.yunke.dy.proto.DyProto$TextPiecePatternRef.newBuilder(this.patternRefValue_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void mergeUserValue(com.yunke.dy.proto.DyProto$TextPieceUser p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextPieceUser$Builder v0_0 = this.userValue_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextPieceUser.getDefaultInstance())) {
            this.userValue_ = p3;
        } else {
            this.userValue_ = ((com.yunke.dy.proto.DyProto$TextPieceUser) ((com.yunke.dy.proto.DyProto$TextPieceUser$Builder) com.yunke.dy.proto.DyProto$TextPieceUser.newBuilder(this.userValue_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceUser p1)
    {
        p0.mergeUserValue(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPiece$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece$Builder) com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextPiece$Builder newBuilder(com.yunke.dy.proto.DyProto$TextPiece p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece$Builder) com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p0.setFormat(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceGift p1)
    {
        p0.setGiftValue(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPiece parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceHeart p1)
    {
        p0.setHeartValue(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceImage p1)
    {
        p0.setImageValue(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPiecePatternRef p1)
    {
        p0.setPatternRefValue(p1);
        return;
    }

    private void setFormat(com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p1.getClass();
        this.format_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setGiftValue(com.yunke.dy.proto.DyProto$TextPieceGift p1)
    {
        p1.getClass();
        this.giftValue_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setHeartValue(com.yunke.dy.proto.DyProto$TextPieceHeart p1)
    {
        p1.getClass();
        this.heartValue_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setImageValue(com.yunke.dy.proto.DyProto$TextPieceImage p1)
    {
        p1.getClass();
        this.imageValue_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setPatternRefValue(com.yunke.dy.proto.DyProto$TextPiecePatternRef p1)
    {
        p1.getClass();
        this.patternRefValue_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setStringValue(String p1)
    {
        p1.getClass();
        this.stringValue_ = p1;
        return;
    }

    private void setStringValueBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.stringValue_ = p1.toStringUtf8();
        return;
    }

    private void setType(boolean p1)
    {
        this.type_ = p1;
        return;
    }

    private void setUserValue(com.yunke.dy.proto.DyProto$TextPieceUser p1)
    {
        p1.getClass();
        this.userValue_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$TextPiece p0, String p1)
    {
        p0.setStringValue(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$TextPiece p0, com.google.protobuf.ByteString p1)
    {
        p0.setStringValueBytes(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$TextPiece p0, boolean p1)
    {
        p0.setType(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$TextPiece p0, com.yunke.dy.proto.DyProto$TextPieceUser p1)
    {
        p0.setUserValue(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextPiece x()
    {
        return com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p10, Object p11, Object p12)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p10.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_9 = new com.yunke.dy.proto.DyProto$TextPiece;
                v9_9();
                return v9_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_8 = new com.yunke.dy.proto.DyProto$TextPiece$Builder;
                v9_8(0);
                return v9_8;
            case 3:
                String v2 = "format_";
                String v4 = "userValue_";
                String v6 = "heartValue_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE, "     ဉ Ȉဉဉဉဉဉ", new Object[] {"bitField0_", "imageValue_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_1 = com.yunke.dy.proto.DyProto$TextPiece.PARSER;
                if (v9_1 != null) {
                    return v9_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v9_2 = com.yunke.dy.proto.DyProto$TextPiece.PARSER;
                    if (v9_2 == null) {
                        v9_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v9_2(com.yunke.dy.proto.DyProto$TextPiece.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextPiece.PARSER = v9_2;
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

    public com.yunke.dy.proto.DyProto$TextFormat getFormat()
    {
        com.yunke.dy.proto.DyProto$TextFormat v0_1 = this.format_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextFormat.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift getGiftValue()
    {
        com.yunke.dy.proto.DyProto$TextPieceGift v0_1 = this.giftValue_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextPieceGift.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$TextPieceHeart getHeartValue()
    {
        com.yunke.dy.proto.DyProto$TextPieceHeart v0_1 = this.heartValue_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextPieceHeart.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage getImageValue()
    {
        com.yunke.dy.proto.DyProto$TextPieceImage v0_1 = this.imageValue_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextPieceImage.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$TextPiecePatternRef getPatternRefValue()
    {
        com.yunke.dy.proto.DyProto$TextPiecePatternRef v0_1 = this.patternRefValue_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextPiecePatternRef.getDefaultInstance();
        }
        return v0_1;
    }

    public String getStringValue()
    {
        return this.stringValue_;
    }

    public com.google.protobuf.ByteString getStringValueBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.stringValue_);
    }

    public boolean getType()
    {
        return this.type_;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser getUserValue()
    {
        com.yunke.dy.proto.DyProto$TextPieceUser v0_1 = this.userValue_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextPieceUser.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasFormat()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasGiftValue()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasHeartValue()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasImageValue()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPatternRefValue()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasUserValue()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
