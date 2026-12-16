package com.bytedance.android.monitorV2.webview;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.standard.ContainerStandardAction;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: IWebViewMonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface c extends ContainerStandardAction, com.bytedance.android.monitorV2.webview.a.a, com.bytedance.android.monitorV2.webview.a.b, com.bytedance.android.monitorV2.webview.a.d, com.bytedance.android.monitorV2.webview.a.e {
    void a(WebView webView);

    /* compiled from: IWebViewMonitorHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        String[] a;
        String[] b;
        b c;
        String g;
        com.bytedance.android.monitorV2.webview.a.c h;
        String d = "";

        @Deprecated
        boolean e = true;
        String f = "";
        JSONObject i = new JSONObject();
        String j = "";
        String k = "";

        a() {
        }

        public String toString() {
            return "Config{mWebViewClasses=" + Arrays.toString(this.a) + ", mWebViewObjKeys=" + Arrays.toString(this.b) + ", mBid='" + this.f + "', virtualAid='" + this.g + "'}";
        }
    }
}
