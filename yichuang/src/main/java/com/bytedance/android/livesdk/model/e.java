package com.bytedance.android.livesdk.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: LiveAudioBgConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {

    @SerializedName("audio_bg_even")
    private String a = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_o.png";

    @SerializedName("audio_bg_odd")
    private String b = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_j.png";

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public static String a(e eVar, String str) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) % 2 == 0) {
            return eVar.a();
        }
        return eVar.b();
    }
}
