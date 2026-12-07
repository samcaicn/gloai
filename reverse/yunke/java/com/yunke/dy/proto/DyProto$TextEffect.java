package com.yunke.dy.proto;
public final class DyProto$TextEffect extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextEffectOrBuilder {
    private static final com.yunke.dy.proto.DyProto$TextEffect DEFAULT_INSTANCE = None;
    public static final int LANDSCAPE_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PORTRAIT_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$TextEffectDetail landscape_;
    private com.yunke.dy.proto.DyProto$TextEffectDetail portrait_;

    static DyProto$TextEffect()
    {
        com.yunke.dy.proto.DyProto$TextEffect v0_1 = new com.yunke.dy.proto.DyProto$TextEffect();
        com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextEffect, v0_1);
        return;
    }

    private DyProto$TextEffect()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextEffect p0)
    {
        p0.clearLandscape();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextEffect p0)
    {
        p0.clearPortrait();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextEffect p0, com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p0.mergeLandscape(p1);
        return;
    }

    private void clearLandscape()
    {
        this.landscape_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearPortrait()
    {
        this.portrait_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextEffect p0, com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p0.mergePortrait(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextEffect p0, com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p0.setLandscape(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$TextEffect p0, com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p0.setPortrait(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextEffect g()
    {
        return com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextEffect getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE;
    }

    private void mergeLandscape(com.yunke.dy.proto.DyProto$TextEffectDetail p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextEffectDetail$Builder v0_0 = this.landscape_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance())) {
            this.landscape_ = p3;
        } else {
            this.landscape_ = ((com.yunke.dy.proto.DyProto$TextEffectDetail) ((com.yunke.dy.proto.DyProto$TextEffectDetail$Builder) com.yunke.dy.proto.DyProto$TextEffectDetail.newBuilder(this.landscape_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergePortrait(com.yunke.dy.proto.DyProto$TextEffectDetail p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextEffectDetail$Builder v0_0 = this.portrait_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance())) {
            this.portrait_ = p3;
        } else {
            this.portrait_ = ((com.yunke.dy.proto.DyProto$TextEffectDetail) ((com.yunke.dy.proto.DyProto$TextEffectDetail$Builder) com.yunke.dy.proto.DyProto$TextEffectDetail.newBuilder(this.portrait_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextEffect$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect$Builder) com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextEffect$Builder newBuilder(com.yunke.dy.proto.DyProto$TextEffect p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect$Builder) com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextEffect parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE.getParserForType();
    }

    private void setLandscape(com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p1.getClass();
        this.landscape_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setPortrait(com.yunke.dy.proto.DyProto$TextEffectDetail p1)
    {
        p1.getClass();
        this.portrait_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$TextEffect;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$TextEffect$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE, "     ဉ ဉ", new Object[] {"bitField0_", "portrait_", "landscape_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextEffect.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextEffect.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$TextEffect.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextEffect.PARSER = v0_2;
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

    public com.yunke.dy.proto.DyProto$TextEffectDetail getLandscape()
    {
        com.yunke.dy.proto.DyProto$TextEffectDetail v0_1 = this.landscape_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$TextEffectDetail getPortrait()
    {
        com.yunke.dy.proto.DyProto$TextEffectDetail v0_1 = this.portrait_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextEffectDetail.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasLandscape()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPortrait()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
