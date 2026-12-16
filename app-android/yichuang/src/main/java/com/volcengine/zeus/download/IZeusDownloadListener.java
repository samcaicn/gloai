package com.volcengine.zeus.download;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface IZeusDownloadListener {
    void onFailed(Throwable th, int i2, String str);

    void onProgress(long j2, long j3);

    void onStart();

    void onSuccess(String str, String str2, long j2);
}
