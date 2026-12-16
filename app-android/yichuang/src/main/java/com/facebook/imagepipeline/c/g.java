package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: CountingLruMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g<K, V> {
    private final w<V> a;
    private final LinkedHashMap<K, V> b;
    private int c;

    public g(w<V> wVar) {
        w<V> wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new LinkedHashMap<>();
        this.c = 0;
        this.a = wVar2;
    }

    public synchronized int a() {
        return this.b.size();
    }

    public synchronized int b() {
        return this.c;
    }

    @Nullable
    public synchronized K c() {
        return this.b.isEmpty() ? null : this.b.keySet().iterator().next();
    }

    public synchronized boolean a(K k) {
        return this.b.containsKey(k);
    }

    @Nullable
    public synchronized V b(K k) {
        return this.b.get(k);
    }

    @Nullable
    public synchronized V a(K k, V v) {
        V remove;
        remove = this.b.remove(k);
        this.c -= d(remove);
        this.b.put(k, v);
        this.c += d(v);
        return remove;
    }

    @Nullable
    public synchronized V c(K k) {
        V remove;
        remove = this.b.remove(k);
        this.c -= d(remove);
        return remove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized ArrayList<V> a(@Nullable com.facebook.common.internal.i<K> iVar) {
        JavaOnlyArray javaOnlyArray;
        com.facebook.common.internal.i iVar2 = (com.facebook.common.internal.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.internal.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        javaOnlyArray = (ArrayList<V>) new ArrayList();
        Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iVar2 == null || iVar2.apply(entry.getKey())) {
                javaOnlyArray.add(entry.getValue());
                this.c -= d(entry.getValue());
                it.remove();
            }
        }
        return javaOnlyArray;
    }

    public synchronized ArrayList<V> d() {
        ArrayList<V> arrayList;
        arrayList = new ArrayList<>((Collection<? extends V>) this.b.values());
        this.b.clear();
        this.c = 0;
        return arrayList;
    }

    private int d(V v) {
        if (v == null) {
            return 0;
        }
        return this.a.a(v);
    }
}
