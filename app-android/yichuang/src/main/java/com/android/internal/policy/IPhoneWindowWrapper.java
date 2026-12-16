package com.android.internal.policy;

import android.view.IWindowWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPhoneWindowWrapper extends IWindowWrapper {
    default void setForcedNavigationBarColor(boolean isForced) {
    }

    default boolean isForcedNavigationBarColor() {
        return false;
    }

    default void setForcedStatusBarColor(boolean isForced) {
    }

    default CharSequence getTitle() {
        return "";
    }

    default DecorView getDecorView() {
        return null;
    }

    @Override // 
    default IPhoneWindowExt getExtImpl() {
        return null;
    }
}
