package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsMakeupEffectInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AnnotationDrawingView extends View {
    public DrawMode a;
    public Paint b;
    public List<b> c;
    public List<b> d;
    public Path e;

    /* renamed from: f, reason: collision with root package name */
    public PointF f161f;
    public PointF g;
    public c h;
    public int i;
    public int j;
    public boolean k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum DrawMode {
        FREE_HAND,
        RECTANGLE,
        CIRCLE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DrawMode.values().length];
            a = iArr;
            try {
                iArr[DrawMode.FREE_HAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DrawMode.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DrawMode.CIRCLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public Path a;
        public Paint b;

        public b(Path path, Paint paint, DrawMode drawMode) {
            this.a = path;
            this.b = paint;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(int i, int i2);
    }

    public AnnotationDrawingView(Context context) {
        super(context);
        this.a = DrawMode.FREE_HAND;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.i = 8;
        this.j = -65536;
        g();
    }

    public final float a(PointF pointF, PointF pointF2) {
        float f2 = pointF.x - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        return (float) Math.sqrt((f2 * f2) + (f3 * f3));
    }

    public void b() {
        if (this.c.size() > 0) {
            this.k = true;
        }
        invalidate();
        i();
    }

    public final void c(float f2, float f3) {
        PointF pointF = this.g;
        pointF.x = f2;
        pointF.y = f3;
        if (this.k && this.a == DrawMode.FREE_HAND && a(this.f161f, pointF) >= 5.0f) {
            e();
        }
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            this.e.lineTo(f2, f3);
        } else if (i == 2 || i == 3) {
            if (this.k) {
                e();
            }
            m();
        }
        invalidate();
    }

    public final RectF d(PointF pointF, PointF pointF2) {
        return new RectF(Math.min(pointF.x, pointF2.x), Math.min(pointF.y, pointF2.y), Math.max(pointF.x, pointF2.x), Math.max(pointF.y, pointF2.y));
    }

    public void e() {
        this.k = false;
        this.c.clear();
        this.d.clear();
        i();
    }

    public final void f(float f2, float f3) {
        PointF pointF = this.g;
        pointF.x = f2;
        pointF.y = f3;
        if (this.a == DrawMode.FREE_HAND && a(this.f161f, pointF) < 5.0f) {
            this.e = null;
            return;
        }
        Path path = new Path();
        Paint paint = new Paint(this.b);
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            path.set(this.e);
        } else if (i == 2) {
            path.addRect(d(this.f161f, this.g), Path.Direction.CW);
            paint.setStyle(Paint.Style.STROKE);
        } else if (i == 3) {
            float a2 = a(this.f161f, this.g);
            PointF pointF2 = this.f161f;
            path.addCircle(pointF2.x, pointF2.y, a2, Path.Direction.CW);
            paint.setStyle(Paint.Style.STROKE);
        }
        b bVar = new b(path, paint, this.a);
        PointF pointF3 = this.f161f;
        new PointF(pointF3.x, pointF3.y);
        PointF pointF4 = this.g;
        new PointF(pointF4.x, pointF4.y);
        this.c.add(bVar);
        this.e = null;
        this.d.clear();
        i();
    }

    public final void g() {
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setStrokeWidth(this.i);
        this.b.setColor(this.j);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeJoin(Paint.Join.ROUND);
        this.b.setStrokeCap(Paint.Cap.ROUND);
    }

    public DrawMode getCurrentMode() {
        return this.a;
    }

    public List<b> getDrawPaths() {
        return new ArrayList(this.c);
    }

    public int getHistoryCount() {
        return this.c.size();
    }

    public int getRedoCount() {
        return this.d.size();
    }

    public boolean h() {
        return this.k;
    }

    public final void i() {
        c cVar = this.h;
        if (cVar != null) {
            cVar.a(this.c.size(), this.d.size());
        }
    }

    public boolean j() {
        if (this.k) {
            this.k = false;
            invalidate();
            i();
            return true;
        }
        if (this.d.isEmpty()) {
            return false;
        }
        List<b> list = this.d;
        this.c.add(list.remove(list.size() - 1));
        invalidate();
        i();
        return true;
    }

    public final void k(float f2, float f3) {
        this.f161f = new PointF(f2, f3);
        this.g = new PointF(f2, f3);
        this.e = new Path();
        if (a.a[this.a.ordinal()] != 1) {
            return;
        }
        this.e.moveTo(f2, f3);
    }

    public boolean l() {
        if (this.c.isEmpty()) {
            return false;
        }
        List<b> list = this.c;
        this.d.add(list.remove(list.size() - 1));
        invalidate();
        i();
        return true;
    }

    public final void m() {
        this.e.reset();
        int i = a.a[this.a.ordinal()];
        if (i == 2) {
            this.e.addRect(d(this.f161f, this.g), Path.Direction.CW);
        } else {
            if (i != 3) {
                return;
            }
            float a2 = a(this.f161f, this.g);
            Path path = this.e;
            PointF pointF = this.f161f;
            path.addCircle(pointF.x, pointF.y, a2, Path.Direction.CW);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (b bVar : this.c) {
            if (this.k) {
                bVar.b.setAlpha(0);
            } else {
                bVar.b.setAlpha(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
            }
            canvas.drawPath(bVar.a, bVar.b);
        }
        if (this.e != null) {
            if (this.k) {
                this.b.setAlpha(0);
            } else {
                this.b.setAlpha(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
            }
            canvas.drawPath(this.e, this.b);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            k(x, y);
            return true;
        }
        if (action == 1) {
            f(x, y);
            invalidate();
            return true;
        }
        if (action != 2) {
            return super.onTouchEvent(motionEvent);
        }
        c(x, y);
        invalidate();
        return true;
    }

    public void setDrawMode(DrawMode drawMode) {
        this.a = drawMode;
    }

    public void setOnHistoryChangeListener(c cVar) {
        this.h = cVar;
    }

    public void setStrokeColor(int i) {
        this.j = i;
        this.b.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.i = i;
        this.b.setStrokeWidth(i);
    }

    public AnnotationDrawingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = DrawMode.FREE_HAND;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.i = 8;
        this.j = -65536;
        g();
    }

    public AnnotationDrawingView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = DrawMode.FREE_HAND;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.i = 8;
        this.j = -65536;
        g();
    }
}
