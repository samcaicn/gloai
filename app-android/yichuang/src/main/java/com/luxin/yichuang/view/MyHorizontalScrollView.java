package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyHorizontalScrollView extends HorizontalScrollView {
    public float a;
    public MyLL b;
    public CoordinatorLayout c;

    public MyHorizontalScrollView(Context context) {
        super(context);
    }

    public MyHorizontalScrollView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyHorizontalScrollView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r0 != 3) goto L24;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            if (r0 == 0) goto L42
            if (r0 == r1) goto L32
            r2 = 2
            if (r0 == r2) goto L12
            r1 = 3
            if (r0 == r1) goto L32
            goto L52
        L12:
            float r0 = r3.a
            float r2 = r4.getX()
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            r2 = 1092616192(0x41200000, float:10.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L52
            android.view.ViewParent r0 = r3.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r3.c
            if (r0 == 0) goto L52
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L52
        L32:
            com.luxin.yichuang.view.MyLL r0 = r3.b
            r1 = 0
            if (r0 == 0) goto L3a
            r0.setSonIsHorizontalScroll(r1)
        L3a:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r3.c
            if (r0 == 0) goto L52
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L52
        L42:
            float r0 = r4.getX()
            r3.a = r0
            r4.getY()
            com.luxin.yichuang.view.MyLL r0 = r3.b
            if (r0 == 0) goto L52
            r0.setSonIsHorizontalScroll(r1)
        L52:
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.MyHorizontalScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCoordinatorLayout(CoordinatorLayout coordinatorLayout) {
        this.c = coordinatorLayout;
    }

    public void setMyLL(MyLL myLL) {
        this.b = myLL;
    }
}
