package com.bytedance.android.live.core.e.a_;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: SimplePagingAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class c<T> extends b<T> {

    /* renamed from: a, reason: collision with root package name */
    private Map<Integer, com.bytedance.android.live.core.g.b> f3337a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f3338b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(DiffUtil.ItemCallback<T> itemCallback, Map<Integer, com.bytedance.android.live.core.g.b> map) {
        super(itemCallback);
        Map<Integer, com.bytedance.android.live.core.g.b> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.f3337a = map2;
    }

    public void a(Object... objArr) {
        this.f3338b = objArr;
    }

    @Override // com.bytedance.android.live.core.e.a_.b
    public RecyclerView.ViewHolder d(ViewGroup viewGroup, int i) {
        com.bytedance.android.live.core.g.b bVar = (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(this.f3337a.get(Integer.valueOf(i)), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            return new a(viewGroup);
        }
        return bVar.create(viewGroup, this.f3338b);
    }

    @Override // com.bytedance.android.live.core.e.a_.b
    public int a(int i, T t) {
        return b();
    }
}
