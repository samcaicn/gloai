package android.adservices.appsetid;

import android.adservices.appsetid.GetAppSetIdResult;
import android.adservices.appsetid.IAppSetIdProviderService;
import android.annotation.SystemApi;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.io.IOException;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public abstract class AppSetIdProviderService extends Service {
    public static final String SERVICE_INTERFACE = "android.adservices.appsetid.AppSetIdProviderService";
    private final IAppSetIdProviderService mInterface = new IAppSetIdProviderService.Stub() { // from class: android.adservices.appsetid.AppSetIdProviderService.1
        @Override // android.adservices.appsetid.IAppSetIdProviderService
        public void getAppSetId(int appUID, String packageName, IGetAppSetIdProviderCallback resultCallback) throws RemoteException {
            try {
                AppSetId appsetId = AppSetIdProviderService.this.onGetAppSetId(appUID, packageName);
                GetAppSetIdResult appsetIdInternal = new GetAppSetIdResult.Builder().setStatusCode(0).setErrorMessage("").setAppSetId(appsetId.getId()).setAppSetIdScope(appsetId.getScope()).build();
                resultCallback.onResult(appsetIdInternal);
            } catch (Throwable e) {
                resultCallback.onError(e.getMessage());
            }
        }
    };

    public abstract AppSetId onGetAppSetId(int i, String str) throws IOException;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mInterface.asBinder();
    }
}
