package com.mediatek.networkpolicymanager.fastswitch;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.networkpolicymanager.INetworkPolicyService;
import java.lang.Thread;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class NPMFastSwitch {
    private static final String TAG = "NPMFastSwitch";
    private static volatile NPMFastSwitch sInstance = null;
    private static final Object sNPMFastSwitchLock = new Object();
    private Context mContext;
    private ListenerThread mListenerThread;
    private ListenerThreadHandler mListenerHandler = null;
    private final Object mListenerThreadLock = new Object();
    private Message mGeneralReportCallback = null;
    private final Object mGeneralReportCallbackLock = new Object();
    private final long mReportWaitInMs = 10;
    private final long mRequestWaitInMs = 500;

    private NPMFastSwitch(Context context) {
        this.mContext = null;
        this.mListenerThread = null;
        this.mContext = context;
        this.mListenerThread = new ListenerThread();
    }

    public static NPMFastSwitch getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sNPMFastSwitchLock) {
                if (sInstance == null) {
                    sInstance = new NPMFastSwitch(context);
                }
            }
        }
        return sInstance;
    }

    public void addFastSwitchListener(IFastSwitchListener listener, INetworkPolicyService service, Bundle b) {
        if (listener == null || service == null) {
            loge("[FastSwitch]: info is null:" + (listener == null) + ", service is null:" + (service == null));
            return;
        }
        try {
            service.addFastSwitchListener(listener, b);
            synchronized (this.mListenerThreadLock) {
                if (this.mListenerThread.getState() == Thread.State.NEW) {
                    this.mListenerThread.start();
                } else if (this.mListenerThread.getState() == Thread.State.TERMINATED) {
                    loge("addFastSwitchListener: thread TERMINATED, re-new and start");
                    this.mListenerThread = new ListenerThread();
                    this.mListenerThread.start();
                } else {
                    logi("addFastSwitchListener: thread state: " + this.mListenerThread.getState());
                }
            }
        } catch (RemoteException e) {
            loge("[FastSwitch]: addFastSwitchListener fail: " + e);
        }
    }

    public void configFastSwitchInfo(FastSwitchInfo info, INetworkPolicyService service) {
        if (!isValid(info, service)) {
            return;
        }
        processGeneralAction(info, false);
        try {
            service.configFastSwitchInfo(info);
        } catch (RemoteException e) {
            loge("[FastSwitch]: configFastSwitchInfo fail: " + e);
        }
    }

    public int configFastSwitchInfoWithIntResult(FastSwitchInfo info, INetworkPolicyService service) {
        int ret = -1;
        if (!isValid(info, service)) {
            return -1;
        }
        boolean needWait = processGeneralAction(info, true);
        try {
            ret = service.configFastSwitchInfoWithIntResult(info);
            if (needWait && ret == 0) {
                Bundle b = info.getBundle();
                String timeout = (!b.containsKey("TIMEOUTINMS") || b.getString("TIMEOUTINMS") == null) ? Config.USER_CONFIG_DEFAULT_VALUE : b.getString("TIMEOUTINMS");
                int timeoutInMs = 0;
                try {
                    timeoutInMs = Integer.valueOf(timeout).intValue();
                } catch (NumberFormatException e) {
                    loge("[FastSwitch]: configFastSwitchInfoWithIntResult e:" + e);
                }
                boolean waitResult = sendRequest(info, timeoutInMs > 0 ? timeoutInMs : 500L);
                if (!waitResult) {
                    loge("[FastSwitch]: configFastSwitchInfoWithIntResult fail to wait callback, wait " + (timeoutInMs > 0 ? timeoutInMs : 500L) + "ms");
                    return -1;
                }
                return ret;
            }
            return ret;
        } catch (RemoteException e2) {
            loge("[FastSwitch]: configFastSwitchInfoWithIntResult fail: " + e2);
            return ret;
        }
    }

    private boolean isValid(FastSwitchInfo info, INetworkPolicyService service) {
        if (info == null || service == null) {
            loge(true, "[FastSwitch]: info is null:" + (info == null) + ", service is null:" + (service == null));
            return false;
        }
        if (info.getNetworkType() < 32 && info.getNetworkType() >= 1) {
            return true;
        }
        loge(true, "[FastSwitch]: Unsupported group " + info.getNetworkType());
        return false;
    }

    public void stopGeneralReportListenerThread() {
        synchronized (this.mListenerThreadLock) {
            loge("stopGeneralReportListenerThread: " + this.mListenerThread.getState());
            if (this.mListenerThread.getState() != Thread.State.NEW && this.mListenerThread.getState() != Thread.State.TERMINATED) {
                this.mListenerThread.shutDown();
            }
            try {
                this.mListenerThread.join();
            } catch (InterruptedException e) {
            }
            this.mListenerThread.resetLooper();
            this.mListenerHandler = null;
            loge("stopGeneralReportListenerThread done: " + this.mListenerThread.getState());
        }
    }

    public void notifyGeneralReport(FastSwitchInfo info) {
        if (this.mGeneralReportCallback == null) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
            }
            loge("[FastSwitch]: ACTION_REPORT_GEN comes earlier, wait 10ms");
        }
        synchronized (this.mGeneralReportCallbackLock) {
            if (this.mGeneralReportCallback != null) {
                ListenerThreadRequest request = (ListenerThreadRequest) this.mGeneralReportCallback.obj;
                ListenerThreadRequest innerreq = (ListenerThreadRequest) request.argument;
                FastSwitchInfo orig = (FastSwitchInfo) innerreq.argument;
                if (this.mGeneralReportCallback.arg1 == 20 && orig.getAction() == 20 && info.getAction() == 106) {
                    request.result = 1;
                    request.ret = info;
                    notifyRequester(request);
                }
                request.result = -1;
                notifyRequester(request);
                loge("[FastSwitch]: actions mismatch. origact:" + orig.getAction() + "  reportact:" + info.getAction() + "  requestact:" + this.mGeneralReportCallback.arg1);
                return;
            }
            loge("[FastSwitch]: mGeneralReportCallback is still null after 10ms");
        }
    }

    private boolean processGeneralAction(FastSwitchInfo info, boolean isGet) {
        String bVal;
        Bundle b = info.getBundle();
        for (Map.Entry<String, Integer> entry : FastSwitchInfo.MAP_BKS_SUBACT.entrySet()) {
            String mKey = entry.getKey();
            if (!mKey.equals(FastSwitchInfo.BK_PARM_ACT_EXT) && b.containsKey(mKey) && (bVal = b.getString(mKey)) != null) {
                int mVal = entry.getValue().intValue();
                if (bVal.startsWith("JXNQRY")) {
                    mVal++;
                } else if (bVal.startsWith("JXNSVR")) {
                    mVal += 2;
                }
                b.putString(FastSwitchInfo.BK_PARM_ACT_EXT, String.valueOf(mVal));
                info.resetBundle(b);
                String timeout = (!b.containsKey("TIMEOUTINMS") || b.getString("TIMEOUTINMS") == null) ? "" : b.getString("TIMEOUTINMS");
                logi("[FastSwitch]: config parameter: " + mKey + ", value: " + bVal + ", subact: " + mVal + ", isGet: " + isGet + ", timeout: " + timeout);
                if (isGet) {
                    return true;
                }
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private final class ListenerThread extends Thread {
        private Looper mLooper;

        private ListenerThread() {
            this.mLooper = null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.mLooper = Looper.myLooper();
            synchronized (NPMFastSwitch.this.mListenerThreadLock) {
                NPMFastSwitch.this.mListenerHandler = new ListenerThreadHandler(this.mLooper);
            }
            Looper.loop();
        }

        public void shutDown() {
            if (this.mLooper != null) {
                this.mLooper.quitSafely();
            }
        }

        public void resetLooper() {
            this.mLooper = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static final class ListenerThreadRequest {
        public Object argument;
        public int result = 0;
        public Object ret;

        public ListenerThreadRequest(Object argument) {
            this.argument = argument;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public final class ListenerThreadHandler extends Handler {
        public ListenerThreadHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            ListenerThreadRequest request = (ListenerThreadRequest) msg.obj;
            ListenerThreadRequest newreq = new ListenerThreadRequest(request);
            switch (msg.what) {
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 11:
                case 12:
                case 14:
                case 15:
                case 17:
                case 18:
                case 502:
                case FastSwitchInfo.ACTION_SUB_REQ_DBG_GET_FS_SVR /* 503 */:
                    long timeoutInMs = msg.arg2 - 3;
                    synchronized (NPMFastSwitch.this.mGeneralReportCallbackLock) {
                        NPMFastSwitch.this.mGeneralReportCallback = obtainMessage(msg.what, msg.arg1, msg.arg2, newreq);
                    }
                    synchronized (newreq) {
                        if (msg.arg2 >= 0) {
                            long now = SystemClock.elapsedRealtime();
                            long j = 2;
                            if (timeoutInMs > 2) {
                                j = timeoutInMs;
                            }
                            long deadline = j + now;
                            while (newreq.result == 0 && now < deadline) {
                                try {
                                    newreq.wait(deadline - now);
                                } catch (InterruptedException e) {
                                } catch (Throwable th) {
                                    SystemClock.elapsedRealtime();
                                    throw th;
                                }
                                now = SystemClock.elapsedRealtime();
                            }
                        } else {
                            while (newreq.result == 0) {
                                try {
                                    newreq.wait();
                                } catch (InterruptedException e2) {
                                }
                            }
                        }
                    }
                    synchronized (NPMFastSwitch.this.mGeneralReportCallbackLock) {
                        NPMFastSwitch.this.mGeneralReportCallback = null;
                    }
                    if (newreq.result <= 0) {
                        request.result = newreq.result;
                        NPMFastSwitch.this.notifyRequester(request);
                        NPMFastSwitch.loge("[FastSwitch]: subact:" + msg.what + ", newreq.result: " + newreq.result);
                        return;
                    }
                    FastSwitchInfo reportInfo = (FastSwitchInfo) newreq.ret;
                    FastSwitchInfo origInfo = (FastSwitchInfo) request.argument;
                    Iterator<Map.Entry<String, String>> it = FastSwitchInfo.MAP_SUBACT_SUBREP.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry<String, String> e3 = it.next();
                            String mKey = e3.getKey();
                            String mVal = e3.getValue();
                            if (mKey.equals(origInfo.getBundle().getString(FastSwitchInfo.BK_PARM_ACT_EXT)) && mVal.equals(reportInfo.getBundle().getString(FastSwitchInfo.BK_PARM_ACT_EXT))) {
                                Bundle rb = reportInfo.getBundle();
                                Bundle ob = origInfo.getBundle();
                                Iterator<Map.Entry<String, Integer>> it2 = FastSwitchInfo.MAP_BKS_SUBACT.entrySet().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Map.Entry<String, Integer> entry = it2.next();
                                        String kstr = entry.getKey();
                                        FastSwitchInfo reportInfo2 = reportInfo;
                                        if (!kstr.equals(FastSwitchInfo.BK_PARM_ACT_EXT) && rb.containsKey(kstr) && rb.getString(kstr) != null) {
                                            ob.putString(kstr, rb.getString(kstr));
                                            NPMFastSwitch.logi("[FastSwitch]: subact:" + msg.what + " receive key: " + kstr + " and val: " + rb.getString(kstr));
                                            request.result = 1;
                                        } else {
                                            reportInfo = reportInfo2;
                                        }
                                    }
                                }
                            } else {
                                reportInfo = reportInfo;
                            }
                        }
                    }
                    if (request.result == 0) {
                        request.result = -1;
                        NPMFastSwitch.loge("[FastSwitch]: subact:" + msg.what + ", receive nothing, fail");
                        break;
                    }
                    break;
                default:
                    NPMFastSwitch.loge("[FastSwitch]: subact:" + msg.what + " receive nothing from report");
                    break;
            }
            NPMFastSwitch.this.notifyRequester(request);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRequester(ListenerThreadRequest request) {
        synchronized (request) {
            request.notifyAll();
        }
    }

    private boolean sendRequest(FastSwitchInfo info, long timeoutInMs) {
        ListenerThreadRequest request = new ListenerThreadRequest(info);
        synchronized (this.mListenerThreadLock) {
            if (this.mListenerHandler == null) {
                loge("[FastSwitch]: sendRequest, no listener");
                return false;
            }
            Message msg = this.mListenerHandler.obtainMessage(Integer.parseInt(info.getBundle().getString(FastSwitchInfo.BK_PARM_ACT_EXT)), info.getAction(), (int) timeoutInMs, request);
            msg.sendToTarget();
            synchronized (request) {
                if (timeoutInMs >= 0) {
                    long now = SystemClock.elapsedRealtime();
                    long deadline = now + timeoutInMs;
                    while (request.result == 0 && now < deadline) {
                        try {
                            request.wait(deadline - now);
                        } catch (InterruptedException e) {
                        } catch (Throwable th) {
                            SystemClock.elapsedRealtime();
                            throw th;
                        }
                        now = SystemClock.elapsedRealtime();
                    }
                } else {
                    while (request.result == 0) {
                        try {
                            request.wait();
                        } catch (InterruptedException e2) {
                        }
                    }
                }
            }
            if (request.result == 0) {
                loge("[FastSwitch]: sendRequest: Blocking command timed out. Something has gone terribly wrong.");
            }
            return request.result > 0;
        }
    }

    private static String getMethodName(boolean moreDepth) {
        return null;
    }

    private static void logd(String message) {
        Log.d(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logi(String message) {
        Log.i(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(false) + ":" + message);
    }

    private static void loge(boolean moreDepth, String message) {
        Log.e(TAG, "JXNPS: " + getMethodName(moreDepth) + ":" + message);
    }
}
