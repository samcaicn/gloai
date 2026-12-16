package com.ss.ugc.live.barrage.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: BarrageLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0017J\b\u0010\u0013\u001a\u00020\u0011H\u0007J\b\u0010\u0014\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0017J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000eH\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "Landroid/view/View;", "Lcom/ss/ugc/live/barrage/view/IBarrageLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "controllerPriorityList", "Ljava/util/ArrayList;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "mEnableTouch", "", "mTouchController", "addController", "", "controller", "cleanBarrage", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "removeController", "setEnableTouch", "enable", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class BarrageLayout extends View {
    private final ArrayList<AbsBarrageController> a;
    private AbsBarrageController b;
    private boolean c;

    public BarrageLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BarrageLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.a = r3
            r3 = 1
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.view.BarrageLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ BarrageLayout(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast(null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public void setEnableTouch(boolean enable) {
        this.c = enable;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbsBarrageController absBarrageController = (AbsBarrageController) ZeusTransformUtils.preCheckCast(this.a.get(i), AbsBarrageController.class, "com.byted.broadcast.lite");
            absBarrageController.b(canvas);
            absBarrageController.a(canvas);
        }
    }

    public void a(AbsBarrageController absBarrageController) {
        int size = this.a.size();
        if (absBarrageController != null) {
            this.a.add(size, absBarrageController);
        }
    }

    public final void a() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((AbsBarrageController) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrageController.class, "com.byted.broadcast.lite")).b();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        AbsBarrageController absBarrageController;
        l.d(event, "event");
        if (this.c) {
            int action = event.getAction();
            if (action == 0) {
                Iterator<AbsBarrageController> it = this.a.iterator();
                while (it.hasNext()) {
                    AbsBarrageController absBarrageController2 = (AbsBarrageController) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrageController.class, "com.byted.broadcast.lite");
                    if (absBarrageController2.a(event)) {
                        this.b = absBarrageController2;
                        return true;
                    }
                }
            } else if (action == 1) {
                AbsBarrageController absBarrageController3 = this.b;
                if (absBarrageController3 != null) {
                    try {
                        return absBarrageController3.a(event);
                    } finally {
                        this.b = (AbsBarrageController) ZeusTransformUtils.preCheckCast(null, AbsBarrageController.class, "com.byted.broadcast.lite");
                    }
                }
            } else if ((action == 2 || action == 3) && (absBarrageController = this.b) != null) {
                return absBarrageController.a(event);
            }
            return super.onTouchEvent(event);
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }
}
