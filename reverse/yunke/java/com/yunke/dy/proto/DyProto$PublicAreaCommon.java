package com.yunke.dy.proto;
public final class DyProto$PublicAreaCommon extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$PublicAreaCommonOrBuilder {
    private static final com.yunke.dy.proto.DyProto$PublicAreaCommon DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int USERCONSUMEINROOM_FIELD_NUMBER = 2;
    public static final int USERLABEL_FIELD_NUMBER = 1;
    public static final int USERSENDGIFTCNTINROOM_FIELD_NUMBER = 3;
    private int bitField0_;
    private long userConsumeInRoom_;
    private com.yunke.dy.proto.DyProto$Image userLabel_;
    private long userSendGiftCntInRoom_;

    static DyProto$PublicAreaCommon()
    {
        com.yunke.dy.proto.DyProto$PublicAreaCommon v0_1 = new com.yunke.dy.proto.DyProto$PublicAreaCommon();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$PublicAreaCommon, v0_1);
        return;
    }

    private DyProto$PublicAreaCommon()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$PublicAreaCommon p0)
    {
        p0.clearUserConsumeInRoom();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$PublicAreaCommon p0)
    {
        p0.clearUserLabel();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$PublicAreaCommon p0)
    {
        p0.clearUserSendGiftCntInRoom();
        return;
    }

    private void clearUserConsumeInRoom()
    {
        this.userConsumeInRoom_ = 0;
        return;
    }

    private void clearUserLabel()
    {
        this.userLabel_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearUserSendGiftCntInRoom()
    {
        this.userSendGiftCntInRoom_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$PublicAreaCommon p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeUserLabel(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$PublicAreaCommon p0, long p1)
    {
        p0.setUserConsumeInRoom(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$PublicAreaCommon p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setUserLabel(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$PublicAreaCommon p0, long p1)
    {
        p0.setUserSendGiftCntInRoom(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$PublicAreaCommon h()
    {
        return com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE;
    }

    private void mergeUserLabel(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.userLabel_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.userLabel_ = p3;
        } else {
            this.userLabel_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.userLabel_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder) com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder newBuilder(com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder) com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PublicAreaCommon parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE.getParserForType();
    }

    private void setUserConsumeInRoom(long p1)
    {
        this.userConsumeInRoom_ = p1;
        return;
    }

    private void setUserLabel(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.userLabel_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setUserSendGiftCntInRoom(long p1)
    {
        this.userSendGiftCntInRoom_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$PublicAreaCommon;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE, "     ဉ ", new Object[] {"bitField0_", "userLabel_", "userConsumeInRoom_", "userSendGiftCntInRoom_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$PublicAreaCommon.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$PublicAreaCommon.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$PublicAreaCommon.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$PublicAreaCommon.PARSER = v0_2;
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

    public long getUserConsumeInRoom()
    {
        return this.userConsumeInRoom_;
    }

    public com.yunke.dy.proto.DyProto$Image getUserLabel()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.userLabel_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getUserSendGiftCntInRoom()
    {
        return this.userSendGiftCntInRoom_;
    }

    public boolean hasUserLabel()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
