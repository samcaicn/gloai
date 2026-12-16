package android.adservices.extdata;

import android.adservices.extdata.IAdServicesExtDataStorageService;
import android.annotation.SystemApi;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public abstract class AdServicesExtDataStorageService extends Service {
    public static final int FIELD_IS_ADULT_ACCOUNT = 3;
    public static final int FIELD_IS_MEASUREMENT_CONSENTED = 1;
    public static final int FIELD_IS_NOTIFICATION_DISPLAYED = 0;
    public static final int FIELD_IS_U18_ACCOUNT = 2;
    public static final int FIELD_MANUAL_INTERACTION_WITH_CONSENT_STATUS = 4;
    public static final int FIELD_MEASUREMENT_ROLLBACK_APEX_VERSION = 5;
    public static final String SERVICE_INTERFACE = "android.adservices.extdata.AdServicesExtDataStorageService";
    private final IAdServicesExtDataStorageService mInterface = new IAdServicesExtDataStorageService.Stub() { // from class: android.adservices.extdata.AdServicesExtDataStorageService.1
        @Override // android.adservices.extdata.IAdServicesExtDataStorageService
        public void getAdServicesExtData(IGetAdServicesExtDataCallback callback) throws RemoteException {
            Objects.requireNonNull(callback);
            callback.onError("AdServicesExtDataStorageService is not implemented.");
        }

        @Override // android.adservices.extdata.IAdServicesExtDataStorageService
        public void putAdServicesExtData(AdServicesExtDataParams params, int[] adServicesExtDataFields, IGetAdServicesExtDataCallback callback) throws RemoteException {
            Objects.requireNonNull(params);
            Objects.requireNonNull(adServicesExtDataFields);
            Objects.requireNonNull(callback);
            callback.onError("AdServicesExtDataStorageService is not implemented.");
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface AdServicesExtDataFieldId {
    }

    public abstract AdServicesExtDataParams onGetAdServicesExtData();

    public abstract void onPutAdServicesExtData(AdServicesExtDataParams adServicesExtDataParams, int[] iArr);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mInterface.asBinder();
    }
}
