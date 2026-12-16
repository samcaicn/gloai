package com.bytedance.common.utility.collection;

import android.database.DataSetObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WeakDataSetObservable<T extends DataSetObserver> {
    protected final WeakContainer<T> mObservers = new WeakContainer<>();

    public void registerObserver(T t) {
        if (t == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.mObservers) {
            this.mObservers.add(t);
        }
    }

    public void unregisterObserver(T t) {
        if (t == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.mObservers) {
            this.mObservers.remove(t);
        }
    }

    public void unregisterAll() {
        synchronized (this.mObservers) {
            this.mObservers.clear();
        }
    }

    public void notifyChanged() {
        synchronized (this.mObservers) {
            Iterator<T> it = this.mObservers.iterator();
            while (it.hasNext()) {
                ((DataSetObserver) ZeusTransformUtils.preCheckCast(it.next(), DataSetObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onChanged();
            }
        }
    }

    public void notifyInvalidated() {
        synchronized (this.mObservers) {
            Iterator<T> it = this.mObservers.iterator();
            while (it.hasNext()) {
                ((DataSetObserver) ZeusTransformUtils.preCheckCast(it.next(), DataSetObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onInvalidated();
            }
        }
    }
}
