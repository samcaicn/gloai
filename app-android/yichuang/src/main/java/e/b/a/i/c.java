package e.b.a.i;

import org.json.JSONObject;

/* compiled from: BaseLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c {
    public boolean a;
    public boolean b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f288c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f289d;

    public c(boolean z, boolean z2) {
        this.b = z;
        this.f288c = z2;
        this.f289d = false;
    }

    public abstract boolean a(JSONObject jSONObject);

    public c(boolean z, boolean z2, boolean z3) {
        this.b = z;
        this.f288c = z2;
        this.f289d = z3;
    }
}
