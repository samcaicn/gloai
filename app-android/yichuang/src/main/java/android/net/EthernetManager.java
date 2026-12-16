package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.EthernetManager;
import android.net.IEthernetServiceListener;
import android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver;
import android.net.connectivity.android.net.ITetheredInterfaceCallback;
import android.net.connectivity.com.android.modules.utils.BackgroundThread;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.util.ArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class EthernetManager {

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int ETHERNET_STATE_DISABLED = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int ETHERNET_STATE_ENABLED = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int ROLE_CLIENT = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int ROLE_NONE = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int ROLE_SERVER = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int STATE_ABSENT = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int STATE_LINK_DOWN = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int STATE_LINK_UP = 2;
    private static final String TAG = "EthernetManager";
    private final IEthernetManager mService;
    private final ArrayMap<InterfaceStateListener, IEthernetServiceListener> mIfaceServiceListeners = new ArrayMap<>();
    private final ArrayMap<IntConsumer, IEthernetServiceListener> mStateServiceListeners = new ArrayMap<>();
    final Object mListenerLock = new Object();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface InterfaceState {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface InterfaceStateListener {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        void onInterfaceStateChanged(String str, int i, int i2, IpConfiguration ipConfiguration);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Role {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface TetheredInterfaceCallback {
        void onAvailable(String str);

        void onUnavailable();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface Listener extends InterfaceStateListener {
        void onAvailabilityChanged(String str, boolean z);

        @Override // android.net.EthernetManager.InterfaceStateListener
        default void onInterfaceStateChanged(String iface, int state, int role, IpConfiguration configuration) {
            onAvailabilityChanged(iface, state >= 2);
        }
    }

    public EthernetManager(Context context, IEthernetManager service) {
        this.mService = service;
    }

    public IpConfiguration getConfiguration(String iface) {
        try {
            return this.mService.getConfiguration(iface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setConfiguration(String iface, IpConfiguration config) {
        try {
            this.mService.setConfiguration(iface, config);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isAvailable() {
        return getAvailableInterfaces().length > 0;
    }

    public boolean isAvailable(String iface) {
        try {
            return this.mService.isAvailable(iface);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void addListener(Listener listener) {
        addListener(listener, BackgroundThread.getExecutor());
    }

    public void addListener(Listener listener, Executor executor) {
        addInterfaceStateListener(executor, listener);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addInterfaceStateListener(Executor executor, InterfaceStateListener listener) {
        if (listener == null || executor == null) {
            throw new NullPointerException("listener and executor must not be null");
        }
        IEthernetServiceListener.Stub serviceListener = new AnonymousClass1(executor, listener);
        synchronized (this.mListenerLock) {
            addServiceListener(serviceListener);
            this.mIfaceServiceListeners.put(listener, serviceListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.net.EthernetManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public class AnonymousClass1 extends IEthernetServiceListener.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ InterfaceStateListener val$listener;

        AnonymousClass1(Executor executor, InterfaceStateListener interfaceStateListener) {
            this.val$executor = executor;
            this.val$listener = interfaceStateListener;
        }

        @Override // android.net.IEthernetServiceListener
        public void onEthernetStateChanged(int state) {
        }

        @Override // android.net.IEthernetServiceListener
        public void onInterfaceStateChanged(final String iface, final int state, final int role, final IpConfiguration configuration) {
            Executor executor = this.val$executor;
            final InterfaceStateListener interfaceStateListener = this.val$listener;
            executor.execute(new Runnable() { // from class: android.net.EthernetManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EthernetManager.InterfaceStateListener.this.onInterfaceStateChanged(iface, state, role, configuration);
                }
            });
        }
    }

    private void addServiceListener(IEthernetServiceListener listener) {
        try {
            this.mService.addListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public String[] getAvailableInterfaces() {
        try {
            return this.mService.getAvailableInterfaces();
        } catch (RemoteException e) {
            throw e.rethrowAsRuntimeException();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void removeInterfaceStateListener(InterfaceStateListener listener) {
        Objects.requireNonNull(listener);
        synchronized (this.mListenerLock) {
            maybeRemoveServiceListener(this.mIfaceServiceListeners.remove(listener));
        }
    }

    private void maybeRemoveServiceListener(IEthernetServiceListener listener) {
        if (listener == null) {
            return;
        }
        try {
            this.mService.removeListener(listener);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void removeListener(Listener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("listener must not be null");
        }
        removeInterfaceStateListener(listener);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setIncludeTestInterfaces(boolean include) {
        try {
            this.mService.setIncludeTestInterfaces(include);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class TetheredInterfaceRequest {
        private final ITetheredInterfaceCallback mCb;
        private final IEthernetManager mService;

        private TetheredInterfaceRequest(IEthernetManager service, ITetheredInterfaceCallback cb) {
            this.mService = service;
            this.mCb = cb;
        }

        public void release() {
            try {
                this.mService.releaseTetheredInterface(this.mCb);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
            }
        }
    }

    public TetheredInterfaceRequest requestTetheredInterface(Executor executor, TetheredInterfaceCallback callback) {
        Objects.requireNonNull(callback, "Callback must be non-null");
        Objects.requireNonNull(executor, "Executor must be non-null");
        ITetheredInterfaceCallback cbInternal = new AnonymousClass2(executor, callback);
        try {
            this.mService.requestTetheredInterface(cbInternal);
            return new TetheredInterfaceRequest(this.mService, cbInternal);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* renamed from: android.net.EthernetManager$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    class AnonymousClass2 extends ITetheredInterfaceCallback.Stub {
        final /* synthetic */ TetheredInterfaceCallback val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(Executor executor, TetheredInterfaceCallback tetheredInterfaceCallback) {
            this.val$executor = executor;
            this.val$callback = tetheredInterfaceCallback;
        }

        @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
        public void onAvailable(final String iface) {
            Executor executor = this.val$executor;
            final TetheredInterfaceCallback tetheredInterfaceCallback = this.val$callback;
            executor.execute(new Runnable() { // from class: android.net.EthernetManager$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EthernetManager.TetheredInterfaceCallback.this.onAvailable(iface);
                }
            });
        }

        @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
        public void onUnavailable() {
            Executor executor = this.val$executor;
            final TetheredInterfaceCallback tetheredInterfaceCallback = this.val$callback;
            executor.execute(new Runnable() { // from class: android.net.EthernetManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EthernetManager.TetheredInterfaceCallback.this.onUnavailable();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class NetworkInterfaceOutcomeReceiver extends INetworkInterfaceOutcomeReceiver.Stub {
        private final OutcomeReceiver<String, EthernetNetworkManagementException> mCallback;
        private final Executor mExecutor;

        NetworkInterfaceOutcomeReceiver(Executor executor, OutcomeReceiver<String, EthernetNetworkManagementException> callback) {
            Objects.requireNonNull(executor, "Pass a non-null executor");
            Objects.requireNonNull(callback, "Pass a non-null callback");
            this.mExecutor = executor;
            this.mCallback = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResult$0(String iface) {
            this.mCallback.onResult(iface);
        }

        @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
        public void onResult(final String iface) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.EthernetManager$NetworkInterfaceOutcomeReceiver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EthernetManager.NetworkInterfaceOutcomeReceiver.this.lambda$onResult$0(iface);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(EthernetNetworkManagementException e) {
            this.mCallback.onError(e);
        }

        @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
        public void onError(final EthernetNetworkManagementException e) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.EthernetManager$NetworkInterfaceOutcomeReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EthernetManager.NetworkInterfaceOutcomeReceiver.this.lambda$onError$1(e);
                }
            });
        }
    }

    private NetworkInterfaceOutcomeReceiver makeNetworkInterfaceOutcomeReceiver(Executor executor, OutcomeReceiver<String, EthernetNetworkManagementException> callback) {
        if (callback != null) {
            Objects.requireNonNull(executor, "Pass a non-null executor, or a null callback");
        }
        if (callback == null) {
            return null;
        }
        NetworkInterfaceOutcomeReceiver proxy = new NetworkInterfaceOutcomeReceiver(executor, callback);
        return proxy;
    }

    @SystemApi
    public void updateConfiguration(String iface, EthernetNetworkUpdateRequest request, Executor executor, OutcomeReceiver<String, EthernetNetworkManagementException> callback) {
        Objects.requireNonNull(iface, "iface must be non-null");
        Objects.requireNonNull(request, "request must be non-null");
        NetworkInterfaceOutcomeReceiver proxy = makeNetworkInterfaceOutcomeReceiver(executor, callback);
        try {
            this.mService.updateConfiguration(iface, request, proxy);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void enableInterface(String iface, Executor executor, OutcomeReceiver<String, EthernetNetworkManagementException> callback) {
        Objects.requireNonNull(iface, "iface must be non-null");
        NetworkInterfaceOutcomeReceiver proxy = makeNetworkInterfaceOutcomeReceiver(executor, callback);
        try {
            this.mService.enableInterface(iface, proxy);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void disableInterface(String iface, Executor executor, OutcomeReceiver<String, EthernetNetworkManagementException> callback) {
        Objects.requireNonNull(iface, "iface must be non-null");
        NetworkInterfaceOutcomeReceiver proxy = makeNetworkInterfaceOutcomeReceiver(executor, callback);
        try {
            this.mService.disableInterface(iface, proxy);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setEthernetEnabled(boolean enabled) {
        try {
            this.mService.setEthernetEnabled(enabled);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addEthernetStateListener(Executor executor, IntConsumer listener) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(listener);
        IEthernetServiceListener.Stub serviceListener = new AnonymousClass3(executor, listener);
        synchronized (this.mListenerLock) {
            addServiceListener(serviceListener);
            this.mStateServiceListeners.put(listener, serviceListener);
        }
    }

    /* renamed from: android.net.EthernetManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    class AnonymousClass3 extends IEthernetServiceListener.Stub {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ IntConsumer val$listener;

        AnonymousClass3(Executor executor, IntConsumer intConsumer) {
            this.val$executor = executor;
            this.val$listener = intConsumer;
        }

        @Override // android.net.IEthernetServiceListener
        public void onEthernetStateChanged(final int state) {
            Executor executor = this.val$executor;
            final IntConsumer intConsumer = this.val$listener;
            executor.execute(new Runnable() { // from class: android.net.EthernetManager$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(state);
                }
            });
        }

        @Override // android.net.IEthernetServiceListener
        public void onInterfaceStateChanged(String iface, int state, int role, IpConfiguration configuration) {
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void removeEthernetStateListener(IntConsumer listener) {
        Objects.requireNonNull(listener);
        synchronized (this.mListenerLock) {
            maybeRemoveServiceListener(this.mStateServiceListeners.remove(listener));
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public List<String> getInterfaceList() {
        try {
            return this.mService.getInterfaceList();
        } catch (RemoteException e) {
            throw e.rethrowAsRuntimeException();
        }
    }
}
