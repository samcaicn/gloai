package glide.r_.a.p;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.six.common.pop.TipPop;
import java.util.List;

/* compiled from: WindowPermissionManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f0 {
    public static f0 b;
    public d a;

    /* compiled from: WindowPermissionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            f0.this.f(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* compiled from: WindowPermissionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            f0.this.f(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* compiled from: WindowPermissionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.o_.a.a {
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // glide.o_.a.a
        public void a(List<String> list, boolean z) {
            glide.w_.a.m.a.c("never:" + z);
            glide.w_.a.m.b.f("请先开启悬浮窗权限");
            if (z) {
                glide.o_.a.e.f(this.a, list);
            }
        }

        @Override // glide.o_.a.a
        public void b(List<String> list, boolean z) {
            if (!z || f0.this.a == null) {
                return;
            }
            f0.this.a.a();
        }
    }

    /* compiled from: WindowPermissionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();
    }

    public static f0 c() {
        if (b == null) {
            b = new f0();
        }
        return b;
    }

    public boolean d(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(context);
        }
        return true;
    }

    public void e(d dVar) {
        this.a = dVar;
    }

    public final void f(Context context) {
        glide.o_.a.e h = glide.o_.a.e.h(context);
        h.c("android.permission.SYSTEM_ALERT_WINDOW");
        h.d(new c(context));
    }

    public void g(Context context) {
        if (d(context)) {
            d dVar = this.a;
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        TipPop tipPop = new TipPop(context);
        tipPop.q0("温馨提示");
        tipPop.l0("悬浮提词功能需要开启悬浮窗权限\n步骤如下：");
        tipPop.i0("去开启");
        tipPop.j0("取消");
        tipPop.p0(new a(context));
        tipPop.k0(Build.MANUFACTURER);
        tipPop.a0();
    }

    public void h(Context context) {
        if (d(context)) {
            d dVar = this.a;
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        TipPop tipPop = new TipPop(context);
        tipPop.q0("温馨提示");
        tipPop.l0("屏幕电子笔功能需要开启悬浮窗权限\n步骤如下：");
        tipPop.i0("去开启");
        tipPop.j0("取消");
        tipPop.p0(new b(context));
        tipPop.k0(Build.MANUFACTURER);
        tipPop.a0();
    }
}
