package com.bytedance.android.livesdk.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import java.util.List;

/* compiled from: ShadowUser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends User implements com.bytedance.android.live.base.model.user.h {
    public boolean canJumpToLiveRoom() {
        return true;
    }

    public boolean childrenManagerForbidCreateLiveRoom() {
        return false;
    }

    public boolean childrenManagerForbidWalletFunctions() {
        return false;
    }

    public com.bytedance.android.live.base.model.user.a getAnchorInfo() {
        return null;
    }

    public com.bytedance.android.live.base.model.user.b getAnchorLevel() {
        return null;
    }

    public ImageModel getAvatarLarge() {
        return null;
    }

    public ImageModel getAvatarMedium() {
        return null;
    }

    public ImageModel getAvatarThumb() {
        return null;
    }

    public String getAvatarUrl() {
        return null;
    }

    public String getBackgroundImgUrl() {
        return null;
    }

    public List<ImageModel> getBadgeImageList() {
        return null;
    }

    public com.bytedance.android.live.base.model.user.d getBorder() {
        return null;
    }

    public String getCity() {
        return null;
    }

    public String getDisplayId() {
        return null;
    }

    public long getFanTicketCount() {
        return 0L;
    }

    public FollowInfo getFollowInfo() {
        return null;
    }

    public int getGender() {
        return 0;
    }

    public String getId() {
        return "";
    }

    public int getLevel() {
        return 0;
    }

    public int getLinkMicStats() {
        return 0;
    }

    public long getLiveRoomId() {
        return 0L;
    }

    public String getLogPb() {
        return null;
    }

    public ImageModel getMedal() {
        return null;
    }

    public List<ImageModel> getNewUserBadges() {
        return null;
    }

    public String getNickName() {
        return null;
    }

    public long getPayScores() {
        return 0L;
    }

    public String getRequestId() {
        return null;
    }

    public int getSecret() {
        return 0;
    }

    public long getShortId() {
        return 0L;
    }

    public String getSignature() {
        return null;
    }

    public String getSpecialId() {
        return null;
    }

    public List<User> getTopFans() {
        return null;
    }

    public com.bytedance.android.live.base.model.user.k getUserAttr() {
        return null;
    }

    public List<ImageModel> getUserBadges() {
        return null;
    }

    public com.bytedance.android.live.base.model.user.m getUserHonor() {
        return null;
    }

    public String getVerifiedReason() {
        return null;
    }

    public boolean isEnableShowCommerceSale() {
        return false;
    }

    public boolean isFollowing() {
        return false;
    }

    public boolean isFollowingByRoomAuth(RoomAuthStatus roomAuthStatus) {
        return false;
    }

    public boolean isVerified() {
        return false;
    }

    public void setAnchorInfo(com.bytedance.android.live.base.model.user.a aVar) {
    }

    public void setBadgeImageList(List<ImageModel> list) {
    }

    public void setFollowInfo(FollowInfo followInfo) {
    }

    public void setFollowStatus(int i) {
    }

    public void setLogPb(String str) {
    }

    public void setRequestId(String str) {
    }

    public void setSecret(int i) {
    }

    public void setUserAttr(com.bytedance.android.live.base.model.user.k kVar) {
    }

    public boolean isWithCommercePermission() {
        return isEnableShowCommerceSale();
    }

    public User.a getOwnRoom() {
        return new User.a();
    }
}
