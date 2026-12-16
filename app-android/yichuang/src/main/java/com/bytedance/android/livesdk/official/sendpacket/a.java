package com.bytedance.android.livesdk.official.sendpacket;

import com.google.gson.annotations.SerializedName;

/* compiled from: QueryRpOpenTimeData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("open_status")
    public boolean a;

    @SerializedName("open_delay_time")
    public long b;

    @SerializedName("open_url")
    public String c;

    public String toString() {
        return "QueryRpOpenTimeData{openStatus=" + this.a + ", openDelayTime=" + this.b + ", openUrl='" + this.c + "'}";
    }
}
