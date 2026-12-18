package com.bytedance.android.live.core.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: ListCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface b<K, V> {
    int a(K k, V v);

    V a(K k, int i);

    V a(K k, g<V> gVar);

    List<V> a(K k);

    List<V> a(K k, List<V> list);

    void a();

    int b(K k);

    void c(K k);

    void delete(K k, int i);

    void delete(K k, V v);

    List<V> insert(K k, int i, V v);

    List<V> insert(K k, int i, List<V> list);

    /* compiled from: ListCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a<V> {

        /* renamed from: a, reason: collision with root package name */
        private int f3282a;

        /* renamed from: b, reason: collision with root package name */
        private int f3283b;

        /* renamed from: c, reason: collision with root package name */
        private List<V> f3284c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i, int i2, List<V> list) {
            List<V> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f3282a = i;
            this.f3283b = i2;
            this.f3284c = list2;
        }
    }
}
