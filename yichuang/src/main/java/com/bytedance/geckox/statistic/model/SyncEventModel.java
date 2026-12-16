package com.bytedance.geckox.statistic.model;

import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoConfig;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SyncEventModel {

    @SerializedName(Api.KEY_AID)
    private long aid;

    @SerializedName("region")
    private String region;

    @SerializedName("sync_stats_type")
    private int syncStatsType;

    @SerializedName(Constants.PipelineBundleKey.SYNC_TASK_ID)
    private int syncTaskId;

    @SerializedName("sync_task_type")
    private int syncTaskType;

    @SerializedName("params_for_special")
    private String params = "gecko";

    @SerializedName("os")
    private int os = 0;

    @SerializedName(Api.KEY_SDK_VERSION)
    private String sdkVersion = "3.2.10";

    public SyncEventModel(GeckoConfig geckoConfig) {
        this.aid = geckoConfig.getAppId();
        this.region = geckoConfig.getRegion();
    }

    public void setSyncStatsType(int i) {
        this.syncStatsType = i;
    }

    public void setSyncTaskId(int i) {
        this.syncTaskId = i;
    }

    public void setSyncTaskType(int i) {
        this.syncTaskType = i;
    }
}
