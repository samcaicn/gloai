package com.oplus.display;

import android.os.RemoteException;
import android.util.Log;
import com.oplus.vrr.IOPlusInfoMonitorListener;
import com.oplus.vrr.IOPlusRefreshRate;
import com.oplus.vrr.OPlusRefreshRateManager;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusInfoMonitor {
    private static final String TAG = "OplusInfoMonitor";
    private HashMap<OplusInfoMonitorListener, OPlusInfoMonitorCallback> mListeners;
    public int LAYER_STATUS_INFO = 2;
    private IOPlusRefreshRate mVRRService = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OplusInfoMonitorListener {
        void handleEvent(String str);
    }

    public OplusInfoMonitor() {
        this.mListeners = null;
        this.mListeners = new HashMap<>();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private final class OPlusInfoMonitorCallback extends IOPlusInfoMonitorListener.Stub {
        public OplusInfoMonitorListener mListener;
        public String mMessage;
        public int mType;

        public OPlusInfoMonitorCallback(OplusInfoMonitorListener listener, int type, String message) {
            this.mListener = listener;
            this.mType = type;
            this.mMessage = message;
        }

        public void onEvent(String status) {
            this.mListener.handleEvent(status);
        }

        public boolean match(IOPlusInfoMonitorListener obj) {
            OPlusInfoMonitorCallback callback = (OPlusInfoMonitorCallback) obj;
            return this.mType == callback.mType && this.mMessage == callback.mMessage;
        }
    }

    public void registerSfEvent(OplusInfoMonitorListener listener, int type, String message) {
        Log.d(TAG, "Register " + type + " " + message + " " + listener);
        if (!this.mListeners.containsKey(listener)) {
            OPlusInfoMonitorCallback callback = new OPlusInfoMonitorCallback(listener, type, message);
            this.mListeners.put(listener, callback);
            if (this.mVRRService == null) {
                this.mVRRService = OPlusRefreshRateManager.getDefault();
            }
            try {
                this.mVRRService.registerSfEvent(callback, type, message);
                return;
            } catch (RemoteException re) {
                Log.e(TAG, "registerSfEvent RemoteException" + re);
                return;
            }
        }
        Log.w(TAG, "Repeated register " + type + " " + message);
    }

    public void unregisterSfEvent(OplusInfoMonitorListener listener) {
        Log.d(TAG, "Unregister " + listener);
        if (this.mListeners.containsKey(listener)) {
            try {
                OPlusInfoMonitorCallback callback = this.mListeners.get(listener);
                this.mVRRService.unRegisterSfEvent(callback, callback.mType, callback.mMessage);
            } catch (RemoteException re) {
                Log.e(TAG, "unRegisterSfEvent RemoteException" + re);
            }
            this.mListeners.remove(listener);
        }
    }
}
