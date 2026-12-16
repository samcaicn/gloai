package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InteractGameIconViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$NetworkIcon;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconViewHolder;", "clickCallback", "Landroid/view/View$OnClickListener;", "showCallback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconListener;", "(Landroid/view/View$OnClickListener;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconListener;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractGameIconViewBinder extends me.a.a.c<ExtendedToolbarButton.NetworkIcon, InteractGameIconViewHolder> {
    private final View.OnClickListener a;
    private final InteractGameIconListener b;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((InteractGameIconViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, InteractGameIconViewHolder.class, "com.byted.broadcast.lite"), (ExtendedToolbarButton.NetworkIcon) ZeusTransformUtils.preCheckCast(obj, ExtendedToolbarButton.NetworkIcon.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public InteractGameIconViewBinder(View.OnClickListener onClickListener, InteractGameIconListener interactGameIconListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        InteractGameIconListener interactGameIconListener2 = (InteractGameIconListener) ZeusTransformUtils.wrapperContextForParams(interactGameIconListener, InteractGameIconListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(onClickListener2, "clickCallback");
        kotlin.jvm.internal.l.d(interactGameIconListener2, "showCallback");
        this.a = onClickListener2;
        this.b = interactGameIconListener2;
    }

    public InteractGameIconViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.l.d(layoutInflater, "inflater");
        kotlin.jvm.internal.l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_view_broadcast_more_game_action_item, "layout", "ttlive_view_broadcast_more_game_action_item"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…tion_item, parent, false)");
        return new InteractGameIconViewHolder(inflate, this.a, this.b);
    }

    public void a(InteractGameIconViewHolder interactGameIconViewHolder, ExtendedToolbarButton.NetworkIcon networkIcon) {
        kotlin.jvm.internal.l.d(interactGameIconViewHolder, "holder");
        kotlin.jvm.internal.l.d(networkIcon, "item");
        interactGameIconViewHolder.a(networkIcon);
    }
}
