package com.bytedance.sdk.open.aweme.core;

import android.util.SparseArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenHostInfoService extends IOpenService {
    SparseArray<String> extraInfo();

    String getAppId();

    String getAppName();

    String getChannel();

    String getDeviceId();

    String getInstallId();

    String getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();
}
