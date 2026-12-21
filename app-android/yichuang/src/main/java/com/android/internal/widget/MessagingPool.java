package com.android.internal.widget;

import android.util.Log;
import android.util.Pools;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class MessagingPool<T extends View> implements Pools.Pool<T> {
    private static final boolean ENABLED = false;
    private static final String TAG = "MessagingPool";
    private Pools.SynchronizedPool<T> mCurrentPool;
    private final int mMaxPoolSize;

    public MessagingPool(int maxPoolSize) {
        this.mMaxPoolSize = maxPoolSize;
    }

    /* renamed from: acquire, reason: merged with bridge method [inline-methods] */
    public T m438acquire() {
        return null;
    }

    public boolean release(T instance) {
        if (instance.getParent() == null) {
            return false;
        }
        Log.wtf(TAG, "releasing " + instance + " with parent " + instance.getParent());
        return false;
    }

    public void clear() {
    }
}
