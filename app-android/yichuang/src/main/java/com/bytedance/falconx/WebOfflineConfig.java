package com.bytedance.falconx;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.statistic.IStatisticMonitor;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.utils.AppUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebOfflineConfig {
    private final String mAccessKey;
    private final String mAppVersion;
    private final List<Uri> mCacheDir;
    private final List<Pattern> mCachePrefix;
    private final Context mContext;
    private final String mDeviceId;
    private final String mHost;
    private final boolean mIsNeedServerMonitor;
    private final String mRegion;
    private final List<IRequestIntercept> mRequestIntercepts;
    private final IStatisticMonitor mStatisticMonitor;

    private WebOfflineConfig(Builder builder) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            throw new IllegalArgumentException("context == null");
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context != null) {
            this.mContext = ZeusTransformUtils.wrapperContext(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (TextUtils.isEmpty(builder.mAppVersion)) {
            this.mAppVersion = AppUtils.getVersion(this.mContext);
        } else {
            this.mAppVersion = builder.mAppVersion;
        }
        if (TextUtils.isEmpty(builder.mAccessKey)) {
            throw new IllegalArgumentException("accessKey empty");
        }
        this.mAccessKey = builder.mAccessKey;
        if (TextUtils.isEmpty(builder.mHost)) {
            throw new IllegalArgumentException("host empty");
        }
        this.mHost = builder.mHost;
        this.mCachePrefix = builder.mCachePrefix;
        this.mRequestIntercepts = builder.mRequestIntercepts;
        if (builder.mCacheDir == null) {
            this.mCacheDir = Arrays.asList(Uri.fromFile(new File(this.mContext.getFilesDir(), GeckoClient.GECKO_ROOT_DIR)));
        } else {
            this.mCacheDir = builder.mCacheDir;
        }
        this.mDeviceId = builder.mDeviceId;
        this.mStatisticMonitor = builder.mStatisticMonitor;
        String str = builder.mRegion;
        this.mRegion = str;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("region == null");
        }
        this.mIsNeedServerMonitor = builder.mIsNeedServerMonitor;
    }

    public Context getContext() {
        return this.mContext;
    }

    public List<Pattern> getCachePrefix() {
        return this.mCachePrefix;
    }

    public List<Uri> getCacheDir() {
        return this.mCacheDir;
    }

    public String getAccessKey() {
        return this.mAccessKey;
    }

    public boolean isNeedServerMonitor() {
        return this.mIsNeedServerMonitor;
    }

    public String getHost() {
        return this.mHost;
    }

    public IStatisticMonitor getStatisticMonitor() {
        return this.mStatisticMonitor;
    }

    public List<IRequestIntercept> getRequestIntercepts() {
        return this.mRequestIntercepts;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public String getRegion() {
        return this.mRegion;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private String mAccessKey;
        private String mAppVersion;
        private List<Uri> mCacheDir;
        private List<Pattern> mCachePrefix;
        private Context mContext;
        private String mDeviceId;
        private String mHost;
        private boolean mIsNeedServerMonitor;
        private String mRegion;
        private List<IRequestIntercept> mRequestIntercepts;
        private IStatisticMonitor mStatisticMonitor;

        public Builder(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mIsNeedServerMonitor = true;
            this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Builder cachePrefix(List<Pattern> list) {
            this.mCachePrefix = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder cacheDirs(List<Uri> list) {
            this.mCacheDir = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder requestIntercepts(List<IRequestIntercept> list) {
            this.mRequestIntercepts = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder statisticMonitor(IStatisticMonitor iStatisticMonitor) {
            this.mStatisticMonitor = (IStatisticMonitor) ZeusTransformUtils.wrapperContextForParams(iStatisticMonitor, IStatisticMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder needServerMonitor(boolean z) {
            this.mIsNeedServerMonitor = z;
            return this;
        }

        public Builder appVersion(String str) {
            this.mAppVersion = str;
            return this;
        }

        public Builder host(String str) {
            this.mHost = str;
            return this;
        }

        public Builder accessKey(String str) {
            this.mAccessKey = str;
            return this;
        }

        public Builder deviceId(String str) {
            this.mDeviceId = str;
            return this;
        }

        public Builder region(String str) {
            this.mRegion = str;
            return this;
        }

        public WebOfflineConfig build() {
            return new WebOfflineConfig(this);
        }
    }
}
