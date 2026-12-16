package com.bytedance.geckox;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AppSettingsManager {
    private int availableStorageFull;
    private int availableStoragePatch;
    private volatile Map<String, ArrayList<String>> cleanChannels;
    private volatile Map<String, String> cleanGroupMap;
    private boolean ensureInit;
    private boolean useBytediff;
    private boolean useFileMD5Check;

    private AppSettingsManager() {
        this.availableStorageFull = -1;
        this.availableStoragePatch = -1;
        this.useBytediff = true;
        this.useFileMD5Check = true;
        this.ensureInit = false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class SingletonHolder {
        private static AppSettingsManager instance = new AppSettingsManager();

        private SingletonHolder() {
        }
    }

    public static AppSettingsManager inst() {
        return SingletonHolder.instance;
    }

    public void setCleanGroupMap(Map<String, String> map) {
        this.cleanGroupMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<String, String> getCleanGroupMap() {
        return this.cleanGroupMap;
    }

    public void setCleanChannels(Map<String, ArrayList<String>> map) {
        this.cleanChannels = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<String, ArrayList<String>> getCleanChannels() {
        return this.cleanChannels;
    }

    public boolean getUseBytediff() {
        return this.useBytediff;
    }

    public void setUseBytediff(boolean z) {
        this.useBytediff = z;
    }

    public int getAvailableStorageFull() {
        return this.availableStorageFull;
    }

    public void setAvailableStorageFull(int i) {
        this.availableStorageFull = i;
    }

    public int getAvailableStoragePatch() {
        return this.availableStoragePatch;
    }

    public void setAvailableStoragePatch(int i) {
        this.availableStoragePatch = i;
    }

    public boolean isUseFileMD5Check() {
        return this.useFileMD5Check;
    }

    public void setUseFileMD5Check(boolean z) {
        this.useFileMD5Check = z;
    }

    public boolean isEnsureInit() {
        return this.ensureInit;
    }

    public void setEnsureInit(boolean z) {
        this.ensureInit = z;
    }
}
