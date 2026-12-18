package glide.w_.a.b;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.six.common.base.BaseActivity;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: AppManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public static Stack<Activity> a;

    /* compiled from: AppManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final c a = new c();
    }

    public c() {
        a = new Stack<>();
    }

    public static c i() {
        return b.a;
    }

    public static boolean k(Context context) {
        while (true) {
            boolean z = true;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    if (runningAppProcessInfo.importance == 100) {
                        z = false;
                    }
                }
            }
            return z;
        }
    }

    public void a(Activity activity) {
        a.add(activity);
    }

    public boolean b(Class<?> cls) {
        Iterator<Activity> it = a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean c(Class<?> cls) {
        if (a.size() <= 0) {
            return false;
        }
        return a.get(r0.size() - 1).getClass().equals(cls);
    }

    public void d(Activity activity) {
        if (activity != null) {
            a.remove(activity);
        }
    }

    public void e(Class<?> cls) {
        Stack stack = new Stack();
        stack.addAll(a);
        Iterator it = stack.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity.getClass().equals(cls)) {
                a.remove(activity);
                activity.finish();
            }
        }
    }

    public <T> void f(Class<T> cls) {
        Stack stack = new Stack();
        stack.addAll(a);
        Iterator it = stack.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity != null && !activity.getClass().getSimpleName().equals(cls.getSimpleName())) {
                a.remove(activity);
                activity.finish();
            }
        }
    }

    public void g(Class<?> cls) {
        Stack stack = new Stack();
        stack.addAll(a);
        for (int size = stack.size() - 1; size >= 0; size--) {
            Activity activity = (Activity) stack.get(size);
            if (activity.getClass().equals(cls)) {
                a.remove(activity);
                activity.finish();
                return;
            }
        }
    }

    public Activity h(Class<?> cls) {
        Iterator<Activity> it = a.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (next.getClass().equals(cls)) {
                return next;
            }
        }
        return null;
    }

    public Activity j() {
        Stack stack = new Stack();
        stack.addAll(a);
        if (stack.size() <= 0) {
            return null;
        }
        for (int size = stack.size() - 1; size >= 0; size--) {
            Activity activity = (Activity) stack.get(size);
            if (activity == null || !TextUtils.equals(activity.getClass().getSimpleName(), "CameraActivity")) {
                return activity;
            }
        }
        return null;
    }

    public <T> void l() {
        Stack stack = new Stack();
        stack.addAll(a);
        Iterator it = stack.iterator();
        while (it.hasNext()) {
            Object obj = (Activity) it.next();
            if (obj instanceof BaseActivity) {
                ((BaseActivity) obj).u();
            }
        }
    }
}
