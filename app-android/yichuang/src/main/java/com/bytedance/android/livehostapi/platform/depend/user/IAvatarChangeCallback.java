package com.bytedance.android.livehostapi.platform.depend.user;

import com.bytedance.android.live.base.model.user.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IAvatarChangeCallback {
    void onChangeSuccess(h hVar);

    void onChangeUserFailed(Exception exc);

    void onUploadAvatarReject();

    void onUploadFailed(Exception exc);
}
