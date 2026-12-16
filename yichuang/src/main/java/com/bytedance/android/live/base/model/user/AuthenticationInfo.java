package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AuthenticationInfo {

    @SerializedName("authentication_badge")
    public ImageModel authenticationBadge;

    @SerializedName("verify_content")
    public String verifyContent;
}
