package android.os;

import android.content.ComponentName;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusJankMonitor {
    private static final String TAG = "OplusJankMonitor";
    private static Method methodLogP = null;
    private static String OPLUS_FILED_NOT_USED = "OPLUS_FILED_NOT_USED";

    /* renamed from: -$$Nest$smisForegroundApp, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m144$$Nest$smisForegroundApp() {
        return isForegroundApp();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class LaunchTracker {
        private static final int INVALID_TIME = -1;
        private static final int INVALID_TRANSITION_TYPE = -1;
        private static volatile LaunchTracker sLaunchTracker = null;
        private OplusActivityLaunchInfo oplusActivityLaunchInfo = null;
        private String mMemoryShortComponentName = null;
        private int mMemoryPid = -1;
        private String mMemoryState = null;

        private LaunchTracker() {
        }

        public static LaunchTracker getInstance() {
            if (sLaunchTracker == null) {
                synchronized (LaunchTracker.class) {
                    if (sLaunchTracker == null) {
                        sLaunchTracker = new LaunchTracker();
                    }
                }
            }
            return sLaunchTracker;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public class OplusActivityLaunchInfo {
            ComponentName mComponentName;
            long mOplusCurrentTransitionStartTime;
            long mOplusLaunchType = -1;

            OplusActivityLaunchInfo(long time, ComponentName componentName) {
                this.mOplusCurrentTransitionStartTime = -1L;
                this.mComponentName = componentName;
                this.mOplusCurrentTransitionStartTime = time;
            }
        }

        public void appStartMemoryStateCapture(String shortComponentName, int pid, String memoryState) {
            this.mMemoryShortComponentName = shortComponentName;
            this.mMemoryPid = pid;
            this.mMemoryState = memoryState;
        }

        public synchronized void stopLaunchTrace(String shortComponentName, boolean launchedActivityProcessRunning, int pid, long timestamp, String launchedFromPackage, String stageInfo) {
            String memoryState;
            ComponentName componentName = ComponentName.unflattenFromString(shortComponentName);
            if (componentName != null && this.oplusActivityLaunchInfo != null) {
                long delay = timestamp - this.oplusActivityLaunchInfo.mOplusCurrentTransitionStartTime;
                if (delay > 0 && this.oplusActivityLaunchInfo.mOplusCurrentTransitionStartTime != -1 && this.oplusActivityLaunchInfo.mOplusLaunchType != -1) {
                    if (this.oplusActivityLaunchInfo.mComponentName.getPackageName().equals(componentName.getPackageName())) {
                        PerformanceManager.addTaskTrackPid(1, pid, true);
                        if (this.oplusActivityLaunchInfo.mOplusLaunchType != 3) {
                            adjustLaunchTypeIfNeed(componentName, launchedActivityProcessRunning);
                            String launchContent = "LaunchTime2.0: " + shortComponentName + " " + this.oplusActivityLaunchInfo.mOplusLaunchType + " " + delay + " " + launchedFromPackage + " " + stageInfo;
                            StringBuilder sb = new StringBuilder();
                            sb.append(launchContent);
                            String memoryState2 = OplusJankMonitor.OPLUS_FILED_NOT_USED;
                            if (shortComponentName.equals(this.mMemoryShortComponentName) && pid == this.mMemoryPid) {
                                sb.append(" ");
                                sb.append(this.mMemoryState);
                                String memoryState3 = this.mMemoryState;
                                memoryState = memoryState3;
                            } else {
                                memoryState = memoryState2;
                            }
                            OplusJankMonitor.logP("Quality", sb.toString());
                            OplusFrameworkStatsLog.write(100034, System.currentTimeMillis(), shortComponentName, this.oplusActivityLaunchInfo.mOplusLaunchType, delay, launchedFromPackage, stageInfo, memoryState, OplusJankMonitor.OPLUS_FILED_NOT_USED, pid);
                        }
                    }
                }
                this.oplusActivityLaunchInfo = null;
            }
        }

        public synchronized void startLaunchTrace(boolean processRunning, String shortComponentName, int pid, int resultCode) {
            ComponentName componentName = ComponentName.unflattenFromString(shortComponentName);
            if (componentName != null) {
                if (pid != 0) {
                    PerformanceManager.addTaskTrackPid(1, pid, false);
                }
                this.oplusActivityLaunchInfo = new OplusActivityLaunchInfo(SystemClock.uptimeMillis(), componentName);
                this.oplusActivityLaunchInfo.mOplusLaunchType = getLaunchTransitionType(processRunning, resultCode);
            }
        }

        public synchronized boolean forceUpdateTrace(boolean processRunning, String launchedActivityPkg, String lastLaunchedActivityPkg) {
            if (this.oplusActivityLaunchInfo != null && launchedActivityPkg != null && lastLaunchedActivityPkg != null && !processRunning && this.oplusActivityLaunchInfo.mOplusLaunchType > 0 && this.oplusActivityLaunchInfo.mOplusLaunchType != 1) {
                if (Objects.equals(launchedActivityPkg, lastLaunchedActivityPkg)) {
                    return true;
                }
            }
            return false;
        }

        private void adjustLaunchTypeIfNeed(ComponentName lastCP, boolean launchedActivityProcessRunning) {
            if (this.oplusActivityLaunchInfo == null || lastCP == null) {
                return;
            }
            ComponentName currCP = this.oplusActivityLaunchInfo.mComponentName;
            if (!currCP.getPackageName().equals(lastCP.getPackageName()) || currCP.getClassName().equals(lastCP.getClassName()) || launchedActivityProcessRunning) {
                return;
            }
            if (this.oplusActivityLaunchInfo.mOplusLaunchType == 3 || this.oplusActivityLaunchInfo.mOplusLaunchType == 2) {
                this.oplusActivityLaunchInfo.mOplusLaunchType = 1L;
            }
        }

        public void setLaunchStageTime(String packageName, long time, String type) {
            if (TextUtils.isEmpty(packageName) || !OplusJankMonitor.m144$$Nest$smisForegroundApp()) {
                return;
            }
            OplusJankMonitor.logP("Quality", type + " delay " + time + " " + packageName + " " + Process.myPid());
            OplusFrameworkStatsLog.write(100008, System.currentTimeMillis(), type, time, packageName, Process.myPid());
        }

        public void setLaunchStageTime(String packageName, long time, String className, int what) {
            String type = null;
            if (TextUtils.isEmpty(packageName) || !OplusJankMonitor.m144$$Nest$smisForegroundApp()) {
                return;
            }
            if (what == 110 && className.contains("android.app.ActivityThread$H")) {
                type = "ActivityThread: bindApplication";
            } else if (what == 159 && className.contains("android.app.ActivityThread$H")) {
                type = "ActivityThread: activityLifecycle";
            } else if (what == 0 && className.contains("android.view.Choreographer$FrameHandler")) {
                type = "ActivityThread: doFrame";
            }
            setLaunchStageTime(packageName, time, type);
        }

        private int getLaunchTransitionType(boolean currentTransitionProcessRunning, int startResult) {
            if (currentTransitionProcessRunning) {
                if (startResult == 0) {
                    return 2;
                }
                if (startResult == 2) {
                    return 3;
                }
                return -1;
            }
            if (startResult == 0 || startResult == 2) {
                return 1;
            }
            return -1;
        }
    }

    private static boolean isScreenOn() {
        int state = SystemProperties.getInt("debug.tracing.screen_state", 2);
        return state == 2;
    }

    private static boolean isForegroundApp() {
        int forepid = Process.myPid();
        return isScreenOn() && forepid == Process.myTid();
    }

    private static Object callDeclaredMethod(Object target, String clsName, String methodName, Class[] parameterTypes, Object[] args) {
        try {
            Class cls = Class.forName(clsName);
            Method method = cls.getDeclaredMethod(methodName, parameterTypes);
            method.setAccessible(true);
            Object result = method.invoke(target, args);
            return result;
        } catch (ClassNotFoundException e) {
            Log.i(TAG, "ClassNotFoundException : " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            Log.i(TAG, "NoSuchMethodException : " + e3.getMessage());
            e3.printStackTrace();
            return null;
        } catch (SecurityException e4) {
            e4.printStackTrace();
            return null;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logP(String tag, String content) {
        if (methodLogP == null) {
            try {
                Class cls = Class.forName("android.util.Log");
                methodLogP = cls.getDeclaredMethod("p", String.class, String.class);
                methodLogP.setAccessible(true);
            } catch (ClassNotFoundException e) {
                Log.i(TAG, "ClassNotFoundException : " + e.getMessage());
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                Log.i(TAG, "NoSuchMethodException : " + e2.getMessage());
                e2.printStackTrace();
            } catch (SecurityException e3) {
                e3.printStackTrace();
            }
        }
        if (methodLogP != null) {
            try {
                methodLogP.invoke(null, tag, content);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }
}
