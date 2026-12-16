package com.bytedance.android.livesdk.performance;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PerformanceSetting {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_report_v1")
    public boolean enableReportV1 = true;

    @SerializedName("enable_report_v2")
    public boolean enableReportV2;

    @SerializedName("fps_duration")
    public long fpsDuration;

    @SerializedName("fps_duration_anchor")
    public long fpsDurationAnchor;

    @SerializedName("min_monitor_interval")
    public long minMonitorInterval;

    @SerializedName("min_monitor_interval_anchor")
    public long minMonitorIntervalAnchor;

    @SerializedName("monitor_delay")
    public long monitorDelay;

    @SerializedName("resident_interval")
    public long residentInterval;

    @SerializedName("resident_interval_anchor")
    public long residentIntervalAnchor;

    @SerializedName("sample_count_audience")
    public long sampleCountAudience;
}
