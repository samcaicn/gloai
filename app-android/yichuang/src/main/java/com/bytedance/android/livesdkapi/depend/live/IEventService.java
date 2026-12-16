package com.bytedance.android.livesdkapi.depend.live;

import android.view.KeyEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IEventService {
    public static final int KEY_DOWN = 0;
    public static final int KEY_UP = 1;

    boolean postKeyEvent(int i, int i2, KeyEvent keyEvent);
}
