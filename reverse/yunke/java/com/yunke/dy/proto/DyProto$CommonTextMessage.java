package com.yunke.dy.proto;
public final class DyProto$CommonTextMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$CommonTextMessageOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$CommonTextMessage DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int SCENE_FIELD_NUMBER = 3;
    public static final int USER_FIELD_NUMBER = 2;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private String scene_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$CommonTextMessage()
    {
        com.yunke.dy.proto.DyProto$CommonTextMessage v0_1 = new com.yunke.dy.proto.DyProto$CommonTextMessage();
        com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$CommonTextMessage, v0_1);
        return;
    }

    private DyProto$CommonTextMessage()
    {
        this.scene_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$CommonTextMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$CommonTextMessage p0)
    {
        p0.clearScene();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$CommonTextMessage p0)
    {
        p0.clearUser();
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearScene()
    {
        this.scene_ = com.yunke.dy.proto.DyProto$CommonTextMessage.getDefaultInstance().getScene();
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$CommonTextMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$CommonTextMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$CommonTextMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$CommonTextMessage p0, String p1)
    {
        p0.setScene(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$CommonTextMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setSceneBytes(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$CommonTextMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$CommonTextMessage j()
    {
        return com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE;
    }

    private void mergeCommon(com.yunke.dy.proto.DyProto$Common p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Common$Builder v0_0 = this.common_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Common.getDefaultInstance())) {
            this.common_ = p3;
        } else {
            this.common_ = ((com.yunke.dy.proto.DyProto$Common) ((com.yunke.dy.proto.DyProto$Common$Builder) com.yunke.dy.proto.DyProto$Common.newBuilder(this.common_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeUser(com.yunke.dy.proto.DyProto$User p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$User$Builder v0_0 = this.user_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$User.getDefaultInstance())) {
            this.user_ = p3;
        } else {
            this.user_ = ((com.yunke.dy.proto.DyProto$User) ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.newBuilder(this.user_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage$Builder) com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$CommonTextMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage$Builder) com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommonTextMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE.getParserForType();
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setScene(String p1)
    {
        p1.getClass();
        this.scene_ = p1;
        return;
    }

    private void setSceneBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.scene_ = p1.toStringUtf8();
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$CommonTextMessage;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$CommonTextMessage$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE, "     ဉ ဉȈ", new Object[] {"bitField0_", "common_", "user_", "scene_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$CommonTextMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$CommonTextMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$CommonTextMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$CommonTextMessage.PARSER = v0_2;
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

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public String getScene()
    {
        return this.scene_;
    }

    public com.google.protobuf.ByteString getSceneBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.scene_);
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasCommon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasUser()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
