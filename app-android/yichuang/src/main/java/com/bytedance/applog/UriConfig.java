package com.bytedance.applog;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.util.UriConstants;
import com.bytedance.bdinstall.ak;
import com.bytedance.bdinstall.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UriConfig {
    public static final String PATH_AB = "/service/2/abtest_config/";
    public static final String PATH_CONFIG = "/service/2/log_settings/";
    public static final String PATH_SEND = "/service/2/app_log/";
    private final Map<String, String> mCommonHttpHeaders;
    private final r mInstallEnv;
    private final String mMonitorUri;
    private final String[] mRealUris;
    private final String[] mSendUris;
    private final String mSettingUri;

    private UriConfig(Builder builder) {
        this.mInstallEnv = builder.mInstallEnv;
        this.mSendUris = builder.mSendUris;
        this.mRealUris = builder.mRealUris;
        this.mSettingUri = builder.mSettingUri;
        this.mMonitorUri = builder.mMonitorUri;
        this.mCommonHttpHeaders = builder.mCommonHttpHeaders;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private Map<String, String> mCommonHttpHeaders = null;
        private r mInstallEnv;
        private String mMonitorUri;
        private String[] mRealUris;
        private String[] mSendUris;
        private String mSettingUri;

        public Builder setInstallEnv(r rVar) {
            this.mInstallEnv = rVar;
            return this;
        }

        public Builder setSendUris(String[] strArr) {
            this.mSendUris = strArr;
            return this;
        }

        public Builder setRealUris(String[] strArr) {
            this.mRealUris = strArr;
            return this;
        }

        public Builder setSettingUri(String str) {
            this.mSettingUri = str;
            return this;
        }

        public Builder setMonitor(String str) {
            this.mMonitorUri = str;
            return this;
        }

        public Builder setCommonHttpHeaders(Map<String, String> map) {
            this.mCommonHttpHeaders = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public UriConfig build() {
            return new UriConfig(this);
        }
    }

    public r getInstallEnv() {
        return this.mInstallEnv;
    }

    public String[] getSendUris() {
        return this.mSendUris;
    }

    public String[] getRealUris() {
        return this.mRealUris;
    }

    public String getSettingUri() {
        return this.mSettingUri;
    }

    public String getMonitorUri() {
        return this.mMonitorUri;
    }

    public Map<String, String> getCommonHttpHeaders() {
        return this.mCommonHttpHeaders;
    }

    public static UriConfig createUriConfig(int i) {
        return UriConstants.createUriConfig(i);
    }

    public static UriConfig createByDomain(String str, String[] strArr) {
        return createByDomain(str, strArr, false, false);
    }

    public static UriConfig createByDomain(String str, String[] strArr, boolean z, boolean z2) {
        return createByDomain(str, strArr, false, z2, null);
    }

    public static UriConfig createByDomain(String str, String[] strArr, boolean z, boolean z2, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Builder builder = new Builder();
        builder.setInstallEnv(new r(ak.a(str), z, z2));
        if (strArr == null || strArr.length == 0) {
            builder.setSendUris(new String[]{str + PATH_SEND});
        } else {
            int length = strArr.length + 1;
            String[] strArr2 = new String[length];
            strArr2[0] = str + PATH_SEND;
            for (int i = 1; i < length; i++) {
                strArr2[i] = strArr[i - 1] + PATH_SEND;
            }
            builder.setSendUris(strArr2);
        }
        builder.setSettingUri(str + PATH_CONFIG);
        builder.setCommonHttpHeaders(map2);
        return builder.build();
    }
}
