package android.net.connectivity.android.net;

import android.net.IConnectivityManager;
import android.net.Network;
import android.net.SocketKeepalive;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.net.InetAddress;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NattSocketKeepalive extends SocketKeepalive {
    public static final int NATT_PORT = 4500;
    private final InetAddress mDestination;
    private final int mResourceId;
    private final InetAddress mSource;

    public NattSocketKeepalive(IConnectivityManager service, Network network, ParcelFileDescriptor pfd, int resourceId, InetAddress source, InetAddress destination, Executor executor, SocketKeepalive.Callback callback) {
        super(service, network, pfd, executor, callback);
        this.mSource = source;
        this.mDestination = destination;
        this.mResourceId = resourceId;
    }

    @Override // android.net.SocketKeepalive
    protected void startImpl(final int intervalSec, int flags, final Network underpinnedNetwork) {
        if ((flags & (-2)) != 0) {
            throw new IllegalArgumentException("Illegal flag value for " + getClass().getSimpleName() + " : " + flags);
        }
        final boolean automaticOnOffKeepalives = (flags & 1) != 0;
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.NattSocketKeepalive$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NattSocketKeepalive.this.lambda$startImpl$0(intervalSec, automaticOnOffKeepalives, underpinnedNetwork);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startImpl$0(int intervalSec, boolean automaticOnOffKeepalives, Network underpinnedNetwork) {
        try {
            this.mService.startNattKeepaliveWithFd(this.mNetwork, this.mPfd, this.mResourceId, intervalSec, this.mCallback, this.mSource.getHostAddress(), this.mDestination.getHostAddress(), automaticOnOffKeepalives, underpinnedNetwork);
        } catch (RemoteException e) {
            Log.e("SocketKeepalive", "Error starting socket keepalive: ", e);
            throw e.rethrowFromSystemServer();
        }
    }

    @Override // android.net.SocketKeepalive
    protected void stopImpl() {
        this.mExecutor.execute(new Runnable() { // from class: android.net.connectivity.android.net.NattSocketKeepalive$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NattSocketKeepalive.this.lambda$stopImpl$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopImpl$1() {
        try {
            this.mService.stopKeepalive(this.mCallback);
        } catch (RemoteException e) {
            Log.e("SocketKeepalive", "Error stopping socket keepalive: ", e);
            throw e.rethrowFromSystemServer();
        }
    }
}
