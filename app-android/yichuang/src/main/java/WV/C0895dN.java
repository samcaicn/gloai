package WV;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0895dN implements KY {
    public final Application a;
    public final JY b;
    public final Bundle c;
    public final C0569Vy d;
    public final XM e;

    public C0895dN(Application application, InterfaceC0830cN interfaceC0830cN, Bundle bundle) {
        JY jy;
        this.e = interfaceC0830cN.b();
        this.d = interfaceC0830cN.d();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (JY.c == null) {
                JY.c = new JY(application);
            }
            jy = JY.c;
        } else {
            jy = new JY(null);
        }
        this.b = jy;
    }

    @Override // WV.KY
    public final GY a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // WV.KY
    public final GY b(C1491me c1491me, C1080gE c1080gE) {
        return c(c1491me.a(), c1080gE);
    }

    @Override // WV.KY
    public final GY c(Class cls, C1080gE c1080gE) {
        Constructor a;
        IY iy = LY.b;
        LinkedHashMap linkedHashMap = c1080gE.a;
        String str = (String) linkedHashMap.get(iy);
        if (str != null) {
            if (linkedHashMap.get(RM.a) != null && linkedHashMap.get(RM.b) != null) {
                Application application = (Application) linkedHashMap.get(JY.d);
                boolean isAssignableFrom = AbstractC1964u2.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    a = AbstractC0959eN.a(cls, AbstractC0959eN.a);
                } else {
                    a = AbstractC0959eN.a(cls, AbstractC0959eN.b);
                }
                if (a == null) {
                    return this.b.c(cls, c1080gE);
                }
                if (isAssignableFrom && application != null) {
                    return AbstractC0959eN.b(cls, a, application, RM.a(c1080gE));
                }
                return AbstractC0959eN.b(cls, a, RM.a(c1080gE));
            }
            if (this.d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, WV.IY] */
    public final GY d(Class cls, String str) {
        Constructor a;
        GY b;
        AutoCloseable autoCloseable;
        Application application;
        C0569Vy c0569Vy = this.d;
        if (c0569Vy != null) {
            boolean isAssignableFrom = AbstractC1964u2.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.a != null) {
                a = AbstractC0959eN.a(cls, AbstractC0959eN.a);
            } else {
                a = AbstractC0959eN.a(cls, AbstractC0959eN.b);
            }
            if (a == null) {
                if (this.a != null) {
                    return this.b.a(cls);
                }
                if (IY.a == null) {
                    IY.a = new Object();
                }
                IY.a.getClass();
                return AbstractC1447ly.a(cls);
            }
            XM xm = this.e;
            LM a2 = KM.a(xm.a(str), this.c);
            NM nm = new NM(str, a2);
            nm.b(c0569Vy, xm);
            EnumC0439Qy enumC0439Qy = c0569Vy.c;
            if (enumC0439Qy != EnumC0439Qy.b && !enumC0439Qy.a(EnumC0439Qy.d)) {
                c0569Vy.a(new C0206Hy(c0569Vy, xm));
            } else {
                xm.d();
            }
            if (isAssignableFrom && (application = this.a) != null) {
                b = AbstractC0959eN.b(cls, a, application, a2);
            } else {
                b = AbstractC0959eN.b(cls, a, a2);
            }
            HY hy = b.a;
            if (hy != null) {
                if (hy.d) {
                    HY.a(nm);
                    return b;
                }
                synchronized (hy.a) {
                    autoCloseable = (AutoCloseable) hy.b.put("androidx.lifecycle.savedstate.vm.tag", nm);
                }
                HY.a(autoCloseable);
                return b;
            }
            return b;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
