package com.bytedance.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.clean.cache.CacheConfig;
import com.bytedance.geckox.net.DefaultNetWork;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.ThreadPool;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoConfig {
    private final List<String> mAccessKeys;
    private final List<String> mAllLocalAccessKeys;
    private Long mAppId;
    private final String mAppVersion;
    private final CacheConfig mCacheConfig;
    private final Executor mCheckUpdateExecutor;
    private final Context mContext;
    private String mDeviceId;
    private final boolean mEnableSync;
    private final String mHost;
    private final boolean mIsLoopCheck;
    private INetWork mNetWork;
    private final IStatisticMonitor mStatisticMonitor;
    private final Executor mUpdateExecutor;
    private final String region;
    private final File resRootDir;
    private final String uid;

    private GeckoConfig(Builder builder) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mContext = wrapperContext;
        if (wrapperContext == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = builder.mAccessKeys;
        this.mAccessKeys = list;
        List<String> list2 = builder.mAllLocalAccessKeys;
        this.mAllLocalAccessKeys = list2;
        this.mCacheConfig = builder.mCacheConfig;
        this.mAppId = builder.appId;
        if (TextUtils.isEmpty(builder.appVersion)) {
            this.mAppVersion = AppUtils.getVersion(wrapperContext);
        } else {
            this.mAppVersion = builder.appVersion;
        }
        this.mDeviceId = builder.deviceId;
        this.region = builder.region;
        this.uid = builder.uid;
        if (builder.resRootDir == null) {
            this.resRootDir = new File(wrapperContext.getFilesDir(), GeckoClient.GECKO_ROOT_DIR);
        } else {
            this.resRootDir = builder.resRootDir;
        }
        String str = builder.host;
        this.mHost = str;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("host is null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("accessKey is empty");
        }
        if (list2 == null || list2.isEmpty()) {
            throw new IllegalArgumentException("local accessKey is empty");
        }
        if (!list2.containsAll(list)) {
            throw new IllegalArgumentException("local accessKey must contain accessKey");
        }
        if (this.mAppId == null) {
            throw new IllegalArgumentException("appId is null");
        }
        if (TextUtils.isEmpty(this.mDeviceId)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.mUpdateExecutor = ThreadPool.inst().getDefaultPriorityUpdateExecutor();
        if (builder.mCheckUpdateExecutor == null) {
            this.mCheckUpdateExecutor = ThreadPool.inst().newDefaultCheckUpdateExecutor();
        } else {
            this.mCheckUpdateExecutor = builder.mCheckUpdateExecutor;
        }
        if (builder.mNetWork == null) {
            this.mNetWork = new DefaultNetWork();
        } else {
            this.mNetWork = builder.mNetWork;
        }
        this.mStatisticMonitor = builder.mStatisticMonitor;
        this.mIsLoopCheck = builder.mIsLoopCheck;
        this.mEnableSync = builder.enableSync;
    }

    public Context getContext() {
        return this.mContext;
    }

    public CacheConfig getCacheConfig() {
        return this.mCacheConfig;
    }

    public List<String> getAllLocalAccessKeys() {
        return this.mAllLocalAccessKeys;
    }

    public List<String> getAccessKeys() {
        return this.mAccessKeys;
    }

    public String getAccessKey() {
        return (String) ZeusTransformUtils.preCheckCast(this.mAccessKeys.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Executor getUpdateExecutor() {
        return this.mUpdateExecutor;
    }

    public Executor getCheckUpdateExecutor() {
        return this.mCheckUpdateExecutor;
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

    public String getUid() {
        return this.uid;
    }

    public String getRegion() {
        return this.region;
    }

    public File getResRootDir() {
        return this.resRootDir;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public IStatisticMonitor getStatisticMonitor() {
        return this.mStatisticMonitor;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public boolean isLoopCheck() {
        return this.mIsLoopCheck;
    }

    public boolean isEnableSync() {
        return this.mEnableSync;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setAppId(long j) {
        this.mAppId = Long.valueOf(j);
    }

    public void setNetWork(INetWork iNetWork) {
        this.mNetWork = (INetWork) ZeusTransformUtils.wrapperContextForParams(iNetWork, INetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private Long appId;
        private String appVersion;
        private String deviceId;
        private boolean enableSync;
        private String host;
        private List<String> mAccessKeys;
        private List<String> mAllLocalAccessKeys;
        private CacheConfig mCacheConfig;
        private Executor mCheckUpdateExecutor;
        private Context mContext;
        private boolean mIsLoopCheck;
        private INetWork mNetWork;
        private IStatisticMonitor mStatisticMonitor;
        private Executor mUpdateExecutor;
        private String region;
        private File resRootDir;
        private String uid;

        public Builder needServerMonitor(boolean z) {
            return this;
        }

        public Builder(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mIsLoopCheck = false;
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Builder allLocalAccessKeys(String... strArr) {
            if (strArr != null && strArr.length >= 1) {
                this.mAllLocalAccessKeys = Arrays.asList(strArr);
            }
            return this;
        }

        public Builder accessKey(String... strArr) {
            if (strArr != null && strArr.length >= 1) {
                this.mAccessKeys = Arrays.asList(strArr);
            }
            return this;
        }

        public Builder netStack(INetWork iNetWork) {
            this.mNetWork = (INetWork) ZeusTransformUtils.wrapperContextForParams(iNetWork, INetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            this.mStatisticMonitor = (IStatisticMonitor) ZeusTransformUtils.wrapperContextForParams(iStatisticMonitor, IStatisticMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder updateExecutor(Executor executor) {
            this.mUpdateExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder checkUpdateExecutor(Executor executor) {
            this.mCheckUpdateExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder cacheConfig(CacheConfig cacheConfig) {
            this.mCacheConfig = cacheConfig;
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

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder resRootDir(File file) {
            this.resRootDir = file;
            return this;
        }

        public Builder isLoopCheck(boolean z) {
            this.mIsLoopCheck = z;
            return this;
        }

        public Builder setEnableSync(boolean z) {
            this.enableSync = z;
            return this;
        }

        public GeckoConfig build() {
            return new GeckoConfig(this);
        }
    }
}
