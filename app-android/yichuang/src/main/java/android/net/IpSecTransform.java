package android.net;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.IpSecManager;
import android.os.Binder;
import android.os.OutcomeReceiver;
import android.os.RemoteException;
import android.os.ServiceSpecificException;
import android.util.Log;
import dalvik.system.CloseGuard;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.InetAddress;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class IpSecTransform implements AutoCloseable {
    public static final int ENCAP_ESPINUDP = 2;
    public static final int ENCAP_ESPINUDP_NON_IKE = 1;
    public static final int ENCAP_NONE = 0;
    public static final int MODE_TRANSPORT = 0;
    public static final int MODE_TUNNEL = 1;
    private static final String TAG = "IpSecTransform";
    private final IpSecConfig mConfig;
    private final Context mContext;
    private final Object mLock = new Object();
    private final CloseGuard mCloseGuard = CloseGuard.get();
    private int mResourceId = -1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface EncapType {
    }

    public IpSecTransform(Context context, IpSecConfig config) {
        this.mContext = context;
        this.mConfig = new IpSecConfig(config);
    }

    private IpSecManager getIpSecManager(Context context) {
        return (IpSecManager) context.getSystemService(IpSecManager.class);
    }

    private void checkResultStatus(int status) throws IOException, IpSecManager.ResourceUnavailableException, IpSecManager.SpiUnavailableException {
        switch (status) {
            case 0:
                return;
            case 1:
                throw new IpSecManager.ResourceUnavailableException("Failed to allocate a new IpSecTransform");
            case 2:
                Log.wtf(TAG, "Attempting to use an SPI that was somehow not reserved");
                break;
        }
        throw new IllegalStateException("Failed to Create a Transform with status code " + status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IpSecTransform activate() throws IOException, IpSecManager.ResourceUnavailableException, IpSecManager.SpiUnavailableException {
        synchronized (this.mLock) {
            try {
                try {
                    IpSecTransformResponse result = getIpSecManager(this.mContext).createTransform(this.mConfig, new Binder(), this.mContext.getOpPackageName());
                    int status = result.status;
                    checkResultStatus(status);
                    this.mResourceId = result.resourceId;
                    Log.d(TAG, "Added Transform with Id " + this.mResourceId);
                    this.mCloseGuard.open("close");
                } catch (ServiceSpecificException e) {
                    throw IpSecManager.rethrowUncheckedExceptionFromServiceSpecificException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IpSecTransform)) {
            return false;
        }
        IpSecTransform rhs = (IpSecTransform) other;
        return getConfig().equals(rhs.getConfig()) && this.mResourceId == rhs.mResourceId;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        CloseGuard closeGuard;
        Log.d(TAG, "Removing Transform with Id " + this.mResourceId);
        synchronized (this.mLock) {
            if (this.mResourceId == -1) {
                this.mCloseGuard.close();
                return;
            }
            try {
                try {
                    getIpSecManager(this.mContext).deleteTransform(this.mResourceId);
                    this.mResourceId = -1;
                    closeGuard = this.mCloseGuard;
                } catch (Exception e) {
                    Log.e(TAG, "Failed to close " + this + ", Exception=" + e);
                    this.mResourceId = -1;
                    closeGuard = this.mCloseGuard;
                }
                closeGuard.close();
            } catch (Throwable th) {
                this.mResourceId = -1;
                this.mCloseGuard.close();
                throw th;
            }
        }
    }

    protected void finalize() throws Throwable {
        if (this.mCloseGuard != null) {
            this.mCloseGuard.warnIfOpen();
        }
        close();
    }

    IpSecConfig getConfig() {
        return this.mConfig;
    }

    public int getResourceId() {
        int i;
        synchronized (this.mLock) {
            i = this.mResourceId;
        }
        return i;
    }

    public void requestIpSecTransformState(Executor executor, final OutcomeReceiver<IpSecTransformState, RuntimeException> callback) {
        final IpSecTransformState ipSecTransformState;
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        try {
            synchronized (this.mLock) {
                ipSecTransformState = getIpSecManager(this.mContext).getTransformState(this.mResourceId);
            }
            executor.execute(new Runnable() { // from class: android.net.IpSecTransform$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onResult(ipSecTransformState);
                }
            });
        } catch (RemoteException e) {
            executor.execute(new Runnable() { // from class: android.net.IpSecTransform$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onError(e.rethrowFromSystemServer());
                }
            });
        } catch (IllegalStateException e2) {
            executor.execute(new Runnable() { // from class: android.net.IpSecTransform$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onError(e2);
                }
            });
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class NattKeepaliveCallback {
        public static final int ERROR_HARDWARE_ERROR = 3;
        public static final int ERROR_HARDWARE_UNSUPPORTED = 2;
        public static final int ERROR_INVALID_NETWORK = 1;

        public void onStarted() {
        }

        public void onStopped() {
        }

        public void onError(int error) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Builder {
        private IpSecConfig mConfig;
        private Context mContext;

        public Builder setEncryption(IpSecAlgorithm algo) {
            Objects.requireNonNull(algo);
            this.mConfig.setEncryption(algo);
            return this;
        }

        public Builder setAuthentication(IpSecAlgorithm algo) {
            Objects.requireNonNull(algo);
            this.mConfig.setAuthentication(algo);
            return this;
        }

        public Builder setAuthenticatedEncryption(IpSecAlgorithm algo) {
            Objects.requireNonNull(algo);
            this.mConfig.setAuthenticatedEncryption(algo);
            return this;
        }

        public Builder setIpv4Encapsulation(IpSecManager.UdpEncapsulationSocket localSocket, int remotePort) {
            Objects.requireNonNull(localSocket);
            this.mConfig.setEncapType(2);
            if (localSocket.getResourceId() == -1) {
                throw new IllegalArgumentException("Invalid UdpEncapsulationSocket");
            }
            this.mConfig.setEncapSocketResourceId(localSocket.getResourceId());
            this.mConfig.setEncapRemotePort(remotePort);
            return this;
        }

        public IpSecTransform buildTransportModeTransform(InetAddress sourceAddress, IpSecManager.SecurityParameterIndex spi) throws IpSecManager.ResourceUnavailableException, IpSecManager.SpiUnavailableException, IOException {
            Objects.requireNonNull(sourceAddress);
            Objects.requireNonNull(spi);
            if (spi.getResourceId() == -1) {
                throw new IllegalArgumentException("Invalid SecurityParameterIndex");
            }
            this.mConfig.setMode(0);
            this.mConfig.setSourceAddress(sourceAddress.getHostAddress());
            this.mConfig.setSpiResourceId(spi.getResourceId());
            return new IpSecTransform(this.mContext, this.mConfig).activate();
        }

        @SystemApi
        public IpSecTransform buildTunnelModeTransform(InetAddress sourceAddress, IpSecManager.SecurityParameterIndex spi) throws IpSecManager.ResourceUnavailableException, IpSecManager.SpiUnavailableException, IOException {
            Objects.requireNonNull(sourceAddress);
            Objects.requireNonNull(spi);
            if (spi.getResourceId() == -1) {
                throw new IllegalArgumentException("Invalid SecurityParameterIndex");
            }
            this.mConfig.setMode(1);
            this.mConfig.setSourceAddress(sourceAddress.getHostAddress());
            this.mConfig.setSpiResourceId(spi.getResourceId());
            return new IpSecTransform(this.mContext, this.mConfig).activate();
        }

        public Builder(Context context) {
            Objects.requireNonNull(context);
            this.mContext = context;
            this.mConfig = new IpSecConfig();
        }
    }

    public String toString() {
        return "IpSecTransform{resourceId=" + this.mResourceId + "}";
    }
}
