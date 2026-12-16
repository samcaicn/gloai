package com.bytedance.geckox.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CheckRequestBodyModel {

    @SerializedName("common")
    private Common common;

    @SerializedName("custom")
    private Map<String, Map<String, Object>> custom;

    @SerializedName("deployments")
    private Map<String, Object> deployments;

    @SerializedName("local")
    private Map<String, Map<String, LocalChannel>> local;

    @SerializedName("req_meta")
    private RequestMeta requestMeta;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class LocalChannel {

        @SerializedName("l_v")
        public Long localVersion;
    }

    public void setRequestMeta(RequestMeta requestMeta) {
        this.requestMeta = requestMeta;
    }

    public void setDeployments(Map<String, Object> map) {
        this.deployments = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> map) {
        this.local = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setCommon(Common common) {
        this.common = common;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TargetChannel {

        @SerializedName("c")
        public String channelName;

        @SerializedName("from")
        public List<String> from;

        @SerializedName("t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String str) {
            this.channelName = str;
        }

        public TargetChannel(String str, Long l) {
            this.channelName = str;
            this.targetVersion = l;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class RequestMeta {

        @SerializedName("combine_level")
        private String combineLevel;

        @SerializedName(Constants.PipelineBundleKey.REQ_TYPE)
        private int reqType;

        @SerializedName(Constants.PipelineBundleKey.SYNC_TASK_ID)
        private int syncTaskId;

        public RequestMeta(int i) {
            this.reqType = i;
        }

        public String getCombineLevel() {
            return this.combineLevel;
        }

        public void setCombineLevel(String str) {
            this.combineLevel = str;
        }

        public int getReqType() {
            return this.reqType;
        }

        public void setReqType(int i) {
            this.reqType = i;
        }

        public int getSyncTaskId() {
            return this.syncTaskId;
        }

        public void setSyncTaskId(int i) {
            this.syncTaskId = i;
        }
    }
}
