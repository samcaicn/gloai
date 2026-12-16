package android.os;

import android.app.ActivityThread;
import android.app.OplusUxIconConstants;
import android.content.pm.ApplicationInfo;
import android.os.StrictMode;
import android.os.strictmode.BindServiceViolation;
import android.os.strictmode.BinderCallViolation;
import android.os.strictmode.ContentProviderViolation;
import android.os.strictmode.LongBinderCallViolation;
import android.os.strictmode.LongMonitorLockViolation;
import android.os.strictmode.LooperMsgViolation;
import android.os.strictmode.RegisterReceiverViolation;
import android.os.strictmode.SlowLooperMsgViolation;
import android.os.strictmode.Violation;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.oplus.view.JankManager;
import com.oplus.view.OplusWindowUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StrictModeExtImpl implements IStrictModeExt {
    private static final String ATTR_PACKAGE_NAME = "name";
    private static final String ATTR_POLICY_MASK = "mask";
    private static final String ATTR_SCENE_ID = "id";
    private static final String ATTR_WARNING_CLASS = "class";
    private static final String ATTR_WARNING_METHOD = "method";
    private static final String DETERIORATION_CONFIG_PATH = "/system/system_ext/etc/anti_deterioration_config.xml";
    private static final int FIX_ANTI_DETERIORATION_TYPE = 2;
    private static final int HEX_RADIX = 16;
    private static final String INVALID_SCENE_DES = "invalid_scene";
    private static final int MAX_OFFENSES_PER_LOOP_LOCALPERFMONITOR;
    private static final ArraySet<String> NEED_MONITOR_PACKAGES_LIST = new ArraySet<>();
    private static final long SLOW_DELIVERY_THRESHOLD_MS;
    private static final long SLOW_DISPATCH_THRESHOLD_MS;
    private static final String STRICTMODE_VIOLATIONS_TRACKER = "StrictModeViolations";
    private static final String TAG = "StrictMode";
    private static final String XML_PACKAGE_CONFIG = "package";
    private static final String XML_POLICY_CONFIG = "policy";
    private static final String XML_SCENE_CONFIG = "scene";
    private static final String XML_WARNING_CONFIG = "warning";
    private static boolean sIsAnimating;
    private static String sMonitorPkg;
    private static boolean sPerfMonitorEnable;
    private static boolean sStrictDebug;
    private AntiDeteriorationConfig mConfig = null;
    IStrictModeWrapper mStrictModeWrapper = null;

    static {
        NEED_MONITOR_PACKAGES_LIST.add("com.android.launcher");
        NEED_MONITOR_PACKAGES_LIST.add("com.android.systemui");
        NEED_MONITOR_PACKAGES_LIST.add("com.android.settings");
        NEED_MONITOR_PACKAGES_LIST.add("com.coloros.gallery3d");
        NEED_MONITOR_PACKAGES_LIST.add(OplusWindowUtils.PACKAGE_ASSISTANTSCREEN);
        NEED_MONITOR_PACKAGES_LIST.add("com.android.mms");
        NEED_MONITOR_PACKAGES_LIST.add(OplusUxIconConstants.IconLoader.COM_ANDROID_CONTACTS);
        MAX_OFFENSES_PER_LOOP_LOCALPERFMONITOR = SystemProperties.getInt("persist.sys.max.per.loop", 100);
        SLOW_DISPATCH_THRESHOLD_MS = SystemProperties.getLong("persist.sys.msg.dispatch.threshold", 100L);
        SLOW_DELIVERY_THRESHOLD_MS = SystemProperties.getLong("persist.sys.msg.delivery.threshold", 200L);
        sPerfMonitorEnable = SystemProperties.getBoolean("persist.sys.strictmode.LocalPerfMonitor", false);
        sStrictDebug = SystemProperties.getBoolean("persist.sys.strictmode.debug", false);
        sMonitorPkg = SystemProperties.get("persist.sys.strictmode.monitor.package", "");
        sIsAnimating = false;
    }

    public StrictModeExtImpl(Object base) {
    }

    public void initStrictModeExt(IStrictModeWrapper smw) {
        this.mStrictModeWrapper = smw;
    }

    public void detectRegisterReceiver(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectRegisterReceiver mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 256);
    }

    public void permitRegisterReceiver(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitRegisterReceiver mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 256);
    }

    public void detectBindService(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectBindService mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 512);
    }

    public void permitBindService(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitBindService mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 512);
    }

    public void detectContentProvider(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectContentProvider mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 1024);
    }

    public void permitContentProvider(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitContentProvider mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 1024);
    }

    public void detectLongBinderCall(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectLongBinderCall mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 16384);
    }

    public void permitLongBinderCall(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitLongBinderCall mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 16384);
    }

    public void detectBinderCall(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectBinderCall mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 2048);
    }

    public void permitBinderCall(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitBinderCall mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 2048);
    }

    public void detectSlowLooperMsg(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectSlowLooperMsg mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 8192);
    }

    public void permitSlowLooperMsg(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitSlowLooperMsg mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 8192);
    }

    public void detectLooperMsg(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectLooperMsg mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 4096);
    }

    public void permitLooperMsg(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitLooperMsg mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 4096);
    }

    public void detectLongMonitorLock(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "detectLongMonitorLock mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.enable(builder, 32768);
    }

    public void permitLongMonitorLock(StrictMode.ThreadPolicy.Builder builder) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "permitLongMonitorLock mStrictModeWrapper == null");
                return;
            }
            return;
        }
        this.mStrictModeWrapper.disable(builder, 32768);
    }

    private static boolean isSelfDevelopApp(ApplicationInfo ai) {
        if (ai == null) {
            return false;
        }
        String pkgName = ai.processName;
        return pkgName.startsWith("com.oplus.") || pkgName.startsWith("com.oppo.") || pkgName.startsWith("com.coloros.") || pkgName.startsWith("com.nearme.") || pkgName.startsWith("com.heytap.");
    }

    private static boolean isSpecialApp(ApplicationInfo ai) {
        if (ai == null) {
            return false;
        }
        String pkgName = ai.processName;
        return NEED_MONITOR_PACKAGES_LIST.contains(pkgName);
    }

    private static boolean isMonitorApp(ApplicationInfo ai) {
        if (ai == null) {
            return false;
        }
        String pkgName = ai.processName;
        return sMonitorPkg.equals(pkgName);
    }

    private boolean isMonitorScene() {
        int sence = JankManager.getInstance().getScene();
        int senceType = JankManager.getInstance().getSceneType();
        boolean isInAppScene = sence != -1 && senceType == 2;
        if (this.mConfig == null) {
            return isInAppScene;
        }
        boolean isSceneFitered = this.mConfig.getFilterScenes().contains(Integer.valueOf(sence));
        return isInAppScene && !isSceneFitered;
    }

    private boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public void setAnimating(boolean animating) {
        if (isMainThread()) {
            if (sStrictDebug) {
                Log.d(TAG, "setAnimating = " + animating);
            }
            sIsAnimating = animating;
        }
    }

    public boolean isAnimating() {
        if (!isMainThread()) {
            return false;
        }
        if (sStrictDebug) {
            Log.d(TAG, "isAnimating = " + sIsAnimating);
        }
        return isMonitorScene() && sIsAnimating;
    }

    public void onWriteToDisk() {
        if (!sPerfMonitorEnable) {
            if (sStrictDebug) {
                Log.d(TAG, "onWriteToDisk skip Quality");
            }
        } else {
            ActivityThread.currentActivityThread();
            String processName = ActivityThread.currentProcessName();
            Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,1,onWriteToDisk");
            writeAtomValue(1, 1, "strictmode", processName, "onWriteToDisk", false);
        }
    }

    public void onReadFromDisk() {
        if (!sPerfMonitorEnable) {
            if (sStrictDebug) {
                Log.d(TAG, "onReadFromDisk skip Quality");
            }
        } else {
            ActivityThread.currentActivityThread();
            String processName = ActivityThread.currentProcessName();
            Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,1,onReadFromDisk");
            writeAtomValue(1, 1, "strictmode", processName, "onReadFromDisk", false);
        }
    }

    public void onNetwork() {
        if (!sPerfMonitorEnable) {
            if (sStrictDebug) {
                Log.d(TAG, "onNetwork skip Quality");
            }
        } else {
            ActivityThread.currentActivityThread();
            String processName = ActivityThread.currentProcessName();
            Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,2,onNetwork");
            writeAtomValue(1, 2, "strictmode", processName, "onNetwork", false);
        }
    }

    public void onRegisterReceiver() {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onRegisterReceiver mStrictModeWrapper == null");
                return;
            }
            return;
        }
        if ((this.mStrictModeWrapper.getThreadPolicyMask() & 256) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
            return;
        }
        if (sPerfMonitorEnable && !isAnimating()) {
            if (sStrictDebug) {
                Log.d(TAG, "onRegisterReceiver skip not Animating");
                return;
            }
            return;
        }
        RegisterReceiverViolation violation = new RegisterReceiverViolation();
        if (isMatchIgnoredWarning(violation)) {
            return;
        }
        this.mStrictModeWrapper.startHandlingViolationException(violation);
        ActivityThread.currentActivityThread();
        String processName = ActivityThread.currentProcessName();
        Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,4,onRegisterReceiver");
        writeAtomValue(1, 4, "strictmode", processName, "onRegisterReceiver", false);
    }

    public void onBindService() {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onBindService mStrictModeWrapper == null");
                return;
            }
            return;
        }
        if ((this.mStrictModeWrapper.getThreadPolicyMask() & 512) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
            return;
        }
        if (sPerfMonitorEnable && !isAnimating()) {
            if (sStrictDebug) {
                Log.d(TAG, "onBindService skip not Animating");
                return;
            }
            return;
        }
        BindServiceViolation violation = new BindServiceViolation();
        if (isMatchIgnoredWarning(violation)) {
            return;
        }
        this.mStrictModeWrapper.startHandlingViolationException(violation);
        ActivityThread.currentActivityThread();
        String processName = ActivityThread.currentProcessName();
        Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,8,onBindService");
        writeAtomValue(1, 8, "strictmode", processName, "onBindService", false);
    }

    public void onContentProvider() {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onContentProvider mStrictModeWrapper == null");
                return;
            }
            return;
        }
        if ((this.mStrictModeWrapper.getThreadPolicyMask() & 1024) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
            return;
        }
        if (sPerfMonitorEnable && !isAnimating()) {
            if (sStrictDebug) {
                Log.d(TAG, "onContentProvider skip not Animating");
                return;
            }
            return;
        }
        ContentProviderViolation violation = new ContentProviderViolation();
        if (isMatchIgnoredWarning(violation)) {
            return;
        }
        this.mStrictModeWrapper.startHandlingViolationException(violation);
        ActivityThread.currentActivityThread();
        String processName = ActivityThread.currentProcessName();
        Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,16,onContentProvider");
        writeAtomValue(1, 16, "strictmode", processName, "onContentProvider", false);
    }

    public void onLongBinderCall(String msg) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onLongBinderCall mStrictModeWrapper == null");
            }
        } else {
            if ((this.mStrictModeWrapper.getThreadPolicyMask() & 16384) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
                return;
            }
            if (sPerfMonitorEnable && !isAnimating()) {
                if (sStrictDebug) {
                    Log.d(TAG, "onLongBinderCall skip not Animating");
                }
            } else {
                this.mStrictModeWrapper.startHandlingViolationException(new LongBinderCallViolation(msg));
                ActivityThread.currentActivityThread();
                String processName = ActivityThread.currentProcessName();
                Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,32," + msg);
                writeAtomValue(1, 32, "strictmode", processName, msg, true);
            }
        }
    }

    public void onBinderCall() {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onBinderCall mStrictModeWrapper == null");
                return;
            }
            return;
        }
        if ((this.mStrictModeWrapper.getThreadPolicyMask() & 2048) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
            return;
        }
        if (sPerfMonitorEnable && !isAnimating()) {
            if (sStrictDebug) {
                Log.d(TAG, "onBinderCall skip not Animating");
                return;
            }
            return;
        }
        BinderCallViolation violation = new BinderCallViolation();
        if (isMatchIgnoredWarning(violation)) {
            return;
        }
        this.mStrictModeWrapper.startHandlingViolationException(violation);
        ActivityThread.currentActivityThread();
        String processName = ActivityThread.currentProcessName();
        Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,512,onBinderCall");
        writeAtomValue(1, 512, "strictmode", processName, "onBinderCall", false);
    }

    public void onSlowLooperMsg(String msg) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onSlowLooperMsg mStrictModeWrapper == null");
            }
        } else {
            if ((this.mStrictModeWrapper.getThreadPolicyMask() & 8192) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
                return;
            }
            if (sPerfMonitorEnable && !isAnimating()) {
                if (sStrictDebug) {
                    Log.d(TAG, "onSlowLooperMsg skip not Animating");
                }
            } else {
                this.mStrictModeWrapper.startHandlingViolationException(new SlowLooperMsgViolation(msg));
                ActivityThread.currentActivityThread();
                String processName = ActivityThread.currentProcessName();
                Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,64," + msg);
                writeAtomValue(1, 64, "strictmode", processName, msg, true);
            }
        }
    }

    public void onLooperMsg(String msg) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onLooperMsg mStrictModeWrapper == null");
            }
        } else {
            if ((this.mStrictModeWrapper.getThreadPolicyMask() & 4096) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
                return;
            }
            if (sPerfMonitorEnable && !isAnimating()) {
                if (sStrictDebug) {
                    Log.d(TAG, "onLooperMsg skip not Animating");
                }
            } else {
                this.mStrictModeWrapper.startHandlingViolationException(new LooperMsgViolation(msg));
                ActivityThread.currentActivityThread();
                String processName = ActivityThread.currentProcessName();
                Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,256," + msg);
                writeAtomValue(1, 256, "strictmode", processName, msg, false);
            }
        }
    }

    public void onLongMonitorLock(String msg) {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "onLongMonitorLock mStrictModeWrapper == null");
            }
        } else {
            if ((this.mStrictModeWrapper.getThreadPolicyMask() & 32768) == 0 || this.mStrictModeWrapper.tooManyViolationsThisLoop()) {
                return;
            }
            if (sPerfMonitorEnable && !isAnimating()) {
                if (sStrictDebug) {
                    Log.d(TAG, "onLongMonitorLock skip not Animating");
                }
            } else {
                this.mStrictModeWrapper.startHandlingViolationException(new LongMonitorLockViolation(msg));
                ActivityThread.currentActivityThread();
                String processName = ActivityThread.currentProcessName();
                Log.p("Quality", "local:strictmode," + processName + "," + getSceneDescription() + ",1,128," + msg);
                writeAtomValue(1, 128, "strictmode", processName, msg, true);
            }
        }
    }

    public void setMonitorSettings(StrictMode.ThreadPolicy.Builder builder, ApplicationInfo ai) {
        if (sStrictDebug) {
            Log.d(TAG, "initThreadDefaults " + ai);
        }
        if (sPerfMonitorEnable) {
            if (!isSpecialApp(ai) && !isMonitorApp(ai)) {
                return;
            }
            readConfigIfAvailable(DETERIORATION_CONFIG_PATH, ai.processName);
            if (this.mConfig == null) {
                builder.permitAll();
                builder.detectDiskReads();
                builder.detectDiskWrites();
                builder.detectNetwork();
                builder.penaltyLog();
                builder.detectCustomSlowCalls();
                detectRegisterReceiver(builder);
                detectBindService(builder);
                detectContentProvider(builder);
                detectBinderCall(builder);
                detectLooperMsg(builder);
                detectSlowLooperMsg(builder);
                detectLongBinderCall(builder);
                detectLongMonitorLock(builder);
            }
            Looper.getMainLooper().setSlowLogThresholdMs(SLOW_DISPATCH_THRESHOLD_MS, SLOW_DELIVERY_THRESHOLD_MS);
        }
    }

    public int getXmlPolicyMask() {
        if (!sPerfMonitorEnable || this.mConfig == null) {
            if (sStrictDebug) {
                Log.d(TAG, "getXmlPolicyMask skip not enable");
                return 0;
            }
            return 0;
        }
        return this.mConfig.getPolicyMask();
    }

    public String getSceneDescription() {
        int sceneId = JankManager.getInstance().getScene();
        String sceneDes = JankManager.getInstance().getSceneDescription();
        if (sStrictDebug) {
            Log.d(TAG, "current scene " + sceneId + ":" + sceneDes);
        }
        if (sceneId == -1) {
            return INVALID_SCENE_DES;
        }
        return sceneDes;
    }

    public boolean isCustomSlowCallEnable() {
        if (this.mStrictModeWrapper == null) {
            if (sStrictDebug) {
                Log.d(TAG, "call isCustomSlowCallEnable");
                return false;
            }
            return false;
        }
        return this.mStrictModeWrapper.isCustomSlowCallEnable();
    }

    public boolean isMatchIgnoredWarning(Violation e) {
        int i = 0;
        if (!sPerfMonitorEnable) {
            if (sStrictDebug) {
                Log.d(TAG, "isMatchIgnoredWarning skip not enable");
            }
            return false;
        }
        boolean isMatched = false;
        if (this.mConfig != null && !this.mConfig.getFilterClassMethods().isEmpty()) {
            Set<Pair<String, String>> filterClassMethods = this.mConfig.getFilterClassMethods();
            StackTraceElement[] stackTrace = e.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                final StackTraceElement ste = stackTrace[i];
                isMatched = filterClassMethods.stream().anyMatch(new Predicate() { // from class: android.os.StrictModeExtImpl$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return StrictModeExtImpl.lambda$isMatchIgnoredWarning$0(ste, (Pair) obj);
                    }
                });
                if (!isMatched) {
                    i++;
                } else if (sStrictDebug) {
                    Log.d(TAG, "isMatchIgnoredWarning: " + ste.toString() + " filtered");
                }
            }
        }
        return isMatched;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$isMatchIgnoredWarning$0(StackTraceElement ste, Pair s) {
        return ste.getClassName().equals(s.first) && ste.getMethodName().equals(s.second);
    }

    public static void writeAtomValue(int reporttype, int scenetype, String scene, String packagename, String content, boolean issystrace) {
        if (!sPerfMonitorEnable) {
            if (sStrictDebug) {
                Log.d(TAG, "writeAtomValue skip not enable");
                return;
            }
            return;
        }
        Trace.asyncTraceForTrackBegin(8L, STRICTMODE_VIOLATIONS_TRACKER, "Violation_" + scenetype, scenetype);
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(100071);
        builder.writeLong(System.currentTimeMillis());
        builder.writeInt(reporttype);
        builder.writeInt(2);
        builder.writeString(scene);
        builder.writeString(packagename);
        builder.writeString(content);
        builder.writeBoolean(issystrace);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
        Trace.asyncTraceForTrackEnd(8L, STRICTMODE_VIOLATIONS_TRACKER, scenetype);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class AntiDeteriorationConfig {
        private Set<Pair<String, String>> mFilterClassMethods;
        private ArraySet<Integer> mFilterScenes;
        private String mName;
        private int mPolicyMask;

        private AntiDeteriorationConfig() {
            this.mFilterScenes = new ArraySet<>();
            this.mFilterClassMethods = new HashSet();
        }

        public ArraySet<Integer> getFilterScenes() {
            return this.mFilterScenes;
        }

        public void addFilterScene(int id) {
            this.mFilterScenes.add(Integer.valueOf(id));
        }

        public Set<Pair<String, String>> getFilterClassMethods() {
            return this.mFilterClassMethods;
        }

        public void addFilterClassMethod(String clazz, String method) {
            this.mFilterClassMethods.add(new Pair<>(clazz, method));
        }

        public String getName() {
            return this.mName;
        }

        public void setName(String name) {
            this.mName = name;
        }

        public int getPolicyMask() {
            return this.mPolicyMask;
        }

        public void setPolicyMask(int mask) {
            this.mPolicyMask = mask;
        }

        public void clear() {
            this.mName = null;
            this.mPolicyMask = 0;
            this.mFilterScenes.clear();
            this.mFilterClassMethods.clear();
        }
    }

    private void readConfigIfAvailable(String path, String processName) {
        StringBuilder sb;
        File file = new File(path);
        if (!file.exists()) {
            return;
        }
        InputStream stream = null;
        try {
            try {
                stream = new BufferedInputStream(new FileInputStream(file));
                xmlParse(stream, processName);
                try {
                    stream.close();
                } catch (IOException e) {
                    e = e;
                    sb = new StringBuilder();
                    Log.w(TAG, sb.append("config close fail due to ").append(e).toString());
                }
            } catch (IOException e2) {
                Log.w(TAG, "config read fail due to " + e2);
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException e3) {
                        e = e3;
                        sb = new StringBuilder();
                        Log.w(TAG, sb.append("config close fail due to ").append(e).toString());
                    }
                }
            }
        } catch (Throwable th) {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException e4) {
                    Log.w(TAG, "config close fail due to " + e4);
                }
            }
            throw th;
        }
    }

    private void xmlParse(InputStream stream, String processName) {
        int eventType;
        try {
            XmlPullParserFactory pullParserFactory = XmlPullParserFactory.newInstance();
            XmlPullParser pullParser = pullParserFactory.newPullParser();
            pullParser.setInput(stream, StandardCharsets.UTF_8.name());
            do {
                int next = pullParser.next();
                eventType = next;
                if (next == 2) {
                    break;
                }
            } while (eventType != 1);
            if (eventType != 2) {
                return;
            }
            if (this.mConfig == null) {
                this.mConfig = new AntiDeteriorationConfig();
            } else {
                this.mConfig.clear();
            }
            boolean isExitReading = false;
            boolean isPkgMatched = false;
            while (eventType != 1 && !isExitReading) {
                String parsedName = pullParser.getName();
                switch (eventType) {
                    case 2:
                        if ("package".equals(parsedName)) {
                            if (pullParser.getAttributeValue(null, "name").equals(processName)) {
                                isPkgMatched = true;
                            }
                        } else if (isPkgMatched && "policy".equals(parsedName)) {
                            int mask = Integer.parseInt(pullParser.getAttributeValue(null, ATTR_POLICY_MASK), 16);
                            this.mConfig.setPolicyMask(mask);
                        } else if (isPkgMatched && "scene".equals(parsedName)) {
                            int id = Integer.parseInt(pullParser.getAttributeValue(null, "id"));
                            this.mConfig.addFilterScene(id);
                        } else if (isPkgMatched && XML_WARNING_CONFIG.equals(parsedName)) {
                            this.mConfig.addFilterClassMethod(pullParser.getAttributeValue(null, ATTR_WARNING_CLASS), pullParser.getAttributeValue(null, ATTR_WARNING_METHOD));
                        }
                        eventType = pullParser.next();
                        break;
                    case 3:
                        if (isPkgMatched && "package".equals(parsedName)) {
                            this.mConfig.setName(processName);
                            isExitReading = true;
                        }
                        eventType = pullParser.next();
                        break;
                    default:
                        eventType = pullParser.next();
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "xml parse fail due to " + e);
            if (this.mConfig != null) {
                this.mConfig.clear();
            }
        }
    }
}
