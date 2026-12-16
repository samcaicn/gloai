package com.android.ttcjpaysdk.base.service;

import com.android.ttcjpaysdk.base.service.bean.ReuseHostDomain;
import com.android.ttcjpaysdk.base.service.bean.WebViewCommonConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPaySettingService extends ICJPayService {
    ReuseHostDomain getHostDomain(String str);

    WebViewCommonConfig getWebViewCommonConfig();
}
