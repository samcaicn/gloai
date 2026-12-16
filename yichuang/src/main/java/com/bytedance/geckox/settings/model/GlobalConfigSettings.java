package com.bytedance.geckox.settings.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.forward.EventForwardLoader;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GlobalConfigSettings {

    @SerializedName("settings_config")
    private GlobalConfig globalConfig;

    @SerializedName("req_meta")
    private ReqMeta reqMeta;

    @SerializedName("resource_meta")
    private ResourceMeta resourceMeta;

    @SerializedName("version")
    private int version;

    public int getVersion() {
        return this.version;
    }

    public ResourceMeta getResourceMeta() {
        return this.resourceMeta;
    }

    public ReqMeta getReqMeta() {
        return this.reqMeta;
    }

    public GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class GlobalConfig {

        @SerializedName("check_update")
        private SettingsPollingConfig checkUpdate;

        @SerializedName("host_app_id")
        private List<String> hostAppId;

        @SerializedName("poll_enable")
        private int pollEnable;

        public int getPollEnable() {
            return this.pollEnable;
        }

        public SettingsPollingConfig getCheckUpdate() {
            return this.checkUpdate;
        }

        public List<String> getHostAppId() {
            return this.hostAppId;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ResourceMeta {

        @SerializedName("access_keys")
        private Map<String, AccessKeyMetaInfo> accessKeys;

        @SerializedName(MetadataParser.ParserState.START_CONFIG)
        private CurrentLevelConfig config;

        public Map<String, AccessKeyMetaInfo> getAccessKeys() {
            return this.accessKeys;
        }

        public CurrentLevelConfig getConfig() {
            return this.config;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class AccessKeyMetaInfo {

        @SerializedName("channels")
        private Map<String, ChannelMetaInfo> channels;

        @SerializedName(MetadataParser.ParserState.START_CONFIG)
        private CurrentLevelConfig config;

        public Map<String, ChannelMetaInfo> getChannels() {
            return this.channels;
        }

        public CurrentLevelConfig getConfig() {
            return this.config;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class CDNMultiVersion {

        @SerializedName("domains")
        private List<String> domains;

        public List<String> getDomains() {
            return this.domains;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ChannelMetaInfo {

        @SerializedName(MetadataParser.ParserState.START_CONFIG)
        private CurrentLevelConfig config;

        public CurrentLevelConfig getConfig() {
            return this.config;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class CurrentLevelConfig {

        @SerializedName("cdn_fallback")
        private CDNFallBackConfig cdnFallback;

        @SerializedName("cdn_multi_version")
        private CDNMultiVersion cdnMultiVersion;

        @SerializedName("pipeline")
        private List<PipelineStep> pipeline;

        @SerializedName("prefix_2_ak")
        private Map<String, String> prefix2AccessKey;

        public List<PipelineStep> getPipeline() {
            return this.pipeline;
        }

        public CDNFallBackConfig getCdnFallback() {
            return this.cdnFallback;
        }

        public CDNMultiVersion getCDNMultiVersion() {
            return this.cdnMultiVersion;
        }

        public Map<String, String> getPrefix2AccessKey() {
            return this.prefix2AccessKey;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class CDNFallBackConfig {

        @SerializedName("domains")
        private List<String> domains;

        @SerializedName("max_attempts")
        private int maxAttempts;

        @SerializedName("shuffle")
        private int shuffle;

        public List<String> getDomains() {
            return this.domains;
        }

        public int getMaxAttempts() {
            return this.maxAttempts;
        }

        public int getShuffle() {
            return this.shuffle;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class PipelineStep {

        @SerializedName("no_cache")
        private int noCache;

        @SerializedName("type")
        private int type;

        @SerializedName("update")
        private int update;

        public int getType() {
            return this.type;
        }

        public int getUpdate() {
            return this.update;
        }

        public int getNoCache() {
            return this.noCache;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ReqMeta {

        @SerializedName("aks")
        private List<String> aks;

        @SerializedName("check_update")
        private Map<String, GeckoPollingConfig> checkUpdate;

        @SerializedName("enable")
        private int enable;

        @SerializedName("fre_control_enable")
        private int freControlEnable;

        @SerializedName("lazy")
        private Map<String, LazyItem> lazy;

        @SerializedName("poll_enable")
        private int pollEnable;

        @SerializedName("queue")
        private List<RequestConfig> queue;

        public int getEnable() {
            return this.enable;
        }

        public int getPollEnable() {
            return this.pollEnable;
        }

        public int getFreControlEnable() {
            return this.freControlEnable;
        }

        public Map<String, GeckoPollingConfig> getCheckUpdate() {
            return this.checkUpdate;
        }

        public List<String> getAks() {
            return this.aks;
        }

        public List<RequestConfig> getQueue() {
            return this.queue;
        }

        public Map<String, LazyItem> getLazy() {
            return this.lazy;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class GeckoPollingConfig {

        @SerializedName("combine")
        private List<SyncItem> combine;

        @SerializedName(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
        private int interval;

        public List<SyncItem> getCombine() {
            return this.combine;
        }

        public int getInterval() {
            return this.interval;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class RequestConfig {

        @SerializedName("delay")
        private long delay;

        @SerializedName("sync")
        private List<SyncItem> sync;

        public long getDelay() {
            return this.delay;
        }

        public List<SyncItem> getSync() {
            return this.sync;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SyncItem {

        @SerializedName("ak")
        private String ak;

        @SerializedName("group")
        private List<String> group;

        @SerializedName("target")
        private List<String> target;

        public SyncItem(String str, List<String> list, List<String> list2) {
            List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List<String> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.ak = str;
            this.group = list3;
            this.target = list4;
        }

        public SyncItem() {
        }

        public String getAccessKey() {
            return this.ak;
        }

        public List<String> getGroup() {
            return this.group;
        }

        public List<String> getTarget() {
            return this.target;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SettingsPollingConfig {

        @SerializedName(EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL)
        private long interval;

        public long getInterval() {
            return this.interval;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class LazyItem {

        @SerializedName("channels")
        private List<String> channels;

        @SerializedName("groups")
        private List<String> groups;

        public List<String> getGroups() {
            return this.groups;
        }

        public List<String> getChannels() {
            return this.channels;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum PipelineType {
        GECKO(1),
        CDN(2),
        BUILTIN(3);

        private int val;

        public static PipelineType valueOf(String str) {
            return (PipelineType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PipelineType.class, str), PipelineType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        PipelineType(int i) {
            this.val = i;
        }

        public int getVal() {
            return this.val;
        }
    }
}
