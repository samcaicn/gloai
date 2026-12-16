package android.net.thread;

import android.annotation.SystemApi;
import android.net.connectivity.android.net.thread.ChannelMaxPower;
import android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver;
import android.net.connectivity.android.net.thread.IOperationReceiver;
import android.net.connectivity.android.net.thread.IOperationalDatasetCallback;
import android.net.connectivity.android.net.thread.IStateCallback;
import android.net.connectivity.android.net.thread.IThreadNetworkController;
import android.net.thread.ThreadNetworkController;
import android.os.Binder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.util.SparseIntArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class ThreadNetworkController {
    public static final int DEVICE_ROLE_CHILD = 2;
    public static final int DEVICE_ROLE_DETACHED = 1;
    public static final int DEVICE_ROLE_LEADER = 4;
    public static final int DEVICE_ROLE_ROUTER = 3;
    public static final int DEVICE_ROLE_STOPPED = 0;
    private static final int POWER_LIMITATION_MAX = 32767;
    private static final int POWER_LIMITATION_MIN = -32768;
    public static final int STATE_DISABLED = 0;
    public static final int STATE_DISABLING = 2;
    public static final int STATE_ENABLED = 1;
    private static final String TAG = "ThreadNetworkController";
    public static final int THREAD_VERSION_1_3 = 4;
    private final IThreadNetworkController mControllerService;
    private final Object mStateCallbackMapLock = new Object();
    private final Map<StateCallback, StateCallbackProxy> mStateCallbackMap = new HashMap();
    private final Object mOpDatasetCallbackMapLock = new Object();
    private final Map<OperationalDatasetCallback, OperationalDatasetCallbackProxy> mOpDatasetCallbackMap = new HashMap();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface DeviceRole {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface EnabledState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ThreadVersion {
    }

    public ThreadNetworkController(IThreadNetworkController controllerService) {
        Objects.requireNonNull(controllerService, "controllerService cannot be null");
        this.mControllerService = controllerService;
    }

    public void setEnabled(boolean enabled, Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        try {
            this.mControllerService.setEnabled(enabled, new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getThreadVersion() {
        try {
            return this.mControllerService.getThreadVersion();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void createRandomizedDataset(String networkName, Executor executor, OutcomeReceiver<ActiveOperationalDataset, ThreadNetworkException> receiver) {
        ActiveOperationalDataset.checkNetworkName(networkName);
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        try {
            this.mControllerService.createRandomizedDataset(networkName, new ActiveDatasetReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public static boolean isAttached(int deviceRole) {
        return deviceRole == 2 || deviceRole == 3 || deviceRole == 4;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface StateCallback {
        void onDeviceRoleChanged(int i);

        default void onPartitionIdChanged(long partitionId) {
        }

        default void onThreadEnableStateChanged(int enabledState) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class StateCallbackProxy extends IStateCallback.Stub {
        private final StateCallback mCallback;
        private final Executor mExecutor;

        StateCallbackProxy(Executor executor, StateCallback callback) {
            this.mExecutor = executor;
            this.mCallback = callback;
        }

        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onDeviceRoleChanged(final int deviceRole) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$StateCallbackProxy$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.StateCallbackProxy.this.lambda$onDeviceRoleChanged$0(deviceRole);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDeviceRoleChanged$0(int deviceRole) {
            this.mCallback.onDeviceRoleChanged(deviceRole);
        }

        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onPartitionIdChanged(final long partitionId) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$StateCallbackProxy$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.StateCallbackProxy.this.lambda$onPartitionIdChanged$1(partitionId);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPartitionIdChanged$1(long partitionId) {
            this.mCallback.onPartitionIdChanged(partitionId);
        }

        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onThreadEnableStateChanged(final int enabled) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$StateCallbackProxy$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.StateCallbackProxy.this.lambda$onThreadEnableStateChanged$2(enabled);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onThreadEnableStateChanged$2(int enabled) {
            this.mCallback.onThreadEnableStateChanged(enabled);
        }
    }

    public void registerStateCallback(Executor executor, StateCallback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mStateCallbackMapLock) {
            if (this.mStateCallbackMap.containsKey(callback)) {
                throw new IllegalArgumentException("callback has already been registered");
            }
            StateCallbackProxy callbackProxy = new StateCallbackProxy(executor, callback);
            this.mStateCallbackMap.put(callback, callbackProxy);
            try {
                this.mControllerService.registerStateCallback(callbackProxy);
            } catch (RemoteException e) {
                this.mStateCallbackMap.remove(callback);
                e.rethrowFromSystemServer();
            }
        }
    }

    public void unregisterStateCallback(StateCallback callback) {
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mStateCallbackMapLock) {
            StateCallbackProxy callbackProxy = this.mStateCallbackMap.get(callback);
            if (callbackProxy == null) {
                throw new IllegalArgumentException("callback hasn't been registered");
            }
            try {
                this.mControllerService.unregisterStateCallback(callbackProxy);
                this.mStateCallbackMap.remove(callback);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface OperationalDatasetCallback {
        void onActiveOperationalDatasetChanged(ActiveOperationalDataset activeOperationalDataset);

        default void onPendingOperationalDatasetChanged(PendingOperationalDataset pendingDataset) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class OperationalDatasetCallbackProxy extends IOperationalDatasetCallback.Stub {
        private final OperationalDatasetCallback mCallback;
        private final Executor mExecutor;

        OperationalDatasetCallbackProxy(Executor executor, OperationalDatasetCallback callback) {
            this.mExecutor = executor;
            this.mCallback = callback;
        }

        @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
        public void onActiveOperationalDatasetChanged(final ActiveOperationalDataset activeDataset) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$OperationalDatasetCallbackProxy$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.OperationalDatasetCallbackProxy.this.lambda$onActiveOperationalDatasetChanged$0(activeDataset);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onActiveOperationalDatasetChanged$0(ActiveOperationalDataset activeDataset) {
            this.mCallback.onActiveOperationalDatasetChanged(activeDataset);
        }

        @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
        public void onPendingOperationalDatasetChanged(final PendingOperationalDataset pendingDataset) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$OperationalDatasetCallbackProxy$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.OperationalDatasetCallbackProxy.this.lambda$onPendingOperationalDatasetChanged$1(pendingDataset);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPendingOperationalDatasetChanged$1(PendingOperationalDataset pendingDataset) {
            this.mCallback.onPendingOperationalDatasetChanged(pendingDataset);
        }
    }

    public void registerOperationalDatasetCallback(Executor executor, OperationalDatasetCallback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mOpDatasetCallbackMapLock) {
            if (this.mOpDatasetCallbackMap.containsKey(callback)) {
                throw new IllegalArgumentException("callback has already been registered");
            }
            OperationalDatasetCallbackProxy callbackProxy = new OperationalDatasetCallbackProxy(executor, callback);
            this.mOpDatasetCallbackMap.put(callback, callbackProxy);
            try {
                this.mControllerService.registerOperationalDatasetCallback(callbackProxy);
            } catch (RemoteException e) {
                this.mOpDatasetCallbackMap.remove(callback);
                e.rethrowFromSystemServer();
            }
        }
    }

    public void unregisterOperationalDatasetCallback(OperationalDatasetCallback callback) {
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mOpDatasetCallbackMapLock) {
            OperationalDatasetCallbackProxy callbackProxy = this.mOpDatasetCallbackMap.get(callback);
            if (callbackProxy == null) {
                throw new IllegalArgumentException("callback hasn't been registered");
            }
            try {
                this.mControllerService.unregisterOperationalDatasetCallback(callbackProxy);
                this.mOpDatasetCallbackMap.remove(callback);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
            }
        }
    }

    public void join(ActiveOperationalDataset activeDataset, Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        Objects.requireNonNull(activeDataset, "activeDataset cannot be null");
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        try {
            this.mControllerService.join(activeDataset, new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void scheduleMigration(PendingOperationalDataset pendingDataset, Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        Objects.requireNonNull(pendingDataset, "pendingDataset cannot be null");
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        try {
            this.mControllerService.scheduleMigration(pendingDataset, new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void leave(Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        try {
            this.mControllerService.leave(new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setTestNetworkAsUpstream(String testNetworkInterfaceName, Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        try {
            this.mControllerService.setTestNetworkAsUpstream(testNetworkInterfaceName, new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public final void setChannelMaxPowers(SparseIntArray channelMaxPowers, Executor executor, OutcomeReceiver<Void, ThreadNetworkException> receiver) {
        Objects.requireNonNull(channelMaxPowers, "channelMaxPowers cannot be null");
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(receiver, "receiver cannot be null");
        if (channelMaxPowers.size() < 1) {
            throw new IllegalArgumentException("channelMaxPowers cannot be empty");
        }
        for (int i = 0; i < channelMaxPowers.size(); i++) {
            int channel = channelMaxPowers.keyAt(i);
            int maxPower = channelMaxPowers.get(channel);
            if (channel < 11 || channel > 26) {
                throw new IllegalArgumentException("Channel " + channel + " exceeds allowed range [11, 26]");
            }
            if (maxPower < POWER_LIMITATION_MIN || maxPower > POWER_LIMITATION_MAX) {
                throw new IllegalArgumentException("Channel power ({channel: " + channel + ", maxPower: " + maxPower + "}) exceeds allowed range [" + POWER_LIMITATION_MIN + ", " + POWER_LIMITATION_MAX + "]");
            }
        }
        try {
            this.mControllerService.setChannelMaxPowers(toChannelMaxPowerArray(channelMaxPowers), new OperationReceiverProxy(executor, receiver));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private static ChannelMaxPower[] toChannelMaxPowerArray(SparseIntArray channelMaxPowers) {
        ChannelMaxPower[] powerArray = new ChannelMaxPower[channelMaxPowers.size()];
        for (int i = 0; i < channelMaxPowers.size(); i++) {
            powerArray[i] = new ChannelMaxPower();
            powerArray[i].channel = channelMaxPowers.keyAt(i);
            powerArray[i].maxPower = channelMaxPowers.get(powerArray[i].channel);
        }
        return powerArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void propagateError(Executor executor, final OutcomeReceiver<T, ThreadNetworkException> receiver, final int errorCode, final String errorMsg) {
        long identity = Binder.clearCallingIdentity();
        try {
            executor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    receiver.onError(new ThreadNetworkException(errorCode, errorMsg));
                }
            });
        } finally {
            Binder.restoreCallingIdentity(identity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class ActiveDatasetReceiverProxy extends IActiveOperationalDatasetReceiver.Stub {
        final Executor mExecutor;
        final OutcomeReceiver<ActiveOperationalDataset, ThreadNetworkException> mResultReceiver;

        ActiveDatasetReceiverProxy(Executor executor, OutcomeReceiver<ActiveOperationalDataset, ThreadNetworkException> resultReceiver) {
            this.mExecutor = executor;
            this.mResultReceiver = resultReceiver;
        }

        @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
        public void onSuccess(final ActiveOperationalDataset dataset) {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$ActiveDatasetReceiverProxy$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.ActiveDatasetReceiverProxy.this.lambda$onSuccess$0(dataset);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(ActiveOperationalDataset dataset) {
            this.mResultReceiver.onResult(dataset);
        }

        @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
        public void onError(int errorCode, String errorMessage) {
            ThreadNetworkController.propagateError(this.mExecutor, this.mResultReceiver, errorCode, errorMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class OperationReceiverProxy extends IOperationReceiver.Stub {
        final Executor mExecutor;
        final OutcomeReceiver<Void, ThreadNetworkException> mResultReceiver;

        OperationReceiverProxy(Executor executor, OutcomeReceiver<Void, ThreadNetworkException> resultReceiver) {
            this.mExecutor = executor;
            this.mResultReceiver = resultReceiver;
        }

        @Override // android.net.connectivity.android.net.thread.IOperationReceiver
        public void onSuccess() {
            long identity = Binder.clearCallingIdentity();
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.thread.ThreadNetworkController$OperationReceiverProxy$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadNetworkController.OperationReceiverProxy.this.lambda$onSuccess$0();
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(identity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0() {
            this.mResultReceiver.onResult(null);
        }

        @Override // android.net.connectivity.android.net.thread.IOperationReceiver
        public void onError(int errorCode, String errorMessage) {
            ThreadNetworkController.propagateError(this.mExecutor, this.mResultReceiver, errorCode, errorMessage);
        }
    }
}
