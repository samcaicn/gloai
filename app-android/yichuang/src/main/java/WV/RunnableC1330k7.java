package WV;

import android.webkit.JsPromptResult;
import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.k7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1330k7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContentsClientBridge b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ RunnableC1330k7(AwContentsClientBridge awContentsClientBridge, int i, String str, String str2, int i2) {
        this.a = i2;
        this.b = awContentsClientBridge;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TraceEvent i;
        int i2 = this.a;
        String str = this.d;
        String str2 = this.e;
        switch (i2) {
            case 0:
                AwContentsClientBridge awContentsClientBridge = this.b;
                C1191hy c1191hy = new C1191hy(awContentsClientBridge, this.c);
                C1323k00 c1323k00 = (C1323k00) awContentsClientBridge.a;
                c1323k00.getClass();
                TraceEvent i3 = TraceEvent.i("WebView.APICallback.WebViewClient.handleJsBeforeUnload", null);
                try {
                    AbstractC1009f8.a(30);
                    if (c1323k00.k != null) {
                        JsPromptResult jsPromptResult = new C1195i00(c1191hy, 0).c;
                        if (!c1323k00.k.onJsBeforeUnload(c1323k00.e, str, str2, jsPromptResult) && !c1323k00.j(jsPromptResult, 4, null, str2, str)) {
                            c1191hy.a();
                        }
                    } else {
                        c1191hy.a();
                    }
                    if (i3 != null) {
                        i3.close();
                        return;
                    }
                    return;
                } finally {
                    if (i3 != null) {
                        try {
                            i3.close();
                        } catch (Throwable unused) {
                        }
                    }
                }
            case 1:
                AwContentsClientBridge awContentsClientBridge2 = this.b;
                C1191hy c1191hy2 = new C1191hy(awContentsClientBridge2, this.c);
                C1323k00 c1323k002 = (C1323k00) awContentsClientBridge2.a;
                c1323k002.getClass();
                i = TraceEvent.i("WebView.APICallback.WebViewClient.handleJsAlert", null);
                try {
                    AbstractC1009f8.a(29);
                    if (c1323k002.k != null) {
                        JsPromptResult jsPromptResult2 = new C1195i00(c1191hy2, 0).c;
                        if (!c1323k002.k.onJsAlert(c1323k002.e, str, str2, jsPromptResult2) && !c1323k002.j(jsPromptResult2, 1, null, str2, str)) {
                            c1191hy2.a();
                        }
                    } else {
                        c1191hy2.a();
                    }
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } finally {
                    if (i != null) {
                        try {
                            i.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            default:
                AwContentsClientBridge awContentsClientBridge3 = this.b;
                C1191hy c1191hy3 = new C1191hy(awContentsClientBridge3, this.c);
                C1323k00 c1323k003 = (C1323k00) awContentsClientBridge3.a;
                c1323k003.getClass();
                i = TraceEvent.i("WebView.APICallback.WebViewClient.handleJsConfirm", null);
                try {
                    AbstractC1009f8.a(31);
                    if (c1323k003.k != null) {
                        JsPromptResult jsPromptResult3 = new C1195i00(c1191hy3, 0).c;
                        if (!c1323k003.k.onJsConfirm(c1323k003.e, str, str2, jsPromptResult3) && !c1323k003.j(jsPromptResult3, 2, null, str2, str)) {
                            c1191hy3.a();
                        }
                    } else {
                        c1191hy3.a();
                    }
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } finally {
                    if (i != null) {
                        try {
                            i.close();
                        } catch (Throwable unused3) {
                        }
                    }
                }
        }
    }
}
