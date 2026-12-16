package android.os;

import android.os.SystemProperties;
import android.util.Slog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnrLogEnhancementHelperImpl implements IAnrLogEnhancementHelperExt {
    private static final int COMMIT_DRAW_PENDING = 2;
    private static final int DRAW_PENDING = 1;
    private static final int HAS_DRAWN = 4;
    private static final long LEVEL_DOUBLE = 2;
    private static final long LEVEL_QUADRUPLE = 4;
    private static final int MAX_FILE_COUNT = 10;
    private static final long MIN_DUMP_TIME_INTERVAL = 5000;
    private static final int NO_SURFACE = 0;
    private static final int READY_TO_SHOW = 3;
    private static final String RUS_CONFIG_PATH = "/system/system_ext/etc/sys_stability_binder_config.xml";
    private static final String RUS_CONFIG_SWITCH = "AnrLogEnhancementHelperDcsSwitch";
    private static final String RUS_CONFIG_THRESHOLD = "AnrLogEnhancementHelperThresholdMs";
    private static final String TAG = "AnrLogEnhancementHelperImpl";
    private static boolean sAnrLogEnhancementHelperDcsSwitch;
    private static long sAnrLogEnhancementHelperThresholdMs;
    private static long sDefaultTimeout;
    private static long sLastDumpTime;
    private static final String LOGKIT_ON = "persist.sys.assert.panic";
    private static final SystemProperties.Handle LOGKIT_ON_HANDLE = SystemProperties.find(LOGKIT_ON);
    private static volatile AnrLogEnhancementHelperImpl sInstance = null;
    private static boolean sIsLogAlwaysOn = SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
    private static long sDebugTime = SystemProperties.getLong("sys.log.anr.debug.time", 0);

    static {
        sDefaultTimeout = sDebugTime > 0 ? sDebugTime : 500L;
        sLastDumpTime = 0L;
        sAnrLogEnhancementHelperThresholdMs = 500L;
        sAnrLogEnhancementHelperDcsSwitch = true;
    }

    public AnrLogEnhancementHelperImpl(Object base) {
        xmlRead(RUS_CONFIG_PATH);
        sDefaultTimeout = sAnrLogEnhancementHelperThresholdMs > 0 ? sAnrLogEnhancementHelperThresholdMs : sDefaultTimeout;
    }

    public static AnrLogEnhancementHelperImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (AnrLogEnhancementHelperImpl.class) {
                if (sInstance == null) {
                    sInstance = new AnrLogEnhancementHelperImpl(base);
                }
            }
        }
        return sInstance;
    }

    public long getCallStartTime() {
        long callStartTime = SystemClock.uptimeMillis();
        return callStartTime;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void printSlowLog(long startTime, String message, int pid, boolean isSystem) {
        char c;
        long thresholdMillis;
        if (sAnrLogEnhancementHelperDcsSwitch) {
            long endTime = SystemClock.uptimeMillis();
            long callTime = endTime - startTime;
            switch (message.hashCode()) {
                case -1911689720:
                    if (message.equals("input_pokeUserActivity")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -1465216529:
                    if (message.equals("dynamic_receiver")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1163203403:
                    if (message.equals("attachApplicationLocked")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -453058334:
                    if (message.equals("bindServiceLocked")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -241588064:
                    if (message.equals("static_receiver")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -64296423:
                    if (message.equals("createService")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 343899992:
                    if (message.equals("publishContentProviders")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 483259381:
                    if (message.equals("deliverInputEvent")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 972810068:
                    if (message.equals("getContentProvider")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1418030008:
                    if (message.equals("bindService")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1463051485:
                    if (message.equals("startServiceLocked")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1495712940:
                    if (message.equals("installProvider")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1945179175:
                    if (message.equals("broadcastIntentLocked")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    thresholdMillis = sDefaultTimeout * 2;
                    break;
                case 7:
                case '\b':
                case '\t':
                case '\n':
                    thresholdMillis = sDefaultTimeout * 4;
                    break;
                case 11:
                case '\f':
                    thresholdMillis = sDefaultTimeout;
                    break;
                default:
                    thresholdMillis = Long.MAX_VALUE;
                    break;
            }
            if (callTime >= thresholdMillis) {
                if (isSystem) {
                    Slog.w(TAG, "system side detected " + pid + " " + message + " cost time = " + callTime);
                } else {
                    Slog.w(TAG, "app side detected " + pid + " " + message + " cost time = " + callTime);
                }
            }
        }
    }

    public void recordBarrierMessageInfo(MessageQueue mMessageQueue, Message msg) {
        Looper mainLooper;
        if (sAnrLogEnhancementHelperDcsSwitch && (mainLooper = Looper.getMainLooper()) != null && mainLooper.getQueue() == mMessageQueue && Process.myTid() != Process.myPid()) {
            Slog.w(TAG, "postSynBarrier to main thread's messagequeue through " + Process.myTid() + " Barrier message is:" + msg);
        }
    }

    private boolean isLogOn() {
        boolean isLogkitOn = LOGKIT_ON_HANDLE != null ? LOGKIT_ON_HANDLE.getBoolean(false) : SystemProperties.getBoolean(LOGKIT_ON, false);
        return (isLogkitOn || sIsLogAlwaysOn) && sAnrLogEnhancementHelperDcsSwitch;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0049. Please report as an issue. */
    private void xmlRead(String path) {
        XmlPullParser pullParser;
        int eventType;
        File file = new File(path);
        if (file.exists()) {
            InputStream str = null;
            try {
                try {
                    try {
                        str = new BufferedInputStream(new FileInputStream(file));
                        XmlPullParserFactory pullParserFactory = XmlPullParserFactory.newInstance();
                        pullParser = pullParserFactory.newPullParser();
                        pullParser.setInput(str, StandardCharsets.UTF_8.name());
                        do {
                            int next = pullParser.next();
                            eventType = next;
                            if (next == 2) {
                                break;
                            }
                        } while (eventType != 1);
                    } catch (Throwable th) {
                        if (str != null) {
                            try {
                                str.close();
                            } catch (IOException e) {
                                Slog.e(TAG, "xmlRead fail IOException");
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    Slog.e(TAG, "xmlRead fail");
                    if (str == null) {
                        return;
                    } else {
                        str.close();
                    }
                }
                if (eventType != 2) {
                    try {
                        str.close();
                        return;
                    } catch (IOException e3) {
                        Slog.e(TAG, "xmlRead fail IOException");
                        return;
                    }
                }
                while (eventType != 1) {
                    switch (eventType) {
                        case 2:
                            if (pullParser.getName().equals(RUS_CONFIG_THRESHOLD)) {
                                pullParser.next();
                                sAnrLogEnhancementHelperThresholdMs = Long.parseLong(pullParser.getText());
                            } else if (pullParser.getName().equals(RUS_CONFIG_SWITCH)) {
                                pullParser.next();
                                sAnrLogEnhancementHelperDcsSwitch = Boolean.parseBoolean(pullParser.getText());
                            }
                        default:
                            eventType = pullParser.next();
                    }
                }
                str.close();
            } catch (IOException e4) {
                Slog.e(TAG, "xmlRead fail IOException");
            }
        }
    }
}
