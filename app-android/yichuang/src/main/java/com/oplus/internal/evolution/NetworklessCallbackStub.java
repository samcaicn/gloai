package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.RemoteException;
import android.util.ArraySet;
import com.android.internal.util.FunctionalUtils;
import com.oplus.evolution.NetworklessCallback;
import com.oplus.evolution.NetworklessDevice;
import com.oplus.internal.evolution.INetworklessCallback;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworklessCallbackStub extends INetworklessCallback.Stub {
    private WeakReference<NetworklessCallback> mCallbackWeakRef;
    private Executor mExecutor;

    public void setExecutorAndCallback(Executor executor, NetworklessCallback callback) {
        this.mExecutor = executor;
        this.mCallbackWeakRef = new WeakReference<>(callback);
    }

    public Set<Integer> getEvents() {
        Set<Integer> events = new ArraySet<>();
        if (this.mCallbackWeakRef == null || this.mExecutor == null) {
            return events;
        }
        NetworklessCallback callback = this.mCallbackWeakRef.get();
        if (callback == null) {
            return events;
        }
        if (callback instanceof NetworklessCallback.NearDeviceChangedListener) {
            events.add(0);
        }
        if (callback instanceof NetworklessCallback.CallStateChangedListener) {
            events.add(1);
        }
        if (callback instanceof NetworklessCallback.SwitchStateChangedListener) {
            events.add(2);
        }
        if (callback instanceof NetworklessCallback.OperatingModeChangedListener) {
            events.add(3);
        }
        if (callback instanceof NetworklessCallback.DeviceSupportChangedListener) {
            events.add(4);
        }
        if (callback instanceof NetworklessCallback.DeviceDiscoveryFinishedListener) {
            events.add(5);
        }
        return events;
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onNearDevicesChanges(final int code, final List<NetworklessDevice> devices) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.NearDeviceChangedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onNearDevicesChanges$2(code, devices, (NetworklessCallback.NearDeviceChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNearDevicesChanges$2(final int code, final List devices, final NetworklessCallback.NearDeviceChangedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda8
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onNearDevicesChanges$1(l, code, devices);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNearDevicesChanges$1(final NetworklessCallback.NearDeviceChangedListener l, final int code, final List devices) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.NearDeviceChangedListener.this.onNearDeviceChanged(code, devices);
            }
        });
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onCallStateChanged(final int newState) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.CallStateChangedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onCallStateChanged$5(newState, (NetworklessCallback.CallStateChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallStateChanged$5(final int newState, final NetworklessCallback.CallStateChangedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda10
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onCallStateChanged$4(l, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallStateChanged$4(final NetworklessCallback.CallStateChangedListener l, final int newState) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.CallStateChangedListener.this.onCallStateChanged(newState);
            }
        });
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onSwitchStateChanged(final boolean newState) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.SwitchStateChangedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda13
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onSwitchStateChanged$8(newState, (NetworklessCallback.SwitchStateChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSwitchStateChanged$8(final boolean newState, final NetworklessCallback.SwitchStateChangedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda14
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onSwitchStateChanged$7(l, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSwitchStateChanged$7(final NetworklessCallback.SwitchStateChangedListener l, final boolean newState) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.SwitchStateChangedListener.this.onSwitchStateChanged(newState);
            }
        });
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onOperatingStateChanged(final int newState) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.OperatingModeChangedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda15
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onOperatingStateChanged$11(newState, (NetworklessCallback.OperatingModeChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onOperatingStateChanged$11(final int newState, final NetworklessCallback.OperatingModeChangedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda3
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onOperatingStateChanged$10(l, newState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onOperatingStateChanged$10(final NetworklessCallback.OperatingModeChangedListener l, final int newState) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.OperatingModeChangedListener.this.onOperatingModeChanged(newState);
            }
        });
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onDeviceSupportChanged(final boolean support) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.DeviceSupportChangedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onDeviceSupportChanged$14(support, (NetworklessCallback.DeviceSupportChangedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDeviceSupportChanged$14(final boolean support, final NetworklessCallback.DeviceSupportChangedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda9
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onDeviceSupportChanged$13(l, support);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDeviceSupportChanged$13(final NetworklessCallback.DeviceSupportChangedListener l, final boolean support) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.DeviceSupportChangedListener.this.onDeviceSupportChanged(support);
            }
        });
    }

    @Override // com.oplus.internal.evolution.INetworklessCallback
    public void onDeviceDiscoveryFinished(final List<NetworklessDevice> devices) throws RemoteException {
        Optional.ofNullable((NetworklessCallback.DeviceDiscoveryFinishedListener) this.mCallbackWeakRef.get()).ifPresent(new Consumer() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda7
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                NetworklessCallbackStub.this.lambda$onDeviceDiscoveryFinished$17(devices, (NetworklessCallback.DeviceDiscoveryFinishedListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDeviceDiscoveryFinished$17(final List devices, final NetworklessCallback.DeviceDiscoveryFinishedListener l) {
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda2
            public final void runOrThrow() {
                NetworklessCallbackStub.this.lambda$onDeviceDiscoveryFinished$16(l, devices);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDeviceDiscoveryFinished$16(final NetworklessCallback.DeviceDiscoveryFinishedListener l, final List devices) throws Exception {
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.internal.evolution.NetworklessCallbackStub$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                NetworklessCallback.DeviceDiscoveryFinishedListener.this.onDeviceDiscoveryFinished(devices);
            }
        });
    }
}
