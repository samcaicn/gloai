package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaBrowserCompatApi21 {
    static final String NULL_MEDIA_ITEM_ID = "android.support.v4.media.MediaBrowserCompat.NULL_MEDIA_ITEM";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    interface ConnectionCallback {
        void onConnected();

        void onConnectionFailed();

        void onConnectionSuspended();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    interface SubscriptionCallback {
        void onChildrenLoaded(String str, List<?> list);

        void onError(String str);
    }

    public static Object createConnectionCallback(ConnectionCallback connectionCallback) {
        return new ConnectionCallbackProxy((ConnectionCallback) ZeusTransformUtils.wrapperContextForParams(connectionCallback, ConnectionCallback.class, "com.byted.broadcast.lite"));
    }

    public static Object createBrowser(Context context, ComponentName componentName, Object obj, Bundle bundle) {
        return new MediaBrowser((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), componentName, (MediaBrowser.ConnectionCallback) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.ConnectionCallback.class, "com.byted.broadcast.lite"), bundle);
    }

    public static void connect(Object obj) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).connect();
    }

    public static void disconnect(Object obj) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).disconnect();
    }

    public static boolean isConnected(Object obj) {
        return ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).isConnected();
    }

    public static ComponentName getServiceComponent(Object obj) {
        return ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).getServiceComponent();
    }

    public static String getRoot(Object obj) {
        return ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).getRoot();
    }

    public static Bundle getExtras(Object obj) {
        return ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).getExtras();
    }

    public static Object getSessionToken(Object obj) {
        return ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).getSessionToken();
    }

    public static Object createSubscriptionCallback(SubscriptionCallback subscriptionCallback) {
        return new SubscriptionCallbackProxy((SubscriptionCallback) ZeusTransformUtils.wrapperContextForParams(subscriptionCallback, SubscriptionCallback.class, "com.byted.broadcast.lite"));
    }

    public static void subscribe(Object obj, String str, Object obj2) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).subscribe(str, (MediaBrowser.SubscriptionCallback) ZeusTransformUtils.preCheckCast(obj2, MediaBrowser.SubscriptionCallback.class, "com.byted.broadcast.lite"));
    }

    public static void unsubscribe(Object obj, String str) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).unsubscribe(str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class ConnectionCallbackProxy<T extends ConnectionCallback> extends MediaBrowser.ConnectionCallback {
        protected final T mConnectionCallback;

        public ConnectionCallbackProxy(T t) {
            this.mConnectionCallback = (T) ZeusTransformUtils.wrapperContextForParams(t, ConnectionCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnected() {
            this.mConnectionCallback.onConnected();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionSuspended() {
            this.mConnectionCallback.onConnectionSuspended();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionFailed() {
            this.mConnectionCallback.onConnectionFailed();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class SubscriptionCallbackProxy<T extends SubscriptionCallback> extends MediaBrowser.SubscriptionCallback {
        protected final T mSubscriptionCallback;

        public SubscriptionCallbackProxy(T t) {
            this.mSubscriptionCallback = (T) ZeusTransformUtils.wrapperContextForParams(t, SubscriptionCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
            this.mSubscriptionCallback.onChildrenLoaded(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str) {
            this.mSubscriptionCallback.onError(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class MediaItem {
        public static int getFlags(Object obj) {
            return ((MediaBrowser.MediaItem) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.MediaItem.class, "com.byted.broadcast.lite")).getFlags();
        }

        public static Object getDescription(Object obj) {
            return ((MediaBrowser.MediaItem) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.MediaItem.class, "com.byted.broadcast.lite")).getDescription();
        }

        private MediaItem() {
        }
    }

    private MediaBrowserCompatApi21() {
    }
}
