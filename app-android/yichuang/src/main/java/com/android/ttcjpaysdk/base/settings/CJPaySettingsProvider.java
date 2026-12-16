package com.android.ttcjpaysdk.base.settings;

import com.android.ttcjpaysdk.base.service.ICJPaySettingService;
import com.android.ttcjpaysdk.base.service.bean.ReuseHostDomain;
import com.android.ttcjpaysdk.base.service.bean.WebViewCommonConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPaySettingsProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/base/settings/CJPaySettingsProvider;", "Lcom/android/ttcjpaysdk/base/service/ICJPaySettingService;", "()V", "getHostDomain", "Lcom/android/ttcjpaysdk/base/service/bean/ReuseHostDomain;", "key", "", "getPackageName", "getWebViewCommonConfig", "Lcom/android/ttcjpaysdk/base/service/bean/WebViewCommonConfig;", "base-settings_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPaySettingsProvider implements ICJPaySettingService {
    @Override // com.android.ttcjpaysdk.base.service.ICJPayService
    public String getPackageName() {
        return "com.android.ttcjpaysdk.base.settings";
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPaySettingService
    public ReuseHostDomain getHostDomain(String key) {
        l.d(key, "key");
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        ReuseHostDomain hostDomainInfo = cJPaySettingsManager.getHostDomainInfo();
        l.b(hostDomainInfo, "CJPaySettingsManager.getInstance().hostDomainInfo");
        return hostDomainInfo;
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPaySettingService
    public WebViewCommonConfig getWebViewCommonConfig() {
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        WebViewCommonConfig webViewCommonConfig = cJPaySettingsManager.getWebViewCommonConfig();
        l.b(webViewCommonConfig, "CJPaySettingsManager.get…nce().webViewCommonConfig");
        return webViewCommonConfig;
    }
}
