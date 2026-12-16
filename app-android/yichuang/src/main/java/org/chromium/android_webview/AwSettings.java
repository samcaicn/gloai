package org.chromium.android_webview;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC0883dB;
import WV.AbstractC1268j9;
import WV.AbstractC1332k9;
import WV.AbstractC1663pK;
import WV.AbstractC2262yi;
import WV.C0686a8;
import WV.C1204i8;
import WV.C1205i9;
import WV.C1299je;
import WV.C2288z6;
import WV.HandlerC1140h9;
import WV.I00;
import WV.RunnableC0881d9;
import WV.RunnableC0945e9;
import WV.RunnableC1010f9;
import android.os.Process;
import android.provider.Settings;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.chromium.android_webview.client_hints.AwUserAgentMetadata;
import org.chromium.android_webview.safe_browsing.AwSafeBrowsingConfigHelper;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwSettings {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public float P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public int c0;
    public Set d;
    public boolean d0;
    public final C1299je e;
    public Boolean e0;
    public WebContents f;
    public final boolean f0;
    public final boolean g;
    public final boolean g0;
    public C2288z6 h;
    public final boolean h0;
    public final boolean i0;
    public final Object j;
    public final boolean j0;
    public int k;
    public final boolean k0;
    public int l;
    public boolean l0;
    public String m;
    public boolean m0;
    public String n;
    public boolean n0;
    public String o;
    public int o0;
    public String p;
    public boolean p0;
    public String q;
    public boolean q0;
    public String r;
    public boolean r0;
    public String s;
    public boolean s0;
    public String t;
    public boolean t0;
    public AwUserAgentMetadata u;
    public boolean u0;
    public boolean v;
    public final C1204i8 v0;
    public int w;
    public int w0;
    public int x;
    public long x0;
    public int y;
    public final C1205i9 y0;
    public int z;
    public int a = 1;
    public int c = 2;
    public double i = 1.0d;

    public AwSettings(C1299je c1299je, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8 = true;
        Object obj = new Object();
        this.j = obj;
        this.k = 2;
        this.l = 100;
        this.m = "sans-serif";
        this.n = "monospace";
        this.o = "sans-serif";
        this.p = "serif";
        this.q = "cursive";
        this.r = "fantasy";
        this.s = "UTF-8";
        this.w = 8;
        this.x = 8;
        this.y = 16;
        this.z = 13;
        this.A = true;
        this.B = true;
        this.N = true;
        this.S = 1;
        this.T = 1;
        this.U = 0;
        this.c0 = 0;
        this.m0 = true;
        this.o0 = -1;
        this.p0 = true;
        this.q0 = true;
        this.s0 = true;
        this.u0 = true;
        this.w0 = 0;
        this.e = c1299je;
        if (c1299je.checkPermission("android.permission.INTERNET", Process.myPid(), Process.myUid()) == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        synchronized (obj) {
            try {
                this.g = z6;
                this.l0 = !z6;
                this.y0 = new C1205i9(this);
                if (z) {
                    this.D = true;
                    this.E = true;
                }
                this.t = AbstractC1268j9.a;
                this.u = AbstractC1332k9.a.d();
                this.Q = !c1299je.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
                if (Settings.System.getInt(c1299je.getContentResolver(), "show_password", 1) == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.j0 = z7;
                this.l = (int) (this.l * c1299je.getResources().getConfiguration().fontScale);
                this.f0 = z2;
                this.g0 = z3;
                this.h0 = z4;
                this.i0 = z5;
                this.k0 = AbstractC0721ah.b();
                if (AbstractC0721ah.a.getApplicationInfo().targetSdkVersion >= 30) {
                    z8 = false;
                }
                this.n0 = z8;
                this.d = AbstractC0883dB.a().e;
                this.v0 = new C1204i8();
                this.U = 0;
                this.V = false;
                this.W = false;
                this.X = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(WebContents webContents, boolean z) {
        boolean z2;
        if (!C0686a8.b.b("WebViewBackForwardCache") && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (webContents != null && z2) {
            String str = AwContents.C0;
            AwContents awContents = (AwContents) N.OO(1, webContents);
            if (awContents != null && !awContents.p(0)) {
                N.VIJ(1, 64, awContents.b);
            }
        }
    }

    public static boolean getAllowSniffingFileUrls() {
        if (AbstractC0721ah.a.getApplicationInfo().targetSdkVersion < 28) {
            return true;
        }
        return false;
    }

    public final void a() {
        b(this.f, this.W);
    }

    public final void c() {
        synchronized (this.j) {
            WebContents webContents = this.f;
            Boolean valueOf = Boolean.valueOf(this.W);
            C1205i9 c1205i9 = this.y0;
            RunnableC1010f9 runnableC1010f9 = new RunnableC1010f9(this, webContents, valueOf, 0);
            HandlerC1140h9 handlerC1140h9 = c1205i9.a;
            if (handlerC1140h9 != null) {
                handlerC1140h9.post(runnableC1010f9);
            }
        }
    }

    public final boolean d() {
        synchronized (this.j) {
            try {
                Boolean bool = this.e0;
                if (bool == null) {
                    return AwSafeBrowsingConfigHelper.d;
                }
                return bool.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(boolean z) {
        synchronized (this.j) {
            try {
                if (this.b != z) {
                    this.b = z;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(int i) {
        synchronized (this.j) {
            try {
                if (this.T != i) {
                    this.T = i;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(int i) {
        AbstractC1663pK.h(i, 3, "Android.WebView.ForceDarkBehavior");
        synchronized (this.j) {
            try {
                if (this.c != i) {
                    this.c = i;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean getAcceptThirdPartyCookiesLocked() {
        return this.d0;
    }

    public final boolean getAllowEmptyDocumentPersistenceLocked() {
        return this.g0;
    }

    public final boolean getAllowFileAccess() {
        boolean z;
        synchronized (this.j) {
            z = this.n0;
        }
        return z;
    }

    public final boolean getAllowFileAccessFromFileUrlsLocked() {
        return this.E;
    }

    public final boolean getAllowGeolocationOnInsecureOrigins() {
        return this.h0;
    }

    public final boolean getAllowMixedContentAutoupgradesLocked() {
        if (!C0686a8.b.b("WebViewMixedContentAutoupgrades") || this.S != 2) {
            return false;
        }
        return true;
    }

    public final boolean getAllowRunningInsecureContentLocked() {
        if (this.S == 0) {
            return true;
        }
        return false;
    }

    public final boolean getAllowUniversalAccessFromFileUrlsLocked() {
        return this.D;
    }

    public final int getAttributionBehavior() {
        int i;
        synchronized (this.j) {
            i = this.T;
        }
        return i;
    }

    public final boolean getBackForwardCacheEnabled() {
        boolean z;
        synchronized (this.j) {
            z = this.W;
        }
        return z;
    }

    public final boolean getCssHexAlphaColorEnabledLocked() {
        return this.Y;
    }

    public final String getCursiveFontFamilyLocked() {
        return this.q;
    }

    public final boolean getDatabaseEnabledLocked() {
        return this.I;
    }

    public final int getDefaultFixedFontSizeLocked() {
        return this.z;
    }

    public final int getDefaultFontSizeLocked() {
        return this.y;
    }

    public final String getDefaultTextEncodingLocked() {
        return this.s;
    }

    public final String getDefaultVideoPosterUrlLocked() {
        return this.O;
    }

    public final double getDipScaleLocked() {
        return this.i;
    }

    public final boolean getDoNotUpdateSelectionOnMutatingSelectionRange() {
        return this.i0;
    }

    public final boolean getDomStorageEnabledLocked() {
        return this.H;
    }

    public final boolean getEnableSupportedHardwareAcceleratedFeaturesLocked() {
        return this.R;
    }

    public final String getFantasyFontFamilyLocked() {
        return this.r;
    }

    public final String getFixedFontFamilyLocked() {
        return this.n;
    }

    public final int getForceDarkBehaviorLocked() {
        return this.c;
    }

    public final int getForceDarkModeLocked() {
        return this.a;
    }

    public final boolean getForceZeroLayoutHeightLocked() {
        return this.L;
    }

    public final boolean getFullscreenSupportedLocked() {
        return this.r0;
    }

    public final boolean getGeolocationEnabled() {
        boolean z;
        synchronized (this.j) {
            z = this.q0;
        }
        return z;
    }

    public final boolean getHasUserAgentMetadataOverridesLocked() {
        return this.v;
    }

    public final boolean getImagesEnabledLocked() {
        return this.B;
    }

    public final float getInitialPageScalePercentLocked() {
        return this.P;
    }

    public final boolean getJavaScriptCanOpenWindowsAutomaticallyLocked() {
        return this.F;
    }

    public final boolean getJavaScriptEnabledLocked() {
        return this.C;
    }

    public final boolean getLoadWithOverviewModeLocked() {
        return this.M;
    }

    public final boolean getLoadsImagesAutomaticallyLocked() {
        return this.A;
    }

    public final boolean getMediaPlaybackRequiresUserGestureLocked() {
        return this.N;
    }

    public final int getMinimumFontSizeLocked() {
        return this.w;
    }

    public final int getMinimumLogicalFontSizeLocked() {
        return this.x;
    }

    public final int getMixedContentMode() {
        int i;
        synchronized (this.j) {
            i = this.S;
        }
        return i;
    }

    public final boolean getOffscreenPreRasterLocked() {
        return this.b0;
    }

    public final boolean getPasswordEchoEnabledLocked() {
        return this.j0;
    }

    public final boolean getRecordFullDocument() {
        return AwContentsStatics.c;
    }

    public final String getSansSerifFontFamilyLocked() {
        return this.o;
    }

    public final boolean getScrollTopLeftInteropEnabledLocked() {
        return this.Z;
    }

    public final String getSerifFontFamilyLocked() {
        return this.p;
    }

    public final boolean getSpatialNavigationLocked() {
        return this.Q;
    }

    public final int getSpeculativeLoadingAllowed() {
        int i;
        synchronized (this.j) {
            i = this.U;
        }
        return i;
    }

    public final String getStandardFontFamilyLocked() {
        return this.m;
    }

    public final boolean getSupportLegacyQuirksLocked() {
        return this.f0;
    }

    public final boolean getSupportMultipleWindowsLocked() {
        return this.G;
    }

    public final boolean getTextAutosizingEnabledLocked() {
        if (this.k == 3) {
            return true;
        }
        return false;
    }

    public final int getTextSizePercentLocked() {
        return this.l;
    }

    public final boolean getUseStricMixedContentCheckingLocked() {
        if (this.S == 1) {
            return true;
        }
        return false;
    }

    public final boolean getUseWideViewportLocked() {
        return this.f10J;
    }

    public final String getUserAgentLocked() {
        return this.t;
    }

    public final AwUserAgentMetadata getUserAgentMetadataLocked() {
        return this.u;
    }

    public final int getWebauthnSupportLocked() {
        if (C0686a8.b.b("WebViewWebauthn")) {
            return this.w0;
        }
        return 0;
    }

    public final boolean getWillSuppressErrorPageLocked() {
        return this.a0;
    }

    public final boolean getZeroLayoutHeightDisablesViewportQuirkLocked() {
        return this.K;
    }

    public final void h(int i) {
        int b = (AbstractC2262yi.b(this.e) * 3) + i;
        System.out.println("recordForce value " + b);
        AbstractC1663pK.h(b, 9, "Android.WebView.ForceDarkMode");
        synchronized (this.j) {
            try {
                if (this.a != i) {
                    this.a = i;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(int i) {
        synchronized (this.j) {
            try {
                if (this.k != i) {
                    this.k = i;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isAlgorithmicDarkeningAllowedLocked() {
        return this.b;
    }

    public final void j(boolean z) {
        synchronized (this.j) {
            try {
                if (z != this.b0) {
                    this.b0 = z;
                    this.y0.a(new RunnableC0881d9(this, 2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(Set set) {
        if (this.x0 == 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        this.y0.a(new RunnableC1010f9(this, set, hashSet, 1));
        if (hashSet.isEmpty()) {
            this.d = set;
            return;
        }
        throw new IllegalArgumentException("Malformed origin match rules: ".concat(String.valueOf(hashSet)));
    }

    public final void l(boolean z) {
        synchronized (this.j) {
            try {
                Boolean bool = this.e0;
                if (bool != null) {
                    if (bool.booleanValue() != z) {
                    }
                    this.e0 = Boolean.valueOf(z);
                }
                c();
                this.e0 = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(boolean z) {
        synchronized (this.j) {
            try {
                if (this.Q != z) {
                    this.Q = z;
                    this.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(int i) {
        synchronized (this.j) {
            try {
                if (this.U == i) {
                    if (!this.V) {
                    }
                }
                this.U = i;
                this.V = true;
                C1205i9 c1205i9 = this.y0;
                c1205i9.a(new RunnableC0881d9(c1205i9.c, 7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void nativeAwSettingsGone(long j) {
        this.x0 = 0L;
    }

    public final void o(Map map) {
        boolean z;
        synchronized (this.j) {
            try {
                AwUserAgentMetadata a = AwUserAgentMetadata.a(map, AbstractC1332k9.a);
                if (!this.u.equals(a)) {
                    this.u = a;
                    if (map != null && !map.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.v = z;
                    this.y0.a(new RunnableC0881d9(this, 4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "HTTP headers must not contain null, CR, or NL characters. Invalid User-Agent '"
            java.lang.Object r1 = r4.j
            monitor-enter(r1)
            java.lang.String r2 = r4.t     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto L15
            int r3 = r5.length()     // Catch: java.lang.Throwable -> L13
            if (r3 != 0) goto L10
            goto L15
        L10:
            r4.t = r5     // Catch: java.lang.Throwable -> L13
            goto L19
        L13:
            r4 = move-exception
            goto L5a
        L15:
            java.lang.String r3 = WV.AbstractC1268j9.a     // Catch: java.lang.Throwable -> L13
            r4.t = r3     // Catch: java.lang.Throwable -> L13
        L19:
            java.lang.String r3 = r4.t     // Catch: java.lang.Throwable -> L13
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L58
            if (r5 == 0) goto L4d
            int r2 = r5.length()     // Catch: java.lang.Throwable -> L13
            if (r2 <= 0) goto L4d
            java.util.regex.Pattern r2 = org.chromium.android_webview.AwBrowserContext.j     // Catch: java.lang.Throwable -> L13
            java.util.regex.Matcher r2 = r2.matcher(r5)     // Catch: java.lang.Throwable -> L13
            boolean r2 = r2.find()     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L36
            goto L4d
        L36:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L13
            r2.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = "'"
            r2.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L13
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L13
            throw r4     // Catch: java.lang.Throwable -> L13
        L4d:
            WV.i9 r5 = r4.y0     // Catch: java.lang.Throwable -> L13
            WV.d9 r0 = new WV.d9     // Catch: java.lang.Throwable -> L13
            r2 = 3
            r0.<init>(r4, r2)     // Catch: java.lang.Throwable -> L13
            r5.a(r0)     // Catch: java.lang.Throwable -> L13
        L58:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return
        L5a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwSettings.p(java.lang.String):void");
    }

    public final void populateWebPreferences(long j) {
        synchronized (this.j) {
            N.VJJO(3, this.x0, j, this);
        }
    }

    public final void q(int i) {
        synchronized (this.j) {
            try {
                if (this.w0 != i && C0686a8.b.b("WebViewWebauthn")) {
                    this.w0 = i;
                    this.y0.b();
                    I00 b = I00.b();
                    WebContents webContents = this.f;
                    b.getClass();
                    if (webContents != null) {
                        N.VIO(2, i, webContents);
                    }
                }
            } finally {
            }
        }
    }

    public final boolean r() {
        boolean z;
        synchronized (this.j) {
            z = this.s0;
        }
        return z;
    }

    public final boolean s() {
        if (this.s0 && this.t0) {
            return true;
        }
        return false;
    }

    public final boolean supportsDoubleTapZoomLocked() {
        if (this.s0 && this.t0 && this.f10J) {
            return true;
        }
        return false;
    }

    public final void updateEverything() {
        synchronized (this.j) {
            N.VJO(21, this.x0, this);
            RunnableC0945e9 runnableC0945e9 = new RunnableC0945e9(this, supportsDoubleTapZoomLocked(), s());
            HandlerC1140h9 handlerC1140h9 = this.y0.a;
            if (handlerC1140h9 != null) {
                handlerC1140h9.post(runnableC0945e9);
            }
        }
    }
}
