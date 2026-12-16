package com.bytedance.falconx.debug.model;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebOfflineRuleModel {
    private String accessKey;
    private String appVersion;
    private List<Uri> cacheDir;
    private List<Pattern> cachePrefix;
    private String deviceId;
    private String host;
    private boolean isNeedServerMonitor;
    private String region;

    public WebOfflineRuleModel() {
    }

    public WebOfflineRuleModel(String str, List<Pattern> list, List<Uri> list2, String str2, boolean z, String str3, String str4, String str5) {
        List<Pattern> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Uri> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.accessKey = str;
        this.cachePrefix = list3;
        this.cacheDir = list4;
        this.deviceId = str2;
        this.isNeedServerMonitor = z;
        this.appVersion = str3;
        this.host = str4;
        this.region = str5;
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public List<Pattern> getCachePrefix() {
        return this.cachePrefix;
    }

    public void setCachePrefix(List<Pattern> list) {
        this.cachePrefix = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<Uri> getCacheDir() {
        return this.cacheDir;
    }

    public void setCacheDir(List<Uri> list) {
        this.cacheDir = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public boolean isNeedServerMonitor() {
        return this.isNeedServerMonitor;
    }

    public void setNeedServerMonitor(boolean z) {
        this.isNeedServerMonitor = z;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public String getHost() {
        return this.host;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String str) {
        this.region = str;
    }
}
