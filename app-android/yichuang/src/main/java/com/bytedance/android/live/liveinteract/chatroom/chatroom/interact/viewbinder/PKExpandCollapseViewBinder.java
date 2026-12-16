package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: PKExpandCollapseViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKExpandCollapseViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKExpandCollapseViewBinder$PKExpandCollapseViewBinderData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKExpandCollapseViewHolder;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKExpandCollapseViewHolder$PKExpandCollapseClickListener;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKExpandCollapseViewHolder$PKExpandCollapseClickListener;)V", "getListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKExpandCollapseViewHolder$PKExpandCollapseClickListener;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "PKExpandCollapseViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKExpandCollapseViewBinder extends c<a, b> {

    /* renamed from: a, reason: collision with root package name */
    private final b.a f5127a;

    public PKExpandCollapseViewBinder(b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "listener");
        this.f5127a = aVar2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public b a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        return new b(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_interact_pk_expand_collapse_button, "layout", "ttlive_item_interact_pk_expand_collapse_button"), viewGroup, false, "com.byted.broadcast.lite"), this.f5127a);
    }

    public void a(b bVar, a aVar) {
        l.d(bVar, "holder");
        l.d(aVar, "item");
        bVar.a(aVar.getF5128a());
    }

    /* compiled from: PKExpandCollapseViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKExpandCollapseViewBinder$PKExpandCollapseViewBinderData;", "", "()V", "isExpand", "", "()Z", "setExpand", "(Z)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f5128a;

        public final void a(boolean z) {
            this.f5128a = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getF5128a() {
            return this.f5128a;
        }
    }
}
