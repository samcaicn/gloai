package android.bluetooth;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothPreferredAudioProfilesCallback extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.IBluetoothPreferredAudioProfilesCallback";

    void onPreferredAudioProfilesChanged(BluetoothDevice bluetoothDevice, Bundle bundle, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetoothPreferredAudioProfilesCallback {
        @Override // android.bluetooth.IBluetoothPreferredAudioProfilesCallback
        public void onPreferredAudioProfilesChanged(BluetoothDevice device, Bundle preferredAudioProfiles, int status) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothPreferredAudioProfilesCallback {
        static final int TRANSACTION_onPreferredAudioProfilesChanged = 1;

        public Stub() {
            attachInterface(this, IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR);
        }

        public static IBluetoothPreferredAudioProfilesCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothPreferredAudioProfilesCallback)) {
                return (IBluetoothPreferredAudioProfilesCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "onPreferredAudioProfilesChanged";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    Bundle _arg1 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onPreferredAudioProfilesChanged(_arg0, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IBluetoothPreferredAudioProfilesCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR;
            }

            @Override // android.bluetooth.IBluetoothPreferredAudioProfilesCallback
            public void onPreferredAudioProfilesChanged(BluetoothDevice device, Bundle preferredAudioProfiles, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothPreferredAudioProfilesCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(preferredAudioProfiles, 0);
                    _data.writeInt(status);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
