package com.bytedance.android.livesdk.floatwindow;

import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveFloatView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends a {
    private WindowManager a;
    private final WindowManager.LayoutParams b;
    private View c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;

    public e(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.f = true;
        this.g = false;
        this.a = activity2.getWindowManager();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.b = layoutParams;
        layoutParams.format = 1;
        layoutParams.flags = 552;
        layoutParams.windowAnimations = 0;
    }

    public void b(int i, int i2) {
        this.b.width = i;
        this.b.height = i2;
    }

    public void a(View view) {
        this.c = view;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public View e() {
        return this.c;
    }

    public void a(int i, int i2, int i3) {
        this.b.gravity = i;
        this.b.x = i2;
        this.d = i2;
        this.b.y = i3;
        this.e = i3;
    }

    public void h() {
        this.b.flags |= 8192;
    }

    public void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (this.f) {
            this.a = activity2.getWindowManager();
        } else {
            if (!this.g) {
                try {
                    this.a.removeViewImmediate(this.c);
                } catch (Throwable unused) {
                }
                this.b.token = null;
            }
            this.a = activity2.getWindowManager();
            a();
        }
        this.g = false;
    }

    public void i() {
        if (this.g) {
            return;
        }
        this.g = true;
        if (this.f) {
            return;
        }
        try {
            this.a.removeViewImmediate(this.c);
        } catch (Throwable unused) {
        }
        this.b.token = null;
    }

    public void j() {
        if (this.f) {
            this.f = false;
            if (this.g) {
                return;
            }
            a();
        }
    }

    private void a() {
        try {
            this.a.addView(this.c, this.b);
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message != null && message.contains("has already been added to the window manager")) {
                this.a.removeView(this.c);
                this.a.addView(this.c, this.b);
                return;
            }
            throw e;
        }
    }

    public void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.g) {
            return;
        }
        try {
            this.a.removeView(this.c);
        } catch (Throwable unused) {
        }
        this.b.token = null;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public void a(int i, int i2) {
        if (this.f) {
            return;
        }
        this.b.x = i;
        this.d = i;
        this.b.y = i2;
        this.e = i2;
        if (this.g) {
            return;
        }
        try {
            this.a.updateViewLayout(this.c, this.b);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public void c(int i) {
        if (this.f) {
            return;
        }
        this.b.x = i;
        this.d = i;
        if (this.g) {
            return;
        }
        try {
            this.a.updateViewLayout(this.c, this.b);
        } catch (Throwable unused) {
        }
    }

    public void c(int i, int i2) {
        if (this.f) {
            return;
        }
        this.b.width = i;
        this.b.height = i2;
        if (this.g) {
            return;
        }
        try {
            this.a.updateViewLayout(this.c, this.b);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public void d(int i) {
        if (this.f) {
            return;
        }
        this.b.y = i;
        this.e = i;
        if (this.g) {
            return;
        }
        try {
            this.a.updateViewLayout(this.c, this.b);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public int f() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.a
    public int g() {
        return this.e;
    }

    public View l() {
        return this.c;
    }
}
