package com.oplus.view;

import android.content.ComponentName;
import android.content.Context;
import android.view.View;
import android.view.viewcache.OplusViewCacheProxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewCache {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnActivityAttachedListener {
        void onAttach(Context context, ComponentName componentName);
    }

    private OplusViewCache() {
    }

    public static void setOnActivityAttachedListener(OnActivityAttachedListener listener) {
        OplusViewCacheProxy.setOnActivityAttachedListener(listener);
    }

    public static boolean isEnable() {
        return OplusViewCacheProxy.isEnable();
    }

    public static void putView(int layoutId, View view) {
        OplusViewCacheProxy.putView(layoutId, view);
    }

    public static void clear() {
        OplusViewCacheProxy.clear();
    }
}
