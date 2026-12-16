package com.ttnet.org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ApplicationStatus {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TOOLBAR_CALLBACK_INTERNAL_WRAPPER_CLASS = "androidx.appcompat.internal.app.ToolbarActionBar$ToolbarCallbackWrapper";
    private static final String TOOLBAR_CALLBACK_WRAPPER_CLASS = "androidx.appcompat.app.ToolbarActionBar$ToolbarCallbackWrapper";
    private static final String WINDOW_PROFILER_CALLBACK = "com.android.tools.profiler.support.event.WindowProfilerCallback";
    private static Activity sActivity;
    private static ApplicationStateListener sNativeApplicationStateListener;
    private static final Map<Activity, ActivityInfo> sActivityInfo = Collections.synchronizedMap(new HashMap());
    private static int sCurrentApplicationState = 0;
    private static final ObserverList<ActivityStateListener> sGeneralActivityStateListeners = new ObserverList<>();
    private static final ObserverList<ApplicationStateListener> sApplicationStateListeners = new ObserverList<>();
    private static final ObserverList<WindowFocusChangedListener> sWindowFocusListeners = new ObserverList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class ActivityInfo {
        private ObserverList<ActivityStateListener> mListeners;
        private int mStatus;

        private ActivityInfo() {
            this.mStatus = 6;
            this.mListeners = new ObserverList<>();
        }

        public ObserverList<ActivityStateListener> getListeners() {
            return this.mListeners;
        }

        public int getStatus() {
            return this.mStatus;
        }

        public void setStatus(int i) {
            this.mStatus = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ActivityStateListener {
        void onActivityStateChange(Activity activity, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ApplicationStateListener {
        void onApplicationStateChange(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class WindowCallbackProxy implements InvocationHandler {
        private final Activity mActivity;
        private final Window.Callback mCallback;

        public WindowCallbackProxy(Activity activity, Window.Callback callback) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.mCallback = (Window.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Window.Callback.class, "com.byted.broadcast.lite");
            this.mActivity = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getName().equals("onWindowFocusChanged") && objArr.length == 1 && ZeusTransformUtils.instanceOf(objArr[0], Boolean.class)) {
                onWindowFocusChanged(((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                return null;
            }
            try {
                return method.invoke(this.mCallback, objArr);
            } catch (InvocationTargetException e2) {
                if (ZeusTransformUtils.instanceOf(e2.getCause(), AbstractMethodError.class)) {
                    throw e2.getCause();
                }
                throw e2;
            }
        }

        public void onWindowFocusChanged(boolean z) {
            this.mCallback.onWindowFocusChanged(z);
            Iterator it = ApplicationStatus.sWindowFocusListeners.iterator();
            while (it.hasNext()) {
                ((WindowFocusChangedListener) ZeusTransformUtils.preCheckCast(it.next(), WindowFocusChangedListener.class, "com.byted.broadcast.lite")).onWindowFocusChanged(this.mActivity, z);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface WindowFocusChangedListener {
        void onWindowFocusChanged(Activity activity, boolean z);
    }

    private ApplicationStatus() {
    }

    static /* synthetic */ Activity access$102(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        sActivity = activity2;
        return activity2;
    }

    static /* synthetic */ void access$200(Activity activity, int i) {
        onStateChange((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), i);
    }

    static /* synthetic */ ApplicationStateListener access$402(ApplicationStateListener applicationStateListener) {
        ApplicationStateListener applicationStateListener2 = (ApplicationStateListener) ZeusTransformUtils.wrapperContextForParams(applicationStateListener, ApplicationStateListener.class, "com.byted.broadcast.lite");
        sNativeApplicationStateListener = applicationStateListener2;
        return applicationStateListener2;
    }

    public static void destroyForJUnitTests() {
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            sApplicationStateListeners.clear();
            sGeneralActivityStateListeners.clear();
            map.clear();
            sWindowFocusListeners.clear();
            sCurrentApplicationState = 0;
            sActivity = null;
            sNativeApplicationStateListener = null;
        }
    }

    private static int determineApplicationStateLocked() {
        Iterator<ActivityInfo> it = sActivityInfo.values().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            int status = ((ActivityInfo) ZeusTransformUtils.preCheckCast(it.next(), ActivityInfo.class, "com.byted.broadcast.lite")).getStatus();
            if (status != 4 && status != 5 && status != 6) {
                return 1;
            }
            if (status == 4) {
                z = true;
            } else if (status == 5) {
                z2 = true;
            }
        }
        if (z) {
            return 2;
        }
        return z2 ? 3 : 4;
    }

    public static Activity getLastTrackedFocusedActivity() {
        return sActivity;
    }

    public static List<Activity> getRunningActivities() {
        ArrayList arrayList;
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            arrayList = new ArrayList(map.keySet());
        }
        return arrayList;
    }

    public static int getStateForActivity(Activity activity) {
        ActivityInfo activityInfo;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (activityInfo = (ActivityInfo) ZeusTransformUtils.preCheckCast(sActivityInfo.get(activity2), ActivityInfo.class, "com.byted.broadcast.lite")) == null) {
            return 6;
        }
        return activityInfo.getStatus();
    }

    public static int getStateForApplication() {
        int i;
        synchronized (sActivityInfo) {
            i = sCurrentApplicationState;
        }
        return i;
    }

    public static boolean hasVisibleActivities() {
        int stateForApplication = getStateForApplication();
        return stateForApplication == 1 || stateForApplication == 2;
    }

    public static void initialize(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        synchronized (sActivityInfo) {
            sCurrentApplicationState = 4;
        }
        registerWindowFocusChangedListener(new WindowFocusChangedListener() { // from class: com.ttnet.org.chromium.base.ApplicationStatus.1
            @Override // com.ttnet.org.chromium.base.ApplicationStatus.WindowFocusChangedListener
            public void onWindowFocusChanged(Activity activity, boolean z) {
                int stateForActivity;
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                if (!z || activity2 == ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ApplicationStatus.sActivity, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) || (stateForActivity = ApplicationStatus.getStateForActivity(activity2)) == 6 || stateForActivity == 5) {
                    return;
                }
            }
        });
        application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ttnet.org.chromium.base.ApplicationStatus.2
            static final /* synthetic */ boolean $assertionsDisabled = false;

            private void checkCallback(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                if (BuildConfig.DCHECK_IS_ON) {
                    ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getCallback().getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 1);
                ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setCallback((Window.Callback) ZeusTransformUtils.preCheckCast(Proxy.newProxyInstance(Window.Callback.class.getClassLoader(), new Class[]{Window.Callback.class}, new WindowCallbackProxy(activity2, ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getCallback())), Window.Callback.class, "com.byted.broadcast.lite"));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 6);
                checkCallback(activity2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 4);
                checkCallback(activity2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 3);
                checkCallback(activity2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                checkCallback((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 2);
                checkCallback(activity2);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                ApplicationStatus.access$200(activity2, 5);
                checkCallback(activity2);
            }
        });
    }

    public static boolean isEveryActivityDestroyed() {
        return sActivityInfo.isEmpty();
    }

    public static boolean isInitialized() {
        boolean z;
        synchronized (sActivityInfo) {
            z = sCurrentApplicationState != 0;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnApplicationStateChange(int i);

    private static void onStateChange(Activity activity, int i) {
        ActivityInfo activityInfo;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            throw new IllegalArgumentException("null activity is not supported");
        }
        if (sActivity == null || i == 1 || i == 3 || i == 2) {
            sActivity = activity2;
        }
        int stateForApplication = getStateForApplication();
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            if (!map.containsKey(activity2)) {
                map.put(activity2, new ActivityInfo());
            }
            activityInfo = (ActivityInfo) ZeusTransformUtils.preCheckCast(map.get(activity2), ActivityInfo.class, "com.byted.broadcast.lite");
            activityInfo.setStatus(i);
            if (i == 6) {
                map.remove(activity2);
                if (activity2 == sActivity) {
                    sActivity = null;
                }
            }
            sCurrentApplicationState = determineApplicationStateLocked();
        }
        Iterator<ActivityStateListener> it = activityInfo.getListeners().iterator();
        while (it.hasNext()) {
            ((ActivityStateListener) ZeusTransformUtils.preCheckCast(it.next(), ActivityStateListener.class, "com.byted.broadcast.lite")).onActivityStateChange(activity2, i);
        }
        Iterator<ActivityStateListener> it2 = sGeneralActivityStateListeners.iterator();
        while (it2.hasNext()) {
            ((ActivityStateListener) ZeusTransformUtils.preCheckCast(it2.next(), ActivityStateListener.class, "com.byted.broadcast.lite")).onActivityStateChange(activity2, i);
        }
        int stateForApplication2 = getStateForApplication();
        if (stateForApplication2 != stateForApplication) {
            Iterator<ApplicationStateListener> it3 = sApplicationStateListeners.iterator();
            while (it3.hasNext()) {
                ((ApplicationStateListener) ZeusTransformUtils.preCheckCast(it3.next(), ApplicationStateListener.class, "com.byted.broadcast.lite")).onApplicationStateChange(stateForApplication2);
            }
        }
    }

    public static void onStateChangeForTesting(Activity activity, int i) {
        onStateChange((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), i);
    }

    public static void registerApplicationStateListener(ApplicationStateListener applicationStateListener) {
        sApplicationStateListeners.addObserver((ApplicationStateListener) ZeusTransformUtils.wrapperContextForParams(applicationStateListener, ApplicationStateListener.class, "com.byted.broadcast.lite"));
    }

    public static void registerStateListenerForActivity(ActivityStateListener activityStateListener, Activity activity) {
        ((ActivityInfo) ZeusTransformUtils.preCheckCast(sActivityInfo.get((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")), ActivityInfo.class, "com.byted.broadcast.lite")).getListeners().addObserver((ActivityStateListener) ZeusTransformUtils.wrapperContextForParams(activityStateListener, ActivityStateListener.class, "com.byted.broadcast.lite"));
    }

    public static void registerStateListenerForAllActivities(ActivityStateListener activityStateListener) {
        sGeneralActivityStateListeners.addObserver((ActivityStateListener) ZeusTransformUtils.wrapperContextForParams(activityStateListener, ActivityStateListener.class, "com.byted.broadcast.lite"));
    }

    private static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ttnet.org.chromium.base.ApplicationStatus.3
            @Override // java.lang.Runnable
            public void run() {
                if (ApplicationStatus.sNativeApplicationStateListener != null) {
                    return;
                }
                ApplicationStatus.access$402(new ApplicationStateListener() { // from class: com.ttnet.org.chromium.base.ApplicationStatus.3.1
                    @Override // com.ttnet.org.chromium.base.ApplicationStatus.ApplicationStateListener
                    public void onApplicationStateChange(int i) {
                        ApplicationStatus.nativeOnApplicationStateChange(i);
                    }
                });
                ApplicationStatus.registerApplicationStateListener(ApplicationStatus.sNativeApplicationStateListener);
            }
        });
    }

    public static void registerWindowFocusChangedListener(WindowFocusChangedListener windowFocusChangedListener) {
        sWindowFocusListeners.addObserver((WindowFocusChangedListener) ZeusTransformUtils.wrapperContextForParams(windowFocusChangedListener, WindowFocusChangedListener.class, "com.byted.broadcast.lite"));
    }

    public static void unregisterActivityStateListener(ActivityStateListener activityStateListener) {
        ActivityStateListener activityStateListener2 = (ActivityStateListener) ZeusTransformUtils.wrapperContextForParams(activityStateListener, ActivityStateListener.class, "com.byted.broadcast.lite");
        sGeneralActivityStateListeners.removeObserver(activityStateListener2);
        Map<Activity, ActivityInfo> map = sActivityInfo;
        synchronized (map) {
            Iterator<ActivityInfo> it = map.values().iterator();
            while (it.hasNext()) {
                ((ActivityInfo) ZeusTransformUtils.preCheckCast(it.next(), ActivityInfo.class, "com.byted.broadcast.lite")).getListeners().removeObserver(activityStateListener2);
            }
        }
    }

    public static void unregisterApplicationStateListener(ApplicationStateListener applicationStateListener) {
        sApplicationStateListeners.removeObserver((ApplicationStateListener) ZeusTransformUtils.wrapperContextForParams(applicationStateListener, ApplicationStateListener.class, "com.byted.broadcast.lite"));
    }

    public static void unregisterWindowFocusChangedListener(WindowFocusChangedListener windowFocusChangedListener) {
        sWindowFocusListeners.removeObserver((WindowFocusChangedListener) ZeusTransformUtils.wrapperContextForParams(windowFocusChangedListener, WindowFocusChangedListener.class, "com.byted.broadcast.lite"));
    }
}
