package com.ss.ugc.live.barrage.view;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SurfaceBarrageLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0017J\b\u0010\u0017\u001a\u00020\u0015H\u0007J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0017J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u000fH\u0016J*\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0016J\u0012\u0010&\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010'\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/ss/ugc/live/barrage/view/SurfaceBarrageLayout;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/ss/ugc/live/barrage/view/IBarrageLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "controllerPriorityList", "Ljava/util/ArrayList;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "isSurfaceCreated", "", "mEnableTouch", "mSurfaceHolder", "Landroid/view/SurfaceHolder;", "mTouchController", "addController", "", "controller", "cleanBarrage", "clear", "drawDanmu", "onDetachedFromWindow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "removeController", "setEnableTouch", "enable", "surfaceChanged", "holder", "format", "width", "height", "surfaceCreated", "surfaceDestroyed", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.view.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SurfaceBarrageLayout extends SurfaceView implements SurfaceHolder.Callback {
    private final ArrayList<AbsBarrageController> a;
    private AbsBarrageController b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private SurfaceHolder f1269d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1270e;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    public void setEnableTouch(boolean enable) {
        this.c = enable;
    }

    public final void a() {
        if (this.f1270e) {
            SurfaceHolder surfaceHolder = this.f1269d;
            Canvas lockCanvas = surfaceHolder != null ? surfaceHolder.lockCanvas() : null;
            if (lockCanvas != null) {
                lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                int size = this.a.size();
                for (int i = 0; i < size; i++) {
                    AbsBarrageController absBarrageController = (AbsBarrageController) ZeusTransformUtils.preCheckCast(this.a.get(i), AbsBarrageController.class, "com.byted.broadcast.lite");
                    absBarrageController.b(lockCanvas);
                    absBarrageController.a(lockCanvas);
                }
                SurfaceHolder surfaceHolder2 = this.f1269d;
                if (surfaceHolder2 != null) {
                    surfaceHolder2.unlockCanvasAndPost(lockCanvas);
                }
            }
        }
    }

    public final void b() {
        SurfaceHolder surfaceHolder = this.f1269d;
        Canvas lockCanvas = surfaceHolder != null ? surfaceHolder.lockCanvas() : null;
        if (lockCanvas != null) {
            lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            SurfaceHolder surfaceHolder2 = this.f1269d;
            if (surfaceHolder2 != null) {
                surfaceHolder2.unlockCanvasAndPost(lockCanvas);
            }
        }
    }

    public final void c() {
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

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        this.f1270e = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        this.f1270e = true;
        SurfaceHolder surfaceHolder = this.f1269d;
        Canvas lockCanvas = surfaceHolder != null ? surfaceHolder.lockCanvas() : null;
        if (lockCanvas != null) {
            lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            SurfaceHolder surfaceHolder2 = this.f1269d;
            if (surfaceHolder2 != null) {
                surfaceHolder2.unlockCanvasAndPost(lockCanvas);
            }
        }
    }
}
