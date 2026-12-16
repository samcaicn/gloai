package android.adservices.measurement;

import android.adservices.adid.AdId;
import android.adservices.adid.AdIdCompatibleManager;
import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.CallerMetadata;
import android.adservices.common.SandboxedSdkContextUtils;
import android.adservices.measurement.DeletionParam;
import android.adservices.measurement.IMeasurementApiStatusCallback;
import android.adservices.measurement.IMeasurementCallback;
import android.adservices.measurement.IMeasurementService;
import android.adservices.measurement.RegistrationRequest;
import android.adservices.measurement.SourceRegistrationRequestInternal;
import android.adservices.measurement.StatusParam;
import android.adservices.measurement.WebSourceRegistrationRequestInternal;
import android.adservices.measurement.WebTriggerRegistrationRequestInternal;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.InputEvent;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LogUtil;
import com.android.adservices.ServiceBinder;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class MeasurementCompatibleManager {
    private static final long AD_ID_TIMEOUT_MS = 400;
    private static final String DEBUG_API_WARNING_MESSAGE = "To enable debug api, include ACCESS_ADSERVICES_AD_ID permission and enable advertising ID under device settings";
    private final Executor mAdIdExecutor = Executors.newCachedThreadPool();
    private AdIdCompatibleManager mAdIdManager;
    private final Context mContext;
    private final ServiceBinder<IMeasurementService> mServiceBinder;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface MeasurementAdIdCallback {
        void onAdIdCallback(boolean z, String str);
    }

    public static MeasurementCompatibleManager get(Context context) {
        return new MeasurementCompatibleManager(context);
    }

    public static MeasurementCompatibleManager get(Context context, AdIdCompatibleManager adIdManager) {
        MeasurementCompatibleManager measurementManager = get(context);
        measurementManager.mAdIdManager = adIdManager;
        return measurementManager;
    }

    private MeasurementCompatibleManager(Context context) {
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_MEASUREMENT_SERVICE, new Function() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IMeasurementService.Stub.asInterface((IBinder) obj);
            }
        });
        this.mAdIdManager = new AdIdCompatibleManager(context);
    }

    public IMeasurementService getService() throws IllegalStateException {
        IMeasurementService service = this.mServiceBinder.getService();
        if (service == null) {
            throw new IllegalStateException("Unable to find the service");
        }
        return service;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAdIdPermissionEnabled(AdId adId) {
        return !AdId.ZERO_OUT.equals(adId.getAdId());
    }

    private void register(RegistrationRequest registrationRequest, IMeasurementService service, Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(registrationRequest);
        requireExecutorForCallback(executor, callback);
        String registrationType = "source";
        if (registrationRequest.getRegistrationType() == 2) {
            registrationType = "trigger";
        }
        LogUtil.d("Registering " + registrationType);
        try {
            service.register(registrationRequest, generateCallerMetadataWithCurrentTime(), new AnonymousClass1(callback, executor));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            if (callback != null) {
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(new IllegalStateException(e));
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass1 extends IMeasurementCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(AdServicesOutcomeReceiver adServicesOutcomeReceiver, Executor executor) {
            this.val$callback = adServicesOutcomeReceiver;
            this.val$executor = executor;
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onResult(new Object());
                    }
                });
            }
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(final MeasurementErrorResponse failureParcel) {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
                    }
                });
            }
        }
    }

    public void registerSource(Uri attributionSource, InputEvent inputEvent, final Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(attributionSource);
        requireExecutorForCallback(executor, callback);
        final IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
        } else {
            final RegistrationRequest.Builder builder = new RegistrationRequest.Builder(1, attributionSource, getAppPackageName(), getSdkPackageName()).setRequestTime(SystemClock.uptimeMillis()).setInputEvent(inputEvent);
            getAdId(new MeasurementAdIdCallback() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda3
                @Override // android.adservices.measurement.MeasurementCompatibleManager.MeasurementAdIdCallback
                public final void onAdIdCallback(boolean z, String str) {
                    MeasurementCompatibleManager.this.lambda$registerSource$1(builder, service, executor, callback, z, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerSource$1(RegistrationRequest.Builder builder, IMeasurementService service, Executor executor, AdServicesOutcomeReceiver callback, boolean isAdIdEnabled, String adIdValue) {
        register(builder.setAdIdPermissionGranted(isAdIdEnabled).setAdIdValue(adIdValue).build(), service, executor, callback);
    }

    public void registerSource(SourceRegistrationRequest request, final Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(request);
        requireExecutorForCallback(executor, callback);
        final IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
            return;
        }
        final CallerMetadata callerMetadata = generateCallerMetadataWithCurrentTime();
        final IMeasurementCallback measurementCallback = new AnonymousClass2(callback, executor);
        final SourceRegistrationRequestInternal.Builder builder = new SourceRegistrationRequestInternal.Builder(request, getAppPackageName(), getSdkPackageName(), SystemClock.uptimeMillis());
        getAdId(new MeasurementAdIdCallback() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda2
            @Override // android.adservices.measurement.MeasurementCompatibleManager.MeasurementAdIdCallback
            public final void onAdIdCallback(boolean z, String str) {
                MeasurementCompatibleManager.lambda$registerSource$3(IMeasurementService.this, builder, callerMetadata, measurementCallback, callback, executor, z, str);
            }
        });
    }

    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass2 extends IMeasurementCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(AdServicesOutcomeReceiver adServicesOutcomeReceiver, Executor executor) {
            this.val$callback = adServicesOutcomeReceiver;
            this.val$executor = executor;
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onResult(new Object());
                    }
                });
            }
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(final MeasurementErrorResponse failureParcel) {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$registerSource$3(IMeasurementService service, SourceRegistrationRequestInternal.Builder builder, CallerMetadata callerMetadata, IMeasurementCallback measurementCallback, final AdServicesOutcomeReceiver callback, Executor executor, boolean isAdIdEnabled, String adIdValue) {
        try {
            LogUtil.d("Registering app sources");
            service.registerSource(builder.setAdIdValue(adIdValue).build(), callerMetadata, measurementCallback);
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            if (callback != null) {
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(new IllegalStateException(e));
                    }
                });
            }
        }
    }

    public void registerWebSource(WebSourceRegistrationRequest request, final Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(request);
        requireExecutorForCallback(executor, callback);
        final IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
            return;
        }
        final CallerMetadata callerMetadata = generateCallerMetadataWithCurrentTime();
        final IMeasurementCallback measurementCallback = new AnonymousClass3(callback, executor);
        final WebSourceRegistrationRequestInternal.Builder builder = new WebSourceRegistrationRequestInternal.Builder(request, getAppPackageName(), getSdkPackageName(), SystemClock.uptimeMillis());
        getAdId(new MeasurementAdIdCallback() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda15
            @Override // android.adservices.measurement.MeasurementCompatibleManager.MeasurementAdIdCallback
            public final void onAdIdCallback(boolean z, String str) {
                MeasurementCompatibleManager.this.lambda$registerWebSource$4(builder, service, executor, callerMetadata, measurementCallback, callback, z, str);
            }
        });
    }

    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass3 extends IMeasurementCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass3(AdServicesOutcomeReceiver adServicesOutcomeReceiver, Executor executor) {
            this.val$callback = adServicesOutcomeReceiver;
            this.val$executor = executor;
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$3$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onResult(new Object());
                    }
                });
            }
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(final MeasurementErrorResponse failureParcel) {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerWebSource$4(WebSourceRegistrationRequestInternal.Builder builder, IMeasurementService service, Executor executor, CallerMetadata callerMetadata, IMeasurementCallback measurementCallback, AdServicesOutcomeReceiver callback, boolean isAdIdEnabled, String adIdValue) {
        registerWebSourceWrapper(builder.setAdIdPermissionGranted(isAdIdEnabled).build(), service, executor, callerMetadata, measurementCallback, callback);
    }

    private void registerWebSourceWrapper(WebSourceRegistrationRequestInternal request, IMeasurementService service, Executor executor, CallerMetadata callerMetadata, IMeasurementCallback measurementCallback, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        requireExecutorForCallback(executor, callback);
        try {
            LogUtil.d("Registering web source");
            service.registerWebSource(request, callerMetadata, measurementCallback);
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            if (callback != null) {
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(new IllegalStateException(e));
                    }
                });
            }
        }
    }

    public void registerWebTrigger(WebTriggerRegistrationRequest request, final Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(request);
        requireExecutorForCallback(executor, callback);
        final IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
            return;
        }
        final CallerMetadata callerMetadata = generateCallerMetadataWithCurrentTime();
        final IMeasurementCallback measurementCallback = new AnonymousClass4(callback, executor);
        final WebTriggerRegistrationRequestInternal.Builder builder = new WebTriggerRegistrationRequestInternal.Builder(request, getAppPackageName(), getSdkPackageName());
        getAdId(new MeasurementAdIdCallback() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda6
            @Override // android.adservices.measurement.MeasurementCompatibleManager.MeasurementAdIdCallback
            public final void onAdIdCallback(boolean z, String str) {
                MeasurementCompatibleManager.this.lambda$registerWebTrigger$6(builder, service, executor, callerMetadata, measurementCallback, callback, z, str);
            }
        });
    }

    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass4 extends IMeasurementCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass4(AdServicesOutcomeReceiver adServicesOutcomeReceiver, Executor executor) {
            this.val$callback = adServicesOutcomeReceiver;
            this.val$executor = executor;
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$4$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onResult(new Object());
                    }
                });
            }
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(final MeasurementErrorResponse failureParcel) {
            if (this.val$callback != null) {
                Executor executor = this.val$executor;
                final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$4$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerWebTrigger$6(WebTriggerRegistrationRequestInternal.Builder builder, IMeasurementService service, Executor executor, CallerMetadata callerMetadata, IMeasurementCallback measurementCallback, AdServicesOutcomeReceiver callback, boolean isAdIdEnabled, String adIdValue) {
        registerWebTriggerWrapper(builder.setAdIdPermissionGranted(isAdIdEnabled).build(), service, executor, callerMetadata, measurementCallback, callback);
    }

    private void registerWebTriggerWrapper(WebTriggerRegistrationRequestInternal request, IMeasurementService service, Executor executor, CallerMetadata callerMetadata, IMeasurementCallback measurementCallback, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        requireExecutorForCallback(executor, callback);
        try {
            LogUtil.d("Registering web trigger");
            service.registerWebTrigger(request, callerMetadata, measurementCallback);
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            if (callback != null) {
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(new IllegalStateException(e));
                    }
                });
            }
        }
    }

    public void registerTrigger(Uri trigger, final Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(trigger);
        requireExecutorForCallback(executor, callback);
        final IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
        } else {
            final RegistrationRequest.Builder builder = new RegistrationRequest.Builder(2, trigger, getAppPackageName(), getSdkPackageName());
            getAdId(new MeasurementAdIdCallback() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda7
                @Override // android.adservices.measurement.MeasurementCompatibleManager.MeasurementAdIdCallback
                public final void onAdIdCallback(boolean z, String str) {
                    MeasurementCompatibleManager.this.lambda$registerTrigger$8(builder, service, executor, callback, z, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerTrigger$8(RegistrationRequest.Builder builder, IMeasurementService service, Executor executor, AdServicesOutcomeReceiver callback, boolean isAdIdEnabled, String adIdValue) {
        register(builder.setAdIdPermissionGranted(isAdIdEnabled).setAdIdValue(adIdValue).build(), service, executor, callback);
    }

    private void deleteRegistrations(DeletionParam deletionParam, Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        Objects.requireNonNull(deletionParam);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IMeasurementService service = getServiceWrapper(executor, callback);
        if (service == null) {
            LogUtil.d("Measurement service not found");
            return;
        }
        try {
            service.deleteRegistrations(deletionParam, generateCallerMetadataWithCurrentTime(), new AnonymousClass5(executor, callback));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(new IllegalStateException(e));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass5 extends IMeasurementCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass5(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(final MeasurementErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$5$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void deleteRegistrations(DeletionRequest deletionRequest, Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        deleteRegistrations(new DeletionParam.Builder(deletionRequest.getOriginUris(), deletionRequest.getDomainUris(), deletionRequest.getStart(), deletionRequest.getEnd(), getAppPackageName(), getSdkPackageName()).setDeletionMode(deletionRequest.getDeletionMode()).setMatchBehavior(deletionRequest.getMatchBehavior()).build(), executor, callback);
    }

    public void getMeasurementApiStatus(Executor executor, final AdServicesOutcomeReceiver<Integer, Exception> callback) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        try {
            IMeasurementService service = getService();
            try {
                service.getMeasurementApiStatus(new StatusParam.Builder(getAppPackageName(), getSdkPackageName()).build(), generateCallerMetadataWithCurrentTime(), new AnonymousClass6(executor, callback));
            } catch (RemoteException e) {
                LogUtil.e(e, "RemoteException");
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onResult(0);
                    }
                });
            } catch (RuntimeException e2) {
                LogUtil.e(e2, "Unknown failure while getting measurement status");
                executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdServicesOutcomeReceiver.this.onError(e2);
                    }
                });
            }
        } catch (IllegalStateException e3) {
            LogUtil.e(e3, "Failed to bind to measurement service");
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(0);
                }
            });
        } catch (RuntimeException e4) {
            LogUtil.e(e4, "Unknown failure while binding measurement service");
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(e4);
                }
            });
        }
    }

    /* renamed from: android.adservices.measurement.MeasurementCompatibleManager$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass6 extends IMeasurementApiStatusCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass6(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.measurement.IMeasurementApiStatusCallback
        public void onResult(final int result) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(Integer.valueOf(result));
                }
            });
        }
    }

    public void unbindFromService() {
        this.mServiceBinder.unbindFromService();
    }

    private String getAppPackageName() {
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        if (sandboxedSdkContext == null) {
            return this.mContext.getPackageName();
        }
        return sandboxedSdkContext.getClientPackageName();
    }

    private String getSdkPackageName() {
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        return sandboxedSdkContext == null ? "" : sandboxedSdkContext.getSdkPackageName();
    }

    private CallerMetadata generateCallerMetadataWithCurrentTime() {
        return new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build();
    }

    private IMeasurementService getServiceWrapper(Executor executor, final AdServicesOutcomeReceiver<Object, Exception> callback) {
        requireExecutorForCallback(executor, callback);
        try {
            IMeasurementService service = getService();
            return service;
        } catch (RuntimeException e) {
            LogUtil.e(e, "Failed binding to measurement service");
            if (callback == null) {
                return null;
            }
            executor.execute(new Runnable() { // from class: android.adservices.measurement.MeasurementCompatibleManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(e);
                }
            });
            return null;
        }
    }

    private static void requireExecutorForCallback(Executor executor, AdServicesOutcomeReceiver<Object, Exception> callback) {
        if (callback != null && executor == null) {
            throw new IllegalArgumentException("Executor should be provided when callback is provided.");
        }
    }

    private void getAdId(MeasurementAdIdCallback measurementAdIdCallback) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicBoolean isAdIdEnabled = new AtomicBoolean();
        final AtomicReference<String> adIdValue = new AtomicReference<>();
        this.mAdIdManager.getAdId(this.mAdIdExecutor, new AdServicesOutcomeReceiver<AdId, Exception>() { // from class: android.adservices.measurement.MeasurementCompatibleManager.7
            @Override // android.adservices.common.AdServicesOutcomeReceiver
            public void onResult(AdId adId) {
                isAdIdEnabled.set(MeasurementCompatibleManager.this.isAdIdPermissionEnabled(adId));
                adIdValue.set(adId.getAdId().equals(AdId.ZERO_OUT) ? null : adId.getAdId());
                LogUtil.d("AdId permission enabled %b", Boolean.valueOf(isAdIdEnabled.get()));
                countDownLatch.countDown();
            }

            @Override // android.adservices.common.AdServicesOutcomeReceiver
            public void onError(Exception error) {
                boolean isExpected = (error instanceof IllegalStateException) || (error instanceof SecurityException);
                if (!isExpected) {
                    LogUtil.w(error, MeasurementCompatibleManager.DEBUG_API_WARNING_MESSAGE, new Object[0]);
                } else {
                    LogUtil.w(MeasurementCompatibleManager.DEBUG_API_WARNING_MESSAGE);
                }
                countDownLatch.countDown();
            }
        });
        boolean timedOut = false;
        try {
            timedOut = true ^ countDownLatch.await(AD_ID_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            LogUtil.w(e, "InterruptedException while waiting for AdId", new Object[0]);
        }
        if (timedOut) {
            LogUtil.w("AdId call timed out");
        }
        measurementAdIdCallback.onAdIdCallback(isAdIdEnabled.get(), adIdValue.get());
    }
}
