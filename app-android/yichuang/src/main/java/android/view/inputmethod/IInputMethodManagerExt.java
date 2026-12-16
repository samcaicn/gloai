package android.view.inputmethod;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.animation.Interpolator;
import com.android.internal.inputmethod.IRemoteInputConnection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInputMethodManagerExt {
    default int adjustForceFlag(int flags) {
        return flags;
    }

    default boolean configDebug(String[] args) {
        return false;
    }

    default void updateCursorAnchorInfoToSynergy(CursorAnchorInfo cursorAnchorInfo) {
    }

    default void onInvalidateInput(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) {
    }

    default void updateCurrentRootView(ViewRootImpl rootView) {
    }

    default void attachInfoToEditorInfo(EditorInfo editorInfo) {
    }

    default void onStartInput(int startInputSeq, String imeId) {
    }

    default void onStartInputResult(int startInputSeq, int resultCode, String imeId) {
    }

    default void onViewRootTouchEvent(ViewRootImpl rootView, MotionEvent event) {
    }

    default void onCallShowBeforeCheckFocus(View view) {
    }

    default int adjustStartInputFlags(View view, EditorInfo editorInfo, int flags) {
        return flags;
    }

    default boolean needForceNewFocus() {
        return false;
    }

    default boolean ignoreFinishInput(int displayId) {
        return false;
    }

    default Interpolator getAlphaInterpolator(boolean show) {
        return null;
    }

    default Interpolator getInsetsInterpolator(boolean show) {
        return null;
    }

    default void getZoomWindowMatrix(CursorAnchorInfo cursorAnchorInfo) {
    }

    default void hookUpdateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
    }

    default RectF convertArea(RectF area) {
        return area;
    }

    default PointF convertPoint(PointF point) {
        return point;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public interface IStaticExt {
        default void logDebug(String tag, String msg) {
        }

        default void logDebugIme(String tag, String msg) {
        }

        default void logMethodCallers(String tag, String msg) {
        }

        default InputMethodManager getInstanceForDisplay(int displayId) {
            return null;
        }
    }
}
