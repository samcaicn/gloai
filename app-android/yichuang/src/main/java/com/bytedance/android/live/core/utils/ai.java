package com.bytedance.android.live.core.utils;

import android.os.Build;
import android.webkit.WebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LoadUrlUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ai {

    /* renamed from: a, reason: collision with root package name */
    static final a f3604a;

    /* compiled from: LoadUrlUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a {
        private a() {
        }

        public void a(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: LoadUrlUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.android.live.core.utils.ai.a
        public void a(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            boolean z = false;
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    z = true;
                } catch (Throwable th) {
                    ZeusTransformUtils.instanceOf(th, IllegalStateException.class);
                }
            }
            if (z) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f3604a = new b();
        } else {
            f3604a = new a();
        }
    }

    public static void a(WebView webView, String str) {
        f3604a.a(webView, str);
    }
}
