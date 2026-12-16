package com.ss.android.socialbase.downloader.segment;

import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MultiSegmentWriter {
    private static final boolean DEBUG = false;
    private static final int MIN_CACHE_BYTES = 65536;
    private static final int MIN_CACHE_TIME_MS = 200;
    private static final int MIN_SYNC_STEP_BYTE = 65536;
    private static final long MIN_SYNC_TIME_MS = 500;
    private static final String TAG = "MultiSegmentWriter";
    private final AppStatusManager appStatusManager;
    private final IDownloadRunnableCallback callback;
    private volatile boolean canceled;
    private final List<SegmentOutput> doneOutputs;
    private final IDownloadCache downloadCache;
    private final DownloadInfo downloadInfo;
    private BaseException exception;
    private final boolean hasSyncStrategy;
    private final boolean isMonitorRw;
    private volatile long lastSyncBytes;
    private volatile long lastSyncTimestamp;
    private boolean needSync;
    private final List<SegmentOutput> outputs;
    private volatile boolean paused;
    private final IBufferPool pool;
    private final DownloadSetting setting;
    private final long syncIntervalMsBg;
    private final long syncIntervalMsFg;
    private long syncTimeNs;
    private volatile boolean threadDirty;

    private boolean isNeedSync(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiSegmentWriter(DownloadInfo downloadInfo, IDownloadRunnableCallback iDownloadRunnableCallback, IBufferPool iBufferPool) {
        IDownloadRunnableCallback iDownloadRunnableCallback2 = (IDownloadRunnableCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadRunnableCallback, IDownloadRunnableCallback.class, "com.byted.broadcast.lite");
        IBufferPool iBufferPool2 = (IBufferPool) ZeusTransformUtils.wrapperContextForParams(iBufferPool, IBufferPool.class, "com.byted.broadcast.lite");
        this.outputs = new LinkedList();
        this.doneOutputs = new ArrayList();
        this.threadDirty = false;
        this.paused = false;
        this.canceled = false;
        this.needSync = true;
        this.lastSyncBytes = 0L;
        this.lastSyncTimestamp = 0L;
        this.downloadInfo = downloadInfo;
        this.downloadCache = DownloadComponentManager.getDownloadCache();
        this.callback = iDownloadRunnableCallback2;
        this.pool = iBufferPool2;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public void assignOutput(SegmentOutput segmentOutput) {
        synchronized (this) {
            this.outputs.add(segmentOutput);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f8, code lost:
    
        r3.onProgress((long) r10);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0410 A[Catch: all -> 0x042c, TryCatch #3 {all -> 0x042c, blocks: (B:132:0x0246, B:134:0x024a, B:137:0x0250, B:139:0x0256, B:140:0x0259, B:142:0x026f, B:186:0x02f2, B:187:0x02f4, B:76:0x037b, B:78:0x0385, B:80:0x0389, B:123:0x040a, B:125:0x0410, B:126:0x0413, B:127:0x042b), top: B:13:0x0045, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024a A[Catch: all -> 0x042c, TryCatch #3 {all -> 0x042c, blocks: (B:132:0x0246, B:134:0x024a, B:137:0x0250, B:139:0x0256, B:140:0x0259, B:142:0x026f, B:186:0x02f2, B:187:0x02f4, B:76:0x037b, B:78:0x0385, B:80:0x0389, B:123:0x040a, B:125:0x0410, B:126:0x0413, B:127:0x042b), top: B:13:0x0045, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0256 A[Catch: all -> 0x042c, TryCatch #3 {all -> 0x042c, blocks: (B:132:0x0246, B:134:0x024a, B:137:0x0250, B:139:0x0256, B:140:0x0259, B:142:0x026f, B:186:0x02f2, B:187:0x02f4, B:76:0x037b, B:78:0x0385, B:80:0x0389, B:123:0x040a, B:125:0x0410, B:126:0x0413, B:127:0x042b), top: B:13:0x0045, inners: #35 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0280 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x031e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0301 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x046a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x044d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0385 A[Catch: all -> 0x042c, TryCatch #3 {all -> 0x042c, blocks: (B:132:0x0246, B:134:0x024a, B:137:0x0250, B:139:0x0256, B:140:0x0259, B:142:0x026f, B:186:0x02f2, B:187:0x02f4, B:76:0x037b, B:78:0x0385, B:80:0x0389, B:123:0x040a, B:125:0x0410, B:126:0x0413, B:127:0x042b), top: B:13:0x0045, inners: #35 }] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v17, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v64 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loopAndWrite(com.ss.android.socialbase.downloader.segment.IInput r31) throws com.ss.android.socialbase.downloader.exception.BaseException {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.MultiSegmentWriter.loopAndWrite(com.ss.android.socialbase.downloader.segment.IInput):void");
    }

    private void checkAndSync(long j, boolean z) throws IOException {
        long j2 = j - this.lastSyncTimestamp;
        if (this.hasSyncStrategy) {
            if (j2 > (this.appStatusManager.isAppForeground() ? this.syncIntervalMsFg : this.syncIntervalMsBg)) {
                flushAndSync();
                this.lastSyncTimestamp = j;
                return;
            }
            return;
        }
        long curBytes = this.downloadInfo.getCurBytes() - this.lastSyncBytes;
        if (z || isNeedSync(curBytes, j2)) {
            flushAndSync();
            this.lastSyncTimestamp = j;
        }
    }

    public long getLastSyncBytes() {
        return this.lastSyncBytes;
    }

    private void outputDone(IOutput iOutput) {
        IOutput iOutput2 = (IOutput) ZeusTransformUtils.wrapperContextForParams(iOutput, IOutput.class, "com.byted.broadcast.lite");
        synchronized (this) {
            this.doneOutputs.add((SegmentOutput) ZeusTransformUtils.preCheckCast(iOutput2, SegmentOutput.class, "com.byted.broadcast.lite"));
        }
    }

    private void flushAndSync() throws IOException {
        boolean z = this.isMonitorRw;
        long nanoTime = z ? System.nanoTime() : 0L;
        DownloadInfo downloadInfo = this.downloadInfo;
        IDownloadCache iDownloadCache = this.downloadCache;
        List<SegmentOutput> list = this.outputs;
        List<SegmentOutput> list2 = this.doneOutputs;
        Map<Long, Segment> segmentMap = iDownloadCache.getSegmentMap(downloadInfo.getId());
        if (segmentMap == null) {
            segmentMap = new HashMap<>(4);
        }
        boolean z2 = false;
        synchronized (this) {
            flush(list);
            try {
                if (this.needSync) {
                    sync(list);
                }
                z2 = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            updateSegmentToMap(list, segmentMap);
            if (list2.size() > 0) {
                close(list2);
                list.removeAll(list2);
                list2.clear();
            }
        }
        if (z2) {
            downloadInfo.updateRealDownloadTime(true);
            iDownloadCache.updateSegments(downloadInfo.getId(), segmentMap);
            iDownloadCache.updateDownloadInfo(downloadInfo);
            this.lastSyncBytes = downloadInfo.getCurBytes();
        }
        if (z) {
            this.syncTimeNs += System.nanoTime() - nanoTime;
        }
    }

    private void flush(List<SegmentOutput> list) throws IOException {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((SegmentOutput) ZeusTransformUtils.preCheckCast(it.next(), SegmentOutput.class, "com.byted.broadcast.lite")).flush();
        }
    }

    private void sync(List<SegmentOutput> list) throws IOException {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((SegmentOutput) ZeusTransformUtils.preCheckCast(it.next(), SegmentOutput.class, "com.byted.broadcast.lite")).sync();
        }
    }

    private void close(List<SegmentOutput> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((SegmentOutput) ZeusTransformUtils.preCheckCast(it.next(), SegmentOutput.class, "com.byted.broadcast.lite")).close();
        }
    }

    private void updateSegmentToMap(List<SegmentOutput> list, Map<Long, Segment> map) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Segment segment = ((SegmentOutput) ZeusTransformUtils.preCheckCast(it.next(), SegmentOutput.class, "com.byted.broadcast.lite")).getSegment();
            Segment segment2 = (Segment) ZeusTransformUtils.preCheckCast(map2.get(Long.valueOf(segment.getStartOffset())), Segment.class, "com.byted.broadcast.lite");
            if (segment2 == null) {
                map2.put(Long.valueOf(segment.getStartOffset()), new Segment(segment));
            } else {
                segment2.setCurrentOffset(segment.getCurrentOffset());
                segment2.setEndOffset(segment.getEndOffset());
            }
        }
    }

    public void cancel() {
        this.canceled = true;
        this.threadDirty = true;
    }

    public void pause() {
        this.paused = true;
        this.threadDirty = true;
    }
}
