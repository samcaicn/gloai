package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenEditScrollView extends ScrollView {
    public TaibenEditScrollView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        int i5 = i4 - i2;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getHeight() > getChildAt(0).getHeight()) {
            return false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public TaibenEditScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TaibenEditScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
