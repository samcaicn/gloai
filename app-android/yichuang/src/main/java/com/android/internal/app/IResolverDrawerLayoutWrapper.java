package com.android.internal.app;

import com.android.internal.widget.IResolverDrawerLayoutExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IResolverDrawerLayoutWrapper {
    default IResolverDrawerLayoutExt getResolverDrawerLayoutExt() {
        return null;
    }

    default void performDrag(float dy) {
    }

    default boolean isNestedListChildScrolled() {
        return false;
    }

    default void setDismissOnScrollerFinished(boolean isFinished) {
    }

    default void smoothScrollTo(int yOffset, float velocity) {
    }

    default void dismiss() {
    }

    default boolean isDismissable() {
        return false;
    }
}
