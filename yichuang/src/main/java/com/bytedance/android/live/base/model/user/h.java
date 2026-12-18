package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: IUser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface h {
    boolean childrenManagerForbidWalletFunctions();

    com.bytedance.android.live.base.model.user.a getAnchorInfo();

    com.bytedance.android.live.base.model.user.a_.a getAnchorLevel();

    ImageModel getAvatarLarge();

    ImageModel getAvatarMedium();

    ImageModel getAvatarThumb();

    String getAvatarUrl();

    String getBackgroundImgUrl();

    List<ImageModel> getBadgeImageList();

    String getCity();

    String getDisplayId();

    int getEnterprise();

    long getFanTicketCount();

    FollowInfo getFollowInfo();

    int getGender();

    HostInfo getHostInfo();

    String getId();

    int getLevel();

    int getLinkMicStats();

    long getLiveRoomId();

    List<ImageModel> getNewUserBadges();

    String getNickName();

    User.a getOwnRoom();

    PoiInfo getPoiInfo();

    String getSecUid();

    int getSecret();

    @Deprecated
    long getShortId();

    String getSignature();

    List<User> getTopFans();

    String getUnionId();

    k getUserAttr();

    List<ImageModel> getUserBadges();

    com.bytedance.android.live.base.model.user.a_.b getUserHonor();

    String getVerifiedReason();

    boolean isEnableShowCommerceSale();

    boolean isFollowing();

    boolean isVcdAdversaryContentAuthorized();

    boolean isVcdAdversaryRelationAuthorized();

    boolean isVcdContentAuthorized();

    boolean isVerified();

    void setFollowStatus(int i);

    void setUserAttr(k kVar);

    void setVcdAdversaryAuthorizeState(boolean z, boolean z2);

    /* compiled from: IUser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        Login,
        Logout,
        Update;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
