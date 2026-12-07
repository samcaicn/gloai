package com.yunke.dy.proto;
public final class DyProto$TextPieceUser extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextPieceUserOrBuilder {
    private static final com.yunke.dy.proto.DyProto$TextPieceUser DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int USER_FIELD_NUMBER = 1;
    public static final int WITHCOLON_FIELD_NUMBER = 2;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$User user_;
    private boolean withColon_;

    static DyProto$TextPieceUser()
    {
        com.yunke.dy.proto.DyProto$TextPieceUser v0_1 = new com.yunke.dy.proto.DyProto$TextPieceUser();
        com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$TextPieceUser, v0_1);
        return;
    }

    private DyProto$TextPieceUser()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$TextPieceUser p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$TextPieceUser p0)
    {
        p0.clearWithColon();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$TextPieceUser p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearWithColon()
    {
        this.withColon_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$TextPieceUser p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$TextPieceUser p0, boolean p1)
    {
        p0.setWithColon(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$TextPieceUser f()
    {
        return com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE;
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
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser$Builder) com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser$Builder newBuilder(com.yunke.dy.proto.DyProto$TextPieceUser p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser$Builder) com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$TextPieceUser parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE.getParserForType();
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setWithColon(boolean p1)
    {
        this.withColon_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$TextPieceUser;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$TextPieceUser$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE, "     ဉ ", new Object[] {"bitField0_", "user_", "withColon_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$TextPieceUser.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$TextPieceUser.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$TextPieceUser.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$TextPieceUser.PARSER = v0_2;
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

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getWithColon()
    {
        return this.withColon_;
    }

    public boolean hasUser()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
