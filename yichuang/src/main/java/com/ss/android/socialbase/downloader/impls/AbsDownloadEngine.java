package com.ss.android.socialbase.downloader.impls;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.constants.AsyncHandleStatus;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.constants.EnqueueType;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.constants.RetryDelayStatus;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadStatusHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.thread.DownloadRunnable;
import com.ss.android.socialbase.downloader.thread.WeakDownloadHandler;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.ss.android.socialbase.downloader.utils.DownloadListenerUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AbsDownloadEngine implements WeakDownloadHandler.IHandler {
    private static final String TAG = "AbsDownloadEngine";
    private final SparseArray<DownloadTask> downloadTaskMap = new SparseArray<>();
    private final SparseArray<DownloadTask> successDownloadTaskMap = new SparseArray<>();
    private final SparseArray<DownloadTask> failedDownloadTaskMap = new SparseArray<>();
    private final SparseArray<DownloadTask> retryDelayDownloadTaskMap = new SparseArray<>();
    private final SparseArray<DownloadTask> waitingAsyncDownloadTaskMap = new SparseArray<>();
    private final SparseArray<SparseArray<DownloadTask>> downloadTaskWithListenerMap = new SparseArray<>();
    private final LruCache<Integer, DownloadTask> pengingTaskCache = new LruCache<>();
    private final SparseArray<Long> lastTaskTryDownloadTime = new SparseArray<>();
    private final LinkedBlockingDeque<DownloadTask> orderedTaskQueue = new LinkedBlockingDeque<>();
    protected final WeakDownloadHandler mainHandler = new WeakDownloadHandler(Looper.getMainLooper(), this);
    private final IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();

    public abstract DownloadRunnable doCancel(int i);

    public abstract void doDownload(int i, DownloadTask downloadTask);

    public abstract void doPause(int i);

    public abstract void doSetThrottleNetSpeed(int i, long j, int i2);

    public abstract List<Integer> getAllAliveDownloadIds();

    public abstract boolean isDownloading(int i);

    public abstract void removeDownloadRunnable(DownloadRunnable downloadRunnable);

    private void tryCacheSameTaskWithListenerHashCode(DownloadTask downloadTask) {
        int hashCodeForSameTask = downloadTask.getHashCodeForSameTask();
        if (hashCodeForSameTask == 0 && downloadTask.isAutoSetHashCodeForSameTask()) {
            hashCodeForSameTask = downloadTask.autoCalAndGetHashCodeForSameTask();
        }
        if (hashCodeForSameTask == 0) {
            return;
        }
        SparseArray<DownloadTask> sparseArray = (SparseArray) ZeusTransformUtils.preCheckCast(this.downloadTaskWithListenerMap.get(downloadTask.getDownloadId()), SparseArray.class, "com.byted.broadcast.lite");
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.downloadTaskWithListenerMap.put(downloadTask.getDownloadId(), sparseArray);
        }
        Logger.d(TAG, "tryCacheSameTaskWithListenerHashCode id:" + downloadTask.getDownloadId() + " listener hasCode:" + hashCodeForSameTask);
        sparseArray.put(hashCodeForSameTask, downloadTask);
    }

    private void tryDownload(DownloadTask downloadTask, boolean z) {
        DownloadInfo downloadInfo;
        int i;
        DownloadInfo downloadInfo2;
        DownloadTask downloadTask2;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        if (downloadInfo.isEntityInvalid()) {
            Logger.e(TAG, "tryDownload: entity invalid :" + downloadInfo.getId());
            DownloadMonitorHelper.monitorSendWithTaskMonitor(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is Invalid, url is " + downloadInfo.getUrl() + " name is " + downloadInfo.getName() + " savePath is " + downloadInfo.getSavePath()), downloadInfo.getStatus());
            return;
        }
        boolean z2 = false;
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt(DownloadSettingKeys.NO_NET_OPT, 0) == 1 && !DownloadUtils.isNetworkConnected((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && !downloadInfo.isFirstDownload()) {
            new DownloadStatusHandler(downloadTask, this.mainHandler).onError(new BaseException(DownloadErrorCode.ERROR_NETWORK_NOT_AVAILABLE, "network_not_available"));
            return;
        }
        int id = downloadInfo.getId();
        if (z) {
            cancelAlarm(downloadInfo);
        }
        if (this.failedDownloadTaskMap.get(id) != null) {
            this.failedDownloadTaskMap.remove(id);
        }
        if (this.successDownloadTaskMap.get(id) != null) {
            this.successDownloadTaskMap.remove(id);
        }
        if (this.retryDelayDownloadTaskMap.get(id) != null) {
            this.retryDelayDownloadTaskMap.remove(id);
        }
        if (this.waitingAsyncDownloadTaskMap.get(id) != null) {
            this.waitingAsyncDownloadTaskMap.remove(id);
        }
        if (isDownloading(id) && !downloadInfo.canReStartAsyncTask()) {
            Logger.d(TAG, "another task with same id is downloading when tryDownload, id = " + downloadInfo.getId());
            downloadTask.addListenerToDownloadingSameTask();
            DownloadMonitorHelper.monitorSendWithTaskMonitor(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), downloadInfo.getStatus());
            return;
        }
        Logger.d(TAG, "no downloading task :" + id);
        if (downloadInfo.canReStartAsyncTask()) {
            downloadInfo.setAsyncHandleStatus(AsyncHandleStatus.ASYNC_HANDLE_RESTART);
        }
        if (DownloadExpSwitchCode.isSwitchEnable(DownloadExpSwitchCode.BUGFIX_FIX_ADD_LISTENER) && (downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.pengingTaskCache.remove(Integer.valueOf(id)), DownloadTask.class, "com.byted.broadcast.lite")) != null) {
            downloadTask.copyListenerFromPendingTask(downloadTask2);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(id), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 == null || (downloadInfo2 = downloadTask3.getDownloadInfo()) == null) {
            i = 0;
        } else {
            i = downloadInfo2.getStatus();
            if (DownloadStatus.isDownloading(i)) {
                z2 = true;
            }
        }
        Logger.d(TAG, "can add listener " + z2 + " , oldTaskStatus is :" + i);
        if (z2) {
            downloadTask.addListenerToDownloadingSameTask();
            return;
        }
        tryCacheSameTaskWithListenerHashCode(downloadTask);
        this.downloadTaskMap.put(id, downloadTask);
        this.lastTaskTryDownloadTime.put(id, Long.valueOf(uptimeMillis));
        doDownload(id, downloadTask);
    }

    public synchronized void tryDownload(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            return;
        }
        downloadInfo.setDownloadFromReserveWifi(false);
        if (downloadInfo.getEnqueueType() != EnqueueType.ENQUEUE_NONE) {
            enqueue(downloadTask);
        } else {
            tryDownload(downloadTask, true);
        }
    }

    private void enqueue(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        try {
            if (this.orderedTaskQueue.isEmpty()) {
                tryDownload(downloadTask, true);
                this.orderedTaskQueue.put(downloadTask);
                return;
            }
            if (downloadInfo.getEnqueueType() == EnqueueType.ENQUEUE_TAIL) {
                if (((DownloadTask) ZeusTransformUtils.preCheckCast(this.orderedTaskQueue.getFirst(), DownloadTask.class, "com.byted.broadcast.lite")).getDownloadId() == downloadTask.getDownloadId() && isDownloading(downloadTask.getDownloadId())) {
                    return;
                }
                Iterator<DownloadTask> it = this.orderedTaskQueue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(it.next(), DownloadTask.class, "com.byted.broadcast.lite");
                    if (downloadTask2 != null && downloadTask2.getDownloadId() == downloadTask.getDownloadId()) {
                        it.remove();
                        break;
                    }
                }
                this.orderedTaskQueue.put(downloadTask);
                if (DownloadSetting.obtainGlobal().optBugFix(DownloadSettingKeys.BugFix.FIX_ENQUEUE_TAIL_TASK_DUPLICATED_PREPARE, true)) {
                    return;
                }
                new DownloadStatusHandler(downloadTask, this.mainHandler).onPrepare();
                return;
            }
            DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.orderedTaskQueue.getFirst(), DownloadTask.class, "com.byted.broadcast.lite");
            if (downloadTask3.getDownloadId() == downloadTask.getDownloadId() && isDownloading(downloadTask.getDownloadId())) {
                return;
            }
            pause(downloadTask3.getDownloadId());
            tryDownload(downloadTask, true);
            if (downloadTask3.getDownloadId() != downloadTask.getDownloadId()) {
                this.orderedTaskQueue.putFirst(downloadTask);
            }
        } catch (InterruptedException unused) {
        }
    }

    public synchronized DownloadInfo getDownloadInfo(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask;
        downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo == null && (downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite")) != null) {
            downloadInfo = downloadTask.getDownloadInfo();
        }
        return downloadInfo;
    }

    public synchronized List<DownloadInfo> getDownloadInfoList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<DownloadInfo> downloadInfoList = this.downloadCache.getDownloadInfoList(str);
        if (downloadInfoList != null && !downloadInfoList.isEmpty()) {
            return downloadInfoList;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.downloadTaskMap.size();
        for (int i = 0; i < size; i++) {
            DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.valueAt(i), DownloadTask.class, "com.byted.broadcast.lite");
            if (downloadTask != null && downloadTask.getDownloadInfo() != null && str.equals(downloadTask.getDownloadInfo().getUrl())) {
                arrayList.add(downloadTask.getDownloadInfo());
            }
        }
        return arrayList;
    }

    public synchronized boolean pause(int i) {
        Logger.d(TAG, "pause id=" + i);
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null && downloadInfo.getStatus() == 11) {
            return false;
        }
        synchronized (this.downloadTaskMap) {
            doPause(i);
        }
        if (downloadInfo == null) {
            DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
            if (downloadTask != null) {
                new DownloadStatusHandler(downloadTask, this.mainHandler).onPause();
                return true;
            }
        } else {
            cancelAlarm(downloadInfo);
            if (downloadInfo.getStatus() == 1) {
                DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
                if (downloadTask2 != null) {
                    new DownloadStatusHandler(downloadTask2, this.mainHandler).onPause();
                    return true;
                }
            } else if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                downloadInfo.setStatus(-2);
                return true;
            }
        }
        return false;
    }

    public synchronized boolean cancel(int i, boolean z) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask == null && DownloadExpSwitchCode.isSwitchEnable(65536)) {
            downloadTask = getDownloadTask(i);
        }
        final DownloadTask downloadTask2 = downloadTask;
        if (downloadTask2 != null) {
            if (!DownloadSetting.obtain(i).optBugFix(DownloadSettingKeys.BugFix.FIX_ON_CANCEL_CALL_TWICE, true)) {
                new DownloadStatusHandler(downloadTask2, this.mainHandler).onCancel();
            }
            final DownloadInfo downloadInfo = downloadTask2.getDownloadInfo();
            final SparseArray<IDownloadListener> downloadListeners = downloadTask2.getDownloadListeners(ListenerType.MAIN);
            final SparseArray<IDownloadListener> downloadListeners2 = downloadTask2.getDownloadListeners(ListenerType.NOTIFICATION);
            this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.1
                @Override // java.lang.Runnable
                public void run() {
                    SparseArray sparseArray;
                    SparseArray sparseArray2 = downloadListeners;
                    if (sparseArray2 != null) {
                        synchronized (sparseArray2) {
                            for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                IDownloadListener iDownloadListener = (IDownloadListener) ZeusTransformUtils.preCheckCast(downloadListeners.get(downloadListeners.keyAt(i2)), IDownloadListener.class, "com.byted.broadcast.lite");
                                if (iDownloadListener != null) {
                                    iDownloadListener.onCanceled(downloadInfo);
                                    downloadTask2.removeCallback(ListenerType.MAIN, iDownloadListener);
                                }
                            }
                        }
                    }
                    DownloadInfo downloadInfo2 = downloadInfo;
                    if (downloadInfo2 == null || !downloadInfo2.canShowNotification() || (sparseArray = downloadListeners2) == null) {
                        return;
                    }
                    synchronized (sparseArray) {
                        for (int i3 = 0; i3 < downloadListeners2.size(); i3++) {
                            IDownloadListener iDownloadListener2 = (IDownloadListener) ZeusTransformUtils.preCheckCast(downloadListeners2.get(downloadListeners2.keyAt(i3)), IDownloadListener.class, "com.byted.broadcast.lite");
                            if (iDownloadListener2 != null) {
                                iDownloadListener2.onCanceled(downloadInfo);
                                downloadTask2.removeCallback(ListenerType.NOTIFICATION, iDownloadListener2);
                            }
                        }
                    }
                }
            });
        }
        DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
        if (DownloadExpSwitchCode.isSwitchEnable(65536)) {
            if (downloadInfo2 != null) {
                downloadInfo2.setStatus(-4);
            }
        } else if (downloadInfo2 != null && DownloadStatus.isDownloading(downloadInfo2.getStatus())) {
            downloadInfo2.setStatus(-4);
        }
        clearDownloadData(i, z, false);
        return true;
    }

    public synchronized boolean resume(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                downloadInfo.setDownloadFromReserveWifi(false);
            }
            tryDownload(downloadTask);
        } else {
            restart(i);
        }
        return true;
    }

    public synchronized boolean restart(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask == null) {
            downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        }
        if (downloadTask == null) {
            return false;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            downloadInfo.setDownloadFromReserveWifi(false);
        }
        tryDownload(downloadTask);
        return true;
    }

    private void cancelAlarm(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            try {
                if (downloadInfo.getStatus() == 7 || downloadInfo.getRetryDelayStatus() != RetryDelayStatus.DELAY_RETRY_NONE) {
                    downloadInfo.setStatus(5);
                    downloadInfo.setRetryDelayStatus(RetryDelayStatus.DELAY_RETRY_NONE);
                    Logger.d(TAG, "cancelAlarm");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public synchronized void setDownloadNotificationEventListener(int i, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        IDownloadNotificationEventListener iDownloadNotificationEventListener2 = (IDownloadNotificationEventListener) ZeusTransformUtils.wrapperContextForParams(iDownloadNotificationEventListener, IDownloadNotificationEventListener.class, "com.byted.broadcast.lite");
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            downloadTask.setNotificationEventListener(iDownloadNotificationEventListener2);
        }
    }

    public synchronized INotificationClickCallback getNotificationClickCallback(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            return downloadTask.getNotificationClickCallback();
        }
        DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.successDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationClickCallback();
        }
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationClickCallback();
        }
        DownloadTask downloadTask4 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationClickCallback();
        }
        DownloadTask downloadTask5 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.waitingAsyncDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationClickCallback();
    }

    public synchronized IDownloadNotificationEventListener getDownloadNotificationEventListener(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            return downloadTask.getNotificationEventListener();
        }
        DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.successDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationEventListener();
        }
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationEventListener();
        }
        DownloadTask downloadTask4 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationEventListener();
        }
        DownloadTask downloadTask5 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.waitingAsyncDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationEventListener();
    }

    public synchronized IDownloadFileUriProvider getDownloadFileUriProvider(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            return downloadTask.getFileUriProvider();
        }
        DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.successDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask2 != null) {
            return downloadTask2.getFileUriProvider();
        }
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 != null) {
            return downloadTask3.getFileUriProvider();
        }
        DownloadTask downloadTask4 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask4 != null) {
            return downloadTask4.getFileUriProvider();
        }
        DownloadTask downloadTask5 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.waitingAsyncDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getFileUriProvider();
    }

    public synchronized boolean retryDelayStart(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            if (downloadInfo.canStartRetryDelayTask()) {
                tryDownload(downloadTask, false);
            }
            return true;
        }
        DownloadInfo downloadInfo2 = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo2 != null && downloadInfo2.canStartRetryDelayTask()) {
            tryDownload(new DownloadTask(downloadInfo2), false);
        }
        return false;
    }

    public synchronized boolean restartAsyncWaitingTask(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.waitingAsyncDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return false;
        }
        if (downloadInfo.canReStartAsyncTask()) {
            tryDownload(downloadTask);
        }
        return true;
    }

    public synchronized void restartAllFailedDownloadTasks(List<String> list) {
        DownloadInfo downloadInfo;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
            boolean isWifi = DownloadExpSwitchCode.isSwitchEnable(DownloadExpSwitchCode.BUGFIX_ONLY_WIFI) ? DownloadUtils.isWifi((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : true;
            for (int i = 0; i < this.failedDownloadTaskMap.size(); i++) {
                DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(this.failedDownloadTaskMap.keyAt(i)), DownloadTask.class, "com.byted.broadcast.lite");
                if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && (!downloadInfo.isOnlyWifi() || isWifi)) {
                    if ((DownloadSetting.obtain(downloadInfo.getId()).optInt(DownloadSettingKeys.AUTO_RESUME, 0) == 1) || (downloadInfo.getMimeType() != null && list2.contains(downloadInfo.getMimeType()))) {
                        downloadInfo.setAutoResumed(true);
                        downloadInfo.setShowNotificationForNetworkResumed(true);
                        tryDownload(downloadTask);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public synchronized void restartAllPauseReserveOnWifiDownloadTasks(List<String> list) {
        DownloadInfo downloadInfo;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (DownloadUtils.isWifi((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            for (int i = 0; i < this.downloadTaskMap.size(); i++) {
                DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(this.downloadTaskMap.keyAt(i)), DownloadTask.class, "com.byted.broadcast.lite");
                if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list2.contains(downloadInfo.getMimeType()) && isPauseReserveOnWifi(downloadInfo)) {
                    downloadInfo.setAutoResumed(true);
                    downloadInfo.setShowNotificationForNetworkResumed(true);
                    tryDownload(downloadTask);
                    downloadInfo.setDownloadFromReserveWifi(true);
                    IReserveWifiStatusListener reserveWifiStatusListener = Downloader.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getReserveWifiStatusListener();
                    if (reserveWifiStatusListener != null) {
                        reserveWifiStatusListener.onStatusChanged(downloadInfo, 5, 2);
                    }
                }
            }
        }
    }

    private boolean isPauseReserveOnWifi(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.statusInPause()) {
            return downloadInfo.isPauseReserveOnWifi();
        }
        return false;
    }

    public void shutDown() {
        List<Integer> allAliveDownloadIds = getAllAliveDownloadIds();
        if (allAliveDownloadIds == null) {
            return;
        }
        Iterator<Integer> it = allAliveDownloadIds.iterator();
        while (it.hasNext()) {
            pause(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    public void clearDownloadData(final int i, final boolean z, final boolean z2) {
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null) {
            cancelAlarm(downloadInfo);
        }
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.2
            @Override // java.lang.Runnable
            public void run() {
                DownloadNotificationManager.getInstance().cancelNotification(i);
            }
        });
        DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadTask downloadTask;
                if (AbsDownloadEngine.this.doCancel(i) == null && (downloadTask = AbsDownloadEngine.this.getDownloadTask(i)) != null) {
                    DownloadInfo downloadInfo2 = downloadTask.getDownloadInfo();
                    SparseArray<IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(ListenerType.SUB);
                    if (downloadListeners != null) {
                        synchronized (downloadListeners) {
                            for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                IDownloadListener iDownloadListener = (IDownloadListener) ZeusTransformUtils.preCheckCast(downloadListeners.get(downloadListeners.keyAt(i2)), IDownloadListener.class, "com.byted.broadcast.lite");
                                if (iDownloadListener != null) {
                                    iDownloadListener.onCanceled(downloadInfo2);
                                    downloadTask.removeCallback(ListenerType.SUB, iDownloadListener);
                                }
                            }
                        }
                    }
                }
                AbsDownloadEngine.this.clearDownloadDataInSubThread(i, z, z2);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void clearDownloadDataInSubThread(int i, boolean z, boolean z2) {
        Logger.d(TAG, "clearDownloadDataInSubThread::id=" + i + " deleteTargetFile=" + z);
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                if (z) {
                    if (z2) {
                        new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName(), false, false).delete();
                    }
                    DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                } else {
                    DownloadUtils.deleteFile(downloadInfo.getTempPath(), downloadInfo.getTempName());
                }
                downloadInfo.erase();
            }
            try {
                this.downloadCache.removeDownloadTaskData(i);
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
            refreshDownloadTaskMap(i, 0, -4);
            if (this.failedDownloadTaskMap.get(i) != null) {
                this.failedDownloadTaskMap.remove(i);
            }
            if (this.successDownloadTaskMap.get(i) != null) {
                this.successDownloadTaskMap.remove(i);
            }
            this.pengingTaskCache.remove(Integer.valueOf(i));
            DownloadSetting.removeTaskDownloadSetting(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void resetDownloadData(final int i, final boolean z) {
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null) {
            cancelAlarm(downloadInfo);
        }
        this.mainHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.4
            @Override // java.lang.Runnable
            public void run() {
                DownloadNotificationManager.getInstance().cancelNotification(i);
            }
        });
        DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.5
            @Override // java.lang.Runnable
            public void run() {
                AbsDownloadEngine.this.doCancel(i);
                AbsDownloadEngine.this.resetDownloadDataInSubThread(i, z);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetDownloadDataInSubThread(int i, boolean z) {
        try {
            DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
            if (downloadInfo != null) {
                DownloadUtils.deleteAllDownloadFiles(downloadInfo, z);
                downloadInfo.erase();
            }
            try {
                this.downloadCache.removeAllDownloadChunk(i);
                this.downloadCache.updateDownloadInfo(downloadInfo);
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
            if (this.failedDownloadTaskMap.get(i) != null) {
                this.failedDownloadTaskMap.remove(i);
            }
            if (this.successDownloadTaskMap.get(i) != null) {
                this.successDownloadTaskMap.remove(i);
            }
            this.pengingTaskCache.remove(Integer.valueOf(i));
            DownloadSetting.removeTaskDownloadSetting(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void forceDownloadIgnoreRecommendSize(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            downloadInfo.setForceIgnoreRecommendSize(true);
            tryDownload(downloadTask);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
    
        if (r1.failedDownloadTaskMap.get(r2) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isInDownloadTaskPool(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L18
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r1.downloadTaskMap     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L13
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r1.failedDownloadTaskMap     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L18
        L13:
            r2 = 1
            goto L19
        L15:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L18:
            r2 = 0
        L19:
            monitor-exit(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.isInDownloadTaskPool(int):boolean");
    }

    public synchronized void removeDownloadListener(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        IDownloadListener iDownloadListener2 = (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener, IDownloadListener.class, "com.byted.broadcast.lite");
        DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask == null) {
            downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.pengingTaskCache.get(Integer.valueOf(i)), DownloadTask.class, "com.byted.broadcast.lite");
        }
        if (downloadTask != null) {
            downloadTask.removeDownloadListener(i2, iDownloadListener2, listenerType, z);
        }
    }

    public synchronized void addDownloadListener(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z) {
        addDownloadListener(i, i2, (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener, IDownloadListener.class, "com.byted.broadcast.lite"), listenerType, z, true);
    }

    public synchronized void addDownloadListener(int i, int i2, IDownloadListener iDownloadListener, ListenerType listenerType, boolean z, boolean z2) {
        DownloadInfo downloadInfo;
        IDownloadListener iDownloadListener2 = (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener, IDownloadListener.class, "com.byted.broadcast.lite");
        DownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask != null) {
            downloadTask.addDownloadListener(i2, iDownloadListener2, listenerType, z);
            DownloadInfo downloadInfo2 = downloadTask.getDownloadInfo();
            if (z2 && downloadInfo2 != null && !isDownloading(i) && (listenerType == ListenerType.MAIN || listenerType == ListenerType.NOTIFICATION)) {
                boolean z3 = true;
                if (listenerType == ListenerType.NOTIFICATION && !downloadInfo2.canShowNotification()) {
                    z3 = false;
                }
                if (z3) {
                    this.mainHandler.post(new Runnable(this, iDownloadListener2, downloadInfo2, downloadTask, listenerType) { // from class: com.ss.android.socialbase.downloader.impls.AbsDownloadEngine.6
                        final /* synthetic */ AbsDownloadEngine this$0;
                        final /* synthetic */ DownloadInfo val$downloadInfo;
                        final /* synthetic */ DownloadTask val$downloadTask;
                        final /* synthetic */ IDownloadListener val$listener;
                        final /* synthetic */ ListenerType val$listenerType;

                        {
                            IDownloadListener iDownloadListener3 = (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener2, IDownloadListener.class, "com.byted.broadcast.lite");
                            this.this$0 = this;
                            this.val$listener = iDownloadListener3;
                            this.val$downloadInfo = downloadInfo2;
                            this.val$downloadTask = downloadTask;
                            this.val$listenerType = listenerType;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (this.val$listener != null) {
                                if (this.val$downloadInfo.getStatus() == -3) {
                                    this.val$listener.onSuccessed(this.val$downloadInfo);
                                    this.val$downloadTask.removeCallback(this.val$listenerType, this.val$listener);
                                } else if (this.val$downloadInfo.getStatus() == -1) {
                                    this.val$listener.onFailed(this.val$downloadInfo, new BaseException(1000, "try add listener for failed task"));
                                    this.val$downloadTask.removeCallback(this.val$listenerType, this.val$listener);
                                }
                            }
                        }
                    });
                }
            }
        } else if (DownloadExpSwitchCode.isSwitchEnable(DownloadExpSwitchCode.BUGFIX_FIX_ADD_LISTENER) && (downloadInfo = this.downloadCache.getDownloadInfo(i)) != null && downloadInfo.getStatus() != -3) {
            DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.pengingTaskCache.get(Integer.valueOf(i)), DownloadTask.class, "com.byted.broadcast.lite");
            if (downloadTask2 == null) {
                downloadTask2 = new DownloadTask(downloadInfo);
                this.pengingTaskCache.put(Integer.valueOf(i), downloadTask2);
            }
            downloadTask2.addDownloadListener(i2, iDownloadListener2, listenerType, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadTask getDownloadTask(int i) {
        DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask != null) {
            return downloadTask;
        }
        DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.failedDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask2 != null) {
            return downloadTask2;
        }
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.successDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 != null) {
            return downloadTask3;
        }
        DownloadTask downloadTask4 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.retryDelayDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        return downloadTask4 == null ? (DownloadTask) ZeusTransformUtils.preCheckCast(this.waitingAsyncDownloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite") : downloadTask4;
    }

    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = getAllAliveDownloadIds().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = getDownloadInfo(((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue());
            if (downloadInfo != null && str.equals(downloadInfo.getMimeType())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    private void notifyDownloadTaskStatus(int i, BaseException baseException, DownloadTask downloadTask) {
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            SparseArray<IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(ListenerType.MAIN);
            SparseArray<IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(ListenerType.NOTIFICATION);
            boolean z = downloadTask.canShowNotification() || downloadInfo.isAutoInstallWithoutNotification();
            DownloadListenerUtils.notifyListener(i, downloadListeners, true, downloadInfo, baseException, ListenerType.MAIN, downloadTask);
            DownloadListenerUtils.notifyListener(i, downloadListeners2, z, downloadInfo, baseException, ListenerType.NOTIFICATION, downloadTask);
        }
    }

    private void tryDownloadNextTaskInQueue(int i) {
        DownloadTask downloadTask;
        if (this.orderedTaskQueue.isEmpty()) {
            return;
        }
        DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.orderedTaskQueue.getFirst(), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask2 != null && downloadTask2.getDownloadId() == i) {
            this.orderedTaskQueue.poll();
        }
        if (this.orderedTaskQueue.isEmpty() || (downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.orderedTaskQueue.getFirst(), DownloadTask.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        tryDownload(downloadTask, true);
    }

    private void removeTask(int i, int i2) {
        Logger.d(TAG, "removeTask id: " + i + " listener hasCode: " + i2);
        if (i2 == 0) {
            this.downloadTaskMap.remove(i);
            this.downloadTaskWithListenerMap.remove(i);
            return;
        }
        SparseArray sparseArray = (SparseArray) ZeusTransformUtils.preCheckCast(this.downloadTaskWithListenerMap.get(i), SparseArray.class, "com.byted.broadcast.lite");
        if (sparseArray != null) {
            sparseArray.remove(i2);
            Logger.d(TAG, "after downloadTaskWithListenerMap removeTask taskArray.size: " + sparseArray.size());
            if (sparseArray.size() == 0) {
                this.downloadTaskMap.remove(i);
                this.downloadTaskWithListenerMap.remove(i);
                return;
            }
            return;
        }
        this.downloadTaskMap.remove(i);
    }

    public synchronized void refreshDownloadTaskMap(int i, int i2, int i3) {
        if (i3 != -7) {
            if (i3 == -6) {
                this.successDownloadTaskMap.put(i, (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite"));
                removeTask(i, i2);
            } else if (i3 == -4) {
                removeTask(i, i2);
                tryDownloadNextTaskInQueue(i);
            } else if (i3 == -3) {
                this.successDownloadTaskMap.put(i, (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite"));
                removeTask(i, i2);
                tryDownloadNextTaskInQueue(i);
            } else if (i3 != -1) {
                if (i3 == 7) {
                    DownloadTask downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
                    if (downloadTask != null) {
                        if (this.retryDelayDownloadTaskMap.get(i) == null) {
                            this.retryDelayDownloadTaskMap.put(i, downloadTask);
                        }
                        removeTask(i, i2);
                    }
                    tryDownloadNextTaskInQueue(i);
                } else if (i3 == 8) {
                    DownloadTask downloadTask2 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
                    if (downloadTask2 != null && this.waitingAsyncDownloadTaskMap.get(i) == null) {
                        this.waitingAsyncDownloadTaskMap.put(i, downloadTask2);
                    }
                    tryDownloadNextTaskInQueue(i);
                }
            }
        }
        DownloadTask downloadTask3 = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
        if (downloadTask3 != null) {
            if (this.failedDownloadTaskMap.get(i) == null) {
                this.failedDownloadTaskMap.put(i, downloadTask3);
            }
            removeTask(i, i2);
        }
        tryDownloadNextTaskInQueue(i);
    }

    @Override // com.ss.android.socialbase.downloader.thread.WeakDownloadHandler.IHandler
    public void handleMsg(Message message) {
        int i = message.arg1;
        int i2 = message.arg2;
        Logger.d(TAG, "handleMsg id: " + i + " listener hasCode: " + i2);
        DownloadTask downloadTask = null;
        BaseException baseException = ZeusTransformUtils.instanceOf(message.obj, Exception.class) ? (BaseException) ZeusTransformUtils.preCheckCast(message.obj, BaseException.class, "com.byted.broadcast.lite") : null;
        synchronized (this) {
            if (i2 == 0) {
                downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(this.downloadTaskMap.get(i), DownloadTask.class, "com.byted.broadcast.lite");
            } else {
                SparseArray sparseArray = (SparseArray) ZeusTransformUtils.preCheckCast(this.downloadTaskWithListenerMap.get(i), SparseArray.class, "com.byted.broadcast.lite");
                if (sparseArray != null) {
                    downloadTask = (DownloadTask) ZeusTransformUtils.preCheckCast(sparseArray.get(i2), DownloadTask.class, "com.byted.broadcast.lite");
                }
            }
            if (downloadTask == null) {
                return;
            }
            notifyDownloadTaskStatus(message.what, baseException, downloadTask);
            refreshDownloadTaskMap(i, i2, message.what);
        }
    }

    public void setThrottleNetSpeed(int i, long j, int i2) {
        DownloadInfo downloadInfo = this.downloadCache.getDownloadInfo(i);
        if (downloadInfo != null) {
            downloadInfo.setThrottleNetSpeed(j, i2);
        }
        doSetThrottleNetSpeed(i, j, i2);
    }
}
