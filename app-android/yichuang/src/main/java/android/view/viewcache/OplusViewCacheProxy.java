package android.view.viewcache;

import android.common.OplusFeatureCache;
import android.view.View;
import com.oplus.view.OplusViewCache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewCacheProxy {
    private static IOplusViewCacheManager getManager() {
        return (IOplusViewCacheManager) OplusFeatureCache.getOrCreate(IOplusViewCacheManager.DEFAULT, new Object[0]);
    }

    public static void setOnActivityAttachedListener(OplusViewCache.OnActivityAttachedListener listener) {
        getManager().setListener(listener);
    }

    public static boolean isEnable() {
        return getManager().isEnable();
    }

    public static void putView(int layoutId, View view) {
        getManager().put(layoutId, view);
    }

    public static void clear() {
        getManager().clear();
    }
}
