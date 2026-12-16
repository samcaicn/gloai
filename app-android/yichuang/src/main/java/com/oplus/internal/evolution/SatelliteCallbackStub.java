package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.RemoteException;
import android.util.ArraySet;
import com.android.internal.util.FunctionalUtils;
import com.oplus.evolution.RsmcKeyAuthResult;
import com.oplus.evolution.RsmcMailSynchronizeData;
import com.oplus.evolution.RsmcReceiveSms;
import com.oplus.evolution.RsmcSendStatus;
import com.oplus.evolution.RsmcStateInfo;
import com.oplus.evolution.SatelliteCallback;
import com.oplus.evolution.SatelliteNasInfo;
import com.oplus.evolution.SatelliteServiceState;
import com.oplus.evolution.SatelliteSignalStrength;
import com.oplus.internal.evolution.ISatelliteCallback;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteCallbackStub extends ISatelliteCallback.Stub {
    private Executor mExecutor;
    private WeakReference<SatelliteCallback> mSatelliteCallbackWeakRef;

    /* JADX INFO: Access modifiers changed from: protected */
    public void setExecutorAndCallback(Executor executor, SatelliteCallback callback) {
        this.mExecutor = executor;
        this.mSatelliteCallbackWeakRef = new WeakReference<>(callback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Set<Integer> getEvents() {
        Set<Integer> events = new ArraySet<>();
        if (this.mSatelliteCallbackWeakRef == null || this.mExecutor == null) {
            return events;
        }
        SatelliteCallback callback = this.mSatelliteCallbackWeakRef.get();
        if (callback == null) {
            return events;
        }
        if (callback instanceof SatelliteCallback.SignalStrengthChangedListener) {
            events.add(2);
        }
        if (callback instanceof SatelliteCallback.CallStateChangedListener) {
            events.add(1);
        }
        if (callback instanceof SatelliteCallback.ServiceStateChangedListener) {
            events.add(3);
        }
        if (callback instanceof SatelliteCallback.RadioStateChangedListener) {
            events.add(4);
        }
        if (callback instanceof SatelliteCallback.ModeStateChangedListener) {
            events.add(5);
        }
        if (callback instanceof SatelliteCallback.TemperatureChangedListener) {
            events.add(6);
        }
        if (callback instanceof SatelliteCallback.AudioAntennaTypeListener) {
            events.add(7);
        }
        if (callback instanceof SatelliteCallback.SatelliteNasInfoListener) {
            events.add(8);
        }
        if (callback instanceof SatelliteCallback.ModeCapabilityChangedListener) {
            events.add(9);
        }
        if (callback instanceof SatelliteCallback.SmsStateChangedListener) {
            events.add(10);
        }
        if (callback instanceof SatelliteCallback.RsmcSysStatusListener) {
            events.add(11);
        }
        if (callback instanceof SatelliteCallback.RsmcStateInfoListener) {
            events.add(12);
        }
        if (callback instanceof SatelliteCallback.RmscSendStatusListener) {
            events.add(13);
        }
        if (callback instanceof SatelliteCallback.RsmcReceiveSmcSmsListener) {
            events.add(14);
        }
        if (callback instanceof SatelliteCallback.RsmcServiceStatusListener) {
            events.add(15);
        }
        if (callback instanceof SatelliteCallback.RsmcEnableListener) {
            events.add(16);
        }
        if (callback instanceof SatelliteCallback.RsmcOperatorChangedListener) {
            events.add(17);
        }
        if (callback instanceof SatelliteCallback.RsmcKeyAuthResultListener) {
            events.add(18);
        }
        if (callback instanceof SatelliteCallback.RsmcProcessStateListener) {
            events.add(19);
        }
        if (callback instanceof SatelliteCallback.RsmcSyncMailListener) {
            events.add(20);
        }
        return events;
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onCallStateChanged(final int newState) throws RemoteException {
        final SatelliteCallback.CallStateChangedListener listener = (SatelliteCallback.CallStateChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda39
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onCallStateChanged$1(listener, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallStateChanged$1(final SatelliteCallback.CallStateChangedListener listener, final int newState) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.CallStateChangedListener.this.onCallStateChanged(newState);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onSmsStateChanged(final int newState) throws RemoteException {
        final SatelliteCallback.SmsStateChangedListener listener = (SatelliteCallback.SmsStateChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda0
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onSmsStateChanged$3(listener, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSmsStateChanged$3(final SatelliteCallback.SmsStateChangedListener listener, final int newState) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.SmsStateChangedListener.this.onSmsStateChanged(newState);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onServiceStateChanged(final SatelliteServiceState newSs) throws RemoteException {
        final SatelliteCallback.ServiceStateChangedListener listener = (SatelliteCallback.ServiceStateChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda36
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onServiceStateChanged$5(listener, newSs);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceStateChanged$5(final SatelliteCallback.ServiceStateChangedListener listener, final SatelliteServiceState newSs) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.ServiceStateChangedListener.this.onServiceStateChanged(newSs);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onSignalStrengthChanged(final SatelliteSignalStrength newSignal) throws RemoteException {
        final SatelliteCallback.SignalStrengthChangedListener listener = (SatelliteCallback.SignalStrengthChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda38
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onSignalStrengthChanged$7(listener, newSignal);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSignalStrengthChanged$7(final SatelliteCallback.SignalStrengthChangedListener listener, final SatelliteSignalStrength newSignal) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.SignalStrengthChangedListener.this.onSignalStrengthChanged(newSignal);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRadioStateChanged(final boolean avalible, final boolean refresh) throws RemoteException {
        final SatelliteCallback.RadioStateChangedListener listener = (SatelliteCallback.RadioStateChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda35
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRadioStateChanged$9(listener, avalible, refresh);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRadioStateChanged$9(final SatelliteCallback.RadioStateChangedListener listener, final boolean avalible, final boolean refresh) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RadioStateChangedListener.this.onRadioStateChanged(avalible, refresh);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onModeStateStateChanged(final int mode, final boolean enable) throws RemoteException {
        final SatelliteCallback.ModeStateChangedListener listener = (SatelliteCallback.ModeStateChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda10
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onModeStateStateChanged$11(listener, mode, enable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onModeStateStateChanged$11(final SatelliteCallback.ModeStateChangedListener listener, final int mode, final boolean enable) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.ModeStateChangedListener.this.onModeStateStateChanged(mode, enable);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onTemperatureChanged(final int type, final double temp) throws RemoteException {
        final SatelliteCallback.TemperatureChangedListener listener = (SatelliteCallback.TemperatureChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda7
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onTemperatureChanged$13(listener, type, temp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTemperatureChanged$13(final SatelliteCallback.TemperatureChangedListener listener, final int type, final double temp) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.TemperatureChangedListener.this.onTemperatureChanged(type, temp);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onAudioAntennaTypeChanged(final int type) throws RemoteException {
        final SatelliteCallback.AudioAntennaTypeListener listener = (SatelliteCallback.AudioAntennaTypeListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda12
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onAudioAntennaTypeChanged$15(listener, type);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAudioAntennaTypeChanged$15(final SatelliteCallback.AudioAntennaTypeListener listener, final int type) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.AudioAntennaTypeListener.this.onAudioAntennaTypeChanged(type);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onNasInfoChanged(final SatelliteNasInfo info) throws RemoteException {
        final SatelliteCallback.SatelliteNasInfoListener listener = (SatelliteCallback.SatelliteNasInfoListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda17
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onNasInfoChanged$17(listener, info);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNasInfoChanged$17(final SatelliteCallback.SatelliteNasInfoListener listener, final SatelliteNasInfo info) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.SatelliteNasInfoListener.this.onNasInfoChanged(info);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onModeCapabilityChanged(final int mode) throws RemoteException {
        final SatelliteCallback.ModeCapabilityChangedListener listener = (SatelliteCallback.ModeCapabilityChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda24
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onModeCapabilityChanged$19(listener, mode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onModeCapabilityChanged$19(final SatelliteCallback.ModeCapabilityChangedListener listener, final int mode) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.ModeCapabilityChangedListener.this.onModeCapabilityChanged(mode);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcSysStatusChanged(final int status, final int cause) throws RemoteException {
        final SatelliteCallback.RsmcSysStatusListener listener = (SatelliteCallback.RsmcSysStatusListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda28
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcSysStatusChanged$21(listener, status, cause);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcSysStatusChanged$21(final SatelliteCallback.RsmcSysStatusListener listener, final int status, final int cause) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcSysStatusListener.this.onRsmcSysStatus(status, cause);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcStateInfoChanged(final RsmcStateInfo info) throws RemoteException {
        final SatelliteCallback.RsmcStateInfoListener listener = (SatelliteCallback.RsmcStateInfoListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda18
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcStateInfoChanged$23(listener, info);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcStateInfoChanged$23(final SatelliteCallback.RsmcStateInfoListener listener, final RsmcStateInfo info) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcStateInfoListener.this.onRsmcStateInfo(info);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcSendStatus(final int operator, final RsmcSendStatus sendSmsStatus) throws RemoteException {
        final SatelliteCallback.RmscSendStatusListener listener = (SatelliteCallback.RmscSendStatusListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda23
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcSendStatus$25(listener, operator, sendSmsStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcSendStatus$25(final SatelliteCallback.RmscSendStatusListener listener, final int operator, final RsmcSendStatus sendSmsStatus) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RmscSendStatusListener.this.onRsmcSendStatus(operator, sendSmsStatus);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcReceiveSmcSms(final int operator, final RsmcReceiveSms receiveSms) throws RemoteException {
        final SatelliteCallback.RsmcReceiveSmcSmsListener listener = (SatelliteCallback.RsmcReceiveSmcSmsListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda15
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcReceiveSmcSms$27(listener, operator, receiveSms);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcReceiveSmcSms$27(final SatelliteCallback.RsmcReceiveSmcSmsListener listener, final int operator, final RsmcReceiveSms receiveSms) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcReceiveSmcSmsListener.this.onRsmcReceiveSmcSms(operator, receiveSms);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcServiceStatus(final boolean isInService, final int cause) throws RemoteException {
        final SatelliteCallback.RsmcServiceStatusListener listener = (SatelliteCallback.RsmcServiceStatusListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda6
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcServiceStatus$29(listener, isInService, cause);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcServiceStatus$29(final SatelliteCallback.RsmcServiceStatusListener listener, final boolean isInService, final int cause) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda37
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcServiceStatusListener.this.onRsmcServiceStatus(isInService, cause);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcEnableChanged(final boolean enable) throws RemoteException {
        final SatelliteCallback.RsmcEnableListener listener = (SatelliteCallback.RsmcEnableListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda33
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcEnableChanged$31(listener, enable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcEnableChanged$31(final SatelliteCallback.RsmcEnableListener listener, final boolean enable) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcEnableListener.this.onRsmcEnableStatus(enable);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcOperatorChanged(final int opr) throws RemoteException {
        final SatelliteCallback.RsmcOperatorChangedListener listener = (SatelliteCallback.RsmcOperatorChangedListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda31
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcOperatorChanged$33(listener, opr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcOperatorChanged$33(final SatelliteCallback.RsmcOperatorChangedListener listener, final int opr) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcOperatorChangedListener.this.onRsmcOperatorStatus(opr);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcKeyAuthResultChanged(final int operator, final RsmcKeyAuthResult result) throws RemoteException {
        final SatelliteCallback.RsmcKeyAuthResultListener listener = (SatelliteCallback.RsmcKeyAuthResultListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda34
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcKeyAuthResultChanged$35(listener, operator, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcKeyAuthResultChanged$35(final SatelliteCallback.RsmcKeyAuthResultListener listener, final int operator, final RsmcKeyAuthResult result) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcKeyAuthResultListener.this.onRsmcKeyAuthResult(operator, result);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcProcessStateChanged(final boolean fwService, final boolean nativeService) throws RemoteException {
        final SatelliteCallback.RsmcProcessStateListener listener = (SatelliteCallback.RsmcProcessStateListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda26
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcProcessStateChanged$37(listener, fwService, nativeService);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcProcessStateChanged$37(final SatelliteCallback.RsmcProcessStateListener listener, final boolean fwService, final boolean nativeService) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcProcessStateListener.this.onRsmcProcessStateResult(fwService, nativeService);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteCallback
    public void onRsmcSyncMessageResult(final int operator, final RsmcMailSynchronizeData[] syncData) throws RemoteException {
        final SatelliteCallback.RsmcSyncMailListener listener = (SatelliteCallback.RsmcSyncMailListener) this.mSatelliteCallbackWeakRef.get();
        if (listener == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda1
            public final void runOrThrow() {
                SatelliteCallbackStub.this.lambda$onRsmcSyncMessageResult$39(listener, operator, syncData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRsmcSyncMessageResult$39(final SatelliteCallback.RsmcSyncMailListener listener, final int operator, final RsmcMailSynchronizeData[] syncData) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteCallbackStub$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteCallback.RsmcSyncMailListener.this.onRsmcSyncMailResult(operator, syncData);
            }
        });
    }
}
