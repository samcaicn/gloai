package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKListFilterLoadViewBinder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PKListFilterLoadViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKListFilterLoadViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mPreloadProgressIcon", "onBindViewHolder", "", "item", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKListFilterLoadViewBinder$PKListFilterLoadViewBinderData;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKListFilterLoadViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final View f5164a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKListFilterLoadViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.preload_progress_icon_double_ball, "id", "preload_progress_icon_double_ball"));
        l.b(findViewById, "itemView.findViewById(R.…rogress_icon_double_ball)");
        this.f5164a = findViewById;
    }

    public final void a(PKListFilterLoadViewBinder.a aVar) {
        l.d(aVar, "item");
        if (aVar.getF5129a()) {
            this.f5164a.setVisibility(0);
        } else {
            this.f5164a.setVisibility(8);
        }
    }
}
