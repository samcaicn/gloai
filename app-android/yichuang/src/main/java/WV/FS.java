package WV;

import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.chromium.android_webview.AwContentsStatics;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FS implements StaticsBoundaryInterface {
    public Object a;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.oS, java.lang.Object] */
    public void a(QZ qz) {
        Long l;
        Long l2;
        Throwable th;
        Throwable th2;
        ?? obj = new Object();
        obj.c = new ArrayList();
        synchronized (qz.a) {
            l = qz.b;
        }
        obj.a = l;
        synchronized (qz.a) {
            l2 = qz.c;
        }
        obj.b = l2;
        synchronized (qz.a) {
            th = qz.d;
        }
        if (th != null) {
            obj.c.add(th);
        }
        synchronized (qz.a) {
            th2 = qz.e;
        }
        if (th2 != null) {
            obj.c.add(th2);
        }
        ((WebViewStartUpCallbackBoundaryInterface) this.a).onSuccess(AbstractC0183Hb.c(obj));
    }

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public Uri getSafeBrowsingPrivacyPolicyUrl() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_SAFE_BROWSING_PRIVACY_POLICY_URL", null);
        try {
            GS.a(3);
            ((SO) this.a).getClass();
            Uri a = SO.a();
            if (i != null) {
                i.close();
            }
            return a;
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

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public String getVariationsHeader() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_VARIATIONS_HEADER", null);
        try {
            GS.a(60);
            ((SO) this.a).getClass();
            String b = SO.b();
            if (i != null) {
                i.close();
            }
            return b;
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

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public void initSafeBrowsing(Context context, ValueCallback valueCallback) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.INIT_SAFE_BROWSING", null);
        try {
            GS.a(11);
            SO so = (SO) this.a;
            C1425lc a = AbstractC1489mc.a(valueCallback);
            so.getClass();
            SO.c(context, a);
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

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public boolean isMultiProcessEnabled() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.IS_MULTI_PROCESS_ENABLED", null);
        try {
            GS.a(13);
            ((SO) this.a).getClass();
            boolean d = SO.d();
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

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public void setDefaultTrafficStatsTag(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.SET_DEFAULT_TRAFFICSTATS_TAG", null);
        try {
            GS.a(112);
            ((SO) this.a).getClass();
            TraceEvent i3 = TraceEvent.i("WebView.APICall.Framework.SET_DEFAULT_TRAFFICSTATS_TAG", null);
            try {
                SO.e(12);
                AwContentsStatics.d = i;
                if (i3 != null) {
                    i3.close();
                }
                if (i2 != null) {
                    i2.close();
                }
            } catch (Throwable th) {
                if (i3 != null) {
                    try {
                        i3.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public void setDefaultTrafficStatsUid(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.SET_DEFAULT_TRAFFICSTATS_UID", null);
        try {
            GS.a(113);
            ((SO) this.a).getClass();
            TraceEvent i3 = TraceEvent.i("WebView.APICall.Framework.SET_DEFAULT_TRAFFICSTATS_UID", null);
            try {
                SO.e(13);
                AwContentsStatics.e = i;
                if (i3 != null) {
                    i3.close();
                }
                if (i2 != null) {
                    i2.close();
                }
            } catch (Throwable th) {
                if (i3 != null) {
                    try {
                        i3.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public void setSafeBrowsingAllowlist(Set set, ValueCallback valueCallback) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_SAFE_BROWSING_ALLOWLIST", null);
        try {
            GS.a(54);
            SO so = (SO) this.a;
            ArrayList arrayList = new ArrayList(set);
            C1425lc a = AbstractC1489mc.a(valueCallback);
            so.getClass();
            SO.f(arrayList, a);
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

    @Override // org.chromium.support_lib_boundary.StaticsBoundaryInterface
    public void setSafeBrowsingWhitelist(List list, ValueCallback valueCallback) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_SAFE_BROWSING_ALLOWLIST_DEPRECATED_NAME", null);
        try {
            GS.a(26);
            SO so = (SO) this.a;
            C1425lc a = AbstractC1489mc.a(valueCallback);
            so.getClass();
            SO.f(list, a);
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
