package com.bytedance.android.dy.saas.process.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.android.dy.saas.process.a.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IMessageInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface b extends IInterface {
    void a(Message message) throws RemoteException;

    void a(com.bytedance.android.dy.saas.process.a.a aVar) throws RemoteException;

    Message b(Message message) throws RemoteException;

    void b(com.bytedance.android.dy.saas.process.a.a aVar) throws RemoteException;

    /* compiled from: IMessageInterface.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends Binder implements b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, "com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
                a(a.AbstractBinderC0070a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
                b(a.AbstractBinderC0070a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface("com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
                a(parcel.readInt() != 0 ? (Message) ZeusTransformUtils.preCheckCast(Message.CREATOR.createFromParcel(parcel), Message.class, "com.byted.broadcast.lite") : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 4) {
                if (i == 1598968902) {
                    parcel2.writeString("com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.bytedance.android.dy.saas.process.aidl.IMessageInterface");
            Message b2 = b(parcel.readInt() != 0 ? (Message) ZeusTransformUtils.preCheckCast(Message.CREATOR.createFromParcel(parcel), Message.class, "com.byted.broadcast.lite") : null);
            parcel2.writeNoException();
            if (b2 != null) {
                parcel2.writeInt(1);
                b2.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }
}
