package com.yunke.dy.proto;
public final class DyProto$Against extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$AgainstOrBuilder {
    public static final int CURRENTGOALSTAGE_FIELD_NUMBER = 17;
    private static final com.yunke.dy.proto.DyProto$Against DEFAULT_INSTANCE = None;
    public static final int DIFFSEI2ABSSECOND_FIELD_NUMBER = 15;
    public static final int FINALGOALSTAGE_FIELD_NUMBER = 16;
    public static final int LEFTGOALINT_FIELD_NUMBER = 20;
    public static final int LEFTGOAL_FIELD_NUMBER = 3;
    public static final int LEFTLOGO_FIELD_NUMBER = 2;
    public static final int LEFTNAME_FIELD_NUMBER = 1;
    public static final int LEFTSCOREADDITION_FIELD_NUMBER = 18;
    public static final int LEFTTEAMID_FIELD_NUMBER = 13;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int RIGHTGOALINT_FIELD_NUMBER = 21;
    public static final int RIGHTGOAL_FIELD_NUMBER = 8;
    public static final int RIGHTLOGO_FIELD_NUMBER = 7;
    public static final int RIGHTNAME_FIELD_NUMBER = 6;
    public static final int RIGHTSCOREADDITION_FIELD_NUMBER = 19;
    public static final int RIGHTTEAMID_FIELD_NUMBER = 14;
    public static final int TIMESTAMP_FIELD_NUMBER = 11;
    public static final int VERSION_FIELD_NUMBER = 12;
    private int bitField0_;
    private int currentGoalStage_;
    private long diffSei2AbsSecond_;
    private int finalGoalStage_;
    private long leftGoalInt_;
    private String leftGoal_;
    private com.yunke.dy.proto.DyProto$Image leftLogo_;
    private String leftName_;
    private int leftScoreAddition_;
    private long leftTeamId_;
    private long rightGoalInt_;
    private String rightGoal_;
    private com.yunke.dy.proto.DyProto$Image rightLogo_;
    private String rightName_;
    private int rightScoreAddition_;
    private long rightTeamId_;
    private long timestamp_;
    private long version_;

