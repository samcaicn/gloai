package ca.da.da.ca;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IDeviceIdService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IInterface {

    /* compiled from: IDeviceIdService.java */
    /* renamed from: ca.da.da.ca.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractBinderC0014a extends Binder implements a {

        /* compiled from: IDeviceIdService.java */
        /* renamed from: ca.da.da.ca.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0015a implements a {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f403a;

            public C0015a(IBinder iBinder) {
                this.f403a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            public String a() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    this.f403a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f403a;
            }
        }

        public static a a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, a.class)) {
                return (a) ZeusTransformUtils.preCheckCast(queryLocalInterface, a.class, "com.byted.broadcast.lite");
            }
            return new C0015a(iBinder2);
        }
    }
}
