package com.six.common.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.six.common.base.BaseActivity;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import glide.t_.a.f;
import glide.w_.a.b.c;
import java.util.List;
import glide.t.a.h;
import glide.w.a.m.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CommonApp extends Application {

    /* renamed from: c, reason: collision with root package name */
    public static Context f64477c;

    /* renamed from: d, reason: collision with root package name */
    public static IWXAPI f64478d;

    /* renamed from: a, reason: collision with root package name */
    public int f64479a;

    /* renamed from: b, reason: collision with root package name */
    public String f64480b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            CommonApp.this.h(activity);
            glide.w_.a.m.a.c("onActivityDestroyed");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (CommonApp.this.f64479a == 0) {
                glide.b("后台切换到前台");
                BaseActivity baseActivity = (BaseActivity) c.i().j();
                if (baseActivity != null) {
                    baseActivity.x();
                }
                CommonApp.this.j();
            }
            CommonApp.b(CommonApp.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            CommonApp.c(CommonApp.this);
            if (CommonApp.this.f64479a == 0) {
                glide.b("已进入后台运行");
                BaseActivity baseActivity = (BaseActivity) c.i().j();
                if (baseActivity != null) {
                    baseActivity.w();
                }
                CommonApp.this.i();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.t_.a.a {
        public b(CommonApp commonApp, glide.t_.a.b bVar) {
            super(bVar);
        }

        @Override // glide.t_.a.c
        public boolean b(int i2, @Nullable String str) {
            return false;
        }
    }

    public static /* synthetic */ int b(CommonApp commonApp) {
        int i2 = commonApp.f64479a;
        commonApp.f64479a = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int c(CommonApp commonApp) {
        int i2 = commonApp.f64479a;
        commonApp.f64479a = i2 - 1;
        return i2;
    }

    public static Context e() {
        return f64477c;
    }

    public static IWXAPI g() {
        return f64478d;
    }

    public void d() {
        if (TextUtils.isEmpty(this.f64480b) || !this.f64480b.equals(getPackageName())) {
            return;
        }
        h.e(this);
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this, glide.w_.a.b.a.f81389k, false);
        f64478d = createWXAPI;
        createWXAPI.registerApp(glide.w_.a.b.a.f81389k);
        h.b k2 = glide.t_.a.h.k();
        k2.c(false);
        k2.b(1);
        k2.d("Logger");
        glide.a(new b(this, k2.a()));
    }

    public String f(Context context, int i2) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == i2) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    public void h(Activity activity) {
    }

    public void i() {
    }

    public void j() {
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f64477c = this;
        glide.w_.a.m.c.D(this);
        glide.w_.a.m.b.c(this);
        String f2 = f(this, Process.myPid());
        this.f64480b = f2;
        if (!TextUtils.isEmpty(f2) && this.f64480b.equals(getPackageName())) {
            registerActivityLifecycleCallbacks(new a());
        }
        if (glide.w_.a.b.b.l()) {
            d();
        } else {
            glide.w_.a.l.a.c(this);
        }
    }
}
