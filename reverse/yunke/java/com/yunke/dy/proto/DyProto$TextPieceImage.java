package com.yunke.dy.proto;
public final class DyProto$TextPieceImage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextPieceImageOrBuilder {
    private static final com.yunke.dy.proto.DyProto$TextPieceImage DEFAULT_INSTANCE = None;
    public static final int IMAGE_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int SCALINGRATE_FIELD_NUMBER = 2;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Image image_;
    private float scalingRate_;

    static DyProto$TextPieceImage()
    {
        com.yunke.dy.proto.DyProto$TextPieceImage v0_1 = new com.yunke.dy.proto.DyProto$TextPieceImage();
        com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextPieceImage, v0_1);
        return;
    }

    private DyProto$TextPieceImage()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextPieceImage p0)
    {
        p0.clearImage();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextPieceImage p0)
    {
        p0.clearScalingRate();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextPieceImage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeImage(p1);
        return;
    }

    private void clearImage()
    {
        this.image_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearScalingRate()
    {
        this.scalingRate_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextPieceImage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setImage(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextPieceImage p0, float p1)
    {
        p0.setScalingRate(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextPieceImage f()
    {
        return com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE;
    }

    private void mergeImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.image_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.image_ = p3;
        } else {
            this.image_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.image_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage$Builder) com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage$Builder newBuilder(com.yunke.dy.proto.DyProto$TextPieceImage p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage$Builder) com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceImage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE.getParserForType();
    }

    private void setImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.image_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setScalingRate(float p1)
    {
        this.scalingRate_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$TextPieceImage;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$TextPieceImage$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE, "     ဉ ", new Object[] {"bitField0_", "image_", "scalingRate_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextPieceImage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextPieceImage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$TextPieceImage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextPieceImage.PARSER = v0_2;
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

    public com.yunke.dy.proto.DyProto$Image getImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.image_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public float getScalingRate()
    {
        return this.scalingRate_;
    }

    public boolean hasImage()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
