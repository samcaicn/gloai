package com.bytedance.geckox.loader;

import com.bytedance.geckox.clean.ChannelCleanHelper;
import com.bytedance.geckox.lock.SelectChannelVersionLock;
import com.bytedance.geckox.lock.UsingLock;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.meta.MetaDataManager;
import com.bytedance.geckox.utils.ExceptionUtils;
import com.bytedance.geckox.utils.FileLock;
import com.bytedance.geckox.utils.ResVersionUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ChannelVerLoader {
    private String accessKey;
    private String mAccessKeyDir;
    private String mChannel;
    private volatile FileLoader mFileLoader;
    private volatile Long mLatestVersion;
    private AtomicBoolean mReleased = new AtomicBoolean(false);
    private volatile File mVersionDir;

    public ChannelVerLoader(String str, String str2, String str3) {
        this.accessKey = str;
        this.mAccessKeyDir = str2;
        this.mChannel = str3;
    }

    public final InputStream load(String str) throws Throwable {
        return getFileLoader(this.mChannel).load(getFilePath(this.mChannel, str));
    }

    public final boolean exist(String str) throws Throwable {
        return getFileLoader(this.mChannel).exist(getFilePath(this.mChannel, str));
    }

    private synchronized FileLoader getFileLoader(String str) throws Throwable {
        if (this.mFileLoader != null) {
            return this.mFileLoader;
        }
        File curChannelLatestVersion = getCurChannelLatestVersion(str);
        if (curChannelLatestVersion == null) {
            MetaDataManager.INSTANCE.resourceAccessUpdateMetaData(this.accessKey, str, "null", "1", "false", System.currentTimeMillis());
            throw new FileNotFoundException("channel no exist，channel:" + str);
        }
        MetaDataManager.INSTANCE.resourceAccessUpdateMetaData(this.accessKey, str, curChannelLatestVersion.getName(), "1", "true", System.currentTimeMillis());
        File file = new File(curChannelLatestVersion, "res");
        if (file.exists() && file.isDirectory()) {
            this.mFileLoader = new FileLoader(curChannelLatestVersion);
            return this.mFileLoader;
        }
        throw new RuntimeException("can not find res, dir:" + curChannelLatestVersion.getAbsolutePath());
    }

    private String getFilePath(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    private synchronized File getCurChannelLatestVersion(String str) throws Throwable {
        if (this.mVersionDir != null) {
            return this.mVersionDir;
        }
        SelectChannelVersionLock lock = SelectChannelVersionLock.lock(this.mAccessKeyDir + File.separator + str + File.separator + SelectChannelVersionLock.LOCK_FILE_NAME);
        try {
            if (this.mLatestVersion == null) {
                this.mLatestVersion = ResVersionUtils.getLatestChannelVersion(new File(this.mAccessKeyDir, str));
            }
            if (this.mLatestVersion == null) {
                return null;
            }
            File file = new File(this.mAccessKeyDir, File.separator + str + File.separator + this.mLatestVersion + File.separator + UsingLock.LOCK_FILE_NAME);
            this.mVersionDir = file.getParentFile();
            UsingLock.lockIfNeeded(file.getAbsolutePath());
            return this.mVersionDir;
        } finally {
            lock.unLock();
        }
    }

    public Long getVersion() {
        return this.mLatestVersion;
    }

    public String getChannel() {
        return this.mChannel;
    }

    private void clean() throws Throwable {
        SelectChannelVersionLock lock = SelectChannelVersionLock.lock(this.mAccessKeyDir + File.separator + this.mChannel + File.separator + SelectChannelVersionLock.LOCK_FILE_NAME);
        GeckoLogger.d(FileLock.TAG, "channel version loader clean");
        try {
            if (this.mVersionDir == null) {
                return;
            }
            UsingLock.unlockIfNeeded(this.mVersionDir.getAbsolutePath() + File.separator + UsingLock.LOCK_FILE_NAME);
            lock.unLock();
            ChannelCleanHelper.clean(this.mAccessKeyDir + File.separator + this.mChannel, 0L, true);
        } finally {
            lock.unLock();
        }
    }

    public void release() throws Throwable {
        if (this.mReleased.getAndSet(true)) {
            return;
        }
        clean();
    }

    public void finalize() throws Throwable {
        super.finalize();
        try {
            release();
        } catch (Exception e) {
            ExceptionUtils.throwIfDebug(e);
        }
    }
}
