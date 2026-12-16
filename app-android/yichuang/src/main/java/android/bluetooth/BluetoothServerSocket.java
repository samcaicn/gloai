package android.bluetooth;

import android.os.Handler;
import android.os.ParcelUuid;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothServerSocket implements Closeable {
    private int mChannel;
    private Handler mHandler;
    private int mMessage;
    final BluetoothSocket mSocket;
    private long mSocketCreationLatencyMillis;
    private long mSocketCreationTimeMillis;
    private int mType;
    private static final String TAG = "BluetoothServerSocket";
    private static final boolean DBG = Log.isLoggable(TAG, 3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothServerSocket(int type, boolean auth, boolean encrypt, int port) throws IOException {
        this.mSocketCreationTimeMillis = 0L;
        this.mSocketCreationLatencyMillis = 0L;
        this.mSocketCreationTimeMillis = System.currentTimeMillis();
        this.mType = type;
        this.mChannel = port;
        this.mSocket = new BluetoothSocket(type, auth, encrypt, null, port, null);
        if (port == -2) {
            this.mSocket.setExcludeSdp(true);
        }
        this.mSocketCreationLatencyMillis = System.currentTimeMillis() - this.mSocketCreationTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothServerSocket(int type, boolean auth, boolean encrypt, int port, boolean mitm, boolean min16DigitPin) throws IOException {
        this.mSocketCreationTimeMillis = 0L;
        this.mSocketCreationLatencyMillis = 0L;
        this.mSocketCreationTimeMillis = System.currentTimeMillis();
        this.mType = type;
        this.mChannel = port;
        this.mSocket = new BluetoothSocket(type, auth, encrypt, null, port, null, mitm, min16DigitPin);
        if (port == -2) {
            this.mSocket.setExcludeSdp(true);
        }
        this.mSocketCreationLatencyMillis = System.currentTimeMillis() - this.mSocketCreationTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothServerSocket(int type, boolean auth, boolean encrypt, ParcelUuid uuid) throws IOException {
        this.mSocketCreationTimeMillis = 0L;
        this.mSocketCreationLatencyMillis = 0L;
        this.mSocketCreationTimeMillis = System.currentTimeMillis();
        this.mType = type;
        this.mSocket = new BluetoothSocket(type, auth, encrypt, null, -1, uuid);
        this.mChannel = this.mSocket.getPort();
        this.mSocketCreationLatencyMillis = System.currentTimeMillis() - this.mSocketCreationTimeMillis;
    }

    public BluetoothSocket accept() throws IOException {
        return accept(-1);
    }

    public BluetoothSocket accept(int timeout) throws IOException {
        BluetoothSocket acceptedSocket;
        long socketConnectionTime = System.currentTimeMillis();
        try {
            acceptedSocket = this.mSocket.accept(timeout);
        } catch (IOException e) {
            e = e;
            acceptedSocket = null;
        }
        try {
            SocketMetrics.logSocketAccept(acceptedSocket, this.mSocket, this.mType, this.mChannel, timeout, 1, this.mSocketCreationTimeMillis, this.mSocketCreationLatencyMillis, socketConnectionTime);
            return acceptedSocket;
        } catch (IOException e2) {
            e = e2;
            SocketMetrics.logSocketAccept(acceptedSocket, this.mSocket, this.mType, this.mChannel, timeout, 2000, this.mSocketCreationTimeMillis, this.mSocketCreationLatencyMillis, socketConnectionTime);
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (DBG) {
            Log.d(TAG, "BluetoothServerSocket:close() called. mChannel=" + this.mChannel);
        }
        synchronized (this) {
            if (this.mHandler != null) {
                this.mHandler.obtainMessage(this.mMessage).sendToTarget();
            }
        }
        this.mSocket.close();
    }

    synchronized void setCloseHandler(Handler handler, int message) {
        this.mHandler = handler;
        this.mMessage = message;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setServiceName(String serviceName) {
        this.mSocket.setServiceName(serviceName);
    }

    public int getChannel() {
        return this.mChannel;
    }

    public int getPsm() {
        return this.mChannel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setChannel(int newChannel) {
        if (this.mSocket != null && this.mSocket.getPort() != newChannel) {
            Log.w(TAG, "The port set is different that the underlying port. mSocket.getPort(): " + this.mSocket.getPort() + " requested newChannel: " + newChannel);
        }
        this.mChannel = newChannel;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ServerSocket: Type: ");
        switch (this.mSocket.getConnectionType()) {
            case 1:
                sb.append("TYPE_RFCOMM");
                break;
            case 2:
                sb.append("TYPE_SCO");
                break;
            case 3:
                sb.append("TYPE_L2CAP");
                break;
            case 4:
                sb.append("TYPE_L2CAP_LE");
                break;
        }
        sb.append(" Channel: ").append(this.mChannel);
        return sb.toString();
    }
}
