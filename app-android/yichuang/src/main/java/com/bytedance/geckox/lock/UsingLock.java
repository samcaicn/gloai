package com.bytedance.geckox.lock;

import android.os.Process;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.utils.ChannelState;
import com.bytedance.geckox.utils.FileLock;
import com.bytedance.geckox.utils.FileUtils;
import com.bytedance.geckox.utils.IOSerialExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UsingLock {
    public static final String LOCK_FILE_NAME = "using.lock";
    private static final Map<String, Pair<FileLock, AtomicLong>> MAP = new HashMap();

    public static void lockIfNeeded(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = MAP;
        synchronized (map) {
            Pair<FileLock, AtomicLong> pair = (Pair) ZeusTransformUtils.preCheckCast(map.get(str), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (pair == null) {
                Pair<FileLock, AtomicLong> pair2 = new Pair<>(FileLock.lockFileSegment(str, Process.myPid()), new AtomicLong(0L));
                map.put(str, pair2);
                pair = pair2;
            }
            ((AtomicLong) ZeusTransformUtils.preCheckCast(pair.second, AtomicLong.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).incrementAndGet();
        }
    }

    public static void unlockIfNeeded(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = MAP;
        synchronized (map) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(map.get(str), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (pair == null) {
                throw new RuntimeException("using.lock illegal state");
            }
            long decrementAndGet = ((AtomicLong) ZeusTransformUtils.preCheckCast(pair.second, AtomicLong.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).decrementAndGet();
            if (decrementAndGet < 0) {
                throw new RuntimeException("using.lock count illegal");
            }
            if (decrementAndGet == 0) {
                ((FileLock) ZeusTransformUtils.preCheckCast(pair.first, FileLock.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).unlockFile();
                map.remove(str);
            }
        }
    }

    public static boolean cleanIfNeeded(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = MAP;
        synchronized (map) {
            FileLock tryLock = FileLock.tryLock(str);
            if (tryLock == null) {
                return false;
            }
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(map.get(str), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (pair != null && ((AtomicLong) ZeusTransformUtils.preCheckCast(pair.second, AtomicLong.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get() != 0) {
                tryLock.unlockFile();
                FileLock.lockFileSegment(str, Process.myPid());
                return false;
            }
            File parentFile = new File(str).getParentFile();
            final File file = new File(parentFile.getAbsolutePath() + ChannelState.PENDING_DELETE);
            boolean renameTo = parentFile.renameTo(file);
            tryLock.unlockFile();
            tryLock.release();
            if (renameTo) {
                IOSerialExecutor.getInstance().execute(new Runnable() { // from class: com.bytedance.geckox.lock.UsingLock.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FileUtils.delete(file);
                    }
                });
            }
            return renameTo;
        }
    }
}
