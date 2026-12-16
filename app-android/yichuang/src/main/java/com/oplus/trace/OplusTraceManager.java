package com.oplus.trace;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusTraceManager {
    private static final int INIT_TRY_TIMES = 3;
    private static final int START_TRACE = 1;
    private static final int STOP_TRACE = 2;
    private static final String TAG = "OplusTraceManager";
    private static final String TRACE_SERVICE_NAME = "OplusTraceService";
    private static final String TRACE_SERVICE_TOKEN = "android.os.ITraceService";
    private static final String TRACE_SOCKET_NAME = "oplus_trace_socket";
    private static volatile OplusTraceManager sInstance = null;
    private static IBinder sTraceService;

    private OplusTraceManager() {
    }

    public static OplusTraceManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusTraceManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusTraceManager();
                }
            }
        }
        return sInstance;
    }

    public void startTracing(String from) {
        startTracing(from, true);
    }

    public void startTracing(String from, boolean fromBinder) {
        if (fromBinder) {
            if (!init()) {
                Log.w(TAG, "OplusTraceService not init");
                return;
            }
            Parcel data = Parcel.obtain();
            data.writeInterfaceToken(TRACE_SERVICE_TOKEN);
            data.writeString(from);
            try {
                try {
                    sTraceService.transact(1, data, null, 1);
                } catch (RemoteException e) {
                    Log.e(TAG, "startTracing failed " + e);
                    sTraceService = null;
                }
                return;
            } finally {
                data.recycle();
            }
        }
        String cmd = "start " + from;
        writeSocketCmd(cmd);
    }

    public void stopTracing(String from) {
        stopTracing(from, true);
    }

    public void stopTracing(String from, boolean fromBinder) {
        stopTracing(from, fromBinder, false);
    }

    public void stopTracing(String from, boolean fromBinder, boolean restart) {
        if (fromBinder) {
            if (!init()) {
                Log.w(TAG, "OplusTraceService not init");
                return;
            }
            Parcel data = Parcel.obtain();
            data.writeInterfaceToken(TRACE_SERVICE_TOKEN);
            data.writeString(from);
            if (restart) {
                data.writeInt(1);
            } else {
                data.writeInt(0);
            }
            try {
                try {
                    sTraceService.transact(2, data, null, 1);
                } catch (RemoteException e) {
                    Log.e(TAG, "stopTracing failed " + e);
                    sTraceService = null;
                }
                return;
            } finally {
                data.recycle();
            }
        }
        String cmd = "stop " + from;
        if (restart) {
            cmd = cmd + " restart";
        }
        writeSocketCmd(cmd);
    }

    private static boolean init() {
        if (sTraceService != null) {
            return true;
        }
        int tryTimes = 3;
        do {
            sTraceService = ServiceManager.getService(TRACE_SERVICE_NAME);
            if (sTraceService != null) {
                return true;
            }
            tryTimes--;
        } while (tryTimes > 0);
        Log.w(TAG, "failed to init OplusTraceService");
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002f -> B:6:0x0044). Please report as a decompilation issue!!! */
    private void writeSocketCmd(String request) {
        OutputStream outStream = null;
        try {
            try {
                LocalSocket traceSocket = new LocalSocket(2);
                LocalSocketAddress traceSocketAddress = new LocalSocketAddress(TRACE_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
                traceSocket.connect(traceSocketAddress);
                outStream = traceSocket.getOutputStream();
                outStream.write(request.getBytes(), 0, request.length());
                traceSocket.close();
                if (outStream != null) {
                    outStream.close();
                }
            } catch (IOException e) {
                if (outStream != null) {
                    outStream.close();
                }
            } catch (Throwable th) {
                if (outStream != null) {
                    try {
                        outStream.close();
                    } catch (IOException e2) {
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
        }
    }
}
