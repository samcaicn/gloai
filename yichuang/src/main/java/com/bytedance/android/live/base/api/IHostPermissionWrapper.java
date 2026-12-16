package com.bytedance.android.live.base.api;

import com.bytedance.android.live.base.IService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IHostPermissionWrapper extends IService {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IHostPermission";

    boolean alist();

    String getAndroidID();

    String getDevImei();

    String getDevOaid();

    String getMacAddress();

    LocationProviderWrapper getTTLocation();

    boolean isCanGetAndUseAndroidID();

    boolean isCanUseLocation();

    boolean isCanUsePhoneState();

    boolean isCanUseWifiState();

    boolean isCanUseWriteExternal();
}
