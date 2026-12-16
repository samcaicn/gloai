package com.bytedance.sdk.open.a;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends WebView {
    private boolean a;
    private WebViewClient b;
    private InterfaceC0094a c;

    /* renamed from: com.bytedance.sdk.open.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0094a {
    }

    private Map<String, String> getHeaders() {
        String ppeProd;
        HashMap hashMap = new HashMap();
        if (!DouYinSdkContext.inst().isBoe() || DouYinSdkContext.inst().getBoeProd() == null) {
            if (DouYinSdkContext.inst().isPpe() && DouYinSdkContext.inst().getPpeProd() != null) {
                hashMap.put("x-use_ppe", "1");
                ppeProd = DouYinSdkContext.inst().getPpeProd();
            }
            return hashMap;
        }
        hashMap.put("x-use_boe", "1");
        ppeProd = DouYinSdkContext.inst().getBoeProd();
        hashMap.put("x-tt-env", ppeProd);
        return hashMap;
    }

    public void a(WebViewClient webViewClient) {
        this.b = webViewClient;
    }

    public boolean a() {
        return this.a;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        loadUrl(str, getHeaders());
    }

    public void setListener(InterfaceC0094a interfaceC0094a) {
        this.c = (InterfaceC0094a) ZeusTransformUtils.wrapperContextForParams(interfaceC0094a, InterfaceC0094a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
