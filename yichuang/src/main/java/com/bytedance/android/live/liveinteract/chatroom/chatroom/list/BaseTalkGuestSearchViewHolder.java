package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseTalkSearchViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkGuestSearchViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "callback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;", "(Landroid/view/View;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;)V", "getCallback", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;", "bindView", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BaseTalkGuestSearchViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final SearchCallback f4714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTalkGuestSearchViewHolder(View view, SearchCallback searchCallback) {
        super(view);
        SearchCallback searchCallback2 = (SearchCallback) ZeusTransformUtils.wrapperContextForParams(searchCallback, SearchCallback.class, "com.byted.broadcast.lite");
        l.d(view, "view");
        this.f4714a = searchCallback2;
    }

    /* renamed from: b, reason: from getter */
    public final SearchCallback getF4714a() {
        return this.f4714a;
    }

    public final void a() {
        View view = this.itemView;
        l.b(view, "itemView");
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.really_rl, "id", "really_rl")), RelativeLayout.class, "com.byted.broadcast.lite");
        l.b(relativeLayout, "itemView.really_rl");
        relativeLayout.setVisibility(8);
        View view2 = this.itemView;
        l.b(view2, "itemView");
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.dummy_edit, "id", "dummy_edit")), RelativeLayout.class, "com.byted.broadcast.lite");
        l.b(relativeLayout2, "itemView.dummy_edit");
        relativeLayout2.setVisibility(0);
        View view3 = this.itemView;
        l.b(view3, "itemView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.close_btn, "id", "close_btn")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "itemView.close_btn");
        textView.setVisibility(8);
        h.a().a("livesdk_invitation_search_show", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        View view4 = this.itemView;
        l.b(view4, "itemView");
        ((RelativeLayout) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.dummy_edit, "id", "dummy_edit")), RelativeLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BaseTalkSearchViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h.a().a("livesdk_invitation_search_click", new Object[]{Room.class});
            SearchCallback f4714a = BaseTalkGuestSearchViewHolder.this.getF4714a();
            if (f4714a != null) {
                f4714a.search();
            }
        }
    }
}
