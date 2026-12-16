package ca.da.ca.fa;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public boolean f332a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f333b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f334c;
    public boolean d;

    public c(boolean z, boolean z2) {
        this.f333b = z;
        this.f334c = z2;
        this.d = false;
    }

    public abstract boolean a(JSONObject jSONObject) throws JSONException, SecurityException;

    public c(boolean z, boolean z2, boolean z3) {
        this.f333b = z;
        this.f334c = z2;
        this.d = z3;
    }
}
