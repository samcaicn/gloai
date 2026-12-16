package com.bytedance.android.livehostapi.platform.depend.user;

import com.bytedance.android.live.base.model.user.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IUploadAvatarTaskCallback {
    void onCancel();

    void onUploadAvatarFail(Throwable th);

    void onUploadAvatarSuccess(j jVar);
}
