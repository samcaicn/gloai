package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.secret.UserInfoSecretUtil;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class HostInfo implements i {

    @SerializedName("avatar_large")
    ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    ImageModel avatarThumb;

    @SerializedName("extra")
    Map<String, String> extra;

    @SerializedName("follow_info")
    FollowInfo followInfo;

    @SerializedName("gender")
    int gender;

    @SerializedName("nickname")
    String nickName;

    @SerializedName("signature")
    String signature;
    String userId;

    public boolean isFollowing() {
        FollowInfo followInfo = this.followInfo;
        if (followInfo == null) {
            return false;
        }
        return followInfo.isFollowing();
    }

    public String getNickName(boolean z) {
        if (z) {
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

    public void setNickName(String str) {
        this.nickName = str;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public void setAvatarThumb(ImageModel imageModel) {
        this.avatarThumb = imageModel;
    }

    public ImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public void setAvatarMedium(ImageModel imageModel) {
        this.avatarMedium = imageModel;
    }

    public ImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public void setAvatarLarge(ImageModel imageModel) {
        this.avatarLarge = imageModel;
    }

    public FollowInfo getFollowInfo() {
        return this.followInfo;
    }

    public void setFollowInfo(FollowInfo followInfo) {
        this.followInfo = followInfo;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    @Override // com.bytedance.android.live.base.model.user.i
    public String getUserId() {
        return this.userId;
    }

    public Map<String, String> getExtra() {
        return this.extra;
    }

    public void setExtra(Map<String, String> map) {
        this.extra = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }
}
