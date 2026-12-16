package com.oplus.app.backup;

import android.app.backup.IOplusBackupManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.StringParceledListSlice;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Singleton;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.util.OplusPackageFreezeData;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBackupManager {
    public static final int ACQUIRE_FAILED_ALREADY_GET = -3;
    public static final int ACQUIRE_FAILED_BACKUP_DISABLED = -1;
    public static final int ACQUIRE_FAILED_CLEAR_SNAPSHOTS = -5;
    public static final int ACQUIRE_FAILED_DEFAULT = 0;
    public static final int ACQUIRE_FAILED_ICALLER_NULL = -2;
    public static final int ACQUIRE_FAILED_OWNED_BY_OTHER = -4;
    public static final int ACQUIRE_SUCCEEDED = 1;
    public static final int BACKUP_FAILED_DEFAULT = 0;
    public static final int BACKUP_FAILED_EXECUTION_CONFLICT = -7;
    public static final int BACKUP_FAILED_INVALID_PARAMS = -5;
    public static final int BACKUP_FAILED_NO_FD = -2;
    public static final int BACKUP_FAILED_NO_PERM = -1;
    public static final int BACKUP_FAILED_PKG_IN_QUEUE = -6;
    public static final int BACKUP_FAILED_USER_NOT_READY = -3;
    public static final int BACKUP_FAILED_USER_SERVICE_NULL = -4;
    public static final int BACKUP_FINISH = 1;
    public static final int CANCEL_FAILED_DEFAULT = 0;
    public static final int CANCEL_FAILED_NO_PERM = -1;
    public static final int CANCEL_SUCCEEDED = 1;
    public static final int DETECT_FAILED_DEFAULT = 0;
    public static final int DETECT_FAILED_FILE_NOT_FOUND = -5;
    public static final int DETECT_FAILED_INVALID_PARAMS = -4;
    public static final int DETECT_FAILED_INVALID_PATH = -3;
    public static final int DETECT_FAILED_NO_INSTALLD = -2;
    public static final int DETECT_FAILED_NO_PERM = -1;
    public static final int DETECT_FAILED_RESULT_FILE_NOT_FOUND = -6;
    public static final int DETECT_SUCCEEDED = 1;
    private static final int DETECT_SUCCEEDED_RESULT_IN_FILE = 101;
    private static final int FAIL_PARAM_ERROR = -1001;
    public static final int FLAG_DETECT_SORTED_BY_MODIFY_TIME_ASC = 1;
    public static final int FLAG_DETECT_SORTED_BY_MODIFY_TIME_DSC = 2;
    public static final int FLAG_HAS_NEXT_SAME_PACKAGE = 1;
    public static final int FLAG_INSTALL_IGNORE_SIGNATURE = 1;
    public static final int FLAG_USE_SNAPSHOT = 16;
    public static final int INSTALL_FAILED_DEFAULT = -1;
    public static final int INSTALL_FAILED_INVALID_PARAMS = -2;
    public static final int INSTALL_FAILED_NO_PERM = -3;
    public static final int INSTALL_FAILED_PACKAGE_MISMATCH = -5;
    public static final int INSTALL_FAILED_PARSE_ERROR = -4;
    public static final int INSTALL_FAILED_SESSION_ERROR = -7;
    public static final int INSTALL_FAILED_SIGNATURE_MISMATCH = -6;
    public static final int INSTALL_SUCCEEDED = 0;
    private static final int MAX_NUM_OF_INPUT_PATHS = 500;
    public static final int OPLUS_BMS_VERSION = 1;
    public static final int RELEASE_FAILED_DEFAULT = 0;
    public static final int RELEASE_FAILED_NOT_OWNER = -1;
    public static final int RELEASE_SUCCEEDED = 1;
    public static final int RESTORE_FAILED_DEFAULT = 0;
    public static final int RESTORE_FAILED_EXECUTION_CONFLICT = -7;
    public static final int RESTORE_FAILED_INVALID_PARAMS = -6;
    public static final int RESTORE_FAILED_INVALID_TYPE = -3;
    public static final int RESTORE_FAILED_NO_FD = -2;
    public static final int RESTORE_FAILED_NO_PERM = -1;
    public static final int RESTORE_FAILED_USER_NOT_READY = -4;
    public static final int RESTORE_FAILED_USER_SERVICE_NULL = -5;
    public static final int RESTORE_FINISH = 1;
    private static final int RESTORE_OPTION_CLEAN_AND_CLOSE_AGENT = 1;
    private static final int RESTORE_OPTION_CLEAN_DATA_ONLY = 2;
    private static final int RESTORE_OPTION_CLOSE_AGENT_ONLY = 4;
    private static final int RESTORE_OPTION_DO_NOTHING = 3;
    public static final int SNAPSHOT_FAILED_CFA_DISABLED = -5;
    public static final int SNAPSHOT_FAILED_DEFAULT = 0;
    public static final int SNAPSHOT_FAILED_EXECUTION_CONFLICT = -4;
    public static final int SNAPSHOT_FAILED_INVALID_PARAMS = -2;
    public static final int SNAPSHOT_FAILED_NO_PERM = -1;
    public static final int SNAPSHOT_FAILED_USER_SERVICE_ERROR = -3;
    public static final int SNAPSHOT_SUCCEEDED = 1;
    private static final String TAG = "OplusBackupManager";
    private final IBinder mICaller;
    private final OplusBackupServiceStateObserver mServiceStateObserver;
    private static final List<String> PRIVATE_PATH_WHITE_LIST = new ArrayList(List.of("com.oppo.daydreamvideo"));
    private static final Singleton<IOplusBackupManager> INSTANCE = new Singleton<IOplusBackupManager>() { // from class: com.oplus.app.backup.OplusBackupManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusBackupManager m744create() {
            try {
                IBinder oplusBackupBinder = ServiceManager.getService("backup").getExtension();
                return IOplusBackupManager.Stub.asInterface(oplusBackupBinder);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusAcquireResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusBackupResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusCancelResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusDetectResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusReleaseResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusRestoreResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusSnapshotResult {
    }

    private OplusBackupManager() {
        this.mICaller = new Binder();
        this.mServiceStateObserver = OplusBackupServiceStateObserver.getInstance();
    }

    private static IOplusBackupManager getService() {
        return (IOplusBackupManager) INSTANCE.get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusBackupManager INSTANCE = new OplusBackupManager();

        private LazyHolder() {
        }
    }

    public static OplusBackupManager getOplusBackupManager() {
        return LazyHolder.INSTANCE;
    }

    public int startBackupTask(Context context, OplusBackupParams params, IOplusBackupRestoreObserver observer) throws IOException {
        if (params == null || observer == null) {
            return -5;
        }
        if (!checkTarPath(context, params.backupToDir)) {
            Log.w(TAG, "target dir not allowed");
            observer.onError(params.backupToDir, FAIL_PARAM_ERROR, "Backup file not allow");
            return -5;
        }
        if (getService() != null) {
            OplusBmsCallbackController controller = new OplusBmsCallbackController(observer, params.backupToDir);
            try {
                return getService().startBackupTask(params, controller.getWritePip(), controller);
            } catch (RemoteException e) {
                Log.e(TAG, "oplusBackup failed");
                return 0;
            }
        }
        Log.e(TAG, "oplusBackup failed because service has not been created");
        return 0;
    }

    public int startRestoreTask(Context context, OplusRestoreParams params, IOplusBackupRestoreObserver observer) throws IOException {
        if (params == null || observer == null) {
            return -6;
        }
        if (getService() != null) {
            if (!isSrcDirsInvalid(context, params.srcDirs)) {
                observer.onError(params.packageName, FAIL_PARAM_ERROR, "Restore file not exist or not allowed");
                return -6;
            }
            new ArrayList();
            try {
                List<String> source = getSourceFilesList(params.srcDirs);
                int length = source.size();
                int result = 1;
                for (int i = 0; i < length; i++) {
                    OplusBmsCallbackController controller = new OplusBmsCallbackController(observer, source.get(i));
                    int restoreType = getRestoreType(i, length);
                    try {
                        result = getService().startRestoreTask(params.packageName, params.userId, controller.getReadPip(), controller, restoreType);
                    } catch (RemoteException e) {
                        Log.e(TAG, "oplusRestore failed");
                    }
                    if (controller.isCurrentTaskFailed() || result != 1) {
                        return result;
                    }
                }
                return result;
            } catch (IOException e2) {
                observer.onError(params.packageName, FAIL_PARAM_ERROR, e2.getMessage());
                return -6;
            }
        }
        Log.e(TAG, "oplusRestore failed because service has not been created");
        return 0;
    }

    public int startOperateSnapshotTask(OplusSnapshotParams params, IOplusBackupRestoreObserver observer) {
        if (params == null || observer == null || !isInvalidOperationType(params.getOperationType())) {
            return -2;
        }
        if (getService() != null) {
            OplusBmsCallbackController controller = new OplusBmsCallbackController(observer, params.getTargetPath());
            try {
                return getService().startOperateSnapshotTask(params, controller);
            } catch (RemoteException e) {
                Log.e(TAG, "startCreateSnapshotTask failed");
                return 0;
            }
        }
        Log.e(TAG, "oplus create snapshot failed because service has not been created");
        return 0;
    }

    public int acquireService() {
        return acquireService(null);
    }

    public int acquireService(IOplusBackupServiceStateObserver observer) {
        if (getService() != null) {
            if (observer != null) {
                try {
                    this.mServiceStateObserver.setObserver(observer);
                } catch (RemoteException e) {
                    Log.e(TAG, "acquireService failed");
                    return 0;
                }
            }
            return getService().acquireService(this.mICaller, this.mServiceStateObserver);
        }
        Log.e(TAG, "acquireService failed because service has not been created");
        return 0;
    }

    public int releaseService() {
        if (getService() != null) {
            try {
                return getService().releaseService(this.mServiceStateObserver);
            } catch (RemoteException e) {
                Log.e(TAG, "oplusRestore Init failed");
                return 0;
            }
        }
        Log.e(TAG, "releaseService failed because service has not been created");
        return 0;
    }

    public int cancelCurrentTask(String reason) {
        if (getService() != null) {
            try {
                return getService().cancelCurrentTask(reason);
            } catch (RemoteException e) {
                Log.e(TAG, "cancelCurrentTask failed");
                return 0;
            }
        }
        Log.e(TAG, "cancelCurrentTask failed because service has not been created");
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (r1.exists() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        r1.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
    
        if (r1.exists() == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.app.backup.OplusFileDetectResult detectAppFileContent(android.content.Context r9, java.lang.String r10, java.lang.String r11, int r12) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto La
            com.oplus.app.backup.OplusFileDetectResult r1 = new com.oplus.app.backup.OplusFileDetectResult
            r2 = -4
            r1.<init>(r2, r0)
            return r1
        La:
            android.app.backup.IOplusBackupManager r1 = getService()
            r2 = 0
            java.lang.String r3 = "OplusBackupManager"
            if (r1 == 0) goto Lb5
            java.io.File r1 = new java.io.File
            java.io.File r4 = r9.getCacheDir()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "detect_"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.util.Random r6 = new java.util.Random
            r6.<init>()
            r7 = 2147483647(0x7fffffff, float:NaN)
            int r6 = r6.nextInt(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r1.<init>(r4, r5)
            boolean r4 = r1.exists()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            if (r4 != 0) goto L5b
            boolean r4 = r1.createNewFile()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            if (r4 != 0) goto L5b
            java.lang.String r4 = "create cache file error"
            android.util.Log.e(r3, r4)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            com.oplus.app.backup.OplusFileDetectResult r4 = new com.oplus.app.backup.OplusFileDetectResult     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            boolean r0 = r1.exists()
            if (r0 == 0) goto L5a
            r1.delete()
        L5a:
            return r4
        L5b:
            android.app.backup.IOplusBackupManager r4 = getService()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            java.lang.String r5 = r1.getCanonicalPath()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            com.oplus.app.backup.OplusFileDetectResult r4 = r4.detectAppFileContent(r10, r11, r5, r12)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            int r5 = r4.getResult()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            r6 = 101(0x65, float:1.42E-43)
            if (r5 != r6) goto L7f
            com.oplus.app.backup.OplusFileDetectResult r5 = new com.oplus.app.backup.OplusFileDetectResult     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            r6 = 1
            r5.<init>(r6, r1, r12)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c android.os.RemoteException -> L9a
            boolean r0 = r1.exists()
            if (r0 == 0) goto L7e
            r1.delete()
        L7e:
            return r5
        L7f:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L89
            r1.delete()
        L89:
            return r4
        L8a:
            r0 = move-exception
            goto Lab
        L8c:
            r4 = move-exception
            java.lang.String r5 = "getFileInfo IOException"
            android.util.Log.e(r3, r5)     // Catch: java.lang.Throwable -> L8a
            boolean r3 = r1.exists()
            if (r3 == 0) goto Laa
            goto La7
        L9a:
            r4 = move-exception
            java.lang.String r5 = "getFileInfo RemoteException"
            android.util.Log.e(r3, r5)     // Catch: java.lang.Throwable -> L8a
            boolean r3 = r1.exists()
            if (r3 == 0) goto Laa
        La7:
            r1.delete()
        Laa:
            goto Lba
        Lab:
            boolean r2 = r1.exists()
            if (r2 == 0) goto Lb4
            r1.delete()
        Lb4:
            throw r0
        Lb5:
            java.lang.String r1 = "getFileInfo failed because service has not been created"
            android.util.Log.e(r3, r1)
        Lba:
            com.oplus.app.backup.OplusFileDetectResult r1 = new com.oplus.app.backup.OplusFileDetectResult
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.app.backup.OplusBackupManager.detectAppFileContent(android.content.Context, java.lang.String, java.lang.String, int):com.oplus.app.backup.OplusFileDetectResult");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
    
        if (0 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        r2.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a1, code lost:
    
        if (0 != 0) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplus.app.backup.OplusHashDetectResult calculateFileFingerprint(android.content.Context r11, java.lang.String r12, java.util.List<java.lang.String> r13, int r14) {
        /*
            r10 = this;
            java.lang.String r0 = "OplusBackupManager"
            if (r11 == 0) goto Lc1
            if (r12 == 0) goto Lc1
            if (r13 != 0) goto La
            goto Lc1
        La:
            android.app.backup.IOplusBackupManager r1 = getService()
            if (r1 == 0) goto Lb2
            r1 = 0
            r2 = 0
            int r3 = r13.size()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 <= r4) goto L6c
            java.lang.String r3 = "paths"
            java.lang.String r4 = ".in"
            java.io.File r5 = r11.getCacheDir()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            java.io.File r3 = java.io.File.createTempFile(r3, r4, r5)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            java.io.File r3 = r10.writePathsToFile(r13, r3)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r1 = r3
            java.lang.String r3 = "hash"
            java.lang.String r4 = ".out"
            java.io.File r5 = r11.getCacheDir()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            java.io.File r3 = java.io.File.createTempFile(r3, r4, r5)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r2 = r3
            android.app.backup.IOplusBackupManager r3 = getService()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            java.lang.String r6 = r1.getCanonicalPath()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            java.lang.String r7 = r2.getCanonicalPath()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r5 = 0
            r4 = r12
            r8 = r14
            com.oplus.app.backup.OplusHashDetectResult r3 = r3.calculateFileFingerprint(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            com.oplus.app.backup.OplusHashDetectResult$Builder r4 = new com.oplus.app.backup.OplusHashDetectResult$Builder     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r4.<init>()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            int r5 = r3.getResult()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            com.oplus.app.backup.OplusHashDetectResult$Builder r4 = r4.setResult(r5)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            com.oplus.app.backup.OplusHashDetectResult$Builder r4 = r4.setResultFile(r2)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            com.oplus.app.backup.OplusHashDetectResult r0 = r4.build()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            if (r1 == 0) goto L66
            r1.delete()
        L66:
            if (r2 == 0) goto L6b
            r2.delete()
        L6b:
            return r0
        L6c:
            android.app.backup.IOplusBackupManager r4 = getService()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            r7 = 0
            r8 = 0
            r5 = r12
            r6 = r13
            r9 = r14
            com.oplus.app.backup.OplusHashDetectResult r0 = r4.calculateFileFingerprint(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L86 android.os.RemoteException -> L95
            if (r1 == 0) goto L7e
            r1.delete()
        L7e:
            if (r2 == 0) goto L83
            r2.delete()
        L83:
            return r0
        L84:
            r0 = move-exception
            goto La7
        L86:
            r3 = move-exception
            java.lang.String r4 = "calculateFileFingerprint IOException"
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L92
            r1.delete()
        L92:
            if (r2 == 0) goto Lb2
            goto La3
        L95:
            r3 = move-exception
            java.lang.String r4 = "calculateFileFingerprint RemoteException"
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto La1
            r1.delete()
        La1:
            if (r2 == 0) goto Lb2
        La3:
            r2.delete()
            goto Lb2
        La7:
            if (r1 == 0) goto Lac
            r1.delete()
        Lac:
            if (r2 == 0) goto Lb1
            r2.delete()
        Lb1:
            throw r0
        Lb2:
            com.oplus.app.backup.OplusHashDetectResult$Builder r0 = new com.oplus.app.backup.OplusHashDetectResult$Builder
            r0.<init>()
            r1 = 0
            com.oplus.app.backup.OplusHashDetectResult$Builder r0 = r0.setResult(r1)
            com.oplus.app.backup.OplusHashDetectResult r0 = r0.build()
            return r0
        Lc1:
            com.oplus.app.backup.OplusHashDetectResult$Builder r0 = new com.oplus.app.backup.OplusHashDetectResult$Builder
            r0.<init>()
            r1 = -4
            com.oplus.app.backup.OplusHashDetectResult$Builder r0 = r0.setResult(r1)
            com.oplus.app.backup.OplusHashDetectResult r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.app.backup.OplusBackupManager.calculateFileFingerprint(android.content.Context, java.lang.String, java.util.List, int):com.oplus.app.backup.OplusHashDetectResult");
    }

    public List<OplusPackageFreezeData> getBackupProcessList() {
        if (getService() != null) {
            try {
                return getService().getBackupProcessList();
            } catch (RemoteException e) {
                Log.e(TAG, "getBackupProcessList failed");
            }
        } else {
            Log.e(TAG, "getBackupProcessList failed because service has not been created");
        }
        return Collections.emptyList();
    }

    public void restoreApk(String packageName, String path, IOplusBackupInstallObserver observer, String signature, int flags) {
        if (TextUtils.isEmpty(packageName) || TextUtils.isEmpty(path)) {
            notifyInstallResult(observer, -2, "packageName or path null");
            return;
        }
        if (getService() != null) {
            try {
                getService().restoreApk(packageName, path, new InstallObserverImpl(observer), signature, flags);
            } catch (RemoteException e) {
                Log.e(TAG, "restoreApk failed");
            }
        } else {
            Log.e(TAG, "restoreApk failed because service has not been created");
            notifyInstallResult(observer, -1, "bms service not find");
        }
    }

    public List<String> getBackupFilterRule(String packageName) {
        if (getService() != null) {
            try {
                StringParceledListSlice filterList = getService().getBackupFilterRule(packageName);
                if (filterList != null) {
                    return filterList.getList();
                }
                return null;
            } catch (RemoteException e) {
                Log.e(TAG, "getBackupFilterRule failed");
            }
        } else {
            Log.e(TAG, "getBackupFilterRule failed because service has not been created");
        }
        return null;
    }

    public void handleBackupSchemeFieldError(String packageName) {
        if (getService() != null) {
            try {
                getService().handleBackupSchemeFieldError(packageName);
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "handleBackupSchemeFieldError failed");
                return;
            }
        }
        Log.e(TAG, "handleBackupSchemeFieldError failed because service has not been created");
    }

    public String getSnapshotSpecialCode(String packageName) {
        if (getService() != null) {
            try {
                return getService().getSnapshotSpecialCode(packageName);
            } catch (RemoteException e) {
                Log.e(TAG, "getSpecialCode failed");
                return "";
            }
        }
        Log.e(TAG, "getSpecialCode failed because service has not been created");
        return "";
    }

    private boolean checkTarPath(Context context, String tarPath) throws IOException {
        if (tarPath == null || context == null) {
            return false;
        }
        File tarFile = new File(tarPath);
        if (tarFile.isDirectory()) {
            Log.e(TAG, "target is not a file, not allow!");
            return false;
        }
        return isPathInPrivateDir(context, tarPath);
    }

    private boolean isSrcDirsInvalid(Context context, List<String> paths) throws IOException {
        if (context == null || paths.isEmpty()) {
            return false;
        }
        for (String path : paths) {
            if (!new File(path).exists() || !isPathInPrivateDir(context, path)) {
                return false;
            }
        }
        return true;
    }

    private boolean isPathInPrivateDir(Context context, String path) throws IOException {
        if (PRIVATE_PATH_WHITE_LIST.contains(context.getPackageName()) && OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.pms_sellmode")) {
            return true;
        }
        String realPath = new File(path).getCanonicalPath();
        String canonicalPath = context.getDataDir().getCanonicalPath();
        return realPath.startsWith(canonicalPath);
    }

    private int getRestoreType(int currentIndex, int length) {
        if (currentIndex == 0) {
            return length == 1 ? 1 : 2;
        }
        if (currentIndex == length - 1) {
            return 4;
        }
        return 3;
    }

    private List<String> getSourceFilesList(List<String> source) throws IOException {
        List<String> output = new ArrayList<>();
        for (int i = 0; i < source.size(); i++) {
            File file = new File(source.get(i));
            if (file.isDirectory()) {
                File[] tarFiles = file.listFiles();
                for (File tarFile : tarFiles) {
                    if (tarFile.isDirectory()) {
                        throw new IOException("File is Dir, not Tar file");
                    }
                    output.add(tarFile.getCanonicalPath());
                }
            } else {
                output.add(file.getCanonicalPath());
            }
        }
        return output;
    }

    private boolean isInvalidOperationType(int type) {
        return type == 1 || type == 2 || type == 3;
    }

    private File writePathsToFile(List<String> paths, File inFile) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(inFile));
        try {
            for (String path : paths) {
                writer.write(path);
                writer.newLine();
            }
            writer.close();
            return inFile;
        } catch (Throwable th) {
            try {
                writer.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void notifyInstallResult(IOplusBackupInstallObserver observer, int resultCode, String errorMsg) {
        Intent intent = new Intent();
        intent.putExtra("android.content.pm.extra.STATUS", resultCode);
        intent.putExtra("android.content.pm.extra.STATUS_MESSAGE", errorMsg);
        observer.onInstallComplete(intent);
    }
}
