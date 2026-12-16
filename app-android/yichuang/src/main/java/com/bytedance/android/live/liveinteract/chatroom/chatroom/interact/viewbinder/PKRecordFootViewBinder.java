package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.PKRecordFootViewHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: PKRecordFootViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordFootViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordFootViewBinder$PKRecordFootViewBinderData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKRecordFootViewHolder;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "PKRecordFootViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRecordFootViewBinder extends c<a, PKRecordFootViewHolder> {
    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((PKRecordFootViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, PKRecordFootViewHolder.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public PKRecordFootViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_pk_record_foot, "layout", "ttlive_item_pk_record_foot"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…cord_foot, parent, false)");
        return new PKRecordFootViewHolder(inflate);
    }

    public void a(PKRecordFootViewHolder pKRecordFootViewHolder, a aVar) {
        l.d(pKRecordFootViewHolder, "holder");
        l.d(aVar, "item");
        pKRecordFootViewHolder.a(aVar.getF5137a());
    }

    /* compiled from: PKRecordFootViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordFootViewBinder$PKRecordFootViewBinderData;", "", "()V", "tip", "", "getTip", "()Ljava/lang/String;", "setTip", "(Ljava/lang/String;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f5137a = "";

        /* renamed from: a, reason: from getter */
        public final String getF5137a() {
            return this.f5137a;
        }

        public final void a(String str) {
            this.f5137a = str;
        }
    }
}
