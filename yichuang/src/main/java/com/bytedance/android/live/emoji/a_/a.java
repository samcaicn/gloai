package com.bytedance.android.live.emoji.a_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.d_.a;
import com.bytedance.android.live.emoji.e.b;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: EmojiPanelAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends RecyclerView.Adapter<com.bytedance.android.live.emoji.g.a> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f4174a;

    /* renamed from: b, reason: collision with root package name */
    private final LayoutInflater f4175b;

    /* renamed from: c, reason: collision with root package name */
    private final List<com.bytedance.android.live.base.model.d_.a> f4176c;
    private int d;
    private int e;
    private int f;
    private boolean g;
    private int h;
    private com.bytedance.android.live.emoji.c.a i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(com.bytedance.android.live.emoji.g.a aVar, int i) {
        a((com.bytedance.android.live.emoji.g.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.live.emoji.g.a.class, "com.byted.broadcast.lite"), i);
    }

    public a(Context context, int i, int i2, boolean z, int i3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f4176c = new ArrayList();
        this.f4174a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f4175b = LayoutInflater.from(context2);
        this.d = i;
        this.e = i2;
        this.f = i * i2;
        this.g = z;
        this.h = i3;
    }

    public void a(com.bytedance.android.live.emoji.c.a aVar) {
        this.i = (com.bytedance.android.live.emoji.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.emoji.c.a.class, "com.byted.broadcast.lite");
    }

    public void a(List<com.bytedance.android.live.base.model.d_.a> list) {
        List<com.bytedance.android.live.base.model.d_.a> c2 = c((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        this.f4176c.clear();
        if (c2 == null) {
            return;
        }
        this.f4176c.addAll(c2);
    }

    private List<com.bytedance.android.live.base.model.d_.a> c(List<com.bytedance.android.live.base.model.d_.a> list) {
        List<com.bytedance.android.live.base.model.d_.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int b2 = b(list2);
        int i = this.f * b2;
        for (int i2 = 1; i2 <= b2; i2++) {
            int i3 = (this.f * i2) - 1;
            if (i3 < list2.size()) {
                list2.add(i3, new com.bytedance.android.live.emoji.e.a());
            }
        }
        com.bytedance.android.live.base.model.d_.a[] aVarArr = new com.bytedance.android.live.base.model.d_.a[i];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            aVarArr[i5] = new b();
        }
        Iterator<com.bytedance.android.live.base.model.d_.a> it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.d_.a aVar = (com.bytedance.android.live.base.model.d_.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.d_.a.class, "com.byted.broadcast.lite");
            int a2 = a(i4, this.d, this.e);
            i4++;
            if (a2 < i) {
                aVarArr[a2] = aVar;
            }
        }
        aVarArr[i - 1] = new com.bytedance.android.live.emoji.e.a();
        return Arrays.asList(aVarArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.live.emoji.g.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.bytedance.android.live.emoji.g.a aVar = new com.bytedance.android.live.emoji.g.a(ZeusTransformUtils.inflate(this.f4175b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_panel_base_emoji, "layout", "ttlive_item_panel_base_emoji"), (ViewGroup) null, "com.byted.broadcast.lite"));
        aVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(this.h / this.e, (int) bs.b(this.f4174a, 62.0f)));
        return aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((com.bytedance.android.live.base.model.d_.a) ZeusTransformUtils.preCheckCast(this.f4176c.get(i), com.bytedance.android.live.base.model.d_.a.class, "com.byted.broadcast.lite")).getType().ordinal();
    }

    public void a(com.bytedance.android.live.emoji.g.a aVar, int i) {
        com.bytedance.android.live.base.model.d_.a aVar2 = (com.bytedance.android.live.base.model.d_.a) ZeusTransformUtils.preCheckCast(this.f4176c.get(i), com.bytedance.android.live.base.model.d_.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        if (aVar2.getType() == a.EnumC0075a.DummyEmoji) {
            aVar.itemView.setVisibility(4);
            return;
        }
        aVar.a(aVar2);
        com.bytedance.android.live.emoji.c.a aVar3 = this.i;
        if (aVar3 != null) {
            aVar.a(aVar3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f4176c.size();
    }

    private int a(int i, int i2, int i3) {
        int i4 = this.f;
        int i5 = i / i4;
        int i6 = i % i4;
        int i7 = ((i6 / i3) + 1) - 1;
        return (i2 * (i6 - (i3 * i7))) + i7 + (i5 * i4);
    }

    public int b(List<com.bytedance.android.live.base.model.d_.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return 0;
        }
        return (list2.size() / (this.f - 1)) + (list2.size() % (this.f - 1) > 0 ? 1 : 0);
    }
}
