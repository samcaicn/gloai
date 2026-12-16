package android.adservices.appsetid;

import android.adservices.appsetid.AppSetIdManager;
import android.adservices.appsetid.GetAppSetIdParam;
import android.adservices.appsetid.IAppSetIdService;
import android.adservices.appsetid.IGetAppSetIdCallback;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.CallerMetadata;
import android.adservices.common.SandboxedSdkContextUtils;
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
import com.android.adservices.shared.common.exception.ServiceUnavailableException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AppSetIdManager {
    public static final String APPSETID_SERVICE = "appsetid_service";
    static final String EMPTY_SDK = "";
    private Context mContext;
    private ServiceBinder<IAppSetIdService> mServiceBinder;

    public static AppSetIdManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (AppSetIdManager) context.getSystemService(AppSetIdManager.class);
        }
        return new AppSetIdManager(context);
    }

    public AppSetIdManager(Context context) {
        initialize(context);
    }

    public AppSetIdManager initialize(Context context) {
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_APPSETID_SERVICE, new Function() { // from class: android.adservices.appsetid.AppSetIdManager$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IAppSetIdService.Stub.asInterface((IBinder) obj);
            }
        });
        return this;
    }

    private IAppSetIdService getService(Executor executor, final OutcomeReceiver<AppSetId, Exception> callback) {
        IAppSetIdService service = null;
        try {
            service = this.mServiceBinder.getService();
        } catch (RuntimeException e) {
            LogUtil.e(e, "Failed binding to AppSetId service");
            executor.execute(new Runnable() { // from class: android.adservices.appsetid.AppSetIdManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onError(e);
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

    public void getAppSetId(Executor executor, OutcomeReceiver<AppSetId, Exception> callback) {
        String appPackageName;
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        CallerMetadata callerMetadata = new CallerMetadata.Builder().setBinderElapsedTimestamp(SystemClock.elapsedRealtime()).build();
        String sdkPackageName = EMPTY_SDK;
        Context getAppSetIdRequestContext = getContext();
        SandboxedSdkContext requestContext = SandboxedSdkContextUtils.getAsSandboxedSdkContext(getAppSetIdRequestContext);
        if (requestContext != null) {
            sdkPackageName = requestContext.getSdkPackageName();
            appPackageName = requestContext.getClientPackageName();
        } else {
            appPackageName = getAppSetIdRequestContext.getPackageName();
        }
        try {
            IAppSetIdService service = getService(executor, callback);
            if (service == null) {
                LogUtil.d("Unable to find AppSetId service");
            } else {
                service.getAppSetId(new GetAppSetIdParam.Builder().setAppPackageName(appPackageName).setSdkPackageName(sdkPackageName).build(), callerMetadata, new AnonymousClass1(executor, callback));
            }
        } catch (RemoteException e) {
            LogUtil.e("RemoteException", e);
            callback.onError(e);
        }
    }

    /* renamed from: android.adservices.appsetid.AppSetIdManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass1 extends IGetAppSetIdCallback.Stub {
        final /* synthetic */ OutcomeReceiver val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$callback = outcomeReceiver;
        }

        @Override // android.adservices.appsetid.IGetAppSetIdCallback
        public void onResult(final GetAppSetIdResult resultParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.appsetid.AppSetIdManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AppSetIdManager.AnonymousClass1.lambda$onResult$0(GetAppSetIdResult.this, outcomeReceiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onResult$0(GetAppSetIdResult resultParcel, OutcomeReceiver callback) {
            if (resultParcel.isSuccess()) {
                callback.onResult(new AppSetId(resultParcel.getAppSetId(), resultParcel.getAppSetIdScope()));
            } else {
                callback.onError(AdServicesStatusUtils.asException(resultParcel));
            }
        }

        @Override // android.adservices.appsetid.IGetAppSetIdCallback
        public void onError(final int resultCode) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$callback;
            executor.execute(new Runnable() { // from class: android.adservices.appsetid.AppSetIdManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(resultCode));
                }
            });
        }
    }

    public void unbindFromService() {
        this.mServiceBinder.unbindFromService();
    }
}
