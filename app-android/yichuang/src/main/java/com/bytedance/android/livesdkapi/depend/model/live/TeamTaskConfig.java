package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TeamTaskConfig {

    @SerializedName("reward_buff_multiple")
    public long rewardBuffMultiple;

    @SerializedName("task_type")
    public long taskType;

    @SerializedName("period_config")
    public Map<Long, TeamTaskPeriodConfig> teamTaskPeriodConfig;
}
