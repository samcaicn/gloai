package android.service.wallpaper;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.service.wallpaper.WallpaperService;
import android.view.Display;
import android.view.IWindowSession;
import android.view.WindowManager;
import com.android.internal.os.HandlerCaller;
import com.android.internal.view.BaseIWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IEngineExt {
    public static final String DEFAULT_SURFACE_NAME = "Wallpaper BBQ wrapper";

    default boolean reportEngineShown(WallpaperService.IWallpaperEngineWrapper engineWrapper, boolean waitForEngineShown) {
        return false;
    }

    default void reportFinishDrawing(Handler handler, IWindowSession windowSession, BaseIWindow window) {
    }

    default void onCommand(String action, int x, int y, int z, Bundle extras, boolean resultRequested) {
    }

    default void setWallpaperService(WallpaperService wallpaperService) {
    }

    default boolean initLayoutForInvalidMaxBounds(Rect maxBounds, WindowManager.LayoutParams layout, Display display, int myWidth, int myHeight) {
        return false;
    }

    default String getBBQSurfaceControlName() {
        return DEFAULT_SURFACE_NAME;
    }

    default boolean needReportFinishDrawing(Bundle syncSeqIdBundle, int syncSeqId) {
        return false;
    }

    default int wrapConfigInfoIntoFlags(int flags, int smallestScreenWidthDp, int rotation) {
        return flags;
    }

    default void sendWallpaperCommandMsg(HandlerCaller caller, Message msg, WallpaperService.WallpaperCommand command) {
        caller.sendMessage(msg);
    }

    default void setShouldZoomOutWallpaper(boolean shouldZoomOutWallpaper) {
    }
}
