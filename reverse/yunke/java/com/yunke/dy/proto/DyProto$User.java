package com.yunke.dy.proto;
public final class DyProto$User extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$UserOrBuilder {
    public static final int AGERANGE_FIELD_NUMBER = 1045;
    public static final int AVATARBORDER_FIELD_NUMBER = 27;
    public static final int AVATARLARGE_FIELD_NUMBER = 11;
    public static final int AVATARMEDIUM_FIELD_NUMBER = 10;
    public static final int AVATARTHUMB_FIELD_NUMBER = 9;
    public static final int BADGEIMAGELIST_FIELD_NUMBER = 21;
    public static final int BIRTHDAY_FIELD_NUMBER = 7;
    public static final int CITY_FIELD_NUMBER = 14;
    public static final int CREATETIME_FIELD_NUMBER = 16;
    private static final com.yunke.dy.proto.DyProto$User DEFAULT_INSTANCE = None;
    public static final int DISPLAYID_FIELD_NUMBER = 38;
    public static final int EXPERIENCE_FIELD_NUMBER = 13;
    public static final int FANTICKETCOUNT_FIELD_NUMBER = 1022;
    public static final int FOLLOWINFO_FIELD_NUMBER = 22;
    public static final int GENDER_FIELD_NUMBER = 4;
    public static final int IDSTR_FIELD_NUMBER = 1028;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INCOMESHAREPERCENT_FIELD_NUMBER = 20;
    public static final int LEVEL_FIELD_NUMBER = 6;
    public static final int MEDAL_FIELD_NUMBER = 28;
    public static final int MODIFYTIME_FIELD_NUMBER = 17;
    public static final int NICKNAME_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int REALTIMEICONSLIST_FIELD_NUMBER = 29;
    public static final int SECRET_FIELD_NUMBER = 18;
    public static final int SECUID_FIELD_NUMBER = 46;
    public static final int SHAREQRCODEURI_FIELD_NUMBER = 19;
    public static final int SHORTID_FIELD_NUMBER = 2;
    public static final int SIGNATURE_FIELD_NUMBER = 5;
    public static final int SPECIALID_FIELD_NUMBER = 26;
    public static final int STATUS_FIELD_NUMBER = 15;
    public static final int TELEPHONE_FIELD_NUMBER = 8;
    public static final int VERIFIED_FIELD_NUMBER = 12;
    private int ageRange_;
    private com.yunke.dy.proto.DyProto$Image avatarBorder_;
    private com.yunke.dy.proto.DyProto$Image avatarLarge_;
    private com.yunke.dy.proto.DyProto$Image avatarMedium_;
    private com.yunke.dy.proto.DyProto$Image avatarThumb_;
    private com.google.protobuf.Internal$ProtobufList badgeImageList_;
    private long birthday_;
    private int bitField0_;
    private String city_;
    private long createTime_;
    private String displayId_;
    private int experience_;
    private long fanTicketCount_;
    private com.yunke.dy.proto.DyProto$FollowInfo followInfo_;
    private int gender_;
    private String idStr_;
    private long id_;
    private int incomeSharePercent_;
    private int level_;
    private com.yunke.dy.proto.DyProto$Image medal_;
    private long modifyTime_;
    private String nickName_;
    private com.google.protobuf.Internal$ProtobufList realTimeIconsList_;
    private String secUid_;
    private int secret_;
    private String shareQrcodeUri_;
    private long shortId_;
    private String signature_;
    private String specialId_;
    private int status_;
    private String telephone_;
    private boolean verified_;

