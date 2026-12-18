package com.facebook.fresco.animation.b;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.d;
import com.facebook.fresco.animation.frame.FrameSchedulerFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: AnimatedDrawable2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends Drawable implements Animatable, com.facebook.c.a.a {
    private static final Class<?> c = a.class;
    private static final b d = new c();
    private static FrameSchedulerFactory e;
    private int a;
    private boolean b;

    @Nullable
    private com.facebook.fresco.animation.a.a f;

    @Nullable
    private com.facebook.fresco.animation.frame.c g;
    private com.facebook.d.c h;

    @Nullable
    private Object i;
    private volatile boolean j;
    private long k;
    private long l;
    private long m;
    private int n;
    private long o;
    private long p;
    private int q;
    private volatile b r;

    @Nullable
    private volatile InterfaceC0123a s;

    @Nullable
    private d t;
    private final Runnable u;

    /* compiled from: AnimatedDrawable2.java */
    /* renamed from: com.facebook.fresco.animation.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0123a {
        void a(a aVar, com.facebook.fresco.animation.frame.c cVar, int i, boolean z, boolean z2, long j, long j2, long j3, long j4, long j5, long j6, long j7);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public static void a(FrameSchedulerFactory frameSchedulerFactory) {
        e = (FrameSchedulerFactory) ZeusTransformUtils.wrapperContextForParams(frameSchedulerFactory, FrameSchedulerFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(com.facebook.fresco.animation.frame.c cVar) {
        com.facebook.fresco.animation.frame.c cVar2 = (com.facebook.fresco.animation.frame.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.fresco.animation.frame.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.d.b.d(this.h) || cVar2 == null) {
            return;
        }
        this.g = cVar2;
    }

    public a() {
        this(null, null);
    }

    public a(@Nullable com.facebook.fresco.animation.a.a aVar, @Nullable Object obj) {
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = -1000;
        this.b = false;
        this.h = com.facebook.d.c.a;
        this.o = 8L;
        this.p = 0L;
        this.r = d;
        this.s = null;
        this.u = new Runnable() { // from class: com.facebook.fresco.animation.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                a aVar3 = a.this;
                aVar3.unscheduleSelf(aVar3.u);
                a.this.invalidateSelf();
            }
        };
        this.f = aVar2;
        this.g = a(aVar2, obj, this.h);
        this.i = obj;
    }

    public a(@Nullable com.facebook.fresco.animation.a.a aVar, @Nullable Object obj, com.facebook.d.c cVar) {
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = -1000;
        this.b = false;
        this.h = com.facebook.d.c.a;
        this.o = 8L;
        this.p = 0L;
        this.r = d;
        this.s = null;
        this.u = new Runnable() { // from class: com.facebook.fresco.animation.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                a aVar3 = a.this;
                aVar3.unscheduleSelf(aVar3.u);
                a.this.invalidateSelf();
            }
        };
        this.f = aVar2;
        this.h = cVar;
        this.g = a(aVar2, obj, cVar);
        this.i = obj;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar == null) {
            return super.getIntrinsicWidth();
        }
        return aVar.b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar == null) {
            return super.getIntrinsicHeight();
        }
        return aVar.c();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        com.facebook.fresco.animation.a.a aVar;
        if (this.j || (aVar = this.f) == null || aVar.e() <= 1) {
            return;
        }
        this.j = true;
        long e2 = e();
        this.k = e2;
        this.m = e2;
        this.l = -1L;
        this.n = -1;
        invalidateSelf();
        this.r.onAnimationStart(this);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.j) {
            this.j = false;
            this.k = 0L;
            this.m = 0L;
            this.l = -1L;
            this.n = -1;
            unscheduleSelf(this.u);
            this.r.onAnimationStop(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar != null) {
            aVar.a(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        long j;
        long j2;
        a aVar;
        long j3;
        if (this.f == null || this.g == null) {
            return;
        }
        long e2 = e();
        long max = this.j ? (e2 - this.k) + this.p : Math.max(this.l, 0L);
        int a = this.g.a(max, this.l);
        if (a == -1) {
            a = this.f.e() - 1;
            this.r.onAnimationStop(this);
            this.j = false;
        } else if (a == 0 && this.n != -1 && e2 >= this.m) {
            this.r.onAnimationRepeat(this);
        }
        int i = a;
        boolean a2 = this.f.a(this, canvas, i);
        if (a2) {
            this.r.onAnimationFrame(this, i);
            this.n = i;
        }
        if (!a2) {
            d();
        }
        long e3 = e();
        if (this.j) {
            long a3 = this.g.a(e3 - this.k);
            if (a3 != -1) {
                long j4 = this.o + a3;
                a(j4);
                j2 = j4;
            } else {
                j2 = -1;
            }
            j = a3;
        } else {
            j = -1;
            j2 = -1;
        }
        InterfaceC0123a interfaceC0123a = this.s;
        if (interfaceC0123a != null) {
            interfaceC0123a.a(this, this.g, i, a2, this.j, this.k, max, this.l, e2, e3, j, j2);
            aVar = this;
            j3 = max;
        } else {
            aVar = this;
            j3 = max;
        }
        aVar.l = j3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.t == null) {
            this.t = new d();
        }
        this.t.a(i);
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.t == null) {
            this.t = new d();
        }
        this.t.a(colorFilter);
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar != null) {
            aVar.a(colorFilter);
        }
    }

    public void a(@Nullable com.facebook.fresco.animation.a.a aVar) {
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aVar2;
        if (aVar2 != null) {
            this.g = new com.facebook.fresco.animation.frame.d(aVar2);
            this.f.a(getBounds());
            d dVar = this.t;
            if (dVar != null) {
                dVar.a(this);
            }
        }
        this.g = a(this.f, null, this.h);
        stop();
    }

    @Nullable
    public com.facebook.fresco.animation.a.a b() {
        return this.f;
    }

    public int c() {
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar == null) {
            return 0;
        }
        return aVar.e();
    }

    public void a(@Nullable b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 == null) {
            bVar2 = d;
        }
        this.r = bVar2;
    }

    private void a(long j) {
        long j2 = this.k + j;
        this.m = j2;
        scheduleSelf(this.u, j2);
    }

    private void d() {
        this.q++;
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(c, "Dropped a frame. Count: %s", Integer.valueOf(this.q));
        }
    }

    private long e() {
        return SystemClock.uptimeMillis();
    }

    @Nullable
    private static com.facebook.fresco.animation.frame.c a(@Nullable com.facebook.fresco.animation.a.a aVar, @Nullable Object obj, com.facebook.d.c cVar) {
        com.facebook.fresco.animation.frame.c build;
        com.facebook.fresco.animation.a.a aVar2 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return null;
        }
        if (com.facebook.d.b.d(cVar)) {
            return new com.facebook.fresco.animation.frame.b(aVar2);
        }
        FrameSchedulerFactory frameSchedulerFactory = e;
        return (frameSchedulerFactory == null || (build = frameSchedulerFactory.build(aVar2, obj)) == null) ? new com.facebook.fresco.animation.frame.d(aVar2) : build;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.j) {
            return false;
        }
        long j = i;
        if (this.l == j) {
            return false;
        }
        this.l = j;
        invalidateSelf();
        return true;
    }

    @Override // com.facebook.c.a.a
    public void a() {
        com.facebook.fresco.animation.a.a aVar = this.f;
        if (aVar != null) {
            aVar.d();
        }
    }
}
