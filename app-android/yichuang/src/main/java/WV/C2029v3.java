package WV;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2029v3 {
    public static final C1773r3 e = new C1773r3(0);
    public final A3 a;
    public final ZG b;
    public final AbstractC0229Iv c;
    public final C1773r3 d;

    public C2029v3(C1965u3 c1965u3) {
        ZG mi;
        AbstractC0229Iv abstractC0229Iv;
        this.a = c1965u3.a;
        C1345kM c1345kM = c1965u3.b;
        if (c1345kM == null) {
            mi = C0740b.a;
        } else {
            mi = new MI(c1345kM);
        }
        this.b = mi;
        C0203Hv c0203Hv = c1965u3.c;
        int i = c0203Hv.b;
        if (i != 0) {
            if (i != 1) {
                abstractC0229Iv = AbstractC0229Iv.j(i, c0203Hv.a);
                c0203Hv.b = abstractC0229Iv.size();
                c0203Hv.c = true;
            } else {
                Object obj = c0203Hv.a[0];
                Objects.requireNonNull(obj);
                int i2 = AbstractC0229Iv.c;
                abstractC0229Iv = new HP(obj);
            }
        } else {
            int i3 = AbstractC0229Iv.c;
            abstractC0229Iv = RK.j;
        }
        this.c = abstractC0229Iv;
        this.d = new C1773r3(1);
    }

    public final boolean a(Context context, EnumC2157x3 enumC2157x3) {
        this.d.getClass();
        Uri uri = D3.c;
        int i = context.getApplicationInfo().uid;
        if (i != -1 && context.checkUriPermission(D3.c, 0, i, 1) == 0) {
            C0636Yn c0636Yn = new C0636Yn();
            c0636Yn.b = context;
            c0636Yn.a = enumC2157x3;
            c0636Yn.c = this.a;
            C0662Zn a = c0636Yn.a();
            try {
                D3 d3 = new D3(context);
                try {
                    C1501mo b = b(a, d3).b(a);
                    try {
                        b.b.get();
                        boolean z = b.a;
                        d3.close();
                        return z;
                    } catch (InterruptedException | RuntimeException | ExecutionException unused) {
                        e(context, C0708aU.i, enumC2157x3);
                        d3.close();
                    }
                } catch (Throwable th) {
                    try {
                        d3.close();
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            } catch (RemoteException | RuntimeException unused3) {
                e(context, C0708aU.i, enumC2157x3);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [WV.bU, java.lang.Object, WV.q, WV.rr] */
    public final C1565no b(C0662Zn c0662Zn, D3 d3) {
        List<C0708aU> list;
        ZG zg;
        EnumC0454Rn enumC0454Rn;
        C1565no c1565no = new C1565no(new C1837s3(this, d3, c0662Zn));
        QK c = c();
        Bundle call = d3.b.call("get_fixes", null, d3.a());
        if (call == null) {
            Log.e("AppDoctorProviderClient", "Failed to get config from AppDoctorProvider.");
            C0047Bv c0047Bv = AbstractC0125Ev.b;
            list = LK.e;
        } else {
            byte[] byteArray = call.getByteArray("com.google.android.gms.common.appdoctor.teledoctorconfig");
            if (byteArray == null) {
                Log.e("AppDoctorProviderClient", "TeleDoctor Config empty");
                C0047Bv c0047Bv2 = AbstractC0125Ev.b;
                list = LK.e;
            } else {
                try {
                    C0984em c0984em = C0984em.b;
                    C2109wJ c2109wJ = C2109wJ.c;
                    C0773bU c0773bU = C0773bU.f;
                    int length = byteArray.length;
                    if (length != 0) {
                        c0773bU.getClass();
                        ?? obj = new Object();
                        obj.a = 0;
                        obj.b = -1;
                        obj.c = NW.f;
                        obj.e = C2173xJ.e;
                        try {
                            try {
                                try {
                                    C2109wJ c2109wJ2 = C2109wJ.c;
                                    c2109wJ2.getClass();
                                    InterfaceC1154hN a = c2109wJ2.a(C0773bU.class);
                                    a.j(obj, byteArray, 0, length, new P3());
                                    a.i(obj);
                                    c0773bU = obj;
                                } catch (UninitializedMessageException e2) {
                                    throw e2.a();
                                }
                            } catch (IOException e3) {
                                if (e3.getCause() instanceof InvalidProtocolBufferException) {
                                    throw ((InvalidProtocolBufferException) e3.getCause());
                                }
                                throw new IOException(e3.getMessage(), e3);
                            }
                        } catch (InvalidProtocolBufferException e4) {
                            if (e4.a) {
                                throw new IOException(e4.getMessage(), e4);
                            }
                            throw e4;
                        } catch (IndexOutOfBoundsException unused) {
                            throw InvalidProtocolBufferException.h();
                        }
                    }
                    AbstractC1823rr.e(c0773bU);
                    list = c0773bU.e;
                } catch (InvalidProtocolBufferException e5) {
                    Log.e("AppDoctorProviderClient", "Failed to parse TeleDoctorConfig.", e5);
                    C0047Bv c0047Bv3 = AbstractC0125Ev.b;
                    list = LK.e;
                }
            }
        }
        for (C0708aU c0708aU : list) {
            EnumC0454Rn b = EnumC0454Rn.b(c0708aU.f);
            EnumC0454Rn enumC0454Rn2 = EnumC0454Rn.p;
            if (b == null) {
                b = enumC0454Rn2;
            }
            boolean containsKey = c.containsKey(b);
            EnumC2157x3 enumC2157x3 = c0662Zn.a;
            Context context = c0662Zn.b;
            if (!containsKey) {
                EnumC0454Rn b2 = EnumC0454Rn.b(c0708aU.f);
                if (b2 != null) {
                    enumC0454Rn2 = b2;
                }
                f(context, enumC0454Rn2, enumC2157x3);
            } else {
                EnumC0454Rn b3 = EnumC0454Rn.b(c0708aU.f);
                if (b3 == null) {
                    b3 = enumC0454Rn2;
                }
                try {
                    zg = new MI((AbstractC0480Sn) ((Class) c.get(b3)).getDeclaredConstructor(null).newInstance(null));
                } catch (ReflectiveOperationException unused2) {
                    zg = C0740b.a;
                }
                if (!zg.b()) {
                    e(context, c0708aU, enumC2157x3);
                } else {
                    String str = c0708aU.h;
                    EnumC0454Rn b4 = EnumC0454Rn.b(c0708aU.f);
                    if (b4 == null) {
                        enumC0454Rn = enumC0454Rn2;
                    } else {
                        enumC0454Rn = b4;
                    }
                    YT yt = c0708aU.g;
                    if (yt == null) {
                        yt = YT.g;
                    }
                    C0610Xn c0610Xn = new C0610Xn(str, enumC0454Rn, yt, (AbstractC0480Sn) zg.a(), C0610Xn.k);
                    ArrayList arrayList = c1565no.a;
                    arrayList.contains(c0610Xn);
                    arrayList.add(c0610Xn);
                }
            }
        }
        return c1565no;
    }

    public final QK c() {
        ZG zg = this.b;
        boolean b = zg.b();
        C1773r3 c1773r3 = e;
        if (b) {
            C0177Gv c0177Gv = new C0177Gv(4);
            c0177Gv.c(((Map) c1773r3.get()).entrySet());
            c0177Gv.c(((Map) ((SR) zg.a()).get()).entrySet());
            return c0177Gv.a();
        }
        return (QK) c1773r3.get();
    }

    public final void d(Context context, EnumC0454Rn enumC0454Rn, EnumC2157x3 enumC2157x3) {
        Log.e("AppDoctor", "Failed on fix: " + enumC0454Rn.a());
        C1376kr c1376kr = new C1376kr(C2285z3.k);
        String packageName = context.getPackageName();
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z3 = (C2285z3) c1376kr.b;
        c2285z3.getClass();
        packageName.getClass();
        c2285z3.e |= 1;
        c2285z3.f = packageName;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z32 = (C2285z3) c1376kr.b;
        c2285z32.getClass();
        c2285z32.j = enumC2157x3.a();
        c2285z32.e |= 16;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z33 = (C2285z3) c1376kr.b;
        c2285z33.getClass();
        c2285z33.i = AbstractC2221y3.b(5);
        c2285z33.e |= 8;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z34 = (C2285z3) c1376kr.b;
        c2285z34.getClass();
        c2285z34.h = enumC0454Rn.a();
        c2285z34.e |= 4;
        this.a.a((C2285z3) c1376kr.c());
    }

    public final void e(Context context, C0708aU c0708aU, EnumC2157x3 enumC2157x3) {
        EnumC0454Rn b = EnumC0454Rn.b(c0708aU.f);
        if (b == null) {
            b = EnumC0454Rn.p;
        }
        d(context, b, enumC2157x3);
    }

    public final void f(Context context, EnumC0454Rn enumC0454Rn, EnumC2157x3 enumC2157x3) {
        C1376kr c1376kr = new C1376kr(C2285z3.k);
        String packageName = context.getPackageName();
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z3 = (C2285z3) c1376kr.b;
        c2285z3.getClass();
        packageName.getClass();
        c2285z3.e |= 1;
        c2285z3.f = packageName;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z32 = (C2285z3) c1376kr.b;
        c2285z32.getClass();
        c2285z32.j = enumC2157x3.a();
        c2285z32.e |= 16;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z33 = (C2285z3) c1376kr.b;
        c2285z33.getClass();
        c2285z33.i = AbstractC2221y3.b(4);
        c2285z33.e |= 8;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C2285z3 c2285z34 = (C2285z3) c1376kr.b;
        c2285z34.getClass();
        c2285z34.h = enumC0454Rn.a();
        c2285z34.e |= 4;
        this.a.a((C2285z3) c1376kr.c());
    }
}
