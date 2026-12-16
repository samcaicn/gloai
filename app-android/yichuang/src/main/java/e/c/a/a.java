package e.c.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: MsaIdInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface a extends IInterface {

    /* compiled from: MsaIdInterface.java */
    /* renamed from: e.c.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static abstract class AbstractBinderC0016a extends Binder implements a {

        /* compiled from: MsaIdInterface.java */
        /* renamed from: e.c.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class C0017a implements a {
            public IBinder a;

            public C0017a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            if (queryLocalInterface != null && (queryLocalInterface instanceof a)) {
                return (a) queryLocalInterface;
            }
            return new C0017a(iBinder);
        }
    }
}
