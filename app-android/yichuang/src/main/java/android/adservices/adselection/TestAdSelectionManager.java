package android.adservices.adselection;

import android.adservices.adselection.AdSelectionOverrideCallback;
import android.adservices.adselection.RemoveAdCounterHistogramOverrideInput;
import android.adservices.adselection.SetAdCounterHistogramOverrideInput;
import android.adservices.common.AdServicesStatusUtils;
import android.adservices.common.FledgeErrorResponse;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import com.android.adservices.LoggerFactory;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class TestAdSelectionManager {
    private static final LoggerFactory.Logger sLogger = LoggerFactory.getFledgeLogger();
    private final AdSelectionManager mAdSelectionManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TestAdSelectionManager(AdSelectionManager adSelectionManager) {
        Objects.requireNonNull(adSelectionManager);
        this.mAdSelectionManager = adSelectionManager;
    }

    public void overrideAdSelectionConfigRemoteInfo(AddAdSelectionOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.overrideAdSelectionConfigRemoteInfo(request.getAdSelectionConfig(), request.getDecisionLogicJs(), request.getTrustedScoringSignals(), request.getPerBuyerDecisionLogic(), new AnonymousClass1(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass1 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass1(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void removeAdSelectionConfigRemoteInfoOverride(RemoveAdSelectionOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.removeAdSelectionConfigRemoteInfoOverride(request.getAdSelectionConfig(), new AnonymousClass2(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass2 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass2(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void resetAllAdSelectionConfigRemoteOverrides(Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.resetAllAdSelectionConfigRemoteOverrides(new AnonymousClass3(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass3 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass3(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void overrideAdSelectionFromOutcomesConfigRemoteInfo(AddAdSelectionFromOutcomesOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.overrideAdSelectionFromOutcomesConfigRemoteInfo(request.getAdSelectionFromOutcomesConfig(), request.getOutcomeSelectionLogicJs(), request.getOutcomeSelectionTrustedSignals(), new AnonymousClass4(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass4 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass4(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void removeAdSelectionFromOutcomesConfigRemoteInfoOverride(RemoveAdSelectionFromOutcomesOverrideRequest request, Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(request);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.removeAdSelectionFromOutcomesConfigRemoteInfoOverride(request.getAdSelectionFromOutcomesConfig(), new AnonymousClass5(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass5 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass5(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$5$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void resetAllAdSelectionFromOutcomesConfigRemoteOverrides(Executor executor, OutcomeReceiver<Object, Exception> receiver) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(receiver);
        try {
            AdSelectionService service = this.mAdSelectionManager.getServiceProvider().getService();
            service.resetAllAdSelectionFromOutcomesConfigRemoteOverrides(new AnonymousClass6(executor, receiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Exception");
            receiver.onError(new IllegalStateException("Failure of AdSelection service.", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service.");
            receiver.onError(new IllegalStateException("Unable to find the AdSelection service.", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass6 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$receiver;

        AnonymousClass6(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$receiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$receiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$6$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void setAdCounterHistogramOverride(SetAdCounterHistogramOverrideRequest setRequest, Executor executor, OutcomeReceiver<Object, Exception> outcomeReceiver) {
        Objects.requireNonNull(setRequest, "Request must not be null");
        Objects.requireNonNull(executor, "Executor must not be null");
        Objects.requireNonNull(outcomeReceiver, "Outcome receiver must not be null");
        try {
            AdSelectionService service = (AdSelectionService) Objects.requireNonNull(this.mAdSelectionManager.getServiceProvider().getService());
            service.setAdCounterHistogramOverride(new SetAdCounterHistogramOverrideInput.Builder().setAdEventType(setRequest.getAdEventType()).setAdCounterKey(setRequest.getAdCounterKey()).setHistogramTimestamps(setRequest.getHistogramTimestamps()).setBuyer(setRequest.getBuyer()).setCustomAudienceOwner(setRequest.getCustomAudienceOwner()).setCustomAudienceName(setRequest.getCustomAudienceName()).build(), new AnonymousClass7(executor, outcomeReceiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Remote exception encountered while updating ad counter histogram");
            outcomeReceiver.onError(new IllegalStateException("Failure of AdSelection service", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service");
            outcomeReceiver.onError(new IllegalStateException("Unable to find the AdSelection service", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass7 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$outcomeReceiver;

        AnonymousClass7(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$outcomeReceiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$7$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$7$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void removeAdCounterHistogramOverride(RemoveAdCounterHistogramOverrideRequest removeRequest, Executor executor, OutcomeReceiver<Object, Exception> outcomeReceiver) {
        Objects.requireNonNull(removeRequest, "Request must not be null");
        Objects.requireNonNull(executor, "Executor must not be null");
        Objects.requireNonNull(outcomeReceiver, "Outcome receiver must not be null");
        try {
            AdSelectionService service = (AdSelectionService) Objects.requireNonNull(this.mAdSelectionManager.getServiceProvider().getService());
            service.removeAdCounterHistogramOverride(new RemoveAdCounterHistogramOverrideInput.Builder().setAdEventType(removeRequest.getAdEventType()).setAdCounterKey(removeRequest.getAdCounterKey()).setBuyer(removeRequest.getBuyer()).build(), new AnonymousClass8(executor, outcomeReceiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Remote exception encountered while updating ad counter histogram");
            outcomeReceiver.onError(new IllegalStateException("Failure of AdSelection service", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service");
            outcomeReceiver.onError(new IllegalStateException("Unable to find the AdSelection service", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass8 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$outcomeReceiver;

        AnonymousClass8(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$outcomeReceiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$8$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$8$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }

    public void resetAllAdCounterHistogramOverrides(Executor executor, OutcomeReceiver<Object, Exception> outcomeReceiver) {
        Objects.requireNonNull(executor, "Executor must not be null");
        Objects.requireNonNull(outcomeReceiver, "Outcome receiver must not be null");
        try {
            AdSelectionService service = (AdSelectionService) Objects.requireNonNull(this.mAdSelectionManager.getServiceProvider().getService());
            service.resetAllAdCounterHistogramOverrides(new AnonymousClass9(executor, outcomeReceiver));
        } catch (RemoteException e) {
            sLogger.e(e, "Remote exception encountered while updating ad counter histogram");
            outcomeReceiver.onError(new IllegalStateException("Failure of AdSelection service", e));
        } catch (NullPointerException e2) {
            sLogger.e(e2, "Unable to find the AdSelection service");
            outcomeReceiver.onError(new IllegalStateException("Unable to find the AdSelection service", e2));
        }
    }

    /* renamed from: android.adservices.adselection.TestAdSelectionManager$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    class AnonymousClass9 extends AdSelectionOverrideCallback.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OutcomeReceiver val$outcomeReceiver;

        AnonymousClass9(Executor executor, OutcomeReceiver outcomeReceiver) {
            this.val$executor = executor;
            this.val$outcomeReceiver = outcomeReceiver;
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onSuccess() {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$9$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onResult(new Object());
                }
            });
        }

        @Override // android.adservices.adselection.AdSelectionOverrideCallback
        public void onFailure(final FledgeErrorResponse failureParcel) {
            Executor executor = this.val$executor;
            final OutcomeReceiver outcomeReceiver = this.val$outcomeReceiver;
            executor.execute(new Runnable() { // from class: android.adservices.adselection.TestAdSelectionManager$9$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    outcomeReceiver.onError(AdServicesStatusUtils.asException(failureParcel));
                }
            });
        }
    }
}
