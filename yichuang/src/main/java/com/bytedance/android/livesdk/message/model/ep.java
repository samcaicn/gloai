package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: TrackReportMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ep extends i {

    @SerializedName("event_type")
    int a;

    @SerializedName("event_time")
    long b;

    @SerializedName("unique_id")
    String c;

    @SerializedName("open_room_id")
    String d;

    @SerializedName("biz_extra")
    String e;

    public ep() {
        this.type = MessageType.TRACK_REPORT_MESSAGE;
    }

    public int a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }
}
