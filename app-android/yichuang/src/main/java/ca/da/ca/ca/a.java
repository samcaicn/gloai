package ca.da.ca.ca;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import ca.da.ca.ia.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: Navigator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public static int f312a;

    /* renamed from: b, reason: collision with root package name */
    public static j f313b;

    /* renamed from: c, reason: collision with root package name */
    public static j f314c;
    public static long d;
    public static String e;
    public static final HashSet<Integer> f;

    static {
        new HashMap();
        f = new HashSet<>(8);
    }

    public static j a() {
        j jVar = f313b;
        j jVar2 = f314c;
        if (jVar2 != null) {
            return jVar2;
        }
        if (jVar != null) {
            return jVar;
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        glide.add(Integer.valueOf(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        glide.remove(Integer.valueOf(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        j a2 = a(activity2.getClass().getName(), "", System.currentTimeMillis(), e);
        f313b = a2;
        a2.o = !glide.remove(Integer.valueOf(activity2.hashCode())) ? 1 : 0;
        if (activity2.isChild() || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || window.getDecorView() == null) {
            return;
        }
        window.getDecorView().hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        f312a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (e != null) {
            int i = f312a - 1;
            f312a = i;
            if (i <= 0) {
                e = null;
                d = 0L;
            }
        }
    }

    public void a(String str, int i) {
        j a2 = a(str, "", System.currentTimeMillis(), e);
        f313b = a2;
        a2.o = !glide.remove(Integer.valueOf(i)) ? 1 : 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        j jVar = f313b;
        if (jVar != null) {
            e = jVar.n;
            long currentTimeMillis = System.currentTimeMillis();
            d = currentTimeMillis;
            j jVar2 = f313b;
            j jVar3 = (j) ZeusTransformUtils.preCheckCast(jVar2.m7clone(), j.class, "com.byted.broadcast.lite");
            jVar3.a(currentTimeMillis);
            long j = currentTimeMillis - jVar2.f359b;
            if (j <= 0) {
                j = 1000;
            }
            jVar3.l = j;
            com.apm.applog.a.a(jVar3);
            f313b = null;
            if (activity2 != null) {
                activity2.isChild();
            }
        }
    }

    public static j a(String str, String str2, long j, String str3) {
        j jVar = new j();
        if (!TextUtils.isEmpty(str2)) {
            jVar.n = str + ":" + str2;
        } else {
            jVar.n = str;
        }
        jVar.a(j);
        jVar.l = -1L;
        if (str3 == null) {
            str3 = "";
        }
        jVar.m = str3;
        com.apm.applog.a.a(jVar);
        return jVar;
    }
}
