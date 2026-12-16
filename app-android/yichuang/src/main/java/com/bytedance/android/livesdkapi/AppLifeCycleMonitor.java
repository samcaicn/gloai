package com.bytedance.android.livesdkapi;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Display;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.base.BaseNextLiveData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AppLifeCycleMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0007J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u001d\u001a\u00020\tJ\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0006\u0010!\u001a\u00020\tJ\u0010\u0010\"\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\tR\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdkapi/AppLifeCycleMonitor;", "", "()V", "activityStack", "Ljava/util/Stack;", "Ljava/lang/ref/SoftReference;", "Landroid/app/Activity;", "appEnterBackgroundSubject", "Lcom/bytedance/android/livesdkapi/base/BaseNextLiveData;", "", "appOnResumeSubject", "enableFix", "isInit", "lifecycleCallbacks", "", "Landroid/app/Application$ActivityLifecycleCallbacks;", "mIsAppBackground", "mLastTimeEnterBackground", "", "mOnStartActivityCalled", "mTopActivityRef", "Ljava/lang/ref/WeakReference;", "addLifecycleCallback", "", "callback", "getAppEnterBackgroundOb", "Landroidx/lifecycle/MutableLiveData;", "getAppOnResumeOb", "getTopActivity", "hasWindowFocus", "init", "context", "Landroid/content/Context;", "isAppBackground", "isScreenDisplayOn", "setFixFirstActCheckEnable", "enable", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AppLifeCycleMonitor {
    public static final AppLifeCycleMonitor INSTANCE = new AppLifeCycleMonitor();
    private static Stack<SoftReference<Activity>> activityStack;
    private static final BaseNextLiveData<Boolean> appEnterBackgroundSubject;
    private static final BaseNextLiveData<Boolean> appOnResumeSubject;
    private static boolean enableFix;
    private static boolean isInit;
    private static final Set<Application.ActivityLifecycleCallbacks> lifecycleCallbacks;
    private static volatile boolean mIsAppBackground;
    private static volatile long mLastTimeEnterBackground;
    private static boolean mOnStartActivityCalled;
    private static WeakReference<Activity> mTopActivityRef;

    static {
        BaseNextLiveData<Boolean> baseNextLiveData = new BaseNextLiveData<>();
        baseNextLiveData.setValue(false);
        appEnterBackgroundSubject = baseNextLiveData;
        BaseNextLiveData<Boolean> baseNextLiveData2 = new BaseNextLiveData<>();
        baseNextLiveData2.setValue(true);
        appOnResumeSubject = baseNextLiveData2;
        activityStack = new Stack<>();
        lifecycleCallbacks = (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private AppLifeCycleMonitor() {
    }

    public final void setFixFirstActCheckEnable(boolean enable) {
        enableFix = enable;
    }

    public final void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        if (isInit || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class)) {
            return;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context3, Application.class)) {
            context3 = null;
        }
        Application application = (Application) ZeusTransformUtils.preCheckCast(context3, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (application != null) {
            isInit = true;
            application.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.android.livesdkapi.AppLifeCycleMonitor$init$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    Stack stack;
                    Set set;
                    Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.d(activity2, "activity");
                    AppLifeCycleMonitor appLifeCycleMonitor = AppLifeCycleMonitor.INSTANCE;
                    stack = AppLifeCycleMonitor.activityStack;
                    stack.push(new SoftReference(activity2));
                    AppLifeCycleMonitor appLifeCycleMonitor2 = AppLifeCycleMonitor.INSTANCE;
                    set = AppLifeCycleMonitor.lifecycleCallbacks;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        ((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(it.next(), Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityCreated(activity2, bundle);
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:4:0x0023, code lost:
                
                    if (r0 == null) goto L6;
                 */
                @Override // android.app.Application.ActivityLifecycleCallbacks
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onActivityStarted(android.app.Activity r5) {
                    /*
                        r4 = this;
                        java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                        android.app.Activity r5 = (android.app.Activity) r5
                        java.lang.String r0 = "activity"
                        kotlin.jvm.internal.l.d(r5, r0)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        r2 = 1
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$setMOnStartActivityCalled$p(r0, r2)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMIsAppBackground$p(r0)
                        if (r0 != 0) goto L25
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.lang.ref.WeakReference r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMTopActivityRef$p(r0)
                        if (r0 != 0) goto L3e
                    L25:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        r2 = 0
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$setMIsAppBackground$p(r0, r2)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        com.bytedance.android.livesdkapi.base.BaseNextLiveData r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getAppEnterBackgroundSubject$p(r0)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r2 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r2 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMIsAppBackground$p(r2)
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                        r0.setValue(r2)
                    L3e:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.util.Set r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getLifecycleCallbacks$p(r0)
                        java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                        java.lang.Iterable r0 = (java.lang.Iterable) r0
                        java.util.Iterator r0 = r0.iterator()
                    L50:
                        boolean r2 = r0.hasNext()
                        if (r2 == 0) goto L66
                        java.lang.Object r2 = r0.next()
                        java.lang.Class<android.app.Application$ActivityLifecycleCallbacks> r3 = android.app.Application.ActivityLifecycleCallbacks.class
                        java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
                        android.app.Application$ActivityLifecycleCallbacks r2 = (android.app.Application.ActivityLifecycleCallbacks) r2
                        r2.onActivityStarted(r5)
                        goto L50
                    L66:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.AppLifeCycleMonitor$init$1.onActivityStarted(android.app.Activity):void");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    Set set;
                    BaseNextLiveData baseNextLiveData;
                    BaseNextLiveData baseNextLiveData2;
                    Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.d(activity2, "activity");
                    AppLifeCycleMonitor appLifeCycleMonitor = AppLifeCycleMonitor.INSTANCE;
                    set = AppLifeCycleMonitor.lifecycleCallbacks;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        ((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(it.next(), Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityResumed(activity2);
                    }
                    AppLifeCycleMonitor appLifeCycleMonitor2 = AppLifeCycleMonitor.INSTANCE;
                    AppLifeCycleMonitor.mTopActivityRef = new WeakReference(activity2);
                    AppLifeCycleMonitor appLifeCycleMonitor3 = AppLifeCycleMonitor.INSTANCE;
                    baseNextLiveData = AppLifeCycleMonitor.appOnResumeSubject;
                    if (l.a((Boolean) ZeusTransformUtils.preCheckCast(baseNextLiveData.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false) && AppLifeCycleMonitor.INSTANCE.isScreenDisplayOn((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        AppLifeCycleMonitor appLifeCycleMonitor4 = AppLifeCycleMonitor.INSTANCE;
                        baseNextLiveData2 = AppLifeCycleMonitor.appOnResumeSubject;
                        baseNextLiveData2.setValue(true);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    Set set;
                    Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.d(activity2, "activity");
                    AppLifeCycleMonitor appLifeCycleMonitor = AppLifeCycleMonitor.INSTANCE;
                    set = AppLifeCycleMonitor.lifecycleCallbacks;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        ((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(it.next(), Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityPaused(activity2);
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
                
                    if (com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE.isScreenDisplayOn((android.content.Context) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, android.content.Context.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != false) goto L20;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:6:0x0027, code lost:
                
                    if (r0 == false) goto L8;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:7:0x0065, code lost:
                
                    r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE;
                    com.bytedance.android.livesdkapi.AppLifeCycleMonitor.mIsAppBackground = true;
                    r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE;
                    com.bytedance.android.livesdkapi.AppLifeCycleMonitor.mLastTimeEnterBackground = java.lang.System.currentTimeMillis();
                    r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE;
                    r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.appEnterBackgroundSubject;
                    r4 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE;
                    r4 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.mIsAppBackground;
                    r0.setValue(java.lang.Boolean.valueOf(r4));
                 */
                @Override // android.app.Application.ActivityLifecycleCallbacks
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onActivityStopped(android.app.Activity r7) {
                    /*
                        r6 = this;
                        java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                        android.app.Activity r7 = (android.app.Activity) r7
                        java.lang.String r0 = "activity"
                        kotlin.jvm.internal.l.d(r7, r0)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.lang.ref.WeakReference r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMTopActivityRef$p(r0)
                        r2 = 1
                        r3 = 0
                        if (r0 != 0) goto L29
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMOnStartActivityCalled$p(r0)
                        if (r0 != 0) goto L29
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getEnableFix$p(r0)
                        if (r0 != 0) goto L65
                    L29:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.lang.ref.WeakReference r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMTopActivityRef$p(r0)
                        if (r0 == 0) goto L3e
                        java.lang.Object r0 = r0.get()
                        java.lang.Class<android.app.Activity> r4 = android.app.Activity.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
                        android.app.Activity r0 = (android.app.Activity) r0
                        goto L3f
                    L3e:
                        r0 = r3
                    L3f:
                        boolean r0 = kotlin.jvm.internal.l.a(r0, r7)
                        if (r0 == 0) goto L86
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r0 = r0.hasWindowFocus()
                        if (r0 != 0) goto L86
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMIsAppBackground$p(r0)
                        if (r0 != 0) goto L86
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.lang.Class<android.content.Context> r4 = android.content.Context.class
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r4, r1)
                        android.content.Context r4 = (android.content.Context) r4
                        boolean r0 = r0.isScreenDisplayOn(r4)
                        if (r0 == 0) goto L86
                    L65:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$setMIsAppBackground$p(r0, r2)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        long r4 = java.lang.System.currentTimeMillis()
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$setMLastTimeEnterBackground$p(r0, r4)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        com.bytedance.android.livesdkapi.base.BaseNextLiveData r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getAppEnterBackgroundSubject$p(r0)
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r4 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        boolean r4 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMIsAppBackground$p(r4)
                        java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                        r0.setValue(r4)
                    L86:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.lang.ref.WeakReference r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getMTopActivityRef$p(r0)
                        if (r0 == 0) goto L9b
                        java.lang.Object r0 = r0.get()
                        java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
                        r3 = r0
                        android.app.Activity r3 = (android.app.Activity) r3
                    L9b:
                        boolean r0 = kotlin.jvm.internal.l.a(r3, r7)
                        if (r0 == 0) goto Lcb
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        com.bytedance.android.livesdkapi.base.BaseNextLiveData r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getAppOnResumeSubject$p(r0)
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                        boolean r0 = kotlin.jvm.internal.l.a(r0, r2)
                        if (r0 == 0) goto Lcb
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        com.bytedance.android.livesdkapi.base.BaseNextLiveData r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getAppOnResumeSubject$p(r0)
                        r2 = 0
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                        r0.setValue(r2)
                    Lcb:
                        com.bytedance.android.livesdkapi.AppLifeCycleMonitor r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.INSTANCE
                        java.util.Set r0 = com.bytedance.android.livesdkapi.AppLifeCycleMonitor.access$getLifecycleCallbacks$p(r0)
                        java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
                        java.lang.Iterable r0 = (java.lang.Iterable) r0
                        java.util.Iterator r0 = r0.iterator()
                    Ldd:
                        boolean r2 = r0.hasNext()
                        if (r2 == 0) goto Lf3
                        java.lang.Object r2 = r0.next()
                        java.lang.Class<android.app.Application$ActivityLifecycleCallbacks> r3 = android.app.Application.ActivityLifecycleCallbacks.class
                        java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
                        android.app.Application$ActivityLifecycleCallbacks r2 = (android.app.Application.ActivityLifecycleCallbacks) r2
                        r2.onActivityStopped(r7)
                        goto Ldd
                    Lf3:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.AppLifeCycleMonitor$init$1.onActivityStopped(android.app.Activity):void");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    Stack stack;
                    Set set;
                    WeakReference weakReference;
                    WeakReference weakReference2;
                    Stack stack2;
                    Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.d(activity2, "activity");
                    AppLifeCycleMonitor appLifeCycleMonitor = AppLifeCycleMonitor.INSTANCE;
                    stack = AppLifeCycleMonitor.activityStack;
                    if (!stack.empty()) {
                        AppLifeCycleMonitor appLifeCycleMonitor2 = AppLifeCycleMonitor.INSTANCE;
                        stack2 = AppLifeCycleMonitor.activityStack;
                        stack2.pop();
                    }
                    AppLifeCycleMonitor appLifeCycleMonitor3 = AppLifeCycleMonitor.INSTANCE;
                    set = AppLifeCycleMonitor.lifecycleCallbacks;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        ((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(it.next(), Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityDestroyed(activity2);
                    }
                    AppLifeCycleMonitor appLifeCycleMonitor4 = AppLifeCycleMonitor.INSTANCE;
                    weakReference = AppLifeCycleMonitor.mTopActivityRef;
                    if (weakReference != null) {
                        AppLifeCycleMonitor appLifeCycleMonitor5 = AppLifeCycleMonitor.INSTANCE;
                        weakReference2 = AppLifeCycleMonitor.mTopActivityRef;
                        if (weakReference2 == null) {
                            l.a();
                        }
                        if (l.a((Activity) ZeusTransformUtils.preCheckCast(weakReference2.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), activity2)) {
                            AppLifeCycleMonitor appLifeCycleMonitor6 = AppLifeCycleMonitor.INSTANCE;
                            AppLifeCycleMonitor.mTopActivityRef = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Set set;
                    Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.d(activity2, "activity");
                    l.d(outState, "outState");
                    AppLifeCycleMonitor appLifeCycleMonitor = AppLifeCycleMonitor.INSTANCE;
                    set = AppLifeCycleMonitor.lifecycleCallbacks;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it.hasNext()) {
                        ((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(it.next(), Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivitySaveInstanceState(activity2, outState);
                    }
                }
            }, Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void addLifecycleCallback(Application.ActivityLifecycleCallbacks callback) {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) ZeusTransformUtils.wrapperContextForParams(callback, Application.ActivityLifecycleCallbacks.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activityLifecycleCallbacks, "callback");
        lifecycleCallbacks.add(activityLifecycleCallbacks);
    }

    public final MutableLiveData<Boolean> getAppEnterBackgroundOb() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(appEnterBackgroundSubject, MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final MutableLiveData<Boolean> getAppOnResumeOb() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(appOnResumeSubject, MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean isAppBackground() {
        return mIsAppBackground;
    }

    public final Activity getTopActivity() {
        SoftReference softReference;
        WeakReference<Activity> weakReference = mTopActivityRef;
        Activity activity = weakReference != null ? (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        if (activity != null) {
            return activity;
        }
        if (activityStack.empty() || (softReference = (SoftReference) ZeusTransformUtils.preCheckCast(activityStack.peek(), SoftReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return (Activity) ZeusTransformUtils.preCheckCast(softReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean hasWindowFocus() {
        WeakReference<Activity> weakReference = mTopActivityRef;
        if (weakReference == null) {
            return false;
        }
        if (weakReference == null) {
            l.a();
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(weakReference.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity != null) {
            l.b(activity, "mTopActivityRef!!.get() ?: return false");
            Window window = ZeusTransformUtils.getWindow(activity, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (window != null) {
                return window.getDecorView().hasWindowFocus();
            }
        }
        return false;
    }

    public final boolean isScreenDisplayOn(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Object systemService = context2.getSystemService("display");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.hardware.display.DisplayManager");
            }
            Display[] displays = ((DisplayManager) ZeusTransformUtils.preCheckCast(systemService, DisplayManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDisplays();
            l.b(displays, "dm.displays");
            for (Display display : displays) {
                l.b(display, "it");
                if (display.getState() == 2) {
                    return true;
                }
            }
            return false;
        }
        Object systemService2 = context2.getSystemService("power");
        if (systemService2 == null) {
            throw new u("null cannot be cast to non-null type android.os.PowerManager");
        }
        return ((PowerManager) ZeusTransformUtils.preCheckCast(systemService2, PowerManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isScreenOn();
    }
}
