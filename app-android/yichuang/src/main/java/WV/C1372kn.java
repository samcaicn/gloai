package WV;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1372kn extends AbstractC0406Pr {
    public static final C1050fn m;
    public static final C1050fn n;
    public static final C1050fn o;
    public final String l;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.B2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.B2] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, WV.B2] */
    static {
        ?? obj = new Object();
        C0856cn c0856cn = new C0856cn(0);
        ?? obj2 = new Object();
        C0856cn c0856cn2 = new C0856cn(1);
        m = new C1050fn(new D2("Fido.FIDO2_API", new C1115gn("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService", 148, "com.google.android.gms.fido.fido2.regular.START"), obj), "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService", "com.google.android.gms.fido.fido2.internal.regular.IFido2AppCallbacks", 5407, 5408, 5411, c0856cn);
        n = new C1050fn(new D2("Fido.FIDO2_PRIVILEGED_API", new C1115gn("com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService", 149, "com.google.android.gms.fido.fido2.privileged.START"), obj2), "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService", "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedCallbacks", 5412, 5413, 5416, c0856cn2);
        o = new C1050fn(new D2("Fido.PERSISTENT_API", new C1115gn("com.google.android.gms.auth.api.fido.IFidoPersistentService", 404, "com.google.android.gms.auth.api.passkeys_cache.START"), new Object()), "com.google.android.gms.auth.api.fido.IFidoPersistentService", null, 0, 0, 0, null);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [WV.L2, java.lang.Object] */
    public C1372kn(Context context, C1050fn c1050fn) {
        super(context, c1050fn.a, InterfaceC2284z2.a, new C0380Or(new Object(), Looper.getMainLooper()));
        this.l = c1050fn.b;
    }

    public final ET d(int i, final int i2, final Parcel parcel, final InterfaceC0985en interfaceC0985en) {
        C1927tT b = C1927tT.b();
        b.d = new SK(interfaceC0985en, i2, parcel) { // from class: WV.bn
            public final /* synthetic */ Binder a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Parcel c;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = (Binder) interfaceC0985en;
                this.b = i2;
                this.c = parcel;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [android.os.Binder, WV.en] */
            @Override // WV.SK
            public final void accept(Object obj, Object obj2) {
                int i3 = this.b;
                Parcel parcel2 = this.c;
                C1180hn c1180hn = (C1180hn) obj;
                this.a.a((C2183xT) obj2);
                Parcel obtain = Parcel.obtain();
                try {
                    ((C1244in) c1180hn.m()).a.transact(i3, parcel2, obtain, 0);
                    obtain.readException();
                } finally {
                    parcel2.recycle();
                    obtain.recycle();
                }
            }
        };
        b.c = i;
        return b(0, b.a());
    }

    public final Parcel e() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.l);
        return obtain;
    }
}
