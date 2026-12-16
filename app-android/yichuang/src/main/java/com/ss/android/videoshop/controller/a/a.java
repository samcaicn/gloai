package com.ss.android.videoshop.controller.a;

import com.ss.ttvideoengine.TTVideoEngine;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EnginePoolItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public TTVideoEngine a;
    public boolean b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f346d;

    /* renamed from: e, reason: collision with root package name */
    public String f347e;

    public a(TTVideoEngine tTVideoEngine, int i, String str) {
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        this.b = true;
        this.c = -1;
        this.f346d = -1;
        this.f347e = "";
        this.a = tTVideoEngine2;
        this.c = i;
        this.f347e = str;
    }
}
