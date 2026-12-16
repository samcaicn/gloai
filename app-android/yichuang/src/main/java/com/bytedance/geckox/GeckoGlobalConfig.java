package com.bytedance.geckox;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.net.DefaultNetWork;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.spi.GeckoServiceManager;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.AppUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoGlobalConfig {
    private final long mAppColdStartTime;
    private final Long mAppId;
    private final String mAppVersion;
    private final Context mContext;
    private String mDeviceId;
    private final ENVType mEnv;
    private final IGeckoServiceManager mGeckoServiceManager;
    private String mHost;
    private final IMonitorConfig mMonitorConfig;
    private final INetWork mNetWork;
    private final String mRegion;
    private final IRequestTagHeaderProvider mRequestTagHeaderProvider;
    private final IStatisticMonitor mStatisticMonitor;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IMonitorConfig {
        String getChannel();

        Map<String, String> getCommonParams();

        String getMonitorHost();

        String getPackageId();

        String getUpdateVersionCode();

        boolean isOversea();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IRequestTagHeaderProvider {
        Pair<String, String> getRequestTagHeader(boolean z);
    }

    private GeckoGlobalConfig(Builder builder) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext = wrapperContext;
        if (wrapperContext == null) {
            throw new IllegalArgumentException("context is required");
        }
        Long l = builder.appId;
        this.mAppId = l;
        if (TextUtils.isEmpty(builder.appVersion)) {
            this.mAppVersion = AppUtils.getVersion(wrapperContext);
        } else {
            this.mAppVersion = builder.appVersion;
        }
        this.mDeviceId = builder.deviceId;
        this.mHost = builder.host;
        this.mRegion = builder.region;
        ENVType eNVType = builder.env;
        this.mEnv = eNVType;
        if (TextUtils.isEmpty(this.mHost)) {
            throw new IllegalArgumentException("host is required");
        }
        if (l == null) {
            throw new IllegalArgumentException("appId is required");
        }
        if (TextUtils.isEmpty(this.mDeviceId)) {
            throw new IllegalArgumentException("deviceId is required");
        }
        if (eNVType == null) {
            throw new IllegalArgumentException("env is required");
        }
        if (builder.mNetWork == null) {
            this.mNetWork = new DefaultNetWork();
        } else {
            this.mNetWork = builder.mNetWork;
        }
        this.mStatisticMonitor = builder.mStatisticMonitor;
        this.mRequestTagHeaderProvider = builder.requestTagHeaderProvider;
        this.mMonitorConfig = builder.monitorConfig;
        if (builder.appColdStartTime == 0) {
            this.mAppColdStartTime = System.currentTimeMillis();
        } else {
            this.mAppColdStartTime = builder.appColdStartTime;
        }
        if (builder.geckoServiceManager == null) {
            this.mGeckoServiceManager = new IGeckoServiceManager() { // from class: com.bytedance.geckox.GeckoGlobalConfig.1
                @Override // com.bytedance.geckox.spi.IServiceManager
                public <T> T getService(Class<T> cls) {
                    return (T) GeckoServiceManager.inst().getService(cls);
                }

                @Override // com.bytedance.geckox.spi.IServiceManager
                public <T> Set<T> getServices(Class<T> cls) {
                    return GeckoServiceManager.inst().getServices(cls);
                }

                @Override // com.bytedance.geckox.spi.IServiceManager
                public <T> void bindService(Class<T> cls, T t) {
                    GeckoServiceManager.inst().bindService(cls, t);
                }
            };
        } else {
            this.mGeckoServiceManager = builder.geckoServiceManager;
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public INetWork getNetWork() {
        return this.mNetWork;
    }

    public String getHost() {
        return this.mHost;
    }

    public long getAppId() {
        return this.mAppId.longValue();
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public ENVType getEnv() {
        return this.mEnv;
    }

    public IStatisticMonitor getStatisticMonitor() {
        return this.mStatisticMonitor;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getRegion() {
        return this.mRegion;
    }

    public IRequestTagHeaderProvider getRequestTagHeaderProvider() {
        return this.mRequestTagHeaderProvider;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setHost(String str) {
        this.mHost = str;
    }

    public IMonitorConfig getMonitorConfig() {
        return this.mMonitorConfig;
    }

    public IGeckoServiceManager getGeckoServiceManager() {
        return this.mGeckoServiceManager;
    }

    public long getAppColdStartTime() {
        return this.mAppColdStartTime;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private long appColdStartTime;
        private Long appId;
        private String appVersion;
        private String deviceId;
        private ENVType env;
        private IGeckoServiceManager geckoServiceManager;
        private String host;
        private Context mContext;
        private INetWork mNetWork;
        private IStatisticMonitor mStatisticMonitor;
        private IMonitorConfig monitorConfig;
        private String region;
        private IRequestTagHeaderProvider requestTagHeaderProvider;

        public Builder(Context context) {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Builder netStack(INetWork iNetWork) {
            this.mNetWork = (INetWork) ZeusTransformUtils.wrapperContextForParams(iNetWork, INetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            this.mStatisticMonitor = (IStatisticMonitor) ZeusTransformUtils.wrapperContextForParams(iStatisticMonitor, IStatisticMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder appId(long j) {
            this.appId = Long.valueOf(j);
            return this;
        }

        public Builder appVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder host(String str) {
            this.host = str;
            return this;
        }

        public Builder env(ENVType eNVType) {
            this.env = eNVType;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder requestTagHeaderProvider(IRequestTagHeaderProvider iRequestTagHeaderProvider) {
            this.requestTagHeaderProvider = (IRequestTagHeaderProvider) ZeusTransformUtils.wrapperContextForParams(iRequestTagHeaderProvider, IRequestTagHeaderProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder monitorConfig(IMonitorConfig iMonitorConfig) {
            this.monitorConfig = (IMonitorConfig) ZeusTransformUtils.wrapperContextForParams(iMonitorConfig, IMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder geckoServiceManager(IGeckoServiceManager iGeckoServiceManager) {
            this.geckoServiceManager = (IGeckoServiceManager) ZeusTransformUtils.wrapperContextForParams(iGeckoServiceManager, IGeckoServiceManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder appColdStartTime(long j) {
            this.appColdStartTime = j;
            return this;
        }

        public GeckoGlobalConfig build() {
            return new GeckoGlobalConfig(this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ENVType {
        BOE(1),
        DEV(1),
        PROD(2);

        private int val;

        public static ENVType valueOf(String str) {
            return (ENVType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ENVType.class, str), ENVType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public int getVal() {
            return this.val;
        }

        ENVType(int i) {
            this.val = i;
        }
    }
}
