package com.android.ttcjpaysdk.base.network;

import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayDownloadFileCallback {
    void onFailure();

    void onResponse(InputStream inputStream);
}
