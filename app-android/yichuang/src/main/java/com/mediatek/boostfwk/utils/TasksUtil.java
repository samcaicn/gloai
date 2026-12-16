package com.mediatek.boostfwk.utils;

import android.content.Context;
import android.os.Process;
import android.os.StrictMode;
import com.mediatek.boostfwk.info.ActivityInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public final class TasksUtil {
    public static final String BLINK_WEBVIEW_RENDER_NAME = "CrGpuMain";
    public static final String FLUTTER_CRITICAL_TASKS = "1.ui,1.raster,JNISurfacseTextu";
    public static final String FLUTTER_TASKS = "1.ui";
    private static final int STRICT_MODE_DETECT_THREAD_DISK_READ = 2;
    private static final String TAG = "TasksUtil";
    public static final String WEBVIEW_TASKS = "Chrome_InProcGp,Chrome_IOThread,hippy.js,CrGpuMain,AcquireImageThr";
    private static final String sAppBrandUI = "appbrand";
    private static final String sFlutterEngineName = "flutter_engine";
    private static final String sRenderThreadName = "RenderThread";
    private static final int[] CMDLINE_OUT = {ActivityInfo.PAGE_TYPE_AOSP_DESIGN_MULTI_FRAME};
    public static final String WEB_RENDER_NAME = "Chrome_InProcGp";
    private static final String[] sSpecialTaskList = {WEB_RENDER_NAME, "Chrome_IOThread", "hippy.js"};
    private static final String[] GAME_TASKS = {"UnityMain", "MainThread-UE4", "UnityChoreograp", "RHIThread"};
    private static final String[] GL_TASKS = {"GLThread"};
    public static final String[] GL_MAP_TASKS = {"GNaviMap-GL", "Tmcom-MapRender"};
    public static final String[] BLINK_WEBVIEW_PROCESS = {"gpu_process", "leged_process_", "privileged_process", "privilege_process"};
    public static final String FLUTTER_RENDER_TASKS = "JNISurfaceTextu";
    public static final String[] FLUTTER_RENDER_TASK = {FLUTTER_RENDER_TASKS};

    private TasksUtil() {
    }

    @Deprecated
    public static int findRenderTheadTid(int pid) {
        int rdTid = -1;
        String filePath = "/proc/" + pid + "/task";
        int[] pids = Process.getPids(filePath, new int[1024]);
        if (pids == null) {
            return -1;
        }
        int length = pids.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int tmpPid = pids[i];
            if (tmpPid < 0) {
                break;
            }
            String filePath2 = "/proc/" + pid + "/task/" + tmpPid + "/comm";
            String taskName = readCmdlineFromProcfs(filePath2);
            if (taskName == null || taskName.equals("") || !taskName.trim().equals(sRenderThreadName)) {
                i++;
            } else {
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLogd(TAG, "renderthread tid = " + tmpPid);
                }
                rdTid = tmpPid;
            }
        }
        if (Config.isBoostFwkLogEnable()) {
            LogUtil.mLogd("ScrollIdentify", "pid = " + pid + "render thread id = " + rdTid);
        }
        return rdTid;
    }

    @Deprecated
    public static int findFlutterRenderTidForPid() {
        int frTid = -1;
        int pid = Process.myPid();
        String filePath = "/proc/" + pid + "/task";
        int[] pids = Process.getPids(filePath, new int[1024]);
        if (pids == null) {
            return -1;
        }
        for (int tmpPid : pids) {
            if (tmpPid < 0) {
                break;
            }
            String filePath2 = "/proc/" + pid + "/task/" + tmpPid + "/comm";
            String taskName = readCmdlineFromProcfs(filePath2);
            if (taskName != null && !taskName.equals("")) {
                String tmp = taskName.trim();
                String[] strArr = FLUTTER_RENDER_TASK;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String task = strArr[i];
                    if (!tmp.equals(task)) {
                        i++;
                    } else {
                        if (LogUtil.DEBUG) {
                            LogUtil.mLogd(TAG, "findFlutterRenderTidForPid tid = " + tmpPid);
                        }
                        frTid = tmpPid;
                    }
                }
            }
            if (frTid > 0) {
                break;
            }
        }
        return frTid;
    }

    private static String readCmdlineFromProcfs(String filePath) {
        String[] cmdline = new String[1];
        if (!Process.readProcFile(filePath, CMDLINE_OUT, cmdline, null, null)) {
            return "";
        }
        return cmdline[0];
    }

    public static boolean isAppBrand() {
        String commName = Process.myProcessName();
        if (commName != null && commName.contains(sAppBrandUI)) {
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.mLogd(TAG, "This is app brand.");
                return true;
            }
            return true;
        }
        return false;
    }

    public static boolean isWebview(Map<String, Integer> threadInfo) {
        return containTaskOrNot(threadInfo, sSpecialTaskList, false) != null;
    }

    @Deprecated
    private static boolean hasCrossPlatformTaskV1() {
        int pid = Process.myPid();
        int crossPlatformCount = 0;
        String filePath = "/proc/" + pid + "/task";
        int[] pids = Process.getPids(filePath, new int[1024]);
        if (pids == null) {
            return false;
        }
        for (int tmpPid : pids) {
            if (tmpPid < 0) {
                break;
            }
            String filePath2 = "/proc/" + pid + "/task/" + tmpPid + "/comm";
            String taskName = readCmdlineFromProcfs(filePath2);
            if (taskName != null && !taskName.equals("")) {
                String[] strArr = sSpecialTaskList;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String spTaskName = strArr[i];
                        if (!taskName.trim().equals(spTaskName)) {
                            i++;
                        } else {
                            crossPlatformCount++;
                            break;
                        }
                    }
                }
            }
        }
        if (crossPlatformCount == 0) {
            return false;
        }
        return true;
    }

    public static boolean hasCompose(ClassLoader loader) {
        if (loader == null) {
            return false;
        }
        try {
            Class<?> cls = loader.loadClass("androidx.compose.ui.platform.AndroidComposeView");
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "------ hasCompose= " + loader + " " + cls);
            }
            return cls != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static String hasMapTask(Map<String, Integer> threadInfo) {
        List<String> task;
        if (threadInfo == null || (task = containTaskOrNot(threadInfo, GL_MAP_TASKS, true)) == null || task.isEmpty()) {
            return null;
        }
        return task.get(0);
    }

    public static Set<Thread> findProThreadInfo() {
        Map<Thread, StackTraceElement[]> allThreads = Thread.getAllStackTraces();
        Set<Thread> threads = allThreads.keySet();
        return threads;
    }

    public static boolean hasGLTask(Map<String, Integer> threadInfo) {
        return containTaskOrNot(threadInfo, GL_TASKS, true) != null;
    }

    public static Map<String, Integer> getCurProcThreadNameMap() {
        int pid = Process.myPid();
        String filePath = "/proc/" + pid + "/task";
        int[] pids = Process.getPids(filePath, new int[1024]);
        Map<String, Integer> idNMap = new HashMap<>(100);
        if (pids == null) {
            return idNMap;
        }
        for (int tmpPid : pids) {
            if (tmpPid < 0) {
                break;
            }
            String filePath2 = "/proc/" + pid + "/task/" + tmpPid + "/comm";
            String taskName = readCmdlineFromProcfs(filePath2);
            if (taskName != null && !taskName.equals("")) {
                idNMap.put(taskName.trim(), Integer.valueOf(tmpPid));
            }
        }
        return idNMap;
    }

    private static List<String> containTaskOrNot(Map<String, Integer> threadInfo, String[] taskList, boolean contain) {
        if (threadInfo == null || threadInfo.isEmpty() || taskList == null || taskList.length == 0) {
            return null;
        }
        List<String> result = new ArrayList<>(10);
        if (contain) {
            Set<String> theadNames = threadInfo.keySet();
            for (String tName : theadNames) {
                for (String str : taskList) {
                    if (tName.contains(str)) {
                        result.add(tName);
                    }
                }
            }
        } else {
            for (String taskName : taskList) {
                if (threadInfo.get(taskName) != null) {
                    result.add(taskName);
                }
            }
        }
        if (result.isEmpty()) {
            return null;
        }
        return result;
    }

    public static boolean containTask(int pid, String[] taskList, boolean contain) {
        int taskCount = 0;
        String filePath = "/proc/" + pid + "/task";
        int[] pids = Process.getPids(filePath, new int[1024]);
        if (pids == null) {
            return false;
        }
        for (int tmpPid : pids) {
            if (tmpPid < 0) {
                break;
            }
            String filePath2 = "/proc/" + pid + "/task/" + tmpPid + "/comm";
            String taskName = readCmdlineFromProcfs(filePath2);
            if (taskName != null && !taskName.equals("")) {
                for (String spTaskName : taskList) {
                    if ((contain && taskName.trim().contains(spTaskName)) || taskName.trim().equals(spTaskName)) {
                        taskCount++;
                        break;
                    }
                }
            }
        }
        if (taskCount == 0) {
            return false;
        }
        return true;
    }

    public static boolean isGameAPP(String packageName) {
        int pid = Process.myPid();
        return Util.isGameApp(packageName) || containTask(pid, GAME_TASKS, false);
    }

    public static boolean isFlutterApp(Context context) {
        Process.myPid();
        boolean isFlutter = false;
        File codeCacheDir = context.getCodeCacheDir();
        File[] fs = codeCacheDir.listFiles();
        if (fs != null && fs.length != 0) {
            for (File f : fs) {
                if (sFlutterEngineName.equals(f.getName())) {
                    if (Config.isBoostFwkLogEnable()) {
                        LogUtil.mLogd(TAG, "This is flutter.");
                    }
                    isFlutter = true;
                }
            }
        }
        return isFlutter;
    }

    public static boolean isAPPInStrictMode(String packageName) {
        StrictMode.ThreadPolicy policy;
        String mask;
        if (packageName == null || !packageName.contains("webview") || (policy = StrictMode.getThreadPolicy()) == null || (mask = policy.toString().replace("[StrictMode.ThreadPolicy; mask=", "").replace("]", "")) == null || mask == "") {
            return false;
        }
        boolean result = (Integer.parseInt(mask) & 2) != 0;
        if (Config.isBoostFwkLogEnable() && result) {
            LogUtil.mLogd(TAG, "This is app in strictmode -> " + packageName + " mask:" + mask);
        }
        return result;
    }
}
