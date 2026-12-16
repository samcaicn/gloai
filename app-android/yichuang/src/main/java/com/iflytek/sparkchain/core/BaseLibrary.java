package com.iflytek.sparkchain.core;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.SimplePlayerHelper;
import com.ss.android.socialbase.downloader.setting.DownloadSettingValues;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class BaseLibrary {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum AuthType implements Const {
        DEVICE(0),
        APP(1);

        private final int value;

        AuthType(int i) {
            this.value = i;
        }

        public static AuthType valueOf(int i) {
            if (i == 0) {
                return DEVICE;
            }
            if (i == 1) {
                return APP;
            }
            throw new IllegalArgumentException("type not supported");
        }

        @Override // com.iflytek.sparkchain.core.Const
        public int getValue() {
            return this.value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class BaseParams {
        public String ability;
        public String apiKey;
        public String apiSecret;
        public String appId;
        public String cfgFile;
        public String licenseFile;
        public String workDir;
        public int authType = AuthType.DEVICE.getValue();
        public boolean logOpen = false;
        public boolean iLogOpen = true;
        public int iLogMaxCount = 20;
        public int iLogMaxSize = DownloadExpSwitchCode.BUGFIX_ONLY_WIFI;
        public boolean recordOpen = false;
        public String customDeviceId = "";
        public String batchID = "";
        public String resDir = "";
        public int authInterval = DownloadSettingValues.DEFAULT_304_MAX_AGE;
        public int apiType = 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Params extends BaseParams {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
        public static class Builder extends BaseParams {
            public Builder ability(String str) {
                this.ability = str;
                return this;
            }

            public Builder apiKey(String str) {
                this.apiKey = str;
                return this;
            }

            public Builder apiSecret(String str) {
                this.apiSecret = str;
                return this;
            }

            public Builder apiType(int i) {
                this.apiType = i;
                return this;
            }

            public Builder appId(String str) {
                this.appId = str;
                return this;
            }

            public Builder authInterval(int i) {
                this.authInterval = i;
                return this;
            }

            public Builder authType(AuthType authType) {
                this.authType = authType.getValue();
                return this;
            }

            public Builder batchID(String str) {
                this.batchID = str;
                return this;
            }

            public Params build() {
                return new Params(this);
            }

            public Builder cfgFile(String str) {
                this.cfgFile = str;
                return this;
            }

            public Builder customDeviceId(String str) {
                this.customDeviceId = str;
                return this;
            }

            public Builder iLogMaxCount(int i) {
                this.iLogMaxCount = i;
                return this;
            }

            public Builder iLogMaxSize(int i) {
                this.iLogMaxSize = i;
                return this;
            }

            public Builder iLogOpen(boolean z) {
                this.iLogOpen = z;
                return this;
            }

            public Builder licenseFile(String str) {
                this.licenseFile = str;
                return this;
            }

            @Deprecated
            public Builder logOpen(boolean z) {
                this.logOpen = z;
                return this;
            }

            public Builder recordOpen(boolean z) {
                this.recordOpen = z;
                return this;
            }

            public Builder resDir(String str) {
                this.resDir = str;
                return this;
            }

            public Builder workDir(String str) {
                this.workDir = str;
                return this;
            }
        }

        private Params(Builder builder) {
            this.appId = builder.appId;
            this.apiKey = builder.apiKey;
            this.apiSecret = builder.apiSecret;
            this.authType = builder.authType;
            this.licenseFile = builder.licenseFile;
            this.workDir = builder.workDir;
            this.logOpen = builder.logOpen;
            this.iLogOpen = builder.iLogOpen;
            this.iLogMaxCount = builder.iLogMaxCount;
            this.iLogMaxSize = builder.iLogMaxSize;
            this.customDeviceId = builder.customDeviceId;
            this.batchID = builder.batchID;
            this.resDir = builder.resDir;
            this.cfgFile = builder.cfgFile;
            this.authInterval = builder.authInterval;
            this.recordOpen = builder.recordOpen;
            this.ability = builder.ability;
            this.apiType = builder.apiType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getAbility() {
            return this.ability;
        }

        public String getApiKey() {
            return this.apiKey;
        }

        public String getApiSecret() {
            return this.apiSecret;
        }

        public int getApiType() {
            return this.apiType;
        }

        public String getAppId() {
            return this.appId;
        }

        public int getAuthInterval() {
            return this.authInterval;
        }

        public int getAuthType() {
            return this.authType;
        }

        public String getBatchID() {
            return this.batchID;
        }

        public String getCfgFile() {
            return this.cfgFile;
        }

        public String getCustomDeviceId() {
            return this.customDeviceId;
        }

        public String getLicenseFile() {
            return this.licenseFile;
        }

        public String getResDir() {
            return this.resDir;
        }

        public String getWorkDir() {
            return this.workDir;
        }

        public int getiLogMaxCount() {
            return this.iLogMaxCount;
        }

        public long getiLogMaxSize() {
            return this.iLogMaxSize;
        }

        public boolean isLogOpen() {
            return this.logOpen;
        }

        public boolean isRecordOpen() {
            return this.recordOpen;
        }

        public boolean isiLogOpen() {
            return this.iLogOpen;
        }
    }

    public Context getContext() {
        return Auth.c().a();
    }

    public String getDeviceId() {
        return Auth.c().b();
    }

    public void init(Activity activity, Params params) {
        init(activity.getBaseContext(), params);
    }

    public void init(Context context, Params params) {
        Auth.c().a(context);
        if (Build.VERSION.SDK_INT >= 29) {
            Auth.c().b(context, params);
        } else {
            Auth.c().a(context, params);
        }
    }

    @Deprecated
    public void initEntry(Activity activity, Params params) {
        Auth.c().a(activity);
        Auth.c().a(activity.getApplicationContext(), params);
    }

    @Deprecated
    public void initEntry(Context context, Params params) {
        init(context, params);
    }

    public abstract void registerListener(AiResponseListener aiResponseListener);

    public void unInit() {
        RecorderHelper.getInst().stop();
        PcmPlayerHelper.getInst().release();
        SimplePlayerHelper.getInst().release();
        Auth.c().a((Context) null);
        Auth.c().release();
    }
}
