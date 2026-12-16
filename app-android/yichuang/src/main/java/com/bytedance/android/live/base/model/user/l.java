package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.user.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private h.a f2290a;

    /* renamed from: b, reason: collision with root package name */
    private h f2291b;

    public l(h.a aVar, h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        this.f2290a = aVar;
        this.f2291b = hVar2;
    }

    public boolean a() {
        return this.f2290a == h.a.Login;
    }

    public boolean b() {
        return this.f2290a == h.a.Logout;
    }

    public h.a c() {
        return this.f2290a;
    }

    public h d() {
        return this.f2291b;
    }
}
