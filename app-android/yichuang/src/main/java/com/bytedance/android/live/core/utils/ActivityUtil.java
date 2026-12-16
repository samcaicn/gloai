package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: ActivityUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007J\n\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0002J\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007J\n\u0010!\u001a\u0004\u0018\u00010\nH\u0002R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/core/utils/ActivityUtil;", "", "()V", "LOCK", "getLOCK", "()Ljava/lang/Object;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "resumedActivityRef", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "getResumedActivityRef", "()Ljava/lang/ref/WeakReference;", "setResumedActivityRef", "(Ljava/lang/ref/WeakReference;)V", "sActivityStack", "Ljava/util/LinkedList;", "getSActivityStack", "()Ljava/util/LinkedList;", "setSActivityStack", "(Ljava/util/LinkedList;)V", "getAppOpenIntentByPackageName", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "packageName", "", "getPreviousActivity", "getResumeActivity", "getTopActivity", "getValidActivity", "isWillFinish", "", "getValidTopActivity", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.utils.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ActivityUtil {

    /* renamed from: c, reason: collision with root package name */
    private static WeakReference<Activity> f3598c;

    /* renamed from: b, reason: collision with root package name */
    public static final ActivityUtil f3597b = new ActivityUtil();
    private static LinkedList<Activity> d = new LinkedList<>();
    private static final Object e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public static final Application.ActivityLifecycleCallbacks f3596a = (Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(new a(), Application.ActivityLifecycleCallbacks.class, "com.byted.broadcast.lite");

    private ActivityUtil() {
    }

    public final WeakReference<Activity> a() {
        return f3598c;
    }

    public final void a(WeakReference<Activity> weakReference) {
        f3598c = weakReference;
    }

    public final LinkedList<Activity> b() {
        return d;
    }

    public final Object c() {
        return e;
    }

    /* compiled from: ActivityUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/live/core/utils/ActivityUtil$activityLifecycleCallbacks$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            WeakReference<Activity> a2 = ActivityUtil.f3597b.a();
            if (kotlin.jvm.internal.l.a(a2 != null ? (Activity) ZeusTransformUtils.preCheckCast(a2.get(), Activity.class, "com.byted.broadcast.lite") : null, activity2)) {
                ActivityUtil.f3597b.a((WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            if (activity2 != null) {
                ActivityUtil.f3597b.a(new WeakReference<>(activity2));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            synchronized (ActivityUtil.f3597b.c()) {
                ActivityUtil.f3597b.b().remove(activity2);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            synchronized (ActivityUtil.f3597b.c()) {
                ActivityUtil.f3597b.b().remove(activity2);
                ActivityUtil.f3597b.b().add(activity2);
            }
        }
    }

    private final Activity d() {
        IService a2 = com.bytedance.android.live.m.e.a(IHostApp.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getService(IHostApp::class.java)");
        return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(a2, IHostApp.class, "com.byted.broadcast.lite")).getTopActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
    }

    private final Activity e() {
        Activity activity;
        synchronized (e) {
            if (d.size() >= 2) {
                LinkedList<Activity> linkedList = d;
                activity = (Activity) ZeusTransformUtils.preCheckCast(linkedList.get(linkedList.size() - 2), Activity.class, "com.byted.broadcast.lite");
            } else {
                activity = null;
            }
        }
        return activity;
    }

    private final Activity f() {
        Activity activity;
        synchronized (e) {
            ActivityUtil activityUtil = f3597b;
            activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activityUtil.d(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (activity != null && activity.isFinishing()) {
                d.removeLast();
                activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activityUtil.f(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            }
        }
        return activity;
    }

    @JvmStatic
    public static final Context a(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (z) {
            ActivityUtil activityUtil = f3597b;
            Context context3 = (Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activityUtil.e(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            return (context3 == null && d.size() == 0 && ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activityUtil.f(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null) ? (Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activityUtil.f(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : context3;
        }
        Context context4 = (context2 == null || !ZeusTransformUtils.instanceOf(context2, Activity.class)) ? (Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(f3597b.f(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : context2;
        return (context4 == null || !ZeusTransformUtils.instanceOf(context4, Activity.class) || ((Activity) ZeusTransformUtils.preCheckCast(context4, Activity.class, "com.byted.broadcast.lite")).isFinishing()) ? context2 : context4;
    }

    public final Intent a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "packageName");
        String str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        PackageManager packageManager = context2.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setFlags(270532608);
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 1);
        kotlin.jvm.internal.l.b(queryIntentActivities, "list");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(queryIntentActivities, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            ResolveInfo resolveInfo = (ResolveInfo) ZeusTransformUtils.preCheckCast(queryIntentActivities.get(i), ResolveInfo.class, "com.byted.broadcast.lite");
            if (kotlin.jvm.internal.l.a(resolveInfo.activityInfo.packageName, str)) {
                str2 = resolveInfo.activityInfo.name;
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        intent.setComponent(new ComponentName(str, str2));
        return intent;
    }
}
