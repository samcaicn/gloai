package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import androidx.media.MediaBrowserServiceCompatApi21;
import androidx.media.MediaBrowserServiceCompatApi23;
import androidx.media.MediaBrowserServiceCompatApi26;
import androidx.media.MediaSessionManager;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class MediaBrowserServiceCompat extends PluginService {
    private static final float EPSILON = 1.0E-5f;
    public static final String KEY_MEDIA_ITEM = "media_item";
    public static final String KEY_SEARCH_RESULTS = "search_results";
    public static final int RESULT_ERROR = -1;
    static final int RESULT_FLAG_ON_LOAD_ITEM_NOT_IMPLEMENTED = 2;
    static final int RESULT_FLAG_ON_SEARCH_NOT_IMPLEMENTED = 4;
    static final int RESULT_FLAG_OPTION_NOT_HANDLED = 1;
    public static final int RESULT_OK = 0;
    public static final int RESULT_PROGRESS_UPDATE = 1;
    public static final String SERVICE_INTERFACE = "android.media.browse.MediaBrowserService";
    ConnectionRecord mCurConnection;
    private MediaBrowserServiceImpl mImpl;
    MediaSessionCompat.Token mSession;
    static final String TAG = "MBServiceCompat";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);
    final ArrayMap<IBinder, ConnectionRecord> mConnections = new ArrayMap<>();
    final ServiceHandler mHandler = new ServiceHandler(this);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    interface MediaBrowserServiceImpl {
        Bundle getBrowserRootHints();

        MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo();

        void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo remoteUserInfo, String str, Bundle bundle);

        void notifyChildrenChanged(String str, Bundle bundle);

        IBinder onBind(Intent intent);

        void onCreate();

        void setSessionToken(MediaSessionCompat.Token token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ServiceCallbacks {
        IBinder asBinder();

        void onConnect(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        void onConnectFailed() throws RemoteException;

        void onLoadChildren(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract BrowserRoot onGetRoot(String str, int i, Bundle bundle);

    public abstract void onLoadChildren(String str, Result<List<MediaBrowserCompat.MediaItem>> result);

    public void onSubscribe(String str, Bundle bundle) {
    }

    public void onUnsubscribe(String str) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class MediaBrowserServiceImplBase implements MediaBrowserServiceImpl {
        private Messenger mMessenger;
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        MediaBrowserServiceImplBase(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(mediaBrowserServiceCompat, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.mMessenger = new Messenger(this.this$0.mHandler);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public IBinder onBind(Intent intent) {
            if (MediaBrowserServiceCompat.SERVICE_INTERFACE.equals(intent.getAction())) {
                return this.mMessenger.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void setSessionToken(final MediaSessionCompat.Token token) {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<ConnectionRecord> it = MediaBrowserServiceImplBase.this.this$0.mConnections.values().iterator();
                    while (it.hasNext()) {
                        ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(it.next(), ConnectionRecord.class, "com.byted.broadcast.lite");
                        try {
                            connectionRecord.callbacks.onConnect(connectionRecord.root.getRootId(), token, connectionRecord.root.getExtras());
                        } catch (RemoteException unused) {
                            Log.w(MediaBrowserServiceCompat.TAG, "Connection for " + connectionRecord.pkg + " is no longer valid.");
                            it.remove();
                        }
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void notifyChildrenChanged(final String str, final Bundle bundle) {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<IBinder> it = MediaBrowserServiceImplBase.this.this$0.mConnections.keySet().iterator();
                    while (it.hasNext()) {
                        MediaBrowserServiceImplBase.this.notifyChildrenChangedOnHandler((ConnectionRecord) ZeusTransformUtils.preCheckCast(MediaBrowserServiceImplBase.this.this$0.mConnections.get((IBinder) ZeusTransformUtils.preCheckCast(it.next(), IBinder.class, "com.byted.broadcast.lite")), ConnectionRecord.class, "com.byted.broadcast.lite"), str, bundle);
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void notifyChildrenChanged(final MediaSessionManager.RemoteUserInfo remoteUserInfo, final String str, final Bundle bundle) {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.3
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceImplBase.this.this$0.mConnections.size(); i++) {
                        ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(MediaBrowserServiceImplBase.this.this$0.mConnections.valueAt(i), ConnectionRecord.class, "com.byted.broadcast.lite");
                        if (connectionRecord.browserInfo.equals(remoteUserInfo)) {
                            MediaBrowserServiceImplBase.this.notifyChildrenChangedOnHandler(connectionRecord, str, bundle);
                            return;
                        }
                    }
                }
            });
        }

        void notifyChildrenChangedOnHandler(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List list = (List) ZeusTransformUtils.preCheckCast(connectionRecord.subscriptions.get(str), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                    if (MediaBrowserCompatUtils.hasDuplicatedItems(bundle, (Bundle) ZeusTransformUtils.preCheckCast(pair.second, Bundle.class, "com.byted.broadcast.lite"))) {
                        this.this$0.performLoadChildren(str, connectionRecord, (Bundle) ZeusTransformUtils.preCheckCast(pair.second, Bundle.class, "com.byted.broadcast.lite"), bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public Bundle getBrowserRootHints() {
            if (this.this$0.mCurConnection == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (this.this$0.mCurConnection.rootHints == null) {
                return null;
            }
            return new Bundle(this.this$0.mCurConnection.rootHints);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
            if (this.this$0.mCurConnection == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            return this.this$0.mCurConnection.browserInfo;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class MediaBrowserServiceImplApi21 implements MediaBrowserServiceImpl, MediaBrowserServiceCompatApi21.ServiceCompatProxy {
        Messenger mMessenger;
        final List<Bundle> mRootExtrasList = new ArrayList();
        Object mServiceObj;
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        MediaBrowserServiceImplApi21(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(mediaBrowserServiceCompat, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            Object createService = MediaBrowserServiceCompatApi21.createService(this.this$0, this);
            this.mServiceObj = createService;
            MediaBrowserServiceCompatApi21.onCreate(createService);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public IBinder onBind(Intent intent) {
            return MediaBrowserServiceCompatApi21.onBind(this.mServiceObj, intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void setSessionToken(final MediaSessionCompat.Token token) {
            this.this$0.mHandler.postOrRun(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!MediaBrowserServiceImplApi21.this.mRootExtrasList.isEmpty()) {
                        IMediaSession extraBinder = token.getExtraBinder();
                        if (extraBinder != null) {
                            Iterator<Bundle> it = MediaBrowserServiceImplApi21.this.mRootExtrasList.iterator();
                            while (it.hasNext()) {
                                BundleCompat.putBinder((Bundle) ZeusTransformUtils.preCheckCast(it.next(), Bundle.class, "com.byted.broadcast.lite"), MediaBrowserProtocol.EXTRA_SESSION_BINDER, extraBinder.asBinder());
                            }
                        }
                        MediaBrowserServiceImplApi21.this.mRootExtrasList.clear();
                    }
                    MediaBrowserServiceCompatApi21.setSessionToken(MediaBrowserServiceImplApi21.this.mServiceObj, token.getToken());
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void notifyChildrenChanged(String str, Bundle bundle) {
            notifyChildrenChangedForFramework(str, bundle);
            notifyChildrenChangedForCompat(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo remoteUserInfo, String str, Bundle bundle) {
            notifyChildrenChangedForCompat(remoteUserInfo, str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.ServiceCompatProxy
        public MediaBrowserServiceCompatApi21.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
            Bundle bundle2;
            if (bundle == null || bundle.getInt(MediaBrowserProtocol.EXTRA_CLIENT_VERSION, 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove(MediaBrowserProtocol.EXTRA_CLIENT_VERSION);
                this.mMessenger = new Messenger(this.this$0.mHandler);
                bundle2 = new Bundle();
                bundle2.putInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 2);
                BundleCompat.putBinder(bundle2, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER, this.mMessenger.getBinder());
                if (this.this$0.mSession != null) {
                    IMediaSession extraBinder = this.this$0.mSession.getExtraBinder();
                    BundleCompat.putBinder(bundle2, MediaBrowserProtocol.EXTRA_SESSION_BINDER, extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.mRootExtrasList.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = this.this$0;
            mediaBrowserServiceCompat.mCurConnection = new ConnectionRecord(mediaBrowserServiceCompat, str, -1, i, bundle, null);
            BrowserRoot onGetRoot = this.this$0.onGetRoot(str, i, bundle);
            this.this$0.mCurConnection = null;
            if (onGetRoot == null) {
                return null;
            }
            if (bundle2 == null) {
                bundle2 = onGetRoot.getExtras();
            } else if (onGetRoot.getExtras() != null) {
                bundle2.putAll(onGetRoot.getExtras());
            }
            return new MediaBrowserServiceCompatApi21.BrowserRoot(onGetRoot.getRootId(), bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.ServiceCompatProxy
        public void onLoadChildren(String str, final MediaBrowserServiceCompatApi21.ResultWrapper<List<Parcel>> resultWrapper) {
            this.this$0.onLoadChildren(str, new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* synthetic */ void onResultSent(List<MediaBrowserCompat.MediaItem> list) {
                    onResultSent2((List<MediaBrowserCompat.MediaItem>) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
                void onResultSent2(List<MediaBrowserCompat.MediaItem> list) {
                    ArrayList arrayList;
                    List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            MediaBrowserCompat.MediaItem mediaItem = (MediaBrowserCompat.MediaItem) ZeusTransformUtils.preCheckCast(it.next(), MediaBrowserCompat.MediaItem.class, "com.byted.broadcast.lite");
                            Parcel obtain = Parcel.obtain();
                            mediaItem.writeToParcel(obtain, 0);
                            arrayList.add(obtain);
                        }
                    } else {
                        arrayList = null;
                    }
                    resultWrapper.sendResult(arrayList);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.Result
                public void detach() {
                    resultWrapper.detach();
                }
            });
        }

        void notifyChildrenChangedForFramework(String str, Bundle bundle) {
            MediaBrowserServiceCompatApi21.notifyChildrenChanged(this.mServiceObj, str);
        }

        void notifyChildrenChangedForCompat(final String str, final Bundle bundle) {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<IBinder> it = MediaBrowserServiceImplApi21.this.this$0.mConnections.keySet().iterator();
                    while (it.hasNext()) {
                        MediaBrowserServiceImplApi21.this.notifyChildrenChangedForCompatOnHandler((ConnectionRecord) ZeusTransformUtils.preCheckCast(MediaBrowserServiceImplApi21.this.this$0.mConnections.get((IBinder) ZeusTransformUtils.preCheckCast(it.next(), IBinder.class, "com.byted.broadcast.lite")), ConnectionRecord.class, "com.byted.broadcast.lite"), str, bundle);
                    }
                }
            });
        }

        void notifyChildrenChangedForCompat(final MediaSessionManager.RemoteUserInfo remoteUserInfo, final String str, final Bundle bundle) {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.4
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceImplApi21.this.this$0.mConnections.size(); i++) {
                        ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(MediaBrowserServiceImplApi21.this.this$0.mConnections.valueAt(i), ConnectionRecord.class, "com.byted.broadcast.lite");
                        if (connectionRecord.browserInfo.equals(remoteUserInfo)) {
                            MediaBrowserServiceImplApi21.this.notifyChildrenChangedForCompatOnHandler(connectionRecord, str, bundle);
                        }
                    }
                }
            });
        }

        void notifyChildrenChangedForCompatOnHandler(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List list = (List) ZeusTransformUtils.preCheckCast(connectionRecord.subscriptions.get(str), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                    if (MediaBrowserCompatUtils.hasDuplicatedItems(bundle, (Bundle) ZeusTransformUtils.preCheckCast(pair.second, Bundle.class, "com.byted.broadcast.lite"))) {
                        this.this$0.performLoadChildren(str, connectionRecord, (Bundle) ZeusTransformUtils.preCheckCast(pair.second, Bundle.class, "com.byted.broadcast.lite"), bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public Bundle getBrowserRootHints() {
            if (this.mMessenger == null) {
                return null;
            }
            if (this.this$0.mCurConnection == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (this.this$0.mCurConnection.rootHints == null) {
                return null;
            }
            return new Bundle(this.this$0.mCurConnection.rootHints);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
            if (this.this$0.mCurConnection == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            return this.this$0.mCurConnection.browserInfo;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class MediaBrowserServiceImplApi23 extends MediaBrowserServiceImplApi21 implements MediaBrowserServiceCompatApi23.ServiceCompatProxy {
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        MediaBrowserServiceImplApi23(androidx.media.MediaBrowserServiceCompat r3) {
            /*
                r2 = this;
                java.lang.Class<androidx.media.MediaBrowserServiceCompat> r0 = androidx.media.MediaBrowserServiceCompat.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                androidx.media.MediaBrowserServiceCompat r3 = (androidx.media.MediaBrowserServiceCompat) r3
                r2.this$0 = r3
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.<init>(androidx.media.MediaBrowserServiceCompat):void");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.mServiceObj = MediaBrowserServiceCompatApi23.createService(this.this$0, this);
            MediaBrowserServiceCompatApi21.onCreate(this.mServiceObj);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy
        public void onLoadItem(String str, final MediaBrowserServiceCompatApi21.ResultWrapper<Parcel> resultWrapper) {
            this.this$0.onLoadItem(str, new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* synthetic */ void onResultSent(MediaBrowserCompat.MediaItem mediaItem) {
                    onResultSent2((MediaBrowserCompat.MediaItem) ZeusTransformUtils.preCheckCast(mediaItem, MediaBrowserCompat.MediaItem.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
                void onResultSent2(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        resultWrapper.sendResult(null);
                        return;
                    }
                    Parcel obtain = Parcel.obtain();
                    mediaItem.writeToParcel(obtain, 0);
                    resultWrapper.sendResult(obtain);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.Result
                public void detach() {
                    resultWrapper.detach();
                }
            });
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class MediaBrowserServiceImplApi26 extends MediaBrowserServiceImplApi23 implements MediaBrowserServiceCompatApi26.ServiceCompatProxy {
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        MediaBrowserServiceImplApi26(androidx.media.MediaBrowserServiceCompat r3) {
            /*
                r2 = this;
                java.lang.Class<androidx.media.MediaBrowserServiceCompat> r0 = androidx.media.MediaBrowserServiceCompat.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                androidx.media.MediaBrowserServiceCompat r3 = (androidx.media.MediaBrowserServiceCompat) r3
                r2.this$0 = r3
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.<init>(androidx.media.MediaBrowserServiceCompat):void");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.mServiceObj = MediaBrowserServiceCompatApi26.createService(this.this$0, this);
            MediaBrowserServiceCompatApi21.onCreate(this.mServiceObj);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi26.ServiceCompatProxy
        public void onLoadChildren(String str, final MediaBrowserServiceCompatApi26.ResultWrapper resultWrapper, Bundle bundle) {
            this.this$0.onLoadChildren(str, new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* synthetic */ void onResultSent(List<MediaBrowserCompat.MediaItem> list) {
                    onResultSent2((List<MediaBrowserCompat.MediaItem>) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
                void onResultSent2(List<MediaBrowserCompat.MediaItem> list) {
                    ArrayList arrayList;
                    List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            MediaBrowserCompat.MediaItem mediaItem = (MediaBrowserCompat.MediaItem) ZeusTransformUtils.preCheckCast(it.next(), MediaBrowserCompat.MediaItem.class, "com.byted.broadcast.lite");
                            Parcel obtain = Parcel.obtain();
                            mediaItem.writeToParcel(obtain, 0);
                            arrayList.add(obtain);
                        }
                    } else {
                        arrayList = null;
                    }
                    resultWrapper.sendResult(arrayList, getFlags());
                }

                @Override // androidx.media.MediaBrowserServiceCompat.Result
                public void detach() {
                    resultWrapper.detach();
                }
            }, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public Bundle getBrowserRootHints() {
            if (this.this$0.mCurConnection != null) {
                if (this.this$0.mCurConnection.rootHints == null) {
                    return null;
                }
                return new Bundle(this.this$0.mCurConnection.rootHints);
            }
            return MediaBrowserServiceCompatApi26.getBrowserRootHints(this.mServiceObj);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21
        void notifyChildrenChangedForFramework(String str, Bundle bundle) {
            if (bundle != null) {
                MediaBrowserServiceCompatApi26.notifyChildrenChanged(this.mServiceObj, str, bundle);
            } else {
                super.notifyChildrenChangedForFramework(str, bundle);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class MediaBrowserServiceImplApi28 extends MediaBrowserServiceImplApi26 {
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        MediaBrowserServiceImplApi28(androidx.media.MediaBrowserServiceCompat r3) {
            /*
                r2 = this;
                java.lang.Class<androidx.media.MediaBrowserServiceCompat> r0 = androidx.media.MediaBrowserServiceCompat.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                androidx.media.MediaBrowserServiceCompat r3 = (androidx.media.MediaBrowserServiceCompat) r3
                r2.this$0 = r3
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi28.<init>(androidx.media.MediaBrowserServiceCompat):void");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
            if (this.this$0.mCurConnection != null) {
                return this.this$0.mCurConnection.browserInfo;
            }
            return new MediaSessionManager.RemoteUserInfo(((MediaBrowserService) ZeusTransformUtils.preCheckCast(this.mServiceObj, MediaBrowserService.class, "com.byted.broadcast.lite")).getCurrentBrowserInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class ServiceHandler extends Handler {
        private final ServiceBinderImpl mServiceBinderImpl;
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        ServiceHandler(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(mediaBrowserServiceCompat, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            this.this$0 = mediaBrowserServiceCompat2;
            this.mServiceBinderImpl = new ServiceBinderImpl(mediaBrowserServiceCompat2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.mServiceBinderImpl.connect(data.getString(MediaBrowserProtocol.DATA_PACKAGE_NAME), data.getInt(MediaBrowserProtocol.DATA_CALLING_PID), data.getInt(MediaBrowserProtocol.DATA_CALLING_UID), bundle, new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 2:
                    this.mServiceBinderImpl.disconnect(new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle(MediaBrowserProtocol.DATA_OPTIONS);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.mServiceBinderImpl.addSubscription(data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), BundleCompat.getBinder(data, MediaBrowserProtocol.DATA_CALLBACK_TOKEN), bundle2, new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 4:
                    this.mServiceBinderImpl.removeSubscription(data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), BundleCompat.getBinder(data, MediaBrowserProtocol.DATA_CALLBACK_TOKEN), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 5:
                    this.mServiceBinderImpl.getMediaItem(data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), (ResultReceiver) ZeusTransformUtils.preCheckCast(data.getParcelable(MediaBrowserProtocol.DATA_RESULT_RECEIVER), ResultReceiver.class, "com.byted.broadcast.lite"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.mServiceBinderImpl.registerCallbacks(new ServiceCallbacksCompat(message.replyTo), data.getString(MediaBrowserProtocol.DATA_PACKAGE_NAME), data.getInt(MediaBrowserProtocol.DATA_CALLING_PID), data.getInt(MediaBrowserProtocol.DATA_CALLING_UID), bundle3);
                    return;
                case 7:
                    this.mServiceBinderImpl.unregisterCallbacks(new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle(MediaBrowserProtocol.DATA_SEARCH_EXTRAS);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.mServiceBinderImpl.search(data.getString(MediaBrowserProtocol.DATA_SEARCH_QUERY), bundle4, (ResultReceiver) ZeusTransformUtils.preCheckCast(data.getParcelable(MediaBrowserProtocol.DATA_RESULT_RECEIVER), ResultReceiver.class, "com.byted.broadcast.lite"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle(MediaBrowserProtocol.DATA_CUSTOM_ACTION_EXTRAS);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.mServiceBinderImpl.sendCustomAction(data.getString(MediaBrowserProtocol.DATA_CUSTOM_ACTION), bundle5, (ResultReceiver) ZeusTransformUtils.preCheckCast(data.getParcelable(MediaBrowserProtocol.DATA_RESULT_RECEIVER), ResultReceiver.class, "com.byted.broadcast.lite"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                default:
                    Log.w(MediaBrowserServiceCompat.TAG, "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(MediaBrowserProtocol.DATA_CALLING_UID, Binder.getCallingUid());
            data.putInt(MediaBrowserProtocol.DATA_CALLING_PID, Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }

        public void postOrRun(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable2.run();
            } else {
                post(runnable2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class ConnectionRecord implements IBinder.DeathRecipient {
        public final MediaSessionManager.RemoteUserInfo browserInfo;
        public final ServiceCallbacks callbacks;
        public final int pid;
        public final String pkg;
        public BrowserRoot root;
        public final Bundle rootHints;
        public final HashMap<String, List<Pair<IBinder, Bundle>>> subscriptions;
        final /* synthetic */ MediaBrowserServiceCompat this$0;
        public final int uid;

        ConnectionRecord(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i, int i2, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(mediaBrowserServiceCompat, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite");
            this.this$0 = mediaBrowserServiceCompat2;
            this.subscriptions = new HashMap<>();
            this.pkg = str;
            this.pid = i;
            this.uid = i2;
            this.browserInfo = new MediaSessionManager.RemoteUserInfo(str, i, i2);
            this.rootHints = bundle;
            this.callbacks = serviceCallbacks2;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.this$0.mHandler.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord.this.this$0.mConnections.remove(ConnectionRecord.this.callbacks.asBinder());
                }
            });
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Result<T> {
        private final Object mDebug;
        private boolean mDetachCalled;
        private int mFlags;
        private boolean mSendErrorCalled;
        private boolean mSendProgressUpdateCalled;
        private boolean mSendResultCalled;

        void onResultSent(T t) {
        }

        Result(Object obj) {
            this.mDebug = obj;
        }

        public void sendResult(T t) {
            if (this.mSendResultCalled || this.mSendErrorCalled) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.mDebug);
            }
            this.mSendResultCalled = true;
            onResultSent(t);
        }

        public void sendProgressUpdate(Bundle bundle) {
            if (this.mSendResultCalled || this.mSendErrorCalled) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.mDebug);
            }
            checkExtraFields(bundle);
            this.mSendProgressUpdateCalled = true;
            onProgressUpdateSent(bundle);
        }

        public void sendError(Bundle bundle) {
            if (this.mSendResultCalled || this.mSendErrorCalled) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.mDebug);
            }
            this.mSendErrorCalled = true;
            onErrorSent(bundle);
        }

        public void detach() {
            if (this.mDetachCalled) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.mDebug);
            }
            if (this.mSendResultCalled) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.mDebug);
            }
            if (this.mSendErrorCalled) {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.mDebug);
            }
            this.mDetachCalled = true;
        }

        boolean isDone() {
            return this.mDetachCalled || this.mSendResultCalled || this.mSendErrorCalled;
        }

        void setFlags(int i) {
            this.mFlags = i;
        }

        int getFlags() {
            return this.mFlags;
        }

        void onProgressUpdateSent(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.mDebug);
        }

        void onErrorSent(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.mDebug);
        }

        private void checkExtraFields(Bundle bundle) {
            if (bundle != null && bundle.containsKey(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS)) {
                float f = bundle.getFloat(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS);
                if (f < -1.0E-5f || f > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0].");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class ServiceBinderImpl {
        final /* synthetic */ MediaBrowserServiceCompat this$0;

        ServiceBinderImpl(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(mediaBrowserServiceCompat, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
        }

        public void connect(String str, int i, int i2, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite");
            if (!this.this$0.isValidPackage(str, i2)) {
                throw new IllegalArgumentException("Package/uid mismatch: uid=" + i2 + " package=" + str);
            }
            this.this$0.mHandler.postOrRun(new Runnable(this, serviceCallbacks2, str, i, i2, bundle) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.1
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ int val$pid;
                final /* synthetic */ String val$pkg;
                final /* synthetic */ Bundle val$rootHints;
                final /* synthetic */ int val$uid;

                {
                    ServiceCallbacks serviceCallbacks3 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks2, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks3;
                    this.val$pkg = str;
                    this.val$pid = i;
                    this.val$uid = i2;
                    this.val$rootHints = bundle;
                }

                @Override // java.lang.Runnable
                public void run() {
                    IBinder asBinder = this.val$callbacks.asBinder();
                    this.this$1.this$0.mConnections.remove(asBinder);
                    ConnectionRecord connectionRecord = new ConnectionRecord(this.this$1.this$0, this.val$pkg, this.val$pid, this.val$uid, this.val$rootHints, this.val$callbacks);
                    this.this$1.this$0.mCurConnection = connectionRecord;
                    connectionRecord.root = this.this$1.this$0.onGetRoot(this.val$pkg, this.val$uid, this.val$rootHints);
                    this.this$1.this$0.mCurConnection = null;
                    if (connectionRecord.root == null) {
                        Log.i(MediaBrowserServiceCompat.TAG, "No root for client " + this.val$pkg + " from service " + getClass().getName());
                        try {
                            this.val$callbacks.onConnectFailed();
                            return;
                        } catch (RemoteException unused) {
                            Log.w(MediaBrowserServiceCompat.TAG, "Calling onConnectFailed() failed. Ignoring. pkg=" + this.val$pkg);
                            return;
                        }
                    }
                    try {
                        this.this$1.this$0.mConnections.put(asBinder, connectionRecord);
                        asBinder.linkToDeath(connectionRecord, 0);
                        if (this.this$1.this$0.mSession != null) {
                            this.val$callbacks.onConnect(connectionRecord.root.getRootId(), this.this$1.this$0.mSession, connectionRecord.root.getExtras());
                        }
                    } catch (RemoteException unused2) {
                        Log.w(MediaBrowserServiceCompat.TAG, "Calling onConnect() failed. Dropping client. pkg=" + this.val$pkg);
                        this.this$1.this$0.mConnections.remove(asBinder);
                    }
                }
            });
        }

        public void disconnect(ServiceCallbacks serviceCallbacks) {
            this.this$0.mHandler.postOrRun(new Runnable(this, (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite")) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;

                {
                    ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(r4, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.remove(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord != null) {
                        connectionRecord.callbacks.asBinder().unlinkToDeath(connectionRecord, 0);
                    }
                }
            });
        }

        public void addSubscription(String str, IBinder iBinder, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            this.this$0.mHandler.postOrRun(new Runnable(this, (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite"), str, iBinder2, bundle) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ String val$id;
                final /* synthetic */ Bundle val$options;
                final /* synthetic */ IBinder val$token;

                {
                    ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(r4, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    IBinder iBinder3 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder2, IBinder.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks2;
                    this.val$id = str;
                    this.val$token = iBinder3;
                    this.val$options = bundle;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.get(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord == null) {
                        Log.w(MediaBrowserServiceCompat.TAG, "addSubscription for callback that isn't registered id=" + this.val$id);
                        return;
                    }
                    this.this$1.this$0.addSubscription(this.val$id, connectionRecord, this.val$token, this.val$options);
                }
            });
        }

        public void removeSubscription(String str, IBinder iBinder, ServiceCallbacks serviceCallbacks) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            this.this$0.mHandler.postOrRun(new Runnable(this, (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite"), str, iBinder2) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ String val$id;
                final /* synthetic */ IBinder val$token;

                {
                    ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(r4, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    IBinder iBinder3 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder2, IBinder.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks2;
                    this.val$id = str;
                    this.val$token = iBinder3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.get(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord == null) {
                        Log.w(MediaBrowserServiceCompat.TAG, "removeSubscription for callback that isn't registered id=" + this.val$id);
                        return;
                    }
                    if (this.this$1.this$0.removeSubscription(this.val$id, connectionRecord, this.val$token)) {
                        return;
                    }
                    Log.w(MediaBrowserServiceCompat.TAG, "removeSubscription called for " + this.val$id + " which is not subscribed");
                }
            });
        }

        public void getMediaItem(String str, ResultReceiver resultReceiver, ServiceCallbacks serviceCallbacks) {
            ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.this$0.mHandler.postOrRun(new Runnable(this, serviceCallbacks2, str, resultReceiver) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.5
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ String val$mediaId;
                final /* synthetic */ ResultReceiver val$receiver;

                {
                    ServiceCallbacks serviceCallbacks3 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks2, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks3;
                    this.val$mediaId = str;
                    this.val$receiver = resultReceiver;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.get(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord == null) {
                        Log.w(MediaBrowserServiceCompat.TAG, "getMediaItem for callback that isn't registered id=" + this.val$mediaId);
                        return;
                    }
                    this.this$1.this$0.performLoadItem(this.val$mediaId, connectionRecord, this.val$receiver);
                }
            });
        }

        public void registerCallbacks(ServiceCallbacks serviceCallbacks, String str, int i, int i2, Bundle bundle) {
            this.this$0.mHandler.postOrRun(new Runnable(this, (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite"), str, i, i2, bundle) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ int val$pid;
                final /* synthetic */ String val$pkg;
                final /* synthetic */ Bundle val$rootHints;
                final /* synthetic */ int val$uid;

                {
                    ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(r4, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks2;
                    this.val$pkg = str;
                    this.val$pid = i;
                    this.val$uid = i2;
                    this.val$rootHints = bundle;
                }

                @Override // java.lang.Runnable
                public void run() {
                    IBinder asBinder = this.val$callbacks.asBinder();
                    this.this$1.this$0.mConnections.remove(asBinder);
                    ConnectionRecord connectionRecord = new ConnectionRecord(this.this$1.this$0, this.val$pkg, this.val$pid, this.val$uid, this.val$rootHints, this.val$callbacks);
                    this.this$1.this$0.mConnections.put(asBinder, connectionRecord);
                    try {
                        asBinder.linkToDeath(connectionRecord, 0);
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.TAG, "IBinder is already dead.");
                    }
                }
            });
        }

        public void unregisterCallbacks(ServiceCallbacks serviceCallbacks) {
            this.this$0.mHandler.postOrRun(new Runnable(this, (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite")) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.7
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;

                {
                    ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(r4, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    IBinder asBinder = this.val$callbacks.asBinder();
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.remove(asBinder), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord != null) {
                        asBinder.unlinkToDeath(connectionRecord, 0);
                    }
                }
            });
        }

        public void search(String str, Bundle bundle, ResultReceiver resultReceiver, ServiceCallbacks serviceCallbacks) {
            ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.this$0.mHandler.postOrRun(new Runnable(this, serviceCallbacks2, str, bundle, resultReceiver) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.8
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ Bundle val$extras;
                final /* synthetic */ String val$query;
                final /* synthetic */ ResultReceiver val$receiver;

                {
                    ServiceCallbacks serviceCallbacks3 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks2, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks3;
                    this.val$query = str;
                    this.val$extras = bundle;
                    this.val$receiver = resultReceiver;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.get(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord == null) {
                        Log.w(MediaBrowserServiceCompat.TAG, "search for callback that isn't registered query=" + this.val$query);
                        return;
                    }
                    this.this$1.this$0.performSearch(this.val$query, this.val$extras, connectionRecord, this.val$receiver);
                }
            });
        }

        public void sendCustomAction(String str, Bundle bundle, ResultReceiver resultReceiver, ServiceCallbacks serviceCallbacks) {
            ServiceCallbacks serviceCallbacks2 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks, ServiceCallbacks.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            this.this$0.mHandler.postOrRun(new Runnable(this, serviceCallbacks2, str, bundle, resultReceiver) { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9
                final /* synthetic */ ServiceBinderImpl this$1;
                final /* synthetic */ String val$action;
                final /* synthetic */ ServiceCallbacks val$callbacks;
                final /* synthetic */ Bundle val$extras;
                final /* synthetic */ ResultReceiver val$receiver;

                {
                    ServiceCallbacks serviceCallbacks3 = (ServiceCallbacks) ZeusTransformUtils.wrapperContextForParams(serviceCallbacks2, ServiceCallbacks.class, "com.byted.broadcast.lite");
                    this.this$1 = this;
                    this.val$callbacks = serviceCallbacks3;
                    this.val$action = str;
                    this.val$extras = bundle;
                    this.val$receiver = resultReceiver;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = (ConnectionRecord) ZeusTransformUtils.preCheckCast(this.this$1.this$0.mConnections.get(this.val$callbacks.asBinder()), ConnectionRecord.class, "com.byted.broadcast.lite");
                    if (connectionRecord == null) {
                        Log.w(MediaBrowserServiceCompat.TAG, "sendCustomAction for callback that isn't registered action=" + this.val$action + ", extras=" + this.val$extras);
                        return;
                    }
                    this.this$1.this$0.performCustomAction(this.val$action, this.val$extras, connectionRecord, this.val$receiver);
                }
            });
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class ServiceCallbacksCompat implements ServiceCallbacks {
        final Messenger mCallbacks;

        ServiceCallbacksCompat(Messenger messenger) {
            this.mCallbacks = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public IBinder asBinder() {
            return this.mCallbacks.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void onConnect(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID, str);
            bundle2.putParcelable(MediaBrowserProtocol.DATA_MEDIA_SESSION_TOKEN, token);
            bundle2.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, bundle);
            sendRequest(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void onConnectFailed() throws RemoteException {
            sendRequest(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void onLoadChildren(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Bundle bundle3 = new Bundle();
            bundle3.putString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID, str);
            bundle3.putBundle(MediaBrowserProtocol.DATA_OPTIONS, bundle);
            bundle3.putBundle(MediaBrowserProtocol.DATA_NOTIFY_CHILDREN_CHANGED_OPTIONS, bundle2);
            if (list2 != null) {
                bundle3.putParcelableArrayList(MediaBrowserProtocol.DATA_MEDIA_ITEM_LIST, ZeusTransformUtils.instanceOf(list2, ArrayList.class) ? (ArrayList) ZeusTransformUtils.preCheckCast(list2, ArrayList.class, "com.byted.broadcast.lite") : new ArrayList<>(list2));
            }
            sendRequest(3, bundle3);
        }

        private void sendRequest(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.mCallbacks.send(obtain);
        }
    }

    public void attachToBaseContext(Context context) {
        attachBaseContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.mImpl = new MediaBrowserServiceImplApi28(this);
        } else if (Build.VERSION.SDK_INT >= 26) {
            this.mImpl = new MediaBrowserServiceImplApi26(this);
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.mImpl = new MediaBrowserServiceImplApi23(this);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.mImpl = new MediaBrowserServiceImplApi21(this);
        } else {
            this.mImpl = new MediaBrowserServiceImplBase(this);
        }
        this.mImpl.onCreate();
    }

    public IBinder onBind(Intent intent) {
        return this.mImpl.onBind(intent);
    }

    public void onLoadChildren(String str, Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle) {
        result.setFlags(1);
        onLoadChildren(str, result);
    }

    public void onLoadItem(String str, Result<MediaBrowserCompat.MediaItem> result) {
        result.setFlags(2);
        result.sendResult(null);
    }

    public void onSearch(String str, Bundle bundle, Result<List<MediaBrowserCompat.MediaItem>> result) {
        result.setFlags(4);
        result.sendResult(null);
    }

    public void onCustomAction(String str, Bundle bundle, Result<Bundle> result) {
        result.sendError(null);
    }

    public void setSessionToken(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        }
        if (this.mSession != null) {
            throw new IllegalStateException("The session token has already been set.");
        }
        this.mSession = token;
        this.mImpl.setSessionToken(token);
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.mSession;
    }

    public final Bundle getBrowserRootHints() {
        return this.mImpl.getBrowserRootHints();
    }

    public final MediaSessionManager.RemoteUserInfo getCurrentBrowserInfo() {
        return this.mImpl.getCurrentBrowserInfo();
    }

    public void notifyChildrenChanged(String str) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        this.mImpl.notifyChildrenChanged(str, null);
    }

    public void notifyChildrenChanged(String str, Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle == null) {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        this.mImpl.notifyChildrenChanged(str, bundle);
    }

    public void notifyChildrenChanged(MediaSessionManager.RemoteUserInfo remoteUserInfo, String str, Bundle bundle) {
        if (remoteUserInfo == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        }
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle == null) {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        this.mImpl.notifyChildrenChanged(remoteUserInfo, str, bundle);
    }

    boolean isValidPackage(String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    void addSubscription(String str, ConnectionRecord connectionRecord, IBinder iBinder, Bundle bundle) {
        IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
        List<Pair<IBinder, Bundle>> list = (List) ZeusTransformUtils.preCheckCast(connectionRecord.subscriptions.get(str), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = new ArrayList<>();
        }
        Iterator<Pair<IBinder, Bundle>> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
            if (iBinder2 == pair.first && MediaBrowserCompatUtils.areSameOptions(bundle, (Bundle) ZeusTransformUtils.preCheckCast(pair.second, Bundle.class, "com.byted.broadcast.lite"))) {
                return;
            }
        }
        list.add(new Pair<>(iBinder2, bundle));
        connectionRecord.subscriptions.put(str, list);
        performLoadChildren(str, connectionRecord, bundle, null);
        this.mCurConnection = connectionRecord;
        onSubscribe(str, bundle);
        this.mCurConnection = null;
    }

    boolean removeSubscription(String str, ConnectionRecord connectionRecord, IBinder iBinder) {
        IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
        boolean z = false;
        try {
            if (iBinder2 == null) {
                return connectionRecord.subscriptions.remove(str) != null;
            }
            List list = (List) ZeusTransformUtils.preCheckCast(connectionRecord.subscriptions.get(str), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder2 == ((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite")).first) {
                        it.remove();
                        z = true;
                    }
                }
                if (list.size() == 0) {
                    connectionRecord.subscriptions.remove(str);
                }
            }
            return z;
        } finally {
            this.mCurConnection = connectionRecord;
            onUnsubscribe(str);
            this.mCurConnection = null;
        }
    }

    void performLoadChildren(final String str, final ConnectionRecord connectionRecord, final Bundle bundle, final Bundle bundle2) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(this, str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            final /* synthetic */ MediaBrowserServiceCompat this$0;

            {
                this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(this, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* synthetic */ void onResultSent(List<MediaBrowserCompat.MediaItem> list) {
                onResultSent2((List<MediaBrowserCompat.MediaItem>) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
            void onResultSent2(List<MediaBrowserCompat.MediaItem> list) {
                List<MediaBrowserCompat.MediaItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                if (this.this$0.mConnections.get(connectionRecord.callbacks.asBinder()) != connectionRecord) {
                    if (MediaBrowserServiceCompat.DEBUG) {
                        Log.d(MediaBrowserServiceCompat.TAG, "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + connectionRecord.pkg + " id=" + str);
                        return;
                    }
                    return;
                }
                if ((getFlags() & 1) != 0) {
                    list2 = this.this$0.applyOptions(list2, bundle);
                }
                try {
                    connectionRecord.callbacks.onLoadChildren(str, list2, bundle, bundle2);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.TAG, "Calling onLoadChildren() failed for id=" + str + " package=" + connectionRecord.pkg);
                }
            }
        };
        this.mCurConnection = connectionRecord;
        if (bundle == null) {
            onLoadChildren(str, result);
        } else {
            onLoadChildren(str, result, bundle);
        }
        this.mCurConnection = null;
        if (result.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + connectionRecord.pkg + " id=" + str);
    }

    List<MediaBrowserCompat.MediaItem> applyOptions(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        List<MediaBrowserCompat.MediaItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        int i = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i2 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i == -1 && i2 == -1) {
            return list2;
        }
        int i3 = i2 * i;
        int i4 = i3 + i2;
        if (i < 0 || i2 < 1 || i3 >= list2.size()) {
            return Collections.emptyList();
        }
        if (i4 > list2.size()) {
            i4 = list2.size();
        }
        return list2.subList(i3, i4);
    }

    void performLoadItem(String str, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(this, str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            final /* synthetic */ MediaBrowserServiceCompat this$0;

            {
                this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(this, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* synthetic */ void onResultSent(MediaBrowserCompat.MediaItem mediaItem) {
                onResultSent2((MediaBrowserCompat.MediaItem) ZeusTransformUtils.preCheckCast(mediaItem, MediaBrowserCompat.MediaItem.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
            void onResultSent2(MediaBrowserCompat.MediaItem mediaItem) {
                if ((getFlags() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.mCurConnection = connectionRecord;
        onLoadItem(str, result);
        this.mCurConnection = null;
        if (result.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    void performSearch(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(this, str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            final /* synthetic */ MediaBrowserServiceCompat this$0;

            {
                this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(this, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* synthetic */ void onResultSent(List<MediaBrowserCompat.MediaItem> list) {
                onResultSent2((List<MediaBrowserCompat.MediaItem>) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
            void onResultSent2(List<MediaBrowserCompat.MediaItem> list) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                if ((getFlags() & 4) != 0 || list2 == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS, (Parcelable[]) list2.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.mCurConnection = connectionRecord;
        onSearch(str, bundle, result);
        this.mCurConnection = null;
        if (result.isDone()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    void performCustomAction(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<Bundle> result = new Result<Bundle>(this, str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            final /* synthetic */ MediaBrowserServiceCompat this$0;

            {
                this.this$0 = (MediaBrowserServiceCompat) ZeusTransformUtils.wrapperContextForParams(this, MediaBrowserServiceCompat.class, "com.byted.broadcast.lite");
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* synthetic */ void onResultSent(Bundle bundle2) {
                onResultSent2((Bundle) ZeusTransformUtils.preCheckCast(bundle2, Bundle.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: onResultSent, reason: avoid collision after fix types in other method */
            void onResultSent2(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            void onProgressUpdateSent(Bundle bundle2) {
                resultReceiver.send(1, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            void onErrorSent(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }
        };
        this.mCurConnection = connectionRecord;
        onCustomAction(str, bundle, result);
        this.mCurConnection = null;
        if (result.isDone()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class BrowserRoot {
        public static final String EXTRA_OFFLINE = "android.service.media.extra.OFFLINE";
        public static final String EXTRA_RECENT = "android.service.media.extra.RECENT";
        public static final String EXTRA_SUGGESTED = "android.service.media.extra.SUGGESTED";

        @Deprecated
        public static final String EXTRA_SUGGESTION_KEYWORDS = "android.service.media.extra.SUGGESTION_KEYWORDS";
        private final Bundle mExtras;
        private final String mRootId;

        public BrowserRoot(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
            }
            this.mRootId = str;
            this.mExtras = bundle;
        }

        public String getRootId() {
            return this.mRootId;
        }

        public Bundle getExtras() {
            return this.mExtras;
        }
    }
}
