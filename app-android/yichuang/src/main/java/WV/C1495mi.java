package WV;

import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.util.Log;
import org.chromium.components.webauthn.WebauthnBrowserBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1495mi {
    public C1756qn a;
    public C2318za b;
    public final boolean c;
    public boolean d;
    public final V4 e;
    public final C0013An f;
    public byte[] g;
    public final InterfaceC1623oi i;
    public Runnable k;
    public int h = 1;
    public final C1559ni j = new Object();

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, WV.ni] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, WV.ss] */
    /* JADX WARN: Type inference failed for: r3v14, types: [WV.o3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.Kb, java.lang.Object] */
    public C1495mi(V4 v4, C0013An c0013An, boolean z) {
        InterfaceC1623oi interfaceC1623oi;
        this.e = v4;
        this.f = c0013An;
        this.c = z;
        int i = I00.b().a;
        i = i == 0 ? J.N.IO(0, v4.b) : i;
        if (i == 1) {
            if (C1582o3.a == null) {
                C1582o3.a = new Object();
            }
            interfaceC1623oi = C1582o3.a;
        } else if (i != 2 && i != 4) {
            if (i == 3) {
                if (C1888ss.b == null) {
                    C1888ss.b = new Object();
                }
                interfaceC1623oi = C1888ss.b;
            } else {
                interfaceC1623oi = null;
            }
        } else {
            if (C0261Kb.a == null) {
                C0261Kb.a = new Object();
            }
            interfaceC1623oi = C0261Kb.a;
        }
        this.i = interfaceC1623oi;
    }

    public static void a(C1495mi c1495mi, boolean z) {
        C0013An c0013An = c1495mi.f;
        if (c0013An.g() == null) {
            return;
        }
        WebauthnBrowserBridge g = c0013An.g();
        V4 v4 = c1495mi.e;
        g.a();
        J.N.VJOZ(11, g.a, v4.d, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [WV.gi, java.lang.Object] */
    public final GetCredentialRequest b(KJ kj, String str, byte[] bArr, boolean z, boolean z2, boolean z3) {
        boolean z4;
        CredentialOption build;
        CredentialOption build2;
        GetCredentialRequest build3;
        String str2 = (String) J.N.OO(19, kj.b());
        HJ[] hjArr = kj.h;
        if (hjArr != null && hjArr.length != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ?? obj = new Object();
        obj.a = str2;
        obj.b = bArr;
        obj.c = z2;
        obj.d = z4;
        obj.e = z;
        obj.f = str;
        obj.g = this.c;
        obj.h = z3;
        obj.i = this.e.d;
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", obj.c);
        InterfaceC1623oi interfaceC1623oi = this.i;
        if (interfaceC1623oi != 0) {
            interfaceC1623oi.c(bundle, obj);
        }
        GetCredentialRequest.Builder c = AbstractC1045fi.c(bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundle2.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", obj.a);
        bundle2.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", obj.b);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", obj.d);
        if (interfaceC1623oi != 0) {
            interfaceC1623oi.f(bundle2, obj);
        }
        build = AbstractC1045fi.a(bundle2, bundle2).build();
        if (!obj.e) {
            build2 = null;
        } else {
            Bundle bundle3 = new Bundle();
            if (interfaceC1623oi != 0) {
                interfaceC1623oi.e(bundle3, obj);
            }
            CredentialOption.Builder f = AbstractC1045fi.f(bundle3, bundle3);
            if (interfaceC1623oi != 0) {
                interfaceC1623oi.d(f);
            }
            build2 = f.build();
        }
        if (interfaceC1623oi != 0) {
            interfaceC1623oi.b(c, obj);
        }
        c.addCredentialOption(build);
        if (build2 != null) {
            c.addCredentialOption(build2);
        }
        build3 = c.build();
        return build3;
    }

    public final int c(KJ kj, String str, byte[] bArr, byte[] bArr2, R4 r4, C1756qn c1756qn, boolean z) {
        int i;
        boolean z2;
        C1495mi c1495mi;
        KJ kj2;
        String str2;
        byte[] bArr3;
        boolean z3;
        this.a = c1756qn;
        this.g = bArr;
        V4 v4 = this.e;
        C1239ii c1239ii = new C1239ii(this, v4.d, kj, r4, 1);
        int i2 = 1;
        if (this.h == 3) {
            Log.e("cr_CredManHelper", "Received a second credential selection while the first still in progress.");
            C1559ni.b(1, this.h);
            return 2;
        }
        if (kj.b) {
            i = 3;
        } else {
            i = 1;
        }
        this.h = i;
        boolean z4 = this.d;
        if (I00.c(v4.b, 3)) {
            z2 = !kj.b;
            c1495mi = this;
            kj2 = kj;
            bArr3 = bArr2;
            z3 = z;
            str2 = str;
        } else {
            z2 = false;
            c1495mi = this;
            kj2 = kj;
            str2 = str;
            bArr3 = bArr2;
            z3 = z;
        }
        GetCredentialRequest b = c1495mi.b(kj2, str2, bArr3, z4, z2, z3);
        if (b == null) {
            C1559ni.b(1, this.h);
            if (kj.b) {
                i2 = 4;
            }
            this.h = i2;
            return 2;
        }
        Context context = v4.a;
        AbstractC1175hi.d(context.getSystemService("credential")).getCredential(context, b, (CancellationSignal) null, context.getMainExecutor(), c1239ii);
        C1559ni.b(0, this.h);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [WV.ei, java.lang.Object] */
    public final void d(GJ gj, String str, byte[] bArr, byte[] bArr2, R4 r4, C1756qn c1756qn) {
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider;
        CreateCredentialRequest build;
        this.g = bArr;
        String str2 = (String) J.N.OO(17, gj.b());
        C1239ii c1239ii = new C1239ii(this, c1756qn, gj, r4, 0);
        ?? obj = new Object();
        obj.a = str2;
        obj.b = bArr2;
        obj.d = gj.c.b;
        obj.c = str;
        Bundle bundle = new Bundle();
        bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
        bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", obj.a);
        bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", obj.b);
        InterfaceC1623oi interfaceC1623oi = this.i;
        if (interfaceC1623oi != 0) {
            interfaceC1623oi.a(bundle, obj);
        }
        alwaysSendAppInfoToProvider = AbstractC0916di.b(bundle, bundle).setAlwaysSendAppInfoToProvider(true);
        if (interfaceC1623oi != 0) {
            interfaceC1623oi.g(alwaysSendAppInfoToProvider, obj);
        }
        build = alwaysSendAppInfoToProvider.build();
        Context context = this.e.a;
        AbstractC1175hi.d(context.getSystemService("credential")).createCredential(context, build, null, context.getMainExecutor(), c1239ii);
        C1559ni.a(0);
    }

    public final void e(KJ kj, String str, byte[] bArr, byte[] bArr2, R4 r4, C1756qn c1756qn, C2318za c2318za, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.a = c1756qn;
        this.b = c2318za;
        V4 v4 = this.e;
        C1431li c1431li = new C1431li(this, v4.d, kj, str, bArr, bArr2, r4, c1756qn, z, elapsedRealtime);
        this.h = 3;
        GetCredentialRequest b = b(kj, str, bArr2, false, false, z);
        if (b == null) {
            this.h = 1;
            AbstractC1663pK.h(1, 5, "WebAuthentication.Android.CredManPrepareRequest");
            this.b.b(2);
        } else {
            Context context = v4.a;
            AbstractC1175hi.d(context.getSystemService("credential")).prepareGetCredential(b, null, context.getMainExecutor(), c1431li);
            AbstractC1663pK.h(0, 5, "WebAuthentication.Android.CredManPrepareRequest");
        }
    }
}
