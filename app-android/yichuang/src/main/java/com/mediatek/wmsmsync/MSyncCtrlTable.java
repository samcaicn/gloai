package com.mediatek.wmsmsync;

import android.util.Slog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class MSyncCtrlTable {
    private static final String APP_LIST_PATH = "system/etc/msync_ctrl_table.xml";
    private static final String ARRAY_ACTIVITY = "activities";
    private static final Object LOCK = new Object();
    private static final String NODE_ACTIVITY = "activity";
    private static final String NODE_ACTIVITY_FPS = "fps";
    private static final String NODE_ACTIVITY_NAME = "name";
    private static final String NODE_DEFAULT_FPS = "defaultfps";
    private static final String NODE_GLOBAL_FPS = "globalfps";
    private static final String NODE_IME_DEFAULT_FPS = "defaultimefps";
    private static final String NODE_IME_FPS = "imefps";
    private static final String NODE_IME_GLOBAL_CONTROL = "enableimeglobalcontrol";
    private static final String NODE_PACKAGE_NAME = "packagename";
    private static final String NODE_SLIDE_RESPONSE = "slideresponse";
    private static final String NODE_VOICE_DEFAULT_FPS = "defaultvoicefps";
    private static final String NODE_VOICE_FPS = "voicefps";
    private static final String NODE_VOICE_GLOBAL_CONTROL = "enablevoiceglobalcontrol";
    private static final String TAG = "MSyncCtrlTable";
    private static final String TAG_APP = "app";
    private static volatile MSyncCtrlTable sInstance;
    private float mDefaultImeFps;
    private float mDefaultVoiceFps;
    private float mGlobalFPS;
    private ArrayList<MSyncCtrlBean> mMSyncAppCache;
    private boolean mEnableImeGlobalFpsControl = false;
    private boolean mEnableVoiceGlobalFpsControl = false;
    private boolean mIsRead = false;

    public ArrayList<MSyncCtrlBean> getMSyncAppCache() {
        return this.mMSyncAppCache;
    }

    public static MSyncCtrlTable getInstance() {
        if (sInstance == null) {
            synchronized (LOCK) {
                if (sInstance == null) {
                    sInstance = new MSyncCtrlTable();
                }
            }
        }
        return sInstance;
    }

    private MSyncCtrlTable() {
    }

    public boolean isRead() {
        return this.mIsRead;
    }

    public boolean isEnableImeGlobalFpsControl() {
        return this.mEnableImeGlobalFpsControl;
    }

    public boolean isEnableVoiceGlobalFpsControl() {
        return this.mEnableVoiceGlobalFpsControl;
    }

    public float getDefaultImeFps() {
        return this.mDefaultImeFps;
    }

    public float getDefaultVoiceFps() {
        return this.mDefaultVoiceFps;
    }

    public float getGlobalFPS() {
        return this.mGlobalFPS;
    }

    public void loadMSyncCtrlTable() {
        File target;
        Slog.d(TAG, "loadMSyncCtrlTable + ");
        InputStream inputStream = null;
        try {
            try {
                try {
                    target = new File(APP_LIST_PATH);
                } catch (IOException e) {
                    Slog.w(TAG, "IOException", e);
                    if (0 != 0) {
                        inputStream.close();
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        Slog.w(TAG, "close failed..", e2);
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            Slog.w(TAG, "close failed..", e3);
        }
        if (target.exists()) {
            InputStream inputStream2 = new FileInputStream(target);
            this.mMSyncAppCache = parseAppListFile(inputStream2);
            this.mIsRead = true;
            inputStream2.close();
            Slog.d(TAG, "loadMSyncCtrlTable - ");
            return;
        }
        Slog.e(TAG, "Target file doesn't exist: system/etc/msync_ctrl_table.xml");
        if (0 != 0) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                Slog.w(TAG, "close failed..", e4);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x010d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x014d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a A[Catch: Exception -> 0x02ec, TRY_ENTER, TryCatch #2 {Exception -> 0x02ec, blocks: (B:6:0x001b, B:8:0x0062, B:11:0x007a, B:12:0x00dd, B:14:0x00e3, B:15:0x00f1, B:17:0x00f7, B:33:0x015a, B:34:0x0169, B:36:0x016f), top: B:5:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0243 A[Catch: Exception -> 0x02e4, TryCatch #4 {Exception -> 0x02e4, blocks: (B:26:0x02a4, B:39:0x0175, B:41:0x0181, B:42:0x0190, B:44:0x0198, B:45:0x01a6, B:48:0x01dc, B:51:0x0212, B:52:0x01e0, B:54:0x01ee, B:56:0x01fc, B:58:0x0209, B:60:0x01ac, B:63:0x01b8, B:66:0x01c5, B:69:0x01cf, B:73:0x021c, B:75:0x022a, B:79:0x0238, B:81:0x0243, B:83:0x0257, B:85:0x026b, B:87:0x027f, B:89:0x0294, B:111:0x02b5), top: B:38:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0257 A[Catch: Exception -> 0x02e4, TryCatch #4 {Exception -> 0x02e4, blocks: (B:26:0x02a4, B:39:0x0175, B:41:0x0181, B:42:0x0190, B:44:0x0198, B:45:0x01a6, B:48:0x01dc, B:51:0x0212, B:52:0x01e0, B:54:0x01ee, B:56:0x01fc, B:58:0x0209, B:60:0x01ac, B:63:0x01b8, B:66:0x01c5, B:69:0x01cf, B:73:0x021c, B:75:0x022a, B:79:0x0238, B:81:0x0243, B:83:0x0257, B:85:0x026b, B:87:0x027f, B:89:0x0294, B:111:0x02b5), top: B:38:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026b A[Catch: Exception -> 0x02e4, TryCatch #4 {Exception -> 0x02e4, blocks: (B:26:0x02a4, B:39:0x0175, B:41:0x0181, B:42:0x0190, B:44:0x0198, B:45:0x01a6, B:48:0x01dc, B:51:0x0212, B:52:0x01e0, B:54:0x01ee, B:56:0x01fc, B:58:0x0209, B:60:0x01ac, B:63:0x01b8, B:66:0x01c5, B:69:0x01cf, B:73:0x021c, B:75:0x022a, B:79:0x0238, B:81:0x0243, B:83:0x0257, B:85:0x026b, B:87:0x027f, B:89:0x0294, B:111:0x02b5), top: B:38:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027f A[Catch: Exception -> 0x02e4, TryCatch #4 {Exception -> 0x02e4, blocks: (B:26:0x02a4, B:39:0x0175, B:41:0x0181, B:42:0x0190, B:44:0x0198, B:45:0x01a6, B:48:0x01dc, B:51:0x0212, B:52:0x01e0, B:54:0x01ee, B:56:0x01fc, B:58:0x0209, B:60:0x01ac, B:63:0x01b8, B:66:0x01c5, B:69:0x01cf, B:73:0x021c, B:75:0x022a, B:79:0x0238, B:81:0x0243, B:83:0x0257, B:85:0x026b, B:87:0x027f, B:89:0x0294, B:111:0x02b5), top: B:38:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294 A[Catch: Exception -> 0x02e4, TryCatch #4 {Exception -> 0x02e4, blocks: (B:26:0x02a4, B:39:0x0175, B:41:0x0181, B:42:0x0190, B:44:0x0198, B:45:0x01a6, B:48:0x01dc, B:51:0x0212, B:52:0x01e0, B:54:0x01ee, B:56:0x01fc, B:58:0x0209, B:60:0x01ac, B:63:0x01b8, B:66:0x01c5, B:69:0x01cf, B:73:0x021c, B:75:0x022a, B:79:0x0238, B:81:0x0243, B:83:0x0257, B:85:0x026b, B:87:0x027f, B:89:0x0294, B:111:0x02b5), top: B:38:0x0175 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.ArrayList<com.mediatek.wmsmsync.MSyncCtrlBean> parseAppListFile(java.io.InputStream r26) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mediatek.wmsmsync.MSyncCtrlTable.parseAppListFile(java.io.InputStream):java.util.ArrayList");
    }
}
