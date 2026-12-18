package com.android.internal.telephony.metrics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DefaultNetworkMonitor extends Handler {
    private static final String TAG = "DefaultNetworkMonitor";

    @Nullable
    private ConnectivityManager.NetworkCallback mDefaultNetworkCallback;

    @Nullable
    private Network mNetwork;

    @Nullable
    private NetworkCapabilities mNetworkCapabilities;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        private DefaultNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            DefaultNetworkMonitor.this.mNetwork = network;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            if (network == DefaultNetworkMonitor.this.mNetwork) {
                DefaultNetworkMonitor.this.mNetworkCapabilities = networkCapabilities;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            DefaultNetworkMonitor.this.mNetwork = null;
            DefaultNetworkMonitor.this.mNetworkCapabilities = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultNetworkMonitor(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        super(Looper.myLooper());
        if (featureFlags.dataCallSessionStatsCapturesCrossSimCalling()) {
            registerSystemDefaultNetworkCallback(context);
        }
    }

    private void registerSystemDefaultNetworkCallback(@NonNull Context context) {
        if (this.mDefaultNetworkCallback != null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null) {
            DefaultNetworkCallback defaultNetworkCallback = new DefaultNetworkCallback();
            this.mDefaultNetworkCallback = defaultNetworkCallback;
            connectivityManager.registerSystemDefaultNetworkCallback(defaultNetworkCallback, this);
            return;
        }
        Rlog.e(TAG, "registerSystemDefaultNetworkCallback: ConnectivityManager is null!");
    }

    @Nullable
    public NetworkCapabilities getNetworkCapabilities() {
        return this.mNetworkCapabilities;
    }
}
