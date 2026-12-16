package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewRootImpl;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityExt {
    default void onCreateForActivity(Activity activity, Bundle savedInstanceState) {
    }

    default boolean isLoggable() {
        return false;
    }

    default boolean isAppDebuggable(boolean isAppDebuggable) {
        return isAppDebuggable;
    }

    default void hookForInputLogIsLevelVerbose(String msg) {
    }

    default void hookForInputLogV(String msg) {
    }

    default void hookForInputLogOnTouchEvent(String localClassName, MotionEvent event) {
    }

    default void debugEventHandled(InputEvent event, String detail) {
    }

    default void osenseSendFling(MotionEvent ev, int duration) {
    }

    default boolean shouldInterceptBackKeyForMultiSearch(IBinder token, KeyEvent event) {
        return false;
    }

    default boolean isZoomSupportMultiWindow(Activity activity, int windowingMode) {
        return false;
    }

    default void dumpViewExtraInfo(String prefix, PrintWriter writer) {
    }

    default void onConfigurationChanged(Configuration newConfig) {
    }

    default void onAttach() {
    }

    default boolean finishFlexibleActivityOnTouchOutside(IBinder token) {
        return false;
    }

    default boolean isSupportFlexibleSubDisplay() {
        return false;
    }

    default boolean isInMultiWindowModeInPocketStudio() {
        return false;
    }

    default boolean isSupportSplitScreenWindowingMode() {
        return false;
    }

    default void onScenarioChanged(Configuration newConfig) {
    }

    default void dumpAllViewRootImpl(View view, String prefix, PrintWriter writer) {
    }

    default boolean isSupportMiniPermissionDialog() {
        return false;
    }

    default boolean isFlexibleTaskAndHasCaption() {
        return false;
    }

    default int getScenario() {
        return 0;
    }

    default boolean isMinimized() {
        return false;
    }

    default boolean isAdjustInputMethod() {
        return false;
    }

    default void inputLogDebug(String content) {
    }

    default void inputLogError(String content) {
    }

    default boolean isInputErrorLogOn() {
        return false;
    }

    default boolean isInputDebugLogOn() {
        return false;
    }

    default void updateViewRootResident(ViewRootImpl viewRootImpl) {
    }

    default void attach(Context context, ComponentName componentName) {
    }

    default boolean finishActivityForNoTaskRoot(boolean isTaskRoot, Activity activity) {
        return false;
    }
}
