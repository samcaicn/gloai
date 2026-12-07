package com.yunke.dy.proto;
public final class DyProto$UpdateFanTicketMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$UpdateFanTicketMessageOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$UpdateFanTicketMessage DEFAULT_INSTANCE = None;
    public static final int FORCEUPDATE_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int ROOMFANTICKETCOUNTTEXT_FIELD_NUMBER = 2;
    public static final int ROOMFANTICKETCOUNT_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private boolean forceUpdate_;
    private String roomFanTicketCountText_;
    private long roomFanTicketCount_;

    static DyProto$UpdateFanTicketMessage()
    {
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage v0_1 = new com.yunke.dy.proto.DyProto$UpdateFanTicketMessage();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage, v0_1);
        return;
    }

    private DyProto$UpdateFanTicketMessage()
    {
        this.roomFanTicketCountText_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0)
    {
        p0.clearForceUpdate();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0)
    {
        p0.clearRoomFanTicketCount();
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearForceUpdate()
    {
        this.forceUpdate_ = 0;
        return;
    }

    private void clearRoomFanTicketCount()
    {
        this.roomFanTicketCount_ = 0;
        return;
    }

    private void clearRoomFanTicketCountText()
    {
        this.roomFanTicketCountText_ = com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.getDefaultInstance().getRoomFanTicketCountText();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0)
    {
        p0.clearRoomFanTicketCountText();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, boolean p1)
    {
        p0.setForceUpdate(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, long p1)
    {
        p0.setRoomFanTicketCount(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, String p1)
    {
        p0.setRoomFanTicketCountText(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setRoomFanTicketCountTextBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$UpdateFanTicketMessage k()
    {
        return com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE;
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

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder) com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder) com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$UpdateFanTicketMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE.getParserForType();
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setForceUpdate(boolean p1)
    {
        this.forceUpdate_ = p1;
        return;
    }

    private void setRoomFanTicketCount(long p1)
    {
        this.roomFanTicketCount_ = p1;
        return;
    }

    private void setRoomFanTicketCountText(String p1)
    {
        p1.getClass();
        this.roomFanTicketCountText_ = p1;
        return;
    }

    private void setRoomFanTicketCountTextBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.roomFanTicketCountText_ = p1.toStringUtf8();
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p2, Object p3, Object p4)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p2.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_10 = new com.yunke.dy.proto.DyProto$UpdateFanTicketMessage;
                v1_10();
                return v1_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_9 = new com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder;
                v1_9(0);
                return v1_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE, "     ဉ Ȉ", new Object[] {"bitField0_", "common_", "roomFanTicketCountText_", "roomFanTicketCount_", "forceUpdate_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_1 = com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.PARSER;
                if (v1_1 != null) {
                    return v1_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_2 = com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.PARSER;
                    if (v1_2 == null) {
                        v1_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v1_2(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.PARSER = v1_2;
                    }
                    return v1_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_11 = new UnsupportedOperationException;
                v1_11();
                throw v1_11;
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

    public boolean getForceUpdate()
    {
        return this.forceUpdate_;
    }

    public long getRoomFanTicketCount()
    {
        return this.roomFanTicketCount_;
    }

    public String getRoomFanTicketCountText()
    {
        return this.roomFanTicketCountText_;
    }

    public com.google.protobuf.ByteString getRoomFanTicketCountTextBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.roomFanTicketCountText_);
    }

    public boolean hasCommon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
