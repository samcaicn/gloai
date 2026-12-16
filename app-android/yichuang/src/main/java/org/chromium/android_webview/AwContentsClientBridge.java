package org.chromium.android_webview;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1009f8;
import WV.AbstractC1073g7;
import WV.AbstractC2163x9;
import WV.AbstractC2269yp;
import WV.C0134Fe;
import WV.C0160Ge;
import WV.C0943e7;
import WV.C1130h00;
import WV.C1138h7;
import WV.C1299je;
import WV.C1323k00;
import WV.C1522n7;
import WV.C1650p7;
import WV.C1714q7;
import WV.C1969u7;
import WV.C2033v7;
import WV.C2097w7;
import WV.HQ;
import WV.HandlerC1777r7;
import WV.RunnableC1203i7;
import WV.RunnableC1330k7;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Build;
import android.util.Log;
import android.webkit.JsPromptResult;
import java.util.HashMap;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.TraceEvent;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwContentsClientBridge {
    public final AbstractC1073g7 a;
    public final C1299je b;
    public long c;
    public final C0160Ge d;

    public AwContentsClientBridge(C1299je c1299je, AbstractC1073g7 abstractC1073g7, C0160Ge c0160Ge) {
        this.b = c1299je;
        this.a = abstractC1073g7;
        this.d = c0160Ge;
    }

    public final ResolveInfo a(Intent intent) {
        ResolveInfo resolveInfo;
        List<ResolveInfo> queryIntentActivities = this.b.getPackageManager().queryIntentActivities(intent, 64);
        int size = queryIntentActivities.size();
        if (size == 1) {
            resolveInfo = queryIntentActivities.get(0);
        } else {
            if (size > 1) {
                ResolveInfo resolveInfo2 = queryIntentActivities.get(0);
                ResolveInfo resolveInfo3 = queryIntentActivities.get(1);
                if (resolveInfo2.priority > resolveInfo3.priority || resolveInfo2.preferredOrder > resolveInfo3.preferredOrder || resolveInfo2.isDefault != resolveInfo3.isDefault) {
                    resolveInfo = queryIntentActivities.get(0);
                }
            }
            resolveInfo = null;
        }
        if (resolveInfo == null || resolveInfo.filter.hasCategory("android.intent.category.APP_BROWSER") || (resolveInfo.filter.hasDataScheme("http") && resolveInfo.filter.hasDataScheme("https") && resolveInfo.filter.countDataAuthorities() == 0)) {
            return null;
        }
        return resolveInfo;
    }

    public final boolean allowCertificateError(int i, byte[] bArr, String str, int i2) {
        SslError sslError;
        SslCertificate a = HQ.a(bArr);
        if (a == null) {
            return false;
        }
        if (i != -217) {
            switch (i) {
                case -202:
                    break;
                case -201:
                    sslError = new SslError(4, a, str);
                    break;
                case -200:
                    sslError = new SslError(2, a, str);
                    break;
                default:
                    sslError = new SslError(5, a, str);
                    break;
            }
            AbstractC2163x9.a(new RunnableC1203i7(0, this, new C1138h7(this, i2, 1), sslError));
            return true;
        }
        sslError = new SslError(3, a, str);
        AbstractC2163x9.a(new RunnableC1203i7(0, this, new C1138h7(this, i2, 1), sslError));
        return true;
    }

    public final void handleJsAlert(String str, String str2, int i) {
        AbstractC2163x9.a(new RunnableC1330k7(this, i, str, str2, 1));
    }

    public final void handleJsBeforeUnload(String str, String str2, int i) {
        AbstractC2163x9.a(new RunnableC1330k7(this, i, str, str2, 0));
    }

    public final void handleJsConfirm(String str, String str2, int i) {
        AbstractC2163x9.a(new RunnableC1330k7(this, i, str, str2, 2));
    }

    public final void handleJsPrompt(final String str, final String str2, final String str3, final int i) {
        AbstractC2163x9.a(new Runnable() { // from class: WV.j7
            @Override // java.lang.Runnable
            public final void run() {
                String str4 = str;
                String str5 = str2;
                String str6 = str3;
                AwContentsClientBridge awContentsClientBridge = AwContentsClientBridge.this;
                C1191hy c1191hy = new C1191hy(awContentsClientBridge, i);
                C1323k00 c1323k00 = (C1323k00) awContentsClientBridge.a;
                c1323k00.getClass();
                TraceEvent i2 = TraceEvent.i("WebView.APICallback.WebViewClient.handleJsPrompt", null);
                try {
                    AbstractC1009f8.a(32);
                    if (c1323k00.k != null) {
                        JsPromptResult jsPromptResult = new C1195i00(c1191hy).c;
                        if (!c1323k00.k.onJsPrompt(c1323k00.e, str4, str5, str6, jsPromptResult) && !c1323k00.j(jsPromptResult, 3, str6, str5, str4)) {
                            c1191hy.a();
                        }
                    } else {
                        c1191hy.a();
                    }
                    if (i2 != null) {
                        i2.close();
                    }
                } finally {
                }
            }
        });
    }

    public final void newDownload(String str, String str2, String str3, String str4, long j) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.ON_DOWNLOAD_START", null);
        try {
            C2097w7 c2097w7 = this.a.a;
            c2097w7.getClass();
            C1650p7 c1650p7 = new C1650p7(str, str2, str3, str4, j);
            HandlerC1777r7 handlerC1777r7 = c2097w7.d;
            handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(3, c1650p7));
            AbstractC1009f8.a(3);
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }

    public final void newLoginRequest(String str, String str2, String str3) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.ON_RECEIVED_LOGIN_REQUEST", null);
        try {
            C2097w7 c2097w7 = this.a.a;
            c2097w7.getClass();
            C1714q7 c1714q7 = new C1714q7(str, str2, str3);
            HandlerC1777r7 handlerC1777r7 = c2097w7.d;
            handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(4, c1714q7));
            AbstractC1009f8.a(0);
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedError(java.lang.String r9, boolean r10, boolean r11, boolean r12, java.lang.String r13, java.lang.String[] r14, java.lang.String[] r15, int r16, java.lang.String r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwContentsClientBridge.onReceivedError(java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String[], java.lang.String[], int, java.lang.String, boolean, boolean):void");
    }

    public final void onReceivedHttpError(String str, boolean z, boolean z2, String str2, String[] strArr, String[] strArr2, String str3, String str4, int i, String str5, String[] strArr3, String[] strArr4) {
        C0943e7 c0943e7 = new C0943e7(str, z, z2, str2, strArr, strArr2);
        HashMap hashMap = new HashMap(strArr3.length);
        for (int i2 = 0; i2 < strArr3.length; i2++) {
            if (!hashMap.containsKey(strArr3[i2])) {
                hashMap.put(strArr3[i2], strArr4[i2]);
            } else if (!strArr4[i2].isEmpty()) {
                String str6 = (String) hashMap.get(strArr3[i2]);
                if (!str6.isEmpty()) {
                    str6 = str6.concat(", ");
                }
                hashMap.put(strArr3[i2], str6 + strArr4[i2]);
            }
        }
        WebResourceResponseInfo webResourceResponseInfo = new WebResourceResponseInfo(str3, str4, null, i, str5, hashMap);
        C2097w7 c2097w7 = this.a.a;
        c2097w7.getClass();
        C1969u7 c1969u7 = new C1969u7(c0943e7, webResourceResponseInfo);
        HandlerC1777r7 handlerC1777r7 = c2097w7.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(8, c1969u7));
    }

    public final void onSafeBrowsingHit(String str, boolean z, boolean z2, String str2, String[] strArr, String[] strArr2, int i, int i2) {
        C0943e7 c0943e7 = new C0943e7(str, z, z2, str2, strArr, strArr2);
        C1138h7 c1138h7 = new C1138h7(this, i2, 0);
        int i3 = 2;
        if (i != 2) {
            i3 = 3;
            if (i != 3) {
                if (i != 4) {
                    if (i != 22 || AbstractC0721ah.a.getApplicationInfo().targetSdkVersion < 29) {
                        i3 = 0;
                    } else {
                        i3 = 4;
                    }
                }
            } else {
                i3 = 1;
            }
        }
        C2097w7 c2097w7 = this.a.a;
        c2097w7.getClass();
        C2033v7 c2033v7 = new C2033v7(c0943e7, i3, c1138h7);
        HandlerC1777r7 handlerC1777r7 = c2097w7.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(15, c2033v7));
    }

    public final void selectClientCertificate(int i, String[] strArr, byte[][] bArr, String str, int i2) {
        X500Principal[] x500PrincipalArr;
        C0160Ge c0160Ge = this.d;
        C0134Fe c0134Fe = (C0134Fe) c0160Ge.a.get(C0160Ge.a(i2, str));
        if (c0160Ge.b.contains(C0160Ge.a(i2, str))) {
            N.VIJOOO(0, i, this.c, this, null, null);
            return;
        }
        if (c0134Fe != null) {
            N.VIJOOO(0, i, this.c, this, c0134Fe.b, c0134Fe.a);
            return;
        }
        if (bArr.length > 0) {
            x500PrincipalArr = new X500Principal[bArr.length];
            for (int i3 = 0; i3 < bArr.length; i3++) {
                try {
                    x500PrincipalArr[i3] = new X500Principal(bArr[i3]);
                } catch (IllegalArgumentException e) {
                    Log.w("cr_AwContentsCB", "Exception while decoding issuers list: ".concat(String.valueOf(e)));
                    N.VIJOOO(0, i, this.c, this, null, null);
                    return;
                }
            }
        } else {
            x500PrincipalArr = null;
        }
        TraceEvent i4 = TraceEvent.i("WebView.APICallback.ON_RECEIVED_CLIENT_CERT_REQUEST", null);
        try {
            C1522n7 c1522n7 = new C1522n7(this, i, str, i2);
            C1323k00 c1323k00 = (C1323k00) this.a;
            c1323k00.getClass();
            TraceEvent i5 = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedClientCertRequest", null);
            try {
                AbstractC1009f8.a(1);
                c1323k00.h.onReceivedClientCertRequest(c1323k00.e, new C1130h00(c1522n7, strArr, x500PrincipalArr, str, i2));
                if (i5 != null) {
                    i5.close();
                }
                AbstractC1009f8.a(1);
                if (i4 != null) {
                    i4.close();
                }
            } catch (Throwable th) {
                if (i5 != null) {
                    try {
                        i5.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (i4 != null) {
                try {
                    i4.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    public final boolean sendBrowseIntent(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.addCategory("android.intent.category.DEFAULT");
            if (Build.VERSION.SDK_INT >= 30) {
                intent.setFlags(1536);
            } else {
                ResolveInfo a = a(intent);
                if (a != null) {
                    ActivityInfo activityInfo = a.activityInfo;
                    intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                } else {
                    return false;
                }
            }
            this.b.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            AbstractC2269yp.a("Could not find an application to handle : ", str, "cr_AwContentsCB");
            return false;
        } catch (Exception e) {
            Log.e("cr_AwContentsCB", "Exception while sending browse Intent.", e);
            return false;
        }
    }

    public final void setNativeContentsClientBridge(long j) {
        this.c = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (((org.chromium.android_webview.AwContents) r3.a).p(0) != false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldOverrideUrlLoading(java.lang.String r11, boolean r12, boolean r13, java.lang.String[] r14, java.lang.String[] r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwContentsClientBridge.shouldOverrideUrlLoading(java.lang.String, boolean, boolean, java.lang.String[], java.lang.String[], boolean):boolean");
    }
}
