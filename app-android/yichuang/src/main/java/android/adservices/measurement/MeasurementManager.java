package android.adservices.measurement;

import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.OutcomeReceiverConverter;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import android.view.InputEvent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class MeasurementManager {
    public static final int MEASUREMENT_API_STATE_DISABLED = 0;
    public static final int MEASUREMENT_API_STATE_ENABLED = 1;
    public static final String MEASUREMENT_SERVICE = "measurement_service";
    private MeasurementCompatibleManager mImpl;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface MeasurementApiState {
    }

    public static MeasurementManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (MeasurementManager) context.getSystemService(MeasurementManager.class);
        }
        return new MeasurementManager(context);
    }

    public MeasurementManager(Context context) {
        initialize(context);
    }

    public MeasurementManager(MeasurementCompatibleManager compatibleManager) {
        Objects.requireNonNull(compatibleManager);
        this.mImpl = compatibleManager;
    }

    public MeasurementManager initialize(Context context) {
        this.mImpl = MeasurementCompatibleManager.get(context);
        return this;
    }

    public void registerSource(Uri attributionSource, InputEvent inputEvent, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerSource(attributionSource, inputEvent, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void registerSource(Uri attributionSource, InputEvent inputEvent, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerSource(attributionSource, inputEvent, executor, callback);
    }

    public void registerSource(SourceRegistrationRequest request, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerSource(request, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void registerSource(SourceRegistrationRequest request, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerSource(request, executor, callback);
    }

    public void registerWebSource(WebSourceRegistrationRequest request, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerWebSource(request, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void registerWebSource(WebSourceRegistrationRequest request, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerWebSource(request, executor, callback);
    }

    public void registerWebTrigger(WebTriggerRegistrationRequest request, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerWebTrigger(request, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void registerWebTrigger(WebTriggerRegistrationRequest request, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerWebTrigger(request, executor, callback);
    }

    public void registerTrigger(Uri trigger, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerTrigger(trigger, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void registerTrigger(Uri trigger, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.registerTrigger(trigger, executor, callback);
    }

    public void deleteRegistrations(DeletionRequest deletionRequest, Executor executor, OutcomeReceiver<Object, Exception> callback) {
        this.mImpl.deleteRegistrations(deletionRequest, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void deleteRegistrations(DeletionRequest deletionRequest, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        this.mImpl.deleteRegistrations(deletionRequest, executor, callback);
    }

    public void getMeasurementApiStatus(Executor executor, OutcomeReceiver<Integer, Exception> callback) {
        this.mImpl.getMeasurementApiStatus(executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    public void getMeasurementApiStatus(Executor executor, AdServicesOutcomeReceiver<Integer, Exception> callback) {
        this.mImpl.getMeasurementApiStatus(executor, callback);
    }

    public void unbindFromService() {
        this.mImpl.unbindFromService();
    }
}
