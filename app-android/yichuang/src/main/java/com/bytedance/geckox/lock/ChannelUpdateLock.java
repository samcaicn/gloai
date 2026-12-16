package com.bytedance.geckox.lock;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.utils.ExceptionUtils;
import com.bytedance.geckox.utils.FileLock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChannelUpdateLock {
    public static final String LOCK_FILE_NAME = "update.lock";
    private static final Map<String, Lock> LOCK_MAP = new HashMap();
    private FileLock mFileLock;
    private String mPath;

    private ChannelUpdateLock(String str, FileLock fileLock) {
        this.mPath = str;
        this.mFileLock = fileLock;
    }

    public static ChannelUpdateLock tryLock(String str) throws Exception {
        Map<String, Lock> map = LOCK_MAP;
        synchronized (map) {
            Lock lock = (Lock) ZeusTransformUtils.preCheckCast(map.get(str), Lock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            if (!lock.tryLock()) {
                return null;
            }
            try {
                FileLock tryLockIfNeedClose = FileLock.tryLockIfNeedClose(str);
                if (tryLockIfNeedClose == null) {
                    lock.unlock();
                    return null;
                }
                return new ChannelUpdateLock(str, tryLockIfNeedClose);
            } catch (Exception e) {
                lock.unlock();
                ExceptionUtils.throwIfDebug(new RuntimeException(e));
                return null;
            }
        }
    }

    public void unLock() {
        Map<String, Lock> map = LOCK_MAP;
        synchronized (map) {
            try {
                this.mFileLock.unlockFile();
                this.mFileLock.release();
                ((Lock) ZeusTransformUtils.preCheckCast(map.get(this.mPath), Lock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unlock();
            } catch (Throwable th) {
                ((Lock) ZeusTransformUtils.preCheckCast(LOCK_MAP.get(this.mPath), Lock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unlock();
                throw th;
            }
        }
    }
}
