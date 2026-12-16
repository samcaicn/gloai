package com.bytedance.common.utility.collection;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WeakEqualReference<T> extends WeakReference<T> {
    int hash;

    public WeakEqualReference(T t) {
        super(t);
        this.hash = t == null ? 0 : t.hashCode();
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, WeakEqualReference.class)) {
            return false;
        }
        WeakEqualReference weakEqualReference = (WeakEqualReference) ZeusTransformUtils.preCheckCast(obj, WeakEqualReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj2 = super.get();
        Object obj3 = weakEqualReference.get();
        if (obj2 == null) {
            return obj2 == obj3;
        }
        return obj2.equals(obj3);
    }

    public int hashCode() {
        return this.hash;
    }
}
