package com.yunke.dy.proto;
public final class DyProto$MatchAgainstScoreMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$MatchAgainstScoreMessageOrBuilder {
    public static final int AGAINST_FIELD_NUMBER = 2;
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage DEFAULT_INSTANCE = None;
    public static final int DISPLAYSTATUS_FIELD_NUMBER = 4;
    public static final int MATCHSTATUS_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.Parser PARSER;
    private com.yunke.dy.proto.DyProto$Against against_;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private int displayStatus_;
    private int matchStatus_;

    static DyProto$MatchAgainstScoreMessage()
    {
        com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage v0_1 = new com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage();
        com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage, v0_1);
        return;
    }

    private DyProto$MatchAgainstScoreMessage()
    {
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0)
    {
        p0.clearAgainst();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0)
    {
        p0.clearDisplayStatus();
        return;
    }

    private void clearAgainst()
    {
        this.against_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearDisplayStatus()
    {
        this.displayStatus_ = 0;
        return;
    }

    private void clearMatchStatus()
    {
        this.matchStatus_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0)
    {
        p0.clearMatchStatus();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, com.yunke.dy.proto.DyProto$Against p1)
    {
        p0.mergeAgainst(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, com.yunke.dy.proto.DyProto$Against p1)
    {
        p0.setAgainst(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, int p1)
    {
        p0.setDisplayStatus(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p0, int p1)
    {
        p0.setMatchStatus(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage k()
    {
        return com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE;
    }

    private void mergeAgainst(com.yunke.dy.proto.DyProto$Against p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Against$Builder v0_0 = this.against_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Against.getDefaultInstance())) {
            this.against_ = p3;
        } else {
            this.against_ = ((com.yunke.dy.proto.DyProto$Against) ((com.yunke.dy.proto.DyProto$Against$Builder) com.yunke.dy.proto.DyProto$Against.newBuilder(this.against_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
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

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage$Builder) com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage$Builder) com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE.getParserForType();
    }

    private void setAgainst(com.yunke.dy.proto.DyProto$Against p1)
    {
        p1.getClass();
        this.against_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setDisplayStatus(int p1)
    {
        this.displayStatus_ = p1;
        return;
    }

    private void setMatchStatus(int p1)
    {
        this.matchStatus_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p2, Object p3, Object p4)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p2.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_10 = new com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage;
                v1_10();
                return v1_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_9 = new com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage$Builder;
                v1_9(0);
                return v1_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE, "     ဉ ဉ", new Object[] {"bitField0_", "common_", "against_", "matchStatus_", "displayStatus_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_1 = com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.PARSER;
                if (v1_1 != null) {
                    return v1_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_2 = com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.PARSER;
                    if (v1_2 == null) {
                        v1_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v1_2(com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$MatchAgainstScoreMessage.PARSER = v1_2;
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

    public com.yunke.dy.proto.DyProto$Against getAgainst()
    {
        com.yunke.dy.proto.DyProto$Against v0_1 = this.against_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Against.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public int getDisplayStatus()
    {
        return this.displayStatus_;
    }

    public int getMatchStatus()
    {
        return this.matchStatus_;
    }

    public boolean hasAgainst()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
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
