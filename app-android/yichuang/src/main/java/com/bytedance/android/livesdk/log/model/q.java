package com.bytedance.android.livesdk.log.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: LiveTLogConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {

    @SerializedName("enable_all_log")
    private boolean a = false;

    @SerializedName("enable_log_network")
    private boolean b = false;

    @SerializedName("enable_log_lifecycle")
    private boolean c = false;

    @SerializedName("enable_log_dump")
    private boolean d = false;

    @SerializedName("enable_log_settings")
    private boolean e = false;

    @SerializedName("enable_log_message")
    private boolean f = false;

    public static q a() {
        q qVar = new q();
        qVar.a = true;
        qVar.b = true;
        qVar.c = true;
        qVar.d = true;
        qVar.e = true;
        qVar.f = true;
        return qVar;
    }

    public boolean b() {
        boolean z = this.c;
        return z & z;
    }
}
