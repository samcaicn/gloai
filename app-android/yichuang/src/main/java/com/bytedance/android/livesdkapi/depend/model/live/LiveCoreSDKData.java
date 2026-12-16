package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveCoreSDKData implements Serializable {

    @SerializedName("pull_data")
    PullData pullData;

    @SerializedName("push_data")
    public PushData pushData;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class PushData implements Serializable {

        @SerializedName("push_stream_level")
        public int pushStreamLevel;

        @SerializedName("resolution_params")
        public Map<String, ResolutionParams> resolutionParams;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Quality implements Serializable {
        public boolean enable = true;

        @SerializedName("v_codec")
        public String encodeFormat;

        @SerializedName("level")
        public int level;

        @SerializedName("name")
        public String name;

        @SerializedName("resolution")
        public String resolution;

        @SerializedName("sdk_key")
        public String sdkKey;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ResolutionParams implements Serializable {

        @SerializedName("default_bitrate")
        public int defaultBitrate;

        @SerializedName(IPerformanceManager.Stall.fps)
        public int fps;

        @SerializedName("height")
        public int height;

        @SerializedName("max_bitrate")
        public int maxBitrate;

        @SerializedName("min_bitrate")
        public int minBitrate;

        @SerializedName("width")
        public int width;
    }

    public PullData getPullData() {
        return this.pullData;
    }

    public List<Quality> getQualityList() {
        PullData pullData = this.pullData;
        if (pullData == null || pullData.getOptions() == null) {
            return null;
        }
        return this.pullData.getOptions().getQualityList();
    }

    public Quality getDefaultQuality() {
        PullData pullData = this.pullData;
        if (pullData == null || pullData.getOptions() == null) {
            return null;
        }
        return this.pullData.getOptions().defaultQuality;
    }

    public void setPullData(PullData pullData) {
        this.pullData = pullData;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class PullData implements Serializable {

        @SerializedName(Api.KEY_OPTIONS)
        Options options;

        @SerializedName("stream_data")
        String streamData;

        public Options getOptions() {
            return this.options;
        }

        public void setOptions(Options options) {
            this.options = options;
        }

        public String getStreamData() {
            return this.streamData;
        }

        public void setStreamData(String str) {
            this.streamData = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Options implements Serializable {

        @SerializedName("default_quality")
        Quality defaultQuality;

        @SerializedName("qualities")
        List<Quality> qualityList;

        public Quality getDefaultQuality() {
            return this.defaultQuality;
        }

        public void setDefaultQuality(Quality quality) {
            this.defaultQuality = quality;
        }

        public List<Quality> getQualityList() {
            return this.qualityList;
        }

        public void setQualityList(List<Quality> list) {
            this.qualityList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
