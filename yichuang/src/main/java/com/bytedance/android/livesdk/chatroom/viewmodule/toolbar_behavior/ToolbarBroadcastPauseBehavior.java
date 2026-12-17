package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveBroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarBroadcastPauseBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarBroadcastPauseBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "onClick", "", v.a, "Landroid/view/View;", "onLoad", "view", "dataCenter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarBroadcastPauseBehavior implements n.b {
    public com.bytedance.ies.sdk.widgets.a a;
    private Context b;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarBroadcastPauseBehavior(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        c<Integer> cVar = com.bytedance.android.livesdk.ao.b.eW;
        l.b(cVar, "LivePluginProperties.BRO…CAST_PAUSE_TIMES_PER_EACH");
        SettingKey<LiveBroadcastPauseConfig> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_CONFIG_SETTING_KEY;
        l.b(settingKey, "LiveConfigSettingKeys.LI…_PAUSE_CONFIG_SETTING_KEY");
        cVar.setValue(Integer.valueOf(((LiveBroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveBroadcastPauseConfig.class, "com.byted.broadcast.lite")).b));
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    public final com.bytedance.ies.sdk.widgets.a a() {
        com.bytedance.ies.sdk.widgets.a aVar = this.a;
        if (aVar == null) {
            l.c("mDataCenter");
        }
        return aVar;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.a = aVar;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        h.a().a("livesdk_live_suspend_button_show", map, new Object[]{s.class, Room.class});
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        c<Integer> cVar = com.bytedance.android.livesdk.ao.b.eW;
        l.b(cVar, "LivePluginProperties.BRO…CAST_PAUSE_TIMES_PER_EACH");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (l.a(num.intValue(), 0) > 0) {
            com.bytedance.ies.sdk.widgets.a aVar = this.a;
            if (aVar == null) {
                l.c("mDataCenter");
            }
            Object b2 = aVar.b("data_link_state", 0);
            l.b(b2, "mDataCenter.get(WidgetCo…kControlWidget.MODE_NONE)");
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(b2, Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue == 32) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_chat_room, "string", "ttlive_broadcast_pause_error_in_chat_room"));
                return;
            }
            if (intValue == 2) {
                IService a2 = e.a(IInteractService.class);
                l.b(a2, "ServiceManager.getServic…eractService::class.java)");
                com.bytedance.android.live.liveinteract.api.e interactAudienceService = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService();
                l.b(interactAudienceService, "ServiceManager.getServic…).interactAudienceService");
                if (interactAudienceService.a()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_pk_or_interact, "string", "ttlive_broadcast_pause_error_in_pk_or_interact"));
                    return;
                }
            }
            if (intValue != 0 && intValue != 2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_pk_or_interact, "string", "ttlive_broadcast_pause_error_in_pk_or_interact"));
                return;
            }
            IService a3 = e.a(IInteractService.class);
            l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_random_pk, "string", "ttlive_broadcast_pause_error_in_random_pk"));
                return;
            }
            IService a4 = e.a(IBroadcastService.class);
            l.b(a4, "ServiceManager.getServic…dcastService::class.java)");
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a4, IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_drawing_guess, "string", "ttlive_broadcast_pause_error_in_drawing_guess"));
                return;
            }
            IService a5 = e.a(IBroadcastService.class);
            l.b(a5, "ServiceManager.getServic…dcastService::class.java)");
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a5, IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_playing_game, "string", "ttlive_broadcast_pause_error_in_playing_game"));
                return;
            }
            IService a6 = e.a(IKtvService.class);
            l.b(a6, "ServiceManager.getService(IKtvService::class.java)");
            if (((IKtvService) ZeusTransformUtils.preCheckCast(a6, IKtvService.class, "com.byted.broadcast.lite")).isInKtv()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_error_in_ktv, "string", "ttlive_broadcast_pause_error_in_ktv"));
                return;
            }
            c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.eV;
            l.b(cVar2, "LivePluginProperties.BRO…T_PAUSE_WINDOW_HINT_TIMES");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (l.a(num2.intValue(), 2) < 0) {
                new j.a(this.b, 4).a(false).b((CharSequence) ZeusTransformUtils.preCheckCast(this.b.getString(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_voluntary_pause_times_hint, "string", "ttlive_broadcast_voluntary_pause_times_hint")), CharSequence.class, "com.byted.broadcast.lite")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_live, "string", "ttlive_broadcast_pause_live"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(num), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(b.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
                c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.eV;
                l.b(cVar3, "LivePluginProperties.BRO…T_PAUSE_WINDOW_HINT_TIMES");
                cVar3.setValue(Integer.valueOf(num2.intValue() + 1));
            } else {
                c<Integer> cVar4 = com.bytedance.android.livesdk.ao.b.eW;
                l.b(cVar4, "LivePluginProperties.BRO…CAST_PAUSE_TIMES_PER_EACH");
                cVar4.setValue(Integer.valueOf(num.intValue() - 1));
                BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                broadcastPauseEvent.a(1);
                com.bytedance.ies.sdk.widgets.a aVar2 = this.a;
                if (aVar2 == null) {
                    l.c("mDataCenter");
                }
                aVar2.a("data_broadcast_pause_state", broadcastPauseEvent);
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                SettingKey<LiveBroadcastPauseConfig> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_CONFIG_SETTING_KEY;
                l.b(settingKey, "LiveConfigSettingKeys.LI…_PAUSE_CONFIG_SETTING_KEY");
                int i = ((LiveBroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveBroadcastPauseConfig.class, "com.byted.broadcast.lite")).b;
                l.b(num, "pauseTimes");
                map.put("suspend_count", String.valueOf((i - num.intValue()) + 1));
                h.a().a("livesdk_live_suspend", map, new Object[]{s.class, Room.class});
            }
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            h.a().a("livesdk_live_suspend_button_click", map2, new Object[]{s.class, Room.class});
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_voluntary_pause_times_use_out_hint, "string", "ttlive_broadcast_voluntary_pause_times_use_out_hint"));
    }

    /* compiled from: ToolbarBroadcastPauseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements DialogInterface.OnClickListener {
        final /* synthetic */ Integer b;

        a(Integer num) {
            this.b = num;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            c<Integer> cVar = com.bytedance.android.livesdk.ao.b.eW;
            l.b(cVar, "LivePluginProperties.BRO…CAST_PAUSE_TIMES_PER_EACH");
            cVar.setValue(Integer.valueOf(this.b.intValue() - 1));
            BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
            broadcastPauseEvent.a(1);
            ToolbarBroadcastPauseBehavior.this.a().a("data_broadcast_pause_state", broadcastPauseEvent);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            SettingKey<LiveBroadcastPauseConfig> settingKey = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_CONFIG_SETTING_KEY;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_PAUSE_CONFIG_SETTING_KEY");
            int i2 = ((LiveBroadcastPauseConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveBroadcastPauseConfig.class, "com.byted.broadcast.lite")).b;
            Integer num = this.b;
            l.b(num, "pauseTimes");
            map.put("suspend_count", String.valueOf((i2 - num.intValue()) + 1));
            h.a().a("livesdk_live_suspend", map, new Object[]{s.class, Room.class});
        }
    }

    /* compiled from: ToolbarBroadcastPauseBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements DialogInterface.OnClickListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }
}
