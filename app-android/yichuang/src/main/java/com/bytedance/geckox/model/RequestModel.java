package com.bytedance.geckox.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RequestModel {
    protected Map<String, Object> custom;
    protected DeploymentModel deployment;

    public RequestModel(Map<String, Object> map, DeploymentModel deploymentModel) {
        this.custom = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.deployment = deploymentModel;
    }

    public Map<String, Object> getCustom() {
        return this.custom;
    }

    public DeploymentModel getDeployment() {
        return this.deployment;
    }

    public void setDeployment(DeploymentModel deploymentModel) {
        this.deployment = deploymentModel;
    }
}
