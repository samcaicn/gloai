package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.dialog.GameConfirmDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.BaseGamePlayResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.IScene;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene;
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
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: TeamPlayApplyScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\f\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\b\u0010\u0018\u001a\u00020\nH\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001aH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "context", "Landroid/content/Context;", "activityGetter", "Lkotlin/Function0;", "Landroid/app/Activity;", "openGamePlay", "Lkotlin/Function1;", "", "", "teamPlayConfig", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "joinType", "playId", "", "members", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayMemberUser;", "applyListCount", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;Ljava/lang/String;Ljava/util/List;J)V", "joinListScene", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListScene;", "closeTeamPlay", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TeamPlayApplyScene extends Scene {
    public static final a a = new a(null);
    private final TeamPlayJoinListScene b;
    private final Function0<Activity> c;
    private final Function1<Boolean, ab> d;
    private final List<TeamPlayJoinType> e;
    private final TeamPlayJoinType f;
    private final String g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<GameConfirmDialog, ab> {
        d() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"onRequestFailed", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<String, ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(String str) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence == null || charSequence.length() == 0) {
                    str = "结束失败";
                }
                au.b(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/BaseGamePlayResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$d$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<BaseGamePlayResp, ab> {
            AnonymousClass2() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((BaseGamePlayResp) ZeusTransformUtils.preCheckCast(obj, BaseGamePlayResp.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(BaseGamePlayResp baseGamePlayResp) {
                if (baseGamePlayResp != null && !baseGamePlayResp.c()) {
                    au.b("组队已结束");
                    TeamPlayApplyScene.this.d.invoke(false);
                    TeamPlayApplyScene.this.d((IScene) ZeusTransformUtils.preCheckCast(new TeamPlayScene((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TeamPlayApplyScene.this.getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), TeamPlayApplyScene.this.c, TeamPlayApplyScene.this.d, TeamPlayApplyScene.this.e, TeamPlayApplyScene.this.f), IScene.class, "com.byted.broadcast.lite"));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("closeTeamPlay failed message:");
                sb.append(baseGamePlayResp != null ? baseGamePlayResp.getA() : null);
                sb.append(", prompts:");
                sb.append(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("TeamPlayApplyScene", sb.toString());
                AnonymousClass1.a.a(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$d$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function2<Integer, String, ab> {
            public static final AnonymousClass3 a = new AnonymousClass3();

            AnonymousClass3() {
                super(2);
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(int i, String str) {
                AnonymousClass1.a.a(str);
                com.bytedance.android.live.core.b_.a.e("TeamPlayApplyScene", "closeTeamPlay error errorCode=" + i + ", errMsg=" + str);
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameConfirmDialog gameConfirmDialog) {
            l.d(gameConfirmDialog, "dialog");
            FloatWindowEvents.a.a((String) null, "end_team", "confirm");
            gameConfirmDialog.dismiss();
            AnonymousClass1 anonymousClass1 = AnonymousClass1.a;
            GamePlayDataSource.a.c(TeamPlayApplyScene.this.g, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(AnonymousClass3.a, Function2.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function1<GameConfirmDialog, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameConfirmDialog gameConfirmDialog) {
            l.d(gameConfirmDialog, "dialog");
            FloatWindowEvents.a.a((String) null, "end_team", "close");
            gameConfirmDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<GameConfirmDialog, ab> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameConfirmDialog gameConfirmDialog) {
            l.d(gameConfirmDialog, "dialog");
            FloatWindowEvents.a.a((String) null, "end_team", "cancel");
            gameConfirmDialog.dismiss();
        }
    }

    /* compiled from: TeamPlayApplyScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyScene$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$a */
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
    public TeamPlayApplyScene(android.content.Context r11, kotlin.jvm.functions.Function0<? extends android.app.Activity> r12, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.ab> r13, java.util.List<? extends com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType> r14, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType r15, java.lang.String r16, java.util.List<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser> r17, long r18) {
        /*
            r10 = this;
            r0 = r10
            r1 = r15
            r4 = r16
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.String r8 = "com.byted.broadcast.lite"
            r3 = r11
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r2, r8)
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            r5 = r12
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r3, r8)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            java.lang.Class<kotlin.jvm.functions.Function1> r5 = kotlin.jvm.functions.Function1.class
            r6 = r13
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r13, r5, r8)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Class<java.util.List> r6 = java.util.List.class
            r7 = r14
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r14, r6, r8)
            java.util.List r6 = (java.util.List) r6
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r9 = r17
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r7, r8)
            java.util.List r7 = (java.util.List) r7
            java.lang.String r9 = "context"
            kotlin.jvm.internal.l.d(r2, r9)
            java.lang.String r9 = "activityGetter"
            kotlin.jvm.internal.l.d(r3, r9)
            java.lang.String r9 = "openGamePlay"
            kotlin.jvm.internal.l.d(r5, r9)
            java.lang.String r9 = "teamPlayConfig"
            kotlin.jvm.internal.l.d(r6, r9)
            java.lang.String r9 = "joinType"
            kotlin.jvm.internal.l.d(r15, r9)
            java.lang.String r9 = "playId"
            kotlin.jvm.internal.l.d(r4, r9)
            r10.<init>(r2)
            r0.c = r3
            r0.d = r5
            r0.e = r6
            r0.f = r1
            r0.g = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o r5 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType.Direct
            if (r1 != r5) goto L71
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.i r1 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.i
            r1.<init>(r2, r4, r7)
            java.lang.Class<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j> r2 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r8)
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j r1 = (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene) r1
            goto L84
        L71:
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g r9 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g
            r1 = r9
            r4 = r16
            r5 = r7
            r6 = r18
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Class<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j> r1 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r8)
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j r1 = (com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene) r1
        L84:
            r0.b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayApplyScene.<init>(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.util.List, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o, java.lang.String, java.util.List, long):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_apply_scene, "layout", "ttlive_layout_team_play_apply_scene"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…_scene, container, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        l.d(view, "view");
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.team_play_mode_tv, "id", "team_play_mode_tv")), TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(this.f.getE(), CharSequence.class, "com.byted.broadcast.lite"));
        BaseGameBroadcastDialog.a aVar = BaseGameBroadcastDialog.a;
        View a2 = a(ZeusTransformUtils.mapRes(R.id.head_close_btn, "id", "head_close_btn"));
        com.bytedance.android.live.core.rxutils.a.a.a(a2).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(a2, this), Consumer.class, "com.byted.broadcast.lite"));
        c((IScene) ZeusTransformUtils.preCheckCast(this.b, IScene.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this.c.invoke(), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
            new GameConfirmDialog.a(activity).a("确认结束组队？").b("结束组队后，队伍成员将被解散").c((Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite")).b((Function1<? super GameConfirmDialog, ab>) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite")).a((Function1<? super GameConfirmDialog, ab>) ZeusTransformUtils.preCheckCast(new d(), Function1.class, "com.byted.broadcast.lite")).i();
        }
    }

    /* compiled from: BaseGameBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Object> {
        final /* synthetic */ View a;
        final /* synthetic */ TeamPlayApplyScene b;

        public e(View view, TeamPlayApplyScene teamPlayApplyScene) {
            this.a = view;
            this.b = teamPlayApplyScene;
        }

        public final void accept(Object obj) {
            this.b.b();
        }
    }
}
