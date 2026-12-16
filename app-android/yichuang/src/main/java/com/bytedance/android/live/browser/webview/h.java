package com.bytedance.android.live.browser.webview;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: WebViewConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements d {
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.live.browser.webview.d
    public int a() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.f.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 1 || intValue == 0 || intValue == 2) {
            return intValue;
        }
        return 2;
    }

    public void a(WebView webView) {
        if (webView != null) {
            String a2 = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), webView);
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            webView.getSettings().setUserAgentString(a2);
        }
    }

    private String a(Context context, WebView webView) {
        String a2 = com.bytedance.android.live.browser.webview.util.c.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), webView);
        if (a2 == null) {
            a2 = "";
        }
        if (TextUtils.isEmpty(a2)) {
            return a2;
        }
        String str = a2 + " " + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appName() + "_" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getVersionCode() + " AppVersion/" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getVersionCode() + " JsSdk/2.0 NetType/" + NetworkUtils.getNetworkAccessType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).toUpperCase() + " Channel/" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getChannel() + " ByteLocale/" + Locale.CHINA.toString() + " Webcast_ByteLocale/" + Locale.CHINA.getLanguage() + " Region/" + Locale.CHINA.getCountry() + " App/" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appName() + " webcast_AppId/" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId() + " WebcastSDK/2114 WebcastEnv/SaaS.2114";
        String ecHostAppId = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).ecHostAppId();
        if (!StringUtils.isEmpty(ecHostAppId)) {
            str = str + " ecom_host_appid/" + ecHostAppId;
        }
        Map fEParamExtra = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getFEParamExtra();
        if (fEParamExtra != null) {
            Iterator it = fEParamExtra.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                String str3 = (String) ZeusTransformUtils.preCheckCast(fEParamExtra.get(str2), String.class, "com.byted.broadcast.lite");
                if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(str3)) {
                    str = str + " " + str2 + "/" + str3;
                }
            }
        }
        String str4 = str;
        if (!com.bytedance.android.uicomponent.a.a.a()) {
            return str4;
        }
        return str4 + " AppTheme/light";
    }
}
