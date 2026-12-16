package com.oplus.oms.split.splitinstall;

import com.oplus.oms.split.common.FileUtil;
import com.oplus.oms.split.common.SplitLog;
import com.oplus.oms.split.splitrequest.SplitInfo;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class SplitLibExtractor implements Closeable {
    private static final String LOCK_FILENAME = "SplitLib.lock";
    private static final String TAG = "Split:LibExtractor";
    private final FileLock mCacheLock;
    private final File mLibDir;
    private final FileChannel mLockChannel;
    private final RandomAccessFile mLockRaf;
    private final File mSourceApk;

    public SplitLibExtractor(File sourceApk, File libDir) throws IOException {
        this.mSourceApk = sourceApk;
        this.mLibDir = libDir;
        File lockFile = new File(libDir, LOCK_FILENAME);
        this.mLockRaf = new RandomAccessFile(lockFile, "rw");
        try {
            this.mLockChannel = this.mLockRaf.getChannel();
            try {
                SplitLog.d(TAG, "Blocking on lock " + lockFile.getPath(), new Object[0]);
                this.mCacheLock = this.mLockChannel.lock();
                SplitLog.d(TAG, lockFile.getPath() + " locked", new Object[0]);
            } catch (IOException | RuntimeException var5) {
                FileUtil.closeQuietly(this.mLockChannel);
                throw var5;
            }
        } catch (RuntimeException var6) {
            FileUtil.closeQuietly(this.mLockRaf);
            throw var6;
        }
    }

    public List<File> load(SplitInfo.LibData libData, boolean forceReload) throws IOException {
        List<File> files;
        if (libData == null) {
            return null;
        }
        if (!this.mCacheLock.isValid()) {
            throw new IllegalStateException("SplitLibExtractor was closed");
        }
        if (!forceReload) {
            try {
                files = loadExistingExtractions(libData.getLibs());
            } catch (IOException e) {
                SplitLog.w(TAG, "Failed to reload existing extracted lib files, falling back to fresh extraction " + e.getMessage(), new Object[0]);
                files = performExtractions(libData);
            }
        } else {
            files = performExtractions(libData);
        }
        SplitLog.d(TAG, "load found " + files.size() + " lib files", new Object[0]);
        return files;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b9 A[Catch: all -> 0x0299, TryCatch #3 {all -> 0x0299, blocks: (B:3:0x000e, B:4:0x0035, B:6:0x003b, B:9:0x0051, B:12:0x0058, B:19:0x0060, B:22:0x0067, B:24:0x007f, B:99:0x008d, B:27:0x0091, B:34:0x00dd, B:43:0x00ef, B:45:0x00f8, B:48:0x0126, B:49:0x0179, B:52:0x018c, B:54:0x01b9, B:56:0x01c2, B:61:0x01e8, B:65:0x0154, B:75:0x014c, B:82:0x0149, B:90:0x01f5, B:95:0x0206, B:96:0x0228, B:102:0x0229, B:103:0x0249, B:114:0x0252, B:118:0x026a, B:119:0x0298), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e8 A[Catch: all -> 0x0299, TryCatch #3 {all -> 0x0299, blocks: (B:3:0x000e, B:4:0x0035, B:6:0x003b, B:9:0x0051, B:12:0x0058, B:19:0x0060, B:22:0x0067, B:24:0x007f, B:99:0x008d, B:27:0x0091, B:34:0x00dd, B:43:0x00ef, B:45:0x00f8, B:48:0x0126, B:49:0x0179, B:52:0x018c, B:54:0x01b9, B:56:0x01c2, B:61:0x01e8, B:65:0x0154, B:75:0x014c, B:82:0x0149, B:90:0x01f5, B:95:0x0206, B:96:0x0228, B:102:0x0229, B:103:0x0249, B:114:0x0252, B:118:0x026a, B:119:0x0298), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<java.io.File> performExtractions(com.oplus.oms.split.splitrequest.SplitInfo.LibData r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.oms.split.splitinstall.SplitLibExtractor.performExtractions(com.oplus.oms.split.splitrequest.SplitInfo$LibData):java.util.List");
    }

    private SplitInfo.LibData.Lib findLib(String libName, List<SplitInfo.LibData.Lib> libs) {
        if (libs == null || libs.isEmpty()) {
            return null;
        }
        for (SplitInfo.LibData.Lib lib : libs) {
            if (lib.getName().equals(libName)) {
                return lib;
            }
        }
        return null;
    }

    private List<File> loadExistingExtractions(List<SplitInfo.LibData.Lib> libs) throws IOException {
        SplitLog.d(TAG, "loading existing lib files", new Object[0]);
        if (libs == null) {
            SplitLog.w(TAG, "loading existing lib files null", new Object[0]);
            return Collections.emptyList();
        }
        File[] files = this.mLibDir.listFiles();
        if (files == null || files.length <= 0) {
            throw new IOException("Missing extracted lib file '" + this.mLibDir.getPath() + "'");
        }
        List<File> libFiles = new ArrayList<>(files.length);
        for (SplitInfo.LibData.Lib lib : libs) {
            boolean hasSo = false;
            for (File file : files) {
                if (lib.getName().equals(file.getName())) {
                    hasSo = true;
                    libFiles.add(file);
                }
            }
            if (!hasSo) {
                throw new IOException("Invalid extracted lib: file " + lib.getName() + "is not existing!");
            }
        }
        SplitLog.d(TAG, "Existing lib files loaded", new Object[0]);
        return libFiles;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.mLockChannel != null && this.mLockChannel.isOpen()) {
            try {
                this.mLockChannel.close();
            } catch (IOException e) {
                throw new IOException("lockChannel.close error");
            }
        } else {
            SplitLog.d(TAG, "lockChannel may has closed" + this.mLockChannel, new Object[0]);
        }
        if (this.mLockRaf != null) {
            try {
                this.mLockRaf.close();
            } catch (IOException e2) {
                throw new IOException("lockRaf.close error");
            }
        } else {
            SplitLog.d(TAG, "lockRaf may has closed ", new Object[0]);
        }
        if (this.mCacheLock != null && this.mCacheLock.isValid()) {
            try {
                this.mCacheLock.release();
            } catch (IOException e3) {
                throw new IOException("cacheLock.close error");
            }
        } else {
            SplitLog.d(TAG, "cacheLock may has closed " + this.mCacheLock, new Object[0]);
        }
    }
}
