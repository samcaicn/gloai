package android.bluetooth;

import android.os.RemoteException;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
class SocketMetrics {
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_GET_SOCKET_MANAGER_FAILED = 1004;
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_NULL_BLUETOOTH_DEVICE = 1003;
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_NULL_FILE_DESCRIPTOR = 1005;
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_SOCKET_CONNECTION_CLOSED = 1001;
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_SOCKET_CONNECTION_FAILED = 1000;
    private static final int RESULT_L2CAP_CONN_BLUETOOTH_UNABLE_TO_SEND_RPC = 1002;
    static final int RESULT_L2CAP_CONN_SERVER_FAILURE = 2000;
    static final int RESULT_L2CAP_CONN_SUCCESS = 1;
    private static final int RESULT_L2CAP_CONN_UNKNOWN = 0;
    private static final int RFCOMM_CONN_RESULT_FAILURE_UNKNOWN = 0;
    private static final int RFCOMM_CONN_RESULT_GET_SOCKET_MANAGER_FAILED = 6;
    private static final int RFCOMM_CONN_RESULT_NULL_BLUETOOTH_DEVICE = 5;
    private static final int RFCOMM_CONN_RESULT_NULL_FILE_DESCRIPTOR = 7;
    private static final int RFCOMM_CONN_RESULT_SOCKET_CONNECTION_CLOSED = 3;
    private static final int RFCOMM_CONN_RESULT_SOCKET_CONNECTION_FAILED = 2;
    private static final int RFCOMM_CONN_RESULT_SUCCESS = 1;
    private static final int RFCOMM_CONN_RESULT_UNABLE_TO_SEND_RPC = 4;
    static final int SOCKET_NO_ERROR = -1;
    private static final String TAG = SocketMetrics.class.getSimpleName();

    SocketMetrics() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void logSocketConnect(int socketExceptionCode, long socketConnectionTimeNanos, int connType, BluetoothDevice device, int port, boolean auth, long socketCreationTimeNanos, long socketCreationLatencyNanos) {
        IBluetooth bluetoothProxy = BluetoothAdapter.getDefaultAdapter().getBluetoothService();
        if (bluetoothProxy != null) {
            if (connType != 4) {
                if (connType != 1) {
                    Log.d(TAG, "No metrics for connection type " + connType);
                    return;
                }
                try {
                    bluetoothProxy.logRfcommConnectionAttempt(device, auth, getRfcommConnectStatusCode(socketExceptionCode), socketCreationTimeNanos, true);
                    return;
                } catch (RemoteException e) {
                    Log.w(TAG, "logL2capcocServerConnection failed", e);
                    return;
                }
            }
            try {
                bluetoothProxy.logL2capcocClientConnection(device, port, auth, getL2capLeConnectStatusCode(socketExceptionCode), socketCreationTimeNanos, socketCreationLatencyNanos, socketConnectionTimeNanos);
                return;
            } catch (RemoteException e2) {
                Log.w(TAG, "logL2capcocServerConnection failed", e2);
                return;
            }
        }
        Log.w(TAG, "logSocketConnect: bluetoothProxy is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void logSocketAccept(BluetoothSocket acceptedSocket, BluetoothSocket socket, int connType, int channel, int timeout, int result, long socketCreationTimeMillis, long socketCreationLatencyMillis, long socketConnectionTimeMillis) {
        BluetoothDevice remoteDevice;
        if (connType != 4) {
            return;
        }
        IBluetooth bluetoothProxy = BluetoothAdapter.getDefaultAdapter().getBluetoothService();
        if (bluetoothProxy == null) {
            Log.w(TAG, "logSocketConnect: bluetoothProxy is null");
            return;
        }
        if (acceptedSocket == null) {
            remoteDevice = null;
        } else {
            try {
                remoteDevice = acceptedSocket.getRemoteDevice();
            } catch (RemoteException e) {
                Log.w(TAG, "logL2capcocServerConnection failed", e);
                return;
            }
        }
        bluetoothProxy.logL2capcocServerConnection(remoteDevice, channel, socket.isAuth(), result, socketCreationTimeMillis, socketCreationLatencyMillis, socketConnectionTimeMillis, timeout);
    }

    private static int getL2capLeConnectStatusCode(int socketExceptionCode) {
        switch (socketExceptionCode) {
            case -1:
                return 1;
            case 16:
                return 1004;
            case 17:
                return 1001;
            case 18:
                return 1000;
            case 19:
                return 1003;
            case 20:
                return 1002;
            case 21:
                return 1005;
            default:
                return 0;
        }
    }

    private static int getRfcommConnectStatusCode(int socketExceptionCode) {
        switch (socketExceptionCode) {
            case -1:
                return 1;
            case 16:
                return 6;
            case 17:
                return 3;
            case 18:
                return 2;
            case 19:
                return 5;
            case 20:
                return 4;
            case 21:
                return 7;
            default:
                return 0;
        }
    }
}
