package ca.da.da;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Pair;
import ca.da.da.s;
import ca.da.da.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HWOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class i implements v.b<s, Pair<String, Boolean>> {
    @Override // ca.da.da.v.b
    public Pair<String, Boolean> a(s sVar) throws Exception {
        s sVar2 = (s) ZeusTransformUtils.preCheckCast(sVar, s.class, "com.byted.broadcast.lite");
        if (sVar2 == null) {
            return null;
        }
        s.a.C0018a c0018a = (s.a.C0018a) ZeusTransformUtils.preCheckCast(sVar2, s.a.C0018a.class, "com.byted.broadcast.lite");
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            c0018a.f428a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            obtain2.recycle();
            obtain.recycle();
            obtain = Parcel.obtain();
            obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                c0018a.f428a.transact(2, obtain, obtain2, 0);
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

    @Override // ca.da.da.v.b
    public s a(IBinder iBinder) {
        return s.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
    }
}
