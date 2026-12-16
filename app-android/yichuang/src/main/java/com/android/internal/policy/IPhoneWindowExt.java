package com.android.internal.policy;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.IWindowExt;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPhoneWindowExt extends IWindowExt {
    default void init(Context context) {
    }

    default void setSystemBarColor(int color) {
    }

    default ViewGroup getContentParent() {
        return null;
    }

    default CharSequence getWindowTitle() {
        return "";
    }

    default boolean isUseDefaultNavigationBarColor() {
        return true;
    }

    default void hookGenerateLayout(PhoneWindow phoneWindow, TypedArray typedArray, Context context) {
    }

    default void updateActivityName(String name) {
    }

    default String getActivityName() {
        return null;
    }

    default boolean isFlexibleWindow() {
        return false;
    }

    default void hookForInputLogV(String msg) {
    }

    default int getRecoverNavigationColor(int color) {
        return color;
    }
}
