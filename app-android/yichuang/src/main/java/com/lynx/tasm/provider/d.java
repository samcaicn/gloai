package com.lynx.tasm.provider;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LynxResRequest.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private String a;
    private String b = "GET";
    private Map<String, String> c;

    /* renamed from: d, reason: collision with root package name */
    private String f64d;

    /* renamed from: e, reason: collision with root package name */
    private String f65e;

    /* renamed from: f, reason: collision with root package name */
    private String f66f;

    public d(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(Map<String, String> map) {
        this.c = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public void b(String str) {
        this.f64d = str;
    }

    public void c(String str) {
        this.f65e = str;
    }

    public void d(String str) {
        this.f66f = str;
    }
}
