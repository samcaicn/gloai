package com.yunke.dy.proto;
public final class DyProto$ChatMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$ChatMessageOrBuilder {
    public static final int AGREEMSGID_FIELD_NUMBER = 11;
    public static final int BACKGROUNDIMAGEV2_FIELD_NUMBER = 7;
    public static final int BACKGROUNDIMAGE_FIELD_NUMBER = 5;
    public static final int CHATBY_FIELD_NUMBER = 20;
    public static final int COMMON_FIELD_NUMBER = 1;
    public static final int CONTENT_FIELD_NUMBER = 3;
    private static final com.yunke.dy.proto.DyProto$ChatMessage DEFAULT_INSTANCE = None;
    public static final int EVENTTIME_FIELD_NUMBER = 15;
    public static final int FROMINTERCOM_FIELD_NUMBER = 17;
    public static final int FULLSCREENTEXTCOLOR_FIELD_NUMBER = 6;
    public static final int GIFTIMAGE_FIELD_NUMBER = 9;
    public static final int INDIVIDUALCHATPRIORITY_FIELD_NUMBER = 21;
    public static final int INTERCOMHIDEUSERCARD_FIELD_NUMBER = 18;
    public static final int LANDSCAPEAREACOMMON_FIELD_NUMBER = 13;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIORITYLEVEL_FIELD_NUMBER = 12;
    public static final int PUBLICAREACOMMON_FIELD_NUMBER = 8;
    public static final int RTFCONTENT_FIELD_NUMBER = 22;
    public static final int SENDREVIEW_FIELD_NUMBER = 16;
    public static final int USER_FIELD_NUMBER = 2;
    public static final int VISIBLETOSENDER_FIELD_NUMBER = 4;
    private long agreeMsgId_;
    private com.yunke.dy.proto.DyProto$Image backgroundImageV2_;
    private com.yunke.dy.proto.DyProto$Image backgroundImage_;
    private int bitField0_;
    private String chatBy_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private String content_;
    private long eventTime_;
    private boolean fromIntercom_;
    private String fullScreenTextColor_;
    private com.yunke.dy.proto.DyProto$Image giftImage_;
    private int individualChatPriority_;
    private boolean intercomHideUserCard_;
    private com.yunke.dy.proto.DyProto$LandscapeAreaCommon landscapeAreaCommon_;
    private int priorityLevel_;
    private com.yunke.dy.proto.DyProto$PublicAreaCommon publicAreaCommon_;
    private com.yunke.dy.proto.DyProto$Text rtfContent_;
    private boolean sendReview_;
    private com.yunke.dy.proto.DyProto$User user_;
    private boolean visibleToSender_;

