package com.bytedance.android.livesdkapi.depend.plugin;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DownloadRequest {
    private String currentUrl;
    private PluginInfo info;
    private String mDownloadDir;
    private String mDownloadFilename;
    private boolean mOnlyWifi;
    private String mUrl;
    private int currentRequestUrlIndex = 0;
    private List<String> mUrls = new ArrayList();

    public DownloadRequest(Builder builder) {
        this.mUrl = builder.mUrl;
        this.mDownloadFilename = builder.mDownloadFilename;
        this.mDownloadDir = builder.mDownloadDir;
        this.mOnlyWifi = builder.mOnlyWifi;
        this.currentUrl = builder.mUrl;
        this.info = builder.getInfo();
        this.mUrls.add(this.mUrl);
        PluginInfo pluginInfo = this.info;
        if (pluginInfo == null || Lists.isEmpty(pluginInfo.getBackupUrls())) {
            return;
        }
        this.mUrls.addAll(this.info.getBackupUrls());
    }

    public String getUrl() {
        if (Lists.isEmpty(this.mUrls)) {
            return this.mUrl;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(this.mUrls.get(this.currentRequestUrlIndex), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.currentRequestUrlIndex = (this.currentRequestUrlIndex + 1) % this.mUrls.size();
        this.currentUrl = str;
        return str;
    }

    public String getDownloadFilename() {
        return this.mDownloadFilename;
    }

    public String getDownloadDir() {
        return this.mDownloadDir;
    }

    public boolean isOnlyWifi() {
        return this.mOnlyWifi;
    }

    public String getCurrentUrl() {
        return this.currentUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) ZeusTransformUtils.preCheckCast(obj, DownloadRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = this.mUrl;
        if (str == null ? downloadRequest.mUrl != null : !str.equals(downloadRequest.mUrl)) {
            return false;
        }
        String str2 = this.mDownloadDir;
        String str3 = downloadRequest.mDownloadDir;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.mUrl;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mDownloadDir;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public PluginInfo getInfo() {
        return this.info;
    }

    public void setInfo(PluginInfo pluginInfo) {
        this.info = pluginInfo;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private PluginInfo info;
        private String mDownloadDir;
        private String mDownloadFilename;
        private boolean mOnlyWifi;
        private String mUrl;

        public Builder setUrl(String str) {
            this.mUrl = str;
            return this;
        }

        public Builder setDownloadFilename(String str) {
            this.mDownloadFilename = str;
            return this;
        }

        public Builder setDownloadDir(String str) {
            this.mDownloadDir = str;
            return this;
        }

        public Builder setOnlyWifi(boolean z) {
            this.mOnlyWifi = z;
            return this;
        }

        public PluginInfo getInfo() {
            return this.info;
        }

        public Builder setInfo(PluginInfo pluginInfo) {
            this.info = pluginInfo;
            return this;
        }

        public DownloadRequest create() {
            return new DownloadRequest(this);
        }
    }
}
