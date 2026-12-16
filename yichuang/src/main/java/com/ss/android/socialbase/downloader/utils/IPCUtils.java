package com.ss.android.socialbase.downloader.utils;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.AbsDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator;
import com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor;
import com.ss.android.socialbase.downloader.depend.IDownloadAidlListener;
import com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadExtListener;
import com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadForbiddenHandler;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator;
import com.ss.android.socialbase.downloader.depend.ProcessAidlCallback;
import com.ss.android.socialbase.downloader.depend.ProcessCallback;
import com.ss.android.socialbase.downloader.downloader.IChunkCntCalculator;
import com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadAidlTask;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class IPCUtils {
    private static Handler mMainThreadHandler = new Handler(Looper.getMainLooper());

    public static DownloadAidlTask convertDownloadTaskToAidl(final DownloadTask downloadTask) {
        if (downloadTask == null) {
            return null;
        }
        return new DownloadAidlTask.Stub() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.1
            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public DownloadInfo getDownloadInfo() throws RemoteException {
                return DownloadTask.this.getDownloadInfo();
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IChunkCntAidlCalculator getChunkStrategy() throws RemoteException {
                return IPCUtils.convertCntCalculatorToAidl(DownloadTask.this.getChunkStrategy());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlListener getSingleDownloadListener(int i) throws RemoteException {
                return IPCUtils.convertListenerToAidl(DownloadTask.this.getSingleDownloadListener(DownloadUtils.convertListenerType(i)), i != ListenerType.SUB.ordinal());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public int getDownloadListenerSize(int i) throws RemoteException {
                return DownloadTask.this.getDownloadListenerSize(DownloadUtils.convertListenerType(i));
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlListener getDownloadListenerByIndex(int i, int i2) throws RemoteException {
                return IPCUtils.convertListenerToAidl(DownloadTask.this.getDownloadListenerByIndex(DownloadUtils.convertListenerType(i), i2), i != ListenerType.SUB.ordinal());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadNotificationEventAidlListener getDownloadNotificationEventListener() throws RemoteException {
                return IPCUtils.convertDownloadNotificationEventListenerToAidl(DownloadTask.this.getNotificationEventListener());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public INotificationClickAidlCallback getNotificationClickCallback() throws RemoteException {
                return IPCUtils.convertNotificationClickCallbackToAidl(DownloadTask.this.getNotificationClickCallback());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlInterceptor getInterceptor() throws RemoteException {
                return IPCUtils.convertInterceptorToAidl(DownloadTask.this.getInterceptor());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlDepend getDepend() throws RemoteException {
                return IPCUtils.convertDependToAidl(DownloadTask.this.getDepend());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlMonitorDepend getMonitorDepend() throws RemoteException {
                return IPCUtils.convertMonitorDependToAidl(DownloadTask.this.getMonitorDepend());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadForbiddenAidlHandler getForbiddenHandler() throws RemoteException {
                return IPCUtils.convertForbiddenHandlerToAidl(DownloadTask.this.getForbiddenHandler());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IRetryDelayTimeAidlCalculator getRetryDelayTimeCalculator() throws RemoteException {
                return IPCUtils.convertRetryDelayTimeCalculatorToAidl(DownloadTask.this.getRetryDelayTimeCalculator());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadDiskSpaceAidlHandler getDiskSpaceHandler() throws RemoteException {
                return IPCUtils.convertDiskSpaceHandlerToAidl(DownloadTask.this.getDiskSpaceHandler());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadAidlFileProvider getFileProvider() throws RemoteException {
                return IPCUtils.convertFileProviderToAidl(DownloadTask.this.getFileUriProvider());
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public int getDownloadCompleteHandlerSize() throws RemoteException {
                return DownloadTask.this.getDownloadCompleteHandlers().size();
            }

            @Override // com.ss.android.socialbase.downloader.model.DownloadAidlTask
            public IDownloadCompleteAidlHandler getDownloadCompleteAidlHandlerByIndex(int i) throws RemoteException {
                return IPCUtils.convertDownloadCompleteHandlerToAidl(DownloadTask.this.getDownloadCompleteHandlerByIndex(i));
            }
        };
    }

    public static IDownloadAidlListener convertListenerToAidl(IDownloadListener iDownloadListener, boolean z) {
        IDownloadListener iDownloadListener2 = (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener, IDownloadListener.class, "com.byted.broadcast.lite");
        if (iDownloadListener2 == null) {
            return null;
        }
        return new IDownloadAidlListener.Stub(iDownloadListener2, z) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2
            final /* synthetic */ boolean val$isInMainThread;
            final /* synthetic */ IDownloadListener val$listener;

            {
                this.val$listener = (IDownloadListener) ZeusTransformUtils.wrapperContextForParams(iDownloadListener2, IDownloadListener.class, "com.byted.broadcast.lite");
                this.val$isInMainThread = z;
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public int getOriginHashCode() throws RemoteException {
                return this.val$listener.hashCode();
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onPrepare(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onPrepare(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onPrepare(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onStart(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onStart(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onStart(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onProgress(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onProgress(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onProgress(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onPause(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.4
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onPause(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onPause(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onSuccessed(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.5
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onSuccessed(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onSuccessed(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onFailed(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.6
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onFailed(downloadInfo, baseException);
                        }
                    });
                } else {
                    this.val$listener.onFailed(downloadInfo, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onCanceled(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.7
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onCanceled(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onCanceled(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onFirstStart(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.8
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onFirstStart(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onFirstStart(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onFirstSuccess(final DownloadInfo downloadInfo) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.9
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onFirstSuccess(downloadInfo);
                        }
                    });
                } else {
                    this.val$listener.onFirstSuccess(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onRetry(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.10
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onRetry(downloadInfo, baseException);
                        }
                    });
                } else {
                    this.val$listener.onRetry(downloadInfo, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onRetryDelay(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (this.val$isInMainThread) {
                    IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.11
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.val$listener.onRetryDelay(downloadInfo, baseException);
                        }
                    });
                } else {
                    this.val$listener.onRetryDelay(downloadInfo, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlListener
            public void onWaitingDownloadCompleteHandler(final DownloadInfo downloadInfo) throws RemoteException {
                if (ZeusTransformUtils.instanceOf(this.val$listener, IDownloadExtListener.class)) {
                    if (this.val$isInMainThread) {
                        IPCUtils.mMainThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.2.12
                            @Override // java.lang.Runnable
                            public void run() {
                                ((IDownloadExtListener) ZeusTransformUtils.preCheckCast(AnonymousClass2.this.val$listener, IDownloadExtListener.class, "com.byted.broadcast.lite")).onWaitingDownloadCompleteHandler(downloadInfo);
                            }
                        });
                    } else {
                        ((IDownloadExtListener) ZeusTransformUtils.preCheckCast(this.val$listener, IDownloadExtListener.class, "com.byted.broadcast.lite")).onWaitingDownloadCompleteHandler(downloadInfo);
                    }
                }
            }
        };
    }

    public static IDownloadNotificationEventAidlListener convertDownloadNotificationEventListenerToAidl(IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        IDownloadNotificationEventListener iDownloadNotificationEventListener2 = (IDownloadNotificationEventListener) ZeusTransformUtils.wrapperContextForParams(iDownloadNotificationEventListener, IDownloadNotificationEventListener.class, "com.byted.broadcast.lite");
        if (iDownloadNotificationEventListener2 == null) {
            return null;
        }
        return new IDownloadNotificationEventAidlListener.Stub(iDownloadNotificationEventListener2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.3
            final /* synthetic */ IDownloadNotificationEventListener val$notificationEventListener;

            {
                this.val$notificationEventListener = (IDownloadNotificationEventListener) ZeusTransformUtils.wrapperContextForParams(iDownloadNotificationEventListener2, IDownloadNotificationEventListener.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener
            public void onNotificationEvent(int i, DownloadInfo downloadInfo, String str, String str2) throws RemoteException {
                this.val$notificationEventListener.onNotificationEvent(i, downloadInfo, str, str2);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener
            public boolean interceptAfterNotificationSuccess(boolean z) throws RemoteException {
                return this.val$notificationEventListener.interceptAfterNotificationSuccess(z);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventAidlListener
            public String getNotifyProcessName() throws RemoteException {
                return this.val$notificationEventListener.getNotifyProcessName();
            }
        };
    }

    public static INotificationClickAidlCallback convertNotificationClickCallbackToAidl(INotificationClickCallback iNotificationClickCallback) {
        INotificationClickCallback iNotificationClickCallback2 = (INotificationClickCallback) ZeusTransformUtils.wrapperContextForParams(iNotificationClickCallback, INotificationClickCallback.class, "com.byted.broadcast.lite");
        if (iNotificationClickCallback2 == null) {
            return null;
        }
        return new INotificationClickAidlCallback.Stub(iNotificationClickCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.4
            final /* synthetic */ INotificationClickCallback val$notificationClickCallback;

            {
                this.val$notificationClickCallback = (INotificationClickCallback) ZeusTransformUtils.wrapperContextForParams(iNotificationClickCallback2, INotificationClickCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback
            public boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) throws RemoteException {
                return this.val$notificationClickCallback.onClickWhenUnSuccess(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback
            public boolean onClickWhenSuccess(DownloadInfo downloadInfo) throws RemoteException {
                return this.val$notificationClickCallback.onClickWhenSuccess(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickAidlCallback
            public boolean onClickWhenInstalled(DownloadInfo downloadInfo) throws RemoteException {
                return this.val$notificationClickCallback.onClickWhenInstalled(downloadInfo);
            }
        };
    }

    public static IRetryDelayTimeAidlCalculator convertRetryDelayTimeCalculatorToAidl(IRetryDelayTimeCalculator iRetryDelayTimeCalculator) {
        IRetryDelayTimeCalculator iRetryDelayTimeCalculator2 = (IRetryDelayTimeCalculator) ZeusTransformUtils.wrapperContextForParams(iRetryDelayTimeCalculator, IRetryDelayTimeCalculator.class, "com.byted.broadcast.lite");
        if (iRetryDelayTimeCalculator2 == null) {
            return null;
        }
        return new IRetryDelayTimeAidlCalculator.Stub(iRetryDelayTimeCalculator2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.5
            final /* synthetic */ IRetryDelayTimeCalculator val$retryDelayTimeCalculator;

            {
                this.val$retryDelayTimeCalculator = (IRetryDelayTimeCalculator) ZeusTransformUtils.wrapperContextForParams(iRetryDelayTimeCalculator2, IRetryDelayTimeCalculator.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IRetryDelayTimeAidlCalculator
            public long calculateRetryDelayTime(int i, int i2) throws RemoteException {
                return this.val$retryDelayTimeCalculator.calculateRetryDelayTime(i, i2);
            }
        };
    }

    public static IDownloadForbiddenAidlHandler convertForbiddenHandlerToAidl(IDownloadForbiddenHandler iDownloadForbiddenHandler) {
        IDownloadForbiddenHandler iDownloadForbiddenHandler2 = (IDownloadForbiddenHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenHandler, IDownloadForbiddenHandler.class, "com.byted.broadcast.lite");
        if (iDownloadForbiddenHandler2 == null) {
            return null;
        }
        return new IDownloadForbiddenAidlHandler.Stub(iDownloadForbiddenHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.6
            final /* synthetic */ IDownloadForbiddenHandler val$forbiddenHandler;

            {
                this.val$forbiddenHandler = (IDownloadForbiddenHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenHandler2, IDownloadForbiddenHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlHandler
            public boolean onForbidden(IDownloadForbiddenAidlCallback iDownloadForbiddenAidlCallback) throws RemoteException {
                return this.val$forbiddenHandler.onForbidden(IPCUtils.convertForbiddenCallbackFromAidl((IDownloadForbiddenAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenAidlCallback, IDownloadForbiddenAidlCallback.class, "com.byted.broadcast.lite")));
            }
        };
    }

    public static IDownloadAidlFileProvider convertFileProviderToAidl(IDownloadFileUriProvider iDownloadFileUriProvider) {
        IDownloadFileUriProvider iDownloadFileUriProvider2 = (IDownloadFileUriProvider) ZeusTransformUtils.wrapperContextForParams(iDownloadFileUriProvider, IDownloadFileUriProvider.class, "com.byted.broadcast.lite");
        if (iDownloadFileUriProvider2 == null) {
            return null;
        }
        return new IDownloadAidlFileProvider.Stub(iDownloadFileUriProvider2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.7
            final /* synthetic */ IDownloadFileUriProvider val$fileUriProvider;

            {
                this.val$fileUriProvider = (IDownloadFileUriProvider) ZeusTransformUtils.wrapperContextForParams(iDownloadFileUriProvider2, IDownloadFileUriProvider.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlFileProvider
            public Uri getUriForFile(String str, String str2) throws RemoteException {
                return this.val$fileUriProvider.getUriForFile(str, str2);
            }
        };
    }

    public static IDownloadForbiddenCallback convertForbiddenCallbackFromAidl(IDownloadForbiddenAidlCallback iDownloadForbiddenAidlCallback) {
        IDownloadForbiddenAidlCallback iDownloadForbiddenAidlCallback2 = (IDownloadForbiddenAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenAidlCallback, IDownloadForbiddenAidlCallback.class, "com.byted.broadcast.lite");
        if (iDownloadForbiddenAidlCallback2 == null) {
            return null;
        }
        return new IDownloadForbiddenCallback(iDownloadForbiddenAidlCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.8
            final /* synthetic */ IDownloadForbiddenAidlCallback val$forbiddenAidlCallback;

            {
                this.val$forbiddenAidlCallback = (IDownloadForbiddenAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenAidlCallback2, IDownloadForbiddenAidlCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback
            public void onCallback(List<String> list) {
                try {
                    this.val$forbiddenAidlCallback.onCallback((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenCallback
            public boolean hasCallback() {
                try {
                    return this.val$forbiddenAidlCallback.hasCallback();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IDownloadDiskSpaceAidlHandler convertDiskSpaceHandlerToAidl(IDownloadDiskSpaceHandler iDownloadDiskSpaceHandler) {
        IDownloadDiskSpaceHandler iDownloadDiskSpaceHandler2 = (IDownloadDiskSpaceHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceHandler, IDownloadDiskSpaceHandler.class, "com.byted.broadcast.lite");
        if (iDownloadDiskSpaceHandler2 == null) {
            return null;
        }
        return new IDownloadDiskSpaceAidlHandler.Stub(iDownloadDiskSpaceHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.9
            final /* synthetic */ IDownloadDiskSpaceHandler val$diskSpaceHandler;

            {
                this.val$diskSpaceHandler = (IDownloadDiskSpaceHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceHandler2, IDownloadDiskSpaceHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlHandler
            public boolean cleanUpDisk(long j, long j2, IDownloadDiskSpaceAidlCallback iDownloadDiskSpaceAidlCallback) throws RemoteException {
                return this.val$diskSpaceHandler.cleanUpDisk(j, j2, IPCUtils.convertDiskSpaceCallbackFromAidl((IDownloadDiskSpaceAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceAidlCallback, IDownloadDiskSpaceAidlCallback.class, "com.byted.broadcast.lite")));
            }
        };
    }

    public static IDownloadDiskSpaceCallback convertDiskSpaceCallbackFromAidl(IDownloadDiskSpaceAidlCallback iDownloadDiskSpaceAidlCallback) {
        IDownloadDiskSpaceAidlCallback iDownloadDiskSpaceAidlCallback2 = (IDownloadDiskSpaceAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceAidlCallback, IDownloadDiskSpaceAidlCallback.class, "com.byted.broadcast.lite");
        if (iDownloadDiskSpaceAidlCallback2 == null) {
            return null;
        }
        return new IDownloadDiskSpaceCallback(iDownloadDiskSpaceAidlCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.10
            final /* synthetic */ IDownloadDiskSpaceAidlCallback val$diskSpaceAidlCallback;

            {
                this.val$diskSpaceAidlCallback = (IDownloadDiskSpaceAidlCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceAidlCallback2, IDownloadDiskSpaceAidlCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceCallback
            public void onDiskCleaned() {
                try {
                    this.val$diskSpaceAidlCallback.onDiskCleaned();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        };
    }

    public static IDownloadAidlDepend convertDependToAidl(IDownloadDepend iDownloadDepend) {
        IDownloadDepend iDownloadDepend2 = (IDownloadDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadDepend, IDownloadDepend.class, "com.byted.broadcast.lite");
        if (iDownloadDepend2 == null) {
            return null;
        }
        return new IDownloadAidlDepend.Stub(iDownloadDepend2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.11
            final /* synthetic */ IDownloadDepend val$depend;

            {
                this.val$depend = (IDownloadDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadDepend2, IDownloadDepend.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlDepend
            public void monitorLogSend(DownloadInfo downloadInfo, BaseException baseException, int i) throws RemoteException {
                this.val$depend.monitorLogSend(downloadInfo, baseException, i);
            }
        };
    }

    public static IDownloadAidlMonitorDepend convertMonitorDependToAidl(IDownloadMonitorDepend iDownloadMonitorDepend) {
        IDownloadMonitorDepend iDownloadMonitorDepend2 = (IDownloadMonitorDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadMonitorDepend, IDownloadMonitorDepend.class, "com.byted.broadcast.lite");
        if (iDownloadMonitorDepend2 == null) {
            return null;
        }
        return new IDownloadAidlMonitorDepend.Stub(iDownloadMonitorDepend2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.12
            final /* synthetic */ IDownloadMonitorDepend val$depend;

            {
                this.val$depend = (IDownloadMonitorDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadMonitorDepend2, IDownloadMonitorDepend.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend
            public void monitorLogSend(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    this.val$depend.monitorLogSend(new JSONObject(str));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend
            public String getEventPage() throws RemoteException {
                return this.val$depend.getEventPage();
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlMonitorDepend
            public int[] getAdditionalMonitorStatus() throws RemoteException {
                if (ZeusTransformUtils.instanceOf(this.val$depend, AbsDownloadMonitorDepend.class)) {
                    return ((AbsDownloadMonitorDepend) ZeusTransformUtils.preCheckCast(this.val$depend, AbsDownloadMonitorDepend.class, "com.byted.broadcast.lite")).getAdditionalMonitorStatus();
                }
                return null;
            }
        };
    }

    public static IChunkCntAidlCalculator convertCntCalculatorToAidl(IChunkCntCalculator iChunkCntCalculator) {
        IChunkCntCalculator iChunkCntCalculator2 = (IChunkCntCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkCntCalculator, IChunkCntCalculator.class, "com.byted.broadcast.lite");
        if (iChunkCntCalculator2 == null) {
            return null;
        }
        return new IChunkCntAidlCalculator.Stub(iChunkCntCalculator2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.13
            final /* synthetic */ IChunkCntCalculator val$cntCalculator;

            {
                this.val$cntCalculator = (IChunkCntCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkCntCalculator2, IChunkCntCalculator.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IChunkCntAidlCalculator
            public int calculateChunkCount(long j) throws RemoteException {
                return this.val$cntCalculator.calculateChunkCount(j);
            }
        };
    }

    public static IDownloadAidlInterceptor convertInterceptorToAidl(IDownloadInterceptor iDownloadInterceptor) {
        IDownloadInterceptor iDownloadInterceptor2 = (IDownloadInterceptor) ZeusTransformUtils.wrapperContextForParams(iDownloadInterceptor, IDownloadInterceptor.class, "com.byted.broadcast.lite");
        if (iDownloadInterceptor2 == null) {
            return null;
        }
        return new IDownloadAidlInterceptor.Stub(iDownloadInterceptor2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.14
            final /* synthetic */ IDownloadInterceptor val$interceptor;

            {
                this.val$interceptor = (IDownloadInterceptor) ZeusTransformUtils.wrapperContextForParams(iDownloadInterceptor2, IDownloadInterceptor.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadAidlInterceptor
            public boolean intercept() throws RemoteException {
                return this.val$interceptor.intercepte();
            }
        };
    }

    public static DownloadTask convertDownloadTaskFromAidl(DownloadAidlTask downloadAidlTask) {
        DownloadAidlTask downloadAidlTask2 = (DownloadAidlTask) ZeusTransformUtils.wrapperContextForParams(downloadAidlTask, DownloadAidlTask.class, "com.byted.broadcast.lite");
        if (downloadAidlTask2 == null) {
            return null;
        }
        try {
            DownloadTask downloadTask = new DownloadTask(downloadAidlTask2.getDownloadInfo());
            downloadTask.chunkStategy(convertCntCalculatorFromAidl(downloadAidlTask2.getChunkStrategy())).notificationEventListener(convertDownloadNotificationEventListenerFromAidl(downloadAidlTask2.getDownloadNotificationEventListener())).interceptor(convertInterceptorFromAidl(downloadAidlTask2.getInterceptor())).depend(convertDownloadDependFromAidl(downloadAidlTask2.getDepend())).monitorDepend(convertDownloadMonitorDependFromAidl(downloadAidlTask2.getMonitorDepend())).forbiddenHandler(convertForbiddenHandlerFromAidl(downloadAidlTask2.getForbiddenHandler())).diskSpaceHandler(convertDiskSpaceHandlerFromAidl(downloadAidlTask2.getDiskSpaceHandler())).fileUriProvider(convertFileProviderFromAidl(downloadAidlTask2.getFileProvider())).notificationClickCallback(convertNotificationClickCallbackFromAidl(downloadAidlTask2.getNotificationClickCallback())).retryDelayTimeCalculator(convertRetryDelayTimeCalculatorFromAidl(downloadAidlTask2.getRetryDelayTimeCalculator()));
            IDownloadAidlListener singleDownloadListener = downloadAidlTask2.getSingleDownloadListener(ListenerType.MAIN.ordinal());
            if (singleDownloadListener != null) {
                downloadTask.mainThreadListenerWithHashCode(singleDownloadListener.hashCode(), convertListenerFromAidl(singleDownloadListener));
            }
            IDownloadAidlListener singleDownloadListener2 = downloadAidlTask2.getSingleDownloadListener(ListenerType.SUB.ordinal());
            if (singleDownloadListener2 != null) {
                downloadTask.subThreadListenerWithHashCode(singleDownloadListener2.hashCode(), convertListenerFromAidl(singleDownloadListener2));
            }
            IDownloadAidlListener singleDownloadListener3 = downloadAidlTask2.getSingleDownloadListener(ListenerType.NOTIFICATION.ordinal());
            if (singleDownloadListener3 != null) {
                downloadTask.notificationListenerWithHashCode(singleDownloadListener3.hashCode(), convertListenerFromAidl(singleDownloadListener3));
            }
            setDownloadListeners(downloadTask, downloadAidlTask2, ListenerType.MAIN);
            setDownloadListeners(downloadTask, downloadAidlTask2, ListenerType.SUB);
            setDownloadListeners(downloadTask, downloadAidlTask2, ListenerType.NOTIFICATION);
            setCompletedHandlers(downloadTask, downloadAidlTask2);
            return downloadTask;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static void setDownloadListeners(DownloadTask downloadTask, DownloadAidlTask downloadAidlTask, ListenerType listenerType) throws RemoteException {
        DownloadAidlTask downloadAidlTask2 = (DownloadAidlTask) ZeusTransformUtils.wrapperContextForParams(downloadAidlTask, DownloadAidlTask.class, "com.byted.broadcast.lite");
        SparseArray<IDownloadListener> sparseArray = new SparseArray<>();
        for (int i = 0; i < downloadAidlTask2.getDownloadListenerSize(listenerType.ordinal()); i++) {
            IDownloadAidlListener downloadListenerByIndex = downloadAidlTask2.getDownloadListenerByIndex(listenerType.ordinal(), i);
            if (downloadListenerByIndex != null) {
                sparseArray.put(downloadListenerByIndex.getOriginHashCode(), convertListenerFromAidl(downloadListenerByIndex));
            }
        }
        downloadTask.setDownloadListeners(sparseArray, listenerType);
    }

    private static void setCompletedHandlers(DownloadTask downloadTask, DownloadAidlTask downloadAidlTask) throws RemoteException {
        DownloadAidlTask downloadAidlTask2 = (DownloadAidlTask) ZeusTransformUtils.wrapperContextForParams(downloadAidlTask, DownloadAidlTask.class, "com.byted.broadcast.lite");
        for (int i = 0; i < downloadAidlTask2.getDownloadCompleteHandlerSize(); i++) {
            IDownloadCompleteAidlHandler downloadCompleteAidlHandlerByIndex = downloadAidlTask2.getDownloadCompleteAidlHandlerByIndex(i);
            if (downloadCompleteAidlHandlerByIndex != null) {
                downloadTask.addDownloadCompleteHandler(convertDownloadCompleteHandlerFromAidl(downloadCompleteAidlHandlerByIndex));
            }
        }
    }

    public static IDownloadNotificationEventListener convertDownloadNotificationEventListenerFromAidl(IDownloadNotificationEventAidlListener iDownloadNotificationEventAidlListener) {
        IDownloadNotificationEventAidlListener iDownloadNotificationEventAidlListener2 = (IDownloadNotificationEventAidlListener) ZeusTransformUtils.wrapperContextForParams(iDownloadNotificationEventAidlListener, IDownloadNotificationEventAidlListener.class, "com.byted.broadcast.lite");
        if (iDownloadNotificationEventAidlListener2 == null) {
            return null;
        }
        return new IDownloadNotificationEventListener(iDownloadNotificationEventAidlListener2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.15
            final /* synthetic */ IDownloadNotificationEventAidlListener val$aidlNotificationEventListener;

            {
                this.val$aidlNotificationEventListener = (IDownloadNotificationEventAidlListener) ZeusTransformUtils.wrapperContextForParams(iDownloadNotificationEventAidlListener2, IDownloadNotificationEventAidlListener.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public void onNotificationEvent(int i, DownloadInfo downloadInfo, String str, String str2) {
                try {
                    this.val$aidlNotificationEventListener.onNotificationEvent(i, downloadInfo, str, str2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public boolean interceptAfterNotificationSuccess(boolean z) {
                try {
                    return this.val$aidlNotificationEventListener.interceptAfterNotificationSuccess(z);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener
            public String getNotifyProcessName() {
                try {
                    return this.val$aidlNotificationEventListener.getNotifyProcessName();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static IDownloadCompleteHandler convertDownloadCompleteHandlerFromAidl(IDownloadCompleteAidlHandler iDownloadCompleteAidlHandler) {
        IDownloadCompleteAidlHandler iDownloadCompleteAidlHandler2 = (IDownloadCompleteAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteAidlHandler, IDownloadCompleteAidlHandler.class, "com.byted.broadcast.lite");
        if (iDownloadCompleteAidlHandler2 == null) {
            return null;
        }
        return new IDownloadCompleteHandler(iDownloadCompleteAidlHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.16
            final /* synthetic */ IDownloadCompleteAidlHandler val$aidlHandler;

            {
                this.val$aidlHandler = (IDownloadCompleteAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteAidlHandler2, IDownloadCompleteAidlHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
            public void handle(DownloadInfo downloadInfo) throws BaseException {
                try {
                    this.val$aidlHandler.handle(downloadInfo);
                } catch (RemoteException e2) {
                    throw new BaseException(1008, e2);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
            public boolean needHandle(DownloadInfo downloadInfo) {
                try {
                    return this.val$aidlHandler.needHandle(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IDownloadCompleteAidlHandler convertDownloadCompleteHandlerToAidl(IDownloadCompleteHandler iDownloadCompleteHandler) {
        IDownloadCompleteHandler iDownloadCompleteHandler2 = (IDownloadCompleteHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteHandler, IDownloadCompleteHandler.class, "com.byted.broadcast.lite");
        if (iDownloadCompleteHandler2 == null) {
            return null;
        }
        return new IDownloadCompleteAidlHandler.Stub(iDownloadCompleteHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.17
            final /* synthetic */ IDownloadCompleteHandler val$handler;

            {
                this.val$handler = (IDownloadCompleteHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadCompleteHandler2, IDownloadCompleteHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler
            public void handle(DownloadInfo downloadInfo) throws RemoteException {
                try {
                    this.val$handler.handle(downloadInfo);
                } catch (BaseException e2) {
                    throw new IllegalArgumentException(e2);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteAidlHandler
            public boolean needHandle(DownloadInfo downloadInfo) throws RemoteException {
                return this.val$handler.needHandle(downloadInfo);
            }
        };
    }

    public static INotificationClickCallback convertNotificationClickCallbackFromAidl(INotificationClickAidlCallback iNotificationClickAidlCallback) {
        INotificationClickAidlCallback iNotificationClickAidlCallback2 = (INotificationClickAidlCallback) ZeusTransformUtils.wrapperContextForParams(iNotificationClickAidlCallback, INotificationClickAidlCallback.class, "com.byted.broadcast.lite");
        if (iNotificationClickAidlCallback2 == null) {
            return null;
        }
        return new INotificationClickCallback(iNotificationClickAidlCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.18
            final /* synthetic */ INotificationClickAidlCallback val$notificationClickAidlCallback;

            {
                this.val$notificationClickAidlCallback = (INotificationClickAidlCallback) ZeusTransformUtils.wrapperContextForParams(iNotificationClickAidlCallback2, INotificationClickAidlCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
                try {
                    return this.val$notificationClickAidlCallback.onClickWhenUnSuccess(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
                try {
                    return this.val$notificationClickAidlCallback.onClickWhenSuccess(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
            public boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
                try {
                    return this.val$notificationClickAidlCallback.onClickWhenInstalled(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IChunkCntCalculator convertCntCalculatorFromAidl(IChunkCntAidlCalculator iChunkCntAidlCalculator) {
        IChunkCntAidlCalculator iChunkCntAidlCalculator2 = (IChunkCntAidlCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkCntAidlCalculator, IChunkCntAidlCalculator.class, "com.byted.broadcast.lite");
        if (iChunkCntAidlCalculator2 == null) {
            return null;
        }
        return new IChunkCntCalculator(iChunkCntAidlCalculator2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.19
            final /* synthetic */ IChunkCntAidlCalculator val$aidlCntCalculator;

            {
                this.val$aidlCntCalculator = (IChunkCntAidlCalculator) ZeusTransformUtils.wrapperContextForParams(iChunkCntAidlCalculator2, IChunkCntAidlCalculator.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.downloader.IChunkCntCalculator
            public int calculateChunkCount(long j) {
                try {
                    return this.val$aidlCntCalculator.calculateChunkCount(j);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return 0;
                }
            }
        };
    }

    public static IDownloadDepend convertDownloadDependFromAidl(IDownloadAidlDepend iDownloadAidlDepend) {
        IDownloadAidlDepend iDownloadAidlDepend2 = (IDownloadAidlDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlDepend, IDownloadAidlDepend.class, "com.byted.broadcast.lite");
        if (iDownloadAidlDepend2 == null) {
            return null;
        }
        return new IDownloadDepend(iDownloadAidlDepend2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.20
            final /* synthetic */ IDownloadAidlDepend val$aidlDepend;

            {
                this.val$aidlDepend = (IDownloadAidlDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlDepend2, IDownloadAidlDepend.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDepend
            public void monitorLogSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
                if (downloadInfo == null) {
                    return;
                }
                try {
                    this.val$aidlDepend.monitorLogSend(downloadInfo, baseException, i);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        };
    }

    public static IDownloadMonitorDepend convertDownloadMonitorDependFromAidl(IDownloadAidlMonitorDepend iDownloadAidlMonitorDepend) {
        IDownloadAidlMonitorDepend iDownloadAidlMonitorDepend2 = (IDownloadAidlMonitorDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlMonitorDepend, IDownloadAidlMonitorDepend.class, "com.byted.broadcast.lite");
        if (iDownloadAidlMonitorDepend2 == null) {
            return null;
        }
        return new AbsDownloadMonitorDepend(iDownloadAidlMonitorDepend2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.21
            final /* synthetic */ IDownloadAidlMonitorDepend val$aidlMonitorDepend;

            {
                this.val$aidlMonitorDepend = (IDownloadAidlMonitorDepend) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlMonitorDepend2, IDownloadAidlMonitorDepend.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend
            public void monitorLogSend(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    this.val$aidlMonitorDepend.monitorLogSend(jSONObject.toString());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend
            public String getEventPage() {
                try {
                    return this.val$aidlMonitorDepend.getEventPage();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return "";
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadMonitorDepend
            public int[] getAdditionalMonitorStatus() {
                try {
                    return this.val$aidlMonitorDepend.getAdditionalMonitorStatus();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static IDownloadForbiddenHandler convertForbiddenHandlerFromAidl(IDownloadForbiddenAidlHandler iDownloadForbiddenAidlHandler) {
        IDownloadForbiddenAidlHandler iDownloadForbiddenAidlHandler2 = (IDownloadForbiddenAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenAidlHandler, IDownloadForbiddenAidlHandler.class, "com.byted.broadcast.lite");
        if (iDownloadForbiddenAidlHandler2 == null) {
            return null;
        }
        return new IDownloadForbiddenHandler(iDownloadForbiddenAidlHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.22
            final /* synthetic */ IDownloadForbiddenAidlHandler val$forbiddenAidlHandler;

            {
                this.val$forbiddenAidlHandler = (IDownloadForbiddenAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenAidlHandler2, IDownloadForbiddenAidlHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenHandler
            public boolean onForbidden(IDownloadForbiddenCallback iDownloadForbiddenCallback) {
                try {
                    return this.val$forbiddenAidlHandler.onForbidden(IPCUtils.convertForbiddenCallbackToAidl((IDownloadForbiddenCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenCallback, IDownloadForbiddenCallback.class, "com.byted.broadcast.lite")));
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IDownloadForbiddenAidlCallback convertForbiddenCallbackToAidl(IDownloadForbiddenCallback iDownloadForbiddenCallback) {
        IDownloadForbiddenCallback iDownloadForbiddenCallback2 = (IDownloadForbiddenCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenCallback, IDownloadForbiddenCallback.class, "com.byted.broadcast.lite");
        if (iDownloadForbiddenCallback2 == null) {
            return null;
        }
        return new IDownloadForbiddenAidlCallback.Stub(iDownloadForbiddenCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.23
            final /* synthetic */ IDownloadForbiddenCallback val$forbiddenCallback;

            {
                this.val$forbiddenCallback = (IDownloadForbiddenCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadForbiddenCallback2, IDownloadForbiddenCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback
            public void onCallback(List<String> list) {
                this.val$forbiddenCallback.onCallback((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadForbiddenAidlCallback
            public boolean hasCallback() {
                return this.val$forbiddenCallback.hasCallback();
            }
        };
    }

    public static ProcessAidlCallback convertProcessCallbackToAidl(ProcessCallback processCallback) {
        ProcessCallback processCallback2 = (ProcessCallback) ZeusTransformUtils.wrapperContextForParams(processCallback, ProcessCallback.class, "com.byted.broadcast.lite");
        if (processCallback2 == null) {
            return null;
        }
        return new ProcessAidlCallback.Stub(processCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.24
            final /* synthetic */ ProcessCallback val$callback;

            {
                this.val$callback = (ProcessCallback) ZeusTransformUtils.wrapperContextForParams(processCallback2, ProcessCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.ProcessAidlCallback
            public void callback(int i, int i2) {
                this.val$callback.callback(i, i2);
            }
        };
    }

    public static ProcessCallback convertProcessAidlCallbackFromAidl(ProcessAidlCallback processAidlCallback) {
        ProcessAidlCallback processAidlCallback2 = (ProcessAidlCallback) ZeusTransformUtils.wrapperContextForParams(processAidlCallback, ProcessAidlCallback.class, "com.byted.broadcast.lite");
        if (processAidlCallback2 == null) {
            return null;
        }
        return new ProcessCallback(processAidlCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.25
            final /* synthetic */ ProcessAidlCallback val$aidlCallback;

            {
                this.val$aidlCallback = (ProcessAidlCallback) ZeusTransformUtils.wrapperContextForParams(processAidlCallback2, ProcessAidlCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.ProcessCallback
            public void callback(int i, int i2) {
                try {
                    this.val$aidlCallback.callback(i, i2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        };
    }

    public static IDownloadDiskSpaceHandler convertDiskSpaceHandlerFromAidl(IDownloadDiskSpaceAidlHandler iDownloadDiskSpaceAidlHandler) {
        IDownloadDiskSpaceAidlHandler iDownloadDiskSpaceAidlHandler2 = (IDownloadDiskSpaceAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceAidlHandler, IDownloadDiskSpaceAidlHandler.class, "com.byted.broadcast.lite");
        if (iDownloadDiskSpaceAidlHandler2 == null) {
            return null;
        }
        return new IDownloadDiskSpaceHandler(iDownloadDiskSpaceAidlHandler2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.26
            final /* synthetic */ IDownloadDiskSpaceAidlHandler val$diskSpaceAidlHandler;

            {
                this.val$diskSpaceAidlHandler = (IDownloadDiskSpaceAidlHandler) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceAidlHandler2, IDownloadDiskSpaceAidlHandler.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler
            public boolean cleanUpDisk(long j, long j2, IDownloadDiskSpaceCallback iDownloadDiskSpaceCallback) {
                try {
                    return this.val$diskSpaceAidlHandler.cleanUpDisk(j, j2, IPCUtils.convertDiskSpaceCallbackToAidl((IDownloadDiskSpaceCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceCallback, IDownloadDiskSpaceCallback.class, "com.byted.broadcast.lite")));
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IDownloadDiskSpaceAidlCallback convertDiskSpaceCallbackToAidl(IDownloadDiskSpaceCallback iDownloadDiskSpaceCallback) {
        IDownloadDiskSpaceCallback iDownloadDiskSpaceCallback2 = (IDownloadDiskSpaceCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceCallback, IDownloadDiskSpaceCallback.class, "com.byted.broadcast.lite");
        if (iDownloadDiskSpaceCallback2 == null) {
            return null;
        }
        return new IDownloadDiskSpaceAidlCallback.Stub(iDownloadDiskSpaceCallback2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.27
            final /* synthetic */ IDownloadDiskSpaceCallback val$diskSpaceCallback;

            {
                this.val$diskSpaceCallback = (IDownloadDiskSpaceCallback) ZeusTransformUtils.wrapperContextForParams(iDownloadDiskSpaceCallback2, IDownloadDiskSpaceCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceAidlCallback
            public void onDiskCleaned() throws RemoteException {
                this.val$diskSpaceCallback.onDiskCleaned();
            }
        };
    }

    public static IRetryDelayTimeCalculator convertRetryDelayTimeCalculatorFromAidl(IRetryDelayTimeAidlCalculator iRetryDelayTimeAidlCalculator) {
        IRetryDelayTimeAidlCalculator iRetryDelayTimeAidlCalculator2 = (IRetryDelayTimeAidlCalculator) ZeusTransformUtils.wrapperContextForParams(iRetryDelayTimeAidlCalculator, IRetryDelayTimeAidlCalculator.class, "com.byted.broadcast.lite");
        if (iRetryDelayTimeAidlCalculator2 == null) {
            return null;
        }
        return new IRetryDelayTimeCalculator(iRetryDelayTimeAidlCalculator2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.28
            final /* synthetic */ IRetryDelayTimeAidlCalculator val$retryDelayTimeAidlCalculator;

            {
                this.val$retryDelayTimeAidlCalculator = (IRetryDelayTimeAidlCalculator) ZeusTransformUtils.wrapperContextForParams(iRetryDelayTimeAidlCalculator2, IRetryDelayTimeAidlCalculator.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.downloader.IRetryDelayTimeCalculator
            public long calculateRetryDelayTime(int i, int i2) {
                try {
                    return this.val$retryDelayTimeAidlCalculator.calculateRetryDelayTime(i, i2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return 0L;
                }
            }
        };
    }

    public static IDownloadInterceptor convertInterceptorFromAidl(IDownloadAidlInterceptor iDownloadAidlInterceptor) {
        IDownloadAidlInterceptor iDownloadAidlInterceptor2 = (IDownloadAidlInterceptor) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlInterceptor, IDownloadAidlInterceptor.class, "com.byted.broadcast.lite");
        if (iDownloadAidlInterceptor2 == null) {
            return null;
        }
        return new IDownloadInterceptor(iDownloadAidlInterceptor2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.29
            final /* synthetic */ IDownloadAidlInterceptor val$aidlInterceptor;

            {
                this.val$aidlInterceptor = (IDownloadAidlInterceptor) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlInterceptor2, IDownloadAidlInterceptor.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadInterceptor
            public boolean intercepte() {
                try {
                    return this.val$aidlInterceptor.intercept();
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static IDownloadFileUriProvider convertFileProviderFromAidl(IDownloadAidlFileProvider iDownloadAidlFileProvider) {
        IDownloadAidlFileProvider iDownloadAidlFileProvider2 = (IDownloadAidlFileProvider) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlFileProvider, IDownloadAidlFileProvider.class, "com.byted.broadcast.lite");
        if (iDownloadAidlFileProvider2 == null) {
            return null;
        }
        return new IDownloadFileUriProvider(iDownloadAidlFileProvider2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.30
            final /* synthetic */ IDownloadAidlFileProvider val$aidlFileProvider;

            {
                this.val$aidlFileProvider = (IDownloadAidlFileProvider) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlFileProvider2, IDownloadAidlFileProvider.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadFileUriProvider
            public Uri getUriForFile(String str, String str2) {
                try {
                    return this.val$aidlFileProvider.getUriForFile(str, str2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static IDownloadListener convertListenerFromAidl(IDownloadAidlListener iDownloadAidlListener) {
        IDownloadAidlListener iDownloadAidlListener2 = (IDownloadAidlListener) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlListener, IDownloadAidlListener.class, "com.byted.broadcast.lite");
        if (iDownloadAidlListener2 == null) {
            return null;
        }
        return new IDownloadExtListener(iDownloadAidlListener2) { // from class: com.ss.android.socialbase.downloader.utils.IPCUtils.31
            final /* synthetic */ IDownloadAidlListener val$listener;

            {
                this.val$listener = (IDownloadAidlListener) ZeusTransformUtils.wrapperContextForParams(iDownloadAidlListener2, IDownloadAidlListener.class, "com.byted.broadcast.lite");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadExtListener
            public void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onWaitingDownloadCompleteHandler(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onPrepare(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onPrepare(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onStart(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onStart(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onProgress(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onProgress(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onPause(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onPause(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onSuccessed(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onSuccessed(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    this.val$listener.onFailed(downloadInfo, baseException);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onCanceled(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onCanceled(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onFirstStart(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onFirstStart(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onFirstSuccess(DownloadInfo downloadInfo) {
                try {
                    this.val$listener.onFirstSuccess(downloadInfo);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    this.val$listener.onRetry(downloadInfo, baseException);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    this.val$listener.onRetryDelay(downloadInfo, baseException);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        };
    }
}
