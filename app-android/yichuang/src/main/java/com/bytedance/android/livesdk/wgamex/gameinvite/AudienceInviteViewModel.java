package com.bytedance.android.livesdk.wgamex.gameinvite;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdk.wgamex.logger.WGameXLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.ss.android.common.util.ToolUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: GameInviteViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 @2\u00020\u0001:\u0001@B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u000204J(\u00106\u001a\u0002042\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u00107\u001a\u0002042\u0006\u00108\u001a\u000209J\b\u0010:\u001a\u000204H\u0014J\u0006\u0010;\u001a\u000204J\u001a\u0010<\u001a\u00020#2\b\u0010=\u001a\u0004\u0018\u00010\u001c2\b\u0010(\u001a\u0004\u0018\u00010)J\f\u0010>\u001a\u000209*\u00020?H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R!\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b0\u00101¨\u0006A"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "activity", "Landroid/content/Context;", "getActivity", "()Landroid/content/Context;", "setActivity", "(Landroid/content/Context;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "gameConfig", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;", "getGameConfig", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;", "setGameConfig", "(Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;)V", "gameId", "", "getGameId", "()J", "setGameId", "(J)V", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "getInviteItem", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "setInviteItem", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;)V", "state", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "getState", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "state$delegate", "Lkotlin/Lazy;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "getSwitch", "()Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "setSwitch", "(Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;)V", "viewModelTasks", "Lio/reactivex/disposables/CompositeDisposable;", "getViewModelTasks", "()Lio/reactivex/disposables/CompositeDisposable;", "viewModelTasks$delegate", "accept", "", "ignore", "init", "jump2Game", "report", "", "onCleared", "reset", "updateState", "gameInvite", "bindViewModel", "Lio/reactivex/disposables/Disposable;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudienceInviteViewModel extends ViewModel {
    public static final a a = new a(null);
    private long b;
    private k c;
    private au.a d;
    private com.bytedance.ies.sdk.widgets.a e;
    private Context f;
    private au.b g;
    private final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final CompositeDisposable h() {
        return (CompositeDisposable) ZeusTransformUtils.preCheckCast(this.h.a(), CompositeDisposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final com.bytedance.ies.sdk.widgets.e<Integer> d() {
        return (com.bytedance.ies.sdk.widgets.e) ZeusTransformUtils.preCheckCast(this.i.a(), com.bytedance.ies.sdk.widgets.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: a, reason: from getter */
    public final k getC() {
        return this.c;
    }

    /* renamed from: b, reason: from getter */
    public final au.a getD() {
        return this.d;
    }

    /* renamed from: getActivity, reason: from getter */
    public final Context getF() {
        return this.f;
    }

    /* renamed from: c, reason: from getter */
    public final au.b getG() {
        return this.g;
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lio/reactivex/disposables/CompositeDisposable;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<CompositeDisposable> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompositeDisposable invoke() {
            return new CompositeDisposable();
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel$Companion;", "", "()V", "AUDIENCE_STATE_ACCEPT", "", "AUDIENCE_STATE_DISABLE", "AUDIENCE_STATE_END", "AUDIENCE_STATE_HIDE", "AUDIENCE_STATE_INVITING", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<com.bytedance.ies.sdk.widgets.e<Integer>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.sdk.widgets.e<Integer> invoke() {
            com.bytedance.ies.sdk.widgets.e<Integer> eVar = new com.bytedance.ies.sdk.widgets.e<>();
            eVar.setValue(0);
            return eVar;
        }
    }

    public final int a(au.a aVar, au.b bVar) {
        Integer valueOf = bVar != null ? Integer.valueOf(bVar.e) : null;
        int i = 0;
        if (valueOf != null && valueOf.intValue() == 1) {
            if (aVar != null) {
                if (aVar.g == 2) {
                    this.d = aVar;
                    i = 1;
                } else if (aVar.g == 3) {
                    i = 3;
                }
            }
        } else if ((valueOf == null || valueOf.intValue() != 0) && valueOf != null && valueOf.intValue() == 2) {
            this.d = aVar;
            i = 4;
        }
        this.g = bVar;
        d().setValue(Integer.valueOf(i));
        return i;
    }

    public final void a(long j, k kVar, com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        kotlin.jvm.internal.l.d(context2, "activity");
        this.b = j;
        this.c = kVar;
        this.e = aVar;
        this.f = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void e() {
        Room room;
        au.a aVar = this.d;
        if (aVar != null) {
            d().setValue(2);
            Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).accept(aVar.h, aVar.a).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe(com.bytedance.android.live.core.rxutils.j.c(), com.bytedance.android.live.core.rxutils.j.b());
            kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…xUtil.getNoOpThrowable())");
            a(subscribe);
            a(true);
            com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
            if (aVar2 == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            WGameXLogger.a.a(room, this.g, this.d);
            WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
            boolean z = aVar.c == 2;
            au.b bVar = this.g;
            long j = bVar != null ? bVar.a : 0L;
            String str = aVar.a;
            kotlin.jvm.internal.l.b(str, "it.id");
            wGameXInviteMonitor.a(z, 201, j, str, room.getId(), this.b, this.g != null ? r3.d : 0);
        }
    }

    public final void f() {
        Room room;
        au.a aVar = this.d;
        if (aVar != null) {
            Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ignore(aVar.h, aVar.a).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe(com.bytedance.android.live.core.rxutils.j.c(), com.bytedance.android.live.core.rxutils.j.b());
            kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…xUtil.getNoOpThrowable())");
            a(subscribe);
            com.bytedance.ies.sdk.widgets.a aVar2 = this.e;
            if (aVar2 == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
            boolean z = aVar.c == 2;
            au.b bVar = this.g;
            long j = bVar != null ? bVar.a : 0L;
            String str = aVar.a;
            kotlin.jvm.internal.l.b(str, "it.id");
            wGameXInviteMonitor.a(z, 202, j, str, room.getId(), this.b, this.g != null ? r1.d : 0);
        }
    }

    public final void a(boolean z) {
        au.d dVar;
        String str;
        com.bytedance.ies.sdk.widgets.a aVar;
        Room room;
        com.bytedance.ies.sdk.widgets.a aVar2;
        Room room2;
        com.bytedance.ies.sdk.widgets.a aVar3;
        Room room3;
        au.c cVar;
        Room room4;
        User owner;
        au.b bVar = this.g;
        if (bVar == null || (dVar = bVar.h) == null || (str = dVar.a) == null) {
            return;
        }
        try {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            com.bytedance.ies.sdk.widgets.a aVar4 = this.e;
            User user = aVar4 != null ? (User) ZeusTransformUtils.preCheckCast(aVar4.b("data_user_in_room", (String) null), User.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            String nickName = user != null ? user.getNickName() : null;
            com.bytedance.ies.sdk.widgets.a aVar5 = this.e;
            String nickName2 = (aVar5 == null || (room4 = (Room) ZeusTransformUtils.preCheckCast(aVar5.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (owner = room4.getOwner()) == null) ? null : owner.getNickName();
            buildUpon.appendQueryParameter("audience", nickName);
            buildUpon.appendQueryParameter("anchor", nickName2);
            Intent intent = new Intent("android.intent.action.VIEW", buildUpon.build());
            intent.addFlags(268435456);
            Context context = this.f;
            if (context != null) {
                if (!ToolUtils.isInstalledApp(context, intent)) {
                    Logger.e("AudienceInviteViewModel", "jump2Game app not install");
                    if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                        Logger.e("AudienceInviteViewModel", "jump2Game handleScheme , context is not activity");
                    }
                    com.bytedance.android.livesdk.schema.interfaces.b actionHandler = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).actionHandler();
                    k kVar = this.c;
                    actionHandler.handle(context, kVar != null ? kVar.a() : null);
                    if (!z || (aVar3 = this.e) == null || (room3 = (Room) ZeusTransformUtils.preCheckCast(aVar3.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                        return;
                    }
                    String b2 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
                    WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
                    long id = room3.getId();
                    kotlin.jvm.internal.l.b(b2, "userId");
                    au.b bVar2 = this.g;
                    wGameXInviteMonitor.a(id, b2, bVar2, this.d, (bVar2 == null || (cVar = bVar2.g) == null) ? null : cVar.a);
                    WGameXInviteMonitor.a.a(false, room3.getId(), b2, this.g, this.d);
                    return;
                }
                ZeusTransformUtils.startActivity(context, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!z || (aVar2 = this.e) == null || (room2 = (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return;
                }
                String b3 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
                WGameXLogger.a.a(room2, this.g, this.d, str);
                WGameXInviteMonitor wGameXInviteMonitor2 = WGameXInviteMonitor.a;
                long id2 = room2.getId();
                kotlin.jvm.internal.l.b(b3, "userId");
                wGameXInviteMonitor2.a(true, id2, b3, this.g, this.d);
            }
        } catch (Exception e) {
            Logger.e("AudienceInviteViewModel", "jump2Game exception:" + e);
            if (!z || (aVar = this.e) == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            String b4 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
            WGameXInviteMonitor wGameXInviteMonitor3 = WGameXInviteMonitor.a;
            long id3 = room.getId();
            kotlin.jvm.internal.l.b(b4, "userId");
            wGameXInviteMonitor3.a(false, id3, b4, this.g, this.d);
            WGameXInviteMonitor.a.a(room.getId(), b4, this.g, this.d, (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void g() {
        d().setValue(0);
        this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.ies.sdk.widgets.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0L;
        this.c = (k) ZeusTransformUtils.preCheckCast((Object) null, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = (au.b) ZeusTransformUtils.preCheckCast((Object) null, au.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (au.a) ZeusTransformUtils.preCheckCast((Object) null, au.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final boolean a(Disposable disposable) {
        return h().add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void onCleared() {
        h().clear();
        super.onCleared();
    }
}
