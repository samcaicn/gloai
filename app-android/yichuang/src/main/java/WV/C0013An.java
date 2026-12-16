package WV;

import WV.AbstractC0727an;
import WV.C0013An;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.chromium.base.Callback;
import org.chromium.components.webauthn.Fido2CredentialRequest$1;
import org.chromium.components.webauthn.WebauthnBrowserBridge;
import org.chromium.components.webauthn.cred_man.CredManSupportProvider;
import org.chromium.content_public.browser.WebContents;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.An, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0013An implements Callback {
    public final boolean a;
    public final V4 b;
    public R4 c;
    public R4 d;
    public R4 e;
    public R4 f;
    public final C1495mi g;
    public final C2318za h;
    public boolean i;
    public boolean j;
    public WebauthnBrowserBridge k;
    public int l = 14;
    public int m = 17;
    public int n = 1;
    public byte[] o;

    /* JADX WARN: Type inference failed for: r4v3, types: [WV.za, java.lang.Object] */
    public C0013An(V4 v4) {
        boolean z;
        this.b = v4;
        try {
            C1436ln.b().getClass();
            z = C1436ln.a();
        } catch (Exception unused) {
            z = false;
        }
        this.a = z;
        this.g = new C1495mi(this.b, this, z);
        C2139wn c2139wn = new C2139wn(this);
        ?? obj = new Object();
        obj.a = c2139wn;
        obj.d = 1;
        obj.e = 1;
        this.h = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(android.util.Pair r5) {
        /*
            java.lang.Object r0 = r5.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Object r5 = r5.second
            java.lang.String r5 = (java.lang.String) r5
            r1 = 9
            r2 = 11
            if (r0 == r1) goto L5f
            r1 = 29
            r3 = 2
            if (r0 == r2) goto L4b
            r4 = 18
            if (r0 == r4) goto L49
            r4 = 23
            if (r0 == r4) goto L48
            r4 = 35
            if (r0 == r4) goto L33
            switch(r0) {
                case 28: goto L55;
                case 29: goto L27;
                case 30: goto L5f;
                default: goto L26;
            }
        L26:
            goto L5e
        L27:
            java.lang.String r0 = "The device is not secured with any screen lock"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L32
            r5 = 8
            return r5
        L32:
            return r1
        L33:
            java.lang.String r0 = "Authentication request must have non-empty allowList"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L45
            java.lang.String r0 = "Request doesn't have a valid list of allowed credentials."
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L44
            goto L45
        L44:
            return r3
        L45:
            r5 = 10
            return r5
        L48:
            return r3
        L49:
            r5 = 3
            return r5
        L4b:
            java.lang.String r0 = "One of the excluded credentials exists on the local device"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L55
            r5 = 4
            return r5
        L55:
            java.lang.String r0 = "Low level error 0x6a80"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L5e
            return r3
        L5e:
            return r1
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0013An.d(android.util.Pair):int");
    }

    public static String e(Origin origin) {
        String str;
        int i;
        boolean z = origin.d;
        String str2 = "";
        if (z) {
            str = "";
        } else {
            str = origin.a;
        }
        if (!z) {
            str2 = origin.b;
        }
        if (!z) {
            i = Short.toUnsignedInt(origin.c);
        } else {
            i = 0;
        }
        return (String) J.N.OO(24, str + "://" + str2 + ":" + i);
    }

    public static int f() {
        int credManSupport = CredManSupportProvider.getCredManSupport();
        if (credManSupport != -1 && credManSupport != 1) {
            int i = 2;
            if (credManSupport != 2) {
                i = 3;
                if (credManSupport != 3) {
                }
            }
            return i;
        }
        return 1;
    }

    public final byte[] c(int i, String str, byte[] bArr, boolean z, C2235yH c2235yH, String str2, Origin origin) {
        ByteBuffer b;
        if (c2235yH == null) {
            b = null;
        } else {
            b = c2235yH.b();
        }
        String str3 = (String) J.N.OIOOOOOZ(0, i, str, bArr, b, str2, origin, z);
        if (str3 == null) {
            return null;
        }
        this.o = str3.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(this.o);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, org.chromium.components.webauthn.WebauthnBrowserBridge] */
    public final WebauthnBrowserBridge g() {
        if (!I00.d(this.b.b)) {
            return null;
        }
        if (this.k == null) {
            this.k = new Object();
        }
        return this.k;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [org.chromium.components.webauthn.Fido2CredentialRequest$1] */
    public final Fido2CredentialRequest$1 h() {
        if (I00.d(this.b.b)) {
            return null;
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        return new ResultReceiver(handler) { // from class: org.chromium.components.webauthn.Fido2CredentialRequest$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                C0013An c0013An = C0013An.this;
                c0013An.getClass();
                byte[] byteArray = bundle.getByteArray("FIDO2_CREDENTIAL_EXTRA");
                Object obj = null;
                if (byteArray != null) {
                    try {
                        obj = AbstractC0727an.h(byteArray);
                    } catch (IllegalArgumentException e) {
                        Log.e("cr_Fido2Request", "Failed to parse FIDO2 API response from ResultReceiver", e);
                    }
                }
                c0013An.i(29, obj);
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d0, code lost:
    
        if ("The device is not secured with any screen lock".equals(r1) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012c, code lost:
    
        if ("The device is not secured with any screen lock".equals(r1) != false) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(int r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0013An.i(int, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.os.Binder, WV.en, android.os.IBinder] */
    public final void j(InterfaceC1957tx interfaceC1957tx) {
        V4 v4 = this.b;
        WebContents webContents = v4.b;
        boolean d = I00.d(webContents);
        if ((!d && CredManSupportProvider.a() == 2) || (d && f() == 2)) {
            interfaceC1957tx.a(true);
            return;
        }
        if (!this.a) {
            Log.e("cr_Fido2Request", "Google Play Services' Fido2PrivilegedApi is not available.");
            interfaceC1957tx.a(false);
            return;
        }
        C1372kn c1372kn = new C1372kn(v4.a, I00.b().a(webContents));
        ?? binder = new Binder();
        Parcel e = c1372kn.e();
        e.writeStrongBinder(binder);
        ET d2 = c1372kn.d(I00.b().a(webContents).f, 3, e, binder);
        d2.d(new C2075vn(interfaceC1957tx));
        d2.b(new C2075vn(interfaceC1957tx));
    }

    public final void k(KJ kj, String str, byte[] bArr, byte[] bArr2) {
        if (this.n == 5) {
            Log.e("cr_Fido2Request", "Received a second credential selection while the first still in progress.");
            return;
        }
        this.n = 1;
        V4 v4 = this.b;
        if (bArr2 != null) {
            if (bArr2.length == 0) {
                if (kj.b) {
                    Log.e("cr_Fido2Request", "Empty credential ID from account selection.");
                    J.N.VJO(72, g().a, v4.d);
                    l(29);
                    return;
                } else {
                    this.l = 2;
                    l(2);
                    return;
                }
            }
            HJ hj = new HJ();
            hj.b = 0;
            hj.c = bArr2;
            hj.d = new int[]{4};
            kj.h = new HJ[]{hj};
        }
        if (kj.b) {
            this.n = 5;
        }
        C1436ln b = C1436ln.b();
        Uri parse = Uri.parse(str);
        Fido2CredentialRequest$1 h = h();
        C1756qn c1756qn = new C1756qn(this);
        C1756qn c1756qn2 = new C1756qn(this);
        b.getClass();
        C1050fn a = I00.b().a(v4.b);
        C1372kn c1372kn = new C1372kn(v4.a, a);
        Parcel e = c1372kn.e();
        BinderC1308jn binderC1308jn = new BinderC1308jn(a.c);
        e.writeStrongBinder(binderC1308jn);
        e.writeInt(1);
        switch (a.g.a) {
            case 0:
                AbstractC0727an.d(kj, bArr, h, e);
                break;
            default:
                AbstractC0727an.b(kj, parse, bArr, h, e);
                break;
        }
        ET d = c1372kn.d(a.e, 2, e, binderC1308jn);
        d.d(c1756qn);
        d.b(c1756qn2);
    }

    public final void l(int i) {
        int i2;
        R4 r4 = this.f;
        if (r4 != null) {
            if (this.c != null) {
                i2 = this.l;
            } else {
                i2 = this.m;
            }
            r4.a.w(i2);
            this.f = null;
        }
        R4 r42 = this.e;
        if (r42 == null) {
            return;
        }
        r42.a.t(Integer.valueOf(i));
        this.e = null;
        this.c = null;
        this.d = null;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        Pair pair = (Pair) obj;
        int intValue = ((Integer) pair.first).intValue();
        Intent intent = (Intent) pair.second;
        int i = 2;
        Object obj2 = null;
        if (intValue != -1) {
            if (intValue != 0) {
                Log.e("cr_Fido2Request", "FIDO2 PendingIntent resulted in code: " + intValue);
                i = 29;
            } else if (this.c != null) {
                this.l = 2;
            } else if (this.d != null) {
                this.m = 2;
            }
        } else if (intent != null) {
            try {
                obj2 = AbstractC0727an.g(intent);
            } catch (IllegalArgumentException unused) {
            }
            i = 29;
        }
        i(i, obj2);
    }
}