    static DyProto$Against()
    {
        com.yunke.dy.proto.DyProto$Against v0_1 = new com.yunke.dy.proto.DyProto$Against();
        com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Against, v0_1);
        return;
    }

    private DyProto$Against()
    {
        this.leftName_ = "";
        this.leftGoal_ = "";
        this.rightName_ = "";
        this.rightGoal_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$Against p0, String p1)
    {
        p0.setLeftName(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$Against p0, com.google.protobuf.ByteString p1)
    {
        p0.setLeftNameBytes(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$Against p0, int p1)
    {
        p0.setLeftScoreAddition(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setLeftTeamId(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$Against p0, String p1)
    {
        p0.setRightGoal(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$Against p0, com.google.protobuf.ByteString p1)
    {
        p0.setRightGoalBytes(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setRightGoalInt(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$Against p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setRightLogo(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$Against p0, String p1)
    {
        p0.setRightName(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$Against p0, com.google.protobuf.ByteString p1)
    {
        p0.setRightNameBytes(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$Against p0, int p1)
    {
        p0.setRightScoreAddition(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setRightTeamId(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setTimestamp(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setVersion(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Against O()
    {
        return com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearCurrentGoalStage();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearDiffSei2AbsSecond();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearFinalGoalStage();
        return;
    }

    private void clearCurrentGoalStage()
    {
        this.currentGoalStage_ = 0;
        return;
    }

    private void clearDiffSei2AbsSecond()
    {
        this.diffSei2AbsSecond_ = 0;
        return;
    }

    private void clearFinalGoalStage()
    {
        this.finalGoalStage_ = 0;
        return;
    }

    private void clearLeftGoal()
    {
        this.leftGoal_ = com.yunke.dy.proto.DyProto$Against.getDefaultInstance().getLeftGoal();
        return;
    }

    private void clearLeftGoalInt()
    {
        this.leftGoalInt_ = 0;
        return;
    }

    private void clearLeftLogo()
    {
        this.leftLogo_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearLeftName()
    {
        this.leftName_ = com.yunke.dy.proto.DyProto$Against.getDefaultInstance().getLeftName();
        return;
    }

    private void clearLeftScoreAddition()
    {
        this.leftScoreAddition_ = 0;
        return;
    }

    private void clearLeftTeamId()
    {
        this.leftTeamId_ = 0;
        return;
    }

    private void clearRightGoal()
    {
        this.rightGoal_ = com.yunke.dy.proto.DyProto$Against.getDefaultInstance().getRightGoal();
        return;
    }

    private void clearRightGoalInt()
    {
        this.rightGoalInt_ = 0;
        return;
    }

    private void clearRightLogo()
    {
        this.rightLogo_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearRightName()
    {
        this.rightName_ = com.yunke.dy.proto.DyProto$Against.getDefaultInstance().getRightName();
        return;
    }

    private void clearRightScoreAddition()
    {
        this.rightScoreAddition_ = 0;
        return;
    }

    private void clearRightTeamId()
    {
        this.rightTeamId_ = 0;
        return;
    }

    private void clearTimestamp()
    {
        this.timestamp_ = 0;
        return;
    }

    private void clearVersion()
    {
        this.version_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftGoal();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftGoalInt();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftLogo();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftName();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Against getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftScoreAddition();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearLeftTeamId();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightGoal();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightGoalInt();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightLogo();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightName();
        return;
    }

    private void mergeLeftLogo(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.leftLogo_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.leftLogo_ = p3;
        } else {
            this.leftLogo_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.leftLogo_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeRightLogo(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.rightLogo_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.rightLogo_ = p3;
        } else {
            this.rightLogo_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.rightLogo_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightScoreAddition();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Against$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Against$Builder) com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Against$Builder newBuilder(com.yunke.dy.proto.DyProto$Against p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against$Builder) com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearRightTeamId();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearTimestamp();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Against parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Against parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Against) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$Against p0)
    {
        p0.clearVersion();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$Against p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeLeftLogo(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$Against p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeRightLogo(p1);
        return;
    }

    private void setCurrentGoalStage(int p1)
    {
        this.currentGoalStage_ = p1;
        return;
    }

    private void setDiffSei2AbsSecond(long p1)
    {
        this.diffSei2AbsSecond_ = p1;
        return;
    }

    private void setFinalGoalStage(int p1)
    {
        this.finalGoalStage_ = p1;
        return;
    }

    private void setLeftGoal(String p1)
    {
        p1.getClass();
        this.leftGoal_ = p1;
        return;
    }

    private void setLeftGoalBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.leftGoal_ = p1.toStringUtf8();
        return;
    }

    private void setLeftGoalInt(long p1)
    {
        this.leftGoalInt_ = p1;
        return;
    }

    private void setLeftLogo(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.leftLogo_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setLeftName(String p1)
    {
        p1.getClass();
        this.leftName_ = p1;
        return;
    }

    private void setLeftNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.leftName_ = p1.toStringUtf8();
        return;
    }

    private void setLeftScoreAddition(int p1)
    {
        this.leftScoreAddition_ = p1;
        return;
    }

    private void setLeftTeamId(long p1)
    {
        this.leftTeamId_ = p1;
        return;
    }

    private void setRightGoal(String p1)
    {
        p1.getClass();
        this.rightGoal_ = p1;
        return;
    }

    private void setRightGoalBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.rightGoal_ = p1.toStringUtf8();
        return;
    }

    private void setRightGoalInt(long p1)
    {
        this.rightGoalInt_ = p1;
        return;
    }

    private void setRightLogo(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.rightLogo_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setRightName(String p1)
    {
        p1.getClass();
        this.rightName_ = p1;
        return;
    }

    private void setRightNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.rightName_ = p1.toStringUtf8();
        return;
    }

    private void setRightScoreAddition(int p1)
    {
        this.rightScoreAddition_ = p1;
        return;
    }

    private void setRightTeamId(long p1)
    {
        this.rightTeamId_ = p1;
        return;
    }

    private void setTimestamp(long p1)
    {
        this.timestamp_ = p1;
        return;
    }

    private void setVersion(long p1)
    {
        this.version_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$Against p0, int p1)
    {
        p0.setCurrentGoalStage(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setDiffSei2AbsSecond(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$Against p0, int p1)
    {
        p0.setFinalGoalStage(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$Against p0, String p1)
    {
        p0.setLeftGoal(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$Against p0, com.google.protobuf.ByteString p1)
    {
        p0.setLeftGoalBytes(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$Against p0, long p1)
    {
        p0.setLeftGoalInt(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$Against p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setLeftLogo(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p21, Object p22, Object p23)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p21.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$Against();
            case 2:
                return new com.yunke.dy.proto.DyProto$Against$Builder(0);
            case 3:
                String v4 = "leftLogo_";
                String v6 = "rightName_";
                String v8 = "rightGoal_";
                String v10 = "version_";
                String v12 = "rightTeamId_";
                String v14 = "finalGoalStage_";
                String v16 = "leftScoreAddition_";
                String v18 = "leftGoalInt_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE, "     Ȉဉ ȈȈဉȈ\r", new Object[] {"bitField0_", "rightGoalInt_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$Against.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$Against.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$Against.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Against.PARSER = v0_2;
                    }
                    return v0_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int getCurrentGoalStage()
    {
        return this.currentGoalStage_;
    }

    public long getDiffSei2AbsSecond()
    {
        return this.diffSei2AbsSecond_;
    }

    public int getFinalGoalStage()
    {
        return this.finalGoalStage_;
    }

    public String getLeftGoal()
    {
        return this.leftGoal_;
    }

    public com.google.protobuf.ByteString getLeftGoalBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.leftGoal_);
    }

    public long getLeftGoalInt()
    {
        return this.leftGoalInt_;
    }

    public com.yunke.dy.proto.DyProto$Image getLeftLogo()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.leftLogo_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public String getLeftName()
    {
        return this.leftName_;
    }

    public com.google.protobuf.ByteString getLeftNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.leftName_);
    }

    public int getLeftScoreAddition()
    {
        return this.leftScoreAddition_;
    }

    public long getLeftTeamId()
    {
        return this.leftTeamId_;
    }

    public String getRightGoal()
    {
        return this.rightGoal_;
    }

    public com.google.protobuf.ByteString getRightGoalBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.rightGoal_);
    }

    public long getRightGoalInt()
    {
        return this.rightGoalInt_;
    }

    public com.yunke.dy.proto.DyProto$Image getRightLogo()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.rightLogo_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public String getRightName()
    {
        return this.rightName_;
    }

    public com.google.protobuf.ByteString getRightNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.rightName_);
    }

    public int getRightScoreAddition()
    {
        return this.rightScoreAddition_;
    }

    public long getRightTeamId()
    {
        return this.rightTeamId_;
    }

    public long getTimestamp()
    {
        return this.timestamp_;
    }

    public long getVersion()
    {
        return this.version_;
    }

    public boolean hasLeftLogo()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasRightLogo()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
