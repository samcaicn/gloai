package glide.r_.a.p;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;

/* compiled from: FloatWindowPermissionUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class s {

    /* compiled from: FloatWindowPermissionUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ BaseActivity a;
        public final /* synthetic */ glide.o_.a.a b;

        public a(BaseActivity baseActivity, glide.o_.a.a aVar) {
            this.a = baseActivity;
            this.b = aVar;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            if (s.g(this.a)) {
                s.s(this.a, this.b);
                return;
            }
            try {
                s.e(this.a);
            } catch (Exception unused) {
                s.s(this.a, this.b);
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void a(Context context) {
        glide.r_.a.p.h0.f.a(context);
    }

    public static void e(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                h(context);
                return;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return;
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (glide.r_.a.p.h0.g.d()) {
            o(context);
            return;
        }
        if (glide.r_.a.p.h0.g.c()) {
            m(context);
            return;
        }
        if (glide.r_.a.p.h0.g.b()) {
            k(context);
        } else if (glide.r_.a.p.h0.g.a()) {
            a(context);
        } else if (glide.r_.a.p.h0.g.e()) {
            p(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(BaseActivity baseActivity, glide.o_.a.a aVar) {
        if (i(baseActivity)) {
            s(baseActivity, aVar);
            return;
        }
        TipPop tipPop = new TipPop(baseActivity);
        tipPop.q0("温馨提示");
        tipPop.l0("遥控器功能需要开启悬浮窗权限\n步骤如下：");
        tipPop.i0("去开启");
        tipPop.j0("取消");
        tipPop.p0(new a(baseActivity, aVar));
        tipPop.k0(Build.MANUFACTURER);
        tipPop.a0();
    }

    public static boolean g(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return true;
        }
        if (glide.r_.a.p.h0.g.d()) {
            return n(context);
        }
        if (glide.r_.a.p.h0.g.c()) {
            return l(context);
        }
        if (glide.r_.a.p.h0.g.b()) {
            return j(context);
        }
        if (glide.r_.a.p.h0.g.a()) {
            return r(context);
        }
        if (glide.r_.a.p.h0.g.e()) {
            return q(context);
        }
        return true;
    }

    public static void h(Context context) {
        Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get(null).toString());
        intent.setFlags(268435456);
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean i(BaseActivity baseActivity) {
        return Build.VERSION.SDK_INT >= 23 ? Settings.canDrawOverlays(baseActivity) : g(baseActivity);
    }

    public static boolean j(Context context) {
        return glide.r_.a.p.h0.b.b(context);
    }

    public static void k(Context context) {
        glide.r_.a.p.h0.b.a(context);
    }

    public static boolean l(Context context) {
        return glide.r_.a.p.h0.c.b(context);
    }

    public static void m(Context context) {
        glide.r_.a.p.h0.c.a(context);
    }

    public static boolean n(Context context) {
        return glide.r_.a.p.h0.d.b(context);
    }

    public static void o(Context context) {
        glide.r_.a.p.h0.d.a(context);
    }

    public static void p(Context context) {
        glide.r_.a.p.h0.e.a(context);
    }

    public static boolean q(Context context) {
        return glide.r_.a.p.h0.e.b(context);
    }

    public static boolean r(Context context) {
        return glide.r_.a.p.h0.f.b(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(BaseActivity baseActivity, glide.o_.a.a aVar) {
        glide.o_.a.e g = glide.o_.a.e.g(baseActivity);
        g.c("android.permission.SYSTEM_ALERT_WINDOW");
        g.d(aVar);
    }
}
