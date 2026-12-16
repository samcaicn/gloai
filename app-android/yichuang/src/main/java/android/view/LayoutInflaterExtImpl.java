package android.view;

import android.common.OplusFeatureCache;
import android.view.viewcache.IOplusViewCacheManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LayoutInflaterExtImpl implements ILayoutInflaterExt {
    private LayoutInflater mBase;

    public LayoutInflaterExtImpl(Object base) {
        this.mBase = (LayoutInflater) base;
    }

    public View tryPreInflate(int resource, ViewGroup root, boolean attachToRoot) {
        View view = ((IOplusViewCacheManager) OplusFeatureCache.getOrCreate(IOplusViewCacheManager.DEFAULT, new Object[0])).get(resource);
        if (view != null) {
            if (root != null && attachToRoot) {
                root.addView(view);
                return root;
            }
            return view;
        }
        return null;
    }
}
