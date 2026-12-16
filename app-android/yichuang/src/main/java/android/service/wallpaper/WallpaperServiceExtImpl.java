package android.service.wallpaper;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.UserHandle;
import android.service.wallpaper.OplusWallpaperLogUtils;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.util.MergedConfiguration;
import android.util.Slog;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.ClientWindowFrames;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WallpaperServiceExtImpl implements IWallpaperServiceExt {
    private static final int SECONDARY_DISPLAY_ID = 1;
    private static final String TAG = "WallpaperServiceExtImpl";
    private boolean mIsFromSwitchingUser = false;
    WallpaperService mWallpaperService;
    OplusWallpaperServiceHelper mWallpaperServiceHelper;

    public WallpaperServiceExtImpl(Object base) {
        this.mWallpaperServiceHelper = null;
        this.mWallpaperService = null;
        this.mWallpaperService = (WallpaperService) base;
        this.mWallpaperServiceHelper = new OplusWallpaperServiceHelper();
        OplusWallpaperHelper.initIsSupportSeparateWallpaper();
        if (OplusWallpaperHelper.supportSeparateWallpaper()) {
            OplusWallpaperHelper.initIsSwitchingEngineOnDisplay();
        }
    }

    public void addEngine(WallpaperService.Engine engine) {
        if (this.mWallpaperServiceHelper != null) {
            this.mWallpaperServiceHelper.addEngine(engine);
        }
    }

    public void registerSetingsContentObserver(Context context) {
        if (this.mWallpaperServiceHelper != null) {
            this.mWallpaperServiceHelper.registerSetingsContentObserver(context);
        }
    }

    public void removeEngine(WallpaperService.Engine engine) {
        if (this.mWallpaperServiceHelper != null) {
            this.mWallpaperServiceHelper.removeEngine(engine);
        }
    }

    public void unregisterSettingsContentObserver(Context context) {
        if (this.mWallpaperServiceHelper != null) {
            this.mWallpaperServiceHelper.unregisterSettingsContentObserver(context);
        }
    }

    public void onBind(Intent intent) {
        if (OplusWallpaperLogUtils.DEBUG) {
            Log.d(TAG, "onBind: intent = " + intent);
        }
        this.mIsFromSwitchingUser = "fromSwitchingUser".equals(intent.getIdentifier());
    }

    public void setWallpaperService(WallpaperService service) {
        this.mWallpaperService = service;
    }

    int getUserId() {
        if (this.mWallpaperService != null) {
            return this.mWallpaperService.getUserId();
        }
        return UserHandle.myUserId();
    }

    public void adjustMessageQueue(Handler handler, Message msg) {
        if (handler != null) {
            if (handler.hasMessages(msg.what)) {
                handler.sendMessage(msg);
                return;
            }
            if (OplusWallpaperLogUtils.DEBUG) {
                Slog.d(TAG, "adjustMessageQueue send msg=" + msg.what + " to front");
            }
            OplusWallpaperHelper.adjustMessageQueueInternal(handler, msg);
        }
    }

    public void onDispatchAppVisibility(boolean visible, boolean debug) {
        if (debug) {
            Log.i(TAG, "Dispatch app visibility: " + visible);
        }
    }

    public boolean isFromSwitchingUser() {
        return this.mIsFromSwitchingUser;
    }

    public boolean blockReportResizeForWallpaper(ClientWindowFrames currentWinFrames, ClientWindowFrames newWinFrames, MergedConfiguration currentMergedConfiguration, MergedConfiguration newMergedConfiguration, int currentDisplayId, int newDisplayId, boolean reportDraw, boolean forceLayout, SurfaceControl surfaceControl) {
        boolean shouldBlock = false;
        boolean frameChanged = (currentWinFrames.frame.equals(newWinFrames.frame) && currentWinFrames.displayFrame.equals(newWinFrames.displayFrame) && currentWinFrames.parentFrame.equals(newWinFrames.parentFrame)) ? false : true;
        boolean configChanged = !currentMergedConfiguration.equals(newMergedConfiguration);
        boolean displayChanged = currentDisplayId != newDisplayId;
        if (!frameChanged && !configChanged && !displayChanged && !forceLayout && !reportDraw) {
            shouldBlock = true;
        }
        if (shouldBlock) {
            Log.d(TAG, "Block update resized of " + surfaceControl);
        }
        return shouldBlock;
    }

    public void registerLogSwitchObserver(Context context) {
        if (Process.isIsolated()) {
            return;
        }
        OplusWallpaperLogUtils.WallpaperLogSwitchObserver observer = new OplusWallpaperLogUtils.WallpaperLogSwitchObserver();
        OplusWallpaperLogUtils.registerLogSwitchObserver(context, observer);
    }

    public boolean isSecondaryDisplay(Display display) {
        return OplusWallpaperHelper.isFlipDevice() && display != null && display.getDisplayId() == 1;
    }
}
