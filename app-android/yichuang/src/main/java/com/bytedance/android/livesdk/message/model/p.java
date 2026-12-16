package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: CarSeriesInfoMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p extends i {
    public static long a = 1;
    public static long b = 2;

    @SerializedName("action_type")
    public long c;

    @SerializedName("series_id")
    public long d;

    @SerializedName("series_name")
    public String e;

    @SerializedName("official_price")
    public String f;

    @SerializedName("image_url")
    public String g;

    public p() {
        this.type = MessageType.CAR_SERIES_INFO_MESSAGE;
    }
}
