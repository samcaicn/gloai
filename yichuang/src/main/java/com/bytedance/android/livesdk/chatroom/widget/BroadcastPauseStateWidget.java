package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: BroadcastPauseStateWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0010\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00142\u0010\u0010\u0018\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001d\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\fJ\b\u0010!\u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/BroadcastPauseStateWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "audienceTips", "Lcom/bytedance/android/livesdk/common/AnchorPauseTipsView;", "countDownTime", "", "countdownDisposable", "Lio/reactivex/disposables/Disposable;", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "mIsAnchor", "", "mTextMessageContainer", "Landroid/view/View;", "getLayoutId", "", "logShowAnchorPause", "", "onChanged", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "reportRecoverButton", "setLiveMode", "mode", "showGaussBgImage", "updateAudiencePauseLayout", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BroadcastPauseStateWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private boolean a;
    private Disposable b;
    private LiveMode c = LiveMode.VIDEO;
    private long d;
    private View e;
    private AnchorPauseTipsView f;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_broadcast_voluntary_pause_layout, "layout", "ttlive_broadcast_voluntary_pause_layout");
    }

    public void a(Object[] objArr) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        if (bool != null) {
            this.a = bool.booleanValue();
        }
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        viewGroup.setVisibility(8);
        this.f = (AnchorPauseTipsView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_audience_card, "id", "broadcast_pause_audience_card")), AnchorPauseTipsView.class, "com.byted.broadcast.lite");
        if ((objArr != null ? objArr[0] : null) != null) {
            Object obj = objArr[0];
            if (obj == null) {
                throw new u("null cannot be cast to non-null type android.view.View");
            }
            this.e = (View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite");
        }
    }

    public void b(Object[] objArr) {
        this.dataCenter.a("data_broadcast_pause_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.recover_live_view, "id", "recover_live_view")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.a) {
            return;
        }
        BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_broadcast_pause_state"), BroadcastPauseEvent.class, "com.byted.broadcast.lite");
        if (broadcastPauseEvent != null && broadcastPauseEvent.getB() == 1) {
            ViewGroup viewGroup = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup, "containerView");
            viewGroup.setVisibility(0);
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_anchor_card, "id", "broadcast_pause_anchor_card")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "contentView.broadcast_pause_anchor_card");
            linearLayout.setVisibility(8);
            AnchorPauseTipsView anchorPauseTipsView = this.f;
            if (anchorPauseTipsView != null) {
                anchorPauseTipsView.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup2, "containerView");
        viewGroup2.setVisibility(8);
    }

    /* compiled from: BroadcastPauseStateWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Disposable disposable = BroadcastPauseStateWidget.this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            ViewGroup viewGroup = BroadcastPauseStateWidget.this.containerView;
            kotlin.jvm.internal.l.b(viewGroup, "containerView");
            viewGroup.setVisibility(8);
            BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
            broadcastPauseEvent.a(3);
            BroadcastPauseStateWidget.this.dataCenter.a("data_broadcast_pause_state", broadcastPauseEvent);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_recover_button_click", map, new Object[]{s.class, Room.class});
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            map2.put("over_type", "recover");
            map2.put("duration", String.valueOf(BroadcastPauseStateWidget.this.d));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_suspend_over", map2, new Object[]{s.class, Room.class});
        }
    }

    public final void a(LiveMode liveMode) {
        kotlin.jvm.internal.l.d(liveMode, "mode");
        this.c = liveMode;
        if (this.a) {
            return;
        }
        b();
    }

    private final void b() {
        AnchorPauseTipsView anchorPauseTipsView;
        if (this.a || (anchorPauseTipsView = this.f) == null || this.e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = anchorPauseTipsView != null ? anchorPauseTipsView.getLayoutParams() : null;
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        View view = this.e;
        ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
        if (layoutParams3 == null) {
            throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        View view2 = this.e;
        layoutParams2.bottomMargin = (((view2 != null ? view2.getHeight() : 0) + layoutParams4.bottomMargin) - an.a(74)) / 2;
        kotlin.jvm.internal.l.b(com.bytedance.android.live.m.e.a(IInteractService.class), "ServiceManager.getServic…eractService::class.java)");
        layoutParams2.rightMargin = an.a(((IInteractService) ZeusTransformUtils.preCheckCast(r1, IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkRoomAnchorContainerOffset());
        AnchorPauseTipsView anchorPauseTipsView2 = this.f;
        if (anchorPauseTipsView2 != null) {
            anchorPauseTipsView2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        viewGroup.setVisibility(0);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        BroadcastPauseEvent broadcastPauseEvent;
        if (this.context == null || !this.isViewValid) {
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "data_broadcast_pause_state")) {
            BroadcastPauseEvent broadcastPauseEvent2 = (BroadcastPauseEvent) ZeusTransformUtils.preCheckCast(dVar.b(), BroadcastPauseEvent.class, "com.byted.broadcast.lite");
            Integer valueOf = broadcastPauseEvent2 != null ? Integer.valueOf(broadcastPauseEvent2.getB()) : null;
            if (valueOf != null && valueOf.intValue() == 1) {
                this.d = 0L;
                ViewGroup viewGroup = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                viewGroup.setVisibility(0);
                if (this.a) {
                    View view = this.contentView;
                    kotlin.jvm.internal.l.b(view, "contentView");
                    LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_anchor_card, "id", "broadcast_pause_anchor_card")), LinearLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(linearLayout, "contentView.broadcast_pause_anchor_card");
                    linearLayout.setVisibility(0);
                    AnchorPauseTipsView anchorPauseTipsView = this.f;
                    if (anchorPauseTipsView != null) {
                        anchorPauseTipsView.setVisibility(8);
                    }
                } else {
                    b();
                    View view2 = this.contentView;
                    kotlin.jvm.internal.l.b(view2, "contentView");
                    LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_anchor_card, "id", "broadcast_pause_anchor_card")), LinearLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(linearLayout2, "contentView.broadcast_pause_anchor_card");
                    linearLayout2.setVisibility(8);
                    AnchorPauseTipsView anchorPauseTipsView2 = this.f;
                    if (anchorPauseTipsView2 != null) {
                        anchorPauseTipsView2.setVisibility(0);
                    }
                }
                com.bytedance.android.livesdk.ak.a.a().a(new y(30));
                d();
                e();
                c();
                return;
            }
            if (valueOf != null && valueOf.intValue() == 2) {
                ViewGroup viewGroup2 = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup2, "containerView");
                if (viewGroup2.getVisibility() != 0) {
                    ViewGroup viewGroup3 = this.containerView;
                    kotlin.jvm.internal.l.b(viewGroup3, "containerView");
                    viewGroup3.setVisibility(0);
                    View view3 = this.contentView;
                    kotlin.jvm.internal.l.b(view3, "contentView");
                    LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_anchor_card, "id", "broadcast_pause_anchor_card")), LinearLayout.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(linearLayout3, "contentView.broadcast_pause_anchor_card");
                    linearLayout3.setVisibility(0);
                    AnchorPauseTipsView anchorPauseTipsView3 = this.f;
                    if (anchorPauseTipsView3 != null) {
                        anchorPauseTipsView3.setVisibility(8);
                    }
                    d();
                    e();
                }
                this.d = broadcastPauseEvent2.getD();
                if (broadcastPauseEvent2.getE() < 60) {
                    View view4 = this.contentView;
                    kotlin.jvm.internal.l.b(view4, "contentView");
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.pause_countdown_view, "id", "pause_countdown_view")), TextView.class, "com.byted.broadcast.lite");
                    Context context = this.context;
                    kotlin.jvm.internal.l.b(context, "context");
                    textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_broadcast_pause_countdown_highlight_color, "color", "ttlive_broadcast_pause_countdown_highlight_color")));
                } else {
                    View view5 = this.contentView;
                    kotlin.jvm.internal.l.b(view5, "contentView");
                    TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.pause_countdown_view, "id", "pause_countdown_view")), TextView.class, "com.byted.broadcast.lite");
                    Context context2 = this.context;
                    kotlin.jvm.internal.l.b(context2, "context");
                    textView2.setTextColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
                }
                View view6 = this.contentView;
                kotlin.jvm.internal.l.b(view6, "contentView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.pause_countdown_view, "id", "pause_countdown_view")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView3, "contentView.pause_countdown_view");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(broadcastPauseEvent2.getC(), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            if (valueOf != null && valueOf.intValue() == 3) {
                Disposable disposable = this.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                ViewGroup viewGroup4 = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup4, "containerView");
                viewGroup4.setVisibility(8);
                com.bytedance.android.livesdk.ak.a.a().a(new y(31));
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "data_keyboard_status") && (broadcastPauseEvent = (BroadcastPauseEvent) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_broadcast_pause_state"), BroadcastPauseEvent.class, "com.byted.broadcast.lite")) != null && broadcastPauseEvent.getB() == 1) {
            ViewGroup viewGroup5 = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup5, "containerView");
            if (viewGroup5.getVisibility() != 0 || this.a) {
                return;
            }
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            if (bool != null && bool.booleanValue()) {
                AnchorPauseTipsView anchorPauseTipsView4 = this.f;
                if (anchorPauseTipsView4 != null) {
                    anchorPauseTipsView4.setVisibility(8);
                    return;
                }
                return;
            }
            b();
            AnchorPauseTipsView anchorPauseTipsView5 = this.f;
            if (anchorPauseTipsView5 != null) {
                anchorPauseTipsView5.setVisibility(0);
            }
        }
    }

    private final void c() {
        HashMap hashMap = new HashMap();
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interact_function", "chat_room");
        } else if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 2)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interact_function", "audience_connect");
        } else if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 4) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 64)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interact_function", "anchor_connect");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_status", "suspend");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_suspend_reminder_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    private final void d() {
        String portraitBgImage;
        User owner;
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "contentView.pause_bg_view");
        hSImageView.setVisibility(0);
        float screenWidth = UIUtils.getScreenWidth(this.context) / UIUtils.getScreenHeight(this.context);
        SettingKey<BroadcastPauseConfig> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…BROADCAST_PAUSE_NEW_STYLE");
        BroadcastPauseConfig broadcastPauseConfig = (BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_screen_orientation", 1), Integer.class, "com.byted.broadcast.lite");
        String str = "";
        if (num != null && num.intValue() == 0 ? (portraitBgImage = broadcastPauseConfig.getHorizontalBgImage()) == null : (portraitBgImage = broadcastPauseConfig.getPortraitBgImage()) == null) {
            portraitBgImage = "";
        }
        if (this.c == LiveMode.AUDIO) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                str = room.getOwnerUserId();
                kotlin.jvm.internal.l.b(str, "it.ownerUserId");
            }
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite");
            SettingKey<com.bytedance.android.livesdk.model.e> settingKey2 = LiveSettingKeys.LIVE_AUDIO_LIVE_BG;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_AUDIO_LIVE_BG");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, com.bytedance.android.livesdk.model.e.a((com.bytedance.android.livesdk.model.e) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), com.bytedance.android.livesdk.model.e.class, "com.byted.broadcast.lite"), str), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_live_placeholder, "drawable", "ttlive_bg_audio_live_placeholder"));
            return;
        }
        if (this.a) {
            SettingKey<BroadcastPauseConfig> settingKey3 = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE;
            kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LI…BROADCAST_PAUSE_NEW_STYLE");
            if (((BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite")).getEnable()) {
                View view3 = this.contentView;
                kotlin.jvm.internal.l.b(view3, "contentView");
                com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite"), portraitBgImage);
                return;
            }
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.user.h a2 = iUserService.user().a();
            kotlin.jvm.internal.l.b(a2, "userService.user().currentUser");
            ImageModel avatarMedium = a2.getAvatarMedium();
            if (avatarMedium == null) {
                com.bytedance.android.live.base.model.user.h a3 = iUserService.user().a();
                kotlin.jvm.internal.l.b(a3, "userService.user().currentUser");
                String avatarUrl = a3.getAvatarUrl();
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(avatarUrl, CharSequence.class, "com.byted.broadcast.lite"))) {
                    List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(avatarUrl, "avatarUrl");
                    list.add(avatarUrl);
                    avatarMedium = new ImageModel((String) null, list);
                }
            }
            View view4 = this.contentView;
            kotlin.jvm.internal.l.b(view4, "contentView");
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite"), avatarMedium, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, screenWidth, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
            return;
        }
        SettingKey<BroadcastPauseConfig> settingKey4 = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE;
        kotlin.jvm.internal.l.b(settingKey4, "LiveConfigSettingKeys.LI…BROADCAST_PAUSE_NEW_STYLE");
        if (((BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite")).getEnable()) {
            View view5 = this.contentView;
            kotlin.jvm.internal.l.b(view5, "contentView");
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite"), portraitBgImage);
            return;
        }
        Room room2 = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        if (room2 == null || (owner = room2.getOwner()) == null) {
            return;
        }
        ImageModel avatarMedium2 = owner.getAvatarMedium();
        if (avatarMedium2 == null) {
            String avatarUrl2 = owner.getAvatarUrl();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(avatarUrl2, CharSequence.class, "com.byted.broadcast.lite"))) {
                List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(avatarUrl2, "avatarUrl");
                list2.add(avatarUrl2);
                avatarMedium2 = new ImageModel((String) null, list2);
            }
        }
        View view6 = this.contentView;
        kotlin.jvm.internal.l.b(view6, "contentView");
        com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.pause_bg_view, "id", "pause_bg_view")), HSImageView.class, "com.byted.broadcast.lite"), avatarMedium2, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.preCheckCast(new aj(5, screenWidth, (aj.a) null), com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"));
    }

    private final void e() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_recover_button_show", map, new Object[]{s.class, Room.class});
    }
}
