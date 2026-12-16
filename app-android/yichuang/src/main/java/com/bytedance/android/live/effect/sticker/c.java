package com.bytedance.android.live.effect.sticker;

import com.bytedance.android.live.core.monitor.f;
import org.json.JSONObject;

/* compiled from: LiveStickerCompleteMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public final String f4101a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4102b;

    /* renamed from: c, reason: collision with root package name */
    private final String f4103c;
    private final String d;
    private final String e;
    private final String f;

    public c(String str) {
        String str2 = "ttlive_load_" + str + "_list";
        this.f4103c = str2;
        this.d = str2 + "_all";
        this.e = str2 + "_error";
        String str3 = "ttlive_download_" + str;
        this.f = str3;
        this.f4101a = str3 + "_all";
        this.f4102b = str3 + "_error";
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void a() {
        f.a(this.d, 0, d(), new JSONObject());
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void a(int i, String str) {
        d();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        f.b(this.d, 1, jSONObject);
        f.b(this.e, 1, jSONObject);
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void b() {
        f.a(this.f4101a, 0, f(), new JSONObject());
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void b(int i, String str) {
        f();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        f.b(this.f4101a, 1, jSONObject);
        f.b(this.f4102b, 1, jSONObject);
    }
}
