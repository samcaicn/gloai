package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlaySubmitResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene;
import com.bytedance.android.livesdk.broadcast.lottery.dialog.BaseBroadcastLotteryDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: TeamPlayScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u001eH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0013R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "context", "Landroid/content/Context;", "activityGetter", "Lkotlin/Function0;", "Landroid/app/Activity;", "openGamePlay", "Lkotlin/Function1;", "", "", "teamPlayConfig", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "lastJoinType", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;)V", "applyModeBtn", "Landroid/widget/TextView;", "getApplyModeBtn", "()Landroid/widget/TextView;", "applyModeBtn$delegate", "Lkotlin/Lazy;", "bottomBtn", "getBottomBtn", "bottomBtn$delegate", "joinModeBtn", "getJoinModeBtn", "joinModeBtn$delegate", "joinType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TeamPlayScene extends Scene {
    public static final a a = new a(null);
    private final kotlin.g b;
    private final kotlin.g c;
    private final kotlin.g d;
    private TeamPlayJoinType e;
    private final Function0<Activity> f;
    private final Function1<Boolean, ab> g;
    private final List<TeamPlayJoinType> h;

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView b() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView e() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.c.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView j() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.d.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BaseGameBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Object> {
        final /* synthetic */ View a;
        final /* synthetic */ TeamPlayScene b;

        public e(View view, TeamPlayScene teamPlayScene) {
            this.a = view;
            this.b = teamPlayScene;
        }

        /* compiled from: TeamPlayScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlaySubmitResp;", "invoke", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayScene$onViewCreated$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function1<TeamPlaySubmitResp, ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((TeamPlaySubmitResp) ZeusTransformUtils.preCheckCast(obj, TeamPlaySubmitResp.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(TeamPlaySubmitResp teamPlaySubmitResp) {
                String playId = teamPlaySubmitResp != null ? teamPlaySubmitResp.getPlayId() : null;
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(playId, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || charSequence.length() == 0)) {
                    e.this.b.g.invoke(true);
                    e.this.b.d((IScene) ZeusTransformUtils.preCheckCast(new TeamPlayApplyScene((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(e.this.b.getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), e.this.b.f, e.this.b.g, e.this.b.h, e.this.b.e, playId, null, 0L), IScene.class, "com.byted.broadcast.lite"));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("openTeamPlay failed playId is null message:");
                sb.append(teamPlaySubmitResp != null ? teamPlaySubmitResp.getA() : null);
                sb.append(", prompts:");
                sb.append(teamPlaySubmitResp != null ? teamPlaySubmitResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("TeamPlayScene", sb.toString());
                h.a.a(teamPlaySubmitResp != null ? teamPlaySubmitResp.getB() : null);
            }
        }

        public final void accept(Object obj) {
            if (this.b.e != TeamPlayJoinType.Undefined) {
                FloatWindowEvents.a.a(this.b.e);
                GamePlayDataSource.a.a(this.b.e, (Function1<? super TeamPlaySubmitResp, ab>) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(i.a, Function2.class, "com.byted.broadcast.lite"));
            } else {
                au.b("请先选择上车模式");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"onRequestFailed", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends m implements Function1<String, ab> {
        public static final h a = new h();

        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                str = "开启失败";
            }
            au.b(str);
        }
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function2<Integer, String, ab> {
        public static final i a = new i();

        i() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            h.a.a(str);
            com.bytedance.android.live.core.b_.a.e("TeamPlayScene", "openTeamPlay error errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayScene$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TeamPlayScene(android.content.Context r3, kotlin.jvm.functions.Function0<? extends android.app.Activity> r4, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.ab> r5, java.util.List<? extends com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType> r6, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "activityGetter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "openGamePlay"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "teamPlayConfig"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3)
            r2.f = r4
            r2.g = r5
            r2.h = r6
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$c r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$c
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.b = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$d r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$d
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.c = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$b r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$b
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.d = r3
            if (r7 == 0) goto L7b
            goto L7d
        L7b:
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o r7 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType.Undefined
        L7d:
            r2.e = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayScene.<init>(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.util.List, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o):void");
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<TextView> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(TeamPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.bottom_btn, "id", "bottom_btn")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<TextView> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(TeamPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.join_mode, "id", "join_mode")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<TextView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(TeamPlayScene.this.a(ZeusTransformUtils.mapRes(R.id.apply_mode, "id", "apply_mode")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_scene, "layout", "ttlive_layout_team_play_scene"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…_scene, container, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        l.d(view, "view");
        boolean contains = this.h.contains(TeamPlayJoinType.Direct);
        boolean contains2 = this.h.contains(TeamPlayJoinType.Apply);
        e().setVisibility(contains ? 0 : 8);
        j().setVisibility(contains2 ? 0 : 8);
        if (!contains && contains2) {
            ViewGroup.LayoutParams layoutParams = j().getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).leftMargin = 0;
        }
        e().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        j().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.e == TeamPlayJoinType.Direct) {
            e().performClick();
        } else if (this.e == TeamPlayJoinType.Apply) {
            j().performClick();
        }
        h hVar = h.a;
        BaseGameBroadcastDialog.a aVar = BaseGameBroadcastDialog.a;
        View view2 = (View) ZeusTransformUtils.preCheckCast(b(), View.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.rxutils.a.a.a(view2).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(view2, this), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TeamPlayScene.this.e().isSelected()) {
                return;
            }
            FloatWindowEvents.a.a(TeamPlayScene.this.e, TeamPlayJoinType.Direct);
            TeamPlayScene.this.e = TeamPlayJoinType.Direct;
            TeamPlayScene.this.e().setSelected(true);
            TeamPlayScene.this.e().setTypeface(BaseBroadcastLotteryDialog.a.a());
            TeamPlayScene.this.j().setSelected(false);
            TeamPlayScene.this.j().setTypeface(Typeface.DEFAULT);
            TeamPlayScene.this.b().setTextColor(-1);
        }
    }

    /* compiled from: TeamPlayScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.l$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TeamPlayScene.this.j().isSelected()) {
                return;
            }
            FloatWindowEvents.a.a(TeamPlayScene.this.e, TeamPlayJoinType.Apply);
            TeamPlayScene.this.e = TeamPlayJoinType.Apply;
            TeamPlayScene.this.e().setSelected(false);
            TeamPlayScene.this.e().setTypeface(Typeface.DEFAULT);
            TeamPlayScene.this.j().setSelected(true);
            TeamPlayScene.this.j().setTypeface(BaseBroadcastLotteryDialog.a.a());
            TeamPlayScene.this.b().setTextColor(-1);
        }
    }
}
