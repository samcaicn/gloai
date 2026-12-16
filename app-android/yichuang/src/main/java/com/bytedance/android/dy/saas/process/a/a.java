package com.bytedance.android.dy.saas.process.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IDataChangeListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IInterface {
    void a(Message message) throws RemoteException;

    /* compiled from: IDataChangeListener.java */
    /* renamed from: com.bytedance.android.dy.saas.process.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractBinderC0070a extends Binder implements a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static a a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.bytedance.android.dy.saas.process.aidl.IDataChangeListener");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, a.class)) {
                return (a) ZeusTransformUtils.preCheckCast(queryLocalInterface, a.class, "com.byted.broadcast.lite");
            }
            return new C0071a(iBinder2);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.android.dy.saas.process.aidl.IDataChangeListener");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.android.dy.saas.process.aidl.IDataChangeListener");
            a(parcel.readInt() != 0 ? (Message) ZeusTransformUtils.preCheckCast(Message.CREATOR.createFromParcel(parcel), Message.class, "com.byted.broadcast.lite") : null);
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: IDataChangeListener.java */
        /* renamed from: com.bytedance.android.dy.saas.process.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0071a implements a {

            /* renamed from: a, reason: collision with root package name */
            public static a f2032a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f2033b;

            C0071a(IBinder iBinder) {
                this.f2033b = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2033b;
            }

            @Override // com.bytedance.android.dy.saas.process.a.a
            public void a(Message message) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.android.dy.saas.process.aidl.IDataChangeListener");
                    if (message != null) {
                        obtain.writeInt(1);
                        message.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.f2033b.transact(1, obtain, obtain2, 0) && AbstractBinderC0070a.a() != null) {
                        AbstractBinderC0070a.a().a(message);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static a a() {
            return C0071a.f2032a;
        }
    }
}
