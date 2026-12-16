package com.bytedance.applog.util;

import com.bytedance.applog.UriConfig;
import com.bytedance.bdinstall.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UriConstants {
    private static final UriConfig BASE_CHINA = new UriConfig.Builder().setInstallEnv(r.c).setSendUris(new String[]{"https://log.zijieapi.com/service/2/app_log/", "https://applog.zijieapi.com/service/2/app_log/"}).setRealUris(new String[]{"https://rtlog.zijieapi.com/service/2/app_log/"}).setSettingUri("https://log.zijieapi.com/service/2/log_settings/").build();
    public static final int DEFAULT = 0;
    public static final int REGION_DEFAULT = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface UriRegion {
    }

    public static final UriConfig createUriConfig(int i) {
        return BASE_CHINA;
    }
}
