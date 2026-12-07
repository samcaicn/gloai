package com.yunke.dy.proto;
public final class DyProto$MemberMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$MemberMessageOrBuilder {
    public static final int ACTIONDESCRIPTION_FIELD_NUMBER = 11;
    public static final int ACTION_FIELD_NUMBER = 10;
    public static final int ANCHORDISPLAYTEXT_FIELD_NUMBER = 18;
    public static final int ANCHORENTERTIPTYPE_FIELD_NUMBER = 21;
    public static final int BACKGROUNDIMAGEV2_FIELD_NUMBER = 17;
    public static final int BACKGROUNDIMAGE_FIELD_NUMBER = 16;
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$MemberMessage DEFAULT_INSTANCE = None;
    public static final int EFFECTCONFIG_FIELD_NUMBER = 13;
    public static final int ENTEREFFECTCONFIG_FIELD_NUMBER = 15;
    public static final int ENTERTYPE_FIELD_NUMBER = 9;
    public static final int ISSETTOADMIN_FIELD_NUMBER = 5;
    public static final int ISTOPUSER_FIELD_NUMBER = 6;
    public static final int MEMBERCOUNT_FIELD_NUMBER = 3;
    public static final int OPERATOR_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int POPSTR_FIELD_NUMBER = 14;
    public static final int PUBLICAREACOMMON_FIELD_NUMBER = 19;
    public static final int RANKSCORE_FIELD_NUMBER = 7;
    public static final int TOPUSERNO_FIELD_NUMBER = 8;
    public static final int USERENTERTIPTYPE_FIELD_NUMBER = 20;
    public static final int USERID_FIELD_NUMBER = 12;
    public static final int USER_FIELD_NUMBER = 2;
    private String actionDescription_;
    private long action_;
    private com.yunke.dy.proto.DyProto$Text anchorDisplayText_;
    private long anchorEnterTipType_;
    private com.yunke.dy.proto.DyProto$Image backgroundImageV2_;
    private com.yunke.dy.proto.DyProto$Image backgroundImage_;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private com.yunke.dy.proto.DyProto$EffectConfig effectConfig_;
    private com.yunke.dy.proto.DyProto$EffectConfig enterEffectConfig_;
    private long enterType_;
    private boolean isSetToAdmin_;
    private boolean isTopUser_;
    private long memberCount_;
    private com.yunke.dy.proto.DyProto$User operator_;
    private String popStr_;
    private com.yunke.dy.proto.DyProto$PublicAreaCommon publicAreaCommon_;
    private long rankScore_;
    private long topUserNo_;
    private long userEnterTipType_;
    private long userId_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$MemberMessage()
    {
        com.yunke.dy.proto.DyProto$MemberMessage v0_1 = new com.yunke.dy.proto.DyProto$MemberMessage();
        com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$MemberMessage, v0_1);
        return;
    }

    private DyProto$MemberMessage()
    {
        this.actionDescription_ = "";
        this.popStr_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p0.mergeEnterEffectConfig(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeOperator(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.mergePublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setAction(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$MemberMessage p0, String p1)
    {
        p0.setActionDescription(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$MemberMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setActionDescriptionBytes(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.setAnchorDisplayText(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setAnchorEnterTipType(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBackgroundImage(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBackgroundImageV2(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p0.setEffectConfig(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p0.setEnterEffectConfig(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setEnterType(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$MemberMessage p0, boolean p1)
    {
        p0.setIsSetToAdmin(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$MemberMessage p0, boolean p1)
    {
        p0.setIsTopUser(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setMemberCount(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setOperator(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$MemberMessage p0, String p1)
    {
        p0.setPopStr(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$MemberMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setPopStrBytes(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.setPublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void W(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setRankScore(p1);
        return;
    }

    public static bridge synthetic void X(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setTopUserNo(p1);
        return;
    }

    public static bridge synthetic void Y(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic void Z(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setUserEnterTipType(p1);
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearAction();
        return;
    }

    public static bridge synthetic void a0(com.yunke.dy.proto.DyProto$MemberMessage p0, long p1)
    {
        p0.setUserId(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearActionDescription();
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$MemberMessage b0()
    {
        return com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearAnchorDisplayText();
        return;
    }

    private void clearAction()
    {
        this.action_ = 0;
        return;
    }

    private void clearActionDescription()
    {
        this.actionDescription_ = com.yunke.dy.proto.DyProto$MemberMessage.getDefaultInstance().getActionDescription();
        return;
    }

    private void clearAnchorDisplayText()
    {
        this.anchorDisplayText_ = 0;
        this.bitField0_ = (this.bitField0_ & -129);
        return;
    }

    private void clearAnchorEnterTipType()
    {
        this.anchorEnterTipType_ = 0;
        return;
    }

    private void clearBackgroundImage()
    {
        this.backgroundImage_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearBackgroundImageV2()
    {
        this.backgroundImageV2_ = 0;
        this.bitField0_ = (this.bitField0_ & -65);
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearEffectConfig()
    {
        this.effectConfig_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearEnterEffectConfig()
    {
        this.enterEffectConfig_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearEnterType()
    {
        this.enterType_ = 0;
        return;
    }

    private void clearIsSetToAdmin()
    {
        this.isSetToAdmin_ = 0;
        return;
    }

    private void clearIsTopUser()
    {
        this.isTopUser_ = 0;
        return;
    }

    private void clearMemberCount()
    {
        this.memberCount_ = 0;
        return;
    }

    private void clearOperator()
    {
        this.operator_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearPopStr()
    {
        this.popStr_ = com.yunke.dy.proto.DyProto$MemberMessage.getDefaultInstance().getPopStr();
        return;
    }

    private void clearPublicAreaCommon()
    {
        this.publicAreaCommon_ = 0;
        this.bitField0_ = (this.bitField0_ & -257);
        return;
    }

    private void clearRankScore()
    {
        this.rankScore_ = 0;
        return;
    }

    private void clearTopUserNo()
    {
        this.topUserNo_ = 0;
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearUserEnterTipType()
    {
        this.userEnterTipType_ = 0;
        return;
    }

    private void clearUserId()
    {
        this.userId_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearAnchorEnterTipType();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearBackgroundImage();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearBackgroundImageV2();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearEffectConfig();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearEnterEffectConfig();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearEnterType();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearIsSetToAdmin();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearIsTopUser();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearMemberCount();
        return;
    }

    private void mergeAnchorDisplayText(com.yunke.dy.proto.DyProto$Text p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Text$Builder v0_0 = this.anchorDisplayText_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Text.getDefaultInstance())) {
            this.anchorDisplayText_ = p3;
        } else {
            this.anchorDisplayText_ = ((com.yunke.dy.proto.DyProto$Text) ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.newBuilder(this.anchorDisplayText_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 128);
        return;
    }

    private void mergeBackgroundImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.backgroundImage_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.backgroundImage_ = p3;
        } else {
            this.backgroundImage_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.backgroundImage_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void mergeBackgroundImageV2(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.backgroundImageV2_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.backgroundImageV2_ = p3;
        } else {
            this.backgroundImageV2_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.backgroundImageV2_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 64);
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

    private void mergeEffectConfig(com.yunke.dy.proto.DyProto$EffectConfig p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$EffectConfig$Builder v0_0 = this.effectConfig_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$EffectConfig.getDefaultInstance())) {
            this.effectConfig_ = p3;
        } else {
            this.effectConfig_ = ((com.yunke.dy.proto.DyProto$EffectConfig) ((com.yunke.dy.proto.DyProto$EffectConfig$Builder) com.yunke.dy.proto.DyProto$EffectConfig.newBuilder(this.effectConfig_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeEnterEffectConfig(com.yunke.dy.proto.DyProto$EffectConfig p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$EffectConfig$Builder v0_0 = this.enterEffectConfig_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$EffectConfig.getDefaultInstance())) {
            this.enterEffectConfig_ = p3;
        } else {
            this.enterEffectConfig_ = ((com.yunke.dy.proto.DyProto$EffectConfig) ((com.yunke.dy.proto.DyProto$EffectConfig$Builder) com.yunke.dy.proto.DyProto$EffectConfig.newBuilder(this.enterEffectConfig_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void mergeOperator(com.yunke.dy.proto.DyProto$User p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$User$Builder v0_0 = this.operator_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$User.getDefaultInstance())) {
            this.operator_ = p3;
        } else {
            this.operator_ = ((com.yunke.dy.proto.DyProto$User) ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.newBuilder(this.operator_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergePublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder v0_0 = this.publicAreaCommon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance())) {
            this.publicAreaCommon_ = p3;
        } else {
            this.publicAreaCommon_ = ((com.yunke.dy.proto.DyProto$PublicAreaCommon) ((com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder) com.yunke.dy.proto.DyProto$PublicAreaCommon.newBuilder(this.publicAreaCommon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 256);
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearOperator();
        return;
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage$Builder) com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$MemberMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage$Builder) com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearPopStr();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearPublicAreaCommon();
        return;
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$MemberMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$MemberMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearRankScore();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearTopUserNo();
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearUser();
        return;
    }

    private void setAction(long p1)
    {
        this.action_ = p1;
        return;
    }

    private void setActionDescription(String p1)
    {
        p1.getClass();
        this.actionDescription_ = p1;
        return;
    }

    private void setActionDescriptionBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.actionDescription_ = p1.toStringUtf8();
        return;
    }

    private void setAnchorDisplayText(com.yunke.dy.proto.DyProto$Text p1)
    {
        p1.getClass();
        this.anchorDisplayText_ = p1;
        this.bitField0_ = (this.bitField0_ | 128);
        return;
    }

    private void setAnchorEnterTipType(long p1)
    {
        this.anchorEnterTipType_ = p1;
        return;
    }

    private void setBackgroundImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.backgroundImage_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setBackgroundImageV2(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.backgroundImageV2_ = p1;
        this.bitField0_ = (this.bitField0_ | 64);
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setEffectConfig(com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p1.getClass();
        this.effectConfig_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setEnterEffectConfig(com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p1.getClass();
        this.enterEffectConfig_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setEnterType(long p1)
    {
        this.enterType_ = p1;
        return;
    }

    private void setIsSetToAdmin(boolean p1)
    {
        this.isSetToAdmin_ = p1;
        return;
    }

    private void setIsTopUser(boolean p1)
    {
        this.isTopUser_ = p1;
        return;
    }

    private void setMemberCount(long p1)
    {
        this.memberCount_ = p1;
        return;
    }

    private void setOperator(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.operator_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setPopStr(String p1)
    {
        p1.getClass();
        this.popStr_ = p1;
        return;
    }

    private void setPopStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.popStr_ = p1.toStringUtf8();
        return;
    }

    private void setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p1.getClass();
        this.publicAreaCommon_ = p1;
        this.bitField0_ = (this.bitField0_ | 256);
        return;
    }

    private void setRankScore(long p1)
    {
        this.rankScore_ = p1;
        return;
    }

    private void setTopUserNo(long p1)
    {
        this.topUserNo_ = p1;
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setUserEnterTipType(long p1)
    {
        this.userEnterTipType_ = p1;
        return;
    }

    private void setUserId(long p1)
    {
        this.userId_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearUserEnterTipType();
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$MemberMessage p0)
    {
        p0.clearUserId();
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.mergeAnchorDisplayText(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBackgroundImage(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBackgroundImageV2(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$MemberMessage p0, com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        p0.mergeEffectConfig(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p25, Object p26, Object p27)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p25.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$MemberMessage();
            case 2:
                return new com.yunke.dy.proto.DyProto$MemberMessage$Builder(0);
            case 3:
                String v4 = "user_";
                String v6 = "operator_";
                String v8 = "isTopUser_";
                String v10 = "topUserNo_";
                String v12 = "action_";
                String v14 = "userId_";
                String v16 = "popStr_";
                String v18 = "backgroundImage_";
                String v20 = "anchorDisplayText_";
                String v22 = "userEnterTipType_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE, "     ဉ ဉဉ\t\nȈ\rဉȈဉဉဉဉဉ", new Object[] {"bitField0_", "anchorEnterTipType_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$MemberMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$MemberMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$MemberMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$MemberMessage.PARSER = v0_2;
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

    public long getAction()
    {
        return this.action_;
    }

    public String getActionDescription()
    {
        return this.actionDescription_;
    }

    public com.google.protobuf.ByteString getActionDescriptionBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.actionDescription_);
    }

    public com.yunke.dy.proto.DyProto$Text getAnchorDisplayText()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = this.anchorDisplayText_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Text.getDefaultInstance();
        }
        return v0_1;
    }

    public long getAnchorEnterTipType()
    {
        return this.anchorEnterTipType_;
    }

    public com.yunke.dy.proto.DyProto$Image getBackgroundImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.backgroundImage_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getBackgroundImageV2()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.backgroundImageV2_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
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

    public com.yunke.dy.proto.DyProto$EffectConfig getEffectConfig()
    {
        com.yunke.dy.proto.DyProto$EffectConfig v0_1 = this.effectConfig_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$EffectConfig.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$EffectConfig getEnterEffectConfig()
    {
        com.yunke.dy.proto.DyProto$EffectConfig v0_1 = this.enterEffectConfig_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$EffectConfig.getDefaultInstance();
        }
        return v0_1;
    }

    public long getEnterType()
    {
        return this.enterType_;
    }

    public boolean getIsSetToAdmin()
    {
        return this.isSetToAdmin_;
    }

    public boolean getIsTopUser()
    {
        return this.isTopUser_;
    }

    public long getMemberCount()
    {
        return this.memberCount_;
    }

    public com.yunke.dy.proto.DyProto$User getOperator()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.operator_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public String getPopStr()
    {
        return this.popStr_;
    }

    public com.google.protobuf.ByteString getPopStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.popStr_);
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon()
    {
        com.yunke.dy.proto.DyProto$PublicAreaCommon v0_1 = this.publicAreaCommon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance();
        }
        return v0_1;
    }

    public long getRankScore()
    {
        return this.rankScore_;
    }

    public long getTopUserNo()
    {
        return this.topUserNo_;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public long getUserEnterTipType()
    {
        return this.userEnterTipType_;
    }

    public long getUserId()
    {
        return this.userId_;
    }

    public boolean hasAnchorDisplayText()
    {
        if ((this.bitField0_ & 128) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasBackgroundImage()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasBackgroundImageV2()
    {
        if ((this.bitField0_ & 64) == 0) {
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

    public boolean hasEffectConfig()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasEnterEffectConfig()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasOperator()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPublicAreaCommon()
    {
        if ((this.bitField0_ & 256) == 0) {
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
