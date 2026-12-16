package com.ss.android.ugc.effectmanager.common;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EffectRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f311d;

    /* renamed from: e, reason: collision with root package name */
    private long f312e;
    private String i;
    protected boolean a = false;

    /* renamed from: f, reason: collision with root package name */
    private Map<String, String> f313f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private Map<String, Object> f314g = new HashMap();
    private String h = "application/x-www-form-urlencoded";

    public String a() {
        return this.h;
    }

    public void a(String str) {
        this.h = str;
    }

    public a(String str, String str2, boolean z) {
        this.c = "";
        this.f311d = true;
        this.b = "GET";
        this.b = str;
        this.c = str2;
        this.f311d = z;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public Map<String, String> d() {
        return this.f313f;
    }

    public Map<String, Object> e() {
        return this.f314g;
    }

    public void a(Map<String, String> map) {
        this.f313f = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public void b(Map<String, Object> map) {
        this.f314g = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public String f() {
        return this.i;
    }

    public long g() {
        return this.f312e;
    }
}
