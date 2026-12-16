package com.baidu.tiny.yu;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import com.baidu.tiny.yu.P.d;
import com.baidu.tiny.yu.ZP.c;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    private static Method b;
    private static final Map<String, c> a = new ConcurrentHashMap();
    private static Handler c = new com.baidu.tiny.yu.a(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class a {
        com.baidu.tiny.yu.P.c a;
        c.b b;

        a(com.baidu.tiny.yu.P.c cVar, c.b bVar) {
            this.a = cVar;
            this.b = bVar;
        }
    }

    private static boolean b(Context context, File file, com.baidu.tiny.yu.P.c cVar) {
        try {
            if (!com.baidu.tiny.yu.ub.a.a(file.getAbsolutePath(), new File(com.baidu.tiny.yu.ab.a.c(context, cVar.c, new d(cVar.b))))) {
                return true;
            }
            ab.yu.yu.yu.c.a(file, new File(com.baidu.tiny.yu.ab.a.d(context, cVar.c, new d(cVar.b))));
            file.delete();
            Iterator<File> it = com.baidu.tiny.yu.ab.a.a(context, cVar.c).iterator();
            while (it.hasNext()) {
                ab.yu.yu.yu.c.b(it.next());
            }
            return true;
        } catch (Exception e) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "some error occur when extract plugin " + e.toString());
            return false;
        }
    }

    public static boolean a(Context context, File file, com.baidu.tiny.yu.P.c cVar) {
        return b(context, file, cVar);
    }

    public static synchronized boolean a(Context context, com.baidu.tiny.yu.P.c cVar) {
        synchronized (b.class) {
            if (a.containsKey(cVar.c)) {
                return true;
            }
            com.baidu.tiny.yu.ZP.c cVar2 = new com.baidu.tiny.yu.ZP.c(cVar, context);
            a.put(cVar.c, cVar2);
            return cVar2.b();
        }
    }

    public static void a(Context context, com.baidu.tiny.yu.P.c cVar, c.b bVar, Intent intent) {
        ab.yu.yu.ab.a.c(Tiny.TAG, "startServiceEntry ");
        if (bVar.c.compareTo("service") != 0) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "only support service");
            return;
        }
        a(context, cVar);
        if (a.get(cVar.c) == null) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "try start a non-exists plugin");
        } else {
            a(new a(cVar, bVar), intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(ContextWrapper contextWrapper, Context context) throws InvocationTargetException, IllegalAccessException, NoSuchFieldException {
        if (b == null) {
            b = ab.yu.yu.ZP.a.a((Class<?>) ContextWrapper.class, "attachBaseContext", (Class<?>[]) new Class[]{Context.class});
        }
        b.invoke(contextWrapper, context);
        ab.yu.yu.ZP.a.a((Class<?>) Service.class, contextWrapper, "mApplication", context);
    }

    private static ComponentName a(a aVar, Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.putExtra("ak", com.baidu.tiny.yu.P.a.a);
        intent2.putExtra("sk", com.baidu.tiny.yu.P.a.b);
        ComponentName component = intent2.getComponent();
        Message obtainMessage = c.obtainMessage(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", intent2);
        obtainMessage.setData(bundle);
        obtainMessage.obj = aVar;
        c.sendMessage(obtainMessage);
        return component;
    }
}
