package com.bytedance.android.live.liveinteract.multianchor.g;

import com.google.gson.annotations.SerializedName;

/* compiled from: ListUserExtra.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("fan_ticket")
    public long f5670a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("host_permission")
    public boolean f5671b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("client_version")
    public long f5672c;

    @SerializedName("app_id")
    public long d;

    @SerializedName("device_platform")
    public String e;

    @SerializedName("join_channel_time")
    public long f;

    @SerializedName("expected_leave_time")
    public long g;

    @SerializedName("current_time")
    public long h;

    public String toString() {
        return "ListUserExtra{fanTicket=" + this.f5670a + ", isHost=" + this.f5671b + ", joinChannelTime=" + this.f + ", expectLeaveTime=" + this.g + ", currentTime=" + this.h + '}';
    }
}
