package android.inputmethodservice;

import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.android.internal.inputmethod.IInputMethod;
import com.android.internal.inputmethod.IRemoteInputConnection;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IInputMethodServiceExt {
    default void setInputMethodUxEnabled(boolean enabled, String reason) {
    }

    default void onInsetsComputed(InputMethodService.Insets insets) {
    }

    default void hookOnColorChange(Uri uri) {
    }

    default void hookOnCreate(ContentObserver mSettingObserver, Context context) {
    }

    default void hookOnDestroy() {
    }

    default void configDebug(String[] args) {
    }

    default void updateExclusionRects(List<Rect> exclusionRects) {
    }

    default boolean isFoldDisplayOpen() {
        return false;
    }

    default boolean isShouldUseLandImeForPs(EditorInfo editorInfo) {
        return false;
    }

    default void onEditorInfoUpdate(EditorInfo editorInfo) {
    }

    default void updateNavigationBarOnShown(View navigationBarFrame) {
    }

    default void updateNavTouchableRect(Rect rect) {
    }

    default int updateNavButtonFlags(int navButtonFlags) {
        return navButtonFlags;
    }

    default void updateExtractViewStyle(View extractView) {
    }

    default void appPrivateCommand(String action, Bundle data) {
    }

    default boolean shouldShowImeWithHardKeyboard() {
        return false;
    }

    default void onConfigurationChanged(Configuration newConfig) {
    }

    default int getNavHeight() {
        return 0;
    }

    default void onInvalidateInput(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) {
    }

    default InputConnection onDispatchStartInput(InputConnection inputConnection, IInputMethod.StartInputParams params) {
        return inputConnection;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public interface IStaticExt {
        default void logDebug(String tag, String msg) {
        }

        default void logDebugIme(String tag, String msg) {
        }

        default void logMethodCallers(String tag, String msg) {
        }

        default void setAsyncBinderUxEnabled(boolean enabled, String reason) {
        }
    }
}
