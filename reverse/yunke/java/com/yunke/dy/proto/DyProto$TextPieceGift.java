package com.yunke.dy.proto;
public final class DyProto$TextPieceGift extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextPieceGiftOrBuilder {
    private static final com.yunke.dy.proto.DyProto$TextPieceGift DEFAULT_INSTANCE = None;
    public static final int GIFTID_FIELD_NUMBER = 1;
    public static final int NAMEREF_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.Parser PARSER;
    private int bitField0_;
    private long giftId_;
    private com.yunke.dy.proto.DyProto$PatternRef nameRef_;

    static DyProto$TextPieceGift()
    {
        com.yunke.dy.proto.DyProto$TextPieceGift v0_1 = new com.yunke.dy.proto.DyProto$TextPieceGift();
        com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextPieceGift, v0_1);
        return;
    }

    private DyProto$TextPieceGift()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextPieceGift p0)
    {
        p0.clearGiftId();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextPieceGift p0)
    {
        p0.clearNameRef();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextPieceGift p0, com.yunke.dy.proto.DyProto$PatternRef p1)
    {
        p0.mergeNameRef(p1);
        return;
    }

    private void clearGiftId()
    {
        this.giftId_ = 0;
        return;
    }

    private void clearNameRef()
    {
        this.nameRef_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextPieceGift p0, long p1)
    {
        p0.setGiftId(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextPieceGift p0, com.yunke.dy.proto.DyProto$PatternRef p1)
    {
        p0.setNameRef(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextPieceGift f()
    {
        return com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE;
    }

    private void mergeNameRef(com.yunke.dy.proto.DyProto$PatternRef p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$PatternRef$Builder v0_0 = this.nameRef_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$PatternRef.getDefaultInstance())) {
            this.nameRef_ = p3;
        } else {
            this.nameRef_ = ((com.yunke.dy.proto.DyProto$PatternRef) ((com.yunke.dy.proto.DyProto$PatternRef$Builder) com.yunke.dy.proto.DyProto$PatternRef.newBuilder(this.nameRef_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift$Builder) com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift$Builder newBuilder(com.yunke.dy.proto.DyProto$TextPieceGift p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift$Builder) com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceGift parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE.getParserForType();
    }

    private void setGiftId(long p1)
    {
        this.giftId_ = p1;
        return;
    }

    private void setNameRef(com.yunke.dy.proto.DyProto$PatternRef p1)
    {
        p1.getClass();
        this.nameRef_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$TextPieceGift;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$TextPieceGift$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE, "     ဉ ", new Object[] {"bitField0_", "giftId_", "nameRef_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextPieceGift.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextPieceGift.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$TextPieceGift.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextPieceGift.PARSER = v0_2;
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

    public long getGiftId()
    {
        return this.giftId_;
    }

    public com.yunke.dy.proto.DyProto$PatternRef getNameRef()
    {
        com.yunke.dy.proto.DyProto$PatternRef v0_1 = this.nameRef_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PatternRef.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasNameRef()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
