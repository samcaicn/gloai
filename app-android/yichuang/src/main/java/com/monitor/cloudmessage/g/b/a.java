package com.monitor.cloudmessage.g.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: FileUploadInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a extends b {
    protected String a;
    protected com.monitor.cloudmessage.g.a_.a b;
    protected boolean c;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f148d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f149e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f150f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f151g;
    public List<String> h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2, String str3, com.monitor.cloudmessage.g.a_.a aVar, HashMap<String, String> hashMap) {
        super(str, str3, hashMap);
        com.monitor.cloudmessage.g.a_.a aVar2 = (com.monitor.cloudmessage.g.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.monitor.cloudmessage.g.a_.a.class, "com.byted.broadcast.lite");
        this.c = true;
        this.f148d = true;
        this.f149e = true;
        this.f150f = false;
        this.f151g = false;
        this.a = str2;
        this.b = aVar2;
    }

    public final String a() {
        return this.a;
    }

    public final com.monitor.cloudmessage.g.a_.a b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.f148d;
    }

    public final boolean e() {
        return this.f149e;
    }

    public final boolean f() {
        return this.f150f;
    }

    public final boolean g() {
        return this.f151g;
    }
}
