package android.net.connectivity.android.net;

import android.net.IConnectivityManager;
import android.net.Network;
import android.net.SocketKeepalive;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class TcpSocketKeepalive extends SocketKeepalive {
    public TcpSocketKeepalive(IConnectivityManager service, Network network, ParcelFileDescriptor pfd, Executor executor, SocketKeepalive.Callback callback) {
        super(service, network, pfd, executor, callback);
    }

    @Override // android.net.SocketKeepalive
    protected void startImpl(final int intervalSec, int flags, Network underpinnedNetwork) {
        if (flags != 0) {
            throw new IllegalArgumentException("Illegal flag value for " + getClass().getSimpleName() + " : " + flags);
        }
        if (underpinnedNetwork != null) {
            throw new IllegalArgumentException("Illegal underpinned network for " + getClass().getSimpleName() + " : " + underpinnedNetwork);
        }
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.TcpSocketKeepalive$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TcpSocketKeepalive.this.lambda$startImpl$0(intervalSec);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startImpl$0(int intervalSec) {
        try {
            this.mService.startTcpKeepalive(this.mNetwork, this.mPfd, intervalSec, this.mCallback);
        } catch (RemoteException e) {
            Log.e("SocketKeepalive", "Error starting packet keepalive: ", e);
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.net.SocketKeepalive
    protected void stopImpl() {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.TcpSocketKeepalive$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TcpSocketKeepalive.this.lambda$stopImpl$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopImpl$1() {
        try {
            this.mService.stopKeepalive(this.mCallback);
        } catch (RemoteException e) {
            Log.e("SocketKeepalive", "Error stopping packet keepalive: ", e);
            throw e.rethrowFromSystemServer();
        }
    }
}
