package android.adservices.common;

import android.adservices.common.AdServicesCommonManager;
import android.adservices.common.CallerMetadata;
import android.adservices.common.GetAdServicesCommonStatesParams;
import android.adservices.common.IAdServicesCommonCallback;
import android.adservices.common.IAdServicesCommonService;
import android.adservices.common.IAdServicesCommonStatesCallback;
import android.adservices.common.IEnableAdServicesCallback;
import android.adservices.common.IUpdateAdIdCallback;
import android.annotation.SystemApi;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.os.SystemClock;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LogUtil;
import com.android.adservices.ServiceBinder;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdServicesCommonManager {
    public static final String AD_SERVICES_COMMON_SERVICE = "ad_services_common_service";
    private final ServiceBinder<IAdServicesCommonService> mAdServicesCommonServiceBinder;
    private final Context mContext;

    public AdServicesCommonManager(Context context) {
        this.mContext = context;
        this.mAdServicesCommonServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_AD_SERVICES_COMMON_SERVICE, new Function() { // from class: android.adservices.common.AdServicesCommonManager$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IAdServicesCommonService.Stub.asInterface((IBinder) obj);
            }
        });
    }

    public static AdServicesCommonManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (AdServicesCommonManager) context.getSystemService(AdServicesCommonManager.class);
        }
        return new AdServicesCommonManager(context);
    }

    private IAdServicesCommonService getService() {
        IAdServicesCommonService service = this.mAdServicesCommonServiceBinder.getService();
        if (service == null) {
            throw new IllegalStateException("Unable to find the service");
        }
        return service;
    }

    @SystemApi
    public void isAdServicesEnabled(Executor executor, OutcomeReceiver<Boolean, Exception> callback) {
        isAdServicesEnabled(executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    @SystemApi
    public void isAdServicesEnabled(Executor executor, final AdServicesOutcomeReceiver<Boolean, Exception> callback) {
        IAdServicesCommonService service = getService();
        try {
            service.isAdServicesEnabled(new AnonymousClass1(executor, callback));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(new IllegalStateException("Internal Error!", e));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.common.AdServicesCommonManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass1 extends IAdServicesCommonCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.common.IAdServicesCommonCallback
        public void onResult(final IsAdServicesEnabledResult result) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(Boolean.valueOf(result.getAdServicesEnabled()));
                }
            });
        }

        @Override // android.adservices.common.IAdServicesCommonCallback
        public void onFailure(final int statusCode) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(statusCode));
                }
            });
        }
    }

    @SystemApi
    public void setAdServicesEnabled(boolean adServicesEntryPointEnabled, boolean adIdEnabled) {
        IAdServicesCommonService service = getService();
        try {
            service.setAdServicesEnabled(adServicesEntryPointEnabled, adIdEnabled);
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
        }
    }

    @SystemApi
    public void enableAdServices(AdServicesStates adServicesStates, Executor executor, OutcomeReceiver<Boolean, Exception> callback) {
        enableAdServices(adServicesStates, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    @SystemApi
    public void enableAdServices(AdServicesStates adServicesStates, Executor executor, final AdServicesOutcomeReceiver<Boolean, Exception> callback) {
        Objects.requireNonNull(adServicesStates);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IAdServicesCommonService service = getService();
        try {
            service.enableAdServices(adServicesStates, new AnonymousClass2(executor, callback));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(new IllegalStateException("Internal Error!", e));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.common.AdServicesCommonManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass2 extends IEnableAdServicesCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.common.IEnableAdServicesCallback
        public void onResult(final EnableAdServicesResponse response) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesCommonManager.AnonymousClass2.lambda$onResult$0(EnableAdServicesResponse.this, adServicesOutcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onResult$0(EnableAdServicesResponse response, AdServicesOutcomeReceiver callback) {
            if (!response.isApiEnabled()) {
                callback.onResult(false);
            } else if (response.isSuccess()) {
                callback.onResult(true);
            } else {
                callback.onError(AdServicesStatusUtils.asException(response.getStatusCode()));
            }
        }

        @Override // android.adservices.common.IEnableAdServicesCallback
        public void onFailure(final int statusCode) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(statusCode));
                }
            });
        }
    }

    @SystemApi
    public void updateAdId(UpdateAdIdRequest updateAdIdRequest, Executor executor, final AdServicesOutcomeReceiver<Boolean, Exception> callback) {
        Objects.requireNonNull(updateAdIdRequest);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        IAdServicesCommonService service = getService();
        try {
            service.updateAdIdCache(updateAdIdRequest, new AnonymousClass3(executor, callback));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException calling updateAdIdCache with %s", updateAdIdRequest);
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(new IllegalStateException("Internal Error!", e));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.adservices.common.AdServicesCommonManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public class AnonymousClass3 extends IUpdateAdIdCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass3(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.common.IUpdateAdIdCallback
        public void onResult(String message) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(true);
                }
            });
        }

        @Override // android.adservices.common.IUpdateAdIdCallback
        public void onFailure(final int statusCode) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(statusCode));
                }
            });
        }
    }

    @SystemApi
    public void updateAdId(UpdateAdIdRequest updateAdIdRequest, Executor executor, OutcomeReceiver<Boolean, Exception> callback) {
        updateAdId(updateAdIdRequest, executor, OutcomeReceiverConverter.toAdServicesOutcomeReceiver(callback));
    }

    @SystemApi
    public void getAdservicesCommonStates(Executor executor, final AdServicesOutcomeReceiver<AdServicesCommonStatesResponse, Exception> callback) {
        String appPackageName;
        IAdServicesCommonService service = getService();
        CallerMetadata callerMetadata = new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build();
        String sdkPackageName = "";
        SandboxedSdkContext sandboxedSdkContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(this.mContext);
        if (sandboxedSdkContext != null) {
            sdkPackageName = sandboxedSdkContext.getSdkPackageName();
            appPackageName = sandboxedSdkContext.getClientPackageName();
        } else {
            appPackageName = this.mContext.getPackageName();
        }
        try {
            service.getAdServicesCommonStates(new GetAdServicesCommonStatesParams.Builder(appPackageName, sdkPackageName).build(), callerMetadata, new AnonymousClass4(executor, callback));
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(new IllegalStateException("Internal Error!", e));
                }
            });
        }
    }

    /* renamed from: android.adservices.common.AdServicesCommonManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass4 extends IAdServicesCommonStatesCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass4(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.common.IAdServicesCommonStatesCallback
        public void onResult(final AdServicesCommonStatesResponse result) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(result);
                }
            });
        }

        @Override // android.adservices.common.IAdServicesCommonStatesCallback
        public void onFailure(final int statusCode) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.common.AdServicesCommonManager$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(statusCode));
                }
            });
        }
    }
}
