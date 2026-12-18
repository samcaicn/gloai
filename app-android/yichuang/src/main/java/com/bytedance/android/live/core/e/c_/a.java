package com.bytedance.android.live.core.e.c_;

import android.util.Pair;
import com.bytedance.android.live.core.e.b_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.List;

/* compiled from: DefaultRxCacheDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a<CacheKey, V> extends c<Long, V, CacheKey> {
    private final b<V> i;

    @Override // com.bytedance.android.live.core.e.c_.c
    public /* synthetic */ Observable a(boolean z, Long l, int i) {
        return a2(z, (Long) ZeusTransformUtils.preCheckCast(l, Long.class, "com.byted.broadcast.lite"), i);
    }

    public a(d<CacheKey, V> dVar) {
        super(dVar);
        this.i = dVar.o();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public Observable<Pair<List<V>, com.bytedance.android.live.base.model.feed.a>> a2(boolean z, Long l, int i) {
        return this.i.a(z, l, i);
    }

    @Override // com.bytedance.android.live.core.e.c_.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long b(com.bytedance.android.live.base.model.feed.a aVar) {
        if (aVar == null || !aVar.hasMore) {
            return null;
        }
        return Long.valueOf(aVar.e);
    }
}
