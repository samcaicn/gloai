package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: TeamPlayJoinListScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H$J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0004R\u001a\u0010\n\u001a\u00020\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/scene/Scene;", "context", "Landroid/content/Context;", "playId", "", "members", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayMemberUser;", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V", "applyListCount", "", "getApplyListCount", "()J", "setApplyListCount", "(J)V", "lastRefreshTime", "getMembers", "()Ljava/util/List;", "setMembers", "(Ljava/util/List;)V", "getPlayId", "()Ljava/lang/String;", "onMembersListChanged", "", "refreshMembersList", "joinListView", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;", "force", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class TeamPlayJoinListScene extends Scene {
    public static final a b = new a(null);
    private List<TeamPlayMemberUser> a;
    private long c;
    private long d;
    private final String e;

    public abstract void b();

    /* compiled from: TeamPlayJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayConfigResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<TeamPlayConfigResp, ab> {
        final /* synthetic */ TeamPlayJoinListView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(TeamPlayJoinListView teamPlayJoinListView) {
            super(1);
            this.b = teamPlayJoinListView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TeamPlayConfigResp) ZeusTransformUtils.preCheckCast(obj, TeamPlayConfigResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TeamPlayConfigResp teamPlayConfigResp) {
            boolean z = (teamPlayConfigResp == null || teamPlayConfigResp.c()) ? false : true;
            this.b.g(z);
            if (z) {
                TeamPlayJoinListScene teamPlayJoinListScene = TeamPlayJoinListScene.this;
                if (teamPlayConfigResp == null) {
                    l.a();
                }
                teamPlayJoinListScene.a(teamPlayConfigResp.e());
                TeamPlayJoinListScene.this.a(teamPlayConfigResp.getApplyListCount());
                TeamPlayJoinListScene.this.b();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("fetchTeamPlayConfig failed message:");
            sb.append(teamPlayConfigResp != null ? teamPlayConfigResp.getA() : null);
            sb.append(", prompts:");
            sb.append(teamPlayConfigResp != null ? teamPlayConfigResp.getB() : null);
            com.bytedance.android.live.core.b_.a.e("TeamPlayJoinListScene", sb.toString());
        }
    }

    /* compiled from: TeamPlayJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function2<Integer, String, ab> {
        final /* synthetic */ TeamPlayJoinListView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(TeamPlayJoinListView teamPlayJoinListView) {
            super(2);
            this.a = teamPlayJoinListView;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            this.a.g(false);
            com.bytedance.android.live.core.b_.a.e("TeamPlayJoinListScene", "fetchTeamPlayConfig error errorCode=" + i + ", errMsg=" + str);
        }
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* compiled from: TeamPlayJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListScene$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.j$a */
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
    public TeamPlayJoinListScene(android.content.Context r3, java.lang.String r4, java.util.List<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser> r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.util.List r5 = (java.util.List) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "playId"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.e = r4
            r2.a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene.<init>(android.content.Context, java.lang.String, java.util.List):void");
    }

    public final void a(List<TeamPlayMemberUser> list) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final List<TeamPlayMemberUser> c() {
        return this.a;
    }

    public final void a(long j) {
        this.c = j;
    }

    /* renamed from: d, reason: from getter */
    public final long getC() {
        return this.c;
    }

    public final void a(TeamPlayJoinListView teamPlayJoinListView, boolean z) {
        l.d(teamPlayJoinListView, "joinListView");
        if (z || System.currentTimeMillis() - this.d > 2000) {
            this.d = System.currentTimeMillis();
            GamePlayDataSource.a.b(this.e, (Function1) ZeusTransformUtils.preCheckCast(new b(teamPlayJoinListView), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(new c(teamPlayJoinListView), Function2.class, "com.byted.broadcast.lite"));
        }
    }
}
