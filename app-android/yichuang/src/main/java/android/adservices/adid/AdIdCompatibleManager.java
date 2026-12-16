package android.adservices.adid;

import android.adservices.adid.AdIdCompatibleManager;
import android.adservices.adid.GetAdIdParam;
import android.adservices.adid.IAdIdService;
import android.adservices.adid.IGetAdIdCallback;
import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.CallerMetadata;
import android.adservices.common.SandboxedSdkContextUtils;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LogUtil;
import com.android.adservices.ServiceBinder;
import com.android.adservices.shared.common.exception.ServiceUnavailableException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdIdCompatibleManager {
    private Context mContext;
    private ServiceBinder<IAdIdService> mServiceBinder;

    public AdIdCompatibleManager(Context context) {
        Objects.requireNonNull(context);
        initialize(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initialize(Context context) {
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_ADID_SERVICE, new Function() { // from class: android.adservices.adid.AdIdCompatibleManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IAdIdService.Stub.asInterface((IBinder) obj);
            }
        });
    }

    private IAdIdService getService(Executor executor, final AdServicesOutcomeReceiver<AdId, Exception> callback) {
        IAdIdService service = null;
        try {
            service = this.mServiceBinder.getService();
        } catch (RuntimeException e) {
            LogUtil.e(e, "Failed binding to AdId service");
            executor.execute(new Runnable() { // from class: android.adservices.adid.AdIdCompatibleManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(e);
                }
            });
        }
        if (service == null) {
            throw new ServiceUnavailableException(AdServicesStatusUtils.SERVICE_UNAVAILABLE_ERROR_MESSAGE);
        }
        return service;
    }

    private Context getContext() {
        return this.mContext;
    }

    public void getAdId(Executor executor, AdServicesOutcomeReceiver<AdId, Exception> callback) {
        String appPackageName;
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        CallerMetadata callerMetadata = new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build();
        String sdkPackageName = "";
        Context getAdIdRequestContext = getContext();
        SandboxedSdkContext requestContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(getAdIdRequestContext);
        if (requestContext != null) {
            sdkPackageName = requestContext.getSdkPackageName();
            appPackageName = requestContext.getClientPackageName();
        } else {
            appPackageName = getAdIdRequestContext.getPackageName();
        }
        try {
            IAdIdService service = getService(executor, callback);
            if (service == null) {
                LogUtil.d("Unable to find AdId service");
            } else {
                service.getAdId(new GetAdIdParam.Builder().setAppPackageName(appPackageName).setSdkPackageName(sdkPackageName).build(), callerMetadata, new AnonymousClass1(executor, callback));
            }
        } catch (RemoteException e) {
            LogUtil.e(e, "RemoteException");
            callback.onError(e);
        }
    }

    /* renamed from: android.adservices.adid.AdIdCompatibleManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass1 extends IGetAdIdCallback.Stub {
        final /* synthetic */ AdServicesOutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.adid.IGetAdIdCallback
        public void onResult(final GetAdIdResult resultParcel) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.adid.AdIdCompatibleManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdIdCompatibleManager.AnonymousClass1.lambda$onResult$0(GetAdIdResult.this, adServicesOutcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onResult$0(GetAdIdResult resultParcel, AdServicesOutcomeReceiver callback) {
            if (resultParcel.isSuccess()) {
                callback.onResult(new AdId(resultParcel.getAdId(), resultParcel.isLatEnabled()));
            } else {
                callback.onError(AdServicesStatusUtils.asException(resultParcel));
            }
        }

        @Override // android.adservices.adid.IGetAdIdCallback
        public void onError(final int resultCode) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.adid.AdIdCompatibleManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(resultCode));
                }
            });
        }
    }

    public void unbindFromService() {
        this.mServiceBinder.unbindFromService();
    }
}
