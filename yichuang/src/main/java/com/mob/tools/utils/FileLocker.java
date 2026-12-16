package com.mob.tools.utils;

import android.os.SystemClock;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FileLocker implements PublicMemberKeeper {
    private FileOutputStream a;
    private FileLock b;
    private FileChannel c;

    private boolean a(boolean z) {
        if (z) {
            this.b = this.c.lock();
        } else {
            this.b = this.c.tryLock();
        }
        return this.b != null;
    }

    public synchronized boolean lock(boolean z) {
        return lock(z, z ? 1000L : 500L, 16L);
    }

    public synchronized void release() {
        if (this.a == null) {
            return;
        }
        unlock();
        v.a(this.c, this.a);
        this.c = null;
        this.a = null;
    }

    public synchronized void setLockFile(String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            this.a = fileOutputStream;
            this.c = fileOutputStream.getChannel();
        } catch (Throwable unused) {
            v.a(this.c, this.a);
        }
    }

    public synchronized void unlock() {
        FileLock fileLock = this.b;
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } catch (Throwable unused) {
        }
        this.b = null;
    }

    public synchronized boolean lock(boolean z, long j, long j2) {
        boolean z2;
        if (this.a == null) {
            return false;
        }
        try {
            return a(z);
        } catch (Throwable th) {
            if (j > 0 && ((th instanceof OverlappingFileLockException) || (th instanceof IOException))) {
                long elapsedRealtime = SystemClock.elapsedRealtime() + j;
                while (true) {
                    if (j <= 0) {
                        z2 = false;
                        break;
                    }
                    try {
                        Thread.sleep(j2);
                    } catch (Throwable unused) {
                    }
                    try {
                        j = elapsedRealtime - SystemClock.elapsedRealtime();
                        z2 = a(z);
                        break;
                    } catch (Throwable th2) {
                        if (!(th2 instanceof OverlappingFileLockException) && !(th2 instanceof IOException)) {
                            MobLog.getInstance().w(th);
                            j = -1;
                        }
                        if (j <= 0) {
                            MobLog.getInstance().w("OverlappingFileLockException or IOExcept timeout");
                        }
                    }
                }
                if (j > 0) {
                    return z2;
                }
            } else {
                MobLog.getInstance().w(th);
            }
            FileLock fileLock = this.b;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Throwable unused2) {
                }
                this.b = null;
            }
            v.a(this.c, this.a);
            return false;
        }
    }

    public synchronized void lock(Runnable runnable, boolean z) {
        if (lock(z) && runnable != null) {
            runnable.run();
        }
    }
}
