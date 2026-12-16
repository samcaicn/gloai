package android.view.viewcache;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.content.ComponentName;
import android.content.Context;
import android.view.View;
import com.oplus.view.OplusViewCache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusViewCacheManager extends IOplusCommonFeature {
    public static final IOplusViewCacheManager DEFAULT = new IOplusViewCacheManager() { // from class: android.view.viewcache.IOplusViewCacheManager.1
    };

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusViewCacheManager;
    }

    default IOplusViewCacheManager getDefault() {
        return DEFAULT;
    }

    default IOplusViewCacheManager getInstance() {
        return DEFAULT;
    }

    default void init(Context context) {
    }

    default void setListener(OplusViewCache.OnActivityAttachedListener listener) {
    }

    default void onActivityAttached(Context context, ComponentName componentName) {
    }

    default boolean isEnable() {
        return false;
    }

    default void put(int layoutId, View view) {
    }

    default View get(int layoutId) {
        return null;
    }

    default void clear() {
    }
}
