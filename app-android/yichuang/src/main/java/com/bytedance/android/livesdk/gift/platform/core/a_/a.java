package com.bytedance.android.livesdk.gift.platform.core.a;

/* compiled from: TTDownloadException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.ss.ugc.live.a.a.c.a {
    private int a;
    private com.ss.ugc.live.a.a.b.a b;

    public a(String str, Throwable th, com.ss.ugc.live.a.a.c cVar, int i, com.ss.ugc.live.a.a.b.a aVar) {
        super(str, th, cVar);
        this.a = i;
        this.b = aVar;
    }

    public int a() {
        return this.a;
    }

    public String getMessage() {
        return this.b.toString() + "\n" + super.getMessage();
    }
}
