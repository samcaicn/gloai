package WV;

import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.chromium.android_webview.AwDarkMode;
import org.chromium.android_webview.AwSettings;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2246yS implements WebSettingsBoundaryInterface {
    public final AwSettings a;

    public C2246yS(AwSettings awSettings) {
        this.a = awSettings;
    }

    public static Integer a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return 2;
                }
                throw new IllegalArgumentException(AbstractC0657Zi.a(i, "Invalid WebView Media Integrity API status: "));
            }
            return 1;
        }
        return 0;
    }

    public static Integer b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return 2;
                }
                throw new IllegalArgumentException(AbstractC0657Zi.a(i, "Invalid WebView Media Integrity API status: "));
            }
            return 1;
        }
        return 0;
    }

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getAttributionBehavior() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_ATTRIBUTION_BEHAVIOR", null);
        try {
            GS.a(96);
            int attributionBehavior = this.a.getAttributionBehavior();
            if (attributionBehavior != 0) {
                if (attributionBehavior != 1) {
                    if (attributionBehavior != 2) {
                        if (attributionBehavior != 3) {
                            if (i != null) {
                                i.close();
                                return 1;
                            }
                        } else {
                            if (i != null) {
                                i.close();
                            }
                            return 3;
                        }
                    } else {
                        if (i != null) {
                            i.close();
                        }
                        return 2;
                    }
                } else if (i != null) {
                    i.close();
                }
                return 1;
            }
            if (i != null) {
                i.close();
            }
            return 0;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean getBackForwardCacheEnabled() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_BACK_FORWARD_CACHE_ENABLED", null);
        try {
            GS.a(107);
            boolean backForwardCacheEnabled = this.a.getBackForwardCacheEnabled();
            if (i != null) {
                i.close();
            }
            return backForwardCacheEnabled;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getDisabledActionModeMenuItems() {
        int i;
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_DISABLED_ACTION_MODE_MENU_ITEMS", null);
        try {
            GS.a(39);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                i = awSettings.c0;
            }
            if (i2 != null) {
                i2.close();
            }
            return i;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean getEnterpriseAuthenticationAppLinkPolicyEnabled() {
        boolean ZJO;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY_ENABLED", null);
        try {
            GS.a(61);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                ZJO = J.N.ZJO(6, awSettings.x0, awSettings);
            }
            if (i != null) {
                i.close();
            }
            return ZJO;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getForceDark() {
        int i;
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_FORCE_DARK", null);
        try {
            GS.a(40);
            if (AwDarkMode.c) {
                Log.w("cr_SupportWebSettings", "getForceDark() is a no-op in an app with targetSdkVersion>=T");
                if (i2 != null) {
                    i2.close();
                }
                return 1;
            }
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                i = awSettings.a;
            }
            if (i2 != null) {
                i2.close();
            }
            return i;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getForceDarkBehavior() {
        int i;
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_FORCE_DARK_BEHAVIOR", null);
        try {
            GS.a(41);
            if (AwDarkMode.c) {
                Log.w("cr_SupportWebSettings", "getForceDarkBehavior() is a no-op in an app with targetSdkVersion>=T");
                if (i2 != null) {
                    i2.close();
                    return 2;
                }
            } else {
                AwSettings awSettings = this.a;
                synchronized (awSettings.j) {
                    i = awSettings.c;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i2 != null) {
                                i2.close();
                                return 2;
                            }
                        } else if (i2 != null) {
                            i2.close();
                        }
                    } else {
                        if (i2 != null) {
                            i2.close();
                        }
                        return 1;
                    }
                } else {
                    if (i2 != null) {
                        i2.close();
                    }
                    return 0;
                }
            }
            return 2;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean getOffscreenPreRaster() {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_OFFSCREEN_PRE_RASTER", null);
        try {
            GS.a(42);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                z = awSettings.b0;
            }
            if (i != null) {
                i.close();
            }
            return z;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final Set getRequestedWithHeaderOriginAllowList() {
        Set set;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_REQUESTED_WITH_HEADER_ORIGIN_ALLOWLIST", null);
        try {
            GS.a(69);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                set = awSettings.d;
            }
            if (i != null) {
                i.close();
            }
            return set;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean getSafeBrowsingEnabled() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_SAFE_BROWSING_ENABLED", null);
        try {
            GS.a(43);
            boolean d = this.a.d();
            if (i != null) {
                i.close();
            }
            return d;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getSpeculativeLoadingStatus() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.IS_SPECULATIVE_LOADING_ENABLED", null);
        try {
            GS.a(105);
            int speculativeLoadingAllowed = this.a.getSpeculativeLoadingAllowed();
            if (speculativeLoadingAllowed != 0) {
                if (speculativeLoadingAllowed != 1) {
                    if (i != null) {
                        i.close();
                    }
                    throw new IllegalArgumentException("Couldn't retrieve a valid status.");
                }
                if (i != null) {
                    i.close();
                }
                return 1;
            }
            if (i != null) {
                i.close();
            }
            return 0;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final Map getUserAgentMetadataMap() {
        HashMap e;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_USER_AGENT_METADATA", null);
        try {
            GS.a(76);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                e = awSettings.u.e();
            }
            if (i != null) {
                i.close();
            }
            return e;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getWebViewMediaIntegrityApiDefaultStatus() {
        int i;
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_MEDIA_INTEGRITY_API_DEFAULT_STATUS", null);
        try {
            GS.a(97);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                i = awSettings.v0.c;
            }
            int intValue = a(i).intValue();
            if (i2 != null) {
                i2.close();
            }
            return intValue;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final Map getWebViewMediaIntegrityApiOverrideRules() {
        Map map;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_MEDIA_INTEGRITY_API_OVERRIDE_RULES", null);
        try {
            GS.a(98);
            HashMap hashMap = new HashMap();
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                map = awSettings.v0.d;
            }
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put((String) entry.getKey(), a(((Integer) entry.getValue()).intValue()));
            }
            if (i != null) {
                i.close();
            }
            return hashMap;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final int getWebauthnSupport() {
        int webauthnSupportLocked;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_WEBAUTHN_SUPPORT", null);
        try {
            GS.a(103);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                webauthnSupportLocked = awSettings.getWebauthnSupportLocked();
            }
            if (webauthnSupportLocked != 0) {
                if (webauthnSupportLocked != 1) {
                    if (webauthnSupportLocked != 2) {
                        if (i != null) {
                            i.close();
                        }
                        return 0;
                    }
                    if (i != null) {
                        i.close();
                    }
                    return 2;
                }
                if (i != null) {
                    i.close();
                }
                return 1;
            }
            if (i != null) {
                i.close();
            }
            return 0;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean getWillSuppressErrorPage() {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_GET_WILL_SUPPRESS_ERROR_PAGE", null);
        try {
            GS.a(44);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                z = awSettings.a0;
            }
            if (i != null) {
                i.close();
            }
            return z;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final boolean isAlgorithmicDarkeningAllowed() {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_IS_ALGORITHMIC_DARKENING_ALLOWED", null);
        try {
            GS.a(79);
            if (!AwDarkMode.c) {
                Log.w("cr_SupportWebSettings", "isAlgorithmicDarkeningAllowed() is a no-op in an app with targetSdkVersion<T");
                if (i != null) {
                    i.close();
                }
                return false;
            }
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                z = awSettings.b;
            }
            if (i != null) {
                i.close();
            }
            return z;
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setAlgorithmicDarkeningAllowed(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_ALGORITHMIC_DARKENING_ALLOWED", null);
        try {
            GS.a(78);
            if (!AwDarkMode.c) {
                Log.w("cr_SupportWebSettings", "setAlgorithmicDarkeningAllowed() is a no-op in an app withtargetSdkVersion<T");
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            this.a.e(z);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setAttributionBehavior(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.SET_ATTRIBUTION_BEHAVIOR", null);
        try {
            GS.a(95);
            AwSettings awSettings = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            awSettings.f(3);
                        }
                    } else {
                        awSettings.f(2);
                    }
                } else {
                    awSettings.f(1);
                }
            } else {
                awSettings.f(0);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setBackForwardCacheEnabled(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_BACK_FORWARD_CACHE_ENABLED", null);
        try {
            GS.a(106);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                try {
                    if (awSettings.W == z) {
                        if (!awSettings.X) {
                        }
                    }
                    awSettings.W = z;
                    awSettings.X = true;
                    C1205i9 c1205i9 = awSettings.y0;
                    c1205i9.a(new RunnableC0881d9(c1205i9.c, 9));
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th2) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setDisabledActionModeMenuItems(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_DISABLED_ACTION_MODE_MENU_ITEMS", null);
        try {
            GS.a(45);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                try {
                    if (awSettings.c0 != i) {
                        awSettings.c();
                    }
                    awSettings.c0 = i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i2 != null) {
                i2.close();
            }
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setEnterpriseAuthenticationAppLinkPolicyEnabled(final boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY_ENABLED", null);
        try {
            GS.a(62);
            final AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                awSettings.y0.a(new Runnable() { // from class: WV.g9
                    @Override // java.lang.Runnable
                    public final void run() {
                        AwSettings awSettings2 = AwSettings.this;
                        awSettings2.a();
                        long j = awSettings2.x0;
                        if (j != 0) {
                            J.N.VJOZ(3, j, awSettings2, z);
                        }
                    }
                });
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setForceDark(int i) {
        if (AwDarkMode.c) {
            Log.w("cr_SupportWebSettings", "setForceDark() is a no-op in an app with targetSdkVersion>=T");
            return;
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_FORCE_DARK", null);
        try {
            GS.a(46);
            this.a.h(i);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setForceDarkBehavior(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_FORCE_DARK_BEHAVIOR", null);
        try {
            GS.a(47);
            if (AwDarkMode.c) {
                Log.w("cr_SupportWebSettings", "setForceDarkBehavior() is a no-op in an app with targetSdkVersion>=T");
                if (i2 != null) {
                    i2.close();
                    return;
                }
                return;
            }
            AwSettings awSettings = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        awSettings.g(2);
                    }
                } else {
                    awSettings.g(1);
                }
            } else {
                awSettings.g(0);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setOffscreenPreRaster(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_OFFSCREEN_PRE_RASTER", null);
        try {
            GS.a(48);
            this.a.j(z);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setRequestedWithHeaderOriginAllowList(Set set) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_REQUESTED_WITH_HEADER_ORIGIN_ALLOWLIST", null);
        try {
            GS.a(68);
            AwSettings awSettings = this.a;
            awSettings.getClass();
            if (set == null) {
                set = Collections.EMPTY_SET;
            }
            AbstractC1663pK.d(set.size(), "Android.WebView.RequestedWithHeader.SetRequestedWithHeaderModeAllowListSize");
            synchronized (awSettings.j) {
                awSettings.k(set);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setSafeBrowsingEnabled(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_SAFE_BROWSING_ENABLED", null);
        try {
            GS.a(49);
            this.a.l(z);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setSpeculativeLoadingStatus(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.SET_SPECULATIVE_LOADING_ENABLED", null);
        try {
            GS.a(104);
            AwSettings awSettings = this.a;
            if (i != 0) {
                if (i == 1) {
                    awSettings.n(1);
                }
            } else {
                awSettings.n(0);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setUserAgentMetadataFromMap(Map map) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_USER_AGENT_METADATA", null);
        try {
            GS.a(75);
            this.a.o(map);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setWebViewMediaIntegrityApiStatus(int i, Map map) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.SET_WEBVIEW_MEDIA_INTEGRITY_API_STATUS", null);
        try {
            GS.a(99);
            HashMap hashMap = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put((String) entry.getKey(), b(((Integer) entry.getValue()).intValue()));
            }
            int intValue = b(i).intValue();
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                awSettings.v0.b(intValue, hashMap);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setWebauthnSupport(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_WEBAUTHN_SUPPORT", null);
        try {
            GS.a(102);
            AwSettings awSettings = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        awSettings.q(2);
                    } else {
                        throw new IllegalArgumentException("Invalid WebauthnSupport specified" + i);
                    }
                } else {
                    awSettings.q(1);
                }
            } else {
                awSettings.q(0);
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

    @Override // org.chromium.support_lib_boundary.WebSettingsBoundaryInterface
    public final void setWillSuppressErrorPage(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_SETTINGS_SET_WILL_SUPPRESS_ERROR_PAGE", null);
        try {
            GS.a(50);
            AwSettings awSettings = this.a;
            synchronized (awSettings.j) {
                try {
                    if (awSettings.a0 != z) {
                        awSettings.a0 = z;
                        awSettings.y0.a(new RunnableC0881d9(awSettings, 5));
                    }
                } finally {
                }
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
}
