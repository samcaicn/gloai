package com.yunke.dy.proto;
public final class DyProto$RoomUserSeqMessageContributor extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributorOrBuilder {
    private static final com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor DEFAULT_INSTANCE = None;
    public static final int DELTA_FIELD_NUMBER = 4;
    public static final int EXACTLYSCORE_FIELD_NUMBER = 7;
    public static final int ISHIDDEN_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int RANK_FIELD_NUMBER = 3;
    public static final int SCOREDESCRIPTION_FIELD_NUMBER = 6;
    public static final int SCORE_FIELD_NUMBER = 1;
    public static final int USER_FIELD_NUMBER = 2;
    private int bitField0_;
    private long delta_;
    private String exactlyScore_;
    private boolean isHidden_;
    private long rank_;
    private String scoreDescription_;
    private long score_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$RoomUserSeqMessageContributor()
    {
        com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor v0_1 = new com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor();
        com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor, v0_1);
        return;
    }

    private DyProto$RoomUserSeqMessageContributor()
    {
        this.scoreDescription_ = "";
        this.exactlyScore_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearDelta();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearExactlyScore();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearIsHidden();
        return;
    }

    private void clearDelta()
    {
        this.delta_ = 0;
        return;
    }

    private void clearExactlyScore()
    {
        this.exactlyScore_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.getDefaultInstance().getExactlyScore();
        return;
    }

    private void clearIsHidden()
    {
        this.isHidden_ = 0;
        return;
    }

    private void clearRank()
    {
        this.rank_ = 0;
        return;
    }

    private void clearScore()
    {
        this.score_ = 0;
        return;
    }

    private void clearScoreDescription()
    {
        this.scoreDescription_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.getDefaultInstance().getScoreDescription();
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearRank();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearScore();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearScoreDescription();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0)
    {
        p0.clearUser();
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, long p1)
    {
        p0.setDelta(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, String p1)
    {
        p0.setExactlyScore(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, com.google.protobuf.ByteString p1)
    {
        p0.setExactlyScoreBytes(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, boolean p1)
    {
        p0.setIsHidden(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, long p1)
    {
        p0.setRank(p1);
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
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, long p1)
    {
        p0.setScore(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor$Builder) com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor$Builder newBuilder(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor$Builder) com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, String p1)
    {
        p0.setScoreDescription(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, com.google.protobuf.ByteString p1)
    {
        p0.setScoreDescriptionBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor r()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE;
    }

    private void setDelta(long p1)
    {
        this.delta_ = p1;
        return;
    }

    private void setExactlyScore(String p1)
    {
        p1.getClass();
        this.exactlyScore_ = p1;
        return;
    }

    private void setExactlyScoreBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.exactlyScore_ = p1.toStringUtf8();
        return;
    }

    private void setIsHidden(boolean p1)
    {
        this.isHidden_ = p1;
        return;
    }

    private void setRank(long p1)
    {
        this.rank_ = p1;
        return;
    }

    private void setScore(long p1)
    {
        this.score_ = p1;
        return;
    }

    private void setScoreDescription(String p1)
    {
        p1.getClass();
        this.scoreDescription_ = p1;
        return;
    }

    private void setScoreDescriptionBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.scoreDescription_ = p1.toStringUtf8();
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p9, Object p10, Object p11)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p9.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_9 = new com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor;
                v8_9();
                return v8_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_8 = new com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor$Builder;
                v8_8(0);
                return v8_8;
            case 3:
                String v2 = "user_";
                String v4 = "delta_";
                String v6 = "scoreDescription_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE, "     ဉ ȈȈ", new Object[] {"bitField0_", "exactlyScore_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_1 = com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.PARSER;
                if (v8_1 != null) {
                    return v8_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_2 = com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.PARSER;
                    if (v8_2 == null) {
                        v8_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v8_2(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor.PARSER = v8_2;
                    }
                    return v8_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_10 = new UnsupportedOperationException;
                v8_10();
                throw v8_10;
        }
    }

    public long getDelta()
    {
        return this.delta_;
    }

    public String getExactlyScore()
    {
        return this.exactlyScore_;
    }

    public com.google.protobuf.ByteString getExactlyScoreBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.exactlyScore_);
    }

    public boolean getIsHidden()
    {
        return this.isHidden_;
    }

    public long getRank()
    {
        return this.rank_;
    }

    public long getScore()
    {
        return this.score_;
    }

    public String getScoreDescription()
    {
        return this.scoreDescription_;
    }

    public com.google.protobuf.ByteString getScoreDescriptionBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.scoreDescription_);
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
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
