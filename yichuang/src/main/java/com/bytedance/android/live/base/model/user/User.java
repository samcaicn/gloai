package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.vip.UserVipInfo;
import com.bytedance.android.live.base.secret.UserInfoSecretUtil;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class User implements h, i {
    private static final int HASH_CODE_31 = 31;
    private static final int HASH_CODE_32 = 32;
    public static final int REALNAME_UNVERIFIED = 0;
    public static final int REALNAME_VERIFIED = 1;

    @SerializedName("adversary_authorization_info")
    int adversaryAuthorizationInfo;

    @SerializedName("adversary_user_status")
    public int adversaryUserStatus;
    com.bytedance.android.live.base.model.user.a anchorInfo;
    com.bytedance.android.live.base.model.user.b anchorLevel;
    c authorInfo;

    @SerializedName("authorization_info")
    int authorizationInfo;

    @SerializedName("avatar_large")
    ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    ImageModel avatarThumb;

    @SerializedName("avatar_url")
    String avatarUrl;
    String backgroundImgUrl;

    @SerializedName("badge_image_list")
    List<ImageModel> badgeImageList;

    @SerializedName("badge_image_list_v2")
    public List<ImageModel> badgeImageListV2;

    @SerializedName("border")
    d border;

    @SerializedName("city")
    String city;
    public List<Long> commerceConfigIds;
    int commerceUserLevel;
    public String displayId;
    boolean enableCarManagementPermission;

    @SerializedName("with_commerce_permission")
    boolean enableShowCommerceSale;
    int enterprise;
    long fanTicketCount;

    @SerializedName("fans_club")
    FansClubMember fansClub;

    @SerializedName("follow_info")
    FollowInfo followInfo;
    FraternityInfo fraternityInfo;

    @SerializedName("gender")
    int gender;

    @SerializedName("host_info")
    HostInfo hostInfo;

    @SerializedName("user_open_id")
    String id;
    String idStr;
    boolean isVerified;

    @SerializedName("level")
    int level;

    @SerializedName("link_mic_stats")
    int linkMicStats;
    private String logPb;

    @SerializedName("authentication")
    public AuthenticationInfo mAuthenticationInfo;
    private String mAvatarLargeStr;
    private String mAvatarMediumStr;
    private String mAvatarThumbStr;
    ImageModel medal;
    List<ImageModel> newUserBadges;

    @SerializedName("nickname")
    String nickName;
    NobleLevelInfo nobleLevelInfo;

    @SerializedName("own_room")
    a ownRoom;
    ImageModel personalCard;

    @SerializedName("poi_info")
    PoiInfo poiInfo;

    @SerializedName("id")
    public String real_id;
    private String requestId;

    @SerializedName("room_auto_gift_thanks")
    boolean roomAutoGiftThanks;

    @SerializedName("secret")
    int secret;
    long shortId;

    @SerializedName("signature")
    String signature;
    String specialId;
    List<User> topFans;

    @SerializedName("user_union_id")
    String unionId;

    @SerializedName("user_attr")
    k userAttr;
    List<ImageModel> userBadges;

    @SerializedName("pay_grade")
    m userHonor;
    UserVipInfo userVipInfo;
    String verifiedContent;
    String verifiedReason;

    @SerializedName("xigua_info")
    XiguaParams xiguaInfo;
    boolean hideHostInfoForProfile = false;

    @SerializedName("encrypted_id")
    String encryptedId = "";
    transient boolean neverRecharge = false;
    long payScores = -1;
    private boolean shouldUseRealName = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b extends Extra {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("anonymous_is_silence")
        public boolean f2266a;
    }

    public boolean childrenManagerForbidCreateLiveRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean childrenManagerForbidWalletFunctions() {
        return false;
    }

    public void setPersonalCard(ImageModel imageModel) {
        this.personalCard = imageModel;
    }

    public ImageModel getPersonalCard() {
        return this.personalCard;
    }

    public NobleLevelInfo getNobleLevelInfo() {
        return this.nobleLevelInfo;
    }

    public void setNobleLevelInfo(NobleLevelInfo nobleLevelInfo) {
        this.nobleLevelInfo = nobleLevelInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getUnionId() {
        return this.unionId;
    }

    public void setUnionId(String str) {
        this.unionId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isVcdContentAuthorized() {
        return (this.authorizationInfo & 1) > 0;
    }

    public boolean isVcdRelationAuthorized() {
        return (this.authorizationInfo & 2) > 0;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isVcdAdversaryContentAuthorized() {
        return (this.adversaryAuthorizationInfo & 1) > 0;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isVcdAdversaryRelationAuthorized() {
        return (this.adversaryAuthorizationInfo & 2) > 0;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public void setVcdAdversaryAuthorizeState(boolean z, boolean z2) {
        this.adversaryAuthorizationInfo = 0;
        if (z) {
            this.adversaryAuthorizationInfo = 0 | 1;
        }
        if (z2) {
            this.adversaryAuthorizationInfo |= 2;
        }
    }

    public c getAuthorInfo() {
        return this.authorInfo;
    }

    public void setAuthorInfo(c cVar) {
        this.authorInfo = cVar;
    }

    public String getVerifiedContent() {
        return this.verifiedContent;
    }

    public void setVerifiedContent(String str) {
        this.verifiedContent = str;
    }

    public String getEncryptedId() {
        return this.encryptedId;
    }

    public void setEncryptedId(String str) {
        this.encryptedId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public int getSecret() {
        return this.secret;
    }

    public void setSecret(int i) {
        this.secret = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public List<ImageModel> getBadgeImageList() {
        return this.badgeImageList;
    }

    public void setBadgeImageList(List<ImageModel> list) {
        this.badgeImageList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public FollowInfo getFollowInfo() {
        return this.followInfo;
    }

    public void setFollowInfo(FollowInfo followInfo) {
        this.followInfo = followInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public k getUserAttr() {
        return this.userAttr;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public void setUserAttr(k kVar) {
        this.userAttr = kVar;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public HostInfo getHostInfo() {
        HostInfo hostInfo = this.hostInfo;
        if (hostInfo != null) {
            hostInfo.userId = this.id;
        }
        return this.hostInfo;
    }

    public void setHostInfo(HostInfo hostInfo) {
        this.hostInfo = hostInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public com.bytedance.android.live.base.model.user.a getAnchorInfo() {
        return this.anchorInfo;
    }

    public void setAnchorInfo(com.bytedance.android.live.base.model.user.a aVar) {
        this.anchorInfo = aVar;
    }

    public String getIdStr() {
        return this.id;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public boolean isNeverRecharge() {
        return this.neverRecharge;
    }

    public void setNeverRecharge(boolean z) {
        this.neverRecharge = z;
    }

    public long getPayScores() {
        return this.payScores;
    }

    public void setPayScores(long j) {
        this.payScores = j;
        if (j > 0) {
            this.neverRecharge = false;
        }
    }

    public d getBorder() {
        return this.border;
    }

    public void setBorder(d dVar) {
        this.border = dVar;
    }

    public FansClubMember getFansClub() {
        return this.fansClub;
    }

    public void setFansClub(FansClubMember fansClubMember) {
        this.fansClub = fansClubMember;
    }

    public FraternityInfo getFraternityInfo() {
        return this.fraternityInfo;
    }

    public void setFraternityInfo(FraternityInfo fraternityInfo) {
        this.fraternityInfo = fraternityInfo;
    }

    public String getSpecialId() {
        return this.specialId;
    }

    public void setSpecialId(String str) {
        this.specialId = str;
    }

    public ImageModel getMedal() {
        return this.medal;
    }

    public void setMedal(ImageModel imageModel) {
        this.medal = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public a getOwnRoom() {
        return this.ownRoom;
    }

    public boolean getRoomAutoGiftThanks() {
        return this.roomAutoGiftThanks;
    }

    public void setRoomAutoGiftThanks(boolean z) {
        this.roomAutoGiftThanks = z;
    }

    public void setAvatarThumbStr(String str) {
        this.mAvatarThumbStr = str;
    }

    public void setAVatarMediumStr(String str) {
        this.mAvatarMediumStr = str;
    }

    public void setAvatarLargeStr(String str) {
        this.mAvatarLargeStr = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isEnableShowCommerceSale() {
        return this.enableShowCommerceSale;
    }

    public boolean isEnableCarManagement() {
        return this.enableCarManagementPermission;
    }

    public boolean isWithCommercePermission() {
        return isEnableShowCommerceSale();
    }

    public void setEnableShowCommerceSale(boolean z) {
        this.enableShowCommerceSale = z;
    }

    public void setWithCommercePermission(boolean z) {
        setEnableShowCommerceSale(z);
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public long getFanTicketCount() {
        return this.fanTicketCount;
    }

    public void setFanTicketCount(long j) {
        this.fanTicketCount = j;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    @Deprecated
    public long getShortId() {
        return this.shortId;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getDisplayId() {
        return this.displayId;
    }

    public void setShortId(long j) {
        this.shortId = j;
    }

    public void setDisplayId(String str) {
        this.displayId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public void setFollowStatus(int i) {
        FollowInfo followInfo = this.followInfo;
        if (followInfo != null) {
            followInfo.setFollowStatus(i);
        }
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public ImageModel getAvatarThumb() {
        try {
            if (this.avatarThumb == null && !TextUtils.isEmpty(this.mAvatarThumbStr)) {
                this.avatarThumb = (ImageModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.mAvatarThumbStr, ImageModel.class), ImageModel.class, "com.byted.broadcast.lite");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.avatarThumb;
    }

    public void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public ImageModel getAvatarMedium() {
        try {
            if (this.avatarMedium == null && !TextUtils.isEmpty(this.mAvatarMediumStr)) {
                this.avatarMedium = (ImageModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.mAvatarMediumStr, ImageModel.class), ImageModel.class, "com.byted.broadcast.lite");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.avatarMedium;
    }

    public void setAvatarMedium(ImageModel imageModel) {
        this.avatarMedium = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public ImageModel getAvatarLarge() {
        try {
            if (this.avatarLarge == null && !TextUtils.isEmpty(this.mAvatarLargeStr)) {
                this.avatarLarge = (ImageModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(this.mAvatarLargeStr, ImageModel.class), ImageModel.class, "com.byted.broadcast.lite");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.avatarLarge;
    }

    public void setAvatarLarge(ImageModel imageModel) {
        this.avatarLarge = imageModel;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getCity() {
        return this.city;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public boolean isShouldUseRealName() {
        return this.shouldUseRealName;
    }

    public void setShouldUseRealName(boolean z) {
        this.shouldUseRealName = z;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getNickName() {
        if (this.shouldUseRealName) {
            return this.nickName;
        }
        UserInfoSecretUtil userInfoSecretUtil = UserInfoSecretUtil.f2152a;
        if (UserInfoSecretUtil.b() != null) {
            UserInfoSecretUtil userInfoSecretUtil2 = UserInfoSecretUtil.f2152a;
            if (UserInfoSecretUtil.b().a()) {
                UserInfoSecretUtil userInfoSecretUtil3 = UserInfoSecretUtil.f2152a;
                return UserInfoSecretUtil.b().a(this);
            }
        }
        return this.nickName;
    }

    public String getRealNickName() {
        return this.nickName;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setSecUid(String str) {
        this.id = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public List<User> getTopFans() {
        return this.topFans;
    }

    public void setTopFans(List<User> list) {
        this.topFans = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isVerified() {
        return this.isVerified;
    }

    public void setVerified(boolean z) {
        this.isVerified = z;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getVerifiedReason() {
        return this.verifiedReason;
    }

    public void setVerifiedReason(String str) {
        this.verifiedReason = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public m getUserHonor() {
        return this.userHonor;
    }

    public void setUserHonor(m mVar) {
        this.userHonor = mVar;
    }

    public UserVipInfo getUserVipInfo() {
        return this.userVipInfo;
    }

    public void setUserVipInfo(UserVipInfo userVipInfo) {
        this.userVipInfo = userVipInfo;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public com.bytedance.android.live.base.model.user.b getAnchorLevel() {
        return this.anchorLevel;
    }

    public void setAnchorLevel(com.bytedance.android.live.base.model.user.b bVar) {
        this.anchorLevel = bVar;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public long getLiveRoomId() {
        a aVar = this.ownRoom;
        if (aVar == null) {
            return 0L;
        }
        return aVar.a();
    }

    public boolean canJumpToLiveRoom() {
        a aVar = this.ownRoom;
        return aVar == null || aVar.b();
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public int getLinkMicStats() {
        return this.linkMicStats;
    }

    public void setLinkMicStats(int i) {
        this.linkMicStats = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public List<ImageModel> getNewUserBadges() {
        List<ImageModel> list = this.newUserBadges;
        if (list != null && !list.isEmpty()) {
            return this.newUserBadges;
        }
        return this.userBadges;
    }

    public void setNewUserBadges(List<ImageModel> list) {
        this.newUserBadges = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public List<ImageModel> getUserBadges() {
        return this.userBadges;
    }

    public void setUserBadges(List<ImageModel> list) {
        this.userBadges = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void setBackgroundImgUrl(String str) {
        this.backgroundImgUrl = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public String getBackgroundImgUrl() {
        return this.backgroundImgUrl;
    }

    void initWith(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        this.enableShowCommerceSale = hVar2.isEnableShowCommerceSale();
        this.fanTicketCount = hVar2.getFanTicketCount();
        this.shortId = hVar2.getShortId();
        this.displayId = hVar2.getDisplayId();
        this.avatarUrl = hVar2.getAvatarUrl();
        this.avatarThumb = hVar2.getAvatarThumb();
        this.avatarMedium = hVar2.getAvatarMedium();
        this.avatarLarge = hVar2.getAvatarLarge();
        this.city = hVar2.getCity();
        this.nickName = hVar2.getNickName();
        this.poiInfo = hVar2.getPoiInfo();
        this.gender = hVar2.getGender();
        this.signature = hVar2.getSignature();
        this.level = hVar2.getLevel();
        this.id = hVar2.getId();
        this.topFans = hVar2.getTopFans() != null ? new ArrayList(hVar2.getTopFans()) : null;
        this.isVerified = hVar2.isVerified();
        this.verifiedReason = hVar2.getVerifiedReason();
        this.userHonor = m.a(hVar2.getUserHonor());
        this.anchorLevel = com.bytedance.android.live.base.model.user.b.a(hVar2.getAnchorLevel());
        this.ownRoom = hVar2.getOwnRoom();
        this.linkMicStats = hVar2.getLinkMicStats();
        this.userBadges = hVar2.getUserBadges() != null ? new ArrayList(hVar2.getUserBadges()) : null;
        this.newUserBadges = hVar2.getNewUserBadges() != null ? new ArrayList(hVar2.getNewUserBadges()) : null;
        this.backgroundImgUrl = hVar2.getBackgroundImgUrl();
        this.secret = hVar2.getSecret();
        this.badgeImageList = hVar2.getBadgeImageList() != null ? new ArrayList(hVar2.getBadgeImageList()) : null;
        this.followInfo = hVar2.getFollowInfo();
        this.userAttr = hVar2.getUserAttr();
        this.anchorInfo = hVar2.getAnchorInfo();
        this.enterprise = hVar2.getEnterprise();
        this.hostInfo = hVar2.getHostInfo();
    }

    public static User from(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        if (hVar2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(hVar2, User.class)) {
            Gson gson = GsonHelper.get();
            return (User) ZeusTransformUtils.preCheckCast(gson.fromJson(gson.toJson(hVar2), User.class), User.class, "com.byted.broadcast.lite");
        }
        User user = new User();
        user.initWith(hVar2);
        return user;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite");
        if (this.gender != user.gender || this.level != user.level || this.id != user.id || this.shortId != user.shortId || this.fanTicketCount != user.fanTicketCount || this.isVerified != user.isVerified || getLiveRoomId() != user.getLiveRoomId() || this.linkMicStats != user.linkMicStats || this.enableShowCommerceSale != user.enableShowCommerceSale) {
            return false;
        }
        String str = this.nickName;
        if (str == null ? user.nickName != null : !str.equals(user.nickName)) {
            return false;
        }
        String str2 = this.signature;
        if (str2 == null ? user.signature != null : !str2.equals(user.signature)) {
            return false;
        }
        String str3 = this.city;
        if (str3 == null ? user.city != null : !str3.equals(user.city)) {
            return false;
        }
        ImageModel imageModel = this.avatarThumb;
        if (imageModel == null ? user.avatarThumb != null : !imageModel.equals(user.avatarThumb)) {
            return false;
        }
        ImageModel imageModel2 = this.avatarMedium;
        if (imageModel2 == null ? user.avatarMedium != null : !imageModel2.equals(user.avatarMedium)) {
            return false;
        }
        ImageModel imageModel3 = this.avatarLarge;
        if (imageModel3 == null ? user.avatarLarge != null : !imageModel3.equals(user.avatarLarge)) {
            return false;
        }
        String str4 = this.avatarUrl;
        if (str4 == null ? user.avatarUrl != null : !str4.equals(user.avatarUrl)) {
            return false;
        }
        List<User> list = this.topFans;
        if (list == null ? user.topFans != null : !list.equals(user.topFans)) {
            return false;
        }
        String str5 = this.idStr;
        if (str5 == null ? user.idStr != null : !str5.equals(user.idStr)) {
            return false;
        }
        String str6 = this.verifiedReason;
        if (str6 == null ? user.verifiedReason != null : !str6.equals(user.verifiedReason)) {
            return false;
        }
        m mVar = this.userHonor;
        if (mVar == null ? user.userHonor != null : !mVar.equals(user.userHonor)) {
            return false;
        }
        com.bytedance.android.live.base.model.user.b bVar = this.anchorLevel;
        if (bVar == null ? user.anchorLevel != null : !bVar.equals(user.anchorLevel)) {
            return false;
        }
        List<ImageModel> list2 = this.userBadges;
        if (list2 == null ? user.userBadges != null : !list2.equals(user.userBadges)) {
            return false;
        }
        List<ImageModel> list3 = this.newUserBadges;
        if (list3 == null ? user.newUserBadges != null : !list3.equals(user.newUserBadges)) {
            return false;
        }
        String str7 = this.mAvatarThumbStr;
        if (str7 == null ? user.mAvatarThumbStr != null : !str7.equals(user.mAvatarThumbStr)) {
            return false;
        }
        String str8 = this.mAvatarMediumStr;
        if (str8 == null ? user.mAvatarMediumStr != null : !str8.equals(user.mAvatarMediumStr)) {
            return false;
        }
        String str9 = this.mAvatarLargeStr;
        if (str9 == null ? user.mAvatarLargeStr != null : !str9.equals(user.mAvatarLargeStr)) {
            return false;
        }
        String str10 = this.backgroundImgUrl;
        if (str10 == null ? user.backgroundImgUrl != null : !str10.equals(user.backgroundImgUrl)) {
            return false;
        }
        if (this.secret != user.secret) {
            return false;
        }
        List<ImageModel> list4 = this.badgeImageList;
        if (list4 == null ? user.badgeImageList != null : !list4.equals(user.badgeImageList)) {
            return false;
        }
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null ? user.followInfo != null : !followInfo.equals(user.followInfo)) {
            return false;
        }
        k kVar = this.userAttr;
        if (kVar == null ? user.userAttr != null : !kVar.equals(user.userAttr)) {
            return false;
        }
        com.bytedance.android.live.base.model.user.a aVar = this.anchorInfo;
        com.bytedance.android.live.base.model.user.a aVar2 = user.anchorInfo;
        return aVar != null ? aVar.equals(aVar2) : aVar2 == null;
    }

    public int hashCode() {
        String str = this.nickName;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.gender) * 31;
        String str2 = this.signature;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.level) * 31;
        String str3 = this.id;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.city;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        ImageModel imageModel = this.avatarThumb;
        int hashCode5 = (hashCode4 + (imageModel != null ? imageModel.hashCode() : 0)) * 31;
        ImageModel imageModel2 = this.avatarMedium;
        int hashCode6 = (hashCode5 + (imageModel2 != null ? imageModel2.hashCode() : 0)) * 31;
        ImageModel imageModel3 = this.avatarLarge;
        int hashCode7 = (hashCode6 + (imageModel3 != null ? imageModel3.hashCode() : 0)) * 31;
        String str5 = this.avatarUrl;
        int hashCode8 = (hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<User> list = this.topFans;
        int hashCode9 = (hashCode8 + (list != null ? list.hashCode() : 0)) * 31;
        String str6 = this.idStr;
        int hashCode10 = (hashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31;
        long j = this.shortId;
        int i = (hashCode10 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.fanTicketCount;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.isVerified ? 1 : 0)) * 31;
        String str7 = this.verifiedReason;
        int hashCode11 = (i2 + (str7 != null ? str7.hashCode() : 0)) * 31;
        m mVar = this.userHonor;
        int hashCode12 = (hashCode11 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        com.bytedance.android.live.base.model.user.b bVar = this.anchorLevel;
        int hashCode13 = (hashCode12 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        List<ImageModel> list2 = this.userBadges;
        int hashCode14 = (hashCode13 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<ImageModel> list3 = this.newUserBadges;
        int hashCode15 = (((hashCode14 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.linkMicStats) * 31;
        String str8 = this.mAvatarThumbStr;
        int hashCode16 = (hashCode15 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.mAvatarMediumStr;
        int hashCode17 = (hashCode16 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.mAvatarLargeStr;
        int hashCode18 = (((hashCode17 + (str10 != null ? str10.hashCode() : 0)) * 31) + (this.enableShowCommerceSale ? 1 : 0)) * 31;
        String str11 = this.backgroundImgUrl;
        int hashCode19 = (((hashCode18 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.secret) * 31;
        List<ImageModel> list4 = this.badgeImageList;
        int hashCode20 = (hashCode19 + (list4 != null ? list4.hashCode() : 0)) * 31;
        FollowInfo followInfo = this.followInfo;
        int hashCode21 = (hashCode20 + (followInfo != null ? followInfo.hashCode() : 0)) * 31;
        k kVar = this.userAttr;
        int hashCode22 = (hashCode21 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        com.bytedance.android.live.base.model.user.a aVar = this.anchorInfo;
        return hashCode22 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public String getLogPb() {
        return this.logPb;
    }

    public void setLogPb(String str) {
        this.logPb = str;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public boolean isFollowing() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        return followInfo.isFollowing();
    }

    public boolean isVerifyUser() {
        AuthenticationInfo authenticationInfo = this.mAuthenticationInfo;
        return (authenticationInfo == null || TextUtils.isEmpty(authenticationInfo.verifyContent)) ? false : true;
    }

    @Override // com.bytedance.android.live.base.model.user.i
    public String getUserId() {
        return this.id;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("room_ids")
        List<Long> f2263a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("room_ids_str")
        List<String> f2264b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("room_ids_display")
        List<Integer> f2265c;

        long a() {
            List<Long> list = this.f2263a;
            if (list == null || list.size() == 0) {
                return 0L;
            }
            return ((Long) ZeusTransformUtils.preCheckCast(this.f2263a.get(0), Long.class, "com.byted.broadcast.lite")).longValue();
        }

        boolean b() {
            List<Integer> list = this.f2265c;
            return list == null || list.isEmpty() || ((Integer) ZeusTransformUtils.preCheckCast(this.f2265c.get(0), Integer.class, "com.byted.broadcast.lite")).intValue() != 0;
        }

        public List<String> c() {
            return this.f2264b;
        }
    }

    public int getCommerceUserLevel() {
        return this.commerceUserLevel;
    }

    public void setCommerceUserLevel(int i) {
        this.commerceUserLevel = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    public int getEnterprise() {
        return this.enterprise;
    }

    public void setEnterprise(int i) {
        this.enterprise = i;
    }

    @Override // com.bytedance.android.live.base.model.user.h
    @Deprecated
    public String getSecUid() {
        return this.id;
    }

    public boolean isHideHostInfoForProfile() {
        return this.hideHostInfoForProfile;
    }

    public void setHideHostInfoForProfile(boolean z) {
        this.hideHostInfoForProfile = z;
    }

    public ImageModel getAvatarThumbByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getAvatarThumb();
        }
        return getAvatarThumb();
    }

    public String getNickNameByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getNickName(this.shouldUseRealName);
        }
        return getNickName();
    }

    public String getRealNickNameByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getRealNickName();
        }
        return getRealNickName();
    }

    public String getSignatureByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getSignature();
        }
        return getSignature();
    }

    public FollowInfo getFollowInfoByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getFollowInfo();
        }
        return getFollowInfo();
    }

    public boolean isFollowingByRoomAuth(RoomAuthStatus roomAuthStatus) {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        boolean isFollowing = followInfo.isFollowing();
        return (this.hideHostInfoForProfile || getHostInfo() == null || roomAuthStatus == null || roomAuthStatus.useHostInfo != 1) ? isFollowing : getHostInfo().isFollowing() && isFollowing;
    }

    public ImageModel getAvatarLargeByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getAvatarLarge();
        }
        return this.avatarLarge;
    }

    public int getGenderByRoomAuth(RoomAuthStatus roomAuthStatus) {
        if (!this.hideHostInfoForProfile && getHostInfo() != null && roomAuthStatus != null && roomAuthStatus.useHostInfo == 1) {
            return getHostInfo().getGender();
        }
        return this.gender;
    }

    public XiguaParams getXiguaInfo() {
        return this.xiguaInfo;
    }

    public void setXiguaInfo(XiguaParams xiguaParams) {
        this.xiguaInfo = xiguaParams;
    }
}
