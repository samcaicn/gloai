package android.adservices.adid;

import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.OutcomeReceiverConverter;
import android.content.Context;
import android.os.Build;
import android.os.OutcomeReceiver;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdIdManager {
    public static final String ADID_SERVICE = "adid_service";
    static final String EMPTY_SDK = "";
    private final AdIdCompatibleManager mImpl;

    public static AdIdManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (AdIdManager) context.getSystemService(AdIdManager.class);
        }
        return new AdIdManager(context);
    }

    public AdIdManager(Context context) {
        this.mImpl = new AdIdCompatibleManager(context);
    }

    public AdIdManager initialize(Context context) {
        this.mImpl.initialize(context);
        return this;
    }

    public void getAdId(Executor executor, OutcomeReceiver<AdId, Exception> callback) {
        this.mImpl.getAdId(executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void getAdId(Executor executor, AdServicesOutcomeReceiver<AdId, Exception> callback) {
        this.mImpl.getAdId(executor, callback);
    }

    public void unbindFromService() {
        this.mImpl.unbindFromService();
    }
}
