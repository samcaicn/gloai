package com.android.internal.app;

import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IAlertControllerWrapper {
    default CharSequence getTitle() {
        return "";
    }

    default CharSequence getMessage() {
        return "";
    }

    default CharSequence getPositionButtonText() {
        return "";
    }

    default CharSequence getNegativeButtonText() {
        return "";
    }

    default CharSequence getNeutralButtonText() {
        return "";
    }

    default TextView getMessageView() {
        return null;
    }

    default Button getPositiveButton() {
        return null;
    }

    default Button getNegativeButton() {
        return null;
    }

    default Button getNeutralButton() {
        return null;
    }

    default ScrollView getScrollView() {
        return null;
    }

    default void setUpView() {
    }

    default void selectContentView() {
    }
}
