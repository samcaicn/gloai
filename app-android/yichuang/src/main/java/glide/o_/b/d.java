package glide.o_.b;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import glide.o_.b.d;

/* compiled from: XToast.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d<X extends d<?>> {

    /* renamed from: j, reason: collision with root package name */
    public static final Handler f79714j = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public Context f79715a;

    /* renamed from: b, reason: collision with root package name */
    public View f79716b;

    /* renamed from: c, reason: collision with root package name */
    public WindowManager f79717c;

    /* renamed from: d, reason: collision with root package name */
    public WindowManager.LayoutParams f79718d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f79719e;

    /* renamed from: f, reason: collision with root package name */
    public int f79720f;

    /* renamed from: g, reason: collision with root package name */
    public glide.o_.b.b f79721g;

    /* renamed from: h, reason: collision with root package name */
    public glide.o_.b.e.a f79722h;

    /* renamed from: i, reason: collision with root package name */
    public b f79723i;

    /* compiled from: XToast.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a<V extends View> {
        void a(d<?> dVar, V v);
    }

    /* compiled from: XToast.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(d<?> dVar);

        void b(d<?> dVar);
    }

    public d(Application application) {
        this((Context) application);
        if (Build.VERSION.SDK_INT >= 26) {
            v(2038);
        } else {
            v(2003);
        }
    }

    public d(Context context) {
        this.f79715a = context;
        this.f79717c = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f79718d = layoutParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 16973828;
        layoutParams.packageName = context.getPackageName();
        this.f79718d.flags = 168;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X a() {
        glide.o_.b.b bVar;
        if (!this.f79719e) {
            return this;
        }
        try {
            try {
                bVar = this.f79721g;
            } finally {
                this.f79719e = false;
            }
        } catch (IllegalArgumentException | IllegalStateException | NullPointerException e2) {
            e2.printStackTrace();
        }
        if (bVar != null) {
            bVar.b();
            throw null;
        }
        this.f79717c.removeViewImmediate(this.f79716b);
        b bVar2 = this.f79723i;
        if (bVar2 != null) {
            bVar2.b(this);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X b(int i2) {
        WindowManager.LayoutParams layoutParams = this.f79718d;
        layoutParams.flags = (~i2) & layoutParams.flags;
        z();
        return this;
    }

    public View c() {
        return this.f79716b;
    }

    public WindowManager d() {
        return this.f79717c;
    }

    public WindowManager.LayoutParams e() {
        return this.f79718d;
    }

    public boolean f(int i2) {
        return (i2 & this.f79718d.flags) != 0;
    }

    public boolean g() {
        return this.f79719e;
    }

    public boolean h(Runnable runnable, long j2) {
        return f79714j.postAtTime(runnable, this, j2);
    }

    public boolean i(Runnable runnable, long j2) {
        if (j2 < 0) {
            j2 = 0;
        }
        return h(runnable, SystemClock.uptimeMillis() + j2);
    }

    public void j() {
        this.f79715a = null;
        this.f79716b = null;
        this.f79717c = null;
        this.f79718d = null;
        this.f79722h = null;
        this.f79723i = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X k(int i2) {
        this.f79718d.windowAnimations = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X l(glide.o_.b.e.a aVar) {
        if (f(16)) {
            b(16);
        }
        if (f(512)) {
            b(512);
        }
        this.f79722h = aVar;
        if (g()) {
            z();
            this.f79722h.e(this);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X m(int i2) {
        this.f79718d.gravity = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X n(int i2) {
        this.f79718d.height = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final X o(View view, a<? extends View> aVar) {
        if (f(16)) {
            b(16);
        }
        view.setClickable(true);
        view.setOnClickListener(new c(this, aVar));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X p(a<? extends View> aVar) {
        o(this.f79716b, aVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X q(int i2) {
        this.f79718d.softInputMode = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X r(int i2) {
        s(LayoutInflater.from(this.f79715a).inflate(i2, (ViewGroup) new FrameLayout(this.f79715a), false));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X s(View view) {
        int i2;
        this.f79716b = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            WindowManager.LayoutParams layoutParams2 = this.f79718d;
            if (layoutParams2.width == -2 && layoutParams2.height == -2) {
                t(layoutParams.width);
                n(layoutParams.height);
            }
        }
        if (this.f79718d.gravity == 0) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int i3 = ((FrameLayout.LayoutParams) layoutParams).gravity;
                if (i3 != -1) {
                    m(i3);
                }
            } else if ((layoutParams instanceof LinearLayout.LayoutParams) && (i2 = ((LinearLayout.LayoutParams) layoutParams).gravity) != -1) {
                m(i2);
            }
            if (this.f79718d.gravity == 0) {
                m(17);
            }
        }
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X t(int i2) {
        this.f79718d.width = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X u(WindowManager.LayoutParams layoutParams) {
        this.f79718d = layoutParams;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X v(int i2) {
        this.f79718d.type = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X w(int i2) {
        this.f79718d.x = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X x(int i2) {
        this.f79718d.y = i2;
        z();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X y() {
        glide.o_.b.b bVar;
        if (this.f79716b == null || this.f79718d == null) {
            throw new IllegalArgumentException("WindowParams and view cannot be empty");
        }
        if (this.f79719e) {
            z();
            return this;
        }
        Context context = this.f79715a;
        if ((context instanceof Activity) && (((Activity) context).isFinishing() || (Build.VERSION.SDK_INT >= 17 && ((Activity) this.f79715a).isDestroyed()))) {
            return this;
        }
        try {
            if (this.f79716b.getParent() != null) {
                this.f79717c.removeViewImmediate(this.f79716b);
            }
            this.f79717c.addView(this.f79716b, this.f79718d);
            this.f79719e = true;
            if (this.f79720f != 0) {
                i(new glide.o_.b.a(this), this.f79720f);
            }
            glide.o_.b.e.a aVar = this.f79722h;
            if (aVar != null) {
                aVar.e(this);
            }
            bVar = this.f79721g;
        } catch (WindowManager.BadTokenException | IllegalArgumentException | IllegalStateException | NullPointerException e2) {
            e2.printStackTrace();
        }
        if (bVar != null) {
            bVar.a();
            throw null;
        }
        b bVar2 = this.f79723i;
        if (bVar2 != null) {
            bVar2.a(this);
        }
        return this;
    }

    public void z() {
        if (g()) {
            this.f79717c.updateViewLayout(this.f79716b, this.f79718d);
        }
    }
}
