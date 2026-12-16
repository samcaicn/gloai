package com.oplus.widget;

import android.animation.Animator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OplusBottomMenuCallback extends OplusPagerCallback {
    public static final int INVALID_POSITION = -1;
    public static final int UPDATE_MODE_ANIMATE = 1;
    public static final int UPDATE_MODE_DIRECT = 0;
    public static final int UPDATE_MODE_OUTER = 2;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface Updater {
        Animator getUpdater(int i, int i2);

        boolean visibleFirst();
    }

    void lockMenuUpdate();

    void setMenuUpdateMode(int i);

    void unlockMenuUpdate();

    void updateMenuScrollData();

    void updateMenuScrollPosition(int i, float f);

    void updateMenuScrollState(int i);
}
