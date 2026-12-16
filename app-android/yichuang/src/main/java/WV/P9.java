package WV;

import android.view.DragAndDropPermissions;
import java.lang.ref.WeakReference;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwContentsStatics;
import org.chromium.base.task.PostTask;
import org.chromium.content_public.browser.NavigationHandle;
import org.chromium.content_public.browser.WebContents;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class P9 extends AbstractC1678pZ {
    public final WeakReference b;
    public final WeakReference c;
    public boolean d;
    public String e;

    public P9(WebContents webContents, AwContents awContents, AbstractC1073g7 abstractC1073g7) {
        super(webContents);
        this.b = new WeakReference(awContents);
        this.c = new WeakReference(abstractC1073g7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r3.equals(r1) != false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // WV.AbstractC1678pZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(WV.C0095Dr r1, org.chromium.url.GURL r2, boolean r3, int r4) {
        /*
            r0 = this;
            r1 = 1
            if (r4 == r1) goto L4
            goto L35
        L4:
            if (r3 == 0) goto Lb
            java.lang.String r1 = r2.b()
            goto Ld
        Lb:
            java.lang.String r1 = r2.a
        Ld:
            java.lang.ref.WeakReference r2 = r0.c
            java.lang.Object r2 = r2.get()
            WV.g7 r2 = (WV.AbstractC1073g7) r2
            if (r2 == 0) goto L30
            java.lang.String r3 = org.chromium.android_webview.AwContentsStatics.b
            if (r3 != 0) goto L25
            r3 = 9
            java.lang.Object r3 = J.N.O(r3)
            java.lang.String r3 = (java.lang.String) r3
            org.chromium.android_webview.AwContentsStatics.b = r3
        L25:
            java.lang.String r3 = org.chromium.android_webview.AwContentsStatics.b
            if (r3 == 0) goto L31
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L30
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L35
            r0.e = r1
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.P9.a(WV.Dr, org.chromium.url.GURL, boolean, int):void");
    }

    @Override // WV.AbstractC1678pZ
    public final void didFailLoad(boolean z, int i, GURL gurl, int i2) {
        g(z, i, gurl);
    }

    @Override // WV.AbstractC1678pZ
    public final void didFinishNavigationInPrimaryMainFrame(NavigationHandle navigationHandle) {
        GURL gurl = navigationHandle.d;
        final String str = gurl.a;
        int i = navigationHandle.j;
        boolean z = true;
        if (i != 0 && !navigationHandle.g) {
            g(true, i, gurl);
        }
        if (navigationHandle.f) {
            this.d = true;
            AbstractC1073g7 abstractC1073g7 = (AbstractC1073g7) this.c.get();
            if (abstractC1073g7 != null) {
                boolean z2 = navigationHandle.b;
                C2097w7 c2097w7 = abstractC1073g7.a;
                if (!z2 && !navigationHandle.h && AbstractC1776r6.a(navigationHandle.a)) {
                    HandlerC1777r7 handlerC1777r7 = c2097w7.d;
                    handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(2, str));
                }
                if ((navigationHandle.c & 255) != 8) {
                    z = false;
                }
                c2097w7.getClass();
                C1586o7 c1586o7 = new C1586o7(str, z);
                HandlerC1777r7 handlerC1777r72 = c2097w7.d;
                handlerC1777r72.sendMessage(handlerC1777r72.obtainMessage(13, c1586o7));
            }
            if (!navigationHandle.b) {
                PostTask.c(7, new Runnable() { // from class: WV.N9
                    @Override // java.lang.Runnable
                    public final void run() {
                        P9 p9 = P9.this;
                        AwContents awContents = (AwContents) p9.b.get();
                        if (awContents != null) {
                            O9 o9 = new O9(p9, str);
                            if (!awContents.p(0)) {
                                J.N.VJJO(0, awContents.b, 0L, o9);
                            }
                        }
                    }
                });
            }
            if (abstractC1073g7 != null && navigationHandle.i) {
                abstractC1073g7.a.a(str);
            }
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void didStartLoading(GURL gurl) {
        DragAndDropPermissions dragAndDropPermissions;
        AwContents awContents = (AwContents) this.b.get();
        if (awContents != null && (dragAndDropPermissions = awContents.y0) != null) {
            dragAndDropPermissions.release();
            awContents.y0 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r1.equals(r3) != false) goto L18;
     */
    @Override // WV.AbstractC1678pZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void didStopLoading(org.chromium.url.GURL r3, boolean r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L7
            java.lang.String r3 = r3.b()
            goto L9
        L7:
            java.lang.String r3 = r3.a
        L9:
            int r4 = r3.length()
            if (r4 != 0) goto L11
            java.lang.String r3 = "about:blank"
        L11:
            java.lang.ref.WeakReference r4 = r2.c
            java.lang.Object r4 = r4.get()
            WV.g7 r4 = (WV.AbstractC1073g7) r4
            r0 = 0
            if (r4 == 0) goto L35
            java.lang.String r1 = org.chromium.android_webview.AwContentsStatics.b
            if (r1 != 0) goto L2a
            r1 = 9
            java.lang.Object r1 = J.N.O(r1)
            java.lang.String r1 = (java.lang.String) r1
            org.chromium.android_webview.AwContentsStatics.b = r1
        L2a:
            java.lang.String r1 = org.chromium.android_webview.AwContentsStatics.b
            if (r1 == 0) goto L36
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L35
            goto L36
        L35:
            r4 = r0
        L36:
            if (r4 == 0) goto L47
            java.lang.String r1 = r2.e
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L47
            WV.w7 r4 = r4.a
            r4.a(r3)
            r2.e = r0
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.P9.didStopLoading(org.chromium.url.GURL, boolean):void");
    }

    public final void g(boolean z, int i, GURL gurl) {
        boolean z2;
        String str = gurl.a;
        AbstractC1073g7 abstractC1073g7 = (AbstractC1073g7) this.c.get();
        if (abstractC1073g7 != null) {
            if (AwContentsStatics.b == null) {
                AwContentsStatics.b = (String) J.N.O(9);
            }
            String str2 = AwContentsStatics.b;
            if (str2 != null && str2.equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && !z2) {
                C2097w7 c2097w7 = abstractC1073g7.a;
                if (i == -3) {
                    c2097w7.a(str);
                } else if (i == -379) {
                    HandlerC1777r7 handlerC1777r7 = c2097w7.d;
                    handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(2, str));
                    c2097w7.a(str);
                }
            }
        }
    }

    @Override // WV.AbstractC1678pZ
    public final void loadProgressChanged(float f) {
        AbstractC1073g7 abstractC1073g7 = (AbstractC1073g7) this.c.get();
        if (abstractC1073g7 == null) {
            return;
        }
        int round = Math.round(f * 100.0f);
        HandlerC1777r7 handlerC1777r7 = abstractC1073g7.a.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(11, round, 0));
    }

    @Override // WV.AbstractC1678pZ
    public final void titleWasSet(String str) {
        AbstractC1073g7 abstractC1073g7 = (AbstractC1073g7) this.c.get();
        if (abstractC1073g7 == null) {
            return;
        }
        abstractC1073g7.c = str;
        HandlerC1777r7 handlerC1777r7 = abstractC1073g7.a.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(10, str));
    }
}
