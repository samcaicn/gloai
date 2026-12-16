package e.b.b;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Pair;
import e.b.b.t;
import e.b.b.w;

/* compiled from: HWOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j implements w.b<t, Pair<String, Boolean>> {
    @Override // e.b.b.w.b
    public Pair<String, Boolean> a(t tVar) {
        t tVar2 = tVar;
        if (tVar2 == null) {
            return null;
        }
        t.a.C0015a c0015a = (t.a.C0015a) tVar2;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            c0015a.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            obtain2.recycle();
            obtain.recycle();
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                c0015a.a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                boolean z = obtain2.readInt() != 0;
                obtain2.recycle();
                obtain.recycle();
                return new Pair<>(readString, Boolean.valueOf(z));
            } finally {
            }
        } finally {
        }
    }

    @Override // e.b.b.w.b
    public t a(IBinder iBinder) {
        return t.a.f(iBinder);
    }
}
