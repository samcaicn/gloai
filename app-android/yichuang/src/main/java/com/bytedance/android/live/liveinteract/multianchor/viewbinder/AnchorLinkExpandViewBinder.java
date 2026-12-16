package com.bytedance.android.live.liveinteract.multianchor.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.multianchor.l.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: AnchorLinkExpandViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkExpandViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkExpandViewBinder$AnchorLinkExpandViewBinderData;", "Lcom/bytedance/android/live/liveinteract/multianchor/viewholder/AnchorLinkExpandViewHolder;", "listenr", "Lcom/bytedance/android/live/liveinteract/multianchor/viewholder/AnchorLinkExpandViewHolder$AnchorLinkExpandClickListener;", "(Lcom/bytedance/android/live/liveinteract/multianchor/viewholder/AnchorLinkExpandViewHolder$AnchorLinkExpandClickListener;)V", "getListenr", "()Lcom/bytedance/android/live/liveinteract/multianchor/viewholder/AnchorLinkExpandViewHolder$AnchorLinkExpandClickListener;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "AnchorLinkExpandViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkExpandViewBinder extends c<a, com.bytedance.android.live.liveinteract.multianchor.l.a> {

    /* renamed from: a, reason: collision with root package name */
    private final a.InterfaceC0126a f5717a;

    public AnchorLinkExpandViewBinder(a.InterfaceC0126a interfaceC0126a) {
        a.InterfaceC0126a interfaceC0126a2 = (a.InterfaceC0126a) ZeusTransformUtils.wrapperContextForParams(interfaceC0126a, a.InterfaceC0126a.class, "com.byted.broadcast.lite");
        l.d(interfaceC0126a2, "listenr");
        this.f5717a = interfaceC0126a2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((com.bytedance.android.live.liveinteract.multianchor.l.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.liveinteract.multianchor.l.a.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public com.bytedance.android.live.liveinteract.multianchor.l.a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        return new com.bytedance.android.live.liveinteract.multianchor.l.a(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_anchor_link_expand_button, "layout", "ttlive_item_anchor_link_expand_button"), viewGroup, false, "com.byted.broadcast.lite"), this.f5717a);
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.l.a aVar, a aVar2) {
        l.d(aVar, "holder");
        l.d(aVar2, "item");
        aVar.a(aVar2.getF5718a());
    }

    /* compiled from: AnchorLinkExpandViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/viewbinder/AnchorLinkExpandViewBinder$AnchorLinkExpandViewBinderData;", "", "()V", "expandTips", "", "getExpandTips", "()Ljava/lang/String;", "setExpandTips", "(Ljava/lang/String;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.k.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f5718a;

        /* renamed from: a, reason: from getter */
        public final String getF5718a() {
            return this.f5718a;
        }

        public final void a(String str) {
            this.f5718a = str;
        }
    }
}
