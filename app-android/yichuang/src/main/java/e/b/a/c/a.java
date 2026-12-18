package e.b.a.c;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.a.l.j;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: Navigator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    public static int a;
    public static j b;

    /* renamed from: c, reason: collision with root package name */
    public static j f269c;

    /* renamed from: d, reason: collision with root package name */
    public static long f270d;

    /* renamed from: e, reason: collision with root package name */
    public static String f271e;

    /* renamed from: f, reason: collision with root package name */
    public static final HashSet<Integer> f272f;

    static {
        new HashMap();
        f272f = new HashSet<>(8);
    }

    public static j a() {
        j jVar = b;
        j jVar2 = f269c;
        if (jVar2 != null) {
            return jVar2;
        }
        if (jVar != null) {
            return jVar;
        }
        return null;
    }

    public static j b(String str, String str2, long j, String str3) {
        j jVar = new j();
        if (!TextUtils.isEmpty(str2)) {
            jVar.n = str + ":" + str2;
        } else {
            jVar.n = str;
        }
        jVar.g(j);
        jVar.l = -1L;
        if (str3 == null) {
            str3 = BuildConfig.FLAVOR;
        }
        jVar.m = str3;
        glide.d_.a.a.v(jVar);
        return jVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f272f.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        f272f.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        j jVar = b;
        if (jVar != null) {
            f271e = jVar.n;
            long currentTimeMillis = System.currentTimeMillis();
            f270d = currentTimeMillis;
            j jVar2 = b;
            j jVar3 = (j) jVar2.clone();
            jVar3.g(currentTimeMillis);
            long j = currentTimeMillis - jVar2.b;
            if (j <= 0) {
                j = 1000;
            }
            jVar3.l = j;
            glide.d_.a.a.v(jVar3);
            b = null;
            if (activity != null) {
                activity.isChild();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Window window;
        j b2 = b(activity.getClass().getName(), BuildConfig.FLAVOR, System.currentTimeMillis(), f271e);
        b = b2;
        b2.o = !f272f.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (activity.isChild() || (window = activity.getWindow()) == null || window.getDecorView() == null) {
            return;
        }
        window.getDecorView().hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (f271e != null) {
            int i = a - 1;
            a = i;
            if (i <= 0) {
                f271e = null;
                f270d = 0L;
            }
        }
    }
}