    static DyProto$ChatMessage()
    {
        com.yunke.dy.proto.DyProto$ChatMessage v0_1 = new com.yunke.dy.proto.DyProto$ChatMessage();
        com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$ChatMessage, v0_1);
        return;
    }

    private DyProto$ChatMessage()
    {
        this.content_ = "";
        this.fullScreenTextColor_ = "";
        this.chatBy_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$ChatMessage p0, long p1)
    {
        p0.setAgreeMsgId(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBackgroundImage(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBackgroundImageV2(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$ChatMessage p0, String p1)
    {
        p0.setChatBy(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$ChatMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setChatByBytes(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$ChatMessage p0, String p1)
    {
        p0.setContent(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$ChatMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setContentBytes(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$ChatMessage p0, long p1)
    {
        p0.setEventTime(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$ChatMessage p0, boolean p1)
    {
        p0.setFromIntercom(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$ChatMessage p0, String p1)
    {
        p0.setFullScreenTextColor(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$ChatMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setFullScreenTextColorBytes(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setGiftImage(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$ChatMessage p0, int p1)
    {
        p0.setIndividualChatPriority(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$ChatMessage p0, boolean p1)
    {
        p0.setIntercomHideUserCard(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$LandscapeAreaCommon p1)
    {
        p0.setLandscapeAreaCommon(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$ChatMessage p0, int p1)
    {
        p0.setPriorityLevel(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.setPublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.setRtfContent(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$ChatMessage p0, boolean p1)
    {
        p0.setSendReview(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic void W(com.yunke.dy.proto.DyProto$ChatMessage p0, boolean p1)
    {
        p0.setVisibleToSender(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$ChatMessage X()
    {
        return com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearAgreeMsgId();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearBackgroundImage();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearBackgroundImageV2();
        return;
    }

    private void clearAgreeMsgId()
    {
        this.agreeMsgId_ = 0;
        return;
    }

    private void clearBackgroundImage()
    {
        this.backgroundImage_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearBackgroundImageV2()
    {
        this.backgroundImageV2_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearChatBy()
    {
        this.chatBy_ = com.yunke.dy.proto.DyProto$ChatMessage.getDefaultInstance().getChatBy();
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearContent()
    {
        this.content_ = com.yunke.dy.proto.DyProto$ChatMessage.getDefaultInstance().getContent();
        return;
    }

    private void clearEventTime()
    {
        this.eventTime_ = 0;
        return;
    }

    private void clearFromIntercom()
    {
        this.fromIntercom_ = 0;
        return;
    }

    private void clearFullScreenTextColor()
    {
        this.fullScreenTextColor_ = com.yunke.dy.proto.DyProto$ChatMessage.getDefaultInstance().getFullScreenTextColor();
        return;
    }

    private void clearGiftImage()
    {
        this.giftImage_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearIndividualChatPriority()
    {
        this.individualChatPriority_ = 0;
        return;
    }

    private void clearIntercomHideUserCard()
    {
        this.intercomHideUserCard_ = 0;
        return;
    }

    private void clearLandscapeAreaCommon()
    {
        this.landscapeAreaCommon_ = 0;
        this.bitField0_ = (this.bitField0_ & -65);
        return;
    }

    private void clearPriorityLevel()
    {
        this.priorityLevel_ = 0;
        return;
    }

    private void clearPublicAreaCommon()
    {
        this.publicAreaCommon_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearRtfContent()
    {
        this.rtfContent_ = 0;
        this.bitField0_ = (this.bitField0_ & -129);
        return;
    }

    private void clearSendReview()
    {
        this.sendReview_ = 0;
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearVisibleToSender()
    {
        this.visibleToSender_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearChatBy();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearContent();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearEventTime();
        return;
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearFromIntercom();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearFullScreenTextColor();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearGiftImage();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearIndividualChatPriority();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearIntercomHideUserCard();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearLandscapeAreaCommon();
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
        this.bitField0_ = (this.bitField0_ | 4);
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
        this.bitField0_ = (this.bitField0_ | 8);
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

    private void mergeGiftImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.giftImage_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.giftImage_ = p3;
        } else {
            this.giftImage_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.giftImage_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void mergeLandscapeAreaCommon(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder v0_0 = this.landscapeAreaCommon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$LandscapeAreaCommon.getDefaultInstance())) {
            this.landscapeAreaCommon_ = p3;
        } else {
            this.landscapeAreaCommon_ = ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder) com.yunke.dy.proto.DyProto$LandscapeAreaCommon.newBuilder(this.landscapeAreaCommon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 64);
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
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void mergeRtfContent(com.yunke.dy.proto.DyProto$Text p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Text$Builder v0_0 = this.rtfContent_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Text.getDefaultInstance())) {
            this.rtfContent_ = p3;
        } else {
            this.rtfContent_ = ((com.yunke.dy.proto.DyProto$Text) ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.newBuilder(this.rtfContent_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 128);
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearPriorityLevel();
        return;
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage$Builder) com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$ChatMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage$Builder) com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearPublicAreaCommon();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearRtfContent();
        return;
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$ChatMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$ChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearSendReview();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$ChatMessage p0)
    {
        p0.clearVisibleToSender();
        return;
    }

    private void setAgreeMsgId(long p1)
    {
        this.agreeMsgId_ = p1;
        return;
    }

    private void setBackgroundImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.backgroundImage_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setBackgroundImageV2(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.backgroundImageV2_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setChatBy(String p1)
    {
        p1.getClass();
        this.chatBy_ = p1;
        return;
    }

    private void setChatByBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.chatBy_ = p1.toStringUtf8();
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setContent(String p1)
    {
        p1.getClass();
        this.content_ = p1;
        return;
    }

    private void setContentBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.content_ = p1.toStringUtf8();
        return;
    }

    private void setEventTime(long p1)
    {
        this.eventTime_ = p1;
        return;
    }

    private void setFromIntercom(boolean p1)
    {
        this.fromIntercom_ = p1;
        return;
    }

    private void setFullScreenTextColor(String p1)
    {
        p1.getClass();
        this.fullScreenTextColor_ = p1;
        return;
    }

    private void setFullScreenTextColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.fullScreenTextColor_ = p1.toStringUtf8();
        return;
    }

    private void setGiftImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.giftImage_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setIndividualChatPriority(int p1)
    {
        this.individualChatPriority_ = p1;
        return;
    }

    private void setIntercomHideUserCard(boolean p1)
    {
        this.intercomHideUserCard_ = p1;
        return;
    }

    private void setLandscapeAreaCommon(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p1)
    {
        p1.getClass();
        this.landscapeAreaCommon_ = p1;
        this.bitField0_ = (this.bitField0_ | 64);
        return;
    }

    private void setPriorityLevel(int p1)
    {
        this.priorityLevel_ = p1;
        return;
    }

    private void setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p1.getClass();
        this.publicAreaCommon_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setRtfContent(com.yunke.dy.proto.DyProto$Text p1)
    {
        p1.getClass();
        this.rtfContent_ = p1;
        this.bitField0_ = (this.bitField0_ | 128);
        return;
    }

    private void setSendReview(boolean p1)
    {
        this.sendReview_ = p1;
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setVisibleToSender(boolean p1)
    {
        this.visibleToSender_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBackgroundImage(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBackgroundImageV2(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeGiftImage(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$LandscapeAreaCommon p1)
    {
        p0.mergeLandscapeAreaCommon(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.mergePublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$ChatMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.mergeRtfContent(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p23, Object p24, Object p25)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p23.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$ChatMessage();
            case 2:
                return new com.yunke.dy.proto.DyProto$ChatMessage$Builder(0);
            case 3:
                String v4 = "user_";
                String v6 = "visibleToSender_";
                String v8 = "fullScreenTextColor_";
                String v10 = "publicAreaCommon_";
                String v12 = "agreeMsgId_";
                String v14 = "landscapeAreaCommon_";
                String v16 = "sendReview_";
                String v18 = "intercomHideUserCard_";
                String v20 = "individualChatPriority_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE, "     ဉ ဉȈဉȈဉဉ\tဉ\rဉȈဉ", new Object[] {"bitField0_", "rtfContent_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$ChatMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$ChatMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$ChatMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$ChatMessage.PARSER = v0_2;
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

    public long getAgreeMsgId()
    {
        return this.agreeMsgId_;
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

    public String getChatBy()
    {
        return this.chatBy_;
    }

    public com.google.protobuf.ByteString getChatByBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.chatBy_);
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public String getContent()
    {
        return this.content_;
    }

    public com.google.protobuf.ByteString getContentBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.content_);
    }

    public long getEventTime()
    {
        return this.eventTime_;
    }

    public boolean getFromIntercom()
    {
        return this.fromIntercom_;
    }

    public String getFullScreenTextColor()
    {
        return this.fullScreenTextColor_;
    }

    public com.google.protobuf.ByteString getFullScreenTextColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.fullScreenTextColor_);
    }

    public com.yunke.dy.proto.DyProto$Image getGiftImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.giftImage_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public int getIndividualChatPriority()
    {
        return this.individualChatPriority_;
    }

    public boolean getIntercomHideUserCard()
    {
        return this.intercomHideUserCard_;
    }

    public com.yunke.dy.proto.DyProto$LandscapeAreaCommon getLandscapeAreaCommon()
    {
        com.yunke.dy.proto.DyProto$LandscapeAreaCommon v0_1 = this.landscapeAreaCommon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$LandscapeAreaCommon.getDefaultInstance();
        }
        return v0_1;
    }

    public int getPriorityLevel()
    {
        return this.priorityLevel_;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon()
    {
        com.yunke.dy.proto.DyProto$PublicAreaCommon v0_1 = this.publicAreaCommon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Text getRtfContent()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = this.rtfContent_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Text.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getSendReview()
    {
        return this.sendReview_;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getVisibleToSender()
    {
        return this.visibleToSender_;
    }

    public boolean hasBackgroundImage()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasBackgroundImageV2()
    {
        if ((this.bitField0_ & 8) == 0) {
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

    public boolean hasGiftImage()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasLandscapeAreaCommon()
    {
        if ((this.bitField0_ & 64) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPublicAreaCommon()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasRtfContent()
    {
        if ((this.bitField0_ & 128) == 0) {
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
