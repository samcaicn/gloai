package android.adservices.cobalt;

import android.adservices.cobalt.IAdServicesCobaltUploadService;
import android.annotation.SystemApi;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public abstract class AdServicesCobaltUploadService extends Service {
    public static final String SERVICE_INTERFACE = "android.adservices.cobalt.AdServicesCobaltUploadService";
    private final IAdServicesCobaltUploadService mInterface = new IAdServicesCobaltUploadService.Stub() { // from class: android.adservices.cobalt.AdServicesCobaltUploadService.1
        @Override // android.adservices.cobalt.IAdServicesCobaltUploadService
        public void uploadEncryptedCobaltEnvelope(EncryptedCobaltEnvelopeParams params) {
            AdServicesCobaltUploadService.this.onUploadEncryptedCobaltEnvelope(params);
        }
    };

    public abstract void onUploadEncryptedCobaltEnvelope(EncryptedCobaltEnvelopeParams encryptedCobaltEnvelopeParams);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mInterface.asBinder();
    }
}
