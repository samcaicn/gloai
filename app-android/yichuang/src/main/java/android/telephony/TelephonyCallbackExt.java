package android.telephony;

import android.os.Binder;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.telephony.TelephonyCallbackExt;
import android.view.Surface;
import com.android.internal.telephony.IPhoneStateListenerExt;
import com.android.internal.util.FunctionalUtils;
import com.oplus.virtualcomm.VirtualCommServiceState;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TelephonyCallbackExt {
    public static final int DEFAULT_PER_PID_REGISTRATION_LIMIT = 50;
    public static final int EVENT_FW_TRIGGER_EVENT = 16;
    public static final int EVENT_IMS_REG_REMAIN_TIME_IND = 4;
    public static final int EVENT_MODEM_DATA_REPORT = 17;
    public static final int EVENT_NETWORK_REJECT_CAUSE = 13;
    public static final int EVENT_NR_STATUS_STATE_CHANGED = 5;
    public static final int EVENT_PLMN_CARRIER_CONFIG_CHANGED = 1;
    public static final int EVENT_POLL_CS_PS_IN_SERVICE = 6;
    public static final int EVENT_POLL_CS_PS_REGSTATE_CHANGE = 14;
    public static final int EVENT_RADIO_POWER_STATE_CHANGED = 15;
    public static final int EVENT_REALTIME_OOS = 8;
    public static final int EVENT_RECORDING_SURFACE_CHANGED = 10;
    public static final int EVENT_SEND_VOSACTION_INFO_RESPONSE = 12;
    public static final int EVENT_SEND_VOSSUPPORT_STATUS_RESPONSE = 11;
    public static final int EVENT_SIM_RECOVERY = 7;
    public static final int EVENT_VIRTUALCOMM_ENABLED_CHANGED = 2;
    public static final int EVENT_VIRTUALCOMM_SERVICE_STATE_CHANGED = 3;
    public static final int EVENT_VM_AUDIO_FOCUS_CHANGED = 9;
    public static final String FLAG_PER_PID_REGISTRATION_LIMIT = "phone_state_listener_per_pid_registration_limit";
    public static final boolean IS_REGISTRATION_LIMIT_ENABLED = true;
    public static final long PHONE_STATE_LISTENER_LIMIT_CHANGE_ID = 150880553;
    public IPhoneStateListenerExt callback;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface FwTriggerEventListener {
        void onTriggerHookEvent(int i, int i2, String str, int i3, long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ImsRemainTimeListener {
        void onImsRemainTimeReported(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ModemDataReportListener {
        void onDataReport(int i, Bundle bundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface NRStatusChangedListener {
        void onNRIconTypeChanged(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface NetworkRejectCauseListener {
        void onNetworkRejectCause(int i, int[] iArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface PlmnCarrierConfigListener {
        void onPlmnCarrierConfigChanged(int i, PersistableBundle persistableBundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface PollCsPsRegStateChgListener {
        void onPollCsPsStateChange(NetworkRegistrationInfo networkRegistrationInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface PollCsPsRspListener {
        void onPollCsPsInService(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RadioPowersStateChangedListener {
        void onRadioPowerStateChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RealtimeOosListener {
        void onRealtimeOos(int i, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface RecordingSurfaceChangedListener {
        void onRecordingSurfaceChanged(int i, Surface surface, int i2, int i3);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SendVosActionInfoResponseListener {
        void handleSendVosActionInfoResponse(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SendVosSupportStatusResponseListener {
        void handleSendVosSupportStatusResponse(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SimRecoveryListener {
        void onSimRecovery(int i, int i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface VirtualCommAudioFocusListener {
        void onVirtualCommAudioFocusChanged(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface VirtualCommEnabledListener {
        void onVirtualcommEnabledChanged(boolean[] zArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface VirtualCommServiceStateListener {
        void onVirtualcommServiceStateChanged(VirtualCommServiceState virtualCommServiceState);
    }

    public void init(Executor executor) {
        if (executor == null) {
            throw new IllegalArgumentException("TelephonyCallbackExt Executor must be non-null");
        }
        this.callback = new IPhoneStateListenerStub(this, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class IPhoneStateListenerStub extends IPhoneStateListenerExt.Stub {
        private Executor mExecutor;
        private WeakReference<TelephonyCallbackExt> mTelephonyCallbackWeakRef;

        IPhoneStateListenerStub(TelephonyCallbackExt telephonyCallbackExt, Executor executor) {
            this.mTelephonyCallbackWeakRef = new WeakReference<>(telephonyCallbackExt);
            this.mExecutor = executor;
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPlmnCarrierConfigChanged(final int slotId, final PersistableBundle result) {
            final PlmnCarrierConfigListener listener = (PlmnCarrierConfigListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda0
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onPlmnCarrierConfigChanged$1(listener, slotId, result);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPlmnCarrierConfigChanged$1(final PlmnCarrierConfigListener listener, final int slotId, final PersistableBundle result) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.PlmnCarrierConfigListener.this.onPlmnCarrierConfigChanged(slotId, result);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onNRIconTypeChanged(final int slotId, final int type) {
            final NRStatusChangedListener listener = (NRStatusChangedListener) this.mTelephonyCallbackWeakRef.get();
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda10
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onNRIconTypeChanged$3(listener, slotId, type);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNRIconTypeChanged$3(final NRStatusChangedListener listener, final int slotId, final int type) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.NRStatusChangedListener.this.onNRIconTypeChanged(slotId, type);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMEnabledChanged(final boolean[] enabled) {
            final VirtualCommEnabledListener listener = (VirtualCommEnabledListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda28
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onVMEnabledChanged$5(listener, enabled);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVMEnabledChanged$5(final VirtualCommEnabledListener listener, final boolean[] enabled) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.VirtualCommEnabledListener.this.onVirtualcommEnabledChanged(enabled);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMServiceStateChanged(final VirtualCommServiceState serviceState) {
            final VirtualCommServiceStateListener listener = (VirtualCommServiceStateListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda7
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onVMServiceStateChanged$7(listener, serviceState);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVMServiceStateChanged$7(final VirtualCommServiceStateListener listener, final VirtualCommServiceState serviceState) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda31
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.VirtualCommServiceStateListener.this.onVirtualcommServiceStateChanged(serviceState);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onImsRemainTimeReported(final String remainTimeData) {
            final ImsRemainTimeListener listener = (ImsRemainTimeListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda19
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onImsRemainTimeReported$9(listener, remainTimeData);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onImsRemainTimeReported$9(final ImsRemainTimeListener listener, final String remainTimeData) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.ImsRemainTimeListener.this.onImsRemainTimeReported(remainTimeData);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPollCsPsInService(final int slotId, final int domain) {
            final PollCsPsRspListener listener = (PollCsPsRspListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda25
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onPollCsPsInService$11(listener, slotId, domain);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPollCsPsInService$11(final PollCsPsRspListener listener, final int slotId, final int domain) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.PollCsPsRspListener.this.onPollCsPsInService(slotId, domain);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onSimRecovery(final int slotId, final int stat) {
            final SimRecoveryListener listener = (SimRecoveryListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda8
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onSimRecovery$13(listener, slotId, stat);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSimRecovery$13(final SimRecoveryListener listener, final int slotId, final int stat) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.SimRecoveryListener.this.onSimRecovery(slotId, stat);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRealtimeOos(final int slotId, final boolean oos) {
            final RealtimeOosListener listener = (RealtimeOosListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda2
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onRealtimeOos$15(listener, slotId, oos);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRealtimeOos$15(final RealtimeOosListener listener, final int slotId, final boolean oos) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.RealtimeOosListener.this.onRealtimeOos(slotId, oos);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMAudioFocusChanged(final int focusDev) {
            final VirtualCommAudioFocusListener listener = (VirtualCommAudioFocusListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda9
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onVMAudioFocusChanged$17(listener, focusDev);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVMAudioFocusChanged$17(final VirtualCommAudioFocusListener listener, final int focusDev) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.VirtualCommAudioFocusListener.this.onVirtualCommAudioFocusChanged(focusDev);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRecordingSurfaceChanged(final int phoneId, final Surface surface, final int width, final int height) {
            final RecordingSurfaceChangedListener listener = (RecordingSurfaceChangedListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda12
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onRecordingSurfaceChanged$19(listener, phoneId, surface, width, height);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRecordingSurfaceChanged$19(final RecordingSurfaceChangedListener listener, final int phoneId, final Surface surface, final int width, final int height) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda26
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.RecordingSurfaceChangedListener.this.onRecordingSurfaceChanged(phoneId, surface, width, height);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void handleSendVosSupportStatusResponse(final int phoneId, final int result) {
            final SendVosSupportStatusResponseListener listener = (SendVosSupportStatusResponseListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda29
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$handleSendVosSupportStatusResponse$21(listener, phoneId, result);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleSendVosSupportStatusResponse$21(final SendVosSupportStatusResponseListener listener, final int phoneId, final int result) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda33
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.SendVosSupportStatusResponseListener.this.handleSendVosSupportStatusResponse(phoneId, result);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void handleSendVosActionInfoResponse(final int phoneId, final int result) {
            final SendVosActionInfoResponseListener listener = (SendVosActionInfoResponseListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda6
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$handleSendVosActionInfoResponse$23(listener, phoneId, result);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleSendVosActionInfoResponse$23(final SendVosActionInfoResponseListener listener, final int phoneId, final int result) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.SendVosActionInfoResponseListener.this.handleSendVosActionInfoResponse(phoneId, result);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onNetworkRejectCause(final int slotId, final int[] data) {
            final NetworkRejectCauseListener listener = (NetworkRejectCauseListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda5
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onNetworkRejectCause$25(listener, slotId, data);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNetworkRejectCause$25(final NetworkRejectCauseListener listener, final int slotId, final int[] data) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.NetworkRejectCauseListener.this.onNetworkRejectCause(slotId, data);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPollCsPsStateChange(final NetworkRegistrationInfo nri) {
            final PollCsPsRegStateChgListener listener = (PollCsPsRegStateChgListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda3
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onPollCsPsStateChange$27(listener, nri);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPollCsPsStateChange$27(final PollCsPsRegStateChgListener listener, final NetworkRegistrationInfo nri) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda32
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.PollCsPsRegStateChgListener.this.onPollCsPsStateChange(nri);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRadioPowerState(final int radioPowerState) {
            final RadioPowersStateChangedListener listener = (RadioPowersStateChangedListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda18
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onRadioPowerState$29(listener, radioPowerState);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRadioPowerState$29(final RadioPowersStateChangedListener listener, final int radioPowerState) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.RadioPowersStateChangedListener.this.onRadioPowerStateChanged(radioPowerState);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onTriggerHookEvent(final int eventId, final int pid, final String pkgName, final int uid, final long elapsedTime) {
            Rlog.d("TelephonyCallbackExt", "onTriggerHookEvent enter");
            final FwTriggerEventListener listener = (FwTriggerEventListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                Rlog.d("TelephonyCallbackExt", "listener is null");
            } else {
                Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda14
                    public final void runOrThrow() {
                        TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onTriggerHookEvent$31(listener, eventId, pid, pkgName, uid, elapsedTime);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTriggerHookEvent$31(final FwTriggerEventListener listener, final int eventId, final int pid, final String pkgName, final int uid, final long elapsedTime) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.FwTriggerEventListener.this.onTriggerHookEvent(eventId, pid, pkgName, uid, elapsedTime);
                }
            });
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onDataReport(final int slotId, final Bundle data) {
            Rlog.d("TelephonyCallbackExt", "onDataReport enter");
            final ModemDataReportListener listener = (ModemDataReportListener) this.mTelephonyCallbackWeakRef.get();
            if (listener == null) {
                return;
            }
            Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda23
                public final void runOrThrow() {
                    TelephonyCallbackExt.IPhoneStateListenerStub.this.lambda$onDataReport$33(listener, slotId, data);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDataReport$33(final ModemDataReportListener listener, final int slotId, final Bundle data) throws Exception {
            this.mExecutor.execute(new Runnable() { // from class: android.telephony.TelephonyCallbackExt$IPhoneStateListenerStub$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    TelephonyCallbackExt.ModemDataReportListener.this.onDataReport(slotId, data);
                }
            });
        }
    }
}
