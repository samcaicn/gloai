package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: PlayerStallMonitorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/model/PlayerStallMonitorConfig;", "", "stallReportFrequent", "", "(I)V", "getStallReportFrequent", "()I", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerStallMonitorConfig {

    @SerializedName("stall_report_frequent")
    private final int stallReportFrequent;

    public PlayerStallMonitorConfig() {
        this(0, 1, null);
    }

    public PlayerStallMonitorConfig(int i) {
        this.stallReportFrequent = i;
    }

    public /* synthetic */ PlayerStallMonitorConfig(int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 2 : i);
    }

    public final int getStallReportFrequent() {
        return this.stallReportFrequent;
    }
}
