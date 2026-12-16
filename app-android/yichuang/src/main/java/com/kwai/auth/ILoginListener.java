package com.kwai.auth;

import androidx.annotation.NonNull;
import com.kwai.auth.common.InternalResponse;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface ILoginListener {
    void onCancel();

    void onFailed(String str, int i, String str2);

    void onSuccess(@NonNull InternalResponse internalResponse);
}
