package com.oplus.wrapper.net;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ConnectivityManagerWrapper {
    public static final String ACTION_TETHER_STATE_CHANGED = "android.net.conn.TETHER_STATE_CHANGED";
    private static final String TAG = "CMWrapper";
    public static final int TYPE_NONE = -1;
    private android.net.ConnectivityManager mConnectivityManager;
    private NetworkCallback mWrapper = null;
    private ConnectivityManager.NetworkCallback mDefaultNetworkCallback = null;
    private NetworkCallback mDefaultNetworkWrapper = null;
    private ConnectivityManager.NetworkCallback mRequestNetworkCallback = null;
    private NetworkCallback mRequestNetworkWrapper = null;
    private ConnectivityManager.NetworkCallback mNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.oplus.wrapper.net.ConnectivityManagerWrapper.3
        public void onAvailable(Network network, android.net.NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean blocked) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onAvailable(network, networkCapabilities, linkProperties, blocked);
            }
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onAvailable(network);
            }
        }

        public void onPreCheck(Network network) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onPreCheck(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onAvailable(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int maxMsToLive) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onLosing(network, maxMsToLive);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onLost(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onUnavailable();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, android.net.NetworkCapabilities networkCapabilities) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onCapabilitiesChanged(network, networkCapabilities);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onLinkPropertiesChanged(network, linkProperties);
            }
        }

        public void onNetworkSuspended(Network network) {
            ConnectivityManagerWrapper.this.mWrapper.onNetworkSuspended(network);
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onPreCheck(network);
            }
        }

        public void onNetworkResumed(Network network) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onNetworkResumed(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean blocked) {
            if (ConnectivityManagerWrapper.this.mWrapper != null) {
                ConnectivityManagerWrapper.this.mWrapper.onBlockedStatusChanged(network, blocked);
            }
        }
    };

    public ConnectivityManagerWrapper(android.net.ConnectivityManager cm) {
        this.mConnectivityManager = null;
        this.mConnectivityManager = cm;
    }

    public Network getActiveNetworkForUid(int uid) {
        return this.mConnectivityManager.getActiveNetworkForUid(uid);
    }

    public String[] getTetheredIfaces() {
        return this.mConnectivityManager.getTetheredIfaces();
    }

    public void registerNetworkCallback(NetworkRequest request, NetworkCallback networkCallback, Handler handler) {
        if (this.mConnectivityManager != null) {
            this.mWrapper = networkCallback;
            this.mConnectivityManager.registerNetworkCallback(request, this.mNetworkCallback, handler);
        }
    }

    public void unregisterNetworkCallback(NetworkCallback networkCallback) {
        if (this.mConnectivityManager != null) {
            if (networkCallback.equals(this.mDefaultNetworkWrapper) && this.mDefaultNetworkCallback != null) {
                this.mDefaultNetworkWrapper = null;
                this.mConnectivityManager.unregisterNetworkCallback(this.mDefaultNetworkCallback);
                Log.d(TAG, "unregister default network");
            } else if (networkCallback.equals(this.mRequestNetworkWrapper) && this.mRequestNetworkCallback != null) {
                this.mRequestNetworkWrapper = null;
                this.mConnectivityManager.unregisterNetworkCallback(this.mRequestNetworkCallback);
                Log.d(TAG, "unregister request network");
            } else if (this.mNetworkCallback != null) {
                this.mWrapper = null;
                this.mConnectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
                Log.d(TAG, "unregister network");
            }
        }
    }

    public void registerSystemDefaultNetworkCallback(NetworkCallback networkCallback, Handler handler) {
        if (this.mConnectivityManager != null) {
            this.mDefaultNetworkWrapper = networkCallback;
            this.mDefaultNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.oplus.wrapper.net.ConnectivityManagerWrapper.1
                public void onAvailable(Network network, android.net.NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean blocked) {
                    if (ConnectivityManagerWrapper.this.mDefaultNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mDefaultNetworkWrapper.onAvailable(network, networkCapabilities, linkProperties, blocked);
                    }
                    if (ConnectivityManagerWrapper.this.mDefaultNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mDefaultNetworkWrapper.onAvailable(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (ConnectivityManagerWrapper.this.mDefaultNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mDefaultNetworkWrapper.onAvailable(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    if (ConnectivityManagerWrapper.this.mDefaultNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mDefaultNetworkWrapper.onLost(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onCapabilitiesChanged(Network network, android.net.NetworkCapabilities networkCapabilities) {
                    if (ConnectivityManagerWrapper.this.mDefaultNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mDefaultNetworkWrapper.onCapabilitiesChanged(network, networkCapabilities);
                    }
                }
            };
            this.mConnectivityManager.registerSystemDefaultNetworkCallback(this.mDefaultNetworkCallback, handler);
        }
    }

    public void registerSystemDefaultNetworkCallback(ConnectivityManager.NetworkCallback networkCallback, Handler handler) {
        if (this.mConnectivityManager != null) {
            this.mConnectivityManager.registerSystemDefaultNetworkCallback(networkCallback, handler);
        }
    }

    public void unregisterNetworkCallback(ConnectivityManager.NetworkCallback networkCallback) {
        if (this.mConnectivityManager != null) {
            this.mConnectivityManager.unregisterNetworkCallback(networkCallback);
        }
    }

    public void requestNetwork(NetworkRequest request, NetworkCallback networkCallback, int timeoutMs) {
        if (this.mConnectivityManager != null) {
            this.mRequestNetworkWrapper = networkCallback;
            this.mRequestNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.oplus.wrapper.net.ConnectivityManagerWrapper.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onUnavailable() {
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onUnavailable();
                    }
                }

                public void onAvailable(Network network, android.net.NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean blocked) {
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onAvailable(network, networkCapabilities, linkProperties, blocked);
                    }
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onAvailable(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onAvailable(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onLost(network);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onCapabilitiesChanged(Network network, android.net.NetworkCapabilities networkCapabilities) {
                    if (ConnectivityManagerWrapper.this.mRequestNetworkWrapper != null) {
                        ConnectivityManagerWrapper.this.mRequestNetworkWrapper.onCapabilitiesChanged(network, networkCapabilities);
                    }
                }
            };
            this.mConnectivityManager.requestNetwork(request, this.mRequestNetworkCallback, timeoutMs);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface NetworkCallback {
        default void onPreCheck(Network network) {
        }

        default void onAvailable(Network network) {
        }

        default void onAvailable(Network network, android.net.NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean blocked) {
        }

        default void onLosing(Network network, int maxMsToLive) {
        }

        default void onLost(Network network) {
        }

        default void onUnavailable() {
        }

        default void onCapabilitiesChanged(Network network, android.net.NetworkCapabilities networkCapabilities) {
        }

        default void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        }

        default void onNetworkSuspended(Network network) {
        }

        default void onNetworkResumed(Network network) {
        }

        default void onBlockedStatusChanged(Network network, boolean blocked) {
        }
    }
}
