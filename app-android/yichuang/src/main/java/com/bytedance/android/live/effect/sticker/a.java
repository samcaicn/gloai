package com.bytedance.android.live.effect.sticker;

import com.bytedance.android.live.core.monitor.f;
import org.json.JSONObject;

/* compiled from: LiveGestureMagicMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends d {
    @Override // com.bytedance.android.live.effect.sticker.d
    public void a() {
        f.a("ttlive_load_gesture_magic_list_all", 0, d(), new JSONObject());
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void a(int i, String str) {
        d();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        f.b("ttlive_load_gesture_magic_list_all", 1, jSONObject);
        f.b("ttlive_load_gesture_magic_list_error", 1, jSONObject);
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void b() {
        f.a("ttlive_download_gesture_magic_sticker_all", 0, f(), new JSONObject());
    }

    @Override // com.bytedance.android.live.effect.sticker.d
    public void b(int i, String str) {
        f();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        f.b("ttlive_download_gesture_magic_sticker_all", 1, jSONObject);
        f.b("ttlive_download_gesture_magic_sticker_error", 1, jSONObject);
    }
}
