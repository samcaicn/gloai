package WV;

import java.lang.reflect.InvocationHandler;
import java.util.Arrays;
import java.util.List;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0964eS implements ProfileStoreBoundaryInterface {
    public final ZI a;

    public C0964eS(ZI zi) {
        this.a = zi;
    }

    @Override // org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface
    public final boolean deleteProfile(String str) {
        GS.a(87);
        ZI zi = this.a;
        zi.getClass();
        TraceEvent i = TraceEvent.i("WebView.ProfileStore.ApiCall.DELETE_PROFILE", null);
        try {
            ThreadUtils.a();
            TraceEvent i2 = TraceEvent.i("WebView.ProfileStore.DELETE_NAMED_CONTEXT", null);
            try {
                if (!str.equals((String) J.N.O(2))) {
                    boolean ZO = J.N.ZO(1, str);
                    if (i2 != null) {
                        i2.close();
                    }
                    if (ZO) {
                        zi.a.remove(str);
                    }
                    if (i != null) {
                        i.close();
                    }
                    return ZO;
                }
                throw new IllegalArgumentException("Cannot delete the default profile");
            } catch (Throwable th) {
                if (i2 != null) {
                    try {
                        i2.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface
    public final List getAllProfileNames() {
        GS.a(86);
        this.a.getClass();
        TraceEvent i = TraceEvent.i("WebView.ProfileStore.ApiCall.GET_ALL_PROFILE_NAMES", null);
        try {
            ThreadUtils.a();
            TraceEvent i2 = TraceEvent.i("WebView.ProfileStore.LIST_ALL_CONTEXTS", null);
            try {
                List asList = Arrays.asList((String[]) J.N.O(5));
                if (i2 != null) {
                    i2.close();
                }
                if (i != null) {
                    i.close();
                }
                return asList;
            } catch (Throwable th) {
                if (i2 != null) {
                    try {
                        i2.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface
    public final InvocationHandler getOrCreateProfile(String str) {
        GS.a(84);
        ZI zi = this.a;
        zi.getClass();
        TraceEvent i = TraceEvent.i("WebView.ProfileStore.ApiCall.GET_OR_CREATE_PROFILE", null);
        try {
            ThreadUtils.a();
            XI xi = (XI) zi.a.computeIfAbsent(str, new YI(1));
            if (i != null) {
                i.close();
            }
            return AbstractC0183Hb.c(new C0900dS(xi));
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

    @Override // org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface
    public final InvocationHandler getProfile(String str) {
        GS.a(85);
        return AbstractC0183Hb.c(new C0900dS(this.a.a(str)));
    }
}
