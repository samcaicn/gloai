package com.bytedance.ugc.glue.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.glue.UGCViewUtils;
import com.bytedance.ugc.ugcwidget.UGCSafeList;
import com.bytedance.ugc.ugcwidget.UGCServiceManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCLifecycleManager {
    private final HashMap<Activity, UGCSafeList<UGCLifecycle>> map;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class CallbacksStub implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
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
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class UGCForegroundListener {
        public abstract void onChanged(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public void a(UGCForegroundListener uGCForegroundListener) {
        }

        public boolean a() {
            return false;
        }

        public void b(UGCForegroundListener uGCForegroundListener) {
        }
    }

    private UGCLifecycleManager() {
        this.map = new HashMap<>();
        ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.ugc.glue.a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerActivityLifecycleCallbacks(new a());
    }

    public static void addLifecycle(Activity activity, UGCLifecycle uGCLifecycle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null || uGCLifecycle == null || activity2.isFinishing()) {
            return;
        }
        UGCSafeList<UGCLifecycle> uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycle.singleton.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uGCSafeList == null) {
            uGCSafeList = new UGCSafeList<>();
            UGCLifecycle.singleton.map.put(activity2, uGCSafeList);
        }
        uGCSafeList.add(uGCLifecycle);
    }

    public static void removeLifecycle(Activity activity, UGCLifecycle uGCLifecycle) {
        UGCSafeList uGCSafeList;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null || uGCLifecycle == null || (uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycle.singleton.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        uGCSafeList.remove(uGCLifecycle);
        if (uGCSafeList.size() == 0) {
            UGCLifecycle.singleton.map.remove(activity2);
        }
    }

    public static void addForegroundListener(UGCForegroundListener uGCForegroundListener) {
        ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(uGCForegroundListener);
    }

    public static void removeForegroundListener(UGCForegroundListener uGCForegroundListener) {
        ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(uGCForegroundListener);
    }

    public static boolean isBackground() {
        return ((b) ZeusTransformUtils.preCheckCast(UGCServiceManager.getService(b.class), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements Application.ActivityLifecycleCallbacks {
        private a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityCreated(activity2, bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityStarted(activity2);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityResumed(activity2);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityPaused(activity2);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityStopped(activity2);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivitySaveInstanceState(activity2, bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            UGCSafeList uGCSafeList = (UGCSafeList) ZeusTransformUtils.preCheckCast(UGCLifecycleManager.this.map.get(activity2), UGCSafeList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uGCSafeList != null) {
                Iterator it = uGCSafeList.iterator();
                while (it.hasNext()) {
                    ((UGCLifecycle) ZeusTransformUtils.preCheckCast(it.next(), UGCLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivityDestroyed(activity2);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class UGCLifecycle extends CallbacksStub {
        private static final UGCLifecycleManager singleton = new UGCLifecycleManager();

        @Override // com.bytedance.ugc.glue.app.UGCLifecycleManager.CallbacksStub, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            UGCLifecycleManager.removeLifecycle((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class UGCLifecycle4ViewHolder extends UGCLifecycle implements View.OnAttachStateChangeListener {
        private Activity activity;
        private boolean hasRegister = false;
        private View view;

        public UGCLifecycle4ViewHolder(View view) {
            this.view = view;
            view.addOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            register();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            UGCLifecycleManager.removeLifecycle(this.activity, this);
            this.hasRegister = false;
        }

        public Activity getActivity() {
            if (this.activity == null) {
                this.activity = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UGCViewUtils.getActivity(this.view), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return this.activity;
        }

        public void register() {
            if (this.hasRegister) {
                return;
            }
            this.hasRegister = true;
            UGCLifecycleManager.addLifecycle(ZeusTransformUtils.getActivity(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this);
        }
    }
}
