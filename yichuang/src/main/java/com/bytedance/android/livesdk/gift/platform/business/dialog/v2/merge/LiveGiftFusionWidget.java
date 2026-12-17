package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.merge;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.UriQueryView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: LiveGiftFusionWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001f\u0010\u0016\u001a\u00020\u00132\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00132\u0010\u0010\u0017\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001c\u001a\u00020\u0013H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/merge/LiveGiftFusionWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "giftFusionGuideTextView", "Landroid/widget/TextView;", "userLabel", "", "getUserLabel", "()Ljava/lang/String;", "userLabel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "getLayoutId", "", "onClick", "", v.a, "Landroid/view/View;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftFusionWidget extends LiveRecyclableWidget implements View.OnClickListener {
    private TextView a;
    private final g b;
    private final r c;

    private final String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite");
    }

    public void a_() {
    }

    public LiveGiftFusionWidget(r rVar) {
        l.d(rVar, "viewModel");
        this.c = rVar;
        this.b = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGiftFusionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<String> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            f user;
            Room b;
            User owner;
            com.bytedance.ies.sdk.widgets.a aVar = LiveGiftFusionWidget.this.dataCenter;
            String str = null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast((aVar == null || (b = com.bytedance.android.live.core.utils.l.b(aVar)) == null || (owner = b.getOwner()) == null) ? null : owner.getId(), CharSequence.class, "com.byted.broadcast.lite");
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null) {
                str = user.b();
            }
            return TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) ? "anchor" : "audience";
        }
    }

    public void a(Object[] objArr) {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.gift_fusion_guide_text, "id", "gift_fusion_guide_text")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        c<String> cVar = b.gP;
        l.b(cVar, "LivePluginProperties.GIFT_FUSION_GUIDE_TEXT");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cVar.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.a;
            if (textView != null) {
                c<String> cVar2 = b.gP;
                l.b(cVar2, "LivePluginProperties.GIFT_FUSION_GUIDE_TEXT");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar2.getValue(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            View view = this.contentView;
            l.b(view, "contentView");
            view.setVisibility(0);
            com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_rights_upgrade_authorization_guide_show", ak.a(new n[]{t.a("source", "gift_panel_guide"), t.a("user_label", b())}), new Object[]{Room.class, s.class});
        }
        this.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        c<String> cVar = b.gR;
        l.b(cVar, "LivePluginProperties.FUSION_GUIDE_SCHEMA");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cVar.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            c<String> cVar2 = b.gR;
            l.b(cVar2, "LivePluginProperties.FUSION_GUIDE_SCHEMA");
            Uri parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(cVar2.getValue(), String.class, "com.byted.broadcast.lite"));
            l.b(parse, "Uri.parse(schema)");
            bt btVar = new bt(parse);
            btVar.b(IHostAction.BUNDLE_URL).a("source", "gift_panel_guide");
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.context, btVar.toString());
            com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_rights_upgrade_authorization_guide_click", ak.a(new n[]{t.a("source", "gift_panel_guide"), t.a("user_label", b()), t.a("button_type", "authorization")}), new Object[]{Room.class, s.class});
        }
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_douyin_gift_fusion_widget, "layout", "ttlive_douyin_gift_fusion_widget");
    }
}
