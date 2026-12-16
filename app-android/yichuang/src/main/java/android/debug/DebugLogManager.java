package android.debug;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.util.OplusResolverIntentUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DebugLogManager extends IDebugLogManager {
    private static final String TAG = TAG_BASE + DebugLogManager.class.getSimpleName();
    private static final HashMap<String, Object> sDefaultMaps = new HashMap<>();
    private static volatile DebugLogManager sInstance = null;
    private ArrayList<String> mActiveList = new ArrayList<>();

    private DebugLogManager(Context context) {
        sDefaultMaps.put("media", AudioLogManager.getInstance(context));
        sDefaultMaps.put("bluetooth", BluetoothLogManager.getInstance(context));
        sDefaultMaps.put("gps", GpsLogManager.getInstance(context));
        sDefaultMaps.put("wifi", WifiLogManager.getInstance(context));
        sDefaultMaps.put("network", NetworkLogManager.getInstance(context));
        sDefaultMaps.put("sensor", SensorLogManager.getInstance(context));
        sDefaultMaps.put(OplusResolverIntentUtil.DEFAULT_APP_CAMERA, CameraLogManager.getInstance(context));
        sDefaultMaps.put("junk", OplusPerfLogkit.getInstance(context));
        sDefaultMaps.put("OneTraceAlwaysOn", OneTraceLogkitManager.getInstance(context));
        sDefaultMaps.put("inputmethod", InputMethodLogManager.getInstance(context));
        sDefaultMaps.put("touch", TouchLogManager.getInstance(context));
    }

    public static DebugLogManager getInstance() {
        return getInstance(null);
    }

    public static DebugLogManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (DebugLogManager.class) {
                if (sInstance == null) {
                    sInstance = new DebugLogManager(context);
                }
            }
        }
        return sInstance;
    }

    public void setActiveList(ArrayList<String> list) throws RemoteException {
        if (list != null && list.size() > 0) {
            Log.d(TAG, "setActiveList: " + list.size());
            this.mActiveList = list;
        }
    }

    @Override // android.debug.IDebugLogManager
    public void setLogOn(long maxSize, String param) throws RemoteException {
        Log.d(TAG, "setLogOn: maxSize = " + maxSize + ", param = " + param);
        if (this.mActiveList != null && this.mActiveList.size() > 0) {
            Iterator<String> it = this.mActiveList.iterator();
            while (it.hasNext()) {
                String logList = it.next();
                IDebugLogManager activeManager = getActiveManager(logList);
                if (activeManager != null) {
                    activeManager.setLogOn(maxSize, param);
                }
            }
        }
    }

    @Override // android.debug.IDebugLogManager
    public void setLogOff() throws RemoteException {
        Log.d(TAG, "setLogOff: ");
        if (this.mActiveList != null && this.mActiveList.size() > 0) {
            Iterator<String> it = this.mActiveList.iterator();
            while (it.hasNext()) {
                String logList = it.next();
                IDebugLogManager activeManager = getActiveManager(logList);
                if (activeManager != null) {
                    activeManager.setLogOff();
                }
            }
        }
    }

    @Override // android.debug.IDebugLogManager
    public void setLogDump() throws RemoteException {
        Log.d(TAG, "setLogDump: ");
        if (this.mActiveList != null && this.mActiveList.size() > 0) {
            Iterator<String> it = this.mActiveList.iterator();
            while (it.hasNext()) {
                String logList = it.next();
                IDebugLogManager activeManager = getActiveManager(logList);
                if (activeManager != null) {
                    activeManager.setLogDump();
                }
            }
        }
    }

    @Override // android.debug.IDebugLogManager
    public void setLogLevel(int level) throws RemoteException {
        Log.d(TAG, "setLogLevel:  " + level);
    }

    public IDebugLogManager getActiveManager(String type) {
        try {
            return (IDebugLogManager) sDefaultMaps.get(type);
        } catch (Exception e) {
            Log.e(TAG, "get active manager failed: " + type);
            return null;
        }
    }
}
