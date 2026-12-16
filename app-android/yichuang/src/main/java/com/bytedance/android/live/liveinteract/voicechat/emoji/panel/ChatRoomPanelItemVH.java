package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ChatRoomPanelItemAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItemVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "actionIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "getActionIcon", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "actionText", "Landroid/widget/TextView;", "getActionText", "()Landroid/widget/TextView;", "bind", "", "panelItem", "Lcom/bytedance/android/live/liveinteract/voicechat/emoji/panel/ChatRoomPanelItem;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatRoomPanelItemVH extends RecyclerView.ViewHolder {
    private final HSImageView a;
    private final TextView b;

    /* compiled from: ChatRoomPanelItemAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function1<View, ab> {
        final /* synthetic */ ChatRoomPanelItem a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ChatRoomPanelItem chatRoomPanelItem) {
            super(1);
            this.a = chatRoomPanelItem;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            l.d(view, "it");
            this.a.a(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomPanelItemVH(View view) {
        super(view);
        l.d(view, "view");
        View view2 = this.itemView;
        l.b(view2, "itemView");
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.panel_action_btn, "id", "panel_action_btn")), HSImageView.class, "com.byted.broadcast.lite");
        View view3 = this.itemView;
        l.b(view3, "itemView");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.panel_action_text, "id", "panel_action_text")), TextView.class, "com.byted.broadcast.lite");
    }

    public final void a(ChatRoomPanelItem chatRoomPanelItem) {
        l.d(chatRoomPanelItem, "panelItem");
        TextView textView = this.b;
        l.b(textView, "actionText");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(chatRoomPanelItem.b(), CharSequence.class, "com.byted.broadcast.lite"));
        if (chatRoomPanelItem.a() > 0) {
            this.a.setActualImageResource(chatRoomPanelItem.a());
        } else {
            HSImageView hSImageView = this.a;
            l.b(hSImageView, "actionIcon");
            chatRoomPanelItem.a(hSImageView);
        }
        this.a.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new a(chatRoomPanelItem), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }
}
