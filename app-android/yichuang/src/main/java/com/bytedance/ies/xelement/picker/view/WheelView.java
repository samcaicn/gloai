package com.bytedance.ies.xelement.picker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WheelView extends View {
    private static final String[] a = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    private boolean A;
    private float B;
    private float C;
    private float D;
    private float E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private float N;
    private long O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private float T;
    private boolean U;
    private LocalizeAdapter V;
    private b b;
    private Context c;
    private Handler d;
    private GestureDetector e;
    private com.bytedance.ies.xelement.picker.e.f f;
    private boolean g;
    private boolean h;
    private ScheduledExecutorService i;
    private ScheduledFuture<?> j;
    private Paint k;
    private Paint l;
    private Paint m;
    private com.bytedance.ies.xelement.picker.a.d n;
    private String o;
    private int p;
    private int q;
    private int r;
    private int s;
    private float t;
    private Typeface u;
    private int v;
    private int w;
    private int x;
    private int y;
    private float z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        CLICK,
        FLING,
        DAGGLE;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        FILL,
        WRAP,
        CIRCLE;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public WheelView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WheelView(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.picker.view.WheelView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void d() {
        float f = this.z;
        if (f < 1.0f) {
            this.z = 1.0f;
        } else if (f > 4.0f) {
            this.z = 4.0f;
        }
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new com.bytedance.ies.xelement.picker.f.b(this);
        GestureDetector gestureDetector = new GestureDetector(context2, new com.bytedance.ies.xelement.picker.e.d(this));
        this.e = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.A = true;
        this.E = 0.0f;
        this.F = -1;
        e();
    }

    private void e() {
        Paint paint = new Paint();
        this.k = paint;
        paint.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTypeface(this.u);
        this.k.setTextSize(this.p);
        Paint paint2 = new Paint();
        this.l = paint2;
        paint2.setColor(this.w);
        this.l.setAntiAlias(true);
        this.l.setTextScaleX(1.1f);
        this.l.setTypeface(this.u);
        this.l.setTextSize(this.p);
        Paint paint3 = new Paint();
        this.m = paint3;
        paint3.setColor(this.x);
        this.m.setAntiAlias(true);
        setLayerType(1, null);
    }

    private void f() {
        if (this.n == null) {
            return;
        }
        g();
        int i = (int) (this.t * (this.I - 1));
        this.J = (int) ((i * 2) / 3.141592653589793d);
        this.L = (int) (i / 3.141592653589793d);
        this.K = View.MeasureSpec.getSize(this.P);
        int i2 = this.J;
        float f = this.t;
        this.B = (i2 - f) / 2.0f;
        float f2 = (i2 + f) / 2.0f;
        this.C = f2;
        this.D = (f2 - ((f - this.r) / 2.0f)) - this.T;
        if (this.F == -1) {
            if (this.A) {
                this.F = (this.n.a() + 1) / 2;
            } else {
                this.F = 0;
            }
        }
        this.H = this.F;
    }

    private void g() {
        String str;
        Rect rect = new Rect();
        for (int i = 0; i < this.n.a(); i++) {
            String a2 = a(this.n.b(i));
            this.l.getTextBounds(a2, 0, a2.length(), rect);
            int width = rect.width();
            if (width > this.q) {
                this.q = width;
            }
        }
        LocalizeAdapter localizeAdapter = this.V;
        String str2 = "Week";
        if (localizeAdapter != null && (str = (String) ZeusTransformUtils.preCheckCast(localizeAdapter.a().get("wheel_text_bound_text"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !str.isEmpty()) {
            str2 = str;
        }
        this.l.getTextBounds(str2, 0, 2, rect);
        int height = rect.height() + 2;
        this.r = height;
        this.t = this.z * height;
    }

    public void a(a aVar) {
        a();
        if (aVar == a.FLING || aVar == a.DAGGLE) {
            float f = this.E;
            float f2 = this.t;
            int i = (int) (((f % f2) + f2) % f2);
            this.M = i;
            if (i > f2 / 2.0f) {
                this.M = (int) (f2 - i);
            } else {
                this.M = -i;
            }
        }
        this.j = this.i.scheduleWithFixedDelay(new com.bytedance.ies.xelement.picker.f.c(this, this.M), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public final void a(float f) {
        a();
        this.j = this.i.scheduleWithFixedDelay(new com.bytedance.ies.xelement.picker.f.a(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.j;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.j.cancel(true);
        this.j = null;
    }

    public final void setCyclic(boolean z) {
        this.A = z;
    }

    public final void setTypeface(Typeface typeface) {
        this.u = typeface;
        this.k.setTypeface(typeface);
        this.l.setTypeface(this.u);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (ZeusTransformUtils.getResources(this.c, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density * f);
            this.p = i;
            this.k.setTextSize(i);
            this.l.setTextSize(this.p);
        }
    }

    public final void setCurrentIndex(int i) {
        this.G = i;
        this.F = i;
        this.E = 0.0f;
        invalidate();
    }

    public final void setOnItemSelectedListener(com.bytedance.ies.xelement.picker.e.f fVar) {
        this.f = (com.bytedance.ies.xelement.picker.e.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.ies.xelement.picker.e.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void setAdapter(com.bytedance.ies.xelement.picker.a.d dVar) {
        this.n = (com.bytedance.ies.xelement.picker.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.xelement.picker.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f();
        invalidate();
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.I = i + 2;
    }

    public void setAlphaGradient(boolean z) {
        this.U = z;
    }

    public final com.bytedance.ies.xelement.picker.a.d getAdapter() {
        return this.n;
    }

    public final int getCurrentItem() {
        int i;
        com.bytedance.ies.xelement.picker.a.d dVar = this.n;
        if (dVar == null) {
            return 0;
        }
        if (this.A && ((i = this.G) < 0 || i >= dVar.a())) {
            return Math.max(0, Math.min(Math.abs(Math.abs(this.G) - this.n.a()), this.n.a() - 1));
        }
        return Math.max(0, Math.min(this.G, this.n.a() - 1));
    }

    public final void b() {
        if (this.f != null) {
            postDelayed(new Runnable() { // from class: com.bytedance.ies.xelement.picker.view.WheelView.1
                @Override // java.lang.Runnable
                public void run() {
                    WheelView.this.f.a(WheelView.this.getCurrentItem());
                }
            }, 200L);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        String a2;
        int i;
        if (this.n == null) {
            return;
        }
        int min = Math.min(Math.max(0, this.F), this.n.a() - 1);
        this.F = min;
        try {
            this.H = min + (((int) (this.E / this.t)) % this.n.a());
        } catch (ArithmeticException unused) {
            LLog.e("WheelView", "Error！adapter.getItemsCount() == 0，adapter data doesn't match");
        }
        if (!this.A) {
            if (this.H < 0) {
                this.H = 0;
            }
            if (this.H > this.n.a() - 1) {
                this.H = this.n.a() - 1;
            }
        } else {
            if (this.H < 0) {
                this.H = this.n.a() + this.H;
            }
            if (this.H > this.n.a() - 1) {
                this.H -= this.n.a();
            }
        }
        float f3 = this.E % this.t;
        if (this.b == b.WRAP) {
            if (TextUtils.isEmpty(this.o)) {
                i = (this.K - this.q) / 2;
            } else {
                i = (this.K - this.q) / 4;
            }
            float f4 = i - 12;
            float f5 = f4 <= 0.0f ? 10.0f : f4;
            float f6 = this.K - f5;
            float f7 = this.B;
            float f8 = f5;
            canvas.drawLine(f8, f7, f6, f7, this.m);
            float f9 = this.C;
            canvas.drawLine(f8, f9, f6, f9, this.m);
        } else if (this.b == b.CIRCLE) {
            this.m.setStyle(Paint.Style.STROKE);
            this.m.setStrokeWidth(this.y);
            if (TextUtils.isEmpty(this.o)) {
                f = (this.K - this.q) / 2.0f;
            } else {
                f = (this.K - this.q) / 4.0f;
            }
            float f10 = f - 12.0f;
            float f11 = f10 > 0.0f ? f10 : 10.0f;
            canvas.drawCircle(this.K / 2.0f, this.J / 2.0f, Math.max((this.K - f11) - f11, this.t) / 1.8f, this.m);
        } else {
            float f12 = this.B;
            canvas.drawLine(0.0f, f12, this.K, f12, this.m);
            float f13 = this.C;
            canvas.drawLine(0.0f, f13, this.K, f13, this.m);
        }
        if (!TextUtils.isEmpty(this.o) && this.h) {
            canvas.drawText(this.o, (this.K - a(this.l, this.o)) - this.T, this.D, this.l);
        }
        int i2 = 0;
        while (true) {
            int i3 = this.I;
            if (i2 >= i3) {
                return;
            }
            int i4 = this.H - ((i3 / 2) - i2);
            Object obj = "";
            if (this.A) {
                obj = this.n.b(a(i4));
            } else if (i4 >= 0 && i4 <= this.n.a() - 1) {
                obj = this.n.b(i4);
            }
            canvas.save();
            double d = ((this.t * i2) - f3) / this.L;
            float f14 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
            if (f14 > 90.0f || f14 < -90.0f) {
                f2 = f3;
                canvas.restore();
            } else {
                if (!this.h && !TextUtils.isEmpty(this.o) && !TextUtils.isEmpty(a(obj))) {
                    a2 = a(obj) + this.o;
                } else {
                    a2 = a(obj);
                }
                float pow = (float) Math.pow(Math.abs(f14) / 90.0f, 2.2d);
                a(a2);
                b(a2);
                c(a2);
                f2 = f3;
                float cos = (float) ((this.L - (Math.cos(d) * this.L)) - ((Math.sin(d) * this.r) / 2.0d));
                canvas.translate(0.0f, cos);
                float f15 = this.B;
                if (cos <= f15 && this.r + cos >= f15) {
                    canvas.save();
                    canvas.clipRect(0.0f, 0.0f, this.K, this.B - cos);
                    canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                    a(pow, f14);
                    canvas.drawText(a2, this.S, this.r, this.k);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0.0f, this.B - cos, this.K, (int) this.t);
                    canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                    canvas.drawText(a2, this.R, this.r - this.T, this.l);
                    canvas.restore();
                } else {
                    float f16 = this.C;
                    if (cos <= f16 && this.r + cos >= f16) {
                        canvas.save();
                        canvas.clipRect(0.0f, 0.0f, this.K, this.C - cos);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                        canvas.drawText(a2, this.R, this.r - this.T, this.l);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0.0f, this.C - cos, this.K, (int) this.t);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        a(pow, f14);
                        canvas.drawText(a2, this.S, this.r, this.k);
                        canvas.restore();
                    } else {
                        if (cos >= f15) {
                            int i5 = this.r;
                            if (i5 + cos <= f16) {
                                canvas.drawText(a2, this.R, i5 - this.T, this.l);
                                this.G = this.H - ((this.I / 2) - i2);
                            }
                        }
                        canvas.save();
                        canvas.clipRect(0, 0, this.K, (int) this.t);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        a(pow, f14);
                        canvas.drawText(a2, this.S + (this.s * pow), this.r, this.k);
                        canvas.restore();
                        canvas.restore();
                        this.l.setTextSize(this.p);
                    }
                }
                canvas.restore();
                this.l.setTextSize(this.p);
            }
            i2++;
            f3 = f2;
        }
    }

    private void a(float f, float f2) {
        int i = this.s;
        this.k.setTextSkewX((i > 0 ? 1 : i < 0 ? -1 : 0) * (f2 <= 0.0f ? 1 : -1) * 0.5f * f);
        this.k.setAlpha(this.U ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 255);
    }

    private void a(String str) {
        Rect rect = new Rect();
        this.l.getTextBounds(str, 0, str.length(), rect);
        int i = this.p;
        for (int width = rect.width(); width > this.K; width = rect.width()) {
            i--;
            this.l.setTextSize(i);
            this.l.getTextBounds(str, 0, str.length(), rect);
        }
        this.k.setTextSize(i);
    }

    private int a(int i) {
        if (i < 0) {
            return a(i + this.n.a());
        }
        return i > this.n.a() + (-1) ? a(i - this.n.a()) : i;
    }

    private String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.ies.xelement.picker.d.a.class)) {
            return ((com.bytedance.ies.xelement.picker.d.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.xelement.picker.d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return b(((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }
        return obj.toString();
    }

    private String b(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : a[i];
    }

    private void b(String str) {
        String str2;
        Rect rect = new Rect();
        this.l.getTextBounds(str, 0, str.length(), rect);
        int i = this.Q;
        if (i == 3) {
            this.R = 0;
            return;
        }
        if (i == 5) {
            this.R = (this.K - rect.width()) - ((int) this.T);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.g || (str2 = this.o) == null || str2.equals("") || !this.h) {
            this.R = (int) ((this.K - rect.width()) * 0.5d);
        } else {
            this.R = (int) ((this.K - rect.width()) * 0.25d);
        }
    }

    private void c(String str) {
        String str2;
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.Q;
        if (i == 3) {
            this.S = 0;
            return;
        }
        if (i == 5) {
            this.S = (this.K - rect.width()) - ((int) this.T);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.g || (str2 = this.o) == null || str2.equals("") || !this.h) {
            this.S = (int) ((this.K - rect.width()) * 0.5d);
        } else {
            this.S = (int) ((this.K - rect.width()) * 0.25d);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.P = i;
        f();
        setMeasuredDimension(this.K, this.J);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = this.e.onTouchEvent(motionEvent);
        float f = (-this.F) * this.t;
        float a2 = ((this.n.a() - 1) - this.F) * this.t;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.O = System.currentTimeMillis();
            a();
            this.N = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.N - motionEvent.getRawY();
            this.N = motionEvent.getRawY();
            float f2 = this.E + rawY;
            this.E = f2;
            if (!this.A) {
                float f3 = this.t;
                if ((f2 - (f3 * 0.25f) < f && rawY < 0.0f) || ((f3 * 0.25f) + f2 > a2 && rawY > 0.0f)) {
                    this.E = f2 - rawY;
                    z = true;
                }
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i = this.L;
            double acos = Math.acos((i - y) / i) * this.L;
            float f4 = this.t;
            this.M = (int) (((((int) ((acos + (f4 / 2.0f)) / f4)) - (this.I / 2)) * f4) - (((this.E % f4) + f4) % f4));
            if (System.currentTimeMillis() - this.O > 120) {
                a(a.DAGGLE);
            } else {
                a(a.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public int getItemsCount() {
        com.bytedance.ies.xelement.picker.a.d dVar = this.n;
        if (dVar != null) {
            return dVar.a();
        }
        return 0;
    }

    public void setLabel(String str) {
        this.o = str;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public void setGravity(int i) {
        this.Q = i;
    }

    public int a(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += (int) Math.ceil(r2[i2]);
        }
        return i;
    }

    public void setIsOptions(boolean z) {
        this.g = z;
    }

    public void setTextColorOut(int i) {
        this.v = i;
        this.k.setColor(i);
    }

    public void setTextColorCenter(int i) {
        this.w = i;
        this.l.setColor(i);
    }

    public void setTextXOffset(int i) {
        this.s = i;
        if (i != 0) {
            this.l.setTextScaleX(1.0f);
        }
    }

    public void setDividerWidth(int i) {
        this.y = i;
        this.m.setStrokeWidth(i);
    }

    public void setDividerColor(int i) {
        this.x = i;
        this.m.setColor(i);
    }

    public void setDividerType(b bVar) {
        this.b = bVar;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.z = f;
            d();
        }
    }

    public boolean c() {
        return this.A;
    }

    public float getTotalScrollY() {
        return this.E;
    }

    public void setTotalScrollY(float f) {
        this.E = f;
    }

    public float getItemHeight() {
        return this.t;
    }

    public int getInitPosition() {
        return this.F;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.d;
    }

    public void setLocalizeAdapter(LocalizeAdapter localizeAdapter) {
        this.V = (LocalizeAdapter) ZeusTransformUtils.wrapperContextForParams(localizeAdapter, LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
