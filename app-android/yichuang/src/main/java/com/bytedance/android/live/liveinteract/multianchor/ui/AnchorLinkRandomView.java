package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.g.a.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorLinkRandomView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "itemView", "Landroid/view/View;", "listener", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView$AnchorLinkRandomListener;", "getListener", "()Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView$AnchorLinkRandomListener;", "setListener", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView$AnchorLinkRandomListener;)V", "update", "", "autoMatchBanner", "Lcom/bytedance/android/livesdk/chatroom/interact/model/AnchorLinkAutoMatchActivityTime$AnchorLinkAutoMatchBanner;", "activityTimeConfig", "Lcom/bytedance/android/livesdk/chatroom/interact/model/AnchorLinkAutoMatchActivityTimeConfig;", "nowTime", "", "AnchorLinkRandomListener", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorLinkRandomView extends RelativeLayout {
    public static final b b = new b(null);
    public a a;
    private final View c;
    private final com.bytedance.android.live.linkpk.c d;

    /* compiled from: AnchorLinkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView$AnchorLinkRandomListener;", "", "onNormalRandom", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void b();
    }

    public AnchorLinkRandomView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnchorLinkRandomView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_item_anchor_link_random
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_item_anchor_link_random"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r3 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            java.lang.String r4 = "LayoutInflater.from(cont…anchor_link_random, this)"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.c = r3
            com.bytedance.android.live.linkpk.c r3 = com.bytedance.android.live.linkpk.c.h()
            java.lang.String r4 = "LinkCrossRoomDataHolder.inst()"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.ui.AnchorLinkRandomView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ AnchorLinkRandomView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public final a getListener() {
        a aVar = this.a;
        if (aVar == null) {
            l.c("listener");
        }
        return aVar;
    }

    public final void setListener(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "<set-?>");
        this.a = aVar2;
    }

    /* compiled from: AnchorLinkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/AnchorLinkRandomView$Companion;", "", "()V", "BANNER_HORIZONTAL_MARGIN", "", "BANNER_RATIO", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void update(c.a aVar, com.bytedance.android.livesdk.chatroom.g.a.d dVar, long j) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        ConstraintLayout constraintLayout;
        View view = this.c;
        HSImageView hSImageView = view != null ? (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite") : null;
        l.b(hSImageView, "itemView?.iv_bg");
        ae.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"), -1);
        View view2 = this.c;
        HSImageView hSImageView2 = view2 != null ? (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite") : null;
        l.b(hSImageView2, "itemView?.iv_bg");
        ae.b((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"), (int) ((an.b() - an.a(32.0f)) * 0.34985423f));
        View view3 = this.c;
        ConstraintLayout constraintLayout2 = view3 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.cl_content, "id", "cl_content")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
        l.b(constraintLayout2, "itemView?.cl_content");
        ae.a((View) ZeusTransformUtils.preCheckCast(constraintLayout2, View.class, "com.byted.broadcast.lite"), -1);
        View view4 = this.c;
        ConstraintLayout constraintLayout3 = view4 != null ? (ConstraintLayout) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.cl_content, "id", "cl_content")), ConstraintLayout.class, "com.byted.broadcast.lite") : null;
        l.b(constraintLayout3, "itemView?.cl_content");
        ae.b((View) ZeusTransformUtils.preCheckCast(constraintLayout3, View.class, "com.byted.broadcast.lite"), (int) ((an.b() - an.a(32.0f)) * 0.34985423f));
        if ((aVar != null ? aVar.b : null) != null) {
            View view5 = this.c;
            com.bytedance.android.livesdk.chatroom.utils.l.a(view5 != null ? (HSImageView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite") : null, aVar != null ? aVar.b : null);
        } else {
            View view6 = this.c;
            (view6 != null ? (HSImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, "com.byted.broadcast.lite") : null).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_item_anchor_link_random_default_banner, "drawable", "ttlive_bg_item_anchor_link_random_default_banner"));
        }
        View view7 = this.c;
        if (view7 != null && (constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.cl_action, "id", "cl_action")), ConstraintLayout.class, "com.byted.broadcast.lite")) != null) {
            constraintLayout.setVisibility(8);
        }
        View view8 = this.c;
        if (view8 != null && (textView3 = (TextView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.tv_random, "id", "tv_random")), TextView.class, "com.byted.broadcast.lite")) != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view9 = this.c;
        TextView textView4 = view9 != null ? (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.tv_normal_hint1, "id", "tv_normal_hint1")), TextView.class, "com.byted.broadcast.lite") : null;
        l.b(textView4, "itemView?.tv_normal_hint1");
        textView4.setVisibility(0);
        View view10 = this.c;
        TextView textView5 = view10 != null ? (TextView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.tv_normal_hint2, "id", "tv_normal_hint2")), TextView.class, "com.byted.broadcast.lite") : null;
        l.b(textView5, "itemView?.tv_normal_hint2");
        textView5.setVisibility(0);
        View view11 = this.c;
        if (view11 != null && (textView2 = (TextView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.tv_random, "id", "tv_random")), TextView.class, "com.byted.broadcast.lite")) != null) {
            textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        }
        View view12 = this.c;
        if (view12 == null || (textView = (TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tv_random, "id", "tv_random")), TextView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_dialog_random_button_hint, "string", "ttlive_interact_anchor_link_dialog_random_button_hint")), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnchorLinkRandomView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AnchorLinkRandomView.this.getListener().b();
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "connection_panel");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", "random_connection");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_invite", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
        }
    }
}
