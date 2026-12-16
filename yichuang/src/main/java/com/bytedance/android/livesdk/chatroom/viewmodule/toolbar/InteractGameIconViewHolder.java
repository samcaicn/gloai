package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: InteractGameIconViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "clickCallback", "Landroid/view/View$OnClickListener;", "showCallback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconListener;", "(Landroid/view/View;Landroid/view/View$OnClickListener;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/InteractGameIconListener;)V", "onBindViewHolder", "", "gameIcon", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$NetworkIcon;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractGameIconViewHolder extends RecyclerView.ViewHolder {
    private final View.OnClickListener a;
    private final InteractGameIconListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractGameIconViewHolder(View view, View.OnClickListener onClickListener, InteractGameIconListener interactGameIconListener) {
        super(view);
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        InteractGameIconListener interactGameIconListener2 = (InteractGameIconListener) ZeusTransformUtils.wrapperContextForParams(interactGameIconListener, InteractGameIconListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(view, "itemView");
        kotlin.jvm.internal.l.d(onClickListener2, "clickCallback");
        kotlin.jvm.internal.l.d(interactGameIconListener2, "showCallback");
        this.a = onClickListener2;
        this.b = interactGameIconListener2;
    }

    public final void a(ExtendedToolbarButton.NetworkIcon networkIcon) {
        kotlin.jvm.internal.l.d(networkIcon, "gameIcon");
        View findViewById = this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        kotlin.jvm.internal.l.b(findViewById, "itemView.findViewById(R.id.icon)");
        View findViewById2 = this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name"));
        kotlin.jvm.internal.l.b(findViewById2, "itemView.findViewById(R.id.name)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        kotlin.jvm.internal.l.b(findViewById3, "itemView.findViewById(R.id.red_dot)");
        View findViewById4 = this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.action_area, "id", "action_area"));
        kotlin.jvm.internal.l.b(findViewById4, "itemView.findViewById(R.id.action_area)");
        findViewById4.setAlpha(t.a[networkIcon.getD().ordinal()] != 1 ? 1.0f : 0.5f);
        Log.d("ViewBinder", "bind view holder");
        this.b.a(networkIcon, findViewById, textView);
        this.b.a(findViewById3, (ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(networkIcon, ExtendedToolbarButton.class, "com.byted.broadcast.lite"));
        this.b.a(networkIcon, findViewById, textView, findViewById3);
        View view = this.itemView;
        kotlin.jvm.internal.l.b(view, "itemView");
        view.setTag(networkIcon);
        InteractGameIconListener interactGameIconListener = this.b;
        View view2 = this.itemView;
        kotlin.jvm.internal.l.b(view2, "itemView");
        interactGameIconListener.a(networkIcon, view2);
        InteractGameIconListener interactGameIconListener2 = this.b;
        View view3 = this.itemView;
        kotlin.jvm.internal.l.b(view3, "itemView");
        interactGameIconListener2.b(networkIcon, view3);
        this.itemView.setOnClickListener(this.a);
        setIsRecyclable(false);
    }
}
