package yu.yu.yu;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import yu.yu.yu.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public interface a extends IInterface {

    /* renamed from: yu.yu.yu.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static abstract class AbstractBinderC0003a extends Binder implements a {

        /* renamed from: yu.yu.yu.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
        public static class C0004a implements a {
            public IBinder a;

            public C0004a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // yu.yu.yu.a
            public int a(String str, b bVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.baidu.reportlib.IAIDLReport");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(bVar.asBinder());
                    this.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public AbstractBinderC0003a() {
            attachInterface(this, "com.baidu.reportlib.IAIDLReport");
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.baidu.reportlib.IAIDLReport");
            if (queryLocalInterface != null && (queryLocalInterface instanceof a)) {
                return (a) queryLocalInterface;
            }
            return new C0004a(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.baidu.reportlib.IAIDLReport");
                return true;
            }
            parcel.enforceInterface("com.baidu.reportlib.IAIDLReport");
            int a = a(parcel.readString(), b.a.a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeInt(a);
            return true;
        }
    }

    int a(String str, b bVar);
}
