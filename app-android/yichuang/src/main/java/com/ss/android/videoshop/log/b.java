package com.ss.android.videoshop.log;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: VideoTraceInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private String a;
    private String b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private String f412d;

    /* renamed from: e, reason: collision with root package name */
    private String f413e;

    /* renamed from: f, reason: collision with root package name */
    private String f414f;

    /* renamed from: g, reason: collision with root package name */
    private String f415g;
    private boolean h;
    private float i;
    private float j;
    private List<a> k;

    public void a(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(String str) {
        this.f412d = str;
    }

    public void d(String str) {
        this.f413e = str;
    }

    public List<a> a() {
        return this.k;
    }

    public void a(List<a> list) {
        this.k = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void e(String str) {
        this.a = str;
    }

    public void f(String str) {
        this.f414f = str;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public void a(float f2) {
        this.i = f2;
    }

    public void b(float f2) {
        this.j = f2;
    }

    public void g(String str) {
        this.f415g = str;
    }
}
