package android.adservices.customaudience;

import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudienceOverrideCallback;
import android.adservices.customaudience.FetchAndJoinCustomAudienceCallback;
import android.adservices.customaudience.ICustomAudienceCallback;
import android.adservices.customaudience.ScheduleCustomAudienceUpdateCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface ICustomAudienceService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.customaudience.ICustomAudienceService";

    void fetchAndJoinCustomAudience(FetchAndJoinCustomAudienceInput fetchAndJoinCustomAudienceInput, FetchAndJoinCustomAudienceCallback fetchAndJoinCustomAudienceCallback) throws RemoteException;

    void joinCustomAudience(CustomAudience customAudience, String str, ICustomAudienceCallback iCustomAudienceCallback) throws RemoteException;

    void leaveCustomAudience(String str, AdTechIdentifier adTechIdentifier, String str2, ICustomAudienceCallback iCustomAudienceCallback) throws RemoteException;

    void overrideCustomAudienceRemoteInfo(String str, AdTechIdentifier adTechIdentifier, String str2, String str3, long j, AdSelectionSignals adSelectionSignals, CustomAudienceOverrideCallback customAudienceOverrideCallback) throws RemoteException;

    void removeCustomAudienceRemoteInfoOverride(String str, AdTechIdentifier adTechIdentifier, String str2, CustomAudienceOverrideCallback customAudienceOverrideCallback) throws RemoteException;

    void resetAllCustomAudienceOverrides(CustomAudienceOverrideCallback customAudienceOverrideCallback) throws RemoteException;

    void scheduleCustomAudienceUpdate(ScheduleCustomAudienceUpdateInput scheduleCustomAudienceUpdateInput, ScheduleCustomAudienceUpdateCallback scheduleCustomAudienceUpdateCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements ICustomAudienceService {
        @Override // android.adservices.customaudience.ICustomAudienceService
        public void joinCustomAudience(CustomAudience customAudience, String ownerPackageName, ICustomAudienceCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void fetchAndJoinCustomAudience(FetchAndJoinCustomAudienceInput input, FetchAndJoinCustomAudienceCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void leaveCustomAudience(String ownerPackageName, AdTechIdentifier buyer, String name, ICustomAudienceCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void scheduleCustomAudienceUpdate(ScheduleCustomAudienceUpdateInput input, ScheduleCustomAudienceUpdateCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void overrideCustomAudienceRemoteInfo(String ownerPackageName, AdTechIdentifier buyer, String name, String biddingLogicJS, long biddingLogicJsVersion, AdSelectionSignals trustedBiddingData, CustomAudienceOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void removeCustomAudienceRemoteInfoOverride(String ownerPackageName, AdTechIdentifier buyer, String name, CustomAudienceOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.customaudience.ICustomAudienceService
        public void resetAllCustomAudienceOverrides(CustomAudienceOverrideCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements ICustomAudienceService {
        static final int TRANSACTION_fetchAndJoinCustomAudience = 2;
        static final int TRANSACTION_joinCustomAudience = 1;
        static final int TRANSACTION_leaveCustomAudience = 3;
        static final int TRANSACTION_overrideCustomAudienceRemoteInfo = 5;
        static final int TRANSACTION_removeCustomAudienceRemoteInfoOverride = 6;
        static final int TRANSACTION_resetAllCustomAudienceOverrides = 7;
        static final int TRANSACTION_scheduleCustomAudienceUpdate = 4;

        public Stub() {
            attachInterface(this, ICustomAudienceService.DESCRIPTOR);
        }

        public static ICustomAudienceService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICustomAudienceService.DESCRIPTOR);
            if (iin != null && (iin instanceof ICustomAudienceService)) {
                return (ICustomAudienceService) iin;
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
                    return "joinCustomAudience";
                case 2:
                    return "fetchAndJoinCustomAudience";
                case 3:
                    return "leaveCustomAudience";
                case 4:
                    return "scheduleCustomAudienceUpdate";
                case 5:
                    return "overrideCustomAudienceRemoteInfo";
                case 6:
                    return "removeCustomAudienceRemoteInfoOverride";
                case 7:
                    return "resetAllCustomAudienceOverrides";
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
                data.enforceInterface(ICustomAudienceService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICustomAudienceService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    CustomAudience _arg0 = (CustomAudience) data.readTypedObject(CustomAudience.CREATOR);
                    String _arg1 = data.readString();
                    ICustomAudienceCallback _arg2 = ICustomAudienceCallback.Stub.asInterface(data.readStrongBinder());
                    joinCustomAudience(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    FetchAndJoinCustomAudienceInput _arg02 = (FetchAndJoinCustomAudienceInput) data.readTypedObject(FetchAndJoinCustomAudienceInput.CREATOR);
                    FetchAndJoinCustomAudienceCallback _arg12 = FetchAndJoinCustomAudienceCallback.Stub.asInterface(data.readStrongBinder());
                    fetchAndJoinCustomAudience(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    AdTechIdentifier _arg13 = (AdTechIdentifier) data.readTypedObject(AdTechIdentifier.CREATOR);
                    String _arg22 = data.readString();
                    ICustomAudienceCallback _arg3 = ICustomAudienceCallback.Stub.asInterface(data.readStrongBinder());
                    leaveCustomAudience(_arg03, _arg13, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 4:
                    ScheduleCustomAudienceUpdateInput _arg04 = (ScheduleCustomAudienceUpdateInput) data.readTypedObject(ScheduleCustomAudienceUpdateInput.CREATOR);
                    ScheduleCustomAudienceUpdateCallback _arg14 = ScheduleCustomAudienceUpdateCallback.Stub.asInterface(data.readStrongBinder());
                    scheduleCustomAudienceUpdate(_arg04, _arg14);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    AdTechIdentifier _arg15 = (AdTechIdentifier) data.readTypedObject(AdTechIdentifier.CREATOR);
                    String _arg23 = data.readString();
                    String _arg32 = data.readString();
                    long _arg4 = data.readLong();
                    AdSelectionSignals _arg5 = (AdSelectionSignals) data.readTypedObject(AdSelectionSignals.CREATOR);
                    CustomAudienceOverrideCallback _arg6 = CustomAudienceOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    overrideCustomAudienceRemoteInfo(_arg05, _arg15, _arg23, _arg32, _arg4, _arg5, _arg6);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    AdTechIdentifier _arg16 = (AdTechIdentifier) data.readTypedObject(AdTechIdentifier.CREATOR);
                    String _arg24 = data.readString();
                    CustomAudienceOverrideCallback _arg33 = CustomAudienceOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    removeCustomAudienceRemoteInfoOverride(_arg06, _arg16, _arg24, _arg33);
                    reply.writeNoException();
                    return true;
                case 7:
                    CustomAudienceOverrideCallback _arg07 = CustomAudienceOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    resetAllCustomAudienceOverrides(_arg07);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements ICustomAudienceService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICustomAudienceService.DESCRIPTOR;
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void joinCustomAudience(CustomAudience customAudience, String ownerPackageName, ICustomAudienceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeTypedObject(customAudience, 0);
                    _data.writeString(ownerPackageName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void fetchAndJoinCustomAudience(FetchAndJoinCustomAudienceInput input, FetchAndJoinCustomAudienceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeTypedObject(input, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void leaveCustomAudience(String ownerPackageName, AdTechIdentifier buyer, String name, ICustomAudienceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeString(ownerPackageName);
                    _data.writeTypedObject(buyer, 0);
                    _data.writeString(name);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void scheduleCustomAudienceUpdate(ScheduleCustomAudienceUpdateInput input, ScheduleCustomAudienceUpdateCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeTypedObject(input, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void overrideCustomAudienceRemoteInfo(String ownerPackageName, AdTechIdentifier buyer, String name, String biddingLogicJS, long biddingLogicJsVersion, AdSelectionSignals trustedBiddingData, CustomAudienceOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeString(ownerPackageName);
                    _data.writeTypedObject(buyer, 0);
                    _data.writeString(name);
                    _data.writeString(biddingLogicJS);
                    _data.writeLong(biddingLogicJsVersion);
                    _data.writeTypedObject(trustedBiddingData, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void removeCustomAudienceRemoteInfoOverride(String ownerPackageName, AdTechIdentifier buyer, String name, CustomAudienceOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeString(ownerPackageName);
                    _data.writeTypedObject(buyer, 0);
                    _data.writeString(name);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.customaudience.ICustomAudienceService
            public void resetAllCustomAudienceOverrides(CustomAudienceOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICustomAudienceService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 6;
        }
    }
}
