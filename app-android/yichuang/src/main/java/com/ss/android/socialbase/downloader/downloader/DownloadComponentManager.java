package com.ss.android.socialbase.downloader.downloader;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.DownloadCacheSyncStatus;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.depend.IDownloadSettings;
import com.ss.android.socialbase.downloader.depend.IDownloadTaskExecuteListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.depend.ProcessCallback;
import com.ss.android.socialbase.downloader.downloader.ITTNetHandler;
import com.ss.android.socialbase.downloader.impls.AbsDownloadEngine;
import com.ss.android.socialbase.downloader.impls.DefaultChunkAdjustCalculator;
import com.ss.android.socialbase.downloader.impls.DefaultChunkCntCalculator;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadEngine;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadHeadHttpService;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadHttpService;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadServiceHandler;
import com.ss.android.socialbase.downloader.impls.DefaultIdGenerator;
import com.ss.android.socialbase.downloader.impls.DefaultRetryDelayTimeCalculator;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.impls.DownloadProxy;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener;
import com.ss.android.socialbase.downloader.monitor.InnerEventListener;
import com.ss.android.socialbase.downloader.network.IDownloadDns;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpService;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.n;
import f.o;
import f.x;
import f.y;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadComponentManager {
    public static final int NET_LIB_DEFAULT = 0;
    public static final int NET_LIB_HOST = 1;
    public static final int NET_LIB_NO_BACKUP = 2;
    private static volatile Context appContext;
    private static volatile IChunkAdjustCalculator chunkAdjustCalculator;
    private static volatile IChunkCntCalculator chunkCntCalculator;
    private static volatile ExecutorService chunkDownloadExecutor;
    private static volatile ExecutorService cpuThreadExecutor;
    private static volatile ExecutorService dbThreadExecutor;
    private static volatile IDownloadDns defaultDownloadDns;
    private static volatile IDownloadHeadHttpService defaultHeadHttpService;
    private static volatile IDownloadHttpService defaultHttpService;
    private static volatile IDownloadCache downloadCache;
    private static final List<IDownloadCacheSyncStatusListener> downloadCacheSyncStatusListeners;
    private static volatile IDownloadDns downloadDns;
    private static volatile AbsDownloadEngine downloadEngine;
    private static InnerEventListener downloadEventListener;
    private static int downloadExpSwitchCode;
    private static volatile IDownloadInterceptor downloadInterceptor;
    private static volatile IDownloadLaunchHandler downloadLaunchHandler;
    private static volatile IDownloadMonitorListener downloadMonitorListener;
    private static volatile DownloadReceiver downloadReceiver;
    private static volatile IDownloadServiceHandler downloadServiceHandler;
    private static volatile IDownloadSettings downloadSettings;
    private static final List<IDownloadTaskExecuteListener> downloadTaskExecuteListeners;
    private static final int fixedCPUPoolSize;
    private static final int fixedDBPoolSize;
    private static final int fixedIOPoolSize;
    private static final int fixedMIXPoolSize;
    private static volatile boolean hasInit;
    private static volatile IDownloadHeadHttpService headHttpService;
    private static volatile IDownloadHttpService httpService;
    private static boolean httpServiceInit;
    private static volatile ITTNetHandler iTTNetHandler;
    private static volatile IDownloadIdGenerator idGenerator;
    private static volatile IDownloadServiceHandler independentDownloadServiceHandler;
    private static volatile IndependentHolderCreator independentHolderCreator;
    private static volatile ExecutorService ioThreadExecutor;
    private static int maxDownloadPoolSize;
    private static volatile ExecutorService mixApkDownloadExecutor;
    private static volatile ExecutorService mixDefaultDownloadExecutor;
    private static volatile ExecutorService mixFrequentDownloadExecutor;
    private static volatile IMonitorConfig monitorConfig;
    private static boolean needAutoRefreshUnSuccessTask;
    private static boolean notAutoRebootService;
    private static volatile INotificationClickCallback notificationClickCallback;
    private static volatile ExecutorService okHttpDispatcherExecutor;
    private static IReserveWifiStatusListener reserveWifiStatusListener;
    private static volatile IRetryDelayTimeCalculator retryDelayTimeCalculator;
    private static int writeBufferSize;
    private static volatile List<ProcessCallback> processCallbacks = new CopyOnWriteArrayList();
    private static volatile boolean downloadInMultiProcess = false;
    private static volatile x sOkHttpClient = null;
    private static final List<IDownloadCompleteHandler> downloadCompleteHandlers = new ArrayList();
    private static boolean isReceiverRegistered = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface IndependentHolderCreator {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public interface OnMainProcessRebindErrorListener {
            void onRebindError();
        }

        ISqlDownloadCache createCache(OnMainProcessRebindErrorListener onMainProcessRebindErrorListener);

        IDownloadProxy createProxy();

        IDownloadServiceHandler createServiceHandler();
    }

    public static AlarmManager getAlarmManager() {
        return null;
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        fixedCPUPoolSize = availableProcessors;
        fixedIOPoolSize = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        fixedMIXPoolSize = availableProcessors;
        fixedDBPoolSize = availableProcessors;
        writeBufferSize = 8192;
        downloadCacheSyncStatusListeners = new ArrayList();
        downloadTaskExecuteListeners = new ArrayList();
        needAutoRefreshUnSuccessTask = true;
        notAutoRebootService = false;
        hasInit = false;
    }

    private DownloadComponentManager() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void initComponent(DownloaderBuilder downloaderBuilder) {
        synchronized (DownloadComponentManager.class) {
            if (hasInit) {
                Logger.e("DownloadComponentManager", "component has init");
                return;
            }
            boolean z = downloadInMultiProcess;
            setDownloadBuilder(downloaderBuilder);
            if (downloadCache == null) {
                downloadCache = new DefaultDownloadCache();
            }
            if (downloadServiceHandler == null) {
                downloadServiceHandler = new DefaultDownloadServiceHandler();
            }
            if (independentDownloadServiceHandler == null && independentHolderCreator != null) {
                independentDownloadServiceHandler = independentHolderCreator.createServiceHandler();
            }
            if (idGenerator == null) {
                idGenerator = new DefaultIdGenerator();
            }
            if (downloadEngine == null) {
                downloadEngine = new DefaultDownloadEngine();
            }
            if (chunkCntCalculator == null) {
                chunkCntCalculator = new DefaultChunkCntCalculator();
            }
            if (chunkAdjustCalculator == null) {
                chunkAdjustCalculator = new DefaultChunkAdjustCalculator();
            }
            if (retryDelayTimeCalculator == null) {
                retryDelayTimeCalculator = new DefaultRetryDelayTimeCalculator();
            }
            int i = maxDownloadPoolSize;
            if (i <= 0 || i > fixedCPUPoolSize) {
                maxDownloadPoolSize = fixedCPUPoolSize;
            }
            registerDownloadReceiver();
            if (downloadInMultiProcess && !z && !DownloadUtils.isDownloaderProcess()) {
                DownloadProxy.get(true).startService();
            } else if (DownloadUtils.isMainThread()) {
                ExecutorService iOThreadExecutor = getIOThreadExecutor();
                if (iOThreadExecutor != null) {
                    iOThreadExecutor.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DownloadComponentManager.getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                            if (context != null) {
                                DownloadUtils.getCurProcessName(context);
                            }
                        }
                    });
                }
            } else {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    DownloadUtils.getCurProcessName(context);
                }
            }
            ensureOPPO();
            hasInit = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void coverComponent(DownloaderBuilder downloaderBuilder) {
        synchronized (DownloadComponentManager.class) {
            setDownloadBuilder(downloaderBuilder);
        }
    }

    private static void setDownloadBuilder(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder != null) {
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(downloaderBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                setAppContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(downloaderBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            if (downloaderBuilder.getDownloadCache() != null) {
                setDownloadCache(downloaderBuilder.getDownloadCache());
            }
            if (downloaderBuilder.getIdGenerator() != null) {
                setIdGenerator(downloaderBuilder.getIdGenerator());
            }
            if (downloaderBuilder.getChunkCntCalculator() != null) {
                setChunkCntCalculator(downloaderBuilder.getChunkCntCalculator());
            }
            if (downloaderBuilder.getNotificationClickCallback() != null) {
                setNotificationClickCallback(downloaderBuilder.getNotificationClickCallback());
            }
            if (downloaderBuilder.getMaxDownloadPoolSize() != 0) {
                setMaxDownloadPoolSize(downloaderBuilder.getMaxDownloadPoolSize());
            }
            if (downloaderBuilder.getHttpService() != null) {
                setHttpService(downloaderBuilder.getHttpService());
            }
            if (downloaderBuilder.getHeadHttpService() != null) {
                setHeadHttpService(downloaderBuilder.getHeadHttpService());
            }
            if (downloaderBuilder.getDownloadLaunchHandler() != null) {
                setDownloadLaunchHandler(downloaderBuilder.getDownloadLaunchHandler());
            }
            if (downloaderBuilder.getCPUThreadExecutor() != null) {
                setCPUThreadExecutor(downloaderBuilder.getCPUThreadExecutor());
            }
            if (downloaderBuilder.getIOThreadExecutor() != null) {
                setIOThreadExecutor(downloaderBuilder.getIOThreadExecutor());
            }
            if (downloaderBuilder.getMixDefaultDownloadExecutor() != null) {
                setMixDefaultDownloadExecutor(downloaderBuilder.getMixDefaultDownloadExecutor());
            }
            if (downloaderBuilder.getMixFrequentDownloadExecutor() != null) {
                setMixFrequentDownloadExecutor(downloaderBuilder.getMixFrequentDownloadExecutor());
            }
            if (downloaderBuilder.getMixApkDownloadExecutor() != null) {
                setMixApkDownloadExecutor(downloaderBuilder.getMixApkDownloadExecutor());
            }
            if (downloaderBuilder.getDBThreadExecutor() != null) {
                setDBThreadExecutor(downloaderBuilder.getDBThreadExecutor());
            }
            if (downloaderBuilder.getChunkThreadExecutor() != null) {
                setChunkDownloadExecutor(downloaderBuilder.getChunkThreadExecutor());
            }
            if (downloaderBuilder.getOkHttpDispatcherExecutor() != null) {
                setOkHttpDispatcherExecutor(downloaderBuilder.getOkHttpDispatcherExecutor());
            }
            if (!downloaderBuilder.getDownloadCompleteHandlers().isEmpty()) {
                setDownloadCompleteHandlers(downloaderBuilder.getDownloadCompleteHandlers());
            }
            if (downloaderBuilder.getMonitorConfig() != null) {
                monitorConfig = downloaderBuilder.getMonitorConfig();
            }
            if (downloaderBuilder.getWriteBufferSize() > 1024) {
                writeBufferSize = downloaderBuilder.getWriteBufferSize();
            }
            if (downloaderBuilder.getChunkAdjustCalculator() != null) {
                setChunkAdjustCalculator(downloaderBuilder.getChunkAdjustCalculator());
            }
            if (downloaderBuilder.isDownloadInMultiProcess()) {
                downloadInMultiProcess = true;
            }
            if (downloaderBuilder.getDownloadExpSwitch() != 0) {
                downloadExpSwitchCode = downloaderBuilder.getDownloadExpSwitch();
            }
            if (downloaderBuilder.getDownloadSetting() != null) {
                setDownloadSetting(downloaderBuilder.getDownloadSetting());
            }
            if (downloaderBuilder.getDownloadDns() != null) {
                downloadDns = downloaderBuilder.getDownloadDns();
            }
            if (downloaderBuilder.getTTNetHandler() != null) {
                iTTNetHandler = downloaderBuilder.getTTNetHandler();
                if (iTTNetHandler.isTTNetEnable()) {
                    setHttpService(iTTNetHandler.getTTNetDownloadHttpService());
                    setHeadHttpService(iTTNetHandler.getTTNetDownloadHeadHttpService());
                } else {
                    setHttpService(getDefaultHttpService());
                    setHeadHttpService(getDefaultHeadHttpService());
                }
            }
            if (downloaderBuilder.getDownloadInterceptor() != null) {
                setDownloadInterceptor(downloaderBuilder.getDownloadInterceptor());
            }
            needAutoRefreshUnSuccessTask(downloaderBuilder.needAutoRefreshUnSuccessTask());
            if (downloaderBuilder.getDownloadMonitorListener() != null) {
                setDownloadMonitorListener(downloaderBuilder.getDownloadMonitorListener());
            }
        }
    }

    private static void registerDownloadReceiver() {
        if (downloadReceiver == null) {
            downloadReceiver = new DownloadReceiver();
        }
        if (isReceiverRegistered) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            ZeusTransformUtils.registerReceiver(appContext, downloadReceiver, intentFilter, "com.byted.broadcast.lite");
            isReceiverRegistered = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void unRegisterDownloadReceiver() {
        synchronized (DownloadComponentManager.class) {
            try {
                if (isReceiverRegistered && downloadReceiver != null && appContext != null) {
                    ZeusTransformUtils.unregisterReceiver(appContext, downloadReceiver, "com.byted.broadcast.lite");
                    isReceiverRegistered = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static synchronized void setDownloadInMultiProcess() {
        synchronized (DownloadComponentManager.class) {
            if (downloadInMultiProcess) {
                return;
            }
            downloadInMultiProcess = true;
            try {
                Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Class<?>) DownloadHandleService.class);
                intent.setAction(DownloadConstants.ACTION_DOWNLOAD_MULTI_PROCESS_NOTIFY);
                ZeusTransformUtils.startService((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getAppContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent, "com.byted.broadcast.lite");
                if (!DownloadUtils.isDownloaderProcess()) {
                    DownloadProxy.get(true).startService();
                }
            } catch (Throwable th) {
                downloadInMultiProcess = false;
                th.printStackTrace();
            }
        }
    }

    public static synchronized boolean isDownloadInMultiProcess() {
        boolean z;
        synchronized (DownloadComponentManager.class) {
            z = downloadInMultiProcess;
        }
        return z;
    }

    public static IDownloadHttpService getHttpService() {
        return httpService;
    }

    public static void addProcessCallback(ProcessCallback processCallback) {
        ProcessCallback processCallback2 = (ProcessCallback) ZeusTransformUtils.wrapperContextForParams(processCallback, ProcessCallback.class, "com.byted.broadcast.lite");
        if (processCallback2 == null) {
            return;
        }
        processCallbacks.add(processCallback2);
    }

    public static List<ProcessCallback> getProcessCallbacks() {
        return processCallbacks;
    }

    public static void addDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
        IDownloadCompleteHandler iDownloadCompleteHandler2 = (IDownloadCompleteHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteHandler, IDownloadCompleteHandler.class, "com.byted.broadcast.lite");
        List<IDownloadCompleteHandler> list = downloadCompleteHandlers;
        synchronized (list) {
            if (iDownloadCompleteHandler2 != null) {
                if (!list.contains(iDownloadCompleteHandler2)) {
                    list.add(iDownloadCompleteHandler2);
                }
            }
        }
    }

    public static void removeDownloadCompleteHandler(IDownloadCompleteHandler iDownloadCompleteHandler) {
        IDownloadCompleteHandler iDownloadCompleteHandler2 = (IDownloadCompleteHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteHandler, IDownloadCompleteHandler.class, "com.byted.broadcast.lite");
        List<IDownloadCompleteHandler> list = downloadCompleteHandlers;
        synchronized (list) {
            if (iDownloadCompleteHandler2 != null) {
                if (list.contains(iDownloadCompleteHandler2)) {
                    list.remove(iDownloadCompleteHandler2);
                }
            }
        }
    }

    public static void registerDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener2 = (IDownloadCacheSyncStatusListener) ZeusTransformUtils.wrapperContextForParams(iDownloadCacheSyncStatusListener, IDownloadCacheSyncStatusListener.class, "com.byted.broadcast.lite");
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            if (iDownloadCacheSyncStatusListener2 != null) {
                if (!list.contains(iDownloadCacheSyncStatusListener2)) {
                    list.add(iDownloadCacheSyncStatusListener2);
                }
            }
        }
    }

    public static void unRegisterDownloadCacheSyncListener(IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener) {
        IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener2 = (IDownloadCacheSyncStatusListener) ZeusTransformUtils.wrapperContextForParams(iDownloadCacheSyncStatusListener, IDownloadCacheSyncStatusListener.class, "com.byted.broadcast.lite");
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            if (iDownloadCacheSyncStatusListener2 != null) {
                if (list.contains(iDownloadCacheSyncStatusListener2)) {
                    list.remove(iDownloadCacheSyncStatusListener2);
                }
            }
        }
    }

    public static void registerDownloadTaskExecuteListener(IDownloadTaskExecuteListener iDownloadTaskExecuteListener) {
        IDownloadTaskExecuteListener iDownloadTaskExecuteListener2 = (IDownloadTaskExecuteListener) ZeusTransformUtils.wrapperContextForParams(iDownloadTaskExecuteListener, IDownloadTaskExecuteListener.class, "com.byted.broadcast.lite");
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            if (iDownloadTaskExecuteListener2 != null) {
                if (!list.contains(iDownloadTaskExecuteListener2)) {
                    list.add(iDownloadTaskExecuteListener2);
                }
            }
        }
    }

    public static void unRegisterDownloadTaskExecuteListener(IDownloadTaskExecuteListener iDownloadTaskExecuteListener) {
        IDownloadTaskExecuteListener iDownloadTaskExecuteListener2 = (IDownloadTaskExecuteListener) ZeusTransformUtils.wrapperContextForParams(iDownloadTaskExecuteListener, IDownloadTaskExecuteListener.class, "com.byted.broadcast.lite");
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            if (iDownloadTaskExecuteListener2 != null) {
                if (list.contains(iDownloadTaskExecuteListener2)) {
                    list.remove(iDownloadTaskExecuteListener2);
                }
            }
        }
    }

    public static void onDownloadCacheSyncCallback(DownloadCacheSyncStatus downloadCacheSyncStatus) {
        List<IDownloadCacheSyncStatusListener> list = downloadCacheSyncStatusListeners;
        synchronized (list) {
            Iterator<IDownloadCacheSyncStatusListener> it = list.iterator();
            while (it.hasNext()) {
                IDownloadCacheSyncStatusListener iDownloadCacheSyncStatusListener = (IDownloadCacheSyncStatusListener) ZeusTransformUtils.preCheckCast(it.next(), IDownloadCacheSyncStatusListener.class, "com.byted.broadcast.lite");
                if (iDownloadCacheSyncStatusListener != null) {
                    if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_START) {
                        iDownloadCacheSyncStatusListener.onStart();
                    } else if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_SUCCESS) {
                        iDownloadCacheSyncStatusListener.onSuccess();
                    }
                }
            }
            if (downloadCacheSyncStatus == DownloadCacheSyncStatus.SYNC_SUCCESS) {
                downloadCacheSyncStatusListeners.clear();
            }
        }
    }

    public static void onDownloadTaskStart(DownloadTask downloadTask, int i) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            Iterator<IDownloadTaskExecuteListener> it = list.iterator();
            while (it.hasNext()) {
                IDownloadTaskExecuteListener iDownloadTaskExecuteListener = (IDownloadTaskExecuteListener) ZeusTransformUtils.preCheckCast(it.next(), IDownloadTaskExecuteListener.class, "com.byted.broadcast.lite");
                if (iDownloadTaskExecuteListener != null) {
                    iDownloadTaskExecuteListener.onStart(downloadTask, i);
                }
            }
        }
    }

    public static void onDownloadTaskFinish(DownloadTask downloadTask, int i) {
        List<IDownloadTaskExecuteListener> list = downloadTaskExecuteListeners;
        synchronized (list) {
            Iterator<IDownloadTaskExecuteListener> it = list.iterator();
            while (it.hasNext()) {
                IDownloadTaskExecuteListener iDownloadTaskExecuteListener = (IDownloadTaskExecuteListener) ZeusTransformUtils.preCheckCast(it.next(), IDownloadTaskExecuteListener.class, "com.byted.broadcast.lite");
                if (iDownloadTaskExecuteListener != null) {
                    iDownloadTaskExecuteListener.onFinish(downloadTask, i);
                }
            }
        }
    }

    public static IDownloadHeadHttpService getHeadHttpService() {
        return headHttpService;
    }

    public static IDownloadMonitorListener getDownloadMonitorListener() {
        return downloadMonitorListener;
    }

    public static IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, List<HttpHeader> list) throws Exception {
        return downloadWithConnection(z, i, str, null, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), 0, false, null);
    }

    public static IDownloadHttpConnection downloadWithConnection(boolean z, int i, String str, String str2, List<HttpHeader> list, int i2, boolean z2, DownloadInfo downloadInfo) throws Exception {
        int i3;
        IDownloadHttpConnection downloadWithConnection2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str2)) {
            i3 = !z ? 2 : i2;
        } else {
            if (list2 == null) {
                list2 = new ArrayList();
            }
            list2.add(new HttpHeader(DownloadConstants.EXTRA_REQUEST_HOST_IP, str2));
            i3 = 1;
        }
        List list3 = list2;
        Exception exc = null;
        for (int i4 : getDownloadNetLibs(i3)) {
            try {
                downloadWithConnection2 = downloadWithConnection2(i, str, str2, list3, i4, z2, downloadInfo);
            } catch (Exception e2) {
                if (downloadInfo != null && downloadInfo.isExpiredRedownload() && DownloadUtils.isResponseCode304Error(e2) && DownloadUtils.hasDownloadCacheHeader(list3)) {
                    Logger.d("dcach::http exception 304, throw excepiton, not retry " + e2);
                    throw e2;
                }
                exc = e2;
            }
            if (downloadWithConnection2 != null) {
                return downloadWithConnection2;
            }
        }
        if (exc == null) {
            return null;
        }
        throw exc;
    }

    private static IDownloadHttpService getHttpServiceInternal(int i) {
        if (2 != i) {
            return i == 1 ? getHttpService() : getDefaultHttpService();
        }
        IDownloadHttpService httpService2 = getHttpService();
        return httpService2 != null ? httpService2 : getDefaultHttpService();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ss.android.socialbase.downloader.network.IDownloadHttpConnection downloadWithConnection2(int r12, java.lang.String r13, java.lang.String r14, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r15, int r16, boolean r17, com.ss.android.socialbase.downloader.model.DownloadInfo r18) throws com.ss.android.socialbase.downloader.exception.BaseException, java.io.IOException {
        /*
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r15
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r15, r0, r1)
            java.util.List r0 = (java.util.List) r0
            com.ss.android.socialbase.downloader.network.IDownloadHttpService r1 = getHttpServiceInternal(r16)
            if (r1 == 0) goto L5a
            r2 = 0
            r10 = 0
            r3 = 0
            if (r17 == 0) goto L22
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1f
            goto L22
        L1c:
            r0 = move-exception
            r6 = r13
            goto L3e
        L1f:
            r0 = move-exception
            r6 = r13
            goto L41
        L22:
            r5 = r12
            r6 = r13
            com.ss.android.socialbase.downloader.network.IDownloadHttpConnection r0 = r1.downloadWithConnection(r12, r13, r0)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L40
            if (r17 == 0) goto L3c
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r3
            java.lang.String r8 = "get"
            r3 = r0
            r4 = r13
            r5 = r14
            r6 = r1
            r9 = r16
            r11 = r18
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r3, r4, r5, r6, r8, r9, r10, r11)
        L3c:
            return r0
        L3d:
            r0 = move-exception
        L3e:
            r9 = r10
            goto L45
        L40:
            r0 = move-exception
        L41:
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L43
        L43:
            r0 = move-exception
            r9 = r1
        L45:
            if (r17 == 0) goto L59
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r3
            java.lang.String r1 = "get"
            r3 = r13
            r4 = r14
            r5 = r7
            r7 = r1
            r8 = r16
            r10 = r18
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r2, r3, r4, r5, r7, r8, r9, r10)
        L59:
            throw r0
        L5a:
            com.ss.android.socialbase.downloader.exception.BaseException r0 = new com.ss.android.socialbase.downloader.exception.BaseException
            r1 = 1022(0x3fe, float:1.432E-42)
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "httpService not exist, netLib = "
            r3.append(r4)
            r4 = r16
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.downloadWithConnection2(int, java.lang.String, java.lang.String, java.util.List, int, boolean, com.ss.android.socialbase.downloader.model.DownloadInfo):com.ss.android.socialbase.downloader.network.IDownloadHttpConnection");
    }

    public static IDownloadHeadHttpConnection downloadWithHeadConnection(String str, List<HttpHeader> list) throws Exception {
        return downloadWithHeadConnection(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), 0, false, null);
    }

    public static IDownloadHeadHttpConnection downloadWithHeadConnection(String str, List<HttpHeader> list, int i, boolean z, DownloadInfo downloadInfo) throws Exception {
        IDownloadHeadHttpConnection downloadWithHeadConnection2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Exception e2 = null;
        for (int i2 : getDownloadNetLibs(i)) {
            try {
                downloadWithHeadConnection2 = downloadWithHeadConnection2(str, list2, i2, z, downloadInfo);
            } catch (Exception e3) {
                e2 = e3;
            }
            if (downloadWithHeadConnection2 != null) {
                return downloadWithHeadConnection2;
            }
        }
        if (e2 == null) {
            return null;
        }
        throw e2;
    }

    private static IDownloadHeadHttpService getHeadHttpServiceInternal(int i) {
        if (2 != i) {
            return i == 1 ? getHeadHttpService() : getDefaultHeadHttpService();
        }
        IDownloadHeadHttpService headHttpService2 = getHeadHttpService();
        return headHttpService2 != null ? headHttpService2 : getDefaultHeadHttpService();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection downloadWithHeadConnection2(java.lang.String r11, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r12, int r13, boolean r14, com.ss.android.socialbase.downloader.model.DownloadInfo r15) throws com.ss.android.socialbase.downloader.exception.BaseException, java.io.IOException {
        /*
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            java.util.List r12 = (java.util.List) r12
            com.ss.android.socialbase.downloader.network.IDownloadHeadHttpService r0 = getHeadHttpServiceInternal(r13)
            if (r0 == 0) goto L4b
            r1 = 0
            r9 = 0
            r2 = 0
            if (r14 == 0) goto L1a
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L34
        L1a:
            com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection r12 = r0.downloadWithConnection(r11, r12)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L34
            if (r14 == 0) goto L30
            r4 = 0
            long r0 = java.lang.System.currentTimeMillis()
            long r5 = r0 - r2
            java.lang.String r7 = "head"
            r2 = r12
            r3 = r11
            r8 = r13
            r10 = r15
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r2, r3, r4, r5, r7, r8, r9, r10)
        L30:
            return r12
        L31:
            r12 = move-exception
            r8 = r9
            goto L39
        L34:
            r12 = move-exception
            throw r12     // Catch: java.lang.Throwable -> L36
        L36:
            r0 = move-exception
            r8 = r12
            r12 = r0
        L39:
            if (r14 == 0) goto L4a
            r14 = 0
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r2
            java.lang.String r6 = "head"
            r2 = r11
            r3 = r14
            r7 = r13
            r9 = r15
            com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(r1, r2, r3, r4, r6, r7, r8, r9)
        L4a:
            throw r12
        L4b:
            com.ss.android.socialbase.downloader.exception.BaseException r11 = new com.ss.android.socialbase.downloader.exception.BaseException
            r12 = 1022(0x3fe, float:1.432E-42)
            java.io.IOException r14 = new java.io.IOException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "httpService not exist, netLib = "
            r15.append(r0)
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            r14.<init>(r13)
            r11.<init>(r12, r14)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.downloadWithHeadConnection2(java.lang.String, java.util.List, int, boolean, com.ss.android.socialbase.downloader.model.DownloadInfo):com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection");
    }

    private static int[] getDownloadNetLibs(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? new int[]{1, 0} : new int[]{2} : new int[]{0, 1} : new int[]{1} : new int[]{0};
    }

    public static IDownloadHttpService getDefaultHttpService() {
        if (defaultHttpService == null) {
            synchronized (DownloadComponentManager.class) {
                if (defaultHttpService == null) {
                    defaultHttpService = new DefaultDownloadHttpService();
                }
            }
        }
        return defaultHttpService;
    }

    public static IDownloadHeadHttpService getDefaultHeadHttpService() {
        if (defaultHeadHttpService == null) {
            synchronized (DownloadComponentManager.class) {
                if (defaultHeadHttpService == null) {
                    defaultHeadHttpService = new DefaultDownloadHeadHttpService();
                }
            }
        }
        return defaultHeadHttpService;
    }

    public static synchronized void setDownloadLaunchHandler(IDownloadLaunchHandler iDownloadLaunchHandler) {
        synchronized (DownloadComponentManager.class) {
            IDownloadLaunchHandler iDownloadLaunchHandler2 = (IDownloadLaunchHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadLaunchHandler, IDownloadLaunchHandler.class, "com.byted.broadcast.lite");
            if (iDownloadLaunchHandler2 != null) {
                downloadLaunchHandler = iDownloadLaunchHandler2;
                if (ZeusTransformUtils.instanceOf(downloadCache, DefaultDownloadCache.class)) {
                    ((DefaultDownloadCache) ZeusTransformUtils.preCheckCast(downloadCache, DefaultDownloadCache.class, "com.byted.broadcast.lite")).resumeUnCompleteTaskMayDelayed();
                }
            }
        }
    }

    private static void setCPUThreadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            cpuThreadExecutor = executorService2;
        }
    }

    private static void setIOThreadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            ioThreadExecutor = executorService2;
        }
    }

    private static void setMixDefaultDownloadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            mixDefaultDownloadExecutor = executorService2;
        }
    }

    private static void setMixFrequentDownloadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            mixFrequentDownloadExecutor = executorService2;
        }
    }

    private static void setMixApkDownloadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            mixApkDownloadExecutor = executorService2;
        }
    }

    private static void setDBThreadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            dbThreadExecutor = executorService2;
        }
    }

    public static void setChunkDownloadExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            chunkDownloadExecutor = executorService2;
        }
    }

    public static void setOkHttpDispatcherExecutor(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        if (executorService2 != null) {
            okHttpDispatcherExecutor = executorService2;
        }
    }

    public static void setDownloadInterceptor(IDownloadInterceptor iDownloadInterceptor) {
        IDownloadInterceptor iDownloadInterceptor2 = (IDownloadInterceptor) ZeusTransformUtils.wrapperContextForParams(iDownloadInterceptor, IDownloadInterceptor.class, "com.byted.broadcast.lite");
        if (iDownloadInterceptor2 != null) {
            downloadInterceptor = iDownloadInterceptor2;
        }
    }

    private static void setDownloadCompleteHandlers(List<IDownloadCompleteHandler> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<IDownloadCompleteHandler> list3 = downloadCompleteHandlers;
        if (list3.isEmpty()) {
            synchronized (list3) {
                list3.addAll(list2);
            }
        }
    }

    public static void setNotAutoRebootService(boolean z) {
        notAutoRebootService = z;
    }

    public static boolean notAutoRebootService() {
        return DownloadSetting.obtainGlobal().optInt(DownloadSettingKeys.BugFix.NOT_AUTO_BOOT_SERVICE, notAutoRebootService ? 1 : 0) > 0;
    }

    public static synchronized IMonitorConfig getMonitorConfig() {
        IMonitorConfig iMonitorConfig;
        synchronized (DownloadComponentManager.class) {
            iMonitorConfig = monitorConfig;
        }
        return iMonitorConfig;
    }

    public static void submitCPUTask(Runnable runnable) {
        submitCPUTask((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), false);
    }

    public static void submitIOTask(Runnable runnable) {
        submitIOTask((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), false);
    }

    public static void submitCPUTask(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return;
        }
        if (z && !DownloadUtils.isMainThread()) {
            runnable2.run();
        } else {
            getCPUThreadExecutor().execute(runnable2);
        }
    }

    public static void submitIOTask(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return;
        }
        if (z && !DownloadUtils.isMainThread()) {
            runnable2.run();
        } else {
            getIOThreadExecutor().execute(runnable2);
        }
    }

    public static void submitDBTask(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (runnable2 == null) {
            return;
        }
        if (!DownloadUtils.isMainThread()) {
            runnable2.run();
        } else {
            getDBThreadExecutorService().execute(runnable2);
        }
    }

    public static ExecutorService getCPUThreadExecutor() {
        if (cpuThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (cpuThreadExecutor == null) {
                    int i = fixedCPUPoolSize;
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-cpu-fixed", true));
                    try {
                        pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    cpuThreadExecutor = pThreadPoolExecutor;
                }
            }
        }
        return cpuThreadExecutor;
    }

    public static ExecutorService getIOThreadExecutor() {
        return ioThreadExecutor != null ? ioThreadExecutor : getCPUThreadExecutor();
    }

    public static ExecutorService getMixFrequentThreadExecutor() {
        return mixFrequentDownloadExecutor != null ? mixFrequentDownloadExecutor : getMixDefaultThreadExecutor();
    }

    public static ExecutorService getMixApkThreadExecutor() {
        return mixApkDownloadExecutor != null ? mixApkDownloadExecutor : getMixDefaultThreadExecutor();
    }

    public static ExecutorService getMixDefaultThreadExecutor() {
        if (mixDefaultDownloadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (mixDefaultDownloadExecutor == null) {
                    int i = fixedMIXPoolSize;
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-mix-fixed", true));
                    try {
                        pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    mixDefaultDownloadExecutor = pThreadPoolExecutor;
                }
            }
        }
        return mixDefaultDownloadExecutor;
    }

    public static ExecutorService getChunkDownloadThreadExecutorService() {
        if (chunkDownloadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (chunkDownloadExecutor == null) {
                    int i = fixedIOPoolSize;
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-chunk-fixed", true));
                    try {
                        pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    chunkDownloadExecutor = pThreadPoolExecutor;
                }
            }
        }
        return chunkDownloadExecutor;
    }

    public static ExecutorService getDBThreadExecutorService() {
        if (dbThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (dbThreadExecutor == null) {
                    int i = fixedDBPoolSize;
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("DownloadThreadPool-db-fixed", true));
                    try {
                        pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    dbThreadExecutor = pThreadPoolExecutor;
                }
            }
        }
        return dbThreadExecutor;
    }

    public static x getDownloadClient() {
        if (sOkHttpClient == null) {
            synchronized (DownloadComponentManager.class) {
                if (sOkHttpClient == null) {
                    sOkHttpClient = createDownloadClientBuilder().a();
                }
            }
        }
        return sOkHttpClient;
    }

    public static x.a createDownloadClientBuilder() {
        x.a aVar = new x.a();
        int optInt = DownloadSetting.getGlobalSettings().optInt("connect_timeout", 30000);
        long optInt2 = DownloadSetting.getGlobalSettings().optInt(DownloadSettingKeys.IO_TIMEOUT, 30000);
        aVar.a(optInt, TimeUnit.MILLISECONDS).b(optInt2, TimeUnit.MILLISECONDS).c(optInt2, TimeUnit.MILLISECONDS).b(true).a(true).a(Collections.singletonList(y.HTTP_1_1));
        if (okHttpDispatcherExecutor != null) {
            aVar.a(new n(okHttpDispatcherExecutor));
        }
        return aVar;
    }

    public static IDownloadDns getDownloadDns() {
        return downloadDns;
    }

    public static IDownloadDns getDefaultDownloadDns() {
        if (defaultDownloadDns == null) {
            synchronized (DownloadComponentManager.class) {
                if (defaultDownloadDns == null) {
                    defaultDownloadDns = new IDownloadDns() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.2
                        @Override // com.ss.android.socialbase.downloader.network.IDownloadDns
                        public List<InetAddress> lookup(String str) throws UnknownHostException {
                            return o.a.lookup(str);
                        }
                    };
                }
            }
        }
        return defaultDownloadDns;
    }

    public static synchronized IDownloadLaunchHandler getDownloadLaunchHandler() {
        IDownloadLaunchHandler iDownloadLaunchHandler;
        synchronized (DownloadComponentManager.class) {
            iDownloadLaunchHandler = downloadLaunchHandler;
        }
        return iDownloadLaunchHandler;
    }

    public static void setHttpService(IDownloadHttpService iDownloadHttpService) {
        IDownloadHttpService iDownloadHttpService2 = (IDownloadHttpService) ZeusTransformUtils.wrapperContextForParams(iDownloadHttpService, IDownloadHttpService.class, "com.byted.broadcast.lite");
        if (iDownloadHttpService2 != null) {
            httpService = iDownloadHttpService2;
        }
        httpServiceInit = httpService != null;
    }

    public static void setHeadHttpService(IDownloadHeadHttpService iDownloadHeadHttpService) {
        IDownloadHeadHttpService iDownloadHeadHttpService2 = (IDownloadHeadHttpService) ZeusTransformUtils.wrapperContextForParams(iDownloadHeadHttpService, IDownloadHeadHttpService.class, "com.byted.broadcast.lite");
        if (iDownloadHeadHttpService2 != null) {
            headHttpService = iDownloadHeadHttpService2;
        }
    }

    public static IDownloadCache getDownloadCache() {
        if (downloadCache == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadCache == null) {
                    downloadCache = new DefaultDownloadCache();
                }
            }
        }
        return downloadCache;
    }

    private static void setDownloadCache(IDownloadCache iDownloadCache) {
        IDownloadCache iDownloadCache2 = (IDownloadCache) ZeusTransformUtils.wrapperContextForParams(iDownloadCache, IDownloadCache.class, "com.byted.broadcast.lite");
        if (iDownloadCache2 != null) {
            downloadCache = iDownloadCache2;
        }
    }

    public static IDownloadServiceHandler getDownloadServiceHandler() {
        if (downloadServiceHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadServiceHandler == null) {
                    downloadServiceHandler = new DefaultDownloadServiceHandler();
                }
            }
        }
        return downloadServiceHandler;
    }

    public static IDownloadServiceHandler getIndependentDownloadServiceHandler() {
        if (independentDownloadServiceHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (independentDownloadServiceHandler == null) {
                    independentDownloadServiceHandler = independentHolderCreator.createServiceHandler();
                }
            }
        }
        return independentDownloadServiceHandler;
    }

    public static List<IDownloadCompleteHandler> getDownloadCompleteHandlers() {
        return downloadCompleteHandlers;
    }

    public static IDownloadIdGenerator getIdGenerator() {
        if (idGenerator == null) {
            synchronized (DownloadComponentManager.class) {
                if (idGenerator == null) {
                    idGenerator = new DefaultIdGenerator();
                }
            }
        }
        return idGenerator;
    }

    public static AbsDownloadEngine getDownloadEngine() {
        if (downloadEngine == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadEngine == null) {
                    downloadEngine = new DefaultDownloadEngine();
                }
            }
        }
        return downloadEngine;
    }

    private static void setIdGenerator(IDownloadIdGenerator iDownloadIdGenerator) {
        IDownloadIdGenerator iDownloadIdGenerator2 = (IDownloadIdGenerator) ZeusTransformUtils.wrapperContextForParams(iDownloadIdGenerator, IDownloadIdGenerator.class, "com.byted.broadcast.lite");
        if (iDownloadIdGenerator2 != null) {
            idGenerator = iDownloadIdGenerator2;
        }
    }

    private static int getMaxDownloadPoolSize() {
        int i = maxDownloadPoolSize;
        if (i <= 0 || i > fixedCPUPoolSize) {
            maxDownloadPoolSize = fixedCPUPoolSize;
        }
        return maxDownloadPoolSize;
    }

    private static void setMaxDownloadPoolSize(int i) {
        if (i > 0) {
            maxDownloadPoolSize = i;
        }
    }

    public static void setDownloadMonitorListener(IDownloadMonitorListener iDownloadMonitorListener) {
        IDownloadMonitorListener iDownloadMonitorListener2 = (IDownloadMonitorListener) ZeusTransformUtils.wrapperContextForParams(iDownloadMonitorListener, IDownloadMonitorListener.class, "com.byted.broadcast.lite");
        if (iDownloadMonitorListener2 != null) {
            downloadMonitorListener = iDownloadMonitorListener2;
        }
    }

    public static int getDownloadExpSwitchCode() {
        return downloadExpSwitchCode;
    }

    public static JSONObject getDownloadSetting() {
        if (downloadSettings == null || downloadSettings.get() == null) {
            return DownloadConstants.EMPTY_JSON;
        }
        return downloadSettings.get();
    }

    public static void ensureOPPO() {
        if (TextUtils.isEmpty(DownloadConstants.LOWER_OPPO)) {
            DownloadConstants.LOWER_OPPO = "oppo";
            DownloadConstants.UPPER_OPPO = DownloadConstants.LOWER_OPPO.toUpperCase();
        }
    }

    public static void setDownloadSetting(IDownloadSettings iDownloadSettings) {
        downloadSettings = (IDownloadSettings) ZeusTransformUtils.wrapperContextForParams(iDownloadSettings, IDownloadSettings.class, "com.byted.broadcast.lite");
        DownloadSetting.init();
    }

    private static void needAutoRefreshUnSuccessTask(boolean z) {
        needAutoRefreshUnSuccessTask = z;
    }

    public static boolean needAutoRefreshUnSuccessTask() {
        return needAutoRefreshUnSuccessTask;
    }

    public static synchronized int getWriteBufferSize() {
        int i;
        synchronized (DownloadComponentManager.class) {
            i = writeBufferSize;
        }
        return i;
    }

    public static IChunkCntCalculator getChunkCntCalculator() {
        if (chunkCntCalculator == null) {
            synchronized (DownloadComponentManager.class) {
                if (chunkCntCalculator == null) {
                    chunkCntCalculator = new DefaultChunkCntCalculator();
                }
            }
        }
        return chunkCntCalculator;
    }

    private static void setChunkCntCalculator(IChunkCntCalculator iChunkCntCalculator) {
        IChunkCntCalculator iChunkCntCalculator2 = (IChunkCntCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkCntCalculator, IChunkCntCalculator.class, "com.byted.broadcast.lite");
        if (iChunkCntCalculator2 != null) {
            chunkCntCalculator = iChunkCntCalculator2;
        }
    }

    public static void setNotificationClickCallback(INotificationClickCallback iNotificationClickCallback) {
        INotificationClickCallback iNotificationClickCallback2 = (INotificationClickCallback) ZeusTransformUtils.wrapperContextForParams(iNotificationClickCallback, INotificationClickCallback.class, "com.byted.broadcast.lite");
        if (iNotificationClickCallback2 != null) {
            notificationClickCallback = iNotificationClickCallback2;
        }
    }

    public static INotificationClickCallback getNotificationClickCallback() {
        return notificationClickCallback;
    }

    public static IChunkAdjustCalculator getChunkAdjustCalculator() {
        if (chunkAdjustCalculator == null) {
            synchronized (DownloadComponentManager.class) {
                if (chunkAdjustCalculator == null) {
                    chunkAdjustCalculator = new DefaultChunkAdjustCalculator();
                }
            }
        }
        return chunkAdjustCalculator;
    }

    private static void setChunkAdjustCalculator(IChunkAdjustCalculator iChunkAdjustCalculator) {
        IChunkAdjustCalculator iChunkAdjustCalculator2 = (IChunkAdjustCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkAdjustCalculator, IChunkAdjustCalculator.class, "com.byted.broadcast.lite");
        if (iChunkAdjustCalculator2 != null) {
            chunkAdjustCalculator = iChunkAdjustCalculator2;
        }
    }

    public static IRetryDelayTimeCalculator getRetryDelayTimeCalculator() {
        if (retryDelayTimeCalculator == null) {
            synchronized (DownloadComponentManager.class) {
                if (retryDelayTimeCalculator == null) {
                    retryDelayTimeCalculator = new DefaultRetryDelayTimeCalculator();
                }
            }
        }
        return retryDelayTimeCalculator;
    }

    public static ITTNetHandler getTTNetHandler() {
        if (iTTNetHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (iTTNetHandler == null) {
                    iTTNetHandler = new ITTNetHandler.DefaultTTNetHandler();
                }
            }
        }
        return iTTNetHandler;
    }

    public static IDownloadInterceptor getDownloadInterceptor() {
        return downloadInterceptor;
    }

    public static synchronized Context getAppContext() {
        Context context;
        synchronized (DownloadComponentManager.class) {
            context = appContext;
        }
        return context;
    }

    public static synchronized void setAppContext(Context context) {
        synchronized (DownloadComponentManager.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (context2 != null && appContext == null) {
                appContext = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                AppStatusManager.getInstance().init(appContext);
            }
        }
    }

    public static int getDownloadId(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0;
        }
        String taskKey = downloadInfo.getTaskKey();
        if (TextUtils.isEmpty(taskKey)) {
            taskKey = downloadInfo.getUrl();
        }
        return getDownloadId(taskKey, downloadInfo.getSavePath());
    }

    public static int getDownloadId(String str, String str2) {
        IDownloadIdGenerator idGenerator2 = getIdGenerator();
        if (idGenerator2 == null) {
            return 0;
        }
        return idGenerator2.generate(str, str2);
    }

    public static synchronized boolean isHttpServiceInit() {
        boolean z;
        synchronized (DownloadComponentManager.class) {
            z = httpServiceInit;
        }
        return z;
    }

    public static InnerEventListener getEventListener() {
        if (downloadEventListener == null) {
            downloadEventListener = new InnerEventListener() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.3
                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onEvent(int i, String str, JSONObject jSONObject) {
                }

                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onUnityEvent(int i, String str, JSONObject jSONObject) {
                }
            };
        }
        return downloadEventListener;
    }

    public static IReserveWifiStatusListener getReserveWifiStatusListener() {
        return reserveWifiStatusListener;
    }

    public static void setDownloadEventListener(InnerEventListener innerEventListener) {
        downloadEventListener = (InnerEventListener) ZeusTransformUtils.wrapperContextForParams(innerEventListener, InnerEventListener.class, "com.byted.broadcast.lite");
    }

    public static void setReserveWifiStatusListener(IReserveWifiStatusListener iReserveWifiStatusListener) {
        reserveWifiStatusListener = (IReserveWifiStatusListener) ZeusTransformUtils.wrapperContextForParams(iReserveWifiStatusListener, IReserveWifiStatusListener.class, "com.byted.broadcast.lite");
    }

    public static boolean isInit() {
        return hasInit;
    }

    public static void setIndependentServiceCreator(IndependentHolderCreator independentHolderCreator2) {
        IndependentHolderCreator independentHolderCreator3 = (IndependentHolderCreator) ZeusTransformUtils.wrapperContextForParams(independentHolderCreator2, IndependentHolderCreator.class, "com.byted.broadcast.lite");
        Logger.v("wjd", "setIndependentServiceCreator::creator=" + independentHolderCreator3);
        independentHolderCreator = independentHolderCreator3;
    }

    public static boolean supportMultiProc() {
        StringBuilder sb = new StringBuilder();
        sb.append("supportMultiProc::=");
        sb.append(independentHolderCreator != null);
        Logger.v("wjd", sb.toString());
        return independentHolderCreator != null;
    }

    public static IndependentHolderCreator getIndependentHolderCreator() {
        return independentHolderCreator;
    }
}
