package glide.o_.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.hjq.permissions.PermissionFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: XXPermissions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e {
    public static Boolean c;
    public Activity a;
    public List<String> b;

    public e(Activity activity) {
        this.a = activity;
    }

    public static boolean a(Context context, List<String> list) {
        return d.x(context, list);
    }

    public static boolean b(Context context, String... strArr) {
        return (strArr == null || strArr.length == 0) ? a(context, d.h(context)) : a(context, d.a(strArr));
    }

    public static void e(Activity activity, List<String> list) {
        activity.startActivityForResult(c.e(activity, list), 1024);
    }

    public static void f(Context context, List<String> list) {
        Activity e = d.e(context);
        if (e != null) {
            e(e, list);
            return;
        }
        Intent e2 = c.e(context, list);
        e2.addFlags(268435456);
        context.startActivity(e2);
    }

    public static e g(Activity activity) {
        return new e(activity);
    }

    public static e h(Context context) {
        return g(d.e(context));
    }

    public e c(String... strArr) {
        List<String> list = this.b;
        if (list == null) {
            this.b = d.a(strArr);
        } else {
            list.addAll(d.a(strArr));
        }
        return this;
    }

    public void d(a aVar) {
        Activity activity = this.a;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !this.a.isDestroyed()) {
            List<String> list = this.b;
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("The requested permission cannot be empty");
            }
            if (c == null) {
                c = Boolean.valueOf(d.v(this.a));
            }
            d.B(this.b);
            if (c.booleanValue()) {
                d.c(this.a, this.b);
                d.b(this.a, this.b);
            }
            if (!d.x(this.a, this.b)) {
                PermissionFragment.b(this.a, new ArrayList(this.b), aVar);
            } else if (aVar != null) {
                aVar.b(this.b, true);
            }
        }
    }
}
