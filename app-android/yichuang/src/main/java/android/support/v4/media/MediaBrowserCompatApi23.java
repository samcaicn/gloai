package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.os.Parcel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaBrowserCompatApi23 {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    interface ItemCallback {
        void onError(String str);

        void onItemLoaded(Parcel parcel);
    }

    public static Object createItemCallback(ItemCallback itemCallback) {
        return new ItemCallbackProxy((ItemCallback) ZeusTransformUtils.wrapperContextForParams(itemCallback, ItemCallback.class, "com.byted.broadcast.lite"));
    }

    public static void getItem(Object obj, String str, Object obj2) {
        ((MediaBrowser) ZeusTransformUtils.preCheckCast(obj, MediaBrowser.class, "com.byted.broadcast.lite")).getItem(str, (MediaBrowser.ItemCallback) ZeusTransformUtils.preCheckCast(obj2, MediaBrowser.ItemCallback.class, "com.byted.broadcast.lite"));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class ItemCallbackProxy<T extends ItemCallback> extends MediaBrowser.ItemCallback {
        protected final T mItemCallback;

        public ItemCallbackProxy(T t) {
            this.mItemCallback = (T) ZeusTransformUtils.wrapperContextForParams(t, ItemCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.media.browse.MediaBrowser.ItemCallback
        public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
            if (mediaItem == null) {
                this.mItemCallback.onItemLoaded(null);
                return;
            }
            Parcel obtain = Parcel.obtain();
            mediaItem.writeToParcel(obtain, 0);
            this.mItemCallback.onItemLoaded(obtain);
        }

        @Override // android.media.browse.MediaBrowser.ItemCallback
        public void onError(String str) {
            this.mItemCallback.onError(str);
        }
    }

    private MediaBrowserCompatApi23() {
    }
}
