package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.NetworkProvider;
import android.net.connectivity.android.net.INetworkOfferCallback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkProvider {
    public static final int CMD_CANCEL_REQUEST = 2;
    public static final int CMD_REQUEST_NETWORK = 1;
    public static final int FIRST_PROVIDER_ID = 1;
    public static final int ID_NONE = -1;
    private final Context mContext;
    private final Messenger mMessenger;
    private final String mName;
    private int mProviderId = -1;
    private final ArrayList<NetworkOfferCallbackProxy> mProxies = new ArrayList<>();

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface NetworkOfferCallback {
        void onNetworkNeeded(NetworkRequest networkRequest);

        void onNetworkUnneeded(NetworkRequest networkRequest);
    }

    @SystemApi
    public NetworkProvider(Context context, Looper looper, String name) {
        Handler handler = new Handler(looper) { // from class: android.net.NetworkProvider.1
            @Override // android.os.Handler
            public void handleMessage(Message m) {
                switch (m.what) {
                    case 1:
                        NetworkProvider.this.onNetworkRequested((NetworkRequest) m.obj, m.arg1, m.arg2);
                        return;
                    case 2:
                        NetworkProvider.this.onNetworkRequestWithdrawn((NetworkRequest) m.obj);
                        return;
                    default:
                        Log.e(NetworkProvider.this.mName, "Unhandled message: " + m.what);
                        return;
                }
            }
        };
        this.mContext = context;
        this.mMessenger = new Messenger(handler);
        this.mName = name;
    }

    public Messenger getMessenger() {
        return this.mMessenger;
    }

    public String getName() {
        return this.mName;
    }

    public int getProviderId() {
        return this.mProviderId;
    }

    public void setProviderId(int providerId) {
        this.mProviderId = providerId;
    }

    @SystemApi
    public void onNetworkRequested(NetworkRequest request, int score, int providerId) {
    }

    @SystemApi
    public void onNetworkRequestWithdrawn(NetworkRequest request) {
    }

    @SystemApi
    public void declareNetworkRequestUnfulfillable(NetworkRequest request) {
        ConnectivityManager.from(this.mContext).declareNetworkRequestUnfulfillable(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public class NetworkOfferCallbackProxy extends INetworkOfferCallback.Stub {
        public final NetworkOfferCallback callback;
        private final Executor mExecutor;

        NetworkOfferCallbackProxy(NetworkOfferCallback callback, Executor executor) {
            this.callback = callback;
            this.mExecutor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNetworkNeeded$0(NetworkRequest request) {
            this.callback.onNetworkNeeded(request);
        }

        @Override // android.net.connectivity.android.net.INetworkOfferCallback
        public void onNetworkNeeded(final NetworkRequest request) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.NetworkProvider$NetworkOfferCallbackProxy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkProvider.NetworkOfferCallbackProxy.this.lambda$onNetworkNeeded$0(request);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNetworkUnneeded$1(NetworkRequest request) {
            this.callback.onNetworkUnneeded(request);
        }

        @Override // android.net.connectivity.android.net.INetworkOfferCallback
        public void onNetworkUnneeded(final NetworkRequest request) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.NetworkProvider$NetworkOfferCallbackProxy$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkProvider.NetworkOfferCallbackProxy.this.lambda$onNetworkUnneeded$1(request);
                }
            });
        }
    }

    private NetworkOfferCallbackProxy findProxyForCallback(NetworkOfferCallback cb) {
        synchronized (this.mProxies) {
            Iterator<NetworkOfferCallbackProxy> it = this.mProxies.iterator();
            while (it.hasNext()) {
                NetworkOfferCallbackProxy p = it.next();
                if (p.callback == cb) {
                    return p;
                }
            }
            return null;
        }
    }

    @SystemApi
    public void registerNetworkOffer(NetworkScore score, NetworkCapabilities caps, Executor executor, NetworkOfferCallback callback) {
        int providerId = this.mProviderId;
        if (providerId == -1) {
            return;
        }
        NetworkOfferCallbackProxy proxy = null;
        synchronized (this.mProxies) {
            Iterator<NetworkOfferCallbackProxy> it = this.mProxies.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NetworkOfferCallbackProxy existingProxy = it.next();
                if (existingProxy.callback == callback) {
                    proxy = existingProxy;
                    break;
                }
            }
            if (proxy == null) {
                proxy = new NetworkOfferCallbackProxy(callback, executor);
                this.mProxies.add(proxy);
            }
        }
        ((ConnectivityManager) this.mContext.getSystemService(ConnectivityManager.class)).offerNetwork(providerId, score, caps, proxy);
    }

    @SystemApi
    public void unregisterNetworkOffer(NetworkOfferCallback callback) {
        NetworkOfferCallbackProxy proxy = findProxyForCallback(callback);
        if (proxy == null) {
            return;
        }
        synchronized (this.mProxies) {
            this.mProxies.remove(proxy);
        }
        ((ConnectivityManager) this.mContext.getSystemService(ConnectivityManager.class)).unofferNetwork(proxy);
    }
}
