package android.os;

import android.app.ActivityThread;
import android.os.IVibratorManagerService;
import android.os.VibrationAttributes;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class HapticPlayer {
    public static final int ANDROID_VERSIONCODE_O = 26;
    public static final int CONTINUOUS_EVENT = 4096;
    public static final String EVENT_KEY_DURATION = "Duration";
    public static final String EVENT_KEY_EVENT = "Event";
    public static final String EVENT_KEY_HE_CURVE = "Curve";
    public static final String EVENT_KEY_HE_CURVE_POINT_TIME = "Time";
    public static final String EVENT_KEY_HE_FREQUENCY = "Frequency";
    public static final String EVENT_KEY_HE_INTENSITY = "Intensity";
    public static final String EVENT_KEY_HE_PARAMETERS = "Parameters";
    public static final String EVENT_KEY_HE_TYPE = "Type";
    public static final String EVENT_KEY_RELATIVE_TIME = "RelativeTime";
    public static final String EVENT_TYPE_HE_CONTINUOUS_NAME = "continuous";
    public static final String EVENT_TYPE_HE_TRANSIENT_NAME = "transient";
    public static final int FORMAT_VERSION = 2;
    public static final int HE2_0_PATTERN_WRAP_NUM = 10;
    public static final int HE_CURVE_POINT_0_FREQUENCY = 9;
    public static final int HE_CURVE_POINT_0_INTENSITY = 8;
    public static final int HE_CURVE_POINT_0_TIME = 7;
    public static final int HE_DEFAULT_DURATION = 0;
    public static final int HE_DEFAULT_RELATIVE_TIME = 400;
    public static final int HE_DURATION = 4;
    public static final int HE_FREQUENCY = 3;
    public static final int HE_INTENSITY = 2;
    private static final String HE_META_DATA_KEY = "Metadata";
    public static final int HE_POINT_COUNT = 6;
    public static final int HE_RELATIVE_TIME = 1;
    public static final int HE_TYPE = 0;
    public static final int HE_VALUE_LENGTH = 55;
    private static final String HE_VERSION_KEY = "Version";
    public static final int HE_VIB_INDEX = 5;
    private static final int MAX_EVENT_COUNT = 16;
    private static final int MAX_FREQ = 100;
    private static final int MAX_INTENSITY = 100;
    private static final int MAX_PATERN_EVENT_LAST_TIME = 5000;
    private static final int MAX_PATERN_LAST_TIME = 50000;
    private static final int MAX_POINT_COUNT = 16;
    public static final String PATTERN_KEY_EVENT_VIB_ID = "Index";
    public static final String PATTERN_KEY_PATTERN = "Pattern";
    public static final String PATTERN_KEY_PATTERN_ABS_TIME = "AbsoluteTime";
    private static final String PATTERN_KEY_PATTERN_LIST = "PatternList";
    private static final String TAG = "HapticPlayer";
    public static final int TRANSIENT_EVENT = 4097;
    private static final int VIBRATION_EFFECT_SUPPORT_NO = 2;
    private final boolean DEBUG;
    private DynamicEffect mEffect;
    private final String mPackageName;
    private final IVibratorManagerService mService;
    private boolean mStarted;
    private final Binder mToken;
    private static boolean mAvailable = isSupportRichtap();
    private static ExecutorService mExcutor = Executors.newSingleThreadExecutor();
    private static AtomicInteger mSeq = new AtomicInteger();
    private static int mRichtapMajorVersion = 0;

    private HapticPlayer() {
        this.DEBUG = false;
        this.mToken = new Binder();
        this.mStarted = false;
        this.mPackageName = ActivityThread.currentPackageName();
        this.mService = IVibratorManagerService.Stub.asInterface(ServiceManager.getService("vibrator_manager"));
    }

    public HapticPlayer(DynamicEffect effect) {
        this();
        this.mEffect = effect;
    }

    private boolean isInTheInterval(int data, int a, int b) {
        return data >= a && data <= b;
    }

    private static boolean isSupportRichtap() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return false;
        }
        Log.d(TAG, "Support Richtap");
        return true;
    }

    public static boolean isAvailable() {
        return mAvailable;
    }

    public static int getMajorVersion() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return 0;
        }
        int clientCode = (16711680 & support) >> 16;
        int majorVersion = (65280 & support) >> 8;
        int minorVersion = (support & 255) >> 0;
        Log.d(TAG, "clientCode:" + clientCode + " majorVersion:" + majorVersion + " minorVersion:" + minorVersion);
        return majorVersion;
    }

    public static int getMinorVersion() {
        int support = RichTapVibrationEffect.checkIfRichTapSupport();
        if (support == 2) {
            return 0;
        }
        int clientCode = (16711680 & support) >> 16;
        int majorVersion = (65280 & support) >> 8;
        int minorVersion = (support & 255) >> 0;
        Log.d(TAG, "clientCode:" + clientCode + " majorVersion:" + majorVersion + " minorVersion:" + minorVersion);
        return minorVersion;
    }

    private static boolean checkSdkSupport(int richTapMajorVersion, int richTapMinorVersion, int heVersion) {
        Log.d(TAG, "check richtap richTapMajorVersion:" + richTapMajorVersion + " heVersion:" + heVersion);
        if (richTapMajorVersion < 22) {
            Log.e(TAG, "can not support he in richtap version:" + String.format("%x", Integer.valueOf(richTapMajorVersion)));
            return false;
        }
        if (richTapMajorVersion == 22) {
            if (heVersion != 1) {
                Log.e(TAG, "RichTap version is " + String.format("%x", Integer.valueOf(richTapMajorVersion)) + " can not support he version: " + heVersion);
                return false;
            }
        } else if (richTapMajorVersion == 23 && heVersion != 1 && heVersion != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0139, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "duration must be less than 5000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x013e, code lost:
    
        r14 = false;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0283, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "intensity or frequency must between 0 and 100");
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0288, code lost:
    
        r14 = false;
        r6 = r20;
        r5 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x028e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x00a2, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "relativeTime must between 0 and 50000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00a8, code lost:
    
        r14 = false;
        r5 = r9;
        r28 = r11;
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x029e, code lost:
    
        r28 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02aa, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "haven't get type value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02af, code lost:
    
        r14 = false;
        r5 = r18;
        r6 = r20;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int[] getSerializationDataHe_1_0(java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.HapticPlayer.getSerializationDataHe_1_0(java.lang.String):int[]");
    }

    int[] generateSerializationDataHe_2_0(int formatVersion, int heVersion, int totalPattern, int pid, int seq, int indexBase, Pattern[] pattern) {
        int totalPatternLen = 0;
        for (Pattern patternTmp : pattern) {
            totalPatternLen += patternTmp.getPatternDataLen();
        }
        int[] data = new int[5 + totalPatternLen];
        Arrays.fill(data, 0);
        data[0] = formatVersion;
        data[1] = heVersion;
        data[2] = pid;
        data[3] = seq;
        data[4] = data[4] | (totalPattern & 65535);
        int patternNum = pattern.length;
        data[4] = data[4] | ((patternNum << 16) & (-65536));
        int patternOffset = 5;
        int patternOffset2 = indexBase;
        for (Pattern patternTmp2 : pattern) {
            int[] patternData = patternTmp2.generateSerializationPatternData(patternOffset2);
            System.arraycopy(patternData, 0, data, patternOffset, patternData.length);
            patternOffset += patternData.length;
            patternOffset2++;
        }
        return data;
    }

    void sendPatternWrapper(int seq, int pid, int heVersion, int loop, int interval, int amplitude, int freq, int totalPatternNum, int patternIndexOffset, Pattern[] list) {
        int[] patternHe = generateSerializationDataHe_2_0(2, heVersion, totalPatternNum, pid, seq, patternIndexOffset, list);
        try {
            VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeWithParam(patternHe, loop, interval, amplitude, freq);
            VibrationAttributes atr = new VibrationAttributes.Builder().build();
            CombinedVibration combined = CombinedVibration.createParallel(createPatternHe);
            this.mService.vibrate(Process.myUid(), 0, this.mPackageName, combined, atr, "DynamicEffect", this.mToken);
        } catch (Exception e) {
            e.printStackTrace();
            Log.w(TAG, "for createPatternHe, The system doesn't integrate richTap software");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01ff, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "duration must be less than 5000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0204, code lost:
    
        r19 = false;
        r38 = r6;
        r18 = r15;
        r13 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0337, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "intensity or frequency must between 0 and 100");
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x033c, code lost:
    
        r19 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x015d, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "relativeTime must between 0 and 50000");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0163, code lost:
    
        r34 = r0;
        r19 = false;
        r38 = r6;
        r35 = r7;
        r32 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x035d, code lost:
    
        r34 = r0;
        r30 = r6;
        r35 = r7;
        r32 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0369, code lost:
    
        android.util.Log.e(android.os.HapticPlayer.TAG, "haven't get type value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x036e, code lost:
    
        r19 = false;
        r38 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0376, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0377, code lost:
    
        r3 = r5;
        r1 = r17;
        r2 = r18;
        r4 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0442, code lost:
    
        r0 = r6;
        r13 = r7;
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x044b, code lost:
    
        if (r0 >= r13.length) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x044d, code lost:
    
        r12 = r13.length - r0;
        r1 = new android.os.HapticPlayer.Pattern[r12];
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0455, code lost:
    
        if (r1 >= r1.length) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0457, code lost:
    
        r1[r1] = r13[r0 + r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0460, code lost:
    
        sendPatternWrapper(r47, r48, r49, r50, r51, r52, r53, r21, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0479, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x047a, code lost:
    
        r4 = r13;
        r3 = r5;
        r1 = r17;
        r2 = r18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parseAndSendDataHe_2_0(int r47, int r48, int r49, int r50, int r51, int r52, int r53, java.lang.String r54) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.HapticPlayer.parseAndSendDataHe_2_0(int, int, int, int, int, int, int, java.lang.String):void");
    }

    public void applyPatternHeWithString(String patternString, int loop, int interval, int amplitude, int freq) {
        int heVersion;
        int[] realPatternHeInfo;
        Log.d(TAG, "play new he api");
        if (loop < 1) {
            Log.e(TAG, "The minimum count of loop pattern is 1");
            return;
        }
        try {
            try {
                JSONObject hapticObject = new JSONObject(patternString);
                if (!mAvailable) {
                    heVersion = 0;
                } else {
                    JSONObject metaData = hapticObject.getJSONObject(HE_META_DATA_KEY);
                    int heVersion2 = metaData.getInt(HE_VERSION_KEY);
                    int richTapMajorVersion = getMajorVersion();
                    int richTapMinorVersion = getMinorVersion();
                    boolean checkPass = checkSdkSupport(richTapMajorVersion, richTapMinorVersion, heVersion2);
                    if (checkPass) {
                        heVersion = heVersion2;
                    } else {
                        Log.e(TAG, "richtap version check failed, richTapMajorVersion:" + String.format("%x02", Integer.valueOf(richTapMajorVersion)) + " heVersion:" + heVersion2);
                        return;
                    }
                }
                if (heVersion != 1) {
                    if (heVersion == 2) {
                        int seq = mSeq.getAndIncrement();
                        int pid = Process.myPid();
                        parseAndSendDataHe_2_0(seq, pid, heVersion, loop, interval, amplitude, freq, patternString);
                        return;
                    }
                    Log.e(TAG, "unsupport he version heVersion:" + heVersion);
                    return;
                }
                try {
                    int[] patternHeInfo = getSerializationDataHe_1_0(patternString);
                    if (patternHeInfo == null) {
                        Log.e(TAG, "serialize he failed!! ,heVersion:" + heVersion);
                        return;
                    }
                    int len = patternHeInfo.length;
                    try {
                        realPatternHeInfo = new int[len + 1];
                        realPatternHeInfo[0] = 3;
                        System.arraycopy(patternHeInfo, 0, realPatternHeInfo, 1, patternHeInfo.length);
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeWithParam(realPatternHeInfo, loop, interval, amplitude, freq);
                        CombinedVibration combined = CombinedVibration.createParallel(createPatternHe);
                        VibrationAttributes atr = new VibrationAttributes.Builder().build();
                        this.mService.vibrate(Process.myUid(), 0, this.mPackageName, combined, atr, "DynamicEffect", this.mToken);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        Log.w(TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public int getRealLooper(int looper) {
        if (looper < 0) {
            if (looper == -1) {
                return Integer.MAX_VALUE;
            }
            return 0;
        }
        if (looper == 0) {
            return 1;
        }
        return looper;
    }

    public void start(int loop) {
        Log.d(TAG, "start play pattern loop:" + loop);
        if (this.mEffect == null) {
            Log.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            Log.e(TAG, "looper is not correct realLooper:" + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    Log.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        Log.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, 0, 255, 0);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    Log.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    public void start(int loop, final int interval, final int amplitude) {
        Log.d(TAG, "start with loop:" + loop + " interval:" + interval + " amplitude:" + amplitude);
        boolean checkResult = checkParam(interval, amplitude, -1);
        if (!checkResult) {
            Log.e(TAG, "wrong start param");
            return;
        }
        if (this.mEffect == null) {
            Log.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            Log.e(TAG, "looper is not correct realLooper:" + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    Log.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        Log.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, interval, amplitude, 0);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    Log.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    public void start(int loop, final int interval, final int amplitude, final int freq) {
        Log.d(TAG, "start with loop:" + loop + " interval:" + interval + " amplitude:" + amplitude + " freq:" + freq);
        boolean checkResult = checkParam(interval, amplitude, freq);
        if (!checkResult) {
            Log.e(TAG, "wrong start param");
            return;
        }
        if (this.mEffect == null) {
            Log.e(TAG, "effect is null,do nothing");
            return;
        }
        final int realLooper = getRealLooper(loop);
        if (realLooper < 0) {
            Log.e(TAG, "looper is not correct realLooper:" + realLooper);
        } else {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    String patternJson;
                    Log.d(HapticPlayer.TAG, "haptic play start!");
                    long startRunTime = System.currentTimeMillis();
                    try {
                        HapticPlayer.this.mStarted = true;
                        patternJson = HapticPlayer.this.mEffect.getPatternInfo();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                    if (patternJson == null) {
                        Log.d(HapticPlayer.TAG, "pattern is null,can not play!");
                        return;
                    }
                    HapticPlayer.this.applyPatternHeWithString(patternJson, realLooper, interval, amplitude, freq);
                    long useTime = System.currentTimeMillis() - startRunTime;
                    Log.d(HapticPlayer.TAG, "run vibrate thread use time:" + useTime);
                }
            });
        }
    }

    private boolean checkParam(int interval, int amplitude, int freq) {
        if (interval < 0 && interval != -1) {
            Log.e(TAG, "wrong interval param");
            return false;
        }
        if (freq < 0 && freq != -1) {
            Log.e(TAG, "wrong freq param");
            return false;
        }
        if ((amplitude < 0 && amplitude != -1) || amplitude > 255) {
            Log.e(TAG, "wrong amplitude param");
            return false;
        }
        return true;
    }

    public void applyPatternHeParam(final int interval, final int amplitude, final int freq) {
        Log.d(TAG, "start with  interval:" + interval + " amplitude:" + amplitude + " freq:" + freq);
        boolean checkResult = checkParam(interval, amplitude, freq);
        if (!checkResult) {
            Log.e(TAG, "wrong param!");
            return;
        }
        try {
            if (this.mStarted) {
                mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeParameter(interval, amplitude, freq);
                            VibrationAttributes attributes = new VibrationAttributes.Builder().build();
                            CombinedVibration combined = CombinedVibration.createParallel(createPatternHe);
                            HapticPlayer.this.mService.vibrate(Process.myUid(), 0, HapticPlayer.this.mPackageName, combined, attributes, "DynamicEffect", HapticPlayer.this.mToken);
                            Log.d(HapticPlayer.TAG, "haptic apply param");
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                        }
                    }
                });
            } else {
                Log.d(TAG, "haptic player has not started");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.w(TAG, "The system doesn't integrate richTap software");
        }
    }

    public void updateInterval(int interval) {
        applyPatternHeParam(interval, -1, -1);
    }

    public void updateAmplitude(int amplitude) {
        applyPatternHeParam(-1, amplitude, -1);
    }

    public void updateFrequency(int freq) {
        applyPatternHeParam(-1, -1, freq);
    }

    public void updateParameter(int interval, int amplitude, int freq) {
        applyPatternHeParam(interval, amplitude, freq);
    }

    public void stop() {
        if (this.mStarted) {
            mExcutor.execute(new Runnable() { // from class: android.os.HapticPlayer.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        VibrationEffect createPatternHe = RichTapVibrationEffect.createPatternHeParameter(0, 0, 0);
                        CombinedVibration combined = CombinedVibration.createParallel(createPatternHe);
                        HapticPlayer.this.mService.vibrate(Process.myUid(), 0, HapticPlayer.this.mPackageName, combined, (VibrationAttributes) null, "DynamicEffect", HapticPlayer.this.mToken);
                        Log.d(HapticPlayer.TAG, "haptic play stop");
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.w(HapticPlayer.TAG, "for createPatternHe, The system doesn't integrate richTap software");
                    }
                }
            });
        } else {
            Log.d(TAG, "haptic player has not started");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public abstract class Event {
        int mDuration;
        int mFreq;
        int mIntensity;
        int mLen;
        int mRelativeTime;
        int mType;
        int mVibId;

        abstract int[] generateData();

        Event() {
        }

        public String toString() {
            return "Event{mType=" + this.mType + ", mVibId=" + this.mVibId + ", mRelativeTime=" + this.mRelativeTime + ", mIntensity=" + this.mIntensity + ", mFreq=" + this.mFreq + ", mDuration=" + this.mDuration + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class TransientEvent extends Event {
        TransientEvent() {
            super();
            this.mLen = 7;
        }

        @Override // android.os.HapticPlayer.Event
        int[] generateData() {
            int[] data = new int[this.mLen];
            Arrays.fill(data, 0);
            data[0] = this.mType;
            data[1] = this.mLen - 2;
            data[2] = this.mVibId;
            data[3] = this.mRelativeTime;
            data[4] = this.mIntensity;
            data[5] = this.mFreq;
            data[6] = this.mDuration;
            return data;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class Point {
        int mFreq;
        int mIntensity;
        int mTime;

        Point() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class ContinuousEvent extends Event {
        Point[] mPoint;
        int mPointNum;

        ContinuousEvent() {
            super();
        }

        @Override // android.os.HapticPlayer.Event
        int[] generateData() {
            int[] data = new int[(this.mPointNum * 3) + 8];
            Arrays.fill(data, 0);
            data[0] = this.mType;
            data[1] = ((this.mPointNum * 3) + 8) - 2;
            data[2] = this.mVibId;
            data[3] = this.mRelativeTime;
            data[4] = this.mIntensity;
            data[5] = this.mFreq;
            data[6] = this.mDuration;
            data[7] = this.mPointNum;
            int offset = 8;
            for (int i = 0; i < this.mPointNum; i++) {
                data[offset] = this.mPoint[i].mTime;
                int offset2 = offset + 1;
                data[offset2] = this.mPoint[i].mIntensity;
                int offset3 = offset2 + 1;
                data[offset3] = this.mPoint[i].mFreq;
                offset = offset3 + 1;
            }
            return data;
        }

        @Override // android.os.HapticPlayer.Event
        public String toString() {
            return "Continuous{mPointNum=" + this.mPointNum + ", mPoint=" + Arrays.toString(this.mPoint) + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class Pattern {
        Event[] mEvent;
        int mRelativeTime;

        Pattern() {
        }

        int getPatternEventLen() {
            int len = 0;
            for (Event event : this.mEvent) {
                if (event.mType == 4096) {
                    len += (((ContinuousEvent) event).mPointNum * 3) + 8;
                } else if (event.mType == 4097) {
                    len += 7;
                }
            }
            return len;
        }

        int getPatternDataLen() {
            int eventLen = getPatternEventLen();
            return eventLen + 3;
        }

        int[] generateSerializationPatternData(int index) {
            int dataLen = getPatternDataLen();
            int[] data = new int[dataLen];
            Arrays.fill(data, 0);
            data[0] = index;
            data[1] = this.mRelativeTime;
            data[2] = this.mEvent.length;
            int offset = 3;
            for (Event event : this.mEvent) {
                int[] eventData = event.generateData();
                System.arraycopy(eventData, 0, data, offset, eventData.length);
                offset += eventData.length;
            }
            return data;
        }
    }
}
