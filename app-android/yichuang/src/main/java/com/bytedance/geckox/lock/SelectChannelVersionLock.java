package com.bytedance.geckox.lock;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.utils.FileLock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SelectChannelVersionLock {
    public static final String LOCK_FILE_NAME = "select.lock";
    private static final Map<String, Lock> LOCK_MAP = new HashMap();
    private static ReentrantLock sReentrantLock = new ReentrantLock();
    private FileLock mFileLock;
    private String mPath;

    private SelectChannelVersionLock(String str, FileLock fileLock) {
        this.mPath = str;
        this.mFileLock = fileLock;
    }

    public static SelectChannelVersionLock lock(String str) throws Throwable {
        FileLock fileLock;
        sReentrantLock.lock();
        Lock lock = null;
        try {
            fileLock = FileLock.lockFile(str);
            try {
                Map<String, Lock> map = LOCK_MAP;
                Lock lock2 = (Lock) ZeusTransformUtils.preCheckCast(map.get(str), Lock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lock2 == null) {
                    try {
                        lock = new ReentrantLock();
                        map.put(str, lock);
                    } catch (Throwable th) {
                        th = th;
                        lock = lock2;
                        sReentrantLock.unlock();
                        if (lock != null) {
                            lock.unlock();
                        }
                        if (fileLock != null) {
                            fileLock.unlockFile();
                            fileLock.release();
                        }
                        throw th;
                    }
                } else {
                    lock = lock2;
                }
                lock.lock();
                return new SelectChannelVersionLock(str, fileLock);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileLock = null;
        }
    }

    public void unLock() {
        try {
            this.mFileLock.unlockFile();
            this.mFileLock.release();
            Lock lock = (Lock) ZeusTransformUtils.preCheckCast(LOCK_MAP.get(this.mPath), Lock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lock == null) {
                return;
            }
            lock.unlock();
        } finally {
            sReentrantLock.unlock();
        }
    }
}
