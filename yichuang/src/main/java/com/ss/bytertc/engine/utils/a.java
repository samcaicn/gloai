package com.ss.bytertc.engine.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: AppMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    private static a a;
    private List<InterfaceC0048a> b;

    /* compiled from: AppMonitor.java */
    /* renamed from: com.ss.bytertc.engine.utils.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0048a {
        void callback(int i);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    private a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = new CopyOnWriteArrayList();
        c(context2);
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context2);
                }
            }
        }
        return a;
    }

    private void c(Context context) {
        ((Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).registerActivityLifecycleCallbacks(this);
    }

    public a a(Context context, InterfaceC0048a interfaceC0048a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        InterfaceC0048a interfaceC0048a2 = (InterfaceC0048a) ZeusTransformUtils.wrapperContextForParams(interfaceC0048a, InterfaceC0048a.class, "com.byted.broadcast.lite");
        if (!this.b.contains(interfaceC0048a2)) {
            this.b.add(interfaceC0048a2);
        }
        a(b.a(context2) ? 1 : 0);
        return this;
    }

    public a a(InterfaceC0048a interfaceC0048a) {
        InterfaceC0048a interfaceC0048a2 = (InterfaceC0048a) ZeusTransformUtils.wrapperContextForParams(interfaceC0048a, InterfaceC0048a.class, "com.byted.broadcast.lite");
        if (!this.b.contains(interfaceC0048a2)) {
            return this;
        }
        this.b.remove(interfaceC0048a2);
        return this;
    }

    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        ((Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).unregisterActivityLifecycleCallbacks(this);
        this.b.clear();
        a = null;
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a(1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a(0);
    }

    void a(int i) {
        Iterator<InterfaceC0048a> it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0048a) ZeusTransformUtils.preCheckCast(it.next(), InterfaceC0048a.class, "com.byted.broadcast.lite")).callback(i);
        }
    }
}
