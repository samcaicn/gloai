package android.adservices.adselection;

import android.adservices.adid.AdId;
import android.adservices.adid.AdIdCompatibleManager;
import android.adservices.adselection.AdSelectionCallback;
import android.adservices.adselection.AdSelectionFromOutcomesInput;
import android.adservices.adselection.AdSelectionInput;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.adselection.AdSelectionService;
import android.adservices.adselection.GetAdSelectionDataCallback;
import android.adservices.adselection.GetAdSelectionDataInput;
import android.adservices.adselection.GetAdSelectionDataOutcome;
import android.adservices.adselection.PersistAdSelectionResultCallback;
import android.adservices.adselection.PersistAdSelectionResultInput;
import android.adservices.adselection.ReportImpressionCallback;
import android.adservices.adselection.ReportImpressionInput;
import android.adservices.adselection.ReportInteractionCallback;
import android.adservices.adselection.ReportInteractionInput;
import android.adservices.adselection.SetAppInstallAdvertisersCallback;
import android.adservices.adselection.SetAppInstallAdvertisersInput;
import android.adservices.adselection.UpdateAdCounterHistogramCallback;
import android.adservices.adselection.UpdateAdCounterHistogramInput;
import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.AssetFileDescriptorUtil;
import android.adservices.common.CallerMetadata;
import android.adservices.common.FledgeErrorResponse;
import android.adservices.common.SandboxedSdkContextUtils;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import android.os.IBinder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.os.SystemClock;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LoggerFactory;
import com.android.adservices.ServiceBinder;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdSelectionManager {
    private static final long AD_ID_TIMEOUT_MS = 400;
    public static final String AD_SELECTION_SERVICE = "ad_selection_service";
    private static final String DEBUG_API_WARNING_MESSAGE = "To enable debug api, include ACCESS_ADSERVICES_AD_ID permission and enable advertising ID under device settings";
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getFledgeLogger();
    private final Executor mAdIdExecutor = Executors.newCachedThreadPool();
    private AdIdCompatibleManager mAdIdManager;
    private Context mContext;
    private ServiceBinder<AdSelectionService> mServiceBinder;
    private ServiceProvider mServiceProvider;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface AdSelectionAdIdCallback {
        void onResult(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public interface ServiceProvider {
        AdSelectionService getService();
    }

    public static AdSelectionManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (AdSelectionManager) context.getSystemService(AdSelectionManager.class);
        }
        return new AdSelectionManager(context);
    }

    public static AdSelectionManager get(Context context, AdIdCompatibleManager adIdManager, final AdSelectionService adSelectionService) {
        AdSelectionManager adSelectionManager = get(context);
        adSelectionManager.mAdIdManager = adIdManager;
        adSelectionManager.mServiceProvider = new ServiceProvider() { // from class: android.adservices.adselection.AdSelectionManager$$ExternalSyntheticLambda3
            @Override // android.adservices.adselection.AdSelectionManager.ServiceProvider
            public final AdSelectionService getService() {
                return AdSelectionManager.lambda$get$0(AdSelectionService.this);
            }
        };
        return adSelectionManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ AdSelectionService lambda$get$0(AdSelectionService adSelectionService) {
        return adSelectionService;
    }

    public AdSelectionManager(Context context) {
        Objects.requireNonNull(context);
        this.mServiceProvider = new ServiceProvider() { // from class: android.adservices.adselection.AdSelectionManager$$ExternalSyntheticLambda0
            @Override // android.adservices.adselection.AdSelectionManager.ServiceProvider
            public final AdSelectionService getService() {
                return AdSelectionManager.this.doGetService();
            }
        };
        initialize(context);
    }

    public AdSelectionManager initialize(Context context) {
        Objects.requireNonNull(context);
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_AD_SELECTION_SERVICE, new Function() { // from class: android.adservices.adselection.AdSelectionManager$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AdSelectionService.Stub.asInterface((IBinder) obj);
            }
        });
        this.mAdIdManager = new AdIdCompatibleManager(context);
        return this;
    }

    public TestAdSelectionManager getTestAdSelectionManager() {
        return new TestAdSelectionManager(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceProvider getServiceProvider() {
        return this.mServiceProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdSelectionService doGetService() {
        return this.mServiceBinder.getService();
    }

    public void getAdSelectionData(GetAdSelectionDataRequest request, Executor executor, OutcomeReceiver<GetAdSelectionDataOutcome, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.getAdSelectionData(new GetAdSelectionDataInput.Builder().setSeller(request.getSeller()).setCallerPackageName(getCallerPackageName()).setCoordinatorOriginUri(request.getCoordinatorOriginUri()).build(), new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build(), new AnonymousClass1(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Failure of AdSelection service.");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.adselection.AdSelectionManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass1 extends GetAdSelectionDataCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.GetAdSelectionDataCallback
        public void onSuccess(final GetAdSelectionDataResponse resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdSelectionManager.AnonymousClass1.this.lambda$onSuccess$0(resultParcel, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(GetAdSelectionDataResponse resultParcel, OutcomeReceiver receiver) {
            try {
                byte[] adSelectionData = AdSelectionManager.this.getAdSelectionData(resultParcel);
                receiver.onResult(new GetAdSelectionDataOutcome.Builder().setAdSelectionId(resultParcel.getAdSelectionId()).setAdSelectionData(adSelectionData).build());
            } catch (IOException e) {
                receiver.onError(new IllegalStateException("Unable to return the AdSelectionData", e));
            }
        }

        @Override // android.adservices.adselection.GetAdSelectionDataCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void persistAdSelectionResult(PersistAdSelectionResultRequest request, Executor executor, OutcomeReceiver<AdSelectionOutcome, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.persistAdSelectionResult(new PersistAdSelectionResultInput.Builder().setSeller(request.getSeller()).setAdSelectionId(request.getAdSelectionId()).setAdSelectionResult(request.getAdSelectionResult()).setCallerPackageName(getCallerPackageName()).build(), new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build(), new AnonymousClass2(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Failure of AdSelection service.");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass2 extends PersistAdSelectionResultCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass2(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.PersistAdSelectionResultCallback
        public void onSuccess(final PersistAdSelectionResultResponse resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new AdSelectionOutcome.Builder().setAdSelectionId(r1.getAdSelectionId()).setRenderUri(resultParcel.getAdRenderUri()).build());
                }
            });
        }

        @Override // android.adservices.adselection.PersistAdSelectionResultCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void selectAds(AdSelectionConfig adSelectionConfig, Executor executor, OutcomeReceiver<AdSelectionOutcome, Exception> receiver) {
        Objects.requireNonNull(adSelectionConfig);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.selectAds(new AdSelectionInput.Builder().setAdSelectionConfig(adSelectionConfig).setCallerPackageName(getCallerPackageName()).build(), new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build(), new AnonymousClass3(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Failure of AdSelection service.");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass3 extends AdSelectionCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass3(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionCallback
        public void onSuccess(final AdSelectionResponse resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new AdSelectionOutcome.Builder().setAdSelectionId(r1.getAdSelectionId()).setRenderUri(resultParcel.getRenderUri()).build());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void selectAds(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, Executor executor, OutcomeReceiver<AdSelectionOutcome, Exception> receiver) {
        Objects.requireNonNull(adSelectionFromOutcomesConfig);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.selectAdsFromOutcomes(new AdSelectionFromOutcomesInput.Builder().setAdSelectionFromOutcomesConfig(adSelectionFromOutcomesConfig).setCallerPackageName(getCallerPackageName()).build(), new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build(), new AnonymousClass4(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Failure of AdSelection service.");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass4 extends AdSelectionCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass4(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionCallback
        public void onSuccess(final AdSelectionResponse resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdSelectionManager.AnonymousClass4.lambda$onSuccess$0(AdSelectionResponse.this, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onSuccess$0(AdSelectionResponse resultParcel, OutcomeReceiver receiver) {
            if (resultParcel == null) {
                receiver.onResult(AdSelectionOutcome.NO_OUTCOME);
            } else {
                receiver.onResult(new AdSelectionOutcome.Builder().setAdSelectionId(resultParcel.getAdSelectionId()).setRenderUri(resultParcel.getRenderUri()).build());
            }
        }

        @Override // android.adservices.adselection.AdSelectionCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void reportImpression(ReportImpressionRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.reportImpression(new ReportImpressionInput.Builder().setAdSelectionId(request.getAdSelectionId()).setAdSelectionConfig(request.getAdSelectionConfig()).setCallerPackageName(getCallerPackageName()).build(), new AnonymousClass5(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass5 extends ReportImpressionCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass5(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.ReportImpressionCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$5$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.ReportImpressionCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void reportEvent(ReportEventRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            final ReportInteractionInput.Builder inputBuilder = new ReportInteractionInput.Builder().setAdSelectionId(request.getAdSelectionId()).setInteractionKey(request.getKey()).setInteractionData(request.getData()).setReportingDestinations(request.getReportingDestinations()).setCallerPackageName(getCallerPackageName()).setCallerSdkName(getCallerSdkName()).setInputEvent(request.getInputEvent());
            getAdId(new AdSelectionAdIdCallback() { // from class: android.adservices.adselection.AdSelectionManager$$ExternalSyntheticLambda1
                @Override // android.adservices.adselection.AdSelectionManager.AdSelectionAdIdCallback
                public final void onResult(String str) {
                    ReportInteractionInput.Builder.this.setAdId(str);
                }
            });
            AdSelectionService service = getServiceProvider().getService();
            service.reportInteraction(inputBuilder.build(), new AnonymousClass6(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass6 extends ReportInteractionCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass6(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.ReportInteractionCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$6$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.ReportInteractionCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void setAppInstallAdvertisers(SetAppInstallAdvertisersRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = getServiceProvider().getService();
            service.setAppInstallAdvertisers(new SetAppInstallAdvertisersInput.Builder().setAdvertisers(request.getAdvertisers()).setCallerPackageName(getCallerPackageName()).build(), new AnonymousClass7(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass7 extends SetAppInstallAdvertisersCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass7(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.SetAppInstallAdvertisersCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$7$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.SetAppInstallAdvertisersCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$7$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void updateAdCounterHistogram(UpdateAdCounterHistogramRequest updateAdCounterHistogramRequest, Executor executor, OutcomeReceiver<Object, Exception> outcomeReceiver) {
        Objects.requireNonNull(updateAdCounterHistogramRequest, "Request must not be null");
        Objects.requireNonNull(executor, "Executor must not be null");
        Objects.requireNonNull(outcomeReceiver, "Outcome receiver must not be null");
        try {
            AdSelectionService service = getServiceProvider().getService();
            Objects.requireNonNull(service);
            service.updateAdCounterHistogram(new UpdateAdCounterHistogramInput.Builder(updateAdCounterHistogramRequest.getAdSelectionId(), updateAdCounterHistogramRequest.getAdEventType(), updateAdCounterHistogramRequest.getCallerAdTech(), getCallerPackageName()).build(), new AnonymousClass8(executor, outcomeReceiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Remote exception encountered while updating ad counter histogram");
            outcomeReceiver.onError(new IllegalStateException("Failure of AdSelection service", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service");
            outcomeReceiver.onError(new IllegalStateException("Unable to find the AdSelection service", e2));
        }
    }

    /* renamed from: android.adservices.adselection.AdSelectionManager$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass8 extends UpdateAdCounterHistogramCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$outcomeReceiver;

        AnonymousClass8(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$outcomeReceiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.UpdateAdCounterHistogramCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$8$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.UpdateAdCounterHistogramCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.AdSelectionManager$8$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    private String getCallerPackageName() {
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        if (sandboxedSdkContext == null) {
            return this.mContext.getPackageName();
        }
        return sandboxedSdkContext.getClientPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getAdSelectionData(GetAdSelectionDataResponse response) throws IOException {
        if (Objects.nonNull(response.getAssetFileDescriptor())) {
            AssetFileDescriptor assetFileDescriptor = response.getAssetFileDescriptor();
            return AssetFileDescriptorUtil.readAssetFileDescriptorIntoBuffer(assetFileDescriptor);
        }
        return response.getAdSelectionData();
    }

    private String getCallerSdkName() {
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        return sandboxedSdkContext == null ? "" : sandboxedSdkContext.getSdkPackageName();
    }

    private void getAdId(AdSelectionAdIdCallback adSelectionAdIdCallback) {
        try {
            final CountDownLatch timer = new CountDownLatch(1);
            final AtomicReference<String> adIdValue = new AtomicReference<>();
            this.mAdIdManager.getAdId(this.mAdIdExecutor, new AdServicesOutcomeReceiver<AdId, Exception>() { // from class: android.adservices.adselection.AdSelectionManager.9
                @Override // android.adservices.common.AdServicesOutcomeReceiver
                public void onResult(AdId adId) {
                    String id = adId.getAdId();
                    adIdValue.set(!AdId.ZERO_OUT.equals(id) ? id : null);
                    AdSelectionManager.sLogger.v("AdId permission enabled: %b.", Boolean.valueOf(!AdId.ZERO_OUT.equals(id)));
                    timer.countDown();
                }

                @Override // android.adservices.common.AdServicesOutcomeReceiver
                public void onError(Exception e) {
                    if ((e instanceof IllegalStateException) || (e instanceof SecurityException)) {
                        AdSelectionManager.sLogger.w(AdSelectionManager.DEBUG_API_WARNING_MESSAGE);
                    } else {
                        AdSelectionManager.sLogger.w(e, AdSelectionManager.DEBUG_API_WARNING_MESSAGE, new Object[0]);
                    }
                    timer.countDown();
                }
            });
            boolean timedOut = false;
            try {
                timedOut = true ^ timer.await(AD_ID_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                sLogger.w(e, "Interrupted while getting the AdId.", new Object[0]);
            }
            if (timedOut) {
                sLogger.w("AdId call timed out.");
            }
            adSelectionAdIdCallback.onResult(adIdValue.get());
        } catch (Exception e2) {
            sLogger.d(e2, "Could not get AdId.", new Object[0]);
            adSelectionAdIdCallback.onResult(null);
        }
    }
}
