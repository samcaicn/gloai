package WV;

import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.chromium.base.Callback;
import org.chromium.components.webauthn.WebauthnCredentialDetails;
import org.chromium.components.webauthn.cred_man.CredManSupportProvider;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1500mn implements Callback {
    public final /* synthetic */ C0013An a;
    public final /* synthetic */ KJ b;
    public final /* synthetic */ Origin c;
    public final /* synthetic */ Origin d;
    public final /* synthetic */ C2235yH e;

    public /* synthetic */ C1500mn(C0013An c0013An, KJ kj, Origin origin, Origin origin2, C2235yH c2235yH) {
        this.a = c0013An;
        this.b = kj;
        this.c = origin;
        this.d = origin2;
        this.e = c2235yH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [byte[], java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, WV.Cn] */
    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        boolean z;
        WebContents webContents;
        int i;
        ?? r0;
        byte[] bArr;
        final C0013An c0013An;
        V4 v4;
        final C0065Cn c0065Cn;
        Origin origin;
        WebContents webContents2;
        C0013An c0013An2;
        int i2;
        RenderFrameHost.WebAuthSecurityChecksResults webAuthSecurityChecksResults = (RenderFrameHost.WebAuthSecurityChecksResults) obj;
        C0013An c0013An3 = this.a;
        if (c0013An3.n == 7) {
            c0013An3.l(13);
            return;
        }
        c0013An3.n = 1;
        int i3 = webAuthSecurityChecksResults.b;
        if (i3 != 0) {
            c0013An3.l = 1;
            c0013An3.l(i3);
            return;
        }
        final KJ kj = this.b;
        HJ[] hjArr = kj.h;
        if (hjArr != null && hjArr.length != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kj.k.d = false;
        }
        if (kj.k.b != null) {
            c0013An3.i = true;
        }
        final Origin origin2 = this.c;
        final String e = C0013An.e(origin2);
        V4 v42 = c0013An3.b;
        WebContents webContents3 = v42.b;
        boolean c = I00.c(webContents3, 1);
        C2235yH c2235yH = this.e;
        if (!c) {
            if (c2235yH != null) {
                webContents2 = webContents3;
                c0013An2 = c0013An3;
                i2 = 2;
            } else {
                webContents2 = webContents3;
                c0013An2 = c0013An3;
                i2 = 1;
            }
            i = 2;
            webContents = webContents2;
            r0 = 0;
            byte[] c2 = c0013An2.c(i2, e, kj.d, webAuthSecurityChecksResults.a, c2235yH, kj.g, this.d);
            C0013An c0013An4 = c0013An2;
            if (c2 == null) {
                c0013An4.l(2);
                return;
            } else {
                bArr = c2;
                c0013An = c0013An4;
            }
        } else {
            webContents = webContents3;
            i = 2;
            r0 = 0;
            bArr = null;
            c0013An = c0013An3;
        }
        boolean d = I00.d(webContents);
        boolean z2 = c0013An.a;
        if (!d) {
            if (kj.b) {
                c0013An.l(5);
                return;
            }
            if (CredManSupportProvider.a() == -1) {
                if (!z2) {
                    Log.e("cr_Fido2Request", "Google Play Services' Fido2 Api is not available.");
                    c0013An.l(29);
                    return;
                } else {
                    c0013An.k(kj, e, bArr, r0);
                    return;
                }
            }
            int c3 = c0013An.g.c(kj, e, c0013An.o, bArr, c0013An.c, new C1756qn(c0013An), false);
            if (c3 != 0) {
                c0013An.l(c3);
                return;
            }
            return;
        }
        final byte[] bArr2 = bArr;
        C2318za c2318za = c0013An.h;
        if (c2235yH == null && C0013An.f() == i) {
            if (kj.b) {
                c2318za.d(i);
                c0013An.g.e(kj, C0013An.e(origin2), c0013An.o, bArr2, c0013An.c, new C1756qn(c0013An), c0013An.h, false);
                return;
            }
            if (z && z2) {
                final int f = C0013An.f();
                C1436ln b = C1436ln.b();
                String str = kj.g;
                HG hg = new HG() { // from class: WV.rn
                    @Override // WV.HG
                    public final void b(Object obj2) {
                        boolean z3;
                        C0013An c0013An5 = C0013An.this;
                        c0013An5.getClass();
                        int f2 = C0013An.f();
                        Iterator it = ((List) obj2).iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            KJ kj2 = kj;
                            Origin origin3 = origin2;
                            byte[] bArr3 = bArr2;
                            if (hasNext) {
                                WebauthnCredentialDetails webauthnCredentialDetails = (WebauthnCredentialDetails) it.next();
                                if (f2 != 2 || !webauthnCredentialDetails.e) {
                                    for (HJ hj : kj2.h) {
                                        if (hj.b == 0 && Arrays.equals(hj.c, webauthnCredentialDetails.d)) {
                                            AbstractC1663pK.c("WebAuthentication.Android.NonDiscoverableCredentialsFound", true);
                                            c0013An5.k(kj2, C0013An.e(origin3), bArr3, null);
                                            return;
                                        }
                                    }
                                }
                            } else {
                                AbstractC1663pK.c("WebAuthentication.Android.NonDiscoverableCredentialsFound", false);
                                RunnableC2011un runnableC2011un = new RunnableC2011un(c0013An5, kj2, origin3, bArr3, 0);
                                C1495mi c1495mi = c0013An5.g;
                                c1495mi.k = runnableC2011un;
                                String e2 = C0013An.e(origin3);
                                byte[] bArr4 = c0013An5.o;
                                R4 r4 = c0013An5.c;
                                C1756qn c1756qn = new C1756qn(c0013An5);
                                if (f2 == 3) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                c1495mi.c(kj2, e2, bArr4, bArr3, r4, c1756qn, z3);
                                return;
                            }
                        }
                    }
                };
                EG eg = new EG() { // from class: WV.sn
                    @Override // WV.EG
                    public final void d(Exception exc) {
                        String str2;
                        boolean z3;
                        C0013An c0013An5 = C0013An.this;
                        c0013An5.getClass();
                        int i4 = f;
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    str2 = "null";
                                } else {
                                    str2 = "BOTH";
                                }
                            } else {
                                str2 = "ONLY_CRED_MAN";
                            }
                        } else {
                            str2 = "ONLY_FIDO_2_API";
                        }
                        Log.e("cr_Fido2Request", "FIDO2 call to enumerate credentials failed. Dispatching to CredMan. Barrier.Mode = ".concat(str2), exc);
                        String e2 = C0013An.e(origin2);
                        byte[] bArr3 = c0013An5.o;
                        R4 r4 = c0013An5.c;
                        C1756qn c1756qn = new C1756qn(c0013An5);
                        if (i4 == 3) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c0013An5.g.c(kj, e2, bArr3, bArr2, r4, c1756qn, z3);
                    }
                };
                b.getClass();
                C1436ln.c(v42, str, hg, eg);
                return;
            }
            boolean c4 = I00.c(webContents, 3);
            C1495mi c1495mi = c0013An.g;
            if (c4) {
                origin = origin2;
                c1495mi.k = new RunnableC2011un(c0013An, kj, origin2, bArr2, 1);
            } else {
                origin = origin2;
                c1495mi.k = r0;
            }
            int c5 = c0013An.g.c(kj, C0013An.e(origin), c0013An.o, bArr2, c0013An.c, new C1756qn(c0013An), false);
            if (c5 != 0) {
                c0013An.l(c5);
                return;
            }
            return;
        }
        if (!z2) {
            Log.e("cr_Fido2Request", "Google Play Services' Fido2PrivilegedApi is not available.");
            c0013An.l(29);
            return;
        }
        if (kj.b && I00.c(webContents, 4)) {
            c0013An.l(5);
            return;
        }
        if ((kj.b || !z) && I00.c(webContents, 3)) {
            if (C0013An.f() == 3) {
                c2318za.d(3);
                v4 = v42;
                c0013An.g.e(kj, e, c0013An.o, bArr2, c0013An.c, new C1756qn(c0013An), c0013An.h, true);
            } else {
                v4 = v42;
                c2318za.d(1);
            }
            c0013An.n = 3;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            final boolean b2 = C1943tj.b.b("WebAuthenticationAndroidUsePasskeyCache");
            if (b2) {
                boolean equals = "google.com".equals(kj.g);
                ?? obj2 = new Object();
                obj2.c = equals;
                c0065Cn = obj2;
            } else {
                c0065Cn = r0;
            }
            C1436ln b3 = C1436ln.b();
            String str2 = kj.g;
            HG hg2 = new HG() { // from class: WV.yn
                @Override // WV.HG
                public final void b(Object obj3) {
                    List list = (List) obj3;
                    C0013An c0013An5 = C0013An.this;
                    if (b2) {
                        int size = list.size();
                        C0065Cn c0065Cn2 = c0065Cn;
                        if (c0065Cn2.b == null) {
                            c0065Cn2.b = new C0039Bn(size, SystemClock.elapsedRealtime(), true);
                            c0065Cn2.a();
                        }
                    }
                    RunnableC1692pn runnableC1692pn = new RunnableC1692pn(c0013An5, kj, e, bArr2, list, elapsedRealtime);
                    C2318za c2318za2 = c0013An5.h;
                    int i4 = c2318za2.e;
                    if (i4 == 4) {
                        runnableC1692pn.run();
                        return;
                    }
                    if (i4 == 3) {
                        c2318za2.c.run();
                        runnableC1692pn.run();
                    } else if (i4 == 2) {
                        c2318za2.b = runnableC1692pn;
                        c2318za2.d = 3;
                    } else {
                        runnableC1692pn.run();
                    }
                }
            };
            C1564nn c1564nn = new C1564nn(c0013An, b2, c0065Cn);
            b3.getClass();
            C1436ln.c(v4, str2, hg2, c1564nn);
            if (b2) {
                C1436ln b4 = C1436ln.b();
                String str3 = kj.g;
                C1628on c1628on = new C1628on(c0065Cn);
                C1628on c1628on2 = new C1628on(c0065Cn);
                b4.getClass();
                C1372kn c1372kn = new C1372kn(v4.a, C1372kn.o);
                Parcel e2 = c1372kn.e();
                BinderC1308jn binderC1308jn = new BinderC1308jn();
                binderC1308jn.c = "com.google.android.gms.auth.api.fido.IListPasskeysForRpCallback";
                e2.writeStrongBinder(binderC1308jn);
                e2.writeString(str3);
                ET d2 = c1372kn.d(0, 1, e2, binderC1308jn);
                d2.d(c1628on);
                d2.b(c1628on2);
                return;
            }
            return;
        }
        if (z && !kj.b && C0013An.f() == 3) {
            final int f2 = C0013An.f();
            C1436ln b5 = C1436ln.b();
            String str4 = kj.g;
            HG hg3 = new HG() { // from class: WV.rn
                @Override // WV.HG
                public final void b(Object obj22) {
                    boolean z3;
                    C0013An c0013An5 = C0013An.this;
                    c0013An5.getClass();
                    int f22 = C0013An.f();
                    Iterator it = ((List) obj22).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        KJ kj2 = kj;
                        Origin origin3 = origin2;
                        byte[] bArr3 = bArr2;
                        if (hasNext) {
                            WebauthnCredentialDetails webauthnCredentialDetails = (WebauthnCredentialDetails) it.next();
                            if (f22 != 2 || !webauthnCredentialDetails.e) {
                                for (HJ hj : kj2.h) {
                                    if (hj.b == 0 && Arrays.equals(hj.c, webauthnCredentialDetails.d)) {
                                        AbstractC1663pK.c("WebAuthentication.Android.NonDiscoverableCredentialsFound", true);
                                        c0013An5.k(kj2, C0013An.e(origin3), bArr3, null);
                                        return;
                                    }
                                }
                            }
                        } else {
                            AbstractC1663pK.c("WebAuthentication.Android.NonDiscoverableCredentialsFound", false);
                            RunnableC2011un runnableC2011un = new RunnableC2011un(c0013An5, kj2, origin3, bArr3, 0);
                            C1495mi c1495mi2 = c0013An5.g;
                            c1495mi2.k = runnableC2011un;
                            String e22 = C0013An.e(origin3);
                            byte[] bArr4 = c0013An5.o;
                            R4 r4 = c0013An5.c;
                            C1756qn c1756qn = new C1756qn(c0013An5);
                            if (f22 == 3) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c1495mi2.c(kj2, e22, bArr4, bArr3, r4, c1756qn, z3);
                            return;
                        }
                    }
                }
            };
            EG eg2 = new EG() { // from class: WV.sn
                @Override // WV.EG
                public final void d(Exception exc) {
                    String str22;
                    boolean z3;
                    C0013An c0013An5 = C0013An.this;
                    c0013An5.getClass();
                    int i4 = f2;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                str22 = "null";
                            } else {
                                str22 = "BOTH";
                            }
                        } else {
                            str22 = "ONLY_CRED_MAN";
                        }
                    } else {
                        str22 = "ONLY_FIDO_2_API";
                    }
                    Log.e("cr_Fido2Request", "FIDO2 call to enumerate credentials failed. Dispatching to CredMan. Barrier.Mode = ".concat(str22), exc);
                    String e22 = C0013An.e(origin2);
                    byte[] bArr3 = c0013An5.o;
                    R4 r4 = c0013An5.c;
                    C1756qn c1756qn = new C1756qn(c0013An5);
                    if (i4 == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c0013An5.g.c(kj, e22, bArr3, bArr2, r4, c1756qn, z3);
                }
            };
            b5.getClass();
            C1436ln.c(v42, str4, hg3, eg2);
            return;
        }
        c0013An.k(kj, e, bArr2, r0);
    }
}
