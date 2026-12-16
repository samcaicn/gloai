package com.bytedance.geckox.statistic.monitor;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoSDK;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MonitorManager {
    private AtomicBoolean mIsInit;
    private SDKMonitor mSDKMonitor;

    private MonitorManager() {
        this.mIsInit = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SingletonHolder {
        private static MonitorManager instance = new MonitorManager();

        private SingletonHolder() {
        }
    }

    public static MonitorManager inst() {
        return SingletonHolder.instance;
    }

    public void init(Context context, GeckoGlobalConfig geckoGlobalConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoGlobalConfig.IMonitorConfig monitorConfig = geckoGlobalConfig.getMonitorConfig();
        if (monitorConfig != null && this.mIsInit.compareAndSet(false, true)) {
            String valueOf = String.valueOf(monitorConfig.isOversea() ? GeckoSDK.GECKO_SDK_AID_OVERSEA : GeckoSDK.GECKO_SDK_AID);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Api.KEY_DEVICE_ID, geckoGlobalConfig.getDeviceId());
                jSONObject.put("host_aid", geckoGlobalConfig.getAppId());
                jSONObject.put(Api.KEY_SDK_VERSION, "3.2.10");
                jSONObject.put(Api.KEY_APP_VERSION, geckoGlobalConfig.getAppVersion());
                String channel = monitorConfig.getChannel();
                if (!TextUtils.isEmpty(channel)) {
                    jSONObject.put(Api.KEY_CHANNEL, channel);
                }
                String updateVersionCode = monitorConfig.getUpdateVersionCode();
                if (!TextUtils.isEmpty(updateVersionCode)) {
                    jSONObject.put("update_version_code", updateVersionCode);
                }
                String packageId = monitorConfig.getPackageId();
                if (!TextUtils.isEmpty(packageId)) {
                    jSONObject.put("package_name", packageId);
                }
                SDKMonitorUtils.setDefaultReportUrl(valueOf, Collections.singletonList(monitorConfig.getMonitorHost() + com.bytedance.geckox.net.Api.MONITOR_REPORT));
                SDKMonitorUtils.setConfigUrl(valueOf, Collections.singletonList(monitorConfig.getMonitorHost() + com.bytedance.geckox.net.Api.MONITOR_CONFIG));
                SDKMonitorUtils.initMonitor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), valueOf, jSONObject, new SDKMonitor.IGetExtendParams(this, monitorConfig, geckoGlobalConfig) { // from class: com.bytedance.geckox.statistic.monitor.MonitorManager.1
                    final /* synthetic */ MonitorManager this$0;
                    final /* synthetic */ GeckoGlobalConfig val$config;
                    final /* synthetic */ GeckoGlobalConfig.IMonitorConfig val$monitorConfig;

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public String getSessionId() {
                        return null;
                    }

                    {
                        GeckoGlobalConfig.IMonitorConfig iMonitorConfig = (GeckoGlobalConfig.IMonitorConfig) ZeusTransformUtils.wrapperContextForParams(monitorConfig, GeckoGlobalConfig.IMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.this$0 = this;
                        this.val$monitorConfig = iMonitorConfig;
                        this.val$config = geckoGlobalConfig;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public Map<String, String> getCommonParams() {
                        Map<String, String> commonParams = this.val$monitorConfig.getCommonParams();
                        if (commonParams == null) {
                            commonParams = new HashMap<>();
                        }
                        commonParams.put("oversea", this.val$monitorConfig.isOversea() ? "1" : Room.USER_FROM_TIMELINE);
                        commonParams.put("host_aid", String.valueOf(this.val$config.getAppId()));
                        return commonParams;
                    }
                });
                this.mSDKMonitor = SDKMonitorUtils.getInstance(valueOf);
            } catch (JSONException e) {
                GeckoLogger.d(GeckoClient.TAG, "monitor init failed", e);
            }
        }
    }

    public boolean hasInit() {
        return this.mIsInit.get();
    }

    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!this.mIsInit.get()) {
            throw new IllegalStateException("Please init MonitorManager first");
        }
        SDKMonitor sDKMonitor = this.mSDKMonitor;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        if (!this.mIsInit.get()) {
            throw new IllegalStateException("Please init MonitorManager first");
        }
        SDKMonitor sDKMonitor = this.mSDKMonitor;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorStatusRate(str, i, jSONObject);
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!this.mIsInit.get()) {
            throw new IllegalStateException("Please init MonitorManager first");
        }
        SDKMonitor sDKMonitor = this.mSDKMonitor;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorDuration(str, jSONObject, jSONObject2);
    }

    public void monitorCommonLog(String str, JSONObject jSONObject) {
        if (!this.mIsInit.get()) {
            throw new IllegalStateException("Please init MonitorManager first");
        }
        SDKMonitor sDKMonitor = this.mSDKMonitor;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorCommonLog(str, jSONObject);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (!this.mIsInit.get()) {
            throw new IllegalStateException("Please init MonitorManager first");
        }
        SDKMonitor sDKMonitor = this.mSDKMonitor;
        if (sDKMonitor == null) {
            return;
        }
        sDKMonitor.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
