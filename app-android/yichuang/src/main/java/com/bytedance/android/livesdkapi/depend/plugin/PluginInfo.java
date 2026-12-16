package com.bytedance.android.livesdkapi.depend.plugin;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PluginInfo {
    private List<String> backupUrls;
    private String downloadFilenamePrefix;
    private boolean isPreload;
    private String md5;
    private int order;
    private String packageName;
    private int patchBaseVersion;
    private String patchMd5;
    private String patchUrl;
    private int priority;
    private String url;
    private int versionCode;
    private boolean wifiOnly;

    private PluginInfo(Builder builder) {
        this.isPreload = false;
        this.packageName = builder.getPackageName();
        this.versionCode = builder.getVersionCode();
        this.url = builder.getUrl();
        this.backupUrls = builder.getBackupUrls();
        this.md5 = builder.getMd5();
        this.wifiOnly = builder.isWifiOnly();
        this.order = builder.getOrder();
        this.priority = builder.getPriority();
        this.downloadFilenamePrefix = builder.getDownloadFilenamePrefix();
        this.isPreload = builder.isPreload;
        this.patchUrl = builder.patchUrl;
        this.patchMd5 = builder.patchMd5;
        this.patchBaseVersion = builder.patchBaseVersion;
    }

    public boolean isWifiOnly() {
        return this.wifiOnly;
    }

    public void setWifiOnly(boolean z) {
        this.wifiOnly = z;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(int i) {
        this.versionCode = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public List<String> getBackupUrls() {
        return this.backupUrls;
    }

    public void setBackupUrls(List<String> list) {
        this.backupUrls = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public String getDownloadFilenamePrefix() {
        return this.downloadFilenamePrefix;
    }

    public void setDownloadFilenamePrefix(String str) {
        this.downloadFilenamePrefix = str;
    }

    public boolean isPreload() {
        return this.isPreload;
    }

    public String getPatchUrl() {
        return this.patchUrl;
    }

    public void setPatchUrl(String str) {
        this.patchUrl = str;
    }

    public String getPatchMd5() {
        return this.patchMd5;
    }

    public void setPatchMd5(String str) {
        this.patchMd5 = str;
    }

    public int getPatchBaseVersion() {
        return this.patchBaseVersion;
    }

    public void setPatchBaseVersion(int i) {
        this.patchBaseVersion = i;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private List<String> backupUrls;
        private String downloadFilenamePrefix;
        private boolean isPreload = false;
        private String md5;
        private int order;
        private String packageName;
        private int patchBaseVersion;
        private String patchMd5;
        private String patchUrl;
        private int priority;
        private String url;
        private int versionCode;
        private boolean wifiOnly;

        public String getPackageName() {
            return this.packageName;
        }

        public Builder setPackageName(String str) {
            this.packageName = str;
            return this;
        }

        public int getVersionCode() {
            return this.versionCode;
        }

        public Builder setVersionCode(int i) {
            this.versionCode = i;
            return this;
        }

        public String getUrl() {
            return this.url;
        }

        public Builder setUrl(String str) {
            this.url = str;
            return this;
        }

        public List<String> getBackupUrls() {
            return this.backupUrls;
        }

        public Builder setBackupUrls(List<String> list) {
            this.backupUrls = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public String getMd5() {
            return this.md5;
        }

        public Builder setMd5(String str) {
            this.md5 = str;
            return this;
        }

        public boolean isWifiOnly() {
            return this.wifiOnly;
        }

        public Builder setWifiOnly(boolean z) {
            this.wifiOnly = z;
            return this;
        }

        public int getOrder() {
            return this.order;
        }

        public Builder setOrder(int i) {
            this.order = i;
            return this;
        }

        public PluginInfo create() {
            return new PluginInfo(this);
        }

        public int getPriority() {
            return this.priority;
        }

        public Builder setPriority(int i) {
            this.priority = i;
            return this;
        }

        public String getDownloadFilenamePrefix() {
            return this.downloadFilenamePrefix;
        }

        public Builder setDownloadFilenamePrefix(String str) {
            this.downloadFilenamePrefix = str;
            return this;
        }

        public boolean isPreload() {
            return this.isPreload;
        }

        public Builder setPreload(boolean z) {
            this.isPreload = z;
            return this;
        }

        public String getPatchUrl() {
            return this.patchUrl;
        }

        public Builder setPatchUrl(String str) {
            this.patchUrl = str;
            return this;
        }

        public String getPatchMd5() {
            return this.patchMd5;
        }

        public Builder setPatchMd5(String str) {
            this.patchMd5 = str;
            return this;
        }

        public int getPatchBaseVersion() {
            return this.patchBaseVersion;
        }

        public Builder setPatchBaseVersion(int i) {
            this.patchBaseVersion = i;
            return this;
        }
    }
}
