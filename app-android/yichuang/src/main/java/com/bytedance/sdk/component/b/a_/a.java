package com.bytedance.sdk.component.b.a_;

import com.bytedance.sdk.component.b.b_.b;
import java.io.IOException;

/* compiled from: NetCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    public void onDownloadProgress(b bVar, long j, long j2) {
    }

    public abstract void onFailure(b bVar, IOException iOException);

    public abstract void onResponse(b bVar, com.bytedance.sdk.component.b.b bVar2);
}
