package com.apm.insight.entity;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private String f608a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f609b;

    /* renamed from: c, reason: collision with root package name */
    private String f610c;
    private boolean d;
    private String e;
    private String f;
    private String g;
    private List<String> h;

    public String a() {
        return this.f608a;
    }

    public void a(String str) {
        this.f608a = str;
    }

    public void a(List<String> list) {
        this.h = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void a(JSONObject jSONObject) {
        this.f609b = jSONObject;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public JSONObject b() {
        return this.f609b;
    }

    public void b(String str) {
        this.f610c = str;
    }

    public String c() {
        return this.f610c;
    }

    public void c(String str) {
        this.e = str;
    }

    public String d() {
        return this.e;
    }

    public void d(String str) {
        this.f = str;
    }

    public String e() {
        return this.f;
    }

    public void e(String str) {
        this.g = str;
    }

    public String f() {
        return this.g;
    }

    public List<String> g() {
        return this.h;
    }
}
