package android.adservices.adselection;

import android.adservices.adselection.AdSelectionCallback;
import android.adservices.adselection.AdSelectionOverrideCallback;
import android.adservices.adselection.GetAdSelectionDataCallback;
import android.adservices.adselection.PersistAdSelectionResultCallback;
import android.adservices.adselection.ReportImpressionCallback;
import android.adservices.adselection.ReportInteractionCallback;
import android.adservices.adselection.SetAppInstallAdvertisersCallback;
import android.adservices.adselection.UpdateAdCounterHistogramCallback;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.CallerMetadata;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface AdSelectionService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.adselection.AdSelectionService";

    void getAdSelectionData(GetAdSelectionDataInput getAdSelectionDataInput, CallerMetadata callerMetadata, GetAdSelectionDataCallback getAdSelectionDataCallback) throws RemoteException;

    void overrideAdSelectionConfigRemoteInfo(AdSelectionConfig adSelectionConfig, String str, AdSelectionSignals adSelectionSignals, PerBuyerDecisionLogic perBuyerDecisionLogic, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void overrideAdSelectionFromOutcomesConfigRemoteInfo(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, String str, AdSelectionSignals adSelectionSignals, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void persistAdSelectionResult(PersistAdSelectionResultInput persistAdSelectionResultInput, CallerMetadata callerMetadata, PersistAdSelectionResultCallback persistAdSelectionResultCallback) throws RemoteException;

    void removeAdCounterHistogramOverride(RemoveAdCounterHistogramOverrideInput removeAdCounterHistogramOverrideInput, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void removeAdSelectionConfigRemoteInfoOverride(AdSelectionConfig adSelectionConfig, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void removeAdSelectionFromOutcomesConfigRemoteInfoOverride(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void reportImpression(ReportImpressionInput reportImpressionInput, ReportImpressionCallback reportImpressionCallback) throws RemoteException;

    void reportInteraction(ReportInteractionInput reportInteractionInput, ReportInteractionCallback reportInteractionCallback) throws RemoteException;

    void resetAllAdCounterHistogramOverrides(AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void resetAllAdSelectionConfigRemoteOverrides(AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void resetAllAdSelectionFromOutcomesConfigRemoteOverrides(AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void selectAds(AdSelectionInput adSelectionInput, CallerMetadata callerMetadata, AdSelectionCallback adSelectionCallback) throws RemoteException;

    void selectAdsFromOutcomes(AdSelectionFromOutcomesInput adSelectionFromOutcomesInput, CallerMetadata callerMetadata, AdSelectionCallback adSelectionCallback) throws RemoteException;

    void setAdCounterHistogramOverride(SetAdCounterHistogramOverrideInput setAdCounterHistogramOverrideInput, AdSelectionOverrideCallback adSelectionOverrideCallback) throws RemoteException;

    void setAppInstallAdvertisers(SetAppInstallAdvertisersInput setAppInstallAdvertisersInput, SetAppInstallAdvertisersCallback setAppInstallAdvertisersCallback) throws RemoteException;

    void updateAdCounterHistogram(UpdateAdCounterHistogramInput updateAdCounterHistogramInput, UpdateAdCounterHistogramCallback updateAdCounterHistogramCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements AdSelectionService {
        @Override // android.adservices.adselection.AdSelectionService
        public void getAdSelectionData(GetAdSelectionDataInput request, CallerMetadata callerMetadata, GetAdSelectionDataCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void persistAdSelectionResult(PersistAdSelectionResultInput request, CallerMetadata callerMetadata, PersistAdSelectionResultCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void selectAds(AdSelectionInput request, CallerMetadata callerMetadata, AdSelectionCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void selectAdsFromOutcomes(AdSelectionFromOutcomesInput inputParams, CallerMetadata callerMetadata, AdSelectionCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void reportImpression(ReportImpressionInput request, ReportImpressionCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void reportInteraction(ReportInteractionInput inputParams, ReportInteractionCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void updateAdCounterHistogram(UpdateAdCounterHistogramInput inputParams, UpdateAdCounterHistogramCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void overrideAdSelectionConfigRemoteInfo(AdSelectionConfig adSelectionConfig, String decisionLogicJS, AdSelectionSignals trustedScoringSignals, PerBuyerDecisionLogic perBuyerDecisionLogic, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void setAppInstallAdvertisers(SetAppInstallAdvertisersInput request, SetAppInstallAdvertisersCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void removeAdSelectionConfigRemoteInfoOverride(AdSelectionConfig adSelectionConfig, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void resetAllAdSelectionConfigRemoteOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void overrideAdSelectionFromOutcomesConfigRemoteInfo(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, String selectionLogicJs, AdSelectionSignals selectionSignals, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void removeAdSelectionFromOutcomesConfigRemoteInfoOverride(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void resetAllAdSelectionFromOutcomesConfigRemoteOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void setAdCounterHistogramOverride(SetAdCounterHistogramOverrideInput inputParams, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void removeAdCounterHistogramOverride(RemoveAdCounterHistogramOverrideInput inputParams, AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.adservices.adselection.AdSelectionService
        public void resetAllAdCounterHistogramOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements AdSelectionService {
        static final int TRANSACTION_getAdSelectionData = 1;
        static final int TRANSACTION_overrideAdSelectionConfigRemoteInfo = 8;
        static final int TRANSACTION_overrideAdSelectionFromOutcomesConfigRemoteInfo = 12;
        static final int TRANSACTION_persistAdSelectionResult = 2;
        static final int TRANSACTION_removeAdCounterHistogramOverride = 16;
        static final int TRANSACTION_removeAdSelectionConfigRemoteInfoOverride = 10;
        static final int TRANSACTION_removeAdSelectionFromOutcomesConfigRemoteInfoOverride = 13;
        static final int TRANSACTION_reportImpression = 5;
        static final int TRANSACTION_reportInteraction = 6;
        static final int TRANSACTION_resetAllAdCounterHistogramOverrides = 17;
        static final int TRANSACTION_resetAllAdSelectionConfigRemoteOverrides = 11;
        static final int TRANSACTION_resetAllAdSelectionFromOutcomesConfigRemoteOverrides = 14;
        static final int TRANSACTION_selectAds = 3;
        static final int TRANSACTION_selectAdsFromOutcomes = 4;
        static final int TRANSACTION_setAdCounterHistogramOverride = 15;
        static final int TRANSACTION_setAppInstallAdvertisers = 9;
        static final int TRANSACTION_updateAdCounterHistogram = 7;

        public Stub() {
            attachInterface(this, AdSelectionService.DESCRIPTOR);
        }

        public static AdSelectionService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(AdSelectionService.DESCRIPTOR);
            if (iin != null && (iin instanceof AdSelectionService)) {
                return (AdSelectionService) iin;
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
                    return "getAdSelectionData";
                case 2:
                    return "persistAdSelectionResult";
                case 3:
                    return "selectAds";
                case 4:
                    return "selectAdsFromOutcomes";
                case 5:
                    return "reportImpression";
                case 6:
                    return "reportInteraction";
                case 7:
                    return "updateAdCounterHistogram";
                case 8:
                    return "overrideAdSelectionConfigRemoteInfo";
                case 9:
                    return "setAppInstallAdvertisers";
                case 10:
                    return "removeAdSelectionConfigRemoteInfoOverride";
                case 11:
                    return "resetAllAdSelectionConfigRemoteOverrides";
                case 12:
                    return "overrideAdSelectionFromOutcomesConfigRemoteInfo";
                case 13:
                    return "removeAdSelectionFromOutcomesConfigRemoteInfoOverride";
                case 14:
                    return "resetAllAdSelectionFromOutcomesConfigRemoteOverrides";
                case 15:
                    return "setAdCounterHistogramOverride";
                case 16:
                    return "removeAdCounterHistogramOverride";
                case 17:
                    return "resetAllAdCounterHistogramOverrides";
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
                data.enforceInterface(AdSelectionService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(AdSelectionService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAdSelectionDataInput _arg0 = (GetAdSelectionDataInput) data.readTypedObject(GetAdSelectionDataInput.CREATOR);
                    CallerMetadata _arg1 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    GetAdSelectionDataCallback _arg2 = GetAdSelectionDataCallback.Stub.asInterface(data.readStrongBinder());
                    getAdSelectionData(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    PersistAdSelectionResultInput _arg02 = (PersistAdSelectionResultInput) data.readTypedObject(PersistAdSelectionResultInput.CREATOR);
                    CallerMetadata _arg12 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    PersistAdSelectionResultCallback _arg22 = PersistAdSelectionResultCallback.Stub.asInterface(data.readStrongBinder());
                    persistAdSelectionResult(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 3:
                    AdSelectionInput _arg03 = (AdSelectionInput) data.readTypedObject(AdSelectionInput.CREATOR);
                    CallerMetadata _arg13 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    AdSelectionCallback _arg23 = AdSelectionCallback.Stub.asInterface(data.readStrongBinder());
                    selectAds(_arg03, _arg13, _arg23);
                    reply.writeNoException();
                    return true;
                case 4:
                    AdSelectionFromOutcomesInput _arg04 = (AdSelectionFromOutcomesInput) data.readTypedObject(AdSelectionFromOutcomesInput.CREATOR);
                    CallerMetadata _arg14 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    AdSelectionCallback _arg24 = AdSelectionCallback.Stub.asInterface(data.readStrongBinder());
                    selectAdsFromOutcomes(_arg04, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 5:
                    ReportImpressionInput _arg05 = (ReportImpressionInput) data.readTypedObject(ReportImpressionInput.CREATOR);
                    ReportImpressionCallback _arg15 = ReportImpressionCallback.Stub.asInterface(data.readStrongBinder());
                    reportImpression(_arg05, _arg15);
                    reply.writeNoException();
                    return true;
                case 6:
                    ReportInteractionInput _arg06 = (ReportInteractionInput) data.readTypedObject(ReportInteractionInput.CREATOR);
                    ReportInteractionCallback _arg16 = ReportInteractionCallback.Stub.asInterface(data.readStrongBinder());
                    reportInteraction(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    UpdateAdCounterHistogramInput _arg07 = (UpdateAdCounterHistogramInput) data.readTypedObject(UpdateAdCounterHistogramInput.CREATOR);
                    UpdateAdCounterHistogramCallback _arg17 = UpdateAdCounterHistogramCallback.Stub.asInterface(data.readStrongBinder());
                    updateAdCounterHistogram(_arg07, _arg17);
                    reply.writeNoException();
                    return true;
                case 8:
                    AdSelectionConfig _arg08 = (AdSelectionConfig) data.readTypedObject(AdSelectionConfig.CREATOR);
                    String _arg18 = data.readString();
                    AdSelectionSignals _arg25 = (AdSelectionSignals) data.readTypedObject(AdSelectionSignals.CREATOR);
                    PerBuyerDecisionLogic _arg3 = (PerBuyerDecisionLogic) data.readTypedObject(PerBuyerDecisionLogic.CREATOR);
                    AdSelectionOverrideCallback _arg4 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    overrideAdSelectionConfigRemoteInfo(_arg08, _arg18, _arg25, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 9:
                    SetAppInstallAdvertisersInput _arg09 = (SetAppInstallAdvertisersInput) data.readTypedObject(SetAppInstallAdvertisersInput.CREATOR);
                    SetAppInstallAdvertisersCallback _arg19 = SetAppInstallAdvertisersCallback.Stub.asInterface(data.readStrongBinder());
                    setAppInstallAdvertisers(_arg09, _arg19);
                    reply.writeNoException();
                    return true;
                case 10:
                    AdSelectionConfig _arg010 = (AdSelectionConfig) data.readTypedObject(AdSelectionConfig.CREATOR);
                    AdSelectionOverrideCallback _arg110 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    removeAdSelectionConfigRemoteInfoOverride(_arg010, _arg110);
                    reply.writeNoException();
                    return true;
                case 11:
                    AdSelectionOverrideCallback _arg011 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    resetAllAdSelectionConfigRemoteOverrides(_arg011);
                    reply.writeNoException();
                    return true;
                case 12:
                    AdSelectionFromOutcomesConfig _arg012 = (AdSelectionFromOutcomesConfig) data.readTypedObject(AdSelectionFromOutcomesConfig.CREATOR);
                    String _arg111 = data.readString();
                    AdSelectionSignals _arg26 = (AdSelectionSignals) data.readTypedObject(AdSelectionSignals.CREATOR);
                    AdSelectionOverrideCallback _arg32 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    overrideAdSelectionFromOutcomesConfigRemoteInfo(_arg012, _arg111, _arg26, _arg32);
                    reply.writeNoException();
                    return true;
                case 13:
                    AdSelectionFromOutcomesConfig _arg013 = (AdSelectionFromOutcomesConfig) data.readTypedObject(AdSelectionFromOutcomesConfig.CREATOR);
                    AdSelectionOverrideCallback _arg112 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    removeAdSelectionFromOutcomesConfigRemoteInfoOverride(_arg013, _arg112);
                    reply.writeNoException();
                    return true;
                case 14:
                    AdSelectionOverrideCallback _arg014 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    resetAllAdSelectionFromOutcomesConfigRemoteOverrides(_arg014);
                    reply.writeNoException();
                    return true;
                case 15:
                    SetAdCounterHistogramOverrideInput _arg015 = (SetAdCounterHistogramOverrideInput) data.readTypedObject(SetAdCounterHistogramOverrideInput.CREATOR);
                    AdSelectionOverrideCallback _arg113 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    setAdCounterHistogramOverride(_arg015, _arg113);
                    reply.writeNoException();
                    return true;
                case 16:
                    RemoveAdCounterHistogramOverrideInput _arg016 = (RemoveAdCounterHistogramOverrideInput) data.readTypedObject(RemoveAdCounterHistogramOverrideInput.CREATOR);
                    AdSelectionOverrideCallback _arg114 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    removeAdCounterHistogramOverride(_arg016, _arg114);
                    reply.writeNoException();
                    return true;
                case 17:
                    AdSelectionOverrideCallback _arg017 = AdSelectionOverrideCallback.Stub.asInterface(data.readStrongBinder());
                    resetAllAdCounterHistogramOverrides(_arg017);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements AdSelectionService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return AdSelectionService.DESCRIPTOR;
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void getAdSelectionData(GetAdSelectionDataInput request, CallerMetadata callerMetadata, GetAdSelectionDataCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void persistAdSelectionResult(PersistAdSelectionResultInput request, CallerMetadata callerMetadata, PersistAdSelectionResultCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void selectAds(AdSelectionInput request, CallerMetadata callerMetadata, AdSelectionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void selectAdsFromOutcomes(AdSelectionFromOutcomesInput inputParams, CallerMetadata callerMetadata, AdSelectionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(inputParams, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void reportImpression(ReportImpressionInput request, ReportImpressionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void reportInteraction(ReportInteractionInput inputParams, ReportInteractionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(inputParams, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void updateAdCounterHistogram(UpdateAdCounterHistogramInput inputParams, UpdateAdCounterHistogramCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(inputParams, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void overrideAdSelectionConfigRemoteInfo(AdSelectionConfig adSelectionConfig, String decisionLogicJS, AdSelectionSignals trustedScoringSignals, PerBuyerDecisionLogic perBuyerDecisionLogic, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(adSelectionConfig, 0);
                    _data.writeString(decisionLogicJS);
                    _data.writeTypedObject(trustedScoringSignals, 0);
                    _data.writeTypedObject(perBuyerDecisionLogic, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void setAppInstallAdvertisers(SetAppInstallAdvertisersInput request, SetAppInstallAdvertisersCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void removeAdSelectionConfigRemoteInfoOverride(AdSelectionConfig adSelectionConfig, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(adSelectionConfig, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void resetAllAdSelectionConfigRemoteOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void overrideAdSelectionFromOutcomesConfigRemoteInfo(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, String selectionLogicJs, AdSelectionSignals selectionSignals, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(adSelectionFromOutcomesConfig, 0);
                    _data.writeString(selectionLogicJs);
                    _data.writeTypedObject(selectionSignals, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void removeAdSelectionFromOutcomesConfigRemoteInfoOverride(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(adSelectionFromOutcomesConfig, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void resetAllAdSelectionFromOutcomesConfigRemoteOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void setAdCounterHistogramOverride(SetAdCounterHistogramOverrideInput inputParams, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(inputParams, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void removeAdCounterHistogramOverride(RemoveAdCounterHistogramOverrideInput inputParams, AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeTypedObject(inputParams, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.AdSelectionService
            public void resetAllAdCounterHistogramOverrides(AdSelectionOverrideCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(AdSelectionService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 16;
        }
    }
}
