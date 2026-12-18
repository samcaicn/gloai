package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyLL extends LinearLayout {
    public double a;
    public double b;
    public a c;
    public b d;
    public boolean e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();

        void b();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a();
    }

    public MyLL(Context context) {
        this(context, null);
    }

    public MyLL(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyLL(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0d;
        this.b = 0.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        if (r0 != 3) goto L40;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getAction()
            if (r0 == 0) goto Lbf
            java.lang.String r1 = "aaat"
            r2 = 1
            if (r0 == r2) goto L40
            r3 = 2
            if (r0 == r3) goto L13
            r3 = 3
            if (r0 == r3) goto L40
            goto Lcd
        L13:
            boolean r0 = r9.e
            if (r0 != 0) goto Lcd
            float r0 = r10.getX()
            double r3 = (double) r0
            double r5 = r9.a
            double r3 = r3 - r5
            double r3 = java.lang.Math.abs(r3)
            float r0 = r10.getY()
            double r5 = (double) r0
            double r7 = r9.b
            double r5 = r5 - r7
            double r5 = java.lang.Math.abs(r5)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lcd
            java.lang.String r10 = "dispatchTouchEvent_ACTION_MOVE——拦截:"
            glide.w_.a.m.a.b(r1, r10)
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r2)
            return r2
        L40:
            java.lang.String r0 = "aaau"
            java.lang.String r3 = "ACTION_UP:"
            glide.w_.a.m.a.b(r0, r3)
            com.luxin.yichuang.view.MyLL$b r0 = r9.d
            if (r0 == 0) goto L4e
            r0.a()
        L4e:
            boolean r0 = r9.e
            if (r0 != 0) goto Lcd
            float r0 = r10.getY()
            double r3 = (double) r0
            double r5 = r9.b
            double r3 = r3 - r5
            double r3 = java.lang.Math.abs(r3)
            r5 = 4636737291354636288(0x4059000000000000, double:100.0)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto La2
            float r0 = r10.getX()
            double r3 = (double) r0
            double r7 = r9.a
            double r3 = r3 - r7
            double r3 = java.lang.Math.abs(r3)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto La2
            float r0 = r10.getX()
            double r3 = (double) r0
            double r5 = r9.a
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8b
            java.lang.String r0 = "向右滑"
            glide.w_.a.m.a.b(r1, r0)
            com.luxin.yichuang.view.MyLL$a r0 = r9.c
            if (r0 == 0) goto L8b
            r0.b()
        L8b:
            float r0 = r10.getX()
            double r3 = (double) r0
            double r5 = r9.a
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto La2
            java.lang.String r0 = "向左滑"
            glide.w_.a.m.a.b(r1, r0)
            com.luxin.yichuang.view.MyLL$a r0 = r9.c
            if (r0 == 0) goto La2
            r0.a()
        La2:
            float r0 = r10.getX()
            double r0 = (double) r0
            double r3 = r9.a
            double r0 = r0 - r3
            double r0 = java.lang.Math.abs(r0)
            float r3 = r10.getY()
            double r3 = (double) r3
            double r5 = r9.b
            double r3 = r3 - r5
            double r3 = java.lang.Math.abs(r3)
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 <= 0) goto Lcd
            return r2
        Lbf:
            float r0 = r10.getX()
            double r0 = (double) r0
            r9.a = r0
            float r0 = r10.getY()
            double r0 = (double) r0
            r9.b = r0
        Lcd:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.MyLL.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setOnLeftOrRightSlideCallback(a aVar) {
        this.c = aVar;
    }

    public void setOnUpCallback(b bVar) {
        this.d = bVar;
    }

    public void setSonIsHorizontalScroll(boolean z) {
        this.e = z;
    }
}
