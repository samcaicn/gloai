package android.service.wallpaper;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.Slog;
import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWallpaperHelper {
    private static String TAG = "OplusWallpaperHelper";
    private static boolean mIsSupportSeparateWallpaper = false;
    private static boolean mIsSwitchingEngineOnDisplay = false;
    private static String SETTING_FOLD_MODE = "oplus_system_folding_mode";
    private static int FOLD_MODE_OPEN = 1;

    public static void initIsSupportSeparateWallpaper() {
        mIsSupportSeparateWallpaper = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.wallpaper.separate_wallpaper_for_multi_display");
        Slog.i(TAG, "initIsSupportSeparateWallpaper=" + mIsSupportSeparateWallpaper);
    }

    public static void initIsSwitchingEngineOnDisplay() {
        mIsSwitchingEngineOnDisplay = !isFoldRemapDisplayDisabled();
        Slog.i(TAG, "initIsSwitchingEngineOnDisplay=" + mIsSwitchingEngineOnDisplay);
    }

    public static boolean isFoldRemapDisplayDisabled() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled");
    }

    public static boolean supportSeparateWallpaper() {
        return mIsSupportSeparateWallpaper;
    }

    public static boolean isNeedSwitchingEngineOnDisplay() {
        return mIsSwitchingEngineOnDisplay;
    }

    public static boolean isFoldDevice() {
        return mIsSupportSeparateWallpaper && mIsSwitchingEngineOnDisplay;
    }

    public static boolean isFlipDevice() {
        return mIsSupportSeparateWallpaper && !mIsSwitchingEngineOnDisplay;
    }

    public static void adjustMessageQueueInternal(Handler handler, Message msg) {
        if (handler != null) {
            handler.sendMessageAtFrontOfQueue(msg);
        }
    }

    public static int getCurrentDisplayFlag(Context context) {
        int foldMode = Settings.Global.getInt(context.getContentResolver(), SETTING_FOLD_MODE, FOLD_MODE_OPEN);
        if (foldMode != FOLD_MODE_OPEN) {
            return 32;
        }
        return 16;
    }
}
