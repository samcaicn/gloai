package com.bytedance.applog.manager;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.bdinstall.IBdInstallService;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.util.JsonUtils;
import com.bytedance.applog.util.RomUtils;
import com.bytedance.applog.util.TLog;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.l_.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DeviceManager {
    private static final List<String> logTags = Collections.singletonList("DeviceManager");
    private final AppLogInstance appLogInstance;
    private volatile boolean mAllReady;
    private final IBdInstallService mBDInstallService;
    private final ConfigManager mConfig;
    private volatile JSONObject mHeader;
    private final SharedPreferences mSp;

    public DeviceManager(AppLogInstance appLogInstance, ConfigManager configManager, IBdInstallService iBdInstallService) {
        IBdInstallService iBdInstallService2 = (IBdInstallService) ZeusTransformUtils.wrapperContextForParams(iBdInstallService, IBdInstallService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.appLogInstance = appLogInstance;
        this.mConfig = configManager;
        this.mBDInstallService = iBdInstallService2;
        this.mSp = configManager.getStatSp();
        this.mHeader = new JSONObject();
    }

    public <T> T getHeaderValue(String str, T t, Class<T> cls) {
        return (T) this.appLogInstance.getApiParamsUtil().getValue(this.mHeader, str, t, cls);
    }

    public JSONObject getCopiedHeader() {
        return Utils.copyJson(this.mHeader);
    }

    public long getVersionCode() {
        ai installOptions = this.mBDInstallService.getInstallOptions();
        if (installOptions != null) {
            return installOptions.g();
        }
        return 0L;
    }

    public String getVersionName() {
        ai installOptions = this.mBDInstallService.getInstallOptions();
        return installOptions != null ? installOptions.e() : "";
    }

    public synchronized void setExternalAbVersion(String str) {
        Set<String> setFromString = getSetFromString(this.mConfig.getExternalAbVersion());
        Set<String> setFromString2 = getSetFromString(this.mHeader.optString(Api.KEY_AB_SDK_VERSION));
        setFromString2.removeAll(setFromString);
        setFromString2.addAll(getSetFromString(str));
        this.mConfig.setExternalAbVersion(str);
        setAbSdkVersion(getStringsFromSet(setFromString2));
    }

    private String getStringsFromSet(Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    private Set<String> getSetFromString(String str) {
        String[] split;
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str) && (split = str.split(",")) != null && split.length > 0) {
            for (String str2 : split) {
                if (!TextUtils.isEmpty(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        return hashSet;
    }

    public void setUserUniqueId(String str) {
        this.mConfig.setUserUniqueId(str);
    }

    public String getUserUniqueId() {
        if (this.mAllReady) {
            return this.mHeader.optString(Api.KEY_USER_UNIQUE_ID, "");
        }
        ConfigManager configManager = this.mConfig;
        return configManager != null ? configManager.getUserUniqueId() : "";
    }

    private void setAbSdkVersion(String str) {
        if (updateHeader(Api.KEY_AB_SDK_VERSION, str)) {
            this.mConfig.setAbSdkVersion(str);
        }
    }

    private boolean updateHeader(String str, Object obj) {
        boolean z;
        Object opt = this.mHeader.opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.mHeader;
                    JSONObject jSONObject2 = new JSONObject();
                    Utils.copy(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.mHeader = jSONObject2;
                } catch (JSONException e) {
                    this.appLogInstance.getLogger().error(logTags, "update header failed", e, new Object[0]);
                }
            }
            z = true;
        }
        this.appLogInstance.getLogger().debug(logTags, "updateHeader, " + str + ", " + opt + ", " + obj, new Object[0]);
        return z;
    }

    public boolean isValidDidAndIid() {
        return isValidDidAndIid(this.mHeader);
    }

    public boolean isValidDidAndIid(JSONObject jSONObject) {
        if (jSONObject != null) {
            return Utils.checkId(jSONObject.optString(Api.KEY_DEVICE_ID, "")) && Utils.checkId(jSONObject.optString(Api.KEY_INSTALL_ID, ""));
        }
        return false;
    }

    public String getAbSdkVersion() {
        return this.mConfig.getAbSdkVersion();
    }

    public long getLastVersionCode() {
        try {
            return this.mSp.getLong(Api.KEY_VERSION_CODE, 0L);
        } catch (ClassCastException unused) {
            long j = this.mSp.getInt(Api.KEY_VERSION_CODE, 0);
            this.mSp.edit().putLong(Api.KEY_VERSION_CODE, j).apply();
            return j;
        }
    }

    public void updateHeader(JSONObject jSONObject) {
        this.appLogInstance.getLogger().debug(logTags, "updateHeader: {}", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        String abSdkVersion = this.appLogInstance.getAbSdkVersion();
        synchronized (this) {
            Utils.copy(jSONObject2, this.mHeader);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject2.put(str, jSONObject.opt(str));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            try {
                jSONObject2.put(Api.KEY_SDK_VERSION, 506100590);
                jSONObject2.put(Api.KEY_SDK_VERSION_CODE, TLog.SDK_VERSION_CODE);
                jSONObject2.put(Api.KEY_SDK_VERSION_NAME, "5.6.10-bugfix.5");
                if (!TextUtils.isEmpty(abSdkVersion)) {
                    jSONObject2.put(Api.KEY_AB_SDK_VERSION, abSdkVersion);
                }
                loadHarmonyInfo(jSONObject2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.mHeader = jSONObject2;
            this.mAllReady = true;
        }
        SharedPreferences.Editor edit = this.mSp.edit();
        edit.putLong(Api.KEY_VERSION_CODE, this.mHeader.optLong(Api.KEY_VERSION_CODE, 0L));
        edit.putString(Api.KEY_CHANNEL, this.mHeader.optString(Api.KEY_CHANNEL, ""));
        edit.apply();
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("set_header", new EventBus.DataFetcher() { // from class: com.bytedance.applog.manager.DeviceManager.1
            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject3 = new JSONObject();
                JsonUtils.mergeJsonObject(DeviceManager.this.mHeader, jSONObject3);
                try {
                    jSONObject3.put("appId", DeviceManager.this.appLogInstance.getAppId());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    private void loadHarmonyInfo(JSONObject jSONObject) {
        boolean isHarmonyUI = RomUtils.isHarmonyUI();
        try {
            jSONObject.put("platform", isHarmonyUI ? "Harmony" : "Android");
        } catch (JSONException e) {
            this.appLogInstance.getLogger().debug(logTags, "loadHarmonyInfo failed", e);
        }
        if (isHarmonyUI) {
            try {
                jSONObject.put("harmony_os_api", u.a("hw_sc.build.os.apiversion"));
                jSONObject.put("harmony_os_version", u.a("hw_sc.build.platform.version"));
                jSONObject.put("harmony_release_type", u.a("hw_sc.build.os.releasetype"));
            } catch (Throwable th) {
                this.appLogInstance.getLogger().debug(logTags, "loadHarmonyInfo failed", th);
            }
        }
    }

    public boolean isHeaderReady() {
        return this.mAllReady && isValidDidAndIid();
    }
}
