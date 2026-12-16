package com.ss.android.socialbase.downloader.thread;

import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadResponseHandler;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.model.DownloadChunk;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadChunkRunnable implements Runnable {
    private static final String TAG = "DownloadChunkRunnable";
    private final IDownloadRunnableCallback callback;
    private volatile boolean canceled;
    private DownloadChunk curDownloadChunk;
    private IDownloadCache downloadCache;
    private DownloadChunk downloadChunk;
    private DownloadInfo downloadInfo;
    private DownloadResponseHandler downloadResponseHandler;
    private final DownloadTask downloadTask;
    private IDownloadHttpConnection httpConnection;
    private boolean isHttpConnectionInject;
    private volatile boolean paused;

    public DownloadChunkRunnable(DownloadChunk downloadChunk, DownloadTask downloadTask, IDownloadRunnableCallback iDownloadRunnableCallback) {
        IDownloadRunnableCallback iDownloadRunnableCallback2 = (IDownloadRunnableCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadRunnableCallback, IDownloadRunnableCallback.class, "com.byted.broadcast.lite");
        this.isHttpConnectionInject = false;
        this.downloadChunk = downloadChunk;
        this.downloadTask = downloadTask;
        if (downloadTask != null) {
            this.downloadInfo = downloadTask.getDownloadInfo();
        }
        this.callback = iDownloadRunnableCallback2;
        this.downloadCache = DownloadComponentManager.getDownloadCache();
        this.downloadChunk.setChunkRunnable(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DownloadChunkRunnable(DownloadChunk downloadChunk, DownloadTask downloadTask, IDownloadHttpConnection iDownloadHttpConnection, IDownloadRunnableCallback iDownloadRunnableCallback) {
        this(downloadChunk, downloadTask, (IDownloadRunnableCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadRunnableCallback, IDownloadRunnableCallback.class, "com.byted.broadcast.lite"));
        IDownloadHttpConnection iDownloadHttpConnection2 = (IDownloadHttpConnection) ZeusTransformUtils.wrapperContextForParams(iDownloadHttpConnection, IDownloadHttpConnection.class, "com.byted.broadcast.lite");
        this.httpConnection = iDownloadHttpConnection2;
    }

    public int getChunkIndex() {
        return this.downloadChunk.getChunkIndex();
    }

    private String getUrl() {
        return this.downloadInfo.getConnectionUrl();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0017, code lost:
    
        r3.curDownloadChunk.setDownloading(false);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r3 = this;
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            com.ss.android.socialbase.downloader.model.DownloadChunk r0 = r3.downloadChunk
            r3.curDownloadChunk = r0
        L9:
            r0 = 0
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            r1.setChunkRunnable(r3)     // Catch: java.lang.Throwable -> L5d
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r3.downloadChunkInner(r1)     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L1d
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            r1.setDownloading(r0)     // Catch: java.lang.Throwable -> L5d
            goto L4d
        L1d:
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            r1.setDownloading(r0)     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r3.isStoppedStatus()     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L29
            goto L4d
        L29:
            com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback r1 = r3.callback     // Catch: java.lang.Throwable -> L5d
            com.ss.android.socialbase.downloader.model.DownloadChunk r2 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            int r2 = r2.getChunkIndex()     // Catch: java.lang.Throwable -> L5d
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r1.getUnCompletedSubChunk(r2)     // Catch: java.lang.Throwable -> L5d
            r3.curDownloadChunk = r1     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r3.isStoppedStatus()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L4d
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L42
            goto L4d
        L42:
            r1 = 50
            java.lang.Thread.sleep(r1)     // Catch: java.lang.Throwable -> L48
            goto L9
        L48:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L5d
            goto L9
        L4d:
            com.ss.android.socialbase.downloader.model.DownloadChunk r1 = r3.curDownloadChunk
            if (r1 == 0) goto L54
            r1.setDownloading(r0)
        L54:
            r3.closeConnection()
            com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback r0 = r3.callback
            r0.onCompleted(r3)
            return
        L5d:
            r1 = move-exception
            com.ss.android.socialbase.downloader.model.DownloadChunk r2 = r3.curDownloadChunk
            if (r2 == 0) goto L65
            r2.setDownloading(r0)
        L65:
            r3.closeConnection()
            com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback r0 = r3.callback
            r0.onCompleted(r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.thread.DownloadChunkRunnable.run():void");
    }

    public void refreshResponseHandleOffset(long j, long j2) {
        DownloadResponseHandler downloadResponseHandler = this.downloadResponseHandler;
        if (downloadResponseHandler == null) {
            return;
        }
        downloadResponseHandler.setEndOffset(j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0259 A[Catch: all -> 0x02a4, TryCatch #2 {all -> 0x02a4, blocks: (B:73:0x01d7, B:75:0x01e1, B:129:0x01e7, B:77:0x01f0, B:79:0x01f8, B:110:0x01fe, B:82:0x0209, B:84:0x020d, B:86:0x0215, B:88:0x0226, B:90:0x024c, B:92:0x0252, B:93:0x025f, B:95:0x0267, B:100:0x0259, B:103:0x0233, B:105:0x023f, B:114:0x0272, B:116:0x027a, B:118:0x0282, B:120:0x028a, B:122:0x0292, B:125:0x029b, B:166:0x01b9, B:171:0x01c3, B:176:0x01ca), top: B:72:0x01d7, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x019a A[Catch: all -> 0x01b3, BaseException -> 0x01b5, TRY_LEAVE, TryCatch #8 {all -> 0x01b3, blocks: (B:56:0x0145, B:58:0x014c, B:62:0x0158, B:63:0x015e, B:65:0x016f, B:157:0x017d, B:158:0x018b, B:184:0x0196, B:186:0x019a, B:197:0x01af, B:198:0x01b2), top: B:30:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[Catch: all -> 0x01b3, BaseException -> 0x01b5, SYNTHETIC, TRY_LEAVE, TryCatch #8 {all -> 0x01b3, blocks: (B:56:0x0145, B:58:0x014c, B:62:0x0158, B:63:0x015e, B:65:0x016f, B:157:0x017d, B:158:0x018b, B:184:0x0196, B:186:0x019a, B:197:0x01af, B:198:0x01b2), top: B:30:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0104 A[Catch: all -> 0x01b7, BaseException -> 0x01d3, TRY_ENTER, TryCatch #1 {BaseException -> 0x01d3, blocks: (B:23:0x004f, B:25:0x0059, B:28:0x0064, B:47:0x00fa, B:49:0x0104, B:51:0x0108, B:53:0x0136, B:204:0x00e0), top: B:22:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e1 A[Catch: all -> 0x02a4, TRY_ENTER, TryCatch #2 {all -> 0x02a4, blocks: (B:73:0x01d7, B:75:0x01e1, B:129:0x01e7, B:77:0x01f0, B:79:0x01f8, B:110:0x01fe, B:82:0x0209, B:84:0x020d, B:86:0x0215, B:88:0x0226, B:90:0x024c, B:92:0x0252, B:93:0x025f, B:95:0x0267, B:100:0x0259, B:103:0x0233, B:105:0x023f, B:114:0x0272, B:116:0x027a, B:118:0x0282, B:120:0x028a, B:122:0x0292, B:125:0x029b, B:166:0x01b9, B:171:0x01c3, B:176:0x01ca), top: B:72:0x01d7, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0252 A[Catch: all -> 0x02a4, TryCatch #2 {all -> 0x02a4, blocks: (B:73:0x01d7, B:75:0x01e1, B:129:0x01e7, B:77:0x01f0, B:79:0x01f8, B:110:0x01fe, B:82:0x0209, B:84:0x020d, B:86:0x0215, B:88:0x0226, B:90:0x024c, B:92:0x0252, B:93:0x025f, B:95:0x0267, B:100:0x0259, B:103:0x0233, B:105:0x023f, B:114:0x0272, B:116:0x027a, B:118:0x0282, B:120:0x028a, B:122:0x0292, B:125:0x029b, B:166:0x01b9, B:171:0x01c3, B:176:0x01ca), top: B:72:0x01d7, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0267 A[Catch: all -> 0x02a4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02a4, blocks: (B:73:0x01d7, B:75:0x01e1, B:129:0x01e7, B:77:0x01f0, B:79:0x01f8, B:110:0x01fe, B:82:0x0209, B:84:0x020d, B:86:0x0215, B:88:0x0226, B:90:0x024c, B:92:0x0252, B:93:0x025f, B:95:0x0267, B:100:0x0259, B:103:0x0233, B:105:0x023f, B:114:0x0272, B:116:0x027a, B:118:0x0282, B:120:0x028a, B:122:0x0292, B:125:0x029b, B:166:0x01b9, B:171:0x01c3, B:176:0x01ca), top: B:72:0x01d7, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0263 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean downloadChunkInner(com.ss.android.socialbase.downloader.model.DownloadChunk r31) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.thread.DownloadChunkRunnable.downloadChunkInner(com.ss.android.socialbase.downloader.model.DownloadChunk):boolean");
    }

    private void revertDownloadChunk(DownloadChunk downloadChunk, long j) {
        DownloadChunk firstReuseChunk = downloadChunk.isHostChunk() ? downloadChunk.getFirstReuseChunk() : downloadChunk;
        if (firstReuseChunk != null) {
            if (firstReuseChunk.canRefreshCurOffsetForReuseChunk()) {
                this.downloadCache.updateDownloadChunk(firstReuseChunk.getId(), firstReuseChunk.getHostChunkIndex(), j);
            }
            firstReuseChunk.setCurrentOffset(j);
            this.downloadCache.updateSubDownloadChunk(firstReuseChunk.getId(), firstReuseChunk.getChunkIndex(), firstReuseChunk.getHostChunkIndex(), j);
            return;
        }
        if (downloadChunk.isHostChunk()) {
            this.downloadCache.updateDownloadChunk(downloadChunk.getId(), downloadChunk.getChunkIndex(), j);
        }
    }

    private void closeConnection() {
        IDownloadHttpConnection iDownloadHttpConnection = this.httpConnection;
        if (iDownloadHttpConnection != null) {
            iDownloadHttpConnection.end();
            this.httpConnection = null;
        }
    }

    private boolean isStoppedStatus() {
        return this.paused || this.canceled;
    }

    public void pause() {
        this.paused = true;
        DownloadResponseHandler downloadResponseHandler = this.downloadResponseHandler;
        if (downloadResponseHandler != null) {
            downloadResponseHandler.pause();
        }
    }

    public void cancel() {
        this.canceled = true;
        DownloadResponseHandler downloadResponseHandler = this.downloadResponseHandler;
        if (downloadResponseHandler != null) {
            downloadResponseHandler.cancel();
        }
    }
}
