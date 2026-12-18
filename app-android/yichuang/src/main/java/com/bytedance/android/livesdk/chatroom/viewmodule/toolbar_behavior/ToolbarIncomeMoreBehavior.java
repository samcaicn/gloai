package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteSendState;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteState;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.a.c;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarDrawAndGuessBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarLiveEffectGameBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IncomeMoreRedDotCommand;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveKtvConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.au;
import com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper;
import com.bytedance.android.livesdk.d.mvvm.SubscriberHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.t;
import kotlin.u;

/* compiled from: ToolbarIncomeMoreBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 C2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001CB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014H\u0096\u0001J\u0011\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014H\u0096\u0001J\t\u0010+\u001a\u00020(H\u0096\u0001J\t\u0010,\u001a\u00020(H\u0096\u0001J\u0010\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\u0017H\u0002J\b\u0010/\u001a\u00020(H\u0002J\u0010\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020\bH\u0002J\u0012\u00102\u001a\u00020(2\b\u00103\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u00104\u001a\u00020(2\b\u00105\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u00106\u001a\u00020(2\u0006\u00107\u001a\u000208H\u0016J\u0012\u00109\u001a\u00020(2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u0018\u0010<\u001a\u00020(2\u0006\u0010.\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010=\u001a\u00020(2\u0006\u0010.\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010>\u001a\u00020(H\u0002J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120@H\u0002J\r\u0010A\u001a\u00020(*\u00020\u0014H\u0096\u0001J\r\u0010B\u001a\u00020(*\u00020\u0014H\u0096\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarIncomeMoreBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/livesdk/arch/mvvm/ISubscriberHelper;", "context", "Landroid/content/Context;", "landscape", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;ZLcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dialog", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/LiveToolbarMoreDialog;", "gameDisplayItemList", "", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "gameIconList", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$NetworkIcon;", "gameInviteCountdownDisposable", "Lio/reactivex/disposables/Disposable;", "gameInviteStateDisposable", "gameInvitingAnimLayout", "Landroid/view/View;", "gameInvitingAnimView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "gameInvitingCountdownView", "Landroid/widget/TextView;", "gameInvitingTips", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "gameItemList", "iv", "Landroid/widget/ImageView;", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "mDisposable", "redDot", "rootView", "showGameList", "addLifetimeTasks", "", "d", "addStateTasks", "clearLifetimeTasks", "clearStateTasks", "initGameInviteAnim", "view", "loadGameIcons", "logGameEntranceClick", "hasGuide", "onChanged", "t", "onClick", v.a, "onCommand", IHostShare.ShareType.COMMAND, "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onEvent", "event", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenInComeMoreEvent;", "onLoad", "onUnload", "updateDot", "updateSupportedGameList", "", "bindLifetime", "bindState", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarIncomeMoreBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b, ISubscriberHelper {
    public static final a a = new a(null);
    private final z b;
    private View c;
    private View d;
    private ImageView e;
    private View f;
    private HSImageView g;
    private TextView h;
    private LiveMode i;
    private final List<ExtendedToolbarButton.NetworkIcon> j;
    private final List<k> k;
    private final List<k> l;
    private boolean m;
    private Disposable n;
    private Disposable o;
    private com.bytedance.android.live.core.widget.a.c p;
    private Disposable q;
    private Context r;
    private com.bytedance.ies.sdk.widgets.a s;
    private final /* synthetic */ SubscriberHelper t;

    public void a() {
        this.t.a();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper
    public void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "d");
        this.t.a(disposable2);
    }

    public void b(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$bindLifetime");
        this.t.b(disposable2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarIncomeMoreBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<j> {
        final /* synthetic */ View b;

        b(View view) {
            this.b = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((j) ZeusTransformUtils.preCheckCast(obj, j.class, "com.byted.broadcast.lite"));
        }

        public final void a(j jVar) {
            j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(jVar2, i.class)) {
                com.bytedance.android.live.core.widget.a.c cVar = ToolbarIncomeMoreBehavior.this.p;
                if (cVar != null && cVar.isShowing()) {
                    cVar.f();
                }
                View view = ToolbarIncomeMoreBehavior.this.f;
                if (view != null) {
                    view.setVisibility(8);
                }
                HSImageView hSImageView = ToolbarIncomeMoreBehavior.this.g;
                if (hSImageView != null) {
                    hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
                }
                Disposable disposable = ToolbarIncomeMoreBehavior.this.o;
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            }
            if (((i) ZeusTransformUtils.preCheckCast(jVar2, i.class, "com.byted.broadcast.lite")).b().c() != 4) {
                return;
            }
            View view2 = ToolbarIncomeMoreBehavior.this.f;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ToolbarIncomeMoreBehavior.a(ToolbarIncomeMoreBehavior.this, ((i) ZeusTransformUtils.preCheckCast(jVar2, i.class, "com.byted.broadcast.lite")).a().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Integer>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.t.b.1
                public /* synthetic */ void accept(Object obj) {
                    a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
                }

                public final void a(Integer num) {
                    TextView textView = ToolbarIncomeMoreBehavior.this.h;
                    if (textView != null) {
                        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarIncomeMoreBehavior.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_toolbar_anim_countdown, "string", "ttlive_game_invite_toolbar_anim_countdown"), num), CharSequence.class, "com.byted.broadcast.lite"));
                    }
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
            HSImageView hSImageView2 = ToolbarIncomeMoreBehavior.this.g;
            if (hSImageView2 != null) {
                com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a("http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_game_inviting_toolbar_anim.webp").c(true), e.class, "com.byted.broadcast.lite")).j();
                l.b(j, "Fresco.newDraweeControll…                 .build()");
                hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
            if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarIncomeMoreBehavior.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
                ToolbarIncomeMoreBehavior toolbarIncomeMoreBehavior = ToolbarIncomeMoreBehavior.this;
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(toolbarIncomeMoreBehavior.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
                c.a f = new c.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).f(true);
                String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarIncomeMoreBehavior.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_game_invite_toolbar_waiting_tips, "string", "ttlive_game_invite_toolbar_waiting_tips"));
                l.b(string, "context.getString(R.stri…ite_toolbar_waiting_tips)");
                toolbarIncomeMoreBehavior.p = glide.b(string).b(3000L).e(false).d(false).F();
                com.bytedance.android.live.core.widget.a.c cVar2 = ToolbarIncomeMoreBehavior.this.p;
                if (cVar2 != null) {
                    cVar2.b();
                    cVar2.a(this.b, 48, true);
                }
            }
        }
    }

    /* compiled from: ToolbarIncomeMoreBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "kotlin.jvm.PlatformType", "accept", "(Lkotlin/Unit;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.t$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<ab> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
        }

        public final void a(ab abVar) {
            ToolbarIncomeMoreBehavior.this.b();
        }
    }

    /* compiled from: ToolbarIncomeMoreBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/OpenInComeMoreEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.t$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.browser.jsbridge.event.j> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.browser.jsbridge.event.j) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.browser.jsbridge.event.j.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.browser.jsbridge.event.j jVar) {
            ToolbarIncomeMoreBehavior.this.a(jVar);
        }
    }

    public ToolbarIncomeMoreBehavior(Context context, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
        z zVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        this.t = new SubscriberHelper();
        this.r = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.s = aVar;
        List<ExtendedToolbarButton.NetworkIcon> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.j = list;
        this.k = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.l = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        list2.clear();
        Object b2 = this.s.b("data_live_mode", LiveMode.VIDEO);
        l.b(b2, "dataCenter.get(WidgetCon…IVE_MODE, LiveMode.VIDEO)");
        this.i = (LiveMode) ZeusTransformUtils.preCheckCast(b2, LiveMode.class, "com.byted.broadcast.lite");
        boolean c2 = com.bytedance.android.live.core.utils.l.a(this.s).c();
        if (com.bytedance.android.live.core.utils.l.c(this.s) || com.bytedance.android.live.core.utils.l.d(this.s)) {
            this.m = true;
            zVar = new z(this.r, list2, list, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_more_dialog_title_interactive, "string", "ttlive_broadcast_more_dialog_title_interactive")), z, true, this.i);
        } else if (com.bytedance.android.live.core.utils.l.e(this.s)) {
            this.m = true;
            zVar = new z(this.r, list2, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_more_dialog_title_interactive, "string", "ttlive_broadcast_more_dialog_title_interactive")), z, true, this.i);
        } else if (com.bytedance.android.live.core.utils.l.f(this.s)) {
            this.m = true;
            zVar = new z(this.r, list2, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_more_dialog_title_interactive, "string", "ttlive_broadcast_more_dialog_title_interactive")), z, true, this.i);
        } else {
            SettingKey<au> settingKey = LiveConfigSettingKeys.LIVE_VOTE_CONFIG;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_VOTE_CONFIG");
            if (((au) ZeusTransformUtils.preCheckCast(settingKey.getValue(), au.class, "com.byted.broadcast.lite")).a > 0) {
                list2.add(ToolbarButton.VOTE);
            }
            if (this.i != LiveMode.AUDIO && this.i != LiveMode.SCREEN_RECORD) {
                list2.add(ToolbarButton.DOUYIN_GAME);
            }
            list2.add(ToolbarButton.LOTTERY);
            LiveMode liveMode = this.i;
            LiveMode liveMode2 = LiveMode.SCREEN_RECORD;
            if (c2 && this.i != LiveMode.SCREEN_RECORD) {
                if (this.i == LiveMode.AUDIO) {
                    SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_AUDIO_SCENE_KTV_ENABLED;
                    l.b(settingKey2, "LiveSettingKeys.LIVE_AUDIO_SCENE_KTV_ENABLED");
                    if (l.a(((Number) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 0) > 0) {
                        list2.add(ToolbarButton.KTV);
                    }
                } else {
                    SettingKey<LiveKtvConfig> settingKey3 = LiveConfigSettingKeys.LIVE_KTV_CONFIG;
                    l.b(settingKey3, "LiveConfigSettingKeys.LIVE_KTV_CONFIG");
                    if (((LiveKtvConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveKtvConfig.class, "com.byted.broadcast.lite")).getA() > 0) {
                        list2.add(ToolbarButton.KTV);
                    }
                }
            }
            zVar = new z(this.r, list2, z);
        }
        this.b = zVar;
        zVar.a(this.s);
    }

    public static final /* synthetic */ void a(ToolbarIncomeMoreBehavior toolbarIncomeMoreBehavior, Disposable disposable) {
        toolbarIncomeMoreBehavior.o = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ToolbarIncomeMoreBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarIncomeMoreBehavior$Companion;", "", "()V", "GAME_INVITING_ANIM_URL", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.t$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.s = aVar;
        this.c = view;
        al.b().a(ToolbarButton.DOUYIN_GAME, (n.b) ZeusTransformUtils.preCheckCast(new ToolbarLiveEffectGameBehavior(this.r, false, null), n.b.class, "com.byted.broadcast.lite"));
        al.b().a(ToolbarButton.DRAW_AND_GUESS, (n.b) ZeusTransformUtils.preCheckCast(new ToolbarDrawAndGuessBehavior(null), n.b.class, "com.byted.broadcast.lite"));
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot"));
        l.b(findViewById, "view.findViewById(R.id.view_red_dot)");
        this.d = findViewById;
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.game_icon, "id", "game_icon"));
        l.b(findViewById2, "view.findViewById(R.id.game_icon)");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.utils.l.c(aVar) || com.bytedance.android.live.core.utils.l.d(aVar) || com.bytedance.android.live.core.utils.l.e(aVar) || com.bytedance.android.live.core.utils.l.f(aVar)) {
            ImageView imageView = this.e;
            if (imageView == null) {
                l.c("iv");
            }
            imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interactive_more, "drawable", "ttlive_ic_interactive_more"));
        } else {
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                l.c("iv");
            }
            imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_game, "drawable", "ttlive_ic_broadcast_game"));
        }
        aVar.a("cmd_update_income_dot", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("cmd_hide_other_toolbar", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        if (this.m) {
            c();
            aVar.a("data_broadcast_game_list", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            a(view);
        }
        Disposable subscribe = this.b.b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "dialog.updateRedDotEvent.subscribe { updateDot() }");
        b(subscribe);
        this.q = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.j.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        a();
        Disposable disposable3 = this.q;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    private final void a(View view) {
        this.f = view.findViewById(ZeusTransformUtils.mapRes(R.id.game_inviting_layout, "id", "game_inviting_layout"));
        this.g = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.game_inviting_anim, "id", "game_inviting_anim")), HSImageView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.game_inviting_countdown, "id", "game_inviting_countdown")), TextView.class, "com.byted.broadcast.lite");
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.n = ((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).gameInviteStateChange().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(view), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02f6, code lost:
    
        if (((com.bytedance.android.live.liveinteract.api.IInteractService) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, com.bytedance.android.live.liveinteract.api.IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji() == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r17.i != com.bytedance.android.livesdkapi.depend.model.live.LiveMode.AUDIO) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x036e, code lost:
    
        if (r17.i != com.bytedance.android.livesdkapi.depend.model.live.LiveMode.AUDIO) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0370, code lost:
    
        r1 = r17.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0372, code lost:
    
        if (r1 != null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0374, code lost:
    
        kotlin.jvm.internal.l.c("redDot");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0377, code lost:
    
        r1.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0095, code lost:
    
        if (((com.bytedance.android.livesdk.config.au) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1.getValue(), com.bytedance.android.livesdk.config.au.class, "com.byted.broadcast.lite")).a <= 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d0, code lost:
    
        if (((com.bytedance.android.livesdk.config.LiveKtvConfig) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1.getValue(), com.bytedance.android.livesdk.config.LiveKtvConfig.class, "com.byted.broadcast.lite")).getA() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0156, code lost:
    
        if (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarGameRedDotManager.a((java.util.List<java.lang.String>) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, java.util.List.class, "com.byted.broadcast.lite")) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01de, code lost:
    
        if (((com.bytedance.android.livesdk.config.au) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1.getValue(), com.bytedance.android.livesdk.config.au.class, "com.byted.broadcast.lite")).a <= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0267, code lost:
    
        if (((com.bytedance.android.livesdk.config.LiveKtvConfig) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1.getValue(), com.bytedance.android.livesdk.config.LiveKtvConfig.class, "com.byted.broadcast.lite")).getA() <= 0) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarIncomeMoreBehavior.b():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        boolean z = false;
        if (this.m && ((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).isInGameInviting()) {
            ((q) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(q.class), q.class, "com.byted.broadcast.lite")).showGameInviteDialog(false);
            return;
        }
        Object e = this.s.e("cmd_hide_other_toolbar");
        if (e == null) {
            e = false;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(e, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar = com.bytedance.android.livesdk.ao.b.ae;
        l.b(cVar, "LivePluginProperties.LIVE_PROMPT_GAME");
        String str = (String) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(cVar.getValue(), kotlin.n.class, "com.byted.broadcast.lite")).b(), String.class, "com.byted.broadcast.lite");
        if ((str != null ? kotlin.e.n.d(str) : null) != null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar2 = com.bytedance.android.livesdk.ao.b.ae;
            l.b(cVar2, "LivePluginProperties.LIVE_PROMPT_GAME");
            Object b2 = ((kotlin.n) ZeusTransformUtils.preCheckCast(cVar2.getValue(), kotlin.n.class, "com.byted.broadcast.lite")).b();
            l.b(b2, "LivePluginProperties.LIVE_PROMPT_GAME.value.second");
            if (currentTimeMillis - Long.parseLong((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite")) < 5000) {
                z = true;
            }
        }
        a(z);
        this.s.a("cmd_interact_game_dialog_click", new Object());
        if (!this.b.isShowing()) {
            if (this.m) {
                this.b.a(d());
                this.s.a("cmd_refetch_broadcast_game_list", new Object());
            }
            if (z) {
                this.b.a();
            } else {
                this.b.show();
            }
        }
        com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar3 = com.bytedance.android.livesdk.ao.b.ae;
        l.b(cVar3, "LivePluginProperties.LIVE_PROMPT_GAME");
        cVar3.setValue(t.a(true, String.valueOf(System.currentTimeMillis())));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (l.a(dVar != null ? dVar.a() : null, "cmd_update_income_dot")) {
            b();
            return;
        }
        if (!l.a(dVar != null ? dVar.a() : null, "cmd_hide_other_toolbar")) {
            if (l.a(dVar != null ? dVar.a() : null, "cmd_broadcast_game_finish")) {
                this.s.a("cmd_hide_other_toolbar", false);
                return;
            }
            if (l.a(dVar != null ? dVar.a() : null, "data_broadcast_game_list")) {
                c();
                return;
            }
            return;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite");
        if (bool == null) {
            bool = false;
        }
        l.b(bool, "t.getData(false) ?: false");
        if (bool.booleanValue()) {
            ImageView imageView = this.e;
            if (imageView == null) {
                l.c("iv");
            }
            imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_game_close, "drawable", "ttlive_ic_game_close"));
            View view = this.d;
            if (view == null) {
                l.c("redDot");
            }
            view.setVisibility(4);
            return;
        }
        if (com.bytedance.android.live.core.utils.l.c(this.s) || com.bytedance.android.live.core.utils.l.d(this.s) || com.bytedance.android.live.core.utils.l.e(this.s)) {
            ImageView imageView2 = this.e;
            if (imageView2 == null) {
                l.c("iv");
            }
            imageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interactive_more, "drawable", "ttlive_ic_interactive_more"));
        } else {
            ImageView imageView3 = this.e;
            if (imageView3 == null) {
                l.c("iv");
            }
            imageView3.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_broadcast_game, "drawable", "ttlive_ic_broadcast_game"));
        }
        b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        l.d(aVar, IHostShare.ShareType.COMMAND);
        if (!ZeusTransformUtils.instanceOf(aVar, IncomeMoreRedDotCommand.class) || ((Boolean) ZeusTransformUtils.preCheckCast(this.s.b("cmd_hide_other_toolbar", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.browser.jsbridge.event.j jVar) {
        if (jVar != null) {
            View view = this.c;
            if (view == null) {
                l.c("rootView");
            }
            view.performClick();
            this.b.b(jVar.a());
        }
    }

    private final void c() {
        boolean z = true;
        boolean z2 = !((Collection) ZeusTransformUtils.preCheckCast(this.l, Collection.class, "com.byted.broadcast.lite")).isEmpty();
        this.l.clear();
        List list = (List) ZeusTransformUtils.preCheckCast(this.s.b("data_broadcast_game_list", (Object) null), List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if (collection != null && !collection.isEmpty()) {
            z = false;
        }
        if (!z) {
            this.l.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        }
        if (z2) {
            return;
        }
        d();
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0206, code lost:
    
        if (((com.bytedance.android.livesdk.config.LiveKtvConfig) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4.getValue(), com.bytedance.android.livesdk.config.LiveKtvConfig.class, "com.byted.broadcast.lite")).getA() > 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0232, code lost:
    
        if (((com.bytedance.android.livesdk.config.au) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4.getValue(), com.bytedance.android.livesdk.config.au.class, "com.byted.broadcast.lite")).a > 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0276, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r20.s.b("data_room_audio_comment_anchor_show", false), java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x029f, code lost:
    
        if (r1 != false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon> d() {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarIncomeMoreBehavior.d():java.util.List");
    }

    private final void a(boolean z) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.s.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
        l.b(num, "linkState");
        String str = (com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 4) && com.bytedance.android.live.linkpk.c.h().N == 0) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE;
        h a2 = h.a();
        kotlin.n[] nVarArr = new kotlin.n[2];
        nVarArr[0] = t.a("guide_type", z ? "yes" : "no");
        nVarArr[1] = t.a("is_pk", str);
        a2.a("livesdk_interacticon_click", ak.a(nVarArr), new Object[]{Room.class});
    }
}
