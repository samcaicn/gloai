package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class XiguaParams {

    @SerializedName("avatar_large")
    ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    ImageModel avatarThumb;

    @SerializedName("nick_name")
    String nickName;

    @SerializedName("user_auth_info")
    String userAuthInfo;

    @SerializedName("xigua_uid")
    long xiguaUid;

    public String getUserAuthInfo() {
        return this.userAuthInfo;
    }

    public void setUserAuthInfo(String str) {
        this.userAuthInfo = str;
    }

    public long getXiguaUid() {
        return this.xiguaUid;
    }

    public void setXiguaUid(long j) {
        this.xiguaUid = j;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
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
}
