package org.chromium.android_webview;

import WV.AbstractC1410lN;
import WV.C1670pR;
import WV.U7;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.Trace;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
abstract class AwDataDirLock {
    private static FileLock sExclusiveFileLock;
    private static RandomAccessFile sLockFile;

    public static String a(U7 u7) {
        StringBuilder sb = new StringBuilder("Using WebView from more than one process at once with the same data directory is not supported. https://crbug.com/558377 : Current process ");
        int myPid = Process.myPid();
        sb.append(Application.getProcessName() + " (pid " + myPid + ")");
        sb.append(", lock owner ");
        if (u7 != null) {
            sb.append(u7.toString());
            try {
                Os.kill(u7.a, 0);
            } catch (ErrnoException e) {
                int i = e.errno;
                if (i == OsConstants.ESRCH) {
                    sb.append(" doesn't exist!");
                } else if (i == OsConstants.EPERM) {
                    sb.append(" pid has been reused!");
                } else {
                    sb.append(" status unknown!");
                }
            }
        } else {
            sb.append(" unknown");
        }
        return sb.toString();
    }

    public static void b(Context context) {
        U7 u7;
        AbstractC1410lN.a("AwDataDirLock.lock");
        try {
            C1670pR e = C1670pR.e();
            try {
                if (sExclusiveFileLock != null) {
                    e.close();
                    Trace.endSection();
                    return;
                }
                if (sLockFile == null) {
                    File file = new File(PathUtils.b(0), "webview_data.lock");
                    try {
                        sLockFile = new RandomAccessFile(file, "rw");
                    } catch (IOException e2) {
                        throw new RuntimeException("Failed to create lock file ".concat(String.valueOf(file)), e2);
                    }
                }
                for (int i = 1; i <= 16; i++) {
                    try {
                        sExclusiveFileLock = sLockFile.getChannel().tryLock();
                    } catch (IOException unused) {
                    }
                    if (sExclusiveFileLock != null) {
                        int myPid = Process.myPid();
                        String processName = Application.getProcessName();
                        RandomAccessFile randomAccessFile = sLockFile;
                        try {
                            randomAccessFile.setLength(0L);
                            randomAccessFile.writeInt(myPid);
                            randomAccessFile.writeUTF(processName);
                            break;
                        } catch (IOException e3) {
                            Log.w("cr_AwDataDirLock", "Failed to write info to lock file", e3);
                        }
                    } else {
                        if (i == 16) {
                            break;
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                RandomAccessFile randomAccessFile2 = sLockFile;
                try {
                    u7 = new U7(randomAccessFile2.readInt(), randomAccessFile2.readUTF());
                } catch (IOException unused3) {
                    u7 = null;
                }
                String a = a(u7);
                if (context.getApplicationInfo().targetSdkVersion < 28) {
                    Log.w("cr_AwDataDirLock", a);
                    e.close();
                    Trace.endSection();
                    return;
                }
                throw new RuntimeException(a);
            } catch (Throwable th) {
                try {
                    e.close();
                } catch (Throwable unused4) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable unused5) {
            }
            throw th2;
        }
    }
}
