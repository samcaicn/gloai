package com.android.internal.widget.floatingtoolbar;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOverflowPanelExt {
    default boolean hookOverflowPanel() {
        return false;
    }

    default void hookSetScrollerbar(View overflowPanel) {
    }
}
