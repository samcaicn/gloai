package com.android.ttcjpaysdk.base.h5;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayWebViewUtils {
    private CJPayWebViewUtils() {
        if (CJPayHostInfo.applicationContext != null) {
            CookieSyncManager.createInstance(CJPayHostInfo.applicationContext);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class SingleTonHolder {
        private static CJPayWebViewUtils INSTANCE = new CJPayWebViewUtils();

        private SingleTonHolder() {
        }
    }

    public static CJPayWebViewUtils getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void setUserAgent(WebSettings webSettings, String str) {
        webSettings.setUserAgentString(str);
    }

    public static Map<String, String> getHeaderParams(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("TTCJ-Pay-Channel", "1.2");
        hashMap.put("TTCJ-Pay-DeviceInfo", "app_name=" + CJPayBasicUtils.getAppName(context2) + ";app_version=" + CJPayBasicUtils.getAppVersionName(context2) + ";sdk_version=" + Build.VERSION.SDK + ";os=android;os_version=" + Build.VERSION.RELEASE + ";device=" + Build.MODEL);
        String str2 = CJPayHostInfo.boeEnv;
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("X-TT-ENV", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("Referer", str);
        }
        return hashMap;
    }
}
