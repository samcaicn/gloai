package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.a.a.a.a.i;
import com.a.a.a.g.d;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TeamPlayDirectJoinListScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000fH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayDirectJoinListScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListScene;", "context", "Landroid/content/Context;", "playId", "", "members", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayMemberUser;", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "teamPlayJoinListView", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "", "onMembersListChanged", "onViewCreated", "view", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TeamPlayDirectJoinListScene extends TeamPlayJoinListScene {
    private final TeamPlayJoinListView a;
    private Disposable c;

    /* compiled from: TeamPlayDirectJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            TeamPlayDirectJoinListScene teamPlayDirectJoinListScene = TeamPlayDirectJoinListScene.this;
            teamPlayDirectJoinListScene.a(teamPlayDirectJoinListScene.a, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TeamPlayDirectJoinListScene(android.content.Context r3, java.lang.String r4, java.util.List<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser> r5) {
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
            r2.<init>(r3, r4, r5)
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k r4 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o r5 = com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType.Direct
            r4.<init>(r3, r5)
            r2.a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayDirectJoinListScene.<init>(android.content.Context, java.lang.String, java.util.List):void");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "container");
        TeamPlayJoinListView teamPlayJoinListView = this.a;
        teamPlayJoinListView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_play_window_item, "drawable", "ttlive_bg_play_window_item"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ay.b(8);
        int b2 = ay.b(10);
        layoutParams.leftMargin = b2;
        layoutParams.rightMargin = b2;
        layoutParams.bottomMargin = b2;
        teamPlayJoinListView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        teamPlayJoinListView.setEmptyText("暂无加入");
        teamPlayJoinListView.a((d) ZeusTransformUtils.preCheckCast(new a(), d.class, "com.byted.broadcast.lite"));
        return (View) ZeusTransformUtils.preCheckCast(teamPlayJoinListView, View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: TeamPlayDirectJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onRefresh", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayDirectJoinListScene$onCreateView$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements d {
        a() {
        }

        public final void a_(i iVar) {
            l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "it");
            TeamPlayDirectJoinListScene teamPlayDirectJoinListScene = TeamPlayDirectJoinListScene.this;
            teamPlayDirectJoinListScene.a(teamPlayDirectJoinListScene.a, true);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        l.d(view, "view");
        b();
        this.c = Observable.interval(3000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void F_() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene
    public void b() {
        this.a.setUsers(c());
    }
}
