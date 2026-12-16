package com.bytedance.android.openlive.broadcast.api;

import android.app.Application;
import androidx.annotation.NonNull;
import com.bytedance.android.openlive.broadcast.api.model.BroadcastPrivacyConfig;
import com.volcengine.zeus.wrapper.PluginApplicationWrapper;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class BroadcastInitConfig {
    public final String appId;
    public final String appName;
    public final Application application;
    public final IAuthInfoDelegate authInfoDelegate;
    public final boolean autoFetchPlugin;
    public final IBroadcastIntercept broadcastIntercept;
    public final String channel;
    public final InitBroadcastListener initBroadcastListener;
    public final Map<String, String> initExtra;
    public final boolean isDebug;
    public final boolean pauseWhenAppBackground;
    public final String pluginPath;
    public final BroadcastPrivacyConfig privacyConfig;
    public final long versionCode;
    public final String versionName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class Builder {
        private final String appId;
        private final String appName;
        private final Application application;
        private InitBroadcastListener initBroadcastListener;
        private boolean isDebug;
        private String pluginPath;
        private BroadcastPrivacyConfig privacyConfig;
        private final long versionCode;
        private final String versionName;
        private String channel = "default";
        private boolean pauseWhenAppBackground = true;
        private boolean autoFetchPlugin = true;
        private Map<String, String> initExtra = null;
        private IAuthInfoDelegate authInfoDelegate = null;
        private IBroadcastIntercept broadcastIntercept = null;

        public Builder(@NonNull Application application, String str, String str2, String str3, long j) {
            this.application = application;
            this.appId = str;
            this.appName = str2;
            this.versionName = str3;
            this.versionCode = j;
        }

        public Builder addInitExtra(Map<String, String> map) {
            this.initExtra = map;
            return this;
        }

        public Builder authInfoDelegate(IAuthInfoDelegate iAuthInfoDelegate) {
            this.authInfoDelegate = iAuthInfoDelegate;
            return this;
        }

        public Builder autoFetchPlugin(boolean z) {
            this.autoFetchPlugin = z;
            return this;
        }

        public Builder broadcastIntercept(IBroadcastIntercept iBroadcastIntercept) {
            this.broadcastIntercept = iBroadcastIntercept;
            return this;
        }

        public BroadcastInitConfig build() {
            return new BroadcastInitConfig(this);
        }

        public Builder channel(String str) {
            this.channel = str;
            return this;
        }

        public InitBroadcastListener getInitBroadcastListener() {
            return this.initBroadcastListener;
        }

        public Builder isDebug(boolean z) {
            this.isDebug = z;
            return this;
        }

        public Builder pauseWhenAppBackground(boolean z) {
            this.pauseWhenAppBackground = z;
            return this;
        }

        public Builder pluginPath(String str) {
            this.pluginPath = str;
            return this;
        }

        public Builder privacyConfig(BroadcastPrivacyConfig broadcastPrivacyConfig) {
            this.privacyConfig = broadcastPrivacyConfig;
            return this;
        }

        public Builder setInitBroadcastListener(InitBroadcastListener initBroadcastListener) {
            this.initBroadcastListener = initBroadcastListener;
            return this;
        }
    }

    private BroadcastInitConfig(Builder builder) {
        Application application = builder.application;
        this.application = application instanceof PluginApplicationWrapper ? ((PluginApplicationWrapper) application).mOriginApplication : application;
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.versionName = builder.versionName;
        this.versionCode = builder.versionCode;
        this.channel = builder.channel;
        this.isDebug = builder.isDebug;
        this.pauseWhenAppBackground = builder.pauseWhenAppBackground;
        this.autoFetchPlugin = builder.autoFetchPlugin;
        this.pluginPath = builder.pluginPath;
        this.initExtra = builder.initExtra;
        this.privacyConfig = builder.privacyConfig;
        this.initBroadcastListener = builder.initBroadcastListener;
        this.authInfoDelegate = builder.authInfoDelegate;
        this.broadcastIntercept = builder.broadcastIntercept;
    }
}
