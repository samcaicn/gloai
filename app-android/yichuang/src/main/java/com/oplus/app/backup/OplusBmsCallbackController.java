package com.oplus.app.backup;

import android.app.backup.IOplusBmsCallbackController;
import android.os.FileUtils;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBmsCallbackController extends IOplusBmsCallbackController.Stub {
    private static final boolean DEBUG = false;
    private static final String TAG = "BmsCallbackController";
    private final String mBackupFileDir;
    private final IOplusBackupRestoreObserver mClientObserver;
    private boolean mCurrentTaskFailed = false;
    private boolean mIsBackup = false;
    private final ParcelFileDescriptor[] mPipes;
    private long mRestoreSize;

    public OplusBmsCallbackController(IOplusBackupRestoreObserver clientObserver, String backupFileDir) {
        this.mClientObserver = (IOplusBackupRestoreObserver) Objects.requireNonNull(clientObserver, "clientObserver can not be null");
        this.mBackupFileDir = (String) Objects.requireNonNull(backupFileDir, "backupFileDir can not be null");
        try {
            this.mPipes = ParcelFileDescriptor.createPipe();
        } catch (IOException e) {
            throw new RuntimeException("create pipe failed!", e);
        }
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onStartBackup() throws RemoteException {
        final File bakFile = new File(this.mBackupFileDir);
        createNewFile(bakFile);
        this.mIsBackup = true;
        Thread clientCopyThread = new Thread("backup_caller_thread") { // from class: com.oplus.app.backup.OplusBmsCallbackController.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                FileOutputStream fileOutputStream;
                try {
                    fileOutputStream = new FileOutputStream(bakFile);
                    try {
                    } finally {
                    }
                } catch (IOException e) {
                    Log.w(OplusBmsCallbackController.TAG, "FileUtils.copy stopped");
                }
                if (OplusBmsCallbackController.this.mPipes[0] == null) {
                    throw new IOException("mPipes[0] is null");
                }
                FileUtils.copy(OplusBmsCallbackController.this.mPipes[0].getFileDescriptor(), fileOutputStream.getFD());
                fileOutputStream.close();
                if (!OplusBmsCallbackController.this.mCurrentTaskFailed) {
                    OplusBmsCallbackController.this.mClientObserver.onSucceed(OplusBmsCallbackController.this.mBackupFileDir);
                }
            }
        };
        clientCopyThread.start();
        this.mClientObserver.onStart(this.mBackupFileDir);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onBackupPackage(String packageName) throws RemoteException {
        this.mClientObserver.onPackage(packageName);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onBackupUpdate(String packageName, long nowRead, long totalRead) throws RemoteException {
        this.mClientObserver.onUpdate(this.mBackupFileDir, nowRead, totalRead);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onEndBackup() throws RemoteException {
        closePipe(this.mPipes[0]);
        this.mClientObserver.onEnd();
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onStartRestore() throws RemoteException {
        final File bakFile = new File(this.mBackupFileDir);
        if (bakFile.exists()) {
            this.mRestoreSize = bakFile.length();
            Thread restoreCallerThread = new Thread("restore_caller_thread") { // from class: com.oplus.app.backup.OplusBmsCallbackController.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(bakFile);
                        try {
                            if (OplusBmsCallbackController.this.mPipes[1] == null) {
                                throw new IOException("mPipes[0] is null");
                            }
                            FileUtils.copy(fileInputStream.getFD(), OplusBmsCallbackController.this.mPipes[1].getFileDescriptor());
                            fileInputStream.close();
                        } finally {
                        }
                    } catch (IOException e) {
                        Log.e(OplusBmsCallbackController.TAG, "FileUtils.copy failed");
                    }
                }
            };
            restoreCallerThread.start();
            this.mClientObserver.onStart(this.mBackupFileDir);
            return;
        }
        throw new RemoteException("Restore file not exist!");
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onRestorePackage(String packageName) throws RemoteException {
        this.mClientObserver.onPackage(packageName);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onRestoreUpdate(String packageName, long nowRead) throws RemoteException {
        this.mClientObserver.onUpdate(this.mBackupFileDir, nowRead, this.mRestoreSize);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onEndRestore() throws RemoteException {
        closePipe(this.mPipes[1]);
        this.mClientObserver.onEnd();
        if (!this.mCurrentTaskFailed) {
            this.mClientObserver.onSucceed(this.mBackupFileDir);
        }
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onTimeout() throws RemoteException {
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onSucceed(String msg) throws RemoteException {
        this.mClientObserver.onSucceed(this.mBackupFileDir);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onError(String pkgName, int errorCode, String errorMsg) throws RemoteException {
        this.mCurrentTaskFailed = true;
        closePipe(this.mPipes[0]);
        closePipe(this.mPipes[1]);
        File errorFile = new File(this.mBackupFileDir);
        if (errorFile.exists() && this.mIsBackup) {
            errorFile.delete();
            Log.d(TAG, "Delete errorFile");
        }
        this.mClientObserver.onError(this.mBackupFileDir, errorCode, errorMsg);
    }

    @Override // android.app.backup.IOplusBmsCallbackController
    public void onLaunchIntercept(String packageName) {
        this.mClientObserver.onLaunchIntercept(packageName);
    }

    public ParcelFileDescriptor getReadPip() {
        if (this.mPipes == null) {
            return null;
        }
        return this.mPipes[0];
    }

    public ParcelFileDescriptor getWritePip() {
        if (this.mPipes == null) {
            return null;
        }
        return this.mPipes[1];
    }

    public boolean isCurrentTaskFailed() {
        return this.mCurrentTaskFailed;
    }

    private void createNewFile(File file) {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            Log.w(TAG, "createFileRecursively: error");
        }
    }

    private void closePipe(ParcelFileDescriptor pipe) {
        if (pipe != null) {
            try {
                pipe.close();
            } catch (IOException e) {
            }
        }
    }
}
