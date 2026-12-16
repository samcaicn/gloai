package com.android.server.pm;

import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.UserHandle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusLauncherAppsManager extends IInterface {
    public static final String DESCRIPTOR = "com.android.server.pm.IOplusLauncherAppsManager";

    ShortcutInfo getShortcuts(String str, List<String> list, UserHandle userHandle) throws RemoteException;

    void startShortcut(String str, String str2, Rect rect, Bundle bundle, UserHandle userHandle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusLauncherAppsManager {
        @Override // com.android.server.pm.IOplusLauncherAppsManager
        public void startShortcut(String packageName, String shortcutId, Rect sourceBounds, Bundle startActivityOptions, UserHandle user) throws RemoteException {
        }

        @Override // com.android.server.pm.IOplusLauncherAppsManager
        public ShortcutInfo getShortcuts(String packageName, List<String> shortcutIds, UserHandle user) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusLauncherAppsManager {
        static final int TRANSACTION_getShortcuts = 2;
        static final int TRANSACTION_startShortcut = 1;

        public Stub() {
            attachInterface(this, IOplusLauncherAppsManager.DESCRIPTOR);
        }

        public static IOplusLauncherAppsManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusLauncherAppsManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusLauncherAppsManager)) {
                return (IOplusLauncherAppsManager) iin;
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
                    return "startShortcut";
                case 2:
                    return "getShortcuts";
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
                data.enforceInterface(IOplusLauncherAppsManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusLauncherAppsManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    Rect _arg2 = (Rect) data.readTypedObject(Rect.CREATOR);
                    Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    UserHandle _arg4 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    startShortcut(_arg0, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    List<String> _arg12 = data.createStringArrayList();
                    UserHandle _arg22 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    ShortcutInfo _result = getShortcuts(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusLauncherAppsManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusLauncherAppsManager.DESCRIPTOR;
            }

            @Override // com.android.server.pm.IOplusLauncherAppsManager
            public void startShortcut(String packageName, String shortcutId, Rect sourceBounds, Bundle startActivityOptions, UserHandle user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLauncherAppsManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(shortcutId);
                    _data.writeTypedObject(sourceBounds, 0);
                    _data.writeTypedObject(startActivityOptions, 0);
                    _data.writeTypedObject(user, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.server.pm.IOplusLauncherAppsManager
            public ShortcutInfo getShortcuts(String packageName, List<String> shortcutIds, UserHandle user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLauncherAppsManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStringList(shortcutIds);
                    _data.writeTypedObject(user, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    ShortcutInfo _result = (ShortcutInfo) _reply.readTypedObject(ShortcutInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
