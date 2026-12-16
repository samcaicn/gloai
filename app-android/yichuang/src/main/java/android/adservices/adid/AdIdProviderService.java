package android.adservices.adid;

import android.adservices.adid.GetAdIdResult;
import android.adservices.adid.IAdIdProviderService;
import android.annotation.SystemApi;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.io.IOException;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public abstract class AdIdProviderService extends Service {
    public static final String SERVICE_INTERFACE = "android.adservices.adid.AdIdProviderService";
    private final IAdIdProviderService mInterface = new IAdIdProviderService.Stub() { // from class: android.adservices.adid.AdIdProviderService.1
        @Override // android.adservices.adid.IAdIdProviderService
        public void getAdIdProvider(int appUID, String packageName, IGetAdIdProviderCallback resultCallback) throws RemoteException {
            try {
                AdId adId = AdIdProviderService.this.onGetAdId(appUID, packageName);
                GetAdIdResult adIdInternal = new GetAdIdResult.Builder().setStatusCode(0).setErrorMessage("").setAdId(adId.getAdId()).setLatEnabled(adId.isLimitAdTrackingEnabled()).build();
                resultCallback.onResult(adIdInternal);
            } catch (Throwable e) {
                resultCallback.onError(e.getMessage());
            }
        }
    };

    public abstract AdId onGetAdId(int i, String str) throws IOException;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mInterface.asBinder();
    }
}
