package com.bytedance.geckox.model;

import com.bytedance.geckox.policy.loop.model.GlobalConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ComponentModel {

    @SerializedName("global_config")
    private GlobalConfig globalConfig = new GlobalConfig();

    @SerializedName("packages")
    private Map<String, List<UpdatePackage>> packages;

    @SerializedName("universal_strategies")
    private Map<String, CleanPolicyModel> universalStrategies;

    public Map<String, List<UpdatePackage>> getPackages() {
        return this.packages;
    }

    public Map<String, CleanPolicyModel> getUniversalStrategies() {
        return this.universalStrategies;
    }

    public GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }
}
