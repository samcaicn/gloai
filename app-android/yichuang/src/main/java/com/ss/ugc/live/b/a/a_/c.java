package com.ss.ugc.live.b.a.a_;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LimitedSizeHashMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c<K, V> extends LinkedHashMap<K, V> {
    private int a;

    public c(int i) {
        this.a = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.a;
    }
}
