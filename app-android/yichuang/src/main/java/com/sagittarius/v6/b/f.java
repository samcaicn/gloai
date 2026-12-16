package com.sagittarius.v6.b;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class f implements a {
    private static f a;
    private static List b;
    private static List c;
    private static final String[] d = null;

    static {
        b();
        b = new ArrayList();
        c = new ArrayList();
        a = null;
    }

    public f() {
        b.add(d[0]);
    }

    public static f a() {
        if (a == null) {
            a = new f();
        }
        return a;
    }

    private static void b() {
        String[] strArr = new String[1];
        d = strArr;
        byte[] a2 = com.sagittarius.v6.a.a.a("JxYafTwlHh4nOyULHiY8ahoFY35qOA==");
        StringBuilder sb = new StringBuilder();
        char[] charArray = "DywSO".toCharArray();
        int i = 0;
        for (byte b2 : a2) {
            sb.append((char) (b2 ^ charArray[i % charArray.length]));
            i++;
        }
        strArr[0] = sb.toString();
    }

    @Override // com.sagittarius.v6.b.a
    public final void attachBaseContext(Context context, Application application, Application application2) {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).attachBaseContext(context, application, application2);
        }
    }

    @Override // com.sagittarius.v6.b.a
    public final void init() {
        Iterator it = b.iterator();
        while (it.hasNext()) {
            try {
                c.add((a) Class.forName((String) it.next()).newInstance());
            } catch (Throwable th) {
            }
        }
        Iterator it2 = c.iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).init();
        }
    }

    @Override // com.sagittarius.v6.b.a
    public final void onCreate(Application application, Application application2) {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onCreate(application, application2);
        }
    }

    @Override // com.sagittarius.v6.b.a
    public final void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks, Application application, Application application2) {
        Iterator it = c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).registerActivityLifecycleCallbacks(activityLifecycleCallbacks, application, application2);
        }
    }
}
