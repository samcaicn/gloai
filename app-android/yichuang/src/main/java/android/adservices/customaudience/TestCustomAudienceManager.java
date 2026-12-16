package android.adservices.customaudience;

import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.FledgeErrorResponse;
import android.adservices.customaudience.CustomAudienceOverrideCallback;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import com.android.adservices.LoggerFactory;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class TestCustomAudienceManager {
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getFledgeLogger();
    private final String mCallerPackageName;
    private final CustomAudienceManager mCustomAudienceManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TestCustomAudienceManager(CustomAudienceManager customAudienceManager, String callerPackageName) {
        Objects.requireNonNull(customAudienceManager);
        Objects.requireNonNull(callerPackageName);
        this.mCustomAudienceManager = customAudienceManager;
        this.mCallerPackageName = callerPackageName;
    }

    public void overrideCustomAudienceRemoteInfo(AddCustomAudienceOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            ICustomAudienceService service = this.mCustomAudienceManager.getService();
            service.overrideCustomAudienceRemoteInfo(this.mCallerPackageName, request.getBuyer(), request.getName(), request.getBiddingLogicJs(), request.getBiddingLogicJsVersion(), request.getTrustedBiddingSignals(), new AnonymousClass1(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.TestCustomAudienceManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass1 extends CustomAudienceOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void removeCustomAudienceRemoteInfoOverride(RemoveCustomAudienceOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            ICustomAudienceService service = this.mCustomAudienceManager.getService();
            service.removeCustomAudienceRemoteInfoOverride(this.mCallerPackageName, request.getBuyer(), request.getName(), new AnonymousClass2(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.TestCustomAudienceManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass2 extends CustomAudienceOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass2(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void resetAllCustomAudienceOverrides(Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            ICustomAudienceService service = this.mCustomAudienceManager.getService();
            service.resetAllCustomAudienceOverrides(new AnonymousClass3(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Internal Error!", e));
        }
    }

    /* renamed from: android.adservices.customaudience.TestCustomAudienceManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass3 extends CustomAudienceOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass3(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.customaudience.CustomAudienceOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.customaudience.TestCustomAudienceManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }
}
