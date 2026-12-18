package com.bytedance.android.monitor;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.android.monitor.b_.d;
import com.bytedance.android.monitor.b_.h;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.util.MonitorUtils;
import com.bytedance.android.monitor.util.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HybridMonitor {
    private static volatile HybridMonitor instance;
    private Application application;
    private d exceptionHandler;
    private List<h> interceptorList;
    private com.bytedance.android.monitor.i.b settingManager;
    private a touchTraceCallback;
    private boolean isInitialized = false;
    private boolean isRegisterTouchCallback = false;
    private com.bytedance.android.monitor.a normalCustomMonitor = new com.bytedance.android.monitor.a();
    public boolean AB_TEST = false;

    public static HybridMonitor getInstance() {
        if (instance == null) {
            synchronized (HybridMonitor.class) {
                if (instance == null) {
                    instance = new HybridMonitor();
                }
            }
        }
        return instance;
    }

    public void init(Application application) {
        init((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
    }

    public void init(Application application, boolean z) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (application2 == null || this.isInitialized) {
            return;
        }
        this.isInitialized = true;
        this.application = application2;
        if (z) {
            registerTouchCallback();
        }
        initComponent();
        initFileRecord();
        initDebugEnvir();
    }

    public void registerTouchCallback() {
        if (this.application == null || this.isRegisterTouchCallback) {
            return;
        }
        a aVar = new a();
        this.touchTraceCallback = aVar;
        this.application.registerActivityLifecycleCallbacks(aVar);
        this.isRegisterTouchCallback = true;
    }

    public void initSetting(com.bytedance.android.monitor.i.b bVar) {
        com.bytedance.android.monitor.i.b bVar2 = (com.bytedance.android.monitor.i.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitor.i.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 != null) {
            this.settingManager = bVar2;
            try {
                bVar2.a(this.application);
            } catch (Throwable th) {
                com.bytedance.android.monitor.util.c.a(th);
            }
        }
    }

    public com.bytedance.android.monitor.i.b getSettingManager() {
        com.bytedance.android.monitor.i.b bVar = this.settingManager;
        return bVar != null ? bVar : com.bytedance.android.monitor.i.a.a();
    }

    public void clearSetting() {
        com.bytedance.android.monitor.i.b bVar = this.settingManager;
        if (bVar != null) {
            bVar.d();
            this.settingManager = null;
        }
    }

    private void initFileRecord() {
        registerReportInterceptor(new h() { // from class: com.bytedance.android.monitor.HybridMonitor.1
            @Override // com.bytedance.android.monitor.b_.h
            public void a(String str, String str2, String str3, JSONObject jSONObject) {
                if (HybridMonitor.isOutputFile()) {
                    MonitorUtils.a(str2, jSONObject);
                }
            }
        });
    }

    private void initDebugEnvir() {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.HybridMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.android.monitor.c.a.a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMonitor.this.getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
    }

    public Application getApplication() {
        return this.application;
    }

    public void wrapTouchTraceCallback(Activity activity) {
        a aVar;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null || !this.isRegisterTouchCallback || (aVar = this.touchTraceCallback) == null) {
            return;
        }
        a.a(aVar, activity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Application.ActivityLifecycleCallbacks {
        private Set<Integer> a;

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
        public void onActivityStopped(Activity activity) {
        }

        private a() {
            this.a = new HashSet();
        }

        static /* synthetic */ void a(a aVar, Activity activity) {
            aVar.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        private void a(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (c(activity2)) {
                    this.a.add(Integer.valueOf(activity2.hashCode()));
                    Window window = ZeusTransformUtils.getWindow(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    window.setCallback(new b(window.getCallback()));
                }
            } catch (Exception e) {
                com.bytedance.android.monitor.util.c.a(e);
            }
        }

        private void b(Activity activity) {
            this.a.remove(Integer.valueOf(((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hashCode()));
        }

        private boolean c(Activity activity) {
            if (((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return false;
            }
            return !this.a.contains(Integer.valueOf(r3.hashCode()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b implements Window.Callback {
        private Window.Callback a;

        private b(Window.Callback callback) {
            this.a = (Window.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Window.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.a.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return this.a.dispatchKeyShortcutEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            i.a(motionEvent);
            return this.a.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
            return this.a.dispatchTrackballEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
            return this.a.dispatchGenericMotionEvent(motionEvent);
        }

        @Override // android.view.Window.Callback
        public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }

        @Override // android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return this.a.onCreatePanelView(i);
        }

        @Override // android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            return this.a.onCreatePanelMenu(i, (Menu) ZeusTransformUtils.wrapperContextForParams(menu, Menu.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            return this.a.onPreparePanel(i, view, (Menu) ZeusTransformUtils.wrapperContextForParams(menu, Menu.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            return this.a.onMenuOpened(i, (Menu) ZeusTransformUtils.wrapperContextForParams(menu, Menu.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public boolean onMenuItemSelected(int i, MenuItem menuItem) {
            return this.a.onMenuItemSelected(i, (MenuItem) ZeusTransformUtils.wrapperContextForParams(menuItem, MenuItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
            this.a.onWindowAttributesChanged(layoutParams);
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            this.a.onContentChanged();
        }

        @Override // android.view.Window.Callback
        public void onWindowFocusChanged(boolean z) {
            this.a.onWindowFocusChanged(z);
        }

        @Override // android.view.Window.Callback
        public void onAttachedToWindow() {
            this.a.onAttachedToWindow();
        }

        @Override // android.view.Window.Callback
        public void onDetachedFromWindow() {
            this.a.onDetachedFromWindow();
        }

        @Override // android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            this.a.onPanelClosed(i, (Menu) ZeusTransformUtils.wrapperContextForParams(menu, Menu.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested() {
            return this.a.onSearchRequested();
        }

        @Override // android.view.Window.Callback
        public boolean onSearchRequested(SearchEvent searchEvent) {
            return this.a.onSearchRequested(searchEvent);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return this.a.onWindowStartingActionMode((ActionMode.Callback) ZeusTransformUtils.wrapperContextForParams(callback, ActionMode.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return this.a.onWindowStartingActionMode((ActionMode.Callback) ZeusTransformUtils.wrapperContextForParams(callback, ActionMode.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        @Override // android.view.Window.Callback
        public void onActionModeStarted(ActionMode actionMode) {
            this.a.onActionModeStarted(actionMode);
        }

        @Override // android.view.Window.Callback
        public void onActionModeFinished(ActionMode actionMode) {
            this.a.onActionModeFinished(actionMode);
        }
    }

    public void setCustomReportMonitor(com.bytedance.android.monitor.webview.a aVar) {
        this.normalCustomMonitor.a((com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.bytedance.android.monitor.webview.a getCustomReportMonitor() {
        return this.normalCustomMonitor.a();
    }

    @Deprecated
    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        this.normalCustomMonitor.a(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z);
    }

    @Deprecated
    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z, com.bytedance.android.monitor.webview.a aVar) {
        this.normalCustomMonitor.a(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z, (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void customReport(com.bytedance.android.monitor.entity.c cVar) {
        this.normalCustomMonitor.a(cVar);
    }

    private void initComponent() {
        injectWebOffline();
        injectFalconX();
    }

    private void injectWebOffline() {
        MonitorExecutor.a.a().execute(new Runnable() { // from class: com.bytedance.android.monitor.HybridMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Class forName = ZeusTransformUtils.forName("com.bytedance.webx.monitor.weboffline.WebOfflineMonitor", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    com.bytedance.android.monitor.util.h.a((Class<?>) forName, "beginMonitor", com.bytedance.android.monitor.util.h.a((Class<?>) forName, "getInstance", new Object[0]));
                } catch (Exception e) {
                    com.bytedance.android.monitor.util.c.a(e);
                }
            }
        });
    }

    private void injectFalconX() {
        MonitorExecutor.a.a().execute(new Runnable() { // from class: com.bytedance.android.monitor.HybridMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Class forName = ZeusTransformUtils.forName("com.bytedance.webx.monitor.falconx.FalconXMonitor", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    com.bytedance.android.monitor.util.h.a((Class<?>) forName, "beginMonitor", com.bytedance.android.monitor.util.h.a((Class<?>) forName, "getInstance", new Object[0]));
                } catch (Exception e) {
                    com.bytedance.android.monitor.util.c.a(e);
                }
            }
        });
    }

    public void registerReportInterceptor(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar2 == null) {
            return;
        }
        if (this.interceptorList == null) {
            this.interceptorList = new CopyOnWriteArrayList();
        }
        this.interceptorList.add(hVar2);
    }

    public void unregisterReportInterceptor(h hVar) {
        List<h> list;
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar2 == null || (list = this.interceptorList) == null || list.size() == 0) {
            return;
        }
        this.interceptorList.remove(hVar2);
    }

    public void notifyReportInterceptor(String str, String str2, String str3, JSONObject jSONObject) {
        List<h> list = this.interceptorList;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<h> it = this.interceptorList.iterator();
        while (it.hasNext()) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(it.next(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar != null) {
                hVar.a(str, str2, str3, jSONObject);
            }
        }
    }

    public void registerDisableReportInfo(String str, List<String> list) {
        c.a().a(str, (List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void clearDisableReportInfo(String str) {
        c.a().a(str);
    }

    public void DisableReportInfo() {
        c.a().b();
    }

    public void setExceptionHandler(d dVar) {
        this.exceptionHandler = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public d getExceptionHandler() {
        return this.exceptionHandler;
    }

    public static void setDebuggable(boolean z) {
        com.bytedance.android.monitor.c.a.a(z);
    }

    public static void setDebuggable(boolean z, boolean z2) {
        com.bytedance.android.monitor.c.a.a(z, z2);
    }

    public static boolean isDebuggable() {
        return com.bytedance.android.monitor.c.a.a();
    }

    public static void setOutputFile(boolean z) {
        com.bytedance.android.monitor.c.a.b(z);
    }

    public static void setOutputFile(boolean z, boolean z2) {
        com.bytedance.android.monitor.c.a.b(z, z2);
    }

    public static boolean isOutputFile() {
        return com.bytedance.android.monitor.c.a.b();
    }

    public void setAbTestEnable(boolean z) {
        this.AB_TEST = z;
    }

    public boolean isAbTestEnable() {
        return this.AB_TEST;
    }
}
