package com.oplus.util;

import android.app.OplusActivityManager;
import android.content.Context;
import android.database.ContentObserver;
import android.os.FileObserver;
import android.os.FileUtils;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.telephony.OplusKeyLogBase;
import android.util.Slog;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusDisplayOptimizationUtils {
    private static final String COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH = "/data/oplus/cosa/sys_display_opt_config.xml";
    private static final String COLOR_DISPLAY_OPTIMIZATION_DIR = "/data/oplus/cosa";
    private static final String GRAPHICS_ACCELERATION_FOR_GAME_SPACE_MODE = "graphics_acceleration_for_game_space_mode";
    private static final int POLICY_OTHERS = 2;
    private static final int POLICY_USE_BLACK_LIST = 1;
    private static final int POLICY_USE_WHITE_LIST = 0;
    private static final int SWITCH_DEFAULT = 1;
    private static final String TAG = "OplusDisplayOptimizationUtils";
    private static final String TAG_BLACK = "black";
    private static final String TAG_ENABLE = "enable_display_opt";
    private static final String TAG_ENABLE_POLICY = "enable_policy";
    private static final String TAG_EXCLUDE_PROCESS = "excludeProcess";
    private static final String TAG_EXCLUDE_WINDOW = "excludeWindow";
    private static final String TAG_SPECIAL = "special";
    private static final String TAG_WHITE = "white";
    public static boolean DEBUG_SWITCH = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static OplusDisplayOptimizationData sOptimizationData = null;
    private static volatile OplusDisplayOptimizationUtils sDisplayOptUtils = null;
    private final Object mDisplayOptEnableLock = new Object();
    private final Object mDisplayOptWhiteListLock = new Object();
    private final Object mDisplayOptBlackListLock = new Object();
    private final Object mDisplayOptExcludeProcessListLock = new Object();
    private final Object mDisplayOptExcludeWindowListLock = new Object();
    private final Object mDisplayOptPolicyLock = new Object();
    private final Object mDisplayOptSpeicalListLock = new Object();
    private Context mContext = null;
    private boolean mEnableDisplatOpt = true;
    private boolean mEnableGraphicAccelerationSwitch = true;
    private int mEnablePolicy = 0;
    private List<String> mBlackList = new ArrayList();
    private List<String> mWhiteList = new ArrayList();
    private List<String> mExcludeProcessList = new ArrayList();
    private List<String> mSpecialList = new ArrayList();
    private List<String> mExcludeWindowList = new ArrayList();
    private FileObserverPolicy mDisplayOptFileObserver = null;
    private SwitchObserverPolicy mGraphicAccelerationSwitchObserver = null;

    private OplusDisplayOptimizationUtils() {
    }

    public static OplusDisplayOptimizationUtils getInstance() {
        if (sDisplayOptUtils == null) {
            synchronized (OplusDisplayOptimizationUtils.class) {
                if (sDisplayOptUtils == null) {
                    sDisplayOptUtils = new OplusDisplayOptimizationUtils();
                }
            }
        }
        return sDisplayOptUtils;
    }

    public void init(Context context) {
        this.mContext = context;
        if (sOptimizationData == null) {
            sOptimizationData = new OplusDisplayOptimizationData();
        }
        if (0 != 0) {
            synchronized (this.mDisplayOptEnableLock) {
                this.mEnableDisplatOpt = false;
                sOptimizationData.setDisplatOptEnabled(this.mEnableDisplatOpt);
            }
            return;
        }
        initDir();
        initFileObserver();
        initSwitchObserver();
        readDisplayOptConfig();
        updateGraphicAccelerationSwitch();
    }

    public OplusDisplayOptimizationData getOptimizationData() {
        if (sOptimizationData == null) {
            sOptimizationData = new OplusDisplayOptimizationData();
        }
        return sOptimizationData;
    }

    private void initDir() {
        if (DEBUG_SWITCH) {
            Slog.i(TAG, "initDir start");
        }
        File displayOptDir = new File(COLOR_DISPLAY_OPTIMIZATION_DIR);
        File displayOptConfigFile = new File(COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH);
        try {
            if (!displayOptDir.exists()) {
                displayOptDir.mkdirs();
            }
            if (!displayOptConfigFile.exists()) {
                displayOptConfigFile.createNewFile();
            }
        } catch (IOException e) {
            Slog.e(TAG, "initDir failed!!!");
            e.printStackTrace();
        }
        changeModFile(COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH);
    }

    private void initFileObserver() {
        this.mDisplayOptFileObserver = new FileObserverPolicy(COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH);
        this.mDisplayOptFileObserver.startWatching();
    }

    private void initSwitchObserver() {
        this.mGraphicAccelerationSwitchObserver = new SwitchObserverPolicy();
        if (this.mContext != null) {
            this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor(GRAPHICS_ACCELERATION_FOR_GAME_SPACE_MODE), true, this.mGraphicAccelerationSwitchObserver);
        }
    }

    private void changeModFile(String fileName) {
        FileUtils.setPermissions(fileName, OplusKeyLogBase.SYS_MTK_URC_CALL_MT_CS_CALL_DROP_FOR_DMFAPP, -1, -1);
    }

    public void readDisplayOptConfig() {
        if (DEBUG_SWITCH) {
            Slog.i(TAG, "readDisplayOptConfigFile");
        }
        File displayOptConfigFile = new File(COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH);
        if (!displayOptConfigFile.exists()) {
            Slog.i(TAG, "displayoptconfig file isn't exist!");
        } else if (displayOptConfigFile.length() == 0) {
            loadDefaultDisplayOptList();
        } else {
            readConfigFromFileLocked(displayOptConfigFile);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void readConfigFromFileLocked(java.io.File r17) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.util.OplusDisplayOptimizationUtils.readConfigFromFileLocked(java.io.File):void");
    }

    private String getThis() {
        return toString();
    }

    public boolean isDisplayOptimizationAndSwitchEnabled() {
        boolean enabled = false;
        synchronized (this.mDisplayOptEnableLock) {
            if (this.mEnableDisplatOpt && this.mEnableGraphicAccelerationSwitch) {
                enabled = true;
            }
        }
        return enabled;
    }

    public boolean isOnlyDisplayOptimizationEnabled() {
        boolean enabled = false;
        synchronized (this.mDisplayOptEnableLock) {
            if (this.mEnableDisplatOpt) {
                enabled = true;
            }
        }
        return enabled;
    }

    public boolean inBlackPkgList(String pkg) {
        boolean result = false;
        synchronized (this.mDisplayOptBlackListLock) {
            if (this.mBlackList.contains(pkg)) {
                result = true;
            }
        }
        return result;
    }

    public boolean inWhitePkgList(String pkg) {
        boolean result = false;
        synchronized (this.mDisplayOptWhiteListLock) {
            if (this.mWhiteList.contains(pkg)) {
                result = true;
            }
        }
        return result;
    }

    public boolean inSpecialPkgList(String pkg) {
        boolean result = false;
        synchronized (this.mDisplayOptSpeicalListLock) {
            if (this.mSpecialList.contains(pkg)) {
                result = true;
            }
        }
        return result;
    }

    public boolean shouldOptimizeForPkg(String pkg) {
        boolean result = (isOnlyDisplayOptimizationEnabled() && inSpecialPkgList(pkg)) || (isDisplayOptimizationAndSwitchEnabled() && considerPkgAccordingPolicy(pkg));
        if (DEBUG_SWITCH) {
            Slog.i(TAG, "shouldOptimize = " + result + ",pkg = " + pkg);
        }
        return result;
    }

    public boolean considerPkgAccordingPolicy(String pkg) {
        boolean result = false;
        synchronized (this.mDisplayOptPolicyLock) {
            switch (this.mEnablePolicy) {
                case 0:
                    result = inWhitePkgList(pkg);
                    break;
                case 1:
                    result = !inBlackPkgList(pkg);
                    break;
            }
        }
        return result;
    }

    public boolean inExcludeProcessList(String process) {
        boolean result = false;
        synchronized (this.mDisplayOptExcludeProcessListLock) {
            if (process != null) {
                Iterator<String> it = this.mExcludeProcessList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String p = it.next();
                    if (process.contains(p)) {
                        result = true;
                        break;
                    }
                }
            }
        }
        return result;
    }

    public boolean inExcludeWindowList(String window) {
        boolean result = false;
        synchronized (this.mDisplayOptExcludeWindowListLock) {
            if (window != null) {
                Iterator<String> it = this.mExcludeWindowList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String w = it.next();
                    if (window.contains(w)) {
                        result = true;
                        break;
                    }
                }
            }
        }
        return result;
    }

    public boolean shouldExcludeForProcess(String process) {
        boolean result = isOnlyDisplayOptimizationEnabled() && inExcludeProcessList(process);
        return result;
    }

    public boolean shouldExcludeForWindow(String window) {
        boolean result = isOnlyDisplayOptimizationEnabled() && inExcludeWindowList(window);
        return result;
    }

    private void loadDefaultDisplayOptList() {
        if (DEBUG_SWITCH) {
            Slog.i(TAG, "loadDefaultDisplayOptList");
        }
        synchronized (this.mDisplayOptWhiteListLock) {
        }
        synchronized (this.mDisplayOptBlackListLock) {
            this.mBlackList.clear();
            this.mBlackList.add("com.android.launcher");
            this.mBlackList.add("com.android.launcher");
        }
        synchronized (this.mDisplayOptSpeicalListLock) {
        }
        synchronized (this.mDisplayOptExcludeProcessListLock) {
        }
        synchronized (this.mDisplayOptExcludeWindowListLock) {
        }
    }

    public void initData() {
        try {
            OplusActivityManager mOplusActivityManager = new OplusActivityManager();
            OplusDisplayOptimizationData data = mOplusActivityManager.getDisplayOptimizationData();
            if (this.mWhiteList != null) {
                this.mWhiteList.clear();
                this.mWhiteList = data.getWhiteList();
            }
            if (this.mBlackList != null) {
                this.mBlackList.clear();
                this.mBlackList = data.getBlackList();
            }
            if (this.mSpecialList != null) {
                this.mSpecialList.clear();
                this.mSpecialList = data.getSpecialList();
            }
            if (this.mExcludeWindowList != null) {
                this.mExcludeWindowList.clear();
                this.mExcludeWindowList = data.getExcludeWindowList();
            }
            if (this.mExcludeProcessList != null) {
                this.mExcludeProcessList.clear();
                this.mExcludeProcessList = data.getExcludeProcessList();
            }
            this.mEnableDisplatOpt = data.getDisplatOptEnabled();
            this.mEnableGraphicAccelerationSwitch = data.getGraphicAccelerationSwitchEnabled();
            this.mEnablePolicy = data.getEnablePolicy();
        } catch (RemoteException e) {
            Slog.e(TAG, "init data error , " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class FileObserverPolicy extends FileObserver {
        private String mFocusPath;

        public FileObserverPolicy(String path) {
            super(path, 8);
            this.mFocusPath = path;
        }

        @Override // android.os.FileObserver
        public void onEvent(int event, String path) {
            if (event == 8 && this.mFocusPath.equals(OplusDisplayOptimizationUtils.COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH)) {
                Slog.i(OplusDisplayOptimizationUtils.TAG, "focusPath COLOR_DISPLAY_OPTIMIZATION_CONFIG_FILE_PATH!");
                OplusDisplayOptimizationUtils.this.readDisplayOptConfig();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGraphicAccelerationSwitch() {
        int result;
        if (this.mContext == null) {
            return;
        }
        try {
            result = Settings.Global.getInt(this.mContext.getContentResolver(), GRAPHICS_ACCELERATION_FOR_GAME_SPACE_MODE);
            if (DEBUG_SWITCH) {
                Slog.i(TAG, "reading Settings result = " + result);
            }
        } catch (Settings.SettingNotFoundException e) {
            result = 1;
            if (DEBUG_SWITCH) {
                Slog.i(TAG, "SettingNotFoundException");
            }
        }
        this.mEnableGraphicAccelerationSwitch = result == 1;
        if (sOptimizationData != null) {
            sOptimizationData.setGraphicAccelerationSwitchEnabled(this.mEnableGraphicAccelerationSwitch);
        }
        if (DEBUG_SWITCH) {
            Slog.i(TAG, "updateGraphicAccelerationSwitch = " + this.mEnableGraphicAccelerationSwitch);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class SwitchObserverPolicy extends ContentObserver {
        public SwitchObserverPolicy() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            OplusDisplayOptimizationUtils.this.updateGraphicAccelerationSwitch();
            super.onChange(selfChange);
        }
    }
}
