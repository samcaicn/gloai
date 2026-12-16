package com.bytedance.android.sodecompress;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.log.ILogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class SoDecompressParam {
    public Set<String> dynamic;
    public ILogger logger;
    public String version;

    private SoDecompressParam(String str, ILogger iLogger, Set<String> set) {
        ILogger iLogger2 = (ILogger) ZeusTransformUtils.wrapperContextForParams(iLogger, ILogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.version = str;
        this.logger = iLogger2;
        this.dynamic = set2;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private Set<String> dynamic = new HashSet();
        private ILogger logger;
        private String version;

        private Builder() {
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public static Builder newBuilder(Builder builder) {
            Builder builder2 = new Builder();
            builder2.version = builder.version;
            builder2.dynamic = builder.dynamic;
            builder2.logger = builder.logger;
            return builder2;
        }

        public Builder setVersion(String str) {
            this.version = str;
            return this;
        }

        public Builder setLogger(ILogger iLogger) {
            this.logger = (ILogger) ZeusTransformUtils.wrapperContextForParams(iLogger, ILogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder setDynamic(List<String> list) {
            this.dynamic.addAll((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return this;
        }

        public SoDecompressParam build() {
            return new SoDecompressParam(this.version, this.logger, this.dynamic);
        }
    }
}
