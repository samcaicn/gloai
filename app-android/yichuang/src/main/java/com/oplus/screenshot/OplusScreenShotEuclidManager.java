package com.oplus.screenshot;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.IOplusLongshotWindowManager;
import android.view.OplusBaseLayoutParams;
import android.view.OplusLongshotWindowManager;
import android.view.WindowManager;
import com.oplus.util.OplusLog;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.view.OplusWindowManager;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import oplus.util.OplusStatistics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusScreenShotEuclidManager implements IOplusScreenShotEuclidManager {
    private static final String APP_ID = "20088";
    private static final boolean DBG = true;
    private static final String END_TIME = "endTime";
    private static final String EVENT_ID = "screenshot_performance";
    private static final String KEY_SCREENSHOT_DESC = "input#shot";
    private static final String PROCESS_TIME = "procTime";
    private static final String RELATION_ID = "RelationId";
    private static final String SCREENSHOT_DESC = "screenshotDesc";
    private static final String SCREENSHOT_RELATION_ID = "screenshot_relation_id";
    private static final String SCREENSHOT_START_TIME = "screenshot_start_time";
    private static final String START_TIME = "startTime";
    private static final String TAG = "LongshotDump/OplusScreenShotEuclidManager";
    private static volatile OplusScreenShotEuclidManager sInstance = null;

    public static OplusScreenShotEuclidManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusScreenShotEuclidManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusScreenShotEuclidManager();
                }
            }
        }
        return sInstance;
    }

    OplusScreenShotEuclidManager() {
    }

    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public boolean updateSpecialSystemBar(WindowManager.LayoutParams lp) {
        return OplusWindowManager.isUseLastStatusBarTint(lp) || OplusWindowManager.updateDarkNavigationBar(lp);
    }

    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public boolean skipSystemUiVisibility(WindowManager.LayoutParams lp) {
        OplusBaseLayoutParams cbp = (OplusBaseLayoutParams) OplusTypeCastingHelper.typeCasting(OplusBaseLayoutParams.class, lp);
        if (cbp == null) {
            return false;
        }
        boolean result = cbp.mOplusLayoutParams.getSkipSystemUiVisibility();
        return result;
    }

    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public boolean isSpecialAppWindow(boolean appWindow, WindowManager.LayoutParams attrs) {
        if (OplusWindowManager.LayoutParams.isFullscreen(attrs) && OplusWindowManager.LayoutParams.isLongshotWindow(attrs.type)) {
            return true;
        }
        return appWindow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public boolean takeScreenshot(Context context, int screenshotType, boolean hasStatus, boolean hasNav, Handler handler) {
        long startTime = SystemClock.uptimeMillis();
        OplusScreenshotManager sm = OplusLongshotUtils.getScreenshotManager(context);
        if (sm == null || !sm.isScreenshotSupported()) {
            OplusLog.e(true, TAG, "takeScreenshot : FAIL sm = " + sm + " , " + (sm == null ? false : sm.isScreenshotSupported()));
            return false;
        }
        String relationId = UUID.randomUUID().toString().replace("-", "");
        Bundle extras = new Bundle();
        extras.putString(SCREENSHOT_RELATION_ID, relationId);
        extras.putLong(SCREENSHOT_START_TIME, startTime);
        if (handler instanceof IOplusScreenshotHelper) {
            IOplusScreenshotHelper helper = (IOplusScreenshotHelper) handler;
            extras.putString(OplusScreenshotManager.SCREENSHOT_SOURCE, helper.getSource());
            extras.putBoolean(OplusScreenshotManager.GLOBAL_ACTION_VISIBLE, helper.isGlobalAction());
        }
        extras.putBoolean(OplusScreenshotManager.SCREENSHOT_ORIENTATION, isLandscape(context));
        try {
            sm.takeScreenshot(extras);
            Map<String, String> logMap = new HashMap<>();
            logMap.put(RELATION_ID, relationId);
            logMap.put(SCREENSHOT_DESC, KEY_SCREENSHOT_DESC);
            logMap.put(START_TIME, String.valueOf(startTime));
            logMap.put(END_TIME, String.valueOf(SystemClock.uptimeMillis()));
            OplusStatistics.onCommon(context, APP_ID, APP_ID, EVENT_ID, logMap, false);
            OplusLog.d(true, TAG, "takeScreenshot : PASS");
            return true;
        } catch (Throwable th) {
            Map<String, String> logMap2 = new HashMap<>();
            logMap2.put(RELATION_ID, relationId);
            logMap2.put(SCREENSHOT_DESC, KEY_SCREENSHOT_DESC);
            logMap2.put(START_TIME, String.valueOf(startTime));
            logMap2.put(END_TIME, String.valueOf(SystemClock.uptimeMillis()));
            OplusStatistics.onCommon(context, APP_ID, APP_ID, EVENT_ID, logMap2, false);
            throw th;
        }
    }

    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public Handler getScreenShotHandler(Looper looper) {
        return new OplusGlobalActionHandler(Looper.getMainLooper());
    }

    @Override // com.oplus.screenshot.IOplusScreenShotEuclidManager
    public IOplusLongshotWindowManager getIOplusLongshotWindowManager() {
        return new OplusLongshotWindowManager();
    }

    private boolean isLandscape(Context context) {
        OplusScreenshotManager sm = OplusLongshotUtils.getScreenshotManager(context);
        if (sm.isLaunching()) {
            return sm.getRatation() == 1 || sm.getRatation() == 3;
        }
        Configuration configuration = context.getResources().getConfiguration();
        return configuration.orientation == 2;
    }
}
