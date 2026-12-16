package com.bytedance.ies.xelement.picker.e;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.ies.xelement.picker.view.WheelView;

/* compiled from: LoopViewGestureListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {
    private final WheelView a;

    public d(WheelView wheelView) {
        this.a = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.a.a(f2);
        return true;
    }
}
