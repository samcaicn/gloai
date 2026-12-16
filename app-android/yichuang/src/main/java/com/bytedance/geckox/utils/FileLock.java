package com.bytedance.geckox.utils;

import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FileLock {
    private static final Map<String, Integer> MAP = new HashMap();
    public static final String TAG = "gecko-file-lock";
    private final int fd;
    private final String path;

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i) throws Exception;

    private static native void nLockFileSegment(int i, int i2) throws Exception;

    private static native void nRelease(int i) throws Exception;

    private static native boolean nTryLock(int i) throws Exception;

    private static native void nUnlockFile(int i) throws Exception;

    static {
        LibLoader.loadLib("file_lock");
    }

    private FileLock(String str, int i) {
        this.path = str;
        this.fd = i;
    }

    public static FileLock lockFile(String str) {
        try {
            int fd = getFD(str);
            nLockFile(fd);
            return new FileLock(str, fd);
        } catch (Exception e) {
            throw new RuntimeException("lock failed, file:" + str + ", pid:" + Process.myPid() + " caused by:" + e.getMessage());
        }
    }

    public static FileLock tryLock(String str) {
        try {
            int fd = getFD(str);
            if (nTryLock(fd)) {
                return new FileLock(str, fd);
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e.getMessage());
        }
    }

    public static FileLock tryLockIfNeedClose(String str) throws Exception {
        try {
            int fd = getFD(str);
            if (!nTryLock(fd)) {
                new FileLock(str, fd).release();
                return null;
            }
            return new FileLock(str, fd);
        } catch (Exception e) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e.getMessage());
        }
    }

    public static FileLock lockFileSegment(String str, int i) {
        try {
            int fd = getFD(str);
            nLockFileSegment(fd, i);
            return new FileLock(str, fd);
        } catch (Exception e) {
            throw new RuntimeException("lock segment failed, file:" + str + " caused by:" + e.getMessage());
        }
    }

    private static int getFD(String str) throws Exception {
        Integer num;
        Map<String, Integer> map = MAP;
        synchronized (map) {
            num = (Integer) ZeusTransformUtils.preCheckCast(map.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num == null) {
                new File(str).getParentFile().mkdirs();
                num = Integer.valueOf(nGetFD(str));
                map.put(str, num);
            }
        }
        return num.intValue();
    }

    public void unlockFile() {
        try {
            nUnlockFile(this.fd);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.path);
        }
    }

    public void release() {
        Integer num;
        Map<String, Integer> map = MAP;
        synchronized (map) {
            num = (Integer) ZeusTransformUtils.preCheckCast(map.remove(this.path), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        try {
            nRelease(num.intValue());
        } catch (Exception e) {
            throw new RuntimeException("release lock failed, file:" + this.path + " caused by:" + e.getMessage());
        }
    }
}