    static DyProto$User()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = new com.yunke.dy.proto.DyProto$User();
        com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$User, v0_1);
        return;
    }

    private DyProto$User()
    {
        this.nickName_ = "";
        this.signature_ = "";
        this.telephone_ = "";
        this.city_ = "";
        this.shareQrcodeUri_ = "";
        this.badgeImageList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.specialId_ = "";
        this.realTimeIconsList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.displayId_ = "";
        this.secUid_ = "";
        this.idStr_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearNickName();
        return;
    }

    public static bridge synthetic void A0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setSignatureBytes(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearRealTimeIconsList();
        return;
    }

    public static bridge synthetic void B0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setSpecialId(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearSecUid();
        return;
    }

    public static bridge synthetic void C0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setSpecialIdBytes(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearSecret();
        return;
    }

    public static bridge synthetic void D0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setStatus(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearShareQrcodeUri();
        return;
    }

    public static bridge synthetic void E0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setTelephone(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearShortId();
        return;
    }

    public static bridge synthetic void F0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setTelephoneBytes(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearSignature();
        return;
    }

    public static bridge synthetic void G0(com.yunke.dy.proto.DyProto$User p0, boolean p1)
    {
        p0.setVerified(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearSpecialId();
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$User H0()
    {
        return com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearStatus();
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearTelephone();
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearVerified();
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeAvatarBorder(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeAvatarLarge(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeAvatarMedium(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeAvatarThumb(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$FollowInfo p1)
    {
        p0.mergeFollowInfo(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeMedal(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.removeBadgeImageList(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.removeRealTimeIconsList(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setAgeRange(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setAvatarBorder(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setAvatarLarge(p1);
        return;
    }

    public static bridge synthetic void W(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setAvatarMedium(p1);
        return;
    }

    public static bridge synthetic void X(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setAvatarThumb(p1);
        return;
    }

    public static bridge synthetic void Y(com.yunke.dy.proto.DyProto$User p0, int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p0.setBadgeImageList(p1, p2);
        return;
    }

    public static bridge synthetic void Z(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setBirthday(p1);
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$User p0, Iterable p1)
    {
        p0.addAllBadgeImageList(p1);
        return;
    }

    public static bridge synthetic void a0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setCity(p1);
        return;
    }

    private void addAllBadgeImageList(Iterable p1)
    {
        this.ensureBadgeImageListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.badgeImageList_);
        return;
    }

    private void addAllRealTimeIconsList(Iterable p1)
    {
        this.ensureRealTimeIconsListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.realTimeIconsList_);
        return;
    }

    private void addBadgeImageList(int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p2.getClass();
        this.ensureBadgeImageListIsMutable();
        this.badgeImageList_.add(p1, p2);
        return;
    }

    private void addBadgeImageList(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.ensureBadgeImageListIsMutable();
        this.badgeImageList_.add(p1);
        return;
    }

    private void addRealTimeIconsList(int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p2.getClass();
        this.ensureRealTimeIconsListIsMutable();
        this.realTimeIconsList_.add(p1, p2);
        return;
    }

    private void addRealTimeIconsList(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.ensureRealTimeIconsListIsMutable();
        this.realTimeIconsList_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$User p0, Iterable p1)
    {
        p0.addAllRealTimeIconsList(p1);
        return;
    }

    public static bridge synthetic void b0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setCityBytes(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$User p0, int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p0.addBadgeImageList(p1, p2);
        return;
    }

    public static bridge synthetic void c0(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setCreateTime(p1);
        return;
    }

    private void clearAgeRange()
    {
        this.ageRange_ = 0;
        return;
    }

    private void clearAvatarBorder()
    {
        this.avatarBorder_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearAvatarLarge()
    {
        this.avatarLarge_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearAvatarMedium()
    {
        this.avatarMedium_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearAvatarThumb()
    {
        this.avatarThumb_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearBadgeImageList()
    {
        this.badgeImageList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearBirthday()
    {
        this.birthday_ = 0;
        return;
    }

    private void clearCity()
    {
        this.city_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getCity();
        return;
    }

    private void clearCreateTime()
    {
        this.createTime_ = 0;
        return;
    }

    private void clearDisplayId()
    {
        this.displayId_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getDisplayId();
        return;
    }

    private void clearExperience()
    {
        this.experience_ = 0;
        return;
    }

    private void clearFanTicketCount()
    {
        this.fanTicketCount_ = 0;
        return;
    }

    private void clearFollowInfo()
    {
        this.followInfo_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearGender()
    {
        this.gender_ = 0;
        return;
    }

    private void clearId()
    {
        this.id_ = 0;
        return;
    }

    private void clearIdStr()
    {
        this.idStr_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getIdStr();
        return;
    }

    private void clearIncomeSharePercent()
    {
        this.incomeSharePercent_ = 0;
        return;
    }

    private void clearLevel()
    {
        this.level_ = 0;
        return;
    }

    private void clearMedal()
    {
        this.medal_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearModifyTime()
    {
        this.modifyTime_ = 0;
        return;
    }

    private void clearNickName()
    {
        this.nickName_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getNickName();
        return;
    }

    private void clearRealTimeIconsList()
    {
        this.realTimeIconsList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearSecUid()
    {
        this.secUid_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getSecUid();
        return;
    }

    private void clearSecret()
    {
        this.secret_ = 0;
        return;
    }

    private void clearShareQrcodeUri()
    {
        this.shareQrcodeUri_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getShareQrcodeUri();
        return;
    }

    private void clearShortId()
    {
        this.shortId_ = 0;
        return;
    }

    private void clearSignature()
    {
        this.signature_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getSignature();
        return;
    }

    private void clearSpecialId()
    {
        this.specialId_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getSpecialId();
        return;
    }

    private void clearStatus()
    {
        this.status_ = 0;
        return;
    }

    private void clearTelephone()
    {
        this.telephone_ = com.yunke.dy.proto.DyProto$User.getDefaultInstance().getTelephone();
        return;
    }

    private void clearVerified()
    {
        this.verified_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.addBadgeImageList(p1);
        return;
    }

    public static bridge synthetic void d0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setDisplayId(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$User p0, int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p0.addRealTimeIconsList(p1, p2);
        return;
    }

    public static bridge synthetic void e0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setDisplayIdBytes(p1);
        return;
    }

    private void ensureBadgeImageListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.badgeImageList_;
        if (!v0_0.isModifiable()) {
            this.badgeImageList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    private void ensureRealTimeIconsListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.realTimeIconsList_;
        if (!v0_0.isModifiable()) {
            this.realTimeIconsList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.addRealTimeIconsList(p1);
        return;
    }

    public static bridge synthetic void f0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setExperience(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearAgeRange();
        return;
    }

    public static bridge synthetic void g0(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setFanTicketCount(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$User getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearAvatarBorder();
        return;
    }

    public static bridge synthetic void h0(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$FollowInfo p1)
    {
        p0.setFollowInfo(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearAvatarLarge();
        return;
    }

    public static bridge synthetic void i0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setGender(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearAvatarMedium();
        return;
    }

    public static bridge synthetic void j0(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setId(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearAvatarThumb();
        return;
    }

    public static bridge synthetic void k0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setIdStr(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearBadgeImageList();
        return;
    }

    public static bridge synthetic void l0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setIdStrBytes(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearBirthday();
        return;
    }

    public static bridge synthetic void m0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setIncomeSharePercent(p1);
        return;
    }

    private void mergeAvatarBorder(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.avatarBorder_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.avatarBorder_ = p3;
        } else {
            this.avatarBorder_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.avatarBorder_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void mergeAvatarLarge(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.avatarLarge_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.avatarLarge_ = p3;
        } else {
            this.avatarLarge_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.avatarLarge_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeAvatarMedium(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.avatarMedium_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.avatarMedium_ = p3;
        } else {
            this.avatarMedium_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.avatarMedium_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergeAvatarThumb(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.avatarThumb_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.avatarThumb_ = p3;
        } else {
            this.avatarThumb_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.avatarThumb_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeFollowInfo(com.yunke.dy.proto.DyProto$FollowInfo p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$FollowInfo$Builder v0_0 = this.followInfo_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$FollowInfo.getDefaultInstance())) {
            this.followInfo_ = p3;
        } else {
            this.followInfo_ = ((com.yunke.dy.proto.DyProto$FollowInfo) ((com.yunke.dy.proto.DyProto$FollowInfo$Builder) com.yunke.dy.proto.DyProto$FollowInfo.newBuilder(this.followInfo_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeMedal(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.medal_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.medal_ = p3;
        } else {
            this.medal_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.medal_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearCity();
        return;
    }

    public static bridge synthetic void n0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setLevel(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$User$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$User$Builder newBuilder(com.yunke.dy.proto.DyProto$User p1)
    {
        return ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearCreateTime();
        return;
    }

    public static bridge synthetic void o0(com.yunke.dy.proto.DyProto$User p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setMedal(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearDisplayId();
        return;
    }

    public static bridge synthetic void p0(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setModifyTime(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$User parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$User parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$User) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearExperience();
        return;
    }

    public static bridge synthetic void q0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setNickName(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearFanTicketCount();
        return;
    }

    public static bridge synthetic void r0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setNickNameBytes(p1);
        return;
    }

    private void removeBadgeImageList(int p1)
    {
        this.ensureBadgeImageListIsMutable();
        this.badgeImageList_.remove(p1);
        return;
    }

    private void removeRealTimeIconsList(int p1)
    {
        this.ensureRealTimeIconsListIsMutable();
        this.realTimeIconsList_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearFollowInfo();
        return;
    }

    public static bridge synthetic void s0(com.yunke.dy.proto.DyProto$User p0, int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p0.setRealTimeIconsList(p1, p2);
        return;
    }

    private void setAgeRange(int p1)
    {
        this.ageRange_ = p1;
        return;
    }

    private void setAvatarBorder(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.avatarBorder_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setAvatarLarge(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.avatarLarge_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setAvatarMedium(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.avatarMedium_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setAvatarThumb(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.avatarThumb_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setBadgeImageList(int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p2.getClass();
        this.ensureBadgeImageListIsMutable();
        this.badgeImageList_.set(p1, p2);
        return;
    }

    private void setBirthday(long p1)
    {
        this.birthday_ = p1;
        return;
    }

    private void setCity(String p1)
    {
        p1.getClass();
        this.city_ = p1;
        return;
    }

    private void setCityBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.city_ = p1.toStringUtf8();
        return;
    }

    private void setCreateTime(long p1)
    {
        this.createTime_ = p1;
        return;
    }

    private void setDisplayId(String p1)
    {
        p1.getClass();
        this.displayId_ = p1;
        return;
    }

    private void setDisplayIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.displayId_ = p1.toStringUtf8();
        return;
    }

    private void setExperience(int p1)
    {
        this.experience_ = p1;
        return;
    }

    private void setFanTicketCount(long p1)
    {
        this.fanTicketCount_ = p1;
        return;
    }

    private void setFollowInfo(com.yunke.dy.proto.DyProto$FollowInfo p1)
    {
        p1.getClass();
        this.followInfo_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setGender(int p1)
    {
        this.gender_ = p1;
        return;
    }

    private void setId(long p1)
    {
        this.id_ = p1;
        return;
    }

    private void setIdStr(String p1)
    {
        p1.getClass();
        this.idStr_ = p1;
        return;
    }

    private void setIdStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.idStr_ = p1.toStringUtf8();
        return;
    }

    private void setIncomeSharePercent(int p1)
    {
        this.incomeSharePercent_ = p1;
        return;
    }

    private void setLevel(int p1)
    {
        this.level_ = p1;
        return;
    }

    private void setMedal(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.medal_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setModifyTime(long p1)
    {
        this.modifyTime_ = p1;
        return;
    }

    private void setNickName(String p1)
    {
        p1.getClass();
        this.nickName_ = p1;
        return;
    }

    private void setNickNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.nickName_ = p1.toStringUtf8();
        return;
    }

    private void setRealTimeIconsList(int p1, com.yunke.dy.proto.DyProto$Image p2)
    {
        p2.getClass();
        this.ensureRealTimeIconsListIsMutable();
        this.realTimeIconsList_.set(p1, p2);
        return;
    }

    private void setSecUid(String p1)
    {
        p1.getClass();
        this.secUid_ = p1;
        return;
    }

    private void setSecUidBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.secUid_ = p1.toStringUtf8();
        return;
    }

    private void setSecret(int p1)
    {
        this.secret_ = p1;
        return;
    }

    private void setShareQrcodeUri(String p1)
    {
        p1.getClass();
        this.shareQrcodeUri_ = p1;
        return;
    }

    private void setShareQrcodeUriBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.shareQrcodeUri_ = p1.toStringUtf8();
        return;
    }

    private void setShortId(long p1)
    {
        this.shortId_ = p1;
        return;
    }

    private void setSignature(String p1)
    {
        p1.getClass();
        this.signature_ = p1;
        return;
    }

    private void setSignatureBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.signature_ = p1.toStringUtf8();
        return;
    }

    private void setSpecialId(String p1)
    {
        p1.getClass();
        this.specialId_ = p1;
        return;
    }

    private void setSpecialIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.specialId_ = p1.toStringUtf8();
        return;
    }

    private void setStatus(int p1)
    {
        this.status_ = p1;
        return;
    }

    private void setTelephone(String p1)
    {
        p1.getClass();
        this.telephone_ = p1;
        return;
    }

    private void setTelephoneBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.telephone_ = p1.toStringUtf8();
        return;
    }

    private void setVerified(boolean p1)
    {
        this.verified_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearGender();
        return;
    }

    public static bridge synthetic void t0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setSecUid(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearId();
        return;
    }

    public static bridge synthetic void u0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setSecUidBytes(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearIdStr();
        return;
    }

    public static bridge synthetic void v0(com.yunke.dy.proto.DyProto$User p0, int p1)
    {
        p0.setSecret(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearIncomeSharePercent();
        return;
    }

    public static bridge synthetic void w0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setShareQrcodeUri(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearLevel();
        return;
    }

    public static bridge synthetic void x0(com.yunke.dy.proto.DyProto$User p0, com.google.protobuf.ByteString p1)
    {
        p0.setShareQrcodeUriBytes(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearMedal();
        return;
    }

    public static bridge synthetic void y0(com.yunke.dy.proto.DyProto$User p0, long p1)
    {
        p0.setShortId(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$User p0)
    {
        p0.clearModifyTime();
        return;
    }

    public static bridge synthetic void z0(com.yunke.dy.proto.DyProto$User p0, String p1)
    {
        p0.setSignature(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p37, Object p38, Object p39)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p37.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$User();
            case 2:
                return new com.yunke.dy.proto.DyProto$User$Builder(0);
            case 3:
                String v4 = "shortId_";
                String v6 = "gender_";
                String v8 = "level_";
                String v10 = "telephone_";
                String v12 = "avatarMedium_";
                String v14 = "verified_";
                String v16 = "city_";
                String v18 = "createTime_";
                String v20 = "secret_";
                String v22 = "incomeSharePercent_";
                Class v24 = com.yunke.dy.proto.DyProto$Image;
                String v26 = "specialId_";
                String v28 = "medal_";
                Class v30 = com.yunke.dy.proto.DyProto$Image;
                String v32 = "secUid_";
                String v34 = "idStr_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE, "  Е  ȈȈȈ\tဉ \nဉဉ\rȈȈဉȈဉဉ&Ȉ.ȈϾЄȈЕ", new Object[] {"bitField0_", "ageRange_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$User.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$User.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$User.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$User.PARSER = v0_2;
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

    public int getAgeRange()
    {
        return this.ageRange_;
    }

    public com.yunke.dy.proto.DyProto$Image getAvatarBorder()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.avatarBorder_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getAvatarLarge()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.avatarLarge_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getAvatarMedium()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.avatarMedium_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getAvatarThumb()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.avatarThumb_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getBadgeImageList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) this.badgeImageList_.get(p1));
    }

    public int getBadgeImageListCount()
    {
        return this.badgeImageList_.size();
    }

    public java.util.List getBadgeImageListList()
    {
        return this.badgeImageList_;
    }

    public com.yunke.dy.proto.DyProto$ImageOrBuilder getBadgeImageListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageOrBuilder) this.badgeImageList_.get(p1));
    }

    public java.util.List getBadgeImageListOrBuilderList()
    {
        return this.badgeImageList_;
    }

    public long getBirthday()
    {
        return this.birthday_;
    }

    public String getCity()
    {
        return this.city_;
    }

    public com.google.protobuf.ByteString getCityBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.city_);
    }

    public long getCreateTime()
    {
        return this.createTime_;
    }

    public String getDisplayId()
    {
        return this.displayId_;
    }

    public com.google.protobuf.ByteString getDisplayIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.displayId_);
    }

    public int getExperience()
    {
        return this.experience_;
    }

    public long getFanTicketCount()
    {
        return this.fanTicketCount_;
    }

    public com.yunke.dy.proto.DyProto$FollowInfo getFollowInfo()
    {
        com.yunke.dy.proto.DyProto$FollowInfo v0_1 = this.followInfo_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$FollowInfo.getDefaultInstance();
        }
        return v0_1;
    }

    public int getGender()
    {
        return this.gender_;
    }

    public long getId()
    {
        return this.id_;
    }

    public String getIdStr()
    {
        return this.idStr_;
    }

    public com.google.protobuf.ByteString getIdStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.idStr_);
    }

    public int getIncomeSharePercent()
    {
        return this.incomeSharePercent_;
    }

    public int getLevel()
    {
        return this.level_;
    }

    public com.yunke.dy.proto.DyProto$Image getMedal()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.medal_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getModifyTime()
    {
        return this.modifyTime_;
    }

    public String getNickName()
    {
        return this.nickName_;
    }

    public com.google.protobuf.ByteString getNickNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.nickName_);
    }

    public com.yunke.dy.proto.DyProto$Image getRealTimeIconsList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) this.realTimeIconsList_.get(p1));
    }

    public int getRealTimeIconsListCount()
    {
        return this.realTimeIconsList_.size();
    }

    public java.util.List getRealTimeIconsListList()
    {
        return this.realTimeIconsList_;
    }

    public com.yunke.dy.proto.DyProto$ImageOrBuilder getRealTimeIconsListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$ImageOrBuilder) this.realTimeIconsList_.get(p1));
    }

    public java.util.List getRealTimeIconsListOrBuilderList()
    {
        return this.realTimeIconsList_;
    }

    public String getSecUid()
    {
        return this.secUid_;
    }

    public com.google.protobuf.ByteString getSecUidBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.secUid_);
    }

    public int getSecret()
    {
        return this.secret_;
    }

    public String getShareQrcodeUri()
    {
        return this.shareQrcodeUri_;
    }

    public com.google.protobuf.ByteString getShareQrcodeUriBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.shareQrcodeUri_);
    }

    public long getShortId()
    {
        return this.shortId_;
    }

    public String getSignature()
    {
        return this.signature_;
    }

    public com.google.protobuf.ByteString getSignatureBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.signature_);
    }

    public String getSpecialId()
    {
        return this.specialId_;
    }

    public com.google.protobuf.ByteString getSpecialIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.specialId_);
    }

    public int getStatus()
    {
        return this.status_;
    }

    public String getTelephone()
    {
        return this.telephone_;
    }

    public com.google.protobuf.ByteString getTelephoneBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.telephone_);
    }

    public boolean getVerified()
    {
        return this.verified_;
    }

    public boolean hasAvatarBorder()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasAvatarLarge()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasAvatarMedium()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasAvatarThumb()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasFollowInfo()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasMedal()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
