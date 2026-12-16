package WV;

import android.app.Activity;
import android.graphics.Picture;
import android.util.Log;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.JsDialogHelper;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.k00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1323k00 extends AbstractC1284jP {
    public static final Pattern r = Pattern.compile("^file:/*android_(asset|res).*");
    public WebChromeClient k;
    public WebView.FindListener l;
    public WebView.PictureListener m;
    public boolean n;
    public DownloadListener o;
    public com.android.webview.chromium.O p;
    public WeakHashMap q;

    @Override // WV.AbstractC1073g7
    public final void a(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onLoadResource", null);
        try {
            this.h.onLoadResource(this.e, str);
            AbstractC1009f8.a(6);
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1073g7
    public final void b(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onPageFinished", null);
        try {
            this.h.onPageFinished(this.e, str);
            AbstractC1009f8.a(5);
            if (this.m != null) {
                PostTask.b(7, new Runnable() { // from class: WV.ZZ
                    @Override // java.lang.Runnable
                    public final void run() {
                        Picture picture;
                        C1323k00 c1323k00 = C1323k00.this;
                        WebView.PictureListener pictureListener = c1323k00.m;
                        if (pictureListener != null) {
                            if (c1323k00.n) {
                                picture = null;
                            } else {
                                picture = new Picture();
                            }
                            pictureListener.onNewPicture(c1323k00.e, picture);
                        }
                    }
                }, 100L);
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1073g7
    public final void c(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onPageStarted", null);
        try {
            WebViewClient webViewClient = this.h;
            WebView webView = this.e;
            webViewClient.onPageStarted(webView, str, webView.getFavicon());
            AbstractC1009f8.a(4);
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1073g7
    public final void d(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICallback.WebViewClient.onProgressChanged", null);
        try {
            AbstractC1009f8.a(15);
            WebChromeClient webChromeClient = this.k;
            if (webChromeClient != null) {
                webChromeClient.onProgressChanged(this.e, i);
            }
            if (i2 != null) {
                i2.close();
            }
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1073g7
    public final void g(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedTitle", null);
        try {
            AbstractC1009f8.a(23);
            WebChromeClient webChromeClient = this.k;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTitle(this.e, str);
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1073g7
    public final void h(J9 j9, C1008f7 c1008f7) {
        String str;
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.showFileChooser", null);
        try {
            WebChromeClient webChromeClient = this.k;
            if (webChromeClient == null) {
                j9.a(null);
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            if (webChromeClient.onShowFileChooser(this.e, new C0806c00(this, j9), new C1000f00(c1008f7))) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            if (this.g.getApplicationInfo().targetSdkVersion >= 21) {
                j9.a(null);
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            C0871d00 c0871d00 = new C0871d00(j9);
            WebChromeClient webChromeClient2 = this.k;
            String str2 = c1008f7.c;
            if (c1008f7.f) {
                str = "*";
            } else {
                str = "";
            }
            webChromeClient2.openFileChooser(c0871d00, str2, str);
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final boolean j(JsPromptResult jsPromptResult, int i, String str, String str2, String str3) {
        Activity a = AbstractC0721ah.a(this.g);
        if (a == null) {
            Log.w("cr_WebViewCallback", "Unable to create JsDialog without an Activity");
            return false;
        }
        try {
            new JsDialogHelper(jsPromptResult, i, str, str2, str3).showDialog(a);
            AbstractC0191Hj.a(7);
            return true;
        } catch (WindowManager.BadTokenException unused) {
            Log.w("cr_WebViewCallback", "Unable to create JsDialog. Has this WebView outlived the Activity it was created with?");
            return false;
        }
    }
}
