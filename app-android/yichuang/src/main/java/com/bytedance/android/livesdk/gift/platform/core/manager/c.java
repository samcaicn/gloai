package com.bytedance.android.livesdk.gift.platform.core.manager;

import com.bytedance.android.livesdk.gift.platform.core.manager.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GiftFindRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private long a;
    private long b;
    private d.a c;

    public c(long j, long j2, d.a aVar) {
        d.a aVar2 = (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a_.class, "com.byted.broadcast.lite");
        this.a = j;
        this.b = j2;
        this.c = aVar2;
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public d.a c() {
        return this.c;
    }
}
