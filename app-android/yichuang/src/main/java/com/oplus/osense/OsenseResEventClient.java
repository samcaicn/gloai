package com.oplus.osense;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.oplus.osense.IOsenseResManager;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.IOsenseEventCallback;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import com.oplus.osense.task.BgRunningCallback;
import com.oplus.osense.task.FreezeDelayCallback;
import com.oplus.osense.task.IBgRunningCallback;
import com.oplus.osense.task.IFreezeDelayCallback;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OsenseResEventClient {
    private static final String SERVICENAME = "osensemanager";
    private static final String TAG = OsenseResEventClient.class.getSimpleName();
    private static volatile OsenseResEventClient sInstance;
    private IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.osense.OsenseResEventClient.1
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.i(OsenseResEventClient.TAG, "osensemanager binderDied");
            synchronized (OsenseResEventClient.class) {
                OsenseResEventClient.this.mService = null;
            }
        }
    };
    private volatile IOsenseResManager mService;

    private OsenseResEventClient() {
    }

    public static OsenseResEventClient getInstance() {
        if (sInstance == null) {
            synchronized (OsenseResEventClient.class) {
                if (sInstance == null) {
                    sInstance = new OsenseResEventClient();
                }
            }
        }
        return sInstance;
    }

    private synchronized IOsenseResManager getService() {
        if (this.mService == null) {
            IBinder binder = ServiceManager.getService(SERVICENAME);
            if (binder == null) {
                Log.w(TAG, "get osensemanager service failed");
                return null;
            }
            try {
                binder.linkToDeath(this.mDeathRecipient, 0);
                this.mService = IOsenseResManager.Stub.asInterface(binder);
                if (this.mService == null) {
                    Log.e(TAG, "osensemanager asInterface fail");
                }
            } catch (RemoteException e) {
                Log.e(TAG, "linkToDeath fail ", e);
                return null;
            }
        }
        return this.mService;
    }

    public int registerEventCallback(OsenseEventCallback callback, EventConfig eventConfig) {
        try {
            if (callback == null) {
                Log.e(TAG, "registerEventCallback failed because callback is null");
                return -1;
            }
            IOsenseEventCallback ioeCallback = IOsenseEventCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            if (service == null) {
                return -1;
            }
            int ret = service.registerEventCallback(ioeCallback, eventConfig);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "registerEventCallback failed " + e + ", ret: -1");
            return -1;
        }
    }

    public int unregisterEventCallbackWithConfig(OsenseEventCallback callback, EventConfig eventConfig) {
        try {
            if (callback == null) {
                Log.e(TAG, "unregisterEventCallbackWithConfig failed because callback is null");
                return -1;
            }
            IOsenseEventCallback ioeCallback = IOsenseEventCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            if (service == null) {
                return -1;
            }
            int ret = service.unregisterEventCallbackWithConfig(ioeCallback, eventConfig);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "unregisterEventCallbackWithConfig for the event failed " + e + ", ret: -1");
            return -1;
        }
    }

    public int unregisterEventCallback(OsenseEventCallback callback) {
        try {
            if (callback == null) {
                Log.e(TAG, "unregisterEventCallback failed because callback is null");
                return -1;
            }
            IOsenseEventCallback ioeCallback = IOsenseEventCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            if (service == null) {
                return -1;
            }
            int ret = service.unregisterEventCallback(ioeCallback);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "unregisterEventCallback for all event failed " + e);
            return -1;
        }
    }

    public void notifyProcessTerminate(int[] pids, String reason) {
        try {
            IOsenseResManager service = getService();
            if (service != null) {
                service.notifyProcessTerminate(pids, reason);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "notifyProcessTerminate for athena failed " + e);
        }
    }

    public void notifyProcessTerminateFinish(OsenseEventCallback callback) {
        try {
            if (callback == null) {
                Log.e(TAG, "notifyProcessTerminateFinish failed because callback is null");
                return;
            }
            IOsenseEventCallback ioeCallback = IOsenseEventCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            if (service != null) {
                service.notifyProcessTerminateFinish(ioeCallback);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "notifyProcessTerminateFinish for app failed " + e);
        }
    }

    public void requestSceneAction(Bundle bundle) {
        try {
            IOsenseResManager service = getService();
            if (service != null) {
                service.requestSceneAction(bundle);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "externalReqSceneAction for external caller failed " + e);
        }
    }

    public void requestFreezeDelay(Context context, String reason, FreezeDelayCallback callback) {
        try {
            if (callback == null || context == null || reason == null) {
                Log.e(TAG, "requestFreezeDelay failed because param is null");
                return;
            }
            IFreezeDelayCallback ifdCallback = IFreezeDelayCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            int pid = Process.myPid();
            if (service != null) {
                service.requestFreezeDelay(context.getPackageName(), context.getApplicationInfo().uid, pid, reason, ifdCallback);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "requestFreezeDelay " + e);
        }
    }

    public boolean cancelFreezeDelay(Context context, int requestId) {
        try {
            if (context == null) {
                Log.e(TAG, "cancelFreezeDelay failed because param is null");
                return false;
            }
            IOsenseResManager service = getService();
            if (service == null) {
                return false;
            }
            boolean result = service.cancelFreezeDelay(context.getPackageName(), context.getApplicationInfo().uid, requestId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "cancelFreezeDelay " + e);
            return false;
        }
    }

    public long getRemainingFreezeTime(Context context) {
        try {
            if (context == null) {
                Log.e(TAG, "getRemainingFreezeTime failed because context is null");
                return -1L;
            }
            IOsenseResManager service = getService();
            if (service == null) {
                return -1L;
            }
            long time = service.getRemainingFreezeTime(context.getPackageName(), context.getApplicationInfo().uid);
            return time;
        } catch (RemoteException e) {
            Log.e(TAG, "getRemainingFreezeTime " + e);
            return -1L;
        }
    }

    public void startBackgroundRunning(Context context, int bgMode, BgRunningCallback callback) {
        try {
            if (callback == null || context == null) {
                Log.e(TAG, "startBackgroundRunning failed because param is null");
                return;
            }
            IBgRunningCallback ibrCallback = IBgRunningCallback.Stub.asInterface(callback.asBinder());
            IOsenseResManager service = getService();
            int pid = Process.myPid();
            if (service != null) {
                service.startBackgroundRunning(context.getPackageName(), context.getApplicationInfo().uid, pid, bgMode, ibrCallback);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "startBackgroundRunning " + e);
        }
    }

    public boolean stopBackgroundRunning(Context context, int requestId) {
        try {
            if (context == null) {
                Log.e(TAG, "stopBackgroundRunning failed because param is null");
                return false;
            }
            IOsenseResManager service = getService();
            if (service == null) {
                return false;
            }
            boolean result = service.stopBackgroundRunning(context.getPackageName(), context.getApplicationInfo().uid, requestId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "stopBackgroundRunning " + e);
            return false;
        }
    }

    public boolean requestExactWork(Context context, String reason, List<Integer> modeList) {
        if (context == null || modeList == null || modeList.size() == 0 || reason == null) {
            Log.e(TAG, "requestExactWork failed because param is null");
            return false;
        }
        int mode = 0;
        Iterator<Integer> it = modeList.iterator();
        while (it.hasNext()) {
            int i = it.next().intValue();
            mode |= i;
        }
        try {
            IOsenseResManager service = getService();
            if (service == null) {
                return false;
            }
            boolean result = service.requestExactWork(context.getPackageName(), context.getApplicationInfo().uid, reason, mode);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "requestExactWork " + e);
            return false;
        }
    }

    public boolean cancelExactWork(Context context, List<Integer> modeList) {
        if (context == null || modeList == null || modeList.size() == 0) {
            Log.e(TAG, "cancelExactWork failed because param is null");
            return false;
        }
        int mode = 0;
        Iterator<Integer> it = modeList.iterator();
        while (it.hasNext()) {
            int i = it.next().intValue();
            mode |= i;
        }
        try {
            IOsenseResManager service = getService();
            if (service == null) {
                return false;
            }
            boolean result = service.cancelExactWork(context.getPackageName(), context.getApplicationInfo().uid, mode);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "cancelExactWork " + e);
            return false;
        }
    }

    public void requestInstantCpuLoad() {
        try {
            IOsenseResManager service = getService();
            if (service != null) {
                service.requestInstantCpuLoad();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "requestInstantCpuLoad for external caller failed " + e);
        }
    }

    public void releaseInstantCpuLoad() {
        try {
            IOsenseResManager service = getService();
            if (service != null) {
                service.releaseInstantCpuLoad();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "releaseInstantCpuLoad for external caller failed " + e);
        }
    }
}
