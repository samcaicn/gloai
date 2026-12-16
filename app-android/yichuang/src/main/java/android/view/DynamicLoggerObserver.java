package android.view;

import android.app.ActivityThread;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DynamicLoggerObserver extends ContentObserver {
    private static final String SYSTEM_UI = "com.android.systemui";
    private static final String TAG = "OplusSmartLogManager";
    private static DynamicLoggerObserver sDynamicLogger;
    private Context mContext;
    private static final String LOG_SWITCH_TYPE_SETTINGS = "log_switch_type";
    private static final Uri LOG_SWITCH_SETTINGS_URI = Settings.System.getUriFor(LOG_SWITCH_TYPE_SETTINGS);
    private static boolean sIsLogToolRun = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static CopyOnWriteArraySet<LogStateChangeListener> sListeners = new CopyOnWriteArraySet<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface LogStateChangeListener {
        void onLogStateChanged(boolean z);
    }

    public DynamicLoggerObserver() {
        super(new Handler());
    }

    public static boolean enableDynamicLoggerIfNeeded() {
        if (sDynamicLogger == null && isSystemProcess()) {
            ActivityThread currThread = ActivityThread.currentActivityThread();
            if (currThread.getApplication() != null && currThread.getApplication().getContentResolver() != null) {
                Log.d(TAG, "enableDynamicLogger init = " + currThread.getWrapper().getProcessNameSafely());
                sDynamicLogger = new DynamicLoggerObserver();
                sDynamicLogger.observer(currThread.getApplication());
            }
        }
        return sDynamicLogger != null;
    }

    private void observer(Context context) {
        this.mContext = context;
        try {
            context.getContentResolver().registerContentObserver(LOG_SWITCH_SETTINGS_URI, true, this, -1);
            onLogToolStateChanged();
        } catch (Exception e) {
            Log.e(TAG, "observer error: " + e.getMessage());
        }
    }

    public static boolean isSystemProcess() {
        if (ActivityThread.isSystem()) {
            return true;
        }
        ActivityThread currThread = ActivityThread.currentActivityThread();
        return (currThread == null || currThread.getWrapper().getProcessNameSafely() == null || !"com.android.systemui".equalsIgnoreCase(currThread.getWrapper().getProcessNameSafely())) ? false : true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange, Uri uri, int userId) {
        try {
            if (LOG_SWITCH_SETTINGS_URI.equals(uri)) {
                onLogToolStateChanged();
            }
        } catch (Exception e) {
            Log.e(TAG, "onchange error: " + e.getMessage());
        }
    }

    private void onLogToolStateChanged() {
        boolean lastState = sIsLogToolRun;
        sIsLogToolRun = Settings.System.getInt(this.mContext.getContentResolver(), LOG_SWITCH_TYPE_SETTINGS, 0) == 1 || SystemProperties.getBoolean("persist.sys.alwayson.enable", false) || SystemProperties.getBoolean("ro.oplusupgrade.alpha.type", false);
        Log.d(TAG, "onLogToolStateChanged, last = " + lastState + ", curr = " + sIsLogToolRun);
        Iterator<LogStateChangeListener> it = sListeners.iterator();
        while (it.hasNext()) {
            LogStateChangeListener listener = it.next();
            try {
                listener.onLogStateChanged(sIsLogToolRun);
            } catch (Exception e) {
                Log.e(TAG, "notify LogToolStateChanged for listener failed " + e.getMessage());
            }
        }
    }

    public static boolean isLogToolRun() {
        return sIsLogToolRun;
    }

    public static boolean registerLogStateChangeListener(LogStateChangeListener listener) {
        return sListeners.add(listener);
    }

    public static boolean unregisterLogStateChangeListener(LogStateChangeListener listener) {
        return sListeners.remove(listener);
    }
}
