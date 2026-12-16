package android.adservices.customaudience;

import android.adservices.common.AdServicesOutcomeReceiver;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.AdTechIdentifier;
import android.adservices.common.FledgeErrorResponse;
import android.adservices.common.SandboxedSdkContextUtils;
import android.adservices.customaudience.FetchAndJoinCustomAudienceCallback;
import android.adservices.customaudience.FetchAndJoinCustomAudienceInput;
import android.adservices.customaudience.ICustomAudienceCallback;
import android.adservices.customaudience.ICustomAudienceService;
import android.adservices.customaudience.ScheduleCustomAudienceUpdateCallback;
import android.adservices.customaudience.ScheduleCustomAudienceUpdateInput;
import android.app.sdksandbox.SandboxedSdkContext;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import com.android.adservices.AdServicesCommon;
import com.android.adservices.LoggerFactory;
import com.android.adservices.ServiceBinder;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class CustomAudienceManager {
    public static final String CUSTOM_AUDIENCE_SERVICE = "custom_audience_service";
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getFledgeLogger();
    private Context mContext;
    private ServiceBinder<ICustomAudienceService> mServiceBinder;

    public static CustomAudienceManager get(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return (CustomAudienceManager) context.getSystemService(CustomAudienceManager.class);
        }
        return new CustomAudienceManager(context);
    }

    public CustomAudienceManager(Context context) {
        Objects.requireNonNull(context);
        initialize(context);
    }

    public CustomAudienceManager initialize(Context context) {
        Objects.requireNonNull(context);
        this.mContext = context;
        this.mServiceBinder = ServiceBinder.getServiceBinder(context, AdServicesCommon.ACTION_CUSTOM_AUDIENCE_SERVICE, new Function() { // from class: android.adservices.customaudience.CustomAudienceManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ICustomAudienceService.Stub.asInterface((IBinder) obj);
            }
        });
        return this;
    }

    public TestCustomAudienceManager getTestCustomAudienceManager() {
        return new TestCustomAudienceManager(this, getCallerPackageName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ICustomAudienceService getService() {
        ICustomAudienceService service = this.mServiceBinder.getService();
        if (service == null) {
            throw new IllegalStateException("custom audience service is not available.");
        }
        return service;
    }

    public void joinCustomAudience(JoinCustomAudienceRequest joinCustomAudienceRequest, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(joinCustomAudienceRequest);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        CustomAudience customAudience = joinCustomAudienceRequest.getCustomAudience();
        try {
            ICustomAudienceService service = getService();
            service.joinCustomAudience(customAudience, getCallerPackageName(), new AnonymousClass1(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.CustomAudienceManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass1 extends ICustomAudienceCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.ICustomAudienceCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.ICustomAudienceCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void fetchAndJoinCustomAudience(FetchAndJoinCustomAudienceRequest fetchAndJoinCustomAudienceRequest, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(fetchAndJoinCustomAudienceRequest);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            ICustomAudienceService service = getService();
            service.fetchAndJoinCustomAudience(new FetchAndJoinCustomAudienceInput.Builder(fetchAndJoinCustomAudienceRequest.getFetchUri(), getCallerPackageName()).setName(fetchAndJoinCustomAudienceRequest.getName()).setActivationTime(fetchAndJoinCustomAudienceRequest.getActivationTime()).setExpirationTime(fetchAndJoinCustomAudienceRequest.getExpirationTime()).setUserBiddingSignals(fetchAndJoinCustomAudienceRequest.getUserBiddingSignals()).build(), new AnonymousClass2(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.CustomAudienceManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass2 extends FetchAndJoinCustomAudienceCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass2(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.FetchAndJoinCustomAudienceCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.FetchAndJoinCustomAudienceCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void leaveCustomAudience(LeaveCustomAudienceRequest leaveCustomAudienceRequest, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(leaveCustomAudienceRequest);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        AdTechIdentifier buyer = leaveCustomAudienceRequest.getBuyer();
        String name = leaveCustomAudienceRequest.getName();
        try {
            ICustomAudienceService service = getService();
            service.leaveCustomAudience(getCallerPackageName(), buyer, name, new AnonymousClass3(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.CustomAudienceManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass3 extends ICustomAudienceCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass3(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.ICustomAudienceCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.ICustomAudienceCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void scheduleCustomAudienceUpdate(ScheduleCustomAudienceUpdateRequest request, Executor executor, AdServicesOutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            ICustomAudienceService service = getService();
            service.scheduleCustomAudienceUpdate(new ScheduleCustomAudienceUpdateInput.Builder(request.getUpdateUri(), getCallerPackageName(), request.getMinDelay(), request.getPartialCustomAudienceList()).build(), new AnonymousClass4(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.CustomAudienceManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass4 extends ScheduleCustomAudienceUpdateCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ AdServicesOutcomeReceiver val$receiver;

        AnonymousClass4(Executor executor, AdServicesOutcomeReceiver adServicesOutcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = adServicesOutcomeReceiver;
        }

        @Override // android.adservices.customaudience.ScheduleCustomAudienceUpdateCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.ScheduleCustomAudienceUpdateCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final AdServicesOutcomeReceiver adServicesOutcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.CustomAudienceManager$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdServicesOutcomeReceiver.this.onError(AdServicesStatusUtils.asException(failureParcel));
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
}
