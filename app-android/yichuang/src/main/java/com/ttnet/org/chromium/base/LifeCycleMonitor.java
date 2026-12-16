package com.ttnet.org.chromium.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.ttnet.org.chromium.base.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LifeCycleMonitor implements Application.ActivityLifecycleCallbacks {
    private static final int ENTER_BACKGROUND_DELAY_TIME = 30000;
    private static final String TAG = "LifeCycleMonitor";
    private static boolean mAppAlive;
    private static WeakHandler sHandler = new WeakHandler(Looper.getMainLooper(), new WeakHandler.IHandler() { // from class: com.ttnet.org.chromium.base.LifeCycleMonitor.1
        @Override // com.ttnet.org.chromium.base.WeakHandler.IHandler
        public void handleMsg(Message message) {
        }
    });
    private int mActivityCount;
    private AppStateListener mListener;
    private Runnable mRunnable = new Runnable() { // from class: com.ttnet.org.chromium.base.LifeCycleMonitor.2
        @Override // java.lang.Runnable
        public void run() {
            if (LifeCycleMonitor.mAppAlive) {
                boolean unused = LifeCycleMonitor.mAppAlive = false;
                if (LifeCycleMonitor.this.mListener != null) {
                    LifeCycleMonitor.this.mListener.onEnterToBackground();
                }
            }
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface AppStateListener {
        void onEnterToBackground();

        void onEnterToForeground();

        void onInstantEnterToBackground();

        void onInstantEnterToForeground();
    }

    public LifeCycleMonitor() {
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null) {
            mAppAlive = true;
        }
        this.mActivityCount = 0;
        List<Activity> allActivities = getAllActivities();
        if (allActivities != null) {
            this.mActivityCount = allActivities.size();
        }
    }

    public static Activity getActivity() {
        try {
            Class forName = ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite");
            Object invoke = forName.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = forName.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) ZeusTransformUtils.preCheckCast(declaredField.get(invoke), Map.class, "com.byted.broadcast.lite");
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls = obj.getClass();
                Field declaredField2 = cls.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) ZeusTransformUtils.preCheckCast(declaredField3.get(obj), Activity.class, "com.byted.broadcast.lite");
                }
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static List<Activity> getAllActivities() {
        ArrayList arrayList = new ArrayList();
        try {
            Class forName = ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite");
            Method declaredMethod = forName.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = forName.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) ZeusTransformUtils.preCheckCast(declaredField.get(invoke), Map.class, "com.byted.broadcast.lite");
            if (map == null) {
                return null;
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue();
                Field declaredField2 = value.getClass().getDeclaredField("activity");
                declaredField2.setAccessible(true);
                arrayList.add((Activity) ZeusTransformUtils.preCheckCast(declaredField2.get(value), Activity.class, "com.byted.broadcast.lite"));
            }
            return arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (mAppAlive) {
            sHandler.postDelayed(this.mRunnable, 30000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (!mAppAlive) {
            mAppAlive = true;
            AppStateListener appStateListener = this.mListener;
            if (appStateListener != null) {
                appStateListener.onEnterToForeground();
            }
        }
        sHandler.removeCallbacks(this.mRunnable);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        AppStateListener appStateListener;
        if (this.mActivityCount == 0 && (appStateListener = this.mListener) != null) {
            appStateListener.onInstantEnterToForeground();
        }
        this.mActivityCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AppStateListener appStateListener;
        int i = this.mActivityCount - 1;
        this.mActivityCount = i;
        if (i != 0 || (appStateListener = this.mListener) == null) {
            return;
        }
        appStateListener.onInstantEnterToBackground();
    }

    public void setAppStateChangedListener(AppStateListener appStateListener) {
        this.mListener = (AppStateListener) ZeusTransformUtils.wrapperContextForParams(appStateListener, AppStateListener.class, "com.byted.broadcast.lite");
    }
}
