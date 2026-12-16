package com.bytedance.android.live.core.e.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InvalidItemViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.core.g.a<Object> {

    /* renamed from: a, reason: collision with root package name */
    private ViewGroup f3323a;

    public a(ViewGroup viewGroup) {
        super(new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        this.f3323a = viewGroup;
    }

    @Override // com.bytedance.android.live.core.g.a
    public void a(Object obj, int i) {
        this.itemView.setLayoutParams(new RecyclerView.LayoutParams(this.f3323a.getMeasuredWidth(), 1));
    }
}
