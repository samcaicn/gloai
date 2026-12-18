package com.lynx.tasm.behavior.a_;

import android.view.MotionEvent;
import java.util.Map;

/* compiled from: EventTarget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface a {
    boolean blockNativeEvent();

    boolean dispatchTouch(String str, MotionEvent motionEvent);

    Map<String, com.lynx.tasm.b_.a> getEvents();

    int getSign();

    boolean ignoreFocus();

    boolean isFocusable();

    void offResponseChain();

    void onFocusChanged(boolean z, boolean z2);

    void onResponseChain();

    a parent();
}
