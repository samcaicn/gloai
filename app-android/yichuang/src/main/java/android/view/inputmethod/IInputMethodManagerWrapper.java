package android.view.inputmethod;

import android.view.View;
import com.android.internal.inputmethod.IInputMethodClient;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInputMethodManagerWrapper {
    default IInputMethodManagerExt getExtImpl() {
        return new IInputMethodManagerExt() { // from class: android.view.inputmethod.IInputMethodManagerWrapper.1
        };
    }

    default void restartInput() {
    }

    default View getNextServedView() {
        return null;
    }

    default String getCurId() {
        return "";
    }

    default IInputMethodClient getClient() {
        return null;
    }
}
