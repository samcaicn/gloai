package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayConfig;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayTabData;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayConfig;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayRecord;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayStatus;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.SceneHost;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: GamePlayWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u001e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/GamePlayWindow;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/SceneHost;", "context", "Landroid/content/Context;", "windowType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/PlayWindowType;", "activityGetter", "Lkotlin/Function0;", "Landroid/app/Activity;", "openGamePlay", "Lkotlin/Function1;", "", "", "onDismissListener", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/PlayWindowType;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "container", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "onRequestFailed", "errMsg", "", "onViewCreated", "view", "showTeamPlayScene", "teamPlayConfigResp", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayConfigResp;", "teamPlayConfig", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GamePlayWindow extends SceneHost {
    public static final a a = new a(null);
    private final PlayWindowType b;
    private final Function0<Activity> c;
    private final Function1<Boolean, ab> d;
    private final Function0<ab> e;

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayConfigResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<TeamPlayConfigResp, ab> {
        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TeamPlayConfigResp) ZeusTransformUtils.preCheckCast(obj, TeamPlayConfigResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TeamPlayConfigResp teamPlayConfigResp) {
            TeamPlayConfig config;
            List<TeamPlayJoinType> a = (teamPlayConfigResp == null || (config = teamPlayConfigResp.getConfig()) == null) ? null : config.a();
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("fetchTeamPlayConfig failed config is null message:");
                sb.append(teamPlayConfigResp != null ? teamPlayConfigResp.getA() : null);
                sb.append(", prompts:");
                sb.append(teamPlayConfigResp != null ? teamPlayConfigResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("GamePlayWindow", sb.toString());
                GamePlayWindow.this.a(teamPlayConfigResp != null ? teamPlayConfigResp.getB() : null);
                return;
            }
            GamePlayWindow.a(GamePlayWindow.this, teamPlayConfigResp, a);
        }
    }

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function2<Integer, String, ab> {
        d() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            GamePlayWindow.this.a(str);
            com.bytedance.android.live.core.b_.a.e("GamePlayWindow", "fetchTeamPlayConfig error errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayConfigResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function1<InteractionPlayConfigResp, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((InteractionPlayConfigResp) ZeusTransformUtils.preCheckCast(obj, InteractionPlayConfigResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(InteractionPlayConfigResp interactionPlayConfigResp) {
            InteractionPlayConfig interactionPlayConfig;
            List<InteractionPlayTabData> a = (interactionPlayConfigResp == null || (interactionPlayConfig = interactionPlayConfigResp.getInteractionPlayConfig()) == null) ? null : interactionPlayConfig.a();
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("fetchInteractionPlayConfig failed config is null message:");
                sb.append(interactionPlayConfigResp != null ? interactionPlayConfigResp.getA() : null);
                sb.append(", prompts:");
                sb.append(interactionPlayConfigResp != null ? interactionPlayConfigResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("GamePlayWindow", sb.toString());
                GamePlayWindow.this.a(interactionPlayConfigResp != null ? interactionPlayConfigResp.getB() : null);
                return;
            }
            GamePlayWindow gamePlayWindow = GamePlayWindow.this;
            gamePlayWindow.b((IScene) ZeusTransformUtils.preCheckCast(new InteractionPlayScene((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gamePlayWindow.getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a), IScene.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function2<Integer, String, ab> {
        f() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            GamePlayWindow.this.a(str);
            com.bytedance.android.live.core.b_.a.e("GamePlayWindow", "fetchInteractionPlayConfig error errorCode: " + i + ", errMsg: " + str);
        }
    }

    public static final /* synthetic */ void a(GamePlayWindow gamePlayWindow, TeamPlayConfigResp teamPlayConfigResp, List list) {
        gamePlayWindow.a(teamPlayConfigResp, (List<? extends TeamPlayJoinType>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/GamePlayWindow$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GamePlayWindow(android.content.Context r3, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.PlayWindowType r4, kotlin.jvm.functions.Function0<? extends android.app.Activity> r5, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.ab> r6, kotlin.jvm.functions.Function0<kotlin.ab> r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "windowType"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "activityGetter"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "openGamePlay"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "onDismissListener"
            kotlin.jvm.internal.l.d(r7, r0)
            r2.<init>(r3)
            r2.b = r4
            r2.c = r5
            r2.d = r6
            r2.e = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.GamePlayWindow.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.f, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.SceneHost
    public ViewGroup E_() {
        View f2 = getA();
        if (f2 != null) {
            return (ViewGroup) ZeusTransformUtils.preCheckCast(f2, ViewGroup.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_game_play_window, "layout", "ttlive_layout_game_play_window"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(\n      …ontainer, false\n        )");
        return inflate;
    }

    /* compiled from: GamePlayWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GamePlayWindow.this.e.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        l.d(view, "view");
        a(ZeusTransformUtils.mapRes(R.id.close_btn, "id", "close_btn")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(this.b.getD(), CharSequence.class, "com.byted.broadcast.lite"));
        if (this.b == PlayWindowType.TEAM_PLAY) {
            GamePlayDataSource.a.a((Function1) ZeusTransformUtils.preCheckCast(new c(), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new d(), Function2.class, "com.byted.broadcast.lite"));
        } else {
            GamePlayDataSource.a.b((Function1) ZeusTransformUtils.preCheckCast(new e(), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new f(), Function2.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            str = "请求失败";
        }
        au.b(str);
        this.e.invoke();
    }

    private final void a(TeamPlayConfigResp teamPlayConfigResp, List<? extends TeamPlayJoinType> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        TeamPlayRecord latestRecord = teamPlayConfigResp.getLatestRecord();
        if (latestRecord != null) {
            TeamPlayStatus a2 = latestRecord.a();
            if (TeamPlayStatus.Undefined.compareTo((TeamPlayStatus) ZeusTransformUtils.preCheckCast(a2, Enum.class, "com.byted.broadcast.lite")) < 0 && a2.compareTo((TeamPlayStatus) ZeusTransformUtils.preCheckCast(TeamPlayStatus.Closed, Enum.class, "com.byted.broadcast.lite")) < 0) {
                IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (l.a(latestRecord.getRoomId(), currentRoom != null ? currentRoom.getIdStr() : null)) {
                    b((IScene) ZeusTransformUtils.preCheckCast(new TeamPlayApplyScene((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c, this.d, list2, latestRecord.b(), latestRecord.getPlayId(), teamPlayConfigResp.e(), teamPlayConfigResp.getApplyListCount()), IScene.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
        }
        b((IScene) ZeusTransformUtils.preCheckCast(new TeamPlayScene((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c, this.d, list2, latestRecord != null ? latestRecord.b() : null), IScene.class, "com.byted.broadcast.lite"));
    }
}
