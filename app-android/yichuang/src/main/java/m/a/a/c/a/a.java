package m.a.a.c.a;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import m.a.a.a.c;
import m.a.a.b.a.d;
import m.a.a.b.a.e.b;

/* compiled from: DanmakuTouchHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public final GestureDetector a;
    public c b;
    public RectF c;
    public final GestureDetector.OnGestureListener d;

    /* compiled from: DanmakuTouchHelper.java */
    /* renamed from: m.a.a.c.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0034a extends GestureDetector.SimpleOnGestureListener {
        public C0034a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return (a.this.b == null || a.this.b.getOnDanmakuClickListener() == null) ? false : true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            d i2 = a.this.i(motionEvent.getX(), motionEvent.getY());
            boolean g2 = (i2 == null || i2.isEmpty()) ? false : a.this.g(i2);
            return !g2 ? a.this.h() : g2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(c cVar) {
        C0034a c0034a = new C0034a();
        this.d = c0034a;
        this.b = cVar;
        this.c = new RectF();
        this.a = new GestureDetector(((View) cVar).getContext(), c0034a);
    }

    public static synchronized a e(c cVar) {
        a aVar;
        synchronized (a.class) {
            aVar = new a(cVar);
        }
        return aVar;
    }

    public boolean f(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    public final boolean g(d dVar) {
        c.a onDanmakuClickListener = this.b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.a(dVar);
        }
        return false;
    }

    public final boolean h() {
        c.a onDanmakuClickListener = this.b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.b(this.b);
        }
        return false;
    }

    public final d i(float f2, float f3) {
        b bVar = new b();
        this.c.setEmpty();
        d currentVisibleDanmakus = this.b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            m.a.a.b.a.c it = currentVisibleDanmakus.iterator();
            while (it.hasNext()) {
                m.a.a.b.a.b next = it.next();
                if (next != null) {
                    this.c.set(next.b(), next.e(), next.c(), next.a());
                    if (this.c.contains(f2, f3)) {
                        bVar.a(next);
                    }
                }
            }
        }
        return bVar;
    }
}
