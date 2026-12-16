package com.bytedance.sdk.open.aweme.init;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.core.OpenEventService;
import com.bytedance.sdk.open.aweme.core.OpenHostInfoService;
import com.bytedance.sdk.open.aweme.core.OpenHostSettingService;
import com.bytedance.sdk.open.aweme.core.OpenHostTicketService;
import com.bytedance.sdk.open.aweme.core.OpenImageService;
import com.bytedance.sdk.open.aweme.core.OpenLogService;
import com.bytedance.sdk.open.aweme.core.OpenNetworkService;
import com.bytedance.sdk.open.aweme.core.OpenOptionService;
import com.bytedance.sdk.open.aweme.core.service.OpenHostMobileAuthService;
import com.bytedance.sdk.open.aweme.core.service.OpenSdkMobileService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DouYinOpenSDKConfig {
    private boolean autoStartTracker;
    private String clientKey;
    private Context context;
    private boolean enableDefaultTicketGuard;
    private OpenEventService eventService;
    private OpenHostInfoService hostInfoService;
    private OpenHostSettingService hostSettingService;
    private OpenHostTicketService hostTicketService;
    private OpenImageService imageService;
    private boolean isDebug;
    private OpenLogService logService;
    private OpenNetworkService networkService;
    private OpenHostMobileAuthService openHostMobileAuthService;
    private OpenOptionService openOptionService;
    private OpenSdkMobileService openSdkMobileService;
    private boolean useClientTicket;
    private boolean useSdkAccessTicket;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private String clientKey;
        private Context context;
        private boolean enableDefaultTicketGuard;
        private OpenEventService eventService;
        private OpenHostInfoService hostInfoService;
        private OpenHostSettingService hostSettingService;
        private OpenHostTicketService hostTicketService;
        private OpenImageService imageService;
        private OpenLogService logService;
        private OpenNetworkService networkService;
        private OpenHostMobileAuthService openHostMobileAuthService;
        private OpenOptionService openOptionService;
        private OpenSdkMobileService openSdkMobileService;
        public boolean useClientTicket = false;
        private boolean isDebug = false;
        private boolean useSdkAccessTicket = false;
        private boolean autoStartTracker = true;

        public Builder autoStartTracker(boolean z) {
            this.autoStartTracker = z;
            return this;
        }

        public DouYinOpenSDKConfig build() {
            if (this.context == null) {
                throw new IllegalArgumentException("context不能为空");
            }
            if (TextUtils.isEmpty(this.clientKey)) {
                throw new IllegalArgumentException("clientKey不能为空");
            }
            DouYinOpenSDKConfig douYinOpenSDKConfig = new DouYinOpenSDKConfig();
            Context context = this.context;
            if (!ZeusTransformUtils.instanceOf(context, Application.class)) {
                context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            douYinOpenSDKConfig.clientKey = this.clientKey;
            DouYinOpenSDKConfig.access$302(douYinOpenSDKConfig, this.hostInfoService);
            DouYinOpenSDKConfig.access$402(douYinOpenSDKConfig, this.networkService);
            DouYinOpenSDKConfig.access$502(douYinOpenSDKConfig, this.imageService);
            DouYinOpenSDKConfig.access$602(douYinOpenSDKConfig, this.logService);
            DouYinOpenSDKConfig.access$702(douYinOpenSDKConfig, this.eventService);
            douYinOpenSDKConfig.enableDefaultTicketGuard = this.enableDefaultTicketGuard;
            DouYinOpenSDKConfig.access$902(douYinOpenSDKConfig, this.hostSettingService);
            DouYinOpenSDKConfig.access$1002(douYinOpenSDKConfig, this.hostTicketService);
            douYinOpenSDKConfig.useClientTicket = this.useClientTicket;
            DouYinOpenSDKConfig.access$1202(douYinOpenSDKConfig, this.openOptionService);
            douYinOpenSDKConfig.isDebug = this.isDebug;
            DouYinOpenSDKConfig.access$1402(douYinOpenSDKConfig, this.openSdkMobileService);
            DouYinOpenSDKConfig.access$1502(douYinOpenSDKConfig, this.openHostMobileAuthService);
            douYinOpenSDKConfig.useSdkAccessTicket = this.useSdkAccessTicket;
            douYinOpenSDKConfig.autoStartTracker = this.autoStartTracker;
            return douYinOpenSDKConfig;
        }

        public Builder clientKey(String str) {
            this.clientKey = str;
            return this;
        }

        public Builder context(Context context) {
            this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder debug(boolean z) {
            this.isDebug = z;
            return this;
        }

        public Builder enableDefaultTicketGuard(boolean z) {
            this.enableDefaultTicketGuard = z;
            return this;
        }

        public Builder eventService(OpenEventService openEventService) {
            this.eventService = (OpenEventService) ZeusTransformUtils.wrapperContextForParams(openEventService, OpenEventService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder hostInfoService(OpenHostInfoService openHostInfoService) {
            this.hostInfoService = (OpenHostInfoService) ZeusTransformUtils.wrapperContextForParams(openHostInfoService, OpenHostInfoService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder hostSettingService(OpenHostSettingService openHostSettingService) {
            this.hostSettingService = (OpenHostSettingService) ZeusTransformUtils.wrapperContextForParams(openHostSettingService, OpenHostSettingService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder hostTicketService(OpenHostTicketService openHostTicketService) {
            this.hostTicketService = (OpenHostTicketService) ZeusTransformUtils.wrapperContextForParams(openHostTicketService, OpenHostTicketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder imageService(OpenImageService openImageService) {
            this.imageService = (OpenImageService) ZeusTransformUtils.wrapperContextForParams(openImageService, OpenImageService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder logService(OpenLogService openLogService) {
            this.logService = (OpenLogService) ZeusTransformUtils.wrapperContextForParams(openLogService, OpenLogService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder networkService(OpenNetworkService openNetworkService) {
            this.networkService = (OpenNetworkService) ZeusTransformUtils.wrapperContextForParams(openNetworkService, OpenNetworkService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder openHostMobileAuthService(OpenHostMobileAuthService openHostMobileAuthService) {
            this.openHostMobileAuthService = (OpenHostMobileAuthService) ZeusTransformUtils.wrapperContextForParams(openHostMobileAuthService, OpenHostMobileAuthService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder openOptionService(OpenOptionService openOptionService) {
            this.openOptionService = (OpenOptionService) ZeusTransformUtils.wrapperContextForParams(openOptionService, OpenOptionService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder openSdkMobileService(OpenSdkMobileService openSdkMobileService) {
            this.openSdkMobileService = (OpenSdkMobileService) ZeusTransformUtils.wrapperContextForParams(openSdkMobileService, OpenSdkMobileService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder useClientTicket(boolean z) {
            this.useClientTicket = z;
            return this;
        }

        public Builder useSdkAccessTicket(boolean z) {
            this.useSdkAccessTicket = z;
            return this;
        }
    }

    private DouYinOpenSDKConfig() {
        this.enableDefaultTicketGuard = false;
        this.useClientTicket = false;
        this.isDebug = false;
        this.autoStartTracker = false;
        this.useSdkAccessTicket = false;
    }

    static /* synthetic */ OpenHostTicketService access$1002(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenHostTicketService openHostTicketService) {
        OpenHostTicketService openHostTicketService2 = (OpenHostTicketService) ZeusTransformUtils.wrapperContextForParams(openHostTicketService, OpenHostTicketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.hostTicketService = openHostTicketService2;
        return openHostTicketService2;
    }

    static /* synthetic */ Context access$102(DouYinOpenSDKConfig douYinOpenSDKConfig, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.context = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return context2;
    }

    static /* synthetic */ OpenOptionService access$1202(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenOptionService openOptionService) {
        OpenOptionService openOptionService2 = (OpenOptionService) ZeusTransformUtils.wrapperContextForParams(openOptionService, OpenOptionService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.openOptionService = openOptionService2;
        return openOptionService2;
    }

    static /* synthetic */ OpenSdkMobileService access$1402(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenSdkMobileService openSdkMobileService) {
        OpenSdkMobileService openSdkMobileService2 = (OpenSdkMobileService) ZeusTransformUtils.wrapperContextForParams(openSdkMobileService, OpenSdkMobileService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.openSdkMobileService = openSdkMobileService2;
        return openSdkMobileService2;
    }

    static /* synthetic */ OpenHostMobileAuthService access$1502(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenHostMobileAuthService openHostMobileAuthService) {
        OpenHostMobileAuthService openHostMobileAuthService2 = (OpenHostMobileAuthService) ZeusTransformUtils.wrapperContextForParams(openHostMobileAuthService, OpenHostMobileAuthService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.openHostMobileAuthService = openHostMobileAuthService2;
        return openHostMobileAuthService2;
    }

    static /* synthetic */ OpenHostInfoService access$302(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenHostInfoService openHostInfoService) {
        OpenHostInfoService openHostInfoService2 = (OpenHostInfoService) ZeusTransformUtils.wrapperContextForParams(openHostInfoService, OpenHostInfoService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.hostInfoService = openHostInfoService2;
        return openHostInfoService2;
    }

    static /* synthetic */ OpenNetworkService access$402(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenNetworkService openNetworkService) {
        OpenNetworkService openNetworkService2 = (OpenNetworkService) ZeusTransformUtils.wrapperContextForParams(openNetworkService, OpenNetworkService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.networkService = openNetworkService2;
        return openNetworkService2;
    }

    static /* synthetic */ OpenImageService access$502(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenImageService openImageService) {
        OpenImageService openImageService2 = (OpenImageService) ZeusTransformUtils.wrapperContextForParams(openImageService, OpenImageService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.imageService = openImageService2;
        return openImageService2;
    }

    static /* synthetic */ OpenLogService access$602(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenLogService openLogService) {
        OpenLogService openLogService2 = (OpenLogService) ZeusTransformUtils.wrapperContextForParams(openLogService, OpenLogService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.logService = openLogService2;
        return openLogService2;
    }

    static /* synthetic */ OpenEventService access$702(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenEventService openEventService) {
        OpenEventService openEventService2 = (OpenEventService) ZeusTransformUtils.wrapperContextForParams(openEventService, OpenEventService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.eventService = openEventService2;
        return openEventService2;
    }

    static /* synthetic */ OpenHostSettingService access$902(DouYinOpenSDKConfig douYinOpenSDKConfig, OpenHostSettingService openHostSettingService) {
        OpenHostSettingService openHostSettingService2 = (OpenHostSettingService) ZeusTransformUtils.wrapperContextForParams(openHostSettingService, OpenHostSettingService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        douYinOpenSDKConfig.hostSettingService = openHostSettingService2;
        return openHostSettingService2;
    }

    public String getClientKey() {
        return this.clientKey;
    }

    public Context getContext() {
        return this.context;
    }

    public boolean getEnableDefaultTicketGuard() {
        return this.enableDefaultTicketGuard;
    }

    public OpenEventService getEventService() {
        return this.eventService;
    }

    public OpenHostInfoService getHostInfoService() {
        return this.hostInfoService;
    }

    public OpenHostSettingService getHostSettingService() {
        return this.hostSettingService;
    }

    public OpenHostTicketService getHostTicketService() {
        return this.hostTicketService;
    }

    public OpenImageService getImageService() {
        return this.imageService;
    }

    public OpenLogService getLogService() {
        return this.logService;
    }

    public OpenNetworkService getNetworkService() {
        return this.networkService;
    }

    public OpenHostMobileAuthService getOpenHostMobileAuthService() {
        return this.openHostMobileAuthService;
    }

    public OpenOptionService getOpenOptionService() {
        return this.openOptionService;
    }

    public OpenSdkMobileService getOpenSdkMobileService() {
        return this.openSdkMobileService;
    }

    public boolean isAutoStartTracker() {
        return this.autoStartTracker;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public boolean isUseClientTicket() {
        return this.useClientTicket;
    }

    public boolean isUseSdkAccessTicket() {
        return this.useSdkAccessTicket;
    }
}
