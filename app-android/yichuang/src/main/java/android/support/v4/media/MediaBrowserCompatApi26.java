package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompatApi21;
import android.support.v4.media.session.MediaSessionCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaBrowserCompatApi26 {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    interface SubscriptionCallback extends MediaBrowserCompatApi21.SubscriptionCallback {
        void onChildrenLoaded(String str, List<?> list, Bundle bundle);

        void onError(String str, Bundle bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object createSubscriptionCallback(SubscriptionCallback subscriptionCallback) {
        return new SubscriptionCallbackProxy((SubscriptionCallback) ZeusTransformUtils.wrapperContextForParams(subscriptionCallback, SubscriptionCallback.class, "com.byted.broadcast.lite"));
    }

    public static void subscribe(Object obj, String str, Bundle bundle, Object obj2) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).subscribe(str, bundle, (MediaBrowser.SubscriptionCallback) ZeusTransformUtils.preCheckCast(obj2, MediaBrowser.SubscriptionCallback.class, "com.byted.broadcast.lite"));
    }

    public static void unsubscribe(Object obj, String str, Object obj2) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).unsubscribe(str, (MediaBrowser.SubscriptionCallback) ZeusTransformUtils.preCheckCast(obj2, MediaBrowser.SubscriptionCallback.class, "com.byted.broadcast.lite"));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class SubscriptionCallbackProxy<T extends SubscriptionCallback> extends MediaBrowserCompatApi21.SubscriptionCallbackProxy<T> {
        SubscriptionCallbackProxy(T t) {
            super((SubscriptionCallback) ZeusTransformUtils.wrapperContextForParams(t, SubscriptionCallback.class, "com.byted.broadcast.lite"));
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
            List<?> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            MediaSessionCompat.ensureClassLoader(bundle);
            ((SubscriptionCallback) ZeusTransformUtils.preCheckCast(this.mSubscriptionCallback, SubscriptionCallback.class, "com.byted.broadcast.lite")).onChildrenLoaded(str, list2, bundle);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((SubscriptionCallback) ZeusTransformUtils.preCheckCast(this.mSubscriptionCallback, SubscriptionCallback.class, "com.byted.broadcast.lite")).onError(str, bundle);
        }
    }

    private MediaBrowserCompatApi26() {
    }
}
