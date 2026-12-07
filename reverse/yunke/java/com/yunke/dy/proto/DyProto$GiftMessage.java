package com.yunke.dy.proto;
public final class DyProto$GiftMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$GiftMessageOrBuilder {
    public static final int BANNEDDISPLAYEFFECTS_FIELD_NUMBER = 20;
    public static final int CLIENTGIFTSOURCE_FIELD_NUMBER = 30;
    public static final int COMBOCOUNT_FIELD_NUMBER = 6;
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$GiftMessage DEFAULT_INSTANCE = None;
    public static final int DISPLAYFORSELF_FIELD_NUMBER = 25;
    public static final int DIYITEMINFO_FIELD_NUMBER = 27;
    public static final int EFFECTDISPLAYTS_FIELD_NUMBER = 36;
    public static final int FANTICKETCOUNT_FIELD_NUMBER = 3;
    public static final int FORCEDISPLAYEFFECTS_FIELD_NUMBER = 34;
    public static final int GIFTID_FIELD_NUMBER = 2;
    public static final int GIFT_FIELD_NUMBER = 15;
    public static final int GROUPCOUNT_FIELD_NUMBER = 4;
    public static final int GROUPID_FIELD_NUMBER = 11;
    public static final int INCOMETASKGIFTS_FIELD_NUMBER = 12;
    public static final int INTERACTGIFTINFO_FIELD_NUMBER = 26;
    public static final int LOGID_FIELD_NUMBER = 16;
    public static final int MINASSETSETLIST_FIELD_NUMBER = 28;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIORITY_FIELD_NUMBER = 14;
    public static final int PUBLICAREACOMMON_FIELD_NUMBER = 18;
    public static final int REPEATCOUNT_FIELD_NUMBER = 5;
    public static final int REPEATEND_FIELD_NUMBER = 9;
    public static final int ROOMFANTICKETCOUNT_FIELD_NUMBER = 13;
    public static final int SENDTIME_FIELD_NUMBER = 33;
    public static final int SENDTYPE_FIELD_NUMBER = 17;
    public static final int TEXTEFFECT_FIELD_NUMBER = 10;
    public static final int TOTALCOUNT_FIELD_NUMBER = 29;
    public static final int TOUSERIDSLIST_FIELD_NUMBER = 32;
    public static final int TOUSER_FIELD_NUMBER = 8;
    public static final int TRACEID_FIELD_NUMBER = 35;
    public static final int TRAYDISPLAYTEXT_FIELD_NUMBER = 19;
    public static final int USER_FIELD_NUMBER = 7;
    private long bannedDisplayEffects_;
    private int bitField0_;
    private int clientGiftSource_;
    private long comboCount_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private boolean displayForSelf_;
    private String diyItemInfo_;
    private long effectDisplayTs_;
    private long fanTicketCount_;
    private long forceDisplayEffects_;
    private long giftId_;
    private com.yunke.dy.proto.DyProto$GiftStruct gift_;
    private long groupCount_;
    private long groupId_;
    private long incomeTaskgifts_;
    private String interactGiftInfo_;
    private String logId_;
    private int minAssetSetListMemoizedSerializedSize;
    private com.google.protobuf.Internal$LongList minAssetSetList_;
    private com.yunke.dy.proto.DyProto$GiftIMPriority priority_;
    private com.yunke.dy.proto.DyProto$PublicAreaCommon publicAreaCommon_;
    private long repeatCount_;
    private int repeatEnd_;
    private long roomFanTicketCount_;
    private long sendTime_;
    private long sendType_;
    private com.yunke.dy.proto.DyProto$TextEffect textEffect_;
    private int toUserIdsListMemoizedSerializedSize;
    private com.google.protobuf.Internal$LongList toUserIdsList_;
    private com.yunke.dy.proto.DyProto$User toUser_;
    private long totalCount_;
    private String traceId_;
    private com.yunke.dy.proto.DyProto$Text trayDisplayText_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$GiftMessage()
    {
        com.yunke.dy.proto.DyProto$GiftMessage v0_1 = new com.yunke.dy.proto.DyProto$GiftMessage();
        com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$GiftMessage, v0_1);
        return;
    }

    private DyProto$GiftMessage()
    {
        this.minAssetSetListMemoizedSerializedSize = -1;
        this.toUserIdsListMemoizedSerializedSize = -1;
        this.logId_ = "";
        this.interactGiftInfo_ = "";
        this.diyItemInfo_ = "";
        this.minAssetSetList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        this.toUserIdsList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        this.traceId_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearSendTime();
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$GiftMessage A0()
    {
        return com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearSendType();
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearTextEffect();
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearToUser();
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearToUserIdsList();
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearTotalCount();
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearTraceId();
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearTrayDisplayText();
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$GiftStruct p1)
    {
        p0.mergeGift(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$GiftIMPriority p1)
    {
        p0.mergePriority(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.mergePublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$TextEffect p1)
    {
        p0.mergeTextEffect(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeToUser(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.mergeTrayDisplayText(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setBannedDisplayEffects(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$GiftMessage p0, int p1)
    {
        p0.setClientGiftSource(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setComboCount(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$GiftMessage p0, boolean p1)
    {
        p0.setDisplayForSelf(p1);
        return;
    }

    public static bridge synthetic void W(com.yunke.dy.proto.DyProto$GiftMessage p0, String p1)
    {
        p0.setDiyItemInfo(p1);
        return;
    }

    public static bridge synthetic void X(com.yunke.dy.proto.DyProto$GiftMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setDiyItemInfoBytes(p1);
        return;
    }

    public static bridge synthetic void Y(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setEffectDisplayTs(p1);
        return;
    }

    public static bridge synthetic void Z(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setFanTicketCount(p1);
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$GiftMessage p0, Iterable p1)
    {
        p0.addAllMinAssetSetList(p1);
        return;
    }

    public static bridge synthetic void a0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setForceDisplayEffects(p1);
        return;
    }

    private void addAllMinAssetSetList(Iterable p1)
    {
        this.ensureMinAssetSetListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.minAssetSetList_);
        return;
    }

    private void addAllToUserIdsList(Iterable p1)
    {
        this.ensureToUserIdsListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.toUserIdsList_);
        return;
    }

    private void addMinAssetSetList(long p1)
    {
        this.ensureMinAssetSetListIsMutable();
        this.minAssetSetList_.addLong(p1);
        return;
    }

    private void addToUserIdsList(long p1)
    {
        this.ensureToUserIdsListIsMutable();
        this.toUserIdsList_.addLong(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$GiftMessage p0, Iterable p1)
    {
        p0.addAllToUserIdsList(p1);
        return;
    }

    public static bridge synthetic void b0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$GiftStruct p1)
    {
        p0.setGift(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.addMinAssetSetList(p1);
        return;
    }

    public static bridge synthetic void c0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setGiftId(p1);
        return;
    }

    private void clearBannedDisplayEffects()
    {
        this.bannedDisplayEffects_ = 0;
        return;
    }

    private void clearClientGiftSource()
    {
        this.clientGiftSource_ = 0;
        return;
    }

    private void clearComboCount()
    {
        this.comboCount_ = 0;
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearDisplayForSelf()
    {
        this.displayForSelf_ = 0;
        return;
    }

    private void clearDiyItemInfo()
    {
        this.diyItemInfo_ = com.yunke.dy.proto.DyProto$GiftMessage.getDefaultInstance().getDiyItemInfo();
        return;
    }

    private void clearEffectDisplayTs()
    {
        this.effectDisplayTs_ = 0;
        return;
    }

    private void clearFanTicketCount()
    {
        this.fanTicketCount_ = 0;
        return;
    }

    private void clearForceDisplayEffects()
    {
        this.forceDisplayEffects_ = 0;
        return;
    }

    private void clearGift()
    {
        this.gift_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearGiftId()
    {
        this.giftId_ = 0;
        return;
    }

    private void clearGroupCount()
    {
        this.groupCount_ = 0;
        return;
    }

    private void clearGroupId()
    {
        this.groupId_ = 0;
        return;
    }

    private void clearIncomeTaskgifts()
    {
        this.incomeTaskgifts_ = 0;
        return;
    }

    private void clearInteractGiftInfo()
    {
        this.interactGiftInfo_ = com.yunke.dy.proto.DyProto$GiftMessage.getDefaultInstance().getInteractGiftInfo();
        return;
    }

    private void clearLogId()
    {
        this.logId_ = com.yunke.dy.proto.DyProto$GiftMessage.getDefaultInstance().getLogId();
        return;
    }

    private void clearMinAssetSetList()
    {
        this.minAssetSetList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    private void clearPriority()
    {
        this.priority_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearPublicAreaCommon()
    {
        this.publicAreaCommon_ = 0;
        this.bitField0_ = (this.bitField0_ & -65);
        return;
    }

    private void clearRepeatCount()
    {
        this.repeatCount_ = 0;
        return;
    }

    private void clearRepeatEnd()
    {
        this.repeatEnd_ = 0;
        return;
    }

    private void clearRoomFanTicketCount()
    {
        this.roomFanTicketCount_ = 0;
        return;
    }

    private void clearSendTime()
    {
        this.sendTime_ = 0;
        return;
    }

    private void clearSendType()
    {
        this.sendType_ = 0;
        return;
    }

    private void clearTextEffect()
    {
        this.textEffect_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearToUser()
    {
        this.toUser_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearToUserIdsList()
    {
        this.toUserIdsList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    private void clearTotalCount()
    {
        this.totalCount_ = 0;
        return;
    }

    private void clearTraceId()
    {
        this.traceId_ = com.yunke.dy.proto.DyProto$GiftMessage.getDefaultInstance().getTraceId();
        return;
    }

    private void clearTrayDisplayText()
    {
        this.trayDisplayText_ = 0;
        this.bitField0_ = (this.bitField0_ & -129);
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.addToUserIdsList(p1);
        return;
    }

    public static bridge synthetic void d0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setGroupCount(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearBannedDisplayEffects();
        return;
    }

    public static bridge synthetic void e0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setGroupId(p1);
        return;
    }

    private void ensureMinAssetSetListIsMutable()
    {
        com.google.protobuf.Internal$LongList v0_0 = this.minAssetSetList_;
        if (!v0_0.isModifiable()) {
            this.minAssetSetList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    private void ensureToUserIdsListIsMutable()
    {
        com.google.protobuf.Internal$LongList v0_0 = this.toUserIdsList_;
        if (!v0_0.isModifiable()) {
            this.toUserIdsList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearClientGiftSource();
        return;
    }

    public static bridge synthetic void f0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setIncomeTaskgifts(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearComboCount();
        return;
    }

    public static bridge synthetic void g0(com.yunke.dy.proto.DyProto$GiftMessage p0, String p1)
    {
        p0.setInteractGiftInfo(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void h0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setInteractGiftInfoBytes(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearDisplayForSelf();
        return;
    }

    public static bridge synthetic void i0(com.yunke.dy.proto.DyProto$GiftMessage p0, String p1)
    {
        p0.setLogId(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearDiyItemInfo();
        return;
    }

    public static bridge synthetic void j0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setLogIdBytes(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearEffectDisplayTs();
        return;
    }

    public static bridge synthetic void k0(com.yunke.dy.proto.DyProto$GiftMessage p0, int p1, long p2)
    {
        p0.setMinAssetSetList(p1, p2);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearFanTicketCount();
        return;
    }

    public static bridge synthetic void l0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$GiftIMPriority p1)
    {
        p0.setPriority(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearForceDisplayEffects();
        return;
    }

    public static bridge synthetic void m0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.setPublicAreaCommon(p1);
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

    private void mergeGift(com.yunke.dy.proto.DyProto$GiftStruct p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$GiftStruct$Builder v0_0 = this.gift_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance())) {
            this.gift_ = p3;
        } else {
            this.gift_ = ((com.yunke.dy.proto.DyProto$GiftStruct) ((com.yunke.dy.proto.DyProto$GiftStruct$Builder) com.yunke.dy.proto.DyProto$GiftStruct.newBuilder(this.gift_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void mergePriority(com.yunke.dy.proto.DyProto$GiftIMPriority p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$GiftIMPriority$Builder v0_0 = this.priority_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$GiftIMPriority.getDefaultInstance())) {
            this.priority_ = p3;
        } else {
            this.priority_ = ((com.yunke.dy.proto.DyProto$GiftIMPriority) ((com.yunke.dy.proto.DyProto$GiftIMPriority$Builder) com.yunke.dy.proto.DyProto$GiftIMPriority.newBuilder(this.priority_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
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
        this.bitField0_ = (this.bitField0_ | 64);
        return;
    }

    private void mergeTextEffect(com.yunke.dy.proto.DyProto$TextEffect p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextEffect$Builder v0_0 = this.textEffect_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextEffect.getDefaultInstance())) {
            this.textEffect_ = p3;
        } else {
            this.textEffect_ = ((com.yunke.dy.proto.DyProto$TextEffect) ((com.yunke.dy.proto.DyProto$TextEffect$Builder) com.yunke.dy.proto.DyProto$TextEffect.newBuilder(this.textEffect_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeToUser(com.yunke.dy.proto.DyProto$User p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$User$Builder v0_0 = this.toUser_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$User.getDefaultInstance())) {
            this.toUser_ = p3;
        } else {
            this.toUser_ = ((com.yunke.dy.proto.DyProto$User) ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.newBuilder(this.toUser_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeTrayDisplayText(com.yunke.dy.proto.DyProto$Text p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Text$Builder v0_0 = this.trayDisplayText_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Text.getDefaultInstance())) {
            this.trayDisplayText_ = p3;
        } else {
            this.trayDisplayText_ = ((com.yunke.dy.proto.DyProto$Text) ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.newBuilder(this.trayDisplayText_).mergeFrom(p3)).buildPartial());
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearGift();
        return;
    }

    public static bridge synthetic void n0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setRepeatCount(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage$Builder) com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$GiftMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage$Builder) com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearGiftId();
        return;
    }

    public static bridge synthetic void o0(com.yunke.dy.proto.DyProto$GiftMessage p0, int p1)
    {
        p0.setRepeatEnd(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearGroupCount();
        return;
    }

    public static bridge synthetic void p0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setRoomFanTicketCount(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearGroupId();
        return;
    }

    public static bridge synthetic void q0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setSendTime(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearIncomeTaskgifts();
        return;
    }

    public static bridge synthetic void r0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setSendType(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearInteractGiftInfo();
        return;
    }

    public static bridge synthetic void s0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$TextEffect p1)
    {
        p0.setTextEffect(p1);
        return;
    }

    private void setBannedDisplayEffects(long p1)
    {
        this.bannedDisplayEffects_ = p1;
        return;
    }

    private void setClientGiftSource(int p1)
    {
        this.clientGiftSource_ = p1;
        return;
    }

    private void setComboCount(long p1)
    {
        this.comboCount_ = p1;
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setDisplayForSelf(boolean p1)
    {
        this.displayForSelf_ = p1;
        return;
    }

    private void setDiyItemInfo(String p1)
    {
        p1.getClass();
        this.diyItemInfo_ = p1;
        return;
    }

    private void setDiyItemInfoBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.diyItemInfo_ = p1.toStringUtf8();
        return;
    }

    private void setEffectDisplayTs(long p1)
    {
        this.effectDisplayTs_ = p1;
        return;
    }

    private void setFanTicketCount(long p1)
    {
        this.fanTicketCount_ = p1;
        return;
    }

    private void setForceDisplayEffects(long p1)
    {
        this.forceDisplayEffects_ = p1;
        return;
    }

    private void setGift(com.yunke.dy.proto.DyProto$GiftStruct p1)
    {
        p1.getClass();
        this.gift_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setGiftId(long p1)
    {
        this.giftId_ = p1;
        return;
    }

    private void setGroupCount(long p1)
    {
        this.groupCount_ = p1;
        return;
    }

    private void setGroupId(long p1)
    {
        this.groupId_ = p1;
        return;
    }

    private void setIncomeTaskgifts(long p1)
    {
        this.incomeTaskgifts_ = p1;
        return;
    }

    private void setInteractGiftInfo(String p1)
    {
        p1.getClass();
        this.interactGiftInfo_ = p1;
        return;
    }

    private void setInteractGiftInfoBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.interactGiftInfo_ = p1.toStringUtf8();
        return;
    }

    private void setLogId(String p1)
    {
        p1.getClass();
        this.logId_ = p1;
        return;
    }

    private void setLogIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.logId_ = p1.toStringUtf8();
        return;
    }

    private void setMinAssetSetList(int p1, long p2)
    {
        this.ensureMinAssetSetListIsMutable();
        this.minAssetSetList_.setLong(p1, p2);
        return;
    }

    private void setPriority(com.yunke.dy.proto.DyProto$GiftIMPriority p1)
    {
        p1.getClass();
        this.priority_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p1.getClass();
        this.publicAreaCommon_ = p1;
        this.bitField0_ = (this.bitField0_ | 64);
        return;
    }

    private void setRepeatCount(long p1)
    {
        this.repeatCount_ = p1;
        return;
    }

    private void setRepeatEnd(int p1)
    {
        this.repeatEnd_ = p1;
        return;
    }

    private void setRoomFanTicketCount(long p1)
    {
        this.roomFanTicketCount_ = p1;
        return;
    }

    private void setSendTime(long p1)
    {
        this.sendTime_ = p1;
        return;
    }

    private void setSendType(long p1)
    {
        this.sendType_ = p1;
        return;
    }

    private void setTextEffect(com.yunke.dy.proto.DyProto$TextEffect p1)
    {
        p1.getClass();
        this.textEffect_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setToUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.toUser_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setToUserIdsList(int p1, long p2)
    {
        this.ensureToUserIdsListIsMutable();
        this.toUserIdsList_.setLong(p1, p2);
        return;
    }

    private void setTotalCount(long p1)
    {
        this.totalCount_ = p1;
        return;
    }

    private void setTraceId(String p1)
    {
        p1.getClass();
        this.traceId_ = p1;
        return;
    }

    private void setTraceIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.traceId_ = p1.toStringUtf8();
        return;
    }

    private void setTrayDisplayText(com.yunke.dy.proto.DyProto$Text p1)
    {
        p1.getClass();
        this.trayDisplayText_ = p1;
        this.bitField0_ = (this.bitField0_ | 128);
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearLogId();
        return;
    }

    public static bridge synthetic void t0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setToUser(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearMinAssetSetList();
        return;
    }

    public static bridge synthetic void u0(com.yunke.dy.proto.DyProto$GiftMessage p0, int p1, long p2)
    {
        p0.setToUserIdsList(p1, p2);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearPriority();
        return;
    }

    public static bridge synthetic void v0(com.yunke.dy.proto.DyProto$GiftMessage p0, long p1)
    {
        p0.setTotalCount(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearPublicAreaCommon();
        return;
    }

    public static bridge synthetic void w0(com.yunke.dy.proto.DyProto$GiftMessage p0, String p1)
    {
        p0.setTraceId(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearRepeatCount();
        return;
    }

    public static bridge synthetic void x0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setTraceIdBytes(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearRepeatEnd();
        return;
    }

    public static bridge synthetic void y0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.setTrayDisplayText(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$GiftMessage p0)
    {
        p0.clearRoomFanTicketCount();
        return;
    }

    public static bridge synthetic void z0(com.yunke.dy.proto.DyProto$GiftMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p35, Object p36, Object p37)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p35.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$GiftMessage();
            case 2:
                return new com.yunke.dy.proto.DyProto$GiftMessage$Builder(0);
            case 3:
                String v4 = "giftId_";
                String v6 = "groupCount_";
                String v8 = "comboCount_";
                String v10 = "toUser_";
                String v12 = "textEffect_";
                String v14 = "incomeTaskgifts_";
                String v16 = "priority_";
                String v18 = "logId_";
                String v20 = "publicAreaCommon_";
                String v22 = "bannedDisplayEffects_";
                String v24 = "interactGiftInfo_";
                String v26 = "minAssetSetList_";
                String v28 = "clientGiftSource_";
                String v30 = "sendTime_";
                String v32 = "traceId_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE, "  $  ဉ ဉဉ\t\nဉ\rဉဉȈဉဉȈȈ& &!\"#Ȉ$", new Object[] {"bitField0_", "effectDisplayTs_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$GiftMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$GiftMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$GiftMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$GiftMessage.PARSER = v0_2;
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

    public long getBannedDisplayEffects()
    {
        return this.bannedDisplayEffects_;
    }

    public int getClientGiftSource()
    {
        return this.clientGiftSource_;
    }

    public long getComboCount()
    {
        return this.comboCount_;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getDisplayForSelf()
    {
        return this.displayForSelf_;
    }

    public String getDiyItemInfo()
    {
        return this.diyItemInfo_;
    }

    public com.google.protobuf.ByteString getDiyItemInfoBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.diyItemInfo_);
    }

    public long getEffectDisplayTs()
    {
        return this.effectDisplayTs_;
    }

    public long getFanTicketCount()
    {
        return this.fanTicketCount_;
    }

    public long getForceDisplayEffects()
    {
        return this.forceDisplayEffects_;
    }

    public com.yunke.dy.proto.DyProto$GiftStruct getGift()
    {
        com.yunke.dy.proto.DyProto$GiftStruct v0_1 = this.gift_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance();
        }
        return v0_1;
    }

    public long getGiftId()
    {
        return this.giftId_;
    }

    public long getGroupCount()
    {
        return this.groupCount_;
    }

    public long getGroupId()
    {
        return this.groupId_;
    }

    public long getIncomeTaskgifts()
    {
        return this.incomeTaskgifts_;
    }

    public String getInteractGiftInfo()
    {
        return this.interactGiftInfo_;
    }

    public com.google.protobuf.ByteString getInteractGiftInfoBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.interactGiftInfo_);
    }

    public String getLogId()
    {
        return this.logId_;
    }

    public com.google.protobuf.ByteString getLogIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.logId_);
    }

    public long getMinAssetSetList(int p1)
    {
        return this.minAssetSetList_.getLong(p1);
    }

    public int getMinAssetSetListCount()
    {
        return this.minAssetSetList_.size();
    }

    public java.util.List getMinAssetSetListList()
    {
        return this.minAssetSetList_;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority getPriority()
    {
        com.yunke.dy.proto.DyProto$GiftIMPriority v0_1 = this.priority_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$GiftIMPriority.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon()
    {
        com.yunke.dy.proto.DyProto$PublicAreaCommon v0_1 = this.publicAreaCommon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance();
        }
        return v0_1;
    }

    public long getRepeatCount()
    {
        return this.repeatCount_;
    }

    public int getRepeatEnd()
    {
        return this.repeatEnd_;
    }

    public long getRoomFanTicketCount()
    {
        return this.roomFanTicketCount_;
    }

    public long getSendTime()
    {
        return this.sendTime_;
    }

    public long getSendType()
    {
        return this.sendType_;
    }

    public com.yunke.dy.proto.DyProto$TextEffect getTextEffect()
    {
        com.yunke.dy.proto.DyProto$TextEffect v0_1 = this.textEffect_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextEffect.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$User getToUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.toUser_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public long getToUserIdsList(int p1)
    {
        return this.toUserIdsList_.getLong(p1);
    }

    public int getToUserIdsListCount()
    {
        return this.toUserIdsList_.size();
    }

    public java.util.List getToUserIdsListList()
    {
        return this.toUserIdsList_;
    }

    public long getTotalCount()
    {
        return this.totalCount_;
    }

    public String getTraceId()
    {
        return this.traceId_;
    }

    public com.google.protobuf.ByteString getTraceIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.traceId_);
    }

    public com.yunke.dy.proto.DyProto$Text getTrayDisplayText()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = this.trayDisplayText_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Text.getDefaultInstance();
        }
        return v0_1;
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

    public boolean hasGift()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPriority()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPublicAreaCommon()
    {
        if ((this.bitField0_ & 64) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasTextEffect()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasToUser()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasTrayDisplayText()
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
