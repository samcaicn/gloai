package razerdp.blur;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import razerdp.util.log.PopupLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BlurImageView extends ImageView {
    public volatile boolean a;
    public r.b.c b;
    public AtomicBoolean c;
    public volatile boolean d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public h f654f;

    /* renamed from: g, reason: collision with root package name */
    public h f655g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f656h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.o(blurImageView.e);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.d = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.d = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ boolean b;

        public f(Bitmap bitmap, boolean z) {
            this.a = bitmap;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.k(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class g implements Runnable {
        public final /* synthetic */ Bitmap a;
        public final /* synthetic */ boolean b;

        public g(Bitmap bitmap, boolean z) {
            this.a = bitmap;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.k(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class h {
        public Runnable a;
        public final long b = System.currentTimeMillis();

        public h(Runnable runnable, long j2) {
            this.a = runnable;
        }

        public void a() {
            Runnable runnable = this.a;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.a = null;
        }

        public void b() {
            Runnable runnable = this.a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        public boolean c() {
            return System.currentTimeMillis() - this.b > 1000;
        }

        public void d() {
            if (c()) {
                PopupLog.b("BlurImageView", "模糊超时");
                a();
            } else {
                Runnable runnable = this.a;
                if (runnable != null) {
                    BlurImageView.this.post(runnable);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class i implements Runnable {
        public int a;
        public int b;
        public Bitmap c;

        public i(View view) {
            this.a = view.getWidth();
            this.b = view.getHeight();
            this.c = r.b.a.f(view, BlurImageView.this.b.d(), BlurImageView.this.b.i());
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!BlurImageView.this.a && BlurImageView.this.b != null) {
                PopupLog.h("BlurImageView", "子线程模糊执行");
                BlurImageView blurImageView = BlurImageView.this;
                blurImageView.n(r.b.a.b(blurImageView.getContext(), this.c, this.a, this.b, BlurImageView.this.b.e()), false);
                return;
            }
            PopupLog.b("BlurImageView", "放弃模糊，可能是已经移除了布局");
        }
    }

    public BlurImageView(Context context) {
        this(context, null);
    }

    public void g(r.b.c cVar) {
        h(cVar, false);
    }

    public final void h(r.b.c cVar, boolean z) {
        if (cVar == null) {
            return;
        }
        this.b = cVar;
        View f2 = cVar.f();
        if (f2 == null) {
            PopupLog.b("BlurImageView", "模糊锚点View为空，放弃模糊操作...");
            i();
            return;
        }
        if (cVar.h() && !z) {
            PopupLog.h("BlurImageView", "子线程blur");
            r(f2);
            return;
        }
        try {
            PopupLog.h("BlurImageView", "主线程blur");
            if (!r.b.a.h()) {
                PopupLog.b("BlurImageView", "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
            }
            n(r.b.a.c(getContext(), f2, cVar.d(), cVar.e(), cVar.i()), z);
        } catch (Exception e2) {
            PopupLog.b("BlurImageView", "模糊异常", e2);
            e2.printStackTrace();
            i();
        }
    }

    public void i() {
        setImageBitmap(null);
        this.a = true;
        if (this.b != null) {
            this.b = null;
        }
        h hVar = this.f654f;
        if (hVar != null) {
            hVar.a();
            this.f654f = null;
        }
        this.c.set(false);
        this.d = false;
        this.e = 0L;
    }

    public void j(long j2) {
        this.d = false;
        PopupLog.h("BlurImageView", "dismiss模糊imageview alpha动画");
        if (j2 > 0) {
            q(j2);
        } else if (j2 == -2) {
            r.b.c cVar = this.b;
            q(cVar == null ? 500L : cVar.c());
        } else {
            setImageAlpha(0);
        }
    }

    public final void k(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            PopupLog.g("bitmap: 【" + bitmap.getWidth() + "," + bitmap.getHeight() + "】");
        }
        setImageAlpha(z ? 255 : 0);
        setImageBitmap(bitmap);
        r.b.c cVar = this.b;
        if (cVar != null && !cVar.i()) {
            View f2 = cVar.f();
            if (f2 == null) {
                return;
            }
            f2.getGlobalVisibleRect(new Rect());
            Matrix imageMatrix = getImageMatrix();
            imageMatrix.setTranslate(r5.left, r5.top);
            setImageMatrix(imageMatrix);
        }
        this.c.compareAndSet(false, true);
        PopupLog.h("BlurImageView", "设置成功：" + this.c.get());
        if (this.f654f != null) {
            PopupLog.h("BlurImageView", "恢复缓存动画");
            this.f654f.d();
        }
        h hVar = this.f655g;
        if (hVar != null) {
            hVar.a();
            this.f655g = null;
        }
    }

    public final void l() {
        setFocusable(false);
        setFocusableInTouchMode(false);
        setScaleType(ImageView.ScaleType.MATRIX);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(null);
        } else {
            setBackgroundDrawable(null);
        }
    }

    public final boolean m() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public final void n(Bitmap bitmap, boolean z) {
        if (m()) {
            k(bitmap, z);
        } else if (!this.f656h) {
            this.f655g = new h(new f(bitmap, z), 0L);
        } else {
            post(new g(bitmap, z));
        }
    }

    public void o(long j2) {
        this.e = j2;
        if (!this.c.get()) {
            if (this.f654f == null) {
                this.f654f = new h(new a(), 0L);
                PopupLog.b("BlurImageView", "缓存模糊动画，等待模糊完成");
                return;
            }
            return;
        }
        h hVar = this.f654f;
        if (hVar != null) {
            hVar.a();
            this.f654f = null;
        }
        if (this.d) {
            return;
        }
        PopupLog.h("BlurImageView", "开始模糊alpha动画");
        this.d = true;
        if (j2 > 0) {
            p(j2);
        } else if (j2 == -2) {
            r.b.c cVar = this.b;
            p(cVar == null ? 500L : cVar.b());
        } else {
            setImageAlpha(255);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f656h = true;
        h hVar = this.f655g;
        if (hVar != null) {
            hVar.b();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = true;
    }

    public final void p(long j2) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(j2);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new b());
        ofInt.addUpdateListener(new c());
        ofInt.start();
    }

    public final void q(long j2) {
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        ofInt.setDuration(j2);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new d());
        ofInt.addUpdateListener(new e());
        ofInt.start();
    }

    public final void r(View view) {
        r.b.d.a.a(new i(view));
    }

    public void s() {
        r.b.c cVar = this.b;
        if (cVar != null) {
            h(cVar, true);
        }
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = false;
        this.c = new AtomicBoolean(false);
        this.d = false;
        this.f656h = false;
        l();
    }
}
