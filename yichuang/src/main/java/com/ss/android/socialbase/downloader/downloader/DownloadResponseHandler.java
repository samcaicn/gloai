package com.ss.android.socialbase.downloader.downloader;

import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.db.SqlDownloadCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.impls.DownloadCache;
import com.ss.android.socialbase.downloader.impls.DownloadProxy;
import com.ss.android.socialbase.downloader.model.DownloadChunk;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.RandomAccessOutputStream;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.throttle.SmartThrottleInputStream;
import com.ss.android.socialbase.downloader.network.throttle.ThrottleInputStream;
import com.ss.android.socialbase.downloader.reader.AsyncStreamReader;
import com.ss.android.socialbase.downloader.reader.IStreamReader;
import com.ss.android.socialbase.downloader.reader.SyncStreamReader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadResponseHandler {
    private static final boolean DEBUG = false;
    private static final int MIN_CACHE_BYTES = 65536;
    private static final int MIN_CACHE_TIME_MS = 200;
    public static final int MIN_SYNC_STEP_BYTE = 65536;
    public static final long MIN_SYNC_TIME_MS = 500;
    private static String TAG = "ResponseHandler";
    private final AppStatusManager appStatusManager;
    private final IDownloadRunnableCallback callback;
    private volatile boolean canceled;
    private long curOffset;
    private IDownloadCache customCache;
    private long debugReadTimeNs;
    private long debugSyncTimeNs;
    private long debugTotalTimeNs;
    private long debugWriteTimeNs;
    private DownloadCache downloadCache;
    private final DownloadChunk downloadChunk;
    private volatile long downloadChunkContentLen;
    private final DownloadInfo downloadInfo;
    private volatile long endOffset;
    private BaseException exception;
    private long handleStartOffset;
    private final boolean hasSyncStrategy;
    private final IDownloadHttpConnection httpConnection;
    private final boolean isMonitorRw;
    private volatile long lastSyncBytes;
    private volatile long lastSyncTimestamp;
    private boolean needSync;
    private volatile boolean needUpdateThrottleNetSpeed;
    boolean openLimitSpeed;
    private RandomAccessOutputStream outputStream;
    private volatile boolean paused;
    private boolean rwConcurrent;
    private final DownloadSetting setting;
    private ISqlDownloadCache sqlDownloadCache;
    private final long syncIntervalMsBg;
    private final long syncIntervalMsFg;
    private volatile boolean threadDirty;
    private final String url;

    private boolean isNeedSync(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public DownloadResponseHandler(DownloadInfo downloadInfo, String str, IDownloadHttpConnection iDownloadHttpConnection, DownloadChunk downloadChunk, IDownloadRunnableCallback iDownloadRunnableCallback) {
        IDownloadHttpConnection iDownloadHttpConnection2 = (IDownloadHttpConnection) ZeusTransformUtils.wrapperContextForParams(iDownloadHttpConnection, IDownloadHttpConnection.class, "com.byted.broadcast.lite");
        IDownloadRunnableCallback iDownloadRunnableCallback2 = (IDownloadRunnableCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadRunnableCallback, IDownloadRunnableCallback.class, "com.byted.broadcast.lite");
        this.needSync = true;
        this.openLimitSpeed = false;
        this.lastSyncBytes = 0L;
        this.lastSyncTimestamp = 0L;
        this.downloadInfo = downloadInfo;
        this.url = str;
        IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();
        this.customCache = downloadCache;
        if (ZeusTransformUtils.instanceOf(downloadCache, DefaultDownloadCache.class)) {
            DefaultDownloadCache defaultDownloadCache = (DefaultDownloadCache) ZeusTransformUtils.preCheckCast(this.customCache, DefaultDownloadCache.class, "com.byted.broadcast.lite");
            this.downloadCache = defaultDownloadCache.getDownloadCache();
            this.sqlDownloadCache = defaultDownloadCache.getSqlDownloadCache();
        }
        this.httpConnection = iDownloadHttpConnection2;
        this.downloadChunk = downloadChunk;
        this.callback = iDownloadRunnableCallback2;
        long currentOffset = downloadChunk.getCurrentOffset();
        this.curOffset = currentOffset;
        this.handleStartOffset = currentOffset;
        if (downloadChunk.isHostChunk()) {
            this.downloadChunkContentLen = downloadChunk.getContentLength();
        } else {
            this.downloadChunkContentLen = downloadChunk.getRetainLength(false);
        }
        this.endOffset = downloadChunk.getEndOffset();
        this.appStatusManager = AppStatusManager.getInstance();
        DownloadSetting obtain = DownloadSetting.obtain(downloadInfo.getId());
        this.setting = obtain;
        boolean z = obtain.optInt(DownloadSettingKeys.SYNC_STRATEGY, 0) == 1;
        this.hasSyncStrategy = z;
        if (z) {
            long optInt = obtain.optInt(DownloadSettingKeys.SYNC_INTERVAL_MS_FG, 5000);
            long optInt2 = obtain.optInt(DownloadSettingKeys.SYNC_INTERVAL_MS_BG, 1000);
            this.syncIntervalMsFg = Math.max(optInt, 500L);
            this.syncIntervalMsBg = Math.max(optInt2, 500L);
        } else {
            this.syncIntervalMsFg = 0L;
            this.syncIntervalMsBg = 0L;
        }
        this.isMonitorRw = obtain.optInt(DownloadSettingKeys.MONITOR_RW) == 1;
    }

    public long getCurOffset() {
        return this.curOffset;
    }

    private boolean isStoppedStatus() {
        return this.paused || this.canceled;
    }

    public void pause() {
        if (this.paused) {
            return;
        }
        this.paused = true;
        this.threadDirty = true;
        cancelConnection();
    }

    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        this.threadDirty = true;
        cancelConnection();
    }

    private void cancelConnection() {
        ExecutorService cPUThreadExecutor;
        if (this.httpConnection == null || (cPUThreadExecutor = DownloadComponentManager.getCPUThreadExecutor()) == null) {
            return;
        }
        cPUThreadExecutor.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadResponseHandler.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DownloadResponseHandler.this.httpConnection.end();
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean canReuseConnection() {
        return this.downloadInfo.isNeedReuseFirstConnection() && this.downloadChunk.isReuseingFirstConnection();
    }

    public void setChunkOffset(long j, long j2, long j3) {
        this.curOffset = j;
        this.handleStartOffset = j;
        this.endOffset = j2;
        this.downloadChunkContentLen = j3;
    }

    public void setEndOffset(long j, long j2) {
        this.endOffset = j;
        this.downloadChunkContentLen = j2;
    }

    public void setThrottleNetSpeed(long j, int i) {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo != null) {
            downloadInfo.setThrottleNetSpeed(j, i);
        }
        this.needUpdateThrottleNetSpeed = true;
        this.threadDirty = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x02d8, code lost:
    
        r4 = java.lang.System.currentTimeMillis() - r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x02dc, code lost:
    
        if (r4 >= r18) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x02e0, code lost:
    
        java.lang.Thread.sleep(r18 - r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x02e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x02e6, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0270, code lost:
    
        if (r14 <= 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0272, code lost:
    
        r38.callback.onProgress(r14);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0472 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0509 A[Catch: all -> 0x0559, TRY_LEAVE, TryCatch #40 {all -> 0x0559, blocks: (B:65:0x037b, B:66:0x038a, B:88:0x03f5, B:90:0x03fb, B:92:0x03fe, B:129:0x04e0, B:130:0x04e2, B:29:0x04e9, B:31:0x0509, B:57:0x054d, B:59:0x0553, B:60:0x0556, B:61:0x0558), top: B:14:0x003f, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0553 A[Catch: all -> 0x0559, TryCatch #40 {all -> 0x0559, blocks: (B:65:0x037b, B:66:0x038a, B:88:0x03f5, B:90:0x03fb, B:92:0x03fe, B:129:0x04e0, B:130:0x04e2, B:29:0x04e9, B:31:0x0509, B:57:0x054d, B:59:0x0553, B:60:0x0556, B:61:0x0558), top: B:14:0x003f, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x037b A[Catch: all -> 0x0559, TRY_ENTER, TryCatch #40 {all -> 0x0559, blocks: (B:65:0x037b, B:66:0x038a, B:88:0x03f5, B:90:0x03fb, B:92:0x03fe, B:129:0x04e0, B:130:0x04e2, B:29:0x04e9, B:31:0x0509, B:57:0x054d, B:59:0x0553, B:60:0x0556, B:61:0x0558), top: B:14:0x003f, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03f5 A[Catch: all -> 0x0559, TRY_ENTER, TryCatch #40 {all -> 0x0559, blocks: (B:65:0x037b, B:66:0x038a, B:88:0x03f5, B:90:0x03fb, B:92:0x03fe, B:129:0x04e0, B:130:0x04e2, B:29:0x04e9, B:31:0x0509, B:57:0x054d, B:59:0x0553, B:60:0x0556, B:61:0x0558), top: B:14:0x003f, inners: #35 }] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleResponse() throws com.ss.android.socialbase.downloader.exception.BaseException {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadResponseHandler.handleResponse():void");
    }

    private InputStream updateThrottleForInputStream(InputStream inputStream) {
        ThrottleInputStream smartThrottleInputStream;
        if (ZeusTransformUtils.instanceOf(inputStream, ThrottleInputStream.class)) {
            smartThrottleInputStream = (ThrottleInputStream) ZeusTransformUtils.preCheckCast(inputStream, ThrottleInputStream.class, "com.byted.broadcast.lite");
        } else {
            smartThrottleInputStream = new SmartThrottleInputStream(inputStream, (float) this.setting.optDouble(DownloadSettingKeys.THROTTLE_FACTOR_MIN, 0.10000000149011612d), (float) this.setting.optDouble(DownloadSettingKeys.THROTTLE_FACTOR_MAX, 0.699999988079071d));
        }
        smartThrottleInputStream.setThrottleNetSpeed(this.downloadInfo.getThrottleNetSpeed(), this.downloadInfo.getThrottleSmoothness());
        return smartThrottleInputStream;
    }

    private IStreamReader createStreamReader(InputStream inputStream) {
        int writeBufferSize = DownloadComponentManager.getWriteBufferSize();
        if (this.setting.optInt("rw_concurrent", 0) == 1 && this.downloadInfo.getChunkCount() == 1 && this.downloadInfo.getTotalBytes() > 20971520) {
            try {
                AsyncStreamReader asyncStreamReader = new AsyncStreamReader(inputStream, writeBufferSize, this.setting.optInt(DownloadSettingKeys.RW_CONCURRENT_MAX_BUFFER_COUNT, 4));
                this.rwConcurrent = true;
                return asyncStreamReader;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        SyncStreamReader syncStreamReader = new SyncStreamReader(inputStream, writeBufferSize);
        this.rwConcurrent = false;
        return syncStreamReader;
    }

    private void checkAndSync(long j, boolean z) {
        long j2 = j - this.lastSyncTimestamp;
        if (this.hasSyncStrategy) {
            if (j2 > (this.appStatusManager.isAppForeground() ? this.syncIntervalMsFg : this.syncIntervalMsBg)) {
                sync(false);
                this.lastSyncTimestamp = j;
                return;
            }
            return;
        }
        long j3 = this.curOffset - this.lastSyncBytes;
        if (z || isNeedSync(j3, j2)) {
            sync(false);
            this.lastSyncTimestamp = j;
        }
    }

    public long getLastSyncBytes() {
        return this.lastSyncBytes;
    }

    private void sync(boolean z) {
        boolean z2;
        if (z || this.needSync) {
            long nanoTime = this.isMonitorRw ? System.nanoTime() : 0L;
            try {
                if (this.needSync) {
                    this.outputStream.flushAndSync();
                } else {
                    this.outputStream.flush();
                }
                z2 = true;
            } catch (Exception unused) {
                z2 = false;
            }
            if (z2) {
                this.downloadInfo.updateRealDownloadTime(true);
                boolean z3 = this.downloadInfo.getChunkCount() > 1;
                IDownloadProxy iDownloadProxy = DownloadProxy.get(DownloadUtils.needNotifyDownloaderProcess());
                if (z3) {
                    updateDownloadChunk(this.sqlDownloadCache);
                    if (iDownloadProxy != null) {
                        iDownloadProxy.updateDownloadInfo(this.downloadInfo);
                    } else {
                        this.sqlDownloadCache.OnDownloadTaskProgress(this.downloadInfo.getId(), this.downloadInfo.getCurBytes());
                    }
                } else if (iDownloadProxy != null) {
                    iDownloadProxy.updateDownloadInfo(this.downloadInfo);
                } else {
                    this.sqlDownloadCache.OnDownloadTaskProgress(this.downloadChunk.getId(), this.curOffset);
                }
                this.lastSyncBytes = this.curOffset;
            }
            if (this.isMonitorRw) {
                this.debugSyncTimeNs += System.nanoTime() - nanoTime;
            }
        }
    }

    private void updateDownloadChunk(IDownloadCache iDownloadCache) {
        DownloadChunk downloadChunk;
        IDownloadCache iDownloadCache2 = (IDownloadCache) ZeusTransformUtils.wrapperContextForParams(iDownloadCache, IDownloadCache.class, "com.byted.broadcast.lite");
        if (iDownloadCache2 == null) {
            return;
        }
        IDownloadProxy iDownloadProxy = null;
        if (ZeusTransformUtils.instanceOf(iDownloadCache2, SqlDownloadCache.class) && (iDownloadProxy = DownloadProxy.get(DownloadUtils.needNotifyDownloaderProcess())) == null) {
            return;
        }
        IDownloadProxy iDownloadProxy2 = iDownloadProxy;
        if (this.downloadChunk.isHostChunk()) {
            downloadChunk = this.downloadChunk.getFirstReuseChunk();
        } else {
            downloadChunk = this.downloadChunk;
        }
        DownloadChunk downloadChunk2 = downloadChunk;
        if (downloadChunk2 != null) {
            downloadChunk2.setCurrentOffset(this.curOffset);
            if (ZeusTransformUtils.instanceOf(iDownloadCache2, SqlDownloadCache.class) && iDownloadProxy2 != null) {
                iDownloadProxy2.updateSubDownloadChunk(downloadChunk2.getId(), downloadChunk2.getChunkIndex(), downloadChunk2.getHostChunkIndex(), this.curOffset);
            } else {
                iDownloadCache2.updateSubDownloadChunk(downloadChunk2.getId(), downloadChunk2.getChunkIndex(), downloadChunk2.getHostChunkIndex(), this.curOffset);
            }
            if (downloadChunk2.canRefreshCurOffsetForReuseChunk()) {
                boolean z = false;
                if (downloadChunk2.hasNoBytesDownload()) {
                    long nextChunkCurOffset = downloadChunk2.getNextChunkCurOffset();
                    if (nextChunkCurOffset > this.curOffset) {
                        if (ZeusTransformUtils.instanceOf(iDownloadCache2, SqlDownloadCache.class) && iDownloadProxy2 != null) {
                            iDownloadProxy2.updateDownloadChunk(downloadChunk2.getId(), downloadChunk2.getHostChunkIndex(), nextChunkCurOffset);
                        } else {
                            iDownloadCache2.updateDownloadChunk(downloadChunk2.getId(), downloadChunk2.getHostChunkIndex(), nextChunkCurOffset);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(iDownloadCache2, SqlDownloadCache.class) && iDownloadProxy2 != null) {
                    iDownloadProxy2.updateDownloadChunk(downloadChunk2.getId(), downloadChunk2.getHostChunkIndex(), this.curOffset);
                    return;
                } else {
                    iDownloadCache2.updateDownloadChunk(downloadChunk2.getId(), downloadChunk2.getHostChunkIndex(), this.curOffset);
                    return;
                }
            }
            return;
        }
        if (this.downloadChunk.isHostChunk()) {
            if (ZeusTransformUtils.instanceOf(iDownloadCache2, SqlDownloadCache.class) && iDownloadProxy2 != null) {
                iDownloadProxy2.updateDownloadChunk(this.downloadChunk.getId(), this.downloadChunk.getChunkIndex(), this.curOffset);
            } else {
                iDownloadCache2.updateDownloadChunk(this.downloadChunk.getId(), this.downloadChunk.getChunkIndex(), this.curOffset);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:9:0x001e, B:11:0x0036, B:17:0x0049, B:21:0x007e, B:23:0x0082, B:26:0x008d, B:28:0x0091, B:30:0x009d, B:31:0x00a9, B:33:0x00e2, B:34:0x00f5, B:36:0x0107, B:37:0x010e, B:40:0x0122, B:42:0x0129, B:43:0x0144, B:51:0x0174, B:54:0x0165, B:56:0x016b, B:60:0x0050, B:63:0x0056, B:65:0x005a, B:68:0x0077, B:69:0x0073), top: B:8:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:9:0x001e, B:11:0x0036, B:17:0x0049, B:21:0x007e, B:23:0x0082, B:26:0x008d, B:28:0x0091, B:30:0x009d, B:31:0x00a9, B:33:0x00e2, B:34:0x00f5, B:36:0x0107, B:37:0x010e, B:40:0x0122, B:42:0x0129, B:43:0x0144, B:51:0x0174, B:54:0x0165, B:56:0x016b, B:60:0x0050, B:63:0x0056, B:65:0x005a, B:68:0x0077, B:69:0x0073), top: B:8:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:9:0x001e, B:11:0x0036, B:17:0x0049, B:21:0x007e, B:23:0x0082, B:26:0x008d, B:28:0x0091, B:30:0x009d, B:31:0x00a9, B:33:0x00e2, B:34:0x00f5, B:36:0x0107, B:37:0x010e, B:40:0x0122, B:42:0x0129, B:43:0x0144, B:51:0x0174, B:54:0x0165, B:56:0x016b, B:60:0x0050, B:63:0x0056, B:65:0x005a, B:68:0x0077, B:69:0x0073), top: B:8:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0129 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:9:0x001e, B:11:0x0036, B:17:0x0049, B:21:0x007e, B:23:0x0082, B:26:0x008d, B:28:0x0091, B:30:0x009d, B:31:0x00a9, B:33:0x00e2, B:34:0x00f5, B:36:0x0107, B:37:0x010e, B:40:0x0122, B:42:0x0129, B:43:0x0144, B:51:0x0174, B:54:0x0165, B:56:0x016b, B:60:0x0050, B:63:0x0056, B:65:0x005a, B:68:0x0077, B:69:0x0073), top: B:8:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0160 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0172 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
    /* JADX WARN: Type inference failed for: r10v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.ss.android.socialbase.downloader.monitor.InnerEventListener] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void monitorDownloadIO(double r17) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadResponseHandler.monitorDownloadIO(double):void");
    }
}
