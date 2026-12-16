package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.a.c;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LiveBroadcastToolbarWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0017H\u0014J\u0016\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0002J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001f\u0010\"\u001a\u00020\u00122\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020\u0012H\u0014J\b\u0010)\u001a\u00020\u0012H\u0002J\b\u0010*\u001a\u00020\u0012H\u0002J\b\u0010+\u001a\u00020\u0012H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveBroadcastToolbarWidget;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveToolbarWidget;", "()V", "featureShadow", "Landroid/view/View;", "leftActionContainer", "Landroid/view/ViewGroup;", "liveBubbleView", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "unfoldedLeftList", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "configToView", "layoutInflater", "Landroid/view/LayoutInflater;", "config", "root", "configToolbarViews", "", "getLayoutId", "", "handleClickStateOnPause", "pause", "", "hideOtherView", "hideOther", "initUnfoldedList", "list", "logGameGuideShow", "moveMoreButtonToLeft", "moveMoreButtonToRight", "onChanged", "kvData", "Lcom/bytedance/ies/sdk/widgets/KVData;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onUnload", "removeButtonsFromContainer", "showEyesWinkBubble", "showGamePromptBubble", "showResolutionBubble", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBroadcastToolbarWidget extends LiveToolbarWidget {
    private final List<ToolbarButton> i = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private ViewGroup j;
    private View k;
    private com.bytedance.android.live.core.widget.a.c l;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_toolbar_broadcast, "layout", "ttlive_view_live_toolbar_broadcast");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void a(Object[] objArr) {
        super.a(objArr);
        this.j = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.action_left_container, "id", "action_left_container")), ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.feature_enable_shadow, "id", "feature_enable_shadow"));
        this.k = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(a.a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        if (kotlin.jvm.internal.l.a(((com.bytedance.android.live.broadcast.api.game.interactgame.q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.q.class), com.bytedance.android.live.broadcast.api.game.interactgame.q.class, "com.byted.broadcast.lite")).getEnterFrom(), "D3") && com.bytedance.android.live.core.utils.l.c(this.dataCenter)) {
            j();
            ((com.bytedance.android.live.broadcast.api.game.interactgame.q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.q.class), com.bytedance.android.live.broadcast.api.game.interactgame.q.class, "com.byted.broadcast.lite")).setEnterFrom("");
        } else {
            f();
        }
        this.dataCenter.a("cmd_interact_game_dialog_click", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveBroadcastToolbarWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_voluntary_pause_feature_enable_toast, "string", "ttlive_broadcast_voluntary_pause_feature_enable_toast"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void a_() {
        this.i.clear();
        super.a_();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void a(List<ToolbarButton> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "list");
        if (com.bytedance.android.live.core.utils.l.c(this.dataCenter) || com.bytedance.android.live.core.utils.l.d(this.dataCenter) || com.bytedance.android.live.core.utils.l.e(this.dataCenter) || com.bytedance.android.live.core.utils.l.f(this.dataCenter)) {
            list2.clear();
            IBroadcastToolbarConfig f = com.bytedance.android.livesdk.al.h.k().f();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            list2.addAll((Collection) ZeusTransformUtils.preCheckCast(f.b(aVar), Collection.class, "com.byted.broadcast.lite"));
            this.i.clear();
            List<ToolbarButton> list3 = this.i;
            IBroadcastToolbarConfig f2 = com.bytedance.android.livesdk.al.h.k().f();
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            list3.addAll((Collection) ZeusTransformUtils.preCheckCast(f2.a(aVar2), Collection.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void b() {
        super.b();
        LayoutInflater from = LayoutInflater.from(this.context);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
            View a2 = a(from, toolbarButton, this.j);
            ExtendedToolbarButton.LocalIcon a3 = ExtendedToolbarButton.a.a(toolbarButton);
            Map<ExtendedToolbarButton, View> map = this.d;
            kotlin.jvm.internal.l.b(map, "mViewMap");
            map.put(a3, a2);
            ViewParent parent = a2.getParent();
            if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(a2);
            }
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.addView(a2);
            }
            this.e.a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(a3, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), a2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public View a(LayoutInflater layoutInflater, ToolbarButton toolbarButton, ViewGroup viewGroup) {
        View view = (View) ZeusTransformUtils.preCheckCast(this.c.get(toolbarButton), View.class, "com.byted.broadcast.lite");
        if (view == null) {
            if (layoutInflater != null) {
                view = ZeusTransformUtils.inflate(layoutInflater, toolbarButton != null ? toolbarButton.getBroadcastLayoutId() : 0, viewGroup, false, "com.byted.broadcast.lite");
            } else {
                view = null;
            }
            if (toolbarButton != null && toolbarButton.getBroadcastLayoutId() == LiveToolbarWidget.a) {
                Map<ToolbarButton, View> map = this.c;
                kotlin.jvm.internal.l.b(map, "mCachedViewMap");
                map.put(toolbarButton, view);
            }
        }
        if (toolbarButton != null && toolbarButton.getBroadcastLayoutId() == LiveToolbarWidget.a) {
            View findViewById = view != null ? view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")) : null;
            if (ZeusTransformUtils.instanceOf(findViewById, ImageView.class)) {
                ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setImageResource(toolbarButton.getBroadcastDrawableUnfolded());
            } else if (findViewById != null) {
                findViewById.setBackgroundResource(toolbarButton.getBroadcastDrawableUnfolded());
            }
        }
        if (view != null) {
            view.setTag(toolbarButton);
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        return view;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void c() {
        super.c();
        Iterator<ToolbarButton> it = this.i.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton.LocalIcon a2 = ExtendedToolbarButton.a.a((ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite"));
            View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(a2), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                ViewGroup viewGroup = this.j;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                this.e.b((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(a2, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), view);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        com.bytedance.android.live.core.widget.a.c cVar;
        super.a(dVar);
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode == -2135400523) {
            if (a2.equals("data_broadcast_pause_state")) {
                BroadcastPauseEvent broadcastPauseEvent = dVar != null ? (BroadcastPauseEvent) ZeusTransformUtils.preCheckCast(dVar.b(), BroadcastPauseEvent.class, "com.byted.broadcast.lite") : null;
                if ((broadcastPauseEvent != null && broadcastPauseEvent.getB() == 1) || (broadcastPauseEvent != null && broadcastPauseEvent.getB() == 2)) {
                    b(true);
                    return;
                } else {
                    if (broadcastPauseEvent == null || broadcastPauseEvent.getB() != 3) {
                        return;
                    }
                    b(false);
                    return;
                }
            }
            return;
        }
        if (hashCode == -1825241254 && a2.equals("cmd_interact_game_dialog_click") && (cVar = this.l) != null) {
            cVar.a();
        }
    }

    private final void b(boolean z) {
        if (this.f && this.isViewValid) {
            if (z) {
                UIUtils.setViewVisibility(this.k, 0);
            } else {
                UIUtils.setViewVisibility(this.k, 8);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public void a(boolean z) {
        List<ToolbarButton> list = this.b;
        kotlin.jvm.internal.l.b(list, "mUnfoldedList");
        a(z, kotlin.collections.s.b((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")));
        if (z) {
            d();
        } else {
            e();
        }
    }

    private final void d() {
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(ToolbarButton.MORE.extended()), View.class, "com.byted.broadcast.lite");
        if (kotlin.jvm.internal.l.a(view != null ? view.getParent() : null, this.g)) {
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            this.g.removeView(view);
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.addView(view, layoutParams);
            }
        }
    }

    private final void e() {
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(ToolbarButton.MORE.extended()), View.class, "com.byted.broadcast.lite");
        if (kotlin.jvm.internal.l.a(view != null ? view.getParent() : null, this.j)) {
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            ViewGroup viewGroup = this.j;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            this.g.addView(view, layoutParams);
        }
    }

    private final void f() {
        try {
            com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar = com.bytedance.android.livesdk.ao.b.ae;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PROMPT_GAME");
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(cVar.getValue(), kotlin.n.class, "com.byted.broadcast.lite")).a(), Boolean.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar2 = com.bytedance.android.livesdk.ao.b.ae;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_PROMPT_GAME");
            Object b2 = ((kotlin.n) ZeusTransformUtils.preCheckCast(cVar2.getValue(), kotlin.n.class, "com.byted.broadcast.lite")).b();
            kotlin.jvm.internal.l.b(b2, "LivePluginProperties.LIVE_PROMPT_GAME.value.second");
            long parseLong = Long.parseLong((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.af;
            kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_PROMPT_GAME_COUNT");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && isViewValid() && com.bytedance.android.live.core.utils.l.c(this.dataCenter)) {
                kotlin.jvm.internal.l.b(bool, "hasConsumed");
                if (!bool.booleanValue() && System.currentTimeMillis() - parseLong >= 86400000 && kotlin.jvm.internal.l.a(num.intValue(), 3) <= 0) {
                    View view = this.contentView;
                    Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(new c(num), Runnable.class, "com.byted.broadcast.lite");
                    SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PROMPT_GAME_TIPS_WAIT_SECONDS;
                    kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…PT_GAME_TIPS_WAIT_SECONDS");
                    view.postDelayed(runnable, ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).longValue() * 1000);
                }
            }
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("PreviewBeautyWidget", "showGamePromptBubble e " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastToolbarWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ Integer b;

        c(Integer num) {
            this.b = num;
        }

        @Override // java.lang.Runnable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void run() {
            if (!((com.bytedance.android.live.broadcast.api.game.interactgame.q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.q.class), com.bytedance.android.live.broadcast.api.game.interactgame.q.class, "com.byted.broadcast.lite")).isPlayingGame() && LiveBroadcastToolbarWidget.this.isViewValid()) {
                com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.af;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PROMPT_GAME_COUNT");
                cVar.setValue(Integer.valueOf(this.b.intValue() + 1));
                com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar2 = com.bytedance.android.livesdk.ao.b.ae;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_PROMPT_GAME");
                cVar2.setValue(kotlin.t.a(false, String.valueOf(System.currentTimeMillis())));
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveBroadcastToolbarWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
                }
                c.a f = new c.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).f(true);
                SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PROMPT_GAME_TIPS;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ROADCAST_PROMPT_GAME_TIPS");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…ST_PROMPT_GAME_TIPS.value");
                com.bytedance.android.live.core.widget.a.c F = f.b((String) ZeusTransformUtils.preCheckCast(value, String.class, "com.byted.broadcast.lite")).b(5000L).e(false).d(false).F();
                F.b();
                F.a((View) ZeusTransformUtils.preCheckCast(LiveBroadcastToolbarWidget.this.d.get(new ExtendedToolbarButton.LocalIcon(ToolbarButton.INCOME_MORE)), View.class, "com.byted.broadcast.lite"), 48, true);
                LiveBroadcastToolbarWidget.this.k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBroadcastToolbarWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LiveBroadcastToolbarWidget.this.isViewValid()) {
                LiveBroadcastToolbarWidget liveBroadcastToolbarWidget = LiveBroadcastToolbarWidget.this;
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveBroadcastToolbarWidget.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new kotlin.u("null cannot be cast to non-null type android.app.Activity");
                }
                c.a f = new c.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).f(true);
                String a = com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_guide_to_play_eye_wink, "string", "ttlive_guide_to_play_eye_wink"));
                kotlin.jvm.internal.l.b(a, "ResUtil.getString(R.stri…e_guide_to_play_eye_wink)");
                liveBroadcastToolbarWidget.l = f.b(a).b(500000000L).e(false).d(false).F();
                com.bytedance.android.live.core.widget.a.c cVar = LiveBroadcastToolbarWidget.this.l;
                if (cVar != null) {
                    cVar.b();
                    cVar.a((View) ZeusTransformUtils.preCheckCast(LiveBroadcastToolbarWidget.this.d.get(new ExtendedToolbarButton.LocalIcon(ToolbarButton.INCOME_MORE)), View.class, "com.byted.broadcast.lite"), 48, true);
                    LiveBroadcastToolbarWidget.this.k();
                }
            }
        }
    }

    private final void j() {
        this.contentView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_game_guide_show", new Object[]{Room.class});
    }
}
