package com.bytedance.android.monitorV2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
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
import com.bytedance.android.monitorV2.entity.c;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.listener.EventDebugTools;
import com.bytedance.android.monitorV2.listener.IHybridEventListener;
import com.bytedance.android.monitorV2.util.MonitorUtils;
import com.bytedance.android.monitorV2.util.i;
import com.bytedance.android.monitorV2.util.j;
import com.bytedance.android.monitorV2.util.l;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HybridMultiMonitor {
    private static final String TAG = "HybridMultiMonitor";
    private static volatile HybridMultiMonitor instance;
    private volatile Application application;
    private com.bytedance.android.monitorV2.a.d exceptionHandler;
    private com.bytedance.android.monitorV2.j.g hybridSettingManager;
    private List<com.bytedance.android.monitorV2.a.e> interceptorList;
    private a touchTraceCallback;
    private c validationSpListener;
    private boolean isInitialized = false;
    private boolean isRegisterTouchCallback = false;
    private com.bytedance.android.monitorV2.a normalCustomMonitor = new com.bytedance.android.monitorV2.a();
    private List<IHybridEventListener> eventListenerList = EventChecker.a.a();

    public static HybridMultiMonitor getInstance() {
        if (instance == null) {
            synchronized (HybridMultiMonitor.class) {
                if (instance == null) {
                    instance = new HybridMultiMonitor();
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
        com.bytedance.android.monitorV2.l.b.b(TAG, "init sdkinfo: 1.5.3-rc.10, 1050360, false");
        com.bytedance.android.monitorV2.l.b.b(TAG, "init hostinfo: " + i.a() + ", " + i.b());
        initComponent();
        initFileRecord();
        initDebugEnvir();
    }

    public void registerTouchCallback() {
        if (this.application == null || this.isRegisterTouchCallback) {
            return;
        }
        this.touchTraceCallback = new a();
        this.application.registerActivityLifecycleCallbacks(this.touchTraceCallback);
        this.isRegisterTouchCallback = true;
    }

    public void setConfig(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        initHybridSetting(new com.bytedance.android.monitorV2.j.d(cVar));
        initEventConsumer(cVar);
        initInternalMonitor(this.application, cVar);
    }

    private void initEventConsumer(final com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        HybridMonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitorV2.HybridMultiMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences sharedPreferences;
                ValidationReport.a.a(cVar);
                if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMultiMonitor.this.application, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (sharedPreferences = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMultiMonitor.this.application, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("monitor_sdk", 4)) == null) {
                    return;
                }
                HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.this;
                hybridMultiMonitor.validationSpListener = new c();
                sharedPreferences.registerOnSharedPreferenceChangeListener(HybridMultiMonitor.this.validationSpListener);
            }
        });
    }

    private void initInternalMonitor(Context context, com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Api.KEY_DEVICE_ID, cVar.f());
            jSONObject.put("host_aid", cVar.a());
            jSONObject.put(Api.KEY_SDK_VERSION, "1.5.3-rc.10");
            jSONObject.put(Api.KEY_CHANNEL, cVar.g());
            jSONObject.put(Api.KEY_APP_VERSION, cVar.h());
            jSONObject.put("update_version_code", cVar.i());
        } catch (JSONException e) {
            com.bytedance.android.monitorV2.util.c.a(e);
        }
        if (cVar.l() != null) {
            SDKMonitorUtils.setConfigUrl("8560", cVar.l());
        }
        if (cVar.m() != null) {
            SDKMonitorUtils.setDefaultReportUrl("8560", cVar.m());
        }
        SDKMonitorUtils.initMonitor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "8560", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.android.monitorV2.HybridMultiMonitor.2
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return null;
            }
        });
    }

    public void initHybridSetting(com.bytedance.android.monitorV2.j.g gVar) {
        com.bytedance.android.monitorV2.j.g gVar2 = (com.bytedance.android.monitorV2.j.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.monitorV2.j.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (gVar2 != null) {
            this.hybridSettingManager = gVar2;
            try {
                gVar2.a(this.application);
            } catch (Throwable th) {
                com.bytedance.android.monitorV2.util.c.a(th);
            }
        }
    }

    public com.bytedance.android.monitorV2.j.g getHybridSettingManager() {
        com.bytedance.android.monitorV2.j.g gVar = this.hybridSettingManager;
        return gVar != null ? gVar : com.bytedance.android.monitorV2.j.c.a();
    }

    private void initFileRecord() {
        registerReportInterceptor(new com.bytedance.android.monitorV2.a.e() { // from class: com.bytedance.android.monitorV2.HybridMultiMonitor.3
            @Override // com.bytedance.android.monitorV2.a.e
            public void a(String str, String str2, String str3, JSONObject jSONObject) {
                if (HybridMultiMonitor.isOutputFile()) {
                    com.bytedance.android.monitorV2.l.b.b(HybridMultiMonitor.TAG, "fileRecord, outputFile: " + HybridMultiMonitor.isOutputFile() + ", service: " + str + ", eventType: " + str2);
                    MonitorUtils.a(str2, jSONObject);
                }
            }
        });
    }

    private void initDebugEnvir() {
        HybridMonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitorV2.HybridMultiMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.android.monitorV2.c.a.a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMultiMonitor.this.getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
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
                com.bytedance.android.monitorV2.util.c.a(e);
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
            l.a(motionEvent);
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

    @Deprecated
    public void setCustomReportMonitor(com.bytedance.android.monitorV2.webview.b bVar) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.l.b.c(TAG, "Deprecated method");
        this.normalCustomMonitor.a(bVar2);
    }

    @Deprecated
    public com.bytedance.android.monitorV2.webview.b getCustomReportMonitor() {
        return this.normalCustomMonitor.a();
    }

    @Deprecated
    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        customReport(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, i, null);
    }

    @Deprecated
    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, com.bytedance.android.monitorV2.webview.b bVar) {
        customReport(new c.a(str3).a(str).b(str2).a(jSONObject).b(jSONObject2).c(jSONObject3).d(new JSONObject()).f(jSONObject4).a(i).a());
    }

    public void customReport(com.bytedance.android.monitorV2.entity.c cVar) {
        CustomEvent customEvent = new CustomEvent();
        customEvent.a(cVar);
        customEvent.k();
        DataReporter.a.a(customEvent);
    }

    public void customReportInner(CustomEvent customEvent) {
        DataReporter.a.a(customEvent);
    }

    private void initComponent() {
        HybridMonitorExecutor.a.a().execute(new Runnable() { // from class: com.bytedance.android.monitorV2.-$$Lambda$HybridMultiMonitor$H6r96OaI_y73NrwdraZ5I-C_yV0
            @Override // java.lang.Runnable
            public final void run() {
                HybridMultiMonitor.this.lambda$initComponent$0$HybridMultiMonitor();
            }
        });
    }

    public /* synthetic */ void lambda$initComponent$0$HybridMultiMonitor() {
        injectWebOffline();
        injectFalconX();
        injectForest();
    }

    private void injectWebOffline() {
        try {
            Class forName = ZeusTransformUtils.forName("com.bytedance.webx.monitor.weboffline.NewWebOfflineMonitor", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            j.a((Class<?>) forName, "beginMonitor", j.a((Class<?>) forName, "getInstance", new Object[0]));
        } catch (Exception e) {
            com.bytedance.android.monitorV2.util.c.a(e);
        }
    }

    private void injectFalconX() {
        try {
            Class forName = ZeusTransformUtils.forName("com.bytedance.webx.monitor.falconx.NewFalconXMonitor", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            j.a((Class<?>) forName, "beginMonitor", j.a((Class<?>) forName, "getInstance", new Object[0]));
        } catch (Exception e) {
            com.bytedance.android.monitorV2.util.c.a(e);
        }
    }

    private void injectForest() {
        try {
            Class forName = ZeusTransformUtils.forName("com.bytedance.android.monitorV2.forest.ForestMonitorHelper", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            j.a((Class<?>) forName, "startMonitor", j.a(forName, "INSTANCE"));
        } catch (Exception e) {
            com.bytedance.android.monitorV2.util.c.a(e);
        }
    }

    public void registerReportInterceptor(com.bytedance.android.monitorV2.a.e eVar) {
        com.bytedance.android.monitorV2.a.e eVar2 = (com.bytedance.android.monitorV2.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.monitorV2.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar2 == null) {
            return;
        }
        if (this.interceptorList == null) {
            this.interceptorList = new CopyOnWriteArrayList();
        }
        this.interceptorList.add(eVar2);
    }

    public void unregisterReportInterceptor(com.bytedance.android.monitorV2.a.e eVar) {
        List<com.bytedance.android.monitorV2.a.e> list;
        com.bytedance.android.monitorV2.a.e eVar2 = (com.bytedance.android.monitorV2.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.monitorV2.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar2 == null || (list = this.interceptorList) == null || list.size() == 0) {
            return;
        }
        this.interceptorList.remove(eVar2);
    }

    public void notifyReportInterceptor(String str, String str2, String str3, JSONObject jSONObject) {
        List<com.bytedance.android.monitorV2.a.e> list = this.interceptorList;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.android.monitorV2.a.e> it = this.interceptorList.iterator();
        while (it.hasNext()) {
            com.bytedance.android.monitorV2.a.e eVar = (com.bytedance.android.monitorV2.a.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.monitorV2.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar != null) {
                eVar.a(str, str2, str3, jSONObject);
            }
        }
    }

    public void setExceptionHandler(com.bytedance.android.monitorV2.a.d dVar) {
        this.exceptionHandler = (com.bytedance.android.monitorV2.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.monitorV2.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.android.monitorV2.a.d getExceptionHandler() {
        return this.exceptionHandler;
    }

    public static void setDebuggable(boolean z) {
        com.bytedance.android.monitorV2.c.a.a(z);
    }

    public static void setDebuggable(boolean z, boolean z2) {
        com.bytedance.android.monitorV2.c.a.a(z, z2);
    }

    public static boolean isDebuggable() {
        return com.bytedance.android.monitorV2.c.a.a();
    }

    public static void setOutputFile(boolean z) {
        com.bytedance.android.monitorV2.c.a.b(z);
    }

    public static void setOutputFile(boolean z, boolean z2) {
        com.bytedance.android.monitorV2.c.a.b(z, z2);
    }

    public static boolean isOutputFile() {
        return com.bytedance.android.monitorV2.c.a.b();
    }

    public void registerHybridEventListener(IHybridEventListener iHybridEventListener) {
        IHybridEventListener iHybridEventListener2 = (IHybridEventListener) ZeusTransformUtils.wrapperContextForParams(iHybridEventListener, IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHybridEventListener2 == null) {
            return;
        }
        synchronized (iHybridEventListener2) {
            this.eventListenerList.add(iHybridEventListener2);
        }
    }

    public void unregisterHybridEventListener(IHybridEventListener iHybridEventListener) {
        List<IHybridEventListener> list;
        IHybridEventListener iHybridEventListener2 = (IHybridEventListener) ZeusTransformUtils.wrapperContextForParams(iHybridEventListener, IHybridEventListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHybridEventListener2 == null || (list = this.eventListenerList) == null || list.size() == 0) {
            return;
        }
        synchronized (iHybridEventListener2) {
            this.eventListenerList.remove(iHybridEventListener2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class c implements SharedPreferences.OnSharedPreferenceChangeListener {
        private final IHybridEventListener b;

        private c() {
            this.b = new EventDebugTools();
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBoolean("monitor_validation_switch", false)) {
                HybridMultiMonitor.this.registerHybridEventListener(this.b);
            } else {
                HybridMultiMonitor.this.unregisterHybridEventListener(this.b);
            }
        }
    }
}
