package e.b.b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: OpenDeviceIdentifierService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public interface t extends IInterface {

    /* compiled from: OpenDeviceIdentifierService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static abstract class a extends Binder implements t {

        /* compiled from: OpenDeviceIdentifierService.java */
        /* renamed from: e.b.b.t$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class C0015a implements t {
            public IBinder a;

            public C0015a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static t f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof t)) {
                return (t) queryLocalInterface;
            }
            return new C0015a(iBinder);
        }
    }
}
