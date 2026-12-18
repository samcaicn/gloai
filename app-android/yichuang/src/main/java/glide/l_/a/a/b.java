package glide.l_.a.a;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;

/* compiled from: CustomGestureDetector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public int a = -1;
    public int b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f1420c;

    /* renamed from: d, reason: collision with root package name */
    public VelocityTracker f1421d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1422e;

    /* renamed from: f, reason: collision with root package name */
    public float f1423f;
    public float g;
    public final float h;
    public final float i;
    public c j;

    /* compiled from: CustomGestureDetector.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < 0.0f) {
                return true;
            }
            b.this.j.b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    public b(Context context, c cVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        this.j = cVar;
        this.f1420c = new ScaleGestureDetector(context, new a());
    }

    public final float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public final float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean d() {
        return this.f1422e;
    }

    public boolean e() {
        return this.f1420c.isInProgress();
    }

    public boolean f(MotionEvent motionEvent) {
        try {
            this.f1420c.onTouchEvent(motionEvent);
            return g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.a = motionEvent.getPointerId(0);
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f1421d = obtain;
            if (obtain != null) {
                obtain.addMovement(motionEvent);
            }
            this.f1423f = b(motionEvent);
            this.g = c(motionEvent);
            this.f1422e = false;
        } else if (action == 1) {
            this.a = -1;
            if (this.f1422e && this.f1421d != null) {
                this.f1423f = b(motionEvent);
                this.g = c(motionEvent);
                this.f1421d.addMovement(motionEvent);
                this.f1421d.computeCurrentVelocity(PlatformPageAdapter.MIN_CLICK_INTERVAL);
                float xVelocity = this.f1421d.getXVelocity();
                float yVelocity = this.f1421d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                    this.j.c(this.f1423f, this.g, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker = this.f1421d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1421d = null;
            }
        } else if (action == 2) {
            float b = b(motionEvent);
            float c2 = c(motionEvent);
            float f2 = b - this.f1423f;
            float f3 = c2 - this.g;
            if (!this.f1422e) {
                this.f1422e = Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= ((double) this.h);
            }
            if (this.f1422e) {
                this.j.a(f2, f3);
                this.f1423f = b;
                this.g = c2;
                VelocityTracker velocityTracker2 = this.f1421d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.a = -1;
            VelocityTracker velocityTracker3 = this.f1421d;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f1421d = null;
            }
        } else if (action == 6) {
            int b2 = l.b(motionEvent.getAction());
            if (motionEvent.getPointerId(b2) == this.a) {
                int i = b2 == 0 ? 1 : 0;
                this.a = motionEvent.getPointerId(i);
                this.f1423f = motionEvent.getX(i);
                this.g = motionEvent.getY(i);
            }
        }
        int i2 = this.a;
        this.b = motionEvent.findPointerIndex(i2 != -1 ? i2 : 0);
        return true;
    }
}
