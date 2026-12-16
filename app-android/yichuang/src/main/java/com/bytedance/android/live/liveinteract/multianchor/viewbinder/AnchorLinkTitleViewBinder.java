package com.bytedance.android.live.liveinteract.multianchor.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.multianchor.l.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: AnchorLinkTitleViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkTitleViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkTitleViewBinder$AnchorLinkTitleViewBinderData;", "Lcom/bytedance/android/live/liveinteract/multianchor/viewholder/AnchorLinkTitleViewHolder;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "AnchorLinkTitleViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.k.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkTitleViewBinder extends c<a, d> {
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(viewHolder, d.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public d a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        return new d(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_anchor_link_title, "layout", "ttlive_item_anchor_link_title"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public void a(d dVar, a aVar) {
        l.d(dVar, "holder");
        l.d(aVar, "item");
        dVar.a(aVar.getF5721a());
    }

    /* compiled from: AnchorLinkTitleViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkTitleViewBinder$AnchorLinkTitleViewBinderData;", "", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.k.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f5721a;

        /* renamed from: a, reason: from getter */
        public final String getF5721a() {
            return this.f5721a;
        }

        public final void a(String str) {
            this.f5721a = str;
        }
    }
}
