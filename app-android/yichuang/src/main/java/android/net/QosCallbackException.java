package android.net;

import android.annotation.SystemApi;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class QosCallbackException extends Exception {
    public static final int EX_TYPE_FILTER_NETWORK_RELEASED = 1;
    public static final int EX_TYPE_FILTER_NONE = 0;
    public static final int EX_TYPE_FILTER_NOT_SUPPORTED = 3;
    public static final int EX_TYPE_FILTER_SOCKET_LOCAL_ADDRESS_CHANGED = 4;
    public static final int EX_TYPE_FILTER_SOCKET_NOT_BOUND = 2;
    public static final int EX_TYPE_FILTER_SOCKET_NOT_CONNECTED = 5;
    public static final int EX_TYPE_FILTER_SOCKET_REMOTE_ADDRESS_CHANGED = 6;
    private static final String TAG = "QosCallbackException";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface ExceptionType {
    }

    public static QosCallbackException createException(int type) {
        switch (type) {
            case 1:
                return new QosCallbackException(new NetworkReleasedException());
            case 2:
                return new QosCallbackException(new SocketNotBoundException());
            case 3:
                return new QosCallbackException(new UnsupportedOperationException("This device does not support the specified filter"));
            case 4:
                return new QosCallbackException(new SocketLocalAddressChangedException());
            case 5:
                return new QosCallbackException(new SocketNotConnectedException());
            case 6:
                return new QosCallbackException(new SocketRemoteAddressChangedException());
            default:
                Log.wtf(TAG, "create: No case setup for exception type: '" + type + "'");
                return new QosCallbackException(new RuntimeException("Unknown exception code: " + type));
        }
    }

    public QosCallbackException(String message) {
        super(message);
    }

    public QosCallbackException(Throwable cause) {
        super(cause);
    }
}
