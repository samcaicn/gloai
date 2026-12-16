package com.bytedance.android.live.liveinteract.voicechat.toolbar;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.f;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.i;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarInteractSceneBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\u0004\b\u0000\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016J\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/toolbar/ToolbarInteractSceneBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "interactListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;", "mLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;Landroid/arch/lifecycle/LifecycleOwner;)V", "TIP_X_OFFSET_DP", "", "TIP_Y_OFFSET_DP", "mContext", "Landroid/content/Context;", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mIsAnchor", "", "mPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "mView", "Landroid/view/View;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "showChatGuide", "autoDispose", "Lcom/bytedance/android/live/core/rxutils/autodispose/AutoDisposeConverter;", "T", "dismissPopup", "", "onClick", v.a, "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setAlpha", "alpha", "", "showPopup", "text", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarInteractSceneBehavior implements n.b {
    private View a;
    private boolean b;
    private boolean c;
    private Context d;
    private com.bytedance.android.livesdk.popup.c e;
    private Disposable f;
    private final int g;
    private final int h;
    private Room i;
    private final i.a j;
    private final LifecycleOwner k;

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

    public ToolbarInteractSceneBehavior(i.a aVar, LifecycleOwner lifecycleOwner) {
        i.a aVar2 = (i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(aVar2, "interactListener");
        l.d(lifecycleOwner2, "mLifecycleOwner");
        this.j = aVar2;
        this.k = lifecycleOwner2;
        this.g = 1;
        this.h = -4;
    }

    public static final /* synthetic */ void a(ToolbarInteractSceneBehavior toolbarInteractSceneBehavior, Disposable disposable) {
        toolbarInteractSceneBehavior.f = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.a = view;
        this.d = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = com.bytedance.android.live.core.utils.l.a(aVar).c();
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_enter_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.i = room;
        if (room == null) {
            this.i = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.livesdk.ao.c<String> cVar = com.bytedance.android.livesdk.ao.b.gk;
        l.b(cVar, "LivePluginProperties.LIVE_START_SOURCE");
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(cVar.getValue(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(IHostAction.IBeautyValueChangeService.GENDER_FEMALE, CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.ao.c<String> cVar2 = com.bytedance.android.livesdk.ao.b.gk;
            l.b(cVar2, "LivePluginProperties.LIVE_START_SOURCE");
            cVar2.setValue("");
            this.c = true;
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }
        if (!this.c) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_INTERACT_AUDIENCE_ENABLE;
            l.b(settingKey, "LiveSettingKeys.LIVE_INTERACT_AUDIENCE_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveSettingKeys.LIVE_INT…ACT_AUDIENCE_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.b) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = com.bytedance.android.livesdk.ao.b.dE;
                l.b(cVar3, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar4 = com.bytedance.android.livesdk.ao.b.dE;
                    l.b(cVar4, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
                    cVar4.setValue(true);
                    view.post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"));
                }
            }
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.post((Runnable) ZeusTransformUtils.preCheckCast(c.a, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarInteractSceneBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarInteractSceneBehavior toolbarInteractSceneBehavior = ToolbarInteractSceneBehavior.this;
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_chat_room_guide, "string", "ttlive_chat_room_guide"));
            l.b(a, "ResUtil.getString(R.string.ttlive_chat_room_guide)");
            toolbarInteractSceneBehavior.a(a);
            ToolbarInteractSceneBehavior.a(ToolbarInteractSceneBehavior.this, ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(ToolbarInteractSceneBehavior.this.a(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.voicechat.b.a.a.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    ToolbarInteractSceneBehavior.this.b();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarInteractSceneBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarInteractSceneBehavior toolbarInteractSceneBehavior = ToolbarInteractSceneBehavior.this;
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_tips, "string", "ttlive_interact_audience_anchor_tips"));
            l.b(a, "ResUtil.getString(R.stri…act_audience_anchor_tips)");
            toolbarInteractSceneBehavior.a(a);
            ToolbarInteractSceneBehavior.a(ToolbarInteractSceneBehavior.this, ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(ToolbarInteractSceneBehavior.this.a(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.voicechat.b.a.b.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    ToolbarInteractSceneBehavior.this.b();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: ToolbarInteractSceneBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements Runnable {
        public static final c a = new c();

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "show");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a2 = e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            com.bytedance.android.live.liveinteract.api.c audioTalkService = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getAudioTalkService();
            l.b(audioTalkService, "ServiceManager.getServic…ss.java).audioTalkService");
            String b = audioTalkService.b();
            l.b(b, "ServiceManager.getServic…oTalkService.functionType");
            map.put("function_type", b);
            h.a().a("livesdk_anchor_function_icon", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        l.d(v, v.a);
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.liveinteract.api.c audioTalkService = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getAudioTalkService();
        l.b(audioTalkService, "ServiceManager.getServic…ss.java).audioTalkService");
        String b2 = audioTalkService.b();
        l.b(b2, "ServiceManager.getServic…oTalkService.functionType");
        map.put("function_type", b2);
        h.a().a("livesdk_anchor_function_icon", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        d.h().r = "live_room_show";
        if (this.j.k() == 8) {
            g s = g.CC.s();
            if (s != null) {
                s.c();
                return;
            }
            return;
        }
        this.j.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        b();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        l.b(textView, "tvTips");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.d).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        this.e = cVar;
        View view = this.a;
        if (view != null) {
            if (cVar != null) {
                cVar.a(view, 1, 0, an.a(this.g), an.a(this.h));
            }
            if (this.b) {
                UIUtils.updateLayoutMargin(findViewById, (int) (view.getX() + (view.getWidth() / 2)), -3, -3, -3);
            }
        }
    }

    public final void a(float f) {
        View view = this.a;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final <T> f<T> a() {
        f<T> a2 = com.bytedance.android.live.core.rxutils.autodispose.d.a(this.k);
        l.b(a2, "AutoDispose.bind(mLifecycleOwner)");
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.bytedance.android.livesdk.popup.c cVar = this.e;
        if (cVar == null || !cVar.i()) {
            return;
        }
        cVar.j();
    }
}
