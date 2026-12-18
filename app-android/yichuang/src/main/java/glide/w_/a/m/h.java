package glide.w_.a.m;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;

/* compiled from: ScreenAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class h {
    public static b a;

    /* compiled from: ScreenAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements ComponentCallbacks {
        public final /* synthetic */ Application a;

        public a(Application application) {
            this.a = application;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            if (configuration == null || configuration.fontScale <= 0.0f) {
                return;
            }
            h.a.h(this.a.getResources().getDisplayMetrics().scaledDensity);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    /* compiled from: ScreenAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public int a;
        public int b;
        public float c;
        public float d;
        public float e;

        public float a() {
            return this.c;
        }

        public float b() {
            return this.d;
        }

        public float c() {
            return this.e;
        }

        public int d() {
            return this.b;
        }

        public int e() {
            return this.a;
        }

        public void f(float f2) {
            this.c = f2;
        }

        public void g(float f2) {
            this.d = f2;
        }

        public void h(float f2) {
            this.e = f2;
        }

        public void i(float f2) {
        }

        public void j(int i) {
            this.b = i;
        }

        public void k(int i) {
            this.a = i;
        }
    }

    public static void b(@NonNull Context context, float f2, int i, int i2) {
        if (f2 == 0.0f) {
            throw new UnsupportedOperationException("The designSize cannot be equal to 0");
        }
        if (i2 == 0) {
            c(context, f2, i);
        } else if (i2 == 1) {
            d(context, f2, i);
        }
    }

    public static void c(@NonNull Context context, float f2, int i) {
        float e = ((i == 0 ? a.e() : i == 1 ? a.d() : a.e()) * 1.0f) / f2;
        int i2 = (int) (160.0f * e);
        float c = (a.c() / a.a()) * e;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        glide.t_.a.f.b("targetDensity:" + e);
        glide.t_.a.f.b("targetDensityDpi:" + i2);
        glide.t_.a.f.b("targetScaledDensity:" + c);
        displayMetrics.density = e;
        displayMetrics.densityDpi = i2;
        displayMetrics.scaledDensity = c;
    }

    public static void d(@NonNull Context context, float f2, int i) {
        context.getResources().getDisplayMetrics().xdpi = ((i == 0 ? a.e() : i == 1 ? a.d() : a.e()) * 72.0f) / f2;
    }

    public static void e(@NonNull Application application) {
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        if (a == null) {
            b bVar = new b();
            a = bVar;
            bVar.k(displayMetrics.widthPixels);
            a.j(displayMetrics.heightPixels);
            a.f(displayMetrics.density);
            a.g(displayMetrics.densityDpi);
            a.h(displayMetrics.scaledDensity);
            a.i(displayMetrics.xdpi);
            glide.t_.a.f.b("sMatchInfo_targetDensity:" + a.a());
            glide.t_.a.f.b("sMatchInfo_widthPixels:" + a.e());
            glide.t_.a.f.b("sMatchInfo_heightPixels:" + a.d());
            glide.t_.a.f.b("sMatchInfo_targetDensityDpi:" + a.b());
            glide.t_.a.f.b("sMatchInfo_targetScaledDensity:" + a.c());
        }
        if (Build.VERSION.SDK_INT >= 14) {
            application.registerComponentCallbacks(new a(application));
        }
    }
}
