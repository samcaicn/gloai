package android.os;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TheiaManagerExtImpl implements ITheiaManagerExt {
    private static final int INDEX_OF_EVENTTYPE = 2;
    private static final int INDEX_OF_PACKAGENAME = 0;
    private static final int INDEX_OF_PACKAGEVERSION = 1;
    private static final String KEY_DEAD_MOMENT = "deadMoment";
    private static final String KEY_LOG_INFO = "logInfo";
    private static final String KEY_LOG_TYPE = "logType";
    private static final String KEY_PACKAGE_NAME = "packageName";
    private static final String KEY_PID = "pid";
    private static final String KEY_UID = "uid";
    private static final String NO_SHOW_OTA_VERSION = "NA";
    private static final String SHUTDOWN_ACTION_PROPERTY = "sys.shutdown.requested";
    public static final String THEIA_STAMP_EVENTID = "010106";
    private static final String VALUE_ANR_EVENT = "ApplicationFGAnr";
    private static final String VALUE_CRASH_EVENT = "ApplicationFGCrash";
    private static List<String> sTransitionTimeoutIgnoreList = Arrays.asList("android.cts.install", "com.android.permissioncontroller");
    private static TheiaManager sTheiaManager = TheiaManager.getInstance();
    private static TheiaBfsEvent sTheiaBfsEvent = TheiaBfsEvent.getInstance();
    private static volatile TheiaManagerExtImpl sInstance = null;
    private volatile Context mContext = null;
    private volatile KeyguardManager mKeyguardManager = null;
    private volatile PowerManager mPowerManager = null;
    private Object mConfigLock = new Object();
    private volatile Map<Long, TheiaEventState> mTheiaEventStateMap = new HashMap();
    private volatile long mCurrentVersionId = 0;
    private ArrayMap<TheiaEventInfo, Long> mTheiaEventUploadTime = new ArrayMap<>();
    private ArrayList<Long> mAnrEventRecordStampList = new ArrayList<>(Arrays.asList(1538L, 1794L, 3L));
    private ArrayList<Long> mCrashEventRecordStampList = new ArrayList<>(Arrays.asList(1537L, 1793L));

    public TheiaManagerExtImpl(Object base) {
    }

    public static TheiaManagerExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (TheiaManagerExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new TheiaManagerExtImpl(base);
                }
            }
        }
        if (sInstance.mContext == null && base != null && (base instanceof Context)) {
            sInstance.mContext = (Context) base;
        }
        return sInstance;
    }

    public void analysisInputEvent(Context context, String eventString, String allow) {
        sTheiaBfsEvent.analysisInputEvent(eventString, allow);
    }

    public void setKeyEvents(boolean interactive, int keyCode, String bfsFaultDefault) {
        sTheiaBfsEvent.setKeyEvents(interactive, keyCode, bfsFaultDefault);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:44:0x0124
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public boolean sendEvent(long r16, long r18, int r20, int r21, long r22, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.TheiaManagerExtImpl.sendEvent(long, long, int, int, long, java.lang.String):boolean");
    }

    public boolean sendEventToGaia(long theiaID, long timeStamp, int pid, int uid, String extraInfo) {
        synchronized (this.mConfigLock) {
            try {
                TheiaEventState eventState = this.mTheiaEventStateMap.get(Long.valueOf(theiaID));
                try {
                    Log.d("ITheiaManagerExt", "[sendEvent] " + eventState + " versionId:" + this.mCurrentVersionId + " INCREMENTAL:" + Build.VERSION.INCREMENTAL);
                    if (eventState == null) {
                        Log.e("ITheiaManagerExt", "[sendEvent] the configuartion is not initial or the configuartion is not contain " + theiaID);
                        return false;
                    }
                    if (!eventState.isEnable()) {
                        Log.w("ITheiaManagerExt", "[sendEvent] the event state is disable: " + theiaID);
                        return false;
                    }
                    if ((this.mAnrEventRecordStampList.contains(Long.valueOf(theiaID)) || this.mCrashEventRecordStampList.contains(Long.valueOf(theiaID))) && !TextUtils.isEmpty(extraInfo)) {
                        recordAnrOrCrashEventStamp(theiaID, timeStamp, pid, uid, eventState.getLogType(), extraInfo);
                    }
                    TheiaEventInfo event = new TheiaEventInfo(theiaID, timeStamp, pid, uid, new TheiaLogInfo(eventState.getLogType()), extraInfo);
                    if (checkEventReportedFrequent(event, eventState.getReportFreq())) {
                        Log.w("ITheiaManagerExt", "[sendEvent] " + event + " reported frequently, then we return.");
                        return false;
                    }
                    if (!checkEventReportedEnv(eventState)) {
                        Log.w("ITheiaManagerExt", "[sendEvent] the system condition mismatch, ignore the event: " + theiaID);
                        return false;
                    }
                    String logType = eventState.getName();
                    String[] extraInfoParsed = {"", "", ""};
                    parseExtraInfo(extraInfo, extraInfoParsed);
                    if (theiaID == 3) {
                        OplusFrameworkStatsLog.write(101440, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    } else if (theiaID == 1794) {
                        OplusFrameworkStatsLog.write(101441, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    } else if (theiaID == 1538) {
                        OplusFrameworkStatsLog.write(101442, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    } else if (theiaID == 1793) {
                        OplusFrameworkStatsLog.write(101443, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], extraInfoParsed[2], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    } else if (theiaID == 1537) {
                        OplusFrameworkStatsLog.write(101444, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], extraInfoParsed[2], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    } else if (theiaID == 4) {
                        OplusFrameworkStatsLog.write(101445, 20120, "CriticalLog", "Theia", timeStamp, logType, pid, uid, extraInfoParsed[0], extraInfoParsed[1], NO_SHOW_OTA_VERSION, ANDROID_VERSION);
                    }
                    return true;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public boolean checkEventState(long theiaID) {
        TheiaEventState eventState;
        synchronized (this.mConfigLock) {
            eventState = this.mTheiaEventStateMap.get(Long.valueOf(theiaID));
        }
        if (eventState == null) {
            Log.e("ITheiaManagerExt", "[checkEventState] the configuartion is not initial or the configuartion is not contain " + theiaID);
            return false;
        }
        if (!eventState.isEnable()) {
            Log.w("ITheiaManagerExt", "[checkEventState] the event state is disable: " + theiaID);
            return false;
        }
        return true;
    }

    public void updateNfwLogTypeIfNeeded(TheiaEventState eventState) {
        String aging = SystemProperties.get("persist.sys.agingtest", "0");
        if (!aging.equals("1")) {
            return;
        }
        long logtype = eventState.getLogType();
        long newType = logtype;
        long[] dumpsysLogs = {8, 16, 64, 4194304, 67108864, 134217728};
        for (int i = 0; i < dumpsysLogs.length; i++) {
            if ((dumpsysLogs[i] & logtype) != 0) {
                newType -= dumpsysLogs[i];
            }
        }
        eventState.updateLogTypeSate(newType);
        Log.d("ITheiaManagerExt", "[updateNfwLogTypeIfNeeded] updated logtype to " + newType + " for NFW");
    }

    public long getTheiaEventTypeWhenANR(String pkgName) {
        if (pkgName == null) {
            Log.e("ITheiaManagerExt", "getTheiaEventTypeWhenANR: invaild parament.");
            return -1L;
        }
        if (pkgName.equals("com.android.systemui")) {
            return 1794L;
        }
        if (pkgName.equals("com.android.launcher")) {
            return 1538L;
        }
        return 3L;
    }

    public long getTheiaEventTypeWhenAppCrash(String pkgName) {
        if (pkgName == null) {
            Log.e("ITheiaManagerExt", "getTheiaEventTypeWhenAppCrash: invaild parament.");
            return -1L;
        }
        if (pkgName.equals("com.android.systemui")) {
            return 1793L;
        }
        if (pkgName.equals("com.android.launcher")) {
            return 1537L;
        }
        return 5L;
    }

    private boolean checkEventReportedEnv(TheiaEventState eventState) {
        long checkCondition = eventState.getCondition();
        if ((1 & checkCondition) != 0 && isKeyguardLocked()) {
            Log.d("ITheiaManagerExt", "[checkEventReportedEnv] the keyguard is locked.");
            return false;
        }
        if ((2 & checkCondition) != 0 && isScreenOff()) {
            Log.d("ITheiaManagerExt", "[checkEventReportedEnv] the device is in an interactive state.");
            return false;
        }
        if ((4 & checkCondition) != 0 && isShuttingDown()) {
            Log.d("ITheiaManagerExt", "[checkEventReportedEnv] the system is shutting down.");
            return false;
        }
        return true;
    }

    private boolean checkEventReportedFrequent(TheiaEventInfo event, long reportReqThreshold) {
        synchronized (this.mConfigLock) {
            long eventId = event.getTheiaID();
            if (reportReqThreshold <= 0) {
                Log.w("ITheiaManagerExt", "[checkEventUploadFrequent] " + eventId + " is not supported.");
                return false;
            }
            long currentTime = SystemClock.uptimeMillis();
            if (this.mTheiaEventUploadTime.get(event) == null) {
                this.mTheiaEventUploadTime.put(event, Long.valueOf(currentTime));
                return false;
            }
            if (currentTime - this.mTheiaEventUploadTime.get(event).longValue() <= reportReqThreshold) {
                Log.w("ITheiaManagerExt", "[checkEventUploadFrequent] " + eventId + " is reported frequently.");
                return true;
            }
            this.mTheiaEventUploadTime.put(event, Long.valueOf(currentTime));
            return false;
        }
    }

    private void recordAnrOrCrashEventStamp(long eventId, long timeStamp, int pid, int uid, long logInfo, String extraInfo) {
        HashMap<String, String> logMap = new HashMap<>();
        int processNameIndex = extraInfo.indexOf("processName:");
        int packageVersionIndex = extraInfo.indexOf("packageVersion:");
        String packageName = extraInfo;
        if (processNameIndex != -1 && packageVersionIndex != -1) {
            packageName = extraInfo.substring("processName:".length() + processNameIndex, packageVersionIndex - 1);
        }
        Log.d("ITheiaManagerExt", "recordAnrOrCrashEventStamp: pnIndex: " + processNameIndex + " pkIndex: " + packageVersionIndex + " packageName: " + packageName);
        String logType = "";
        if (this.mAnrEventRecordStampList.contains(Long.valueOf(eventId))) {
            logType = VALUE_ANR_EVENT;
        } else if (this.mCrashEventRecordStampList.contains(Long.valueOf(eventId))) {
            logType = VALUE_CRASH_EVENT;
        }
        Log.d("ITheiaManagerExt", "recordAnrOrCrashEventStamp: logType: " + logType);
        logMap.put(KEY_LOG_TYPE, logType);
        logMap.put("pid", String.valueOf(pid));
        logMap.put("uid", String.valueOf(uid));
        logMap.put(KEY_LOG_INFO, String.valueOf(logInfo));
        logMap.put("packageName", packageName);
        logMap.put(KEY_DEAD_MOMENT, String.valueOf(timeStamp));
        OplusManager.onStamp(THEIA_STAMP_EVENTID, logMap);
    }

    public boolean isShuttingDown() {
        String shutdown = SystemProperties.get(SHUTDOWN_ACTION_PROPERTY, "");
        if (TextUtils.isEmpty(shutdown)) {
            return false;
        }
        Log.d("ITheiaManagerExt", "[isShuttingDown] reason:" + shutdown);
        return true;
    }

    public boolean isScreenOff() {
        if (this.mPowerManager == null) {
            checkServiceState();
            if (this.mPowerManager == null) {
                Log.w("ITheiaManagerExt", "[isScreenOff] Failed to get the service of power manager.");
                return true;
            }
        }
        return !this.mPowerManager.isInteractive();
    }

    public boolean isKeyguardLocked() {
        if (this.mKeyguardManager == null) {
            checkServiceState();
            if (this.mKeyguardManager == null) {
                Log.w("ITheiaManagerExt", "[isKeyguardLocked] Failed to get the service of keyguard manager.");
                return true;
            }
        }
        return this.mKeyguardManager.isKeyguardLocked();
    }

    private void checkServiceState() {
        if (this.mContext == null) {
            Log.w("ITheiaManagerExt", "[checkServiceState] context is null.");
            return;
        }
        if (this.mKeyguardManager == null) {
            this.mKeyguardManager = (KeyguardManager) this.mContext.getSystemService("keyguard");
        }
        if (this.mPowerManager == null) {
            this.mPowerManager = (PowerManager) this.mContext.getSystemService("power");
        }
    }

    private void parseExtraInfo(String extraInfo, String[] extraInfoParsed) {
        int processNameIndex = extraInfo.indexOf("processName:");
        int packageVersionIndex = extraInfo.indexOf("packageVersion:");
        int eventTypeIndex = extraInfo.indexOf("eventType:");
        String packageName = extraInfo;
        String packageVersion = "";
        String eventType = "";
        if (processNameIndex != -1 && packageVersionIndex != -1) {
            packageName = extraInfo.substring("processName:".length() + processNameIndex, packageVersionIndex - 1);
        } else if (processNameIndex != -1 && eventTypeIndex != -1) {
            packageName = extraInfo.substring("processName:".length() + processNameIndex, eventTypeIndex - 1);
        } else if (processNameIndex != -1) {
            packageName = extraInfo.substring("processName:".length() + processNameIndex);
        }
        if (packageVersionIndex != -1 && eventTypeIndex != -1) {
            packageVersion = extraInfo.substring("packageVersion:".length() + packageVersionIndex, eventTypeIndex - 1);
        } else if (packageVersionIndex != -1) {
            packageVersion = extraInfo.substring("packageVersion:".length() + packageVersionIndex);
        }
        if (eventTypeIndex != -1) {
            eventType = extraInfo.substring("eventType:".length() + eventTypeIndex);
        }
        extraInfoParsed[0] = packageName;
        extraInfoParsed[1] = packageVersion;
        extraInfoParsed[2] = eventType;
        Log.d("ITheiaManagerExt", "parseExtraInfo: pnIndex: " + processNameIndex + " pkIndex: " + packageVersionIndex + " packageName: " + packageName + " packageVersion: " + packageVersion + " eventType: " + eventType);
    }

    public void updateEventState(Map<Long, TheiaEventState> eventStateMap, long versionId) {
        synchronized (this.mConfigLock) {
            this.mTheiaEventStateMap = eventStateMap;
            this.mCurrentVersionId = versionId;
        }
    }
}
