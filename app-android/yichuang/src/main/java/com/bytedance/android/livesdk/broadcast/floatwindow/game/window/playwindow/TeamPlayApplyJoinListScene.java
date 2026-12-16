package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.dialog.GameConfirmDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.ViewPagerTabBindUtil;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.BaseGamePlayResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyListResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyUser;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveOuterTabLayout;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.s;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.u;

/* compiled from: TeamPlayApplyJoinListScene.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 M2\u00020\u0001:\u0002LMB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u00105\u001a\u00020\u0014H\u0002J\u0018\u00106\u001a\u0002072\u0006\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020&H\u0002J\u0010\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020?2\u0006\u00108\u001a\u00020&H\u0002J\u0018\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u000207H\u0016J\b\u0010G\u001a\u000207H\u0014J\u0010\u0010H\u001a\u0002072\u0006\u0010I\u001a\u00020AH\u0016J\u0010\u0010J\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010K\u001a\u000207H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00060\u0010R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001e\u0010\u0018R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b,\u0010-R\u000e\u0010/\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001a\u001a\u0004\b2\u00103¨\u0006N"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListScene;", "context", "Landroid/content/Context;", "activityGetter", "Lkotlin/Function0;", "Landroid/app/Activity;", "playId", "", "members", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayMemberUser;", "applyListCount", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/util/List;J)V", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$ApplyPagerAdapter;", "agreeDisposable", "Lio/reactivex/disposables/Disposable;", "agreeListView", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;", "agreeTab", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$Tab;", "getAgreeTab", "()Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$Tab;", "agreeTab$delegate", "Lkotlin/Lazy;", "applyDisposable", "applyListView", "applyTab", "getApplyTab", "applyTab$delegate", "applyUsers", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayApplyUser;", "Lkotlin/collections/ArrayList;", "cursor", "hasMore", "", "getHasMore", "()Z", "lastRefreshTime", "tabLayout", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "getTabLayout", "()Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "tabLayout$delegate", "totalApplyCount", "viewPager", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "getViewPager", "()Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "viewPager$delegate", "createListView", "fetchApplyList", "", "loadMore", "force", "kickOut", "user", "Lcom/bytedance/android/live/base/model/user/User;", "onApplyListChanged", "resp", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayApplyListResp;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onMembersListChanged", "onViewCreated", "view", "permit", "refreshTab", "ApplyPagerAdapter", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TeamPlayApplyJoinListScene extends TeamPlayJoinListScene {
    public static final b a = new b(null);
    private final kotlin.g c;
    private final kotlin.g d;
    private final a e;
    private final kotlin.g f;
    private final kotlin.g g;
    private final TeamPlayJoinListView h;
    private final TeamPlayJoinListView i;
    private Disposable j;
    private Disposable k;
    private String l;
    private long m;
    private final ArrayList<TeamPlayApplyUser> n;
    private long o;
    private final Function0<Activity> p;

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveOuterTabLayout j() {
        return (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(this.c.a(), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
    }

    private final LiveOuterViewPager2 k() {
        return (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(this.d.a(), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
    }

    private final LiveOuterTabLayout.f l() {
        return (LiveOuterTabLayout.f) ZeusTransformUtils.preCheckCast(this.f.a(), LiveOuterTabLayout.f.class, "com.byted.broadcast.lite");
    }

    private final LiveOuterTabLayout.f m() {
        return (LiveOuterTabLayout.f) ZeusTransformUtils.preCheckCast(this.g.a(), LiveOuterTabLayout.f.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayApplyListResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function1<TeamPlayApplyListResp, ab> {
        final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z) {
            super(1);
            this.b = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TeamPlayApplyListResp) ZeusTransformUtils.preCheckCast(obj, TeamPlayApplyListResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TeamPlayApplyListResp teamPlayApplyListResp) {
            boolean z = (teamPlayApplyListResp == null || teamPlayApplyListResp.c()) ? false : true;
            if (this.b) {
                TeamPlayApplyJoinListScene.this.h.h(z);
            } else {
                TeamPlayApplyJoinListScene.this.h.g(z);
            }
            if (z) {
                TeamPlayApplyJoinListScene teamPlayApplyJoinListScene = TeamPlayApplyJoinListScene.this;
                if (teamPlayApplyListResp == null) {
                    kotlin.jvm.internal.l.a();
                }
                teamPlayApplyJoinListScene.a(teamPlayApplyListResp, this.b);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("fetchTeamPlayApplyList failed message:");
            sb.append(teamPlayApplyListResp != null ? teamPlayApplyListResp.getA() : null);
            sb.append(", prompts:");
            sb.append(teamPlayApplyListResp != null ? teamPlayApplyListResp.getB() : null);
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z) {
            super(2);
            this.b = z;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            if (this.b) {
                TeamPlayApplyJoinListScene.this.h.h(false);
            } else {
                TeamPlayApplyJoinListScene.this.h.g(false);
            }
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", "fetchTeamPlayApplyList error errorCode=" + i + ", errMsg=" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"onRequestFailed", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function1<String, ab> {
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
                str = "移出失败";
            }
            au.b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/BaseGamePlayResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function1<BaseGamePlayResp, ab> {
        final /* synthetic */ User b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(User user) {
            super(1);
            this.b = user;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((BaseGamePlayResp) ZeusTransformUtils.preCheckCast(obj, BaseGamePlayResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(BaseGamePlayResp baseGamePlayResp) {
            if (baseGamePlayResp != null && !baseGamePlayResp.c()) {
                TeamPlayApplyJoinListScene.this.i.a(this.b);
                TeamPlayApplyJoinListScene teamPlayApplyJoinListScene = TeamPlayApplyJoinListScene.this;
                teamPlayApplyJoinListScene.a(teamPlayApplyJoinListScene.i, true);
                au.b("已移出");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("teamPlayKickOut failed message:");
            sb.append(baseGamePlayResp != null ? baseGamePlayResp.getA() : null);
            sb.append(", prompts:");
            sb.append(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", sb.toString());
            h.a.a(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        public static final j a = new j();

        j() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            h.a.a(str);
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", "teamPlayKickOut error errorCode=" + i + ", errMsg=" + str);
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function1<Integer, ab> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public final void a(int i) {
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Consumer<Long> {
        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            TeamPlayApplyJoinListScene.this.a(false, false);
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<Long> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            TeamPlayApplyJoinListScene teamPlayApplyJoinListScene = TeamPlayApplyJoinListScene.this;
            teamPlayApplyJoinListScene.a(teamPlayApplyJoinListScene.i, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"onRequestFailed", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n extends kotlin.jvm.internal.m implements Function1<String, ab> {
        public static final n a = new n();

        n() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                str = "请求失败";
            }
            au.b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/BaseGamePlayResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o extends kotlin.jvm.internal.m implements Function1<BaseGamePlayResp, ab> {
        final /* synthetic */ User b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(User user) {
            super(1);
            this.b = user;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((BaseGamePlayResp) ZeusTransformUtils.preCheckCast(obj, BaseGamePlayResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(BaseGamePlayResp baseGamePlayResp) {
            if (baseGamePlayResp != null && !baseGamePlayResp.c()) {
                TeamPlayApplyJoinListScene.this.h.a(this.b);
                TeamPlayApplyJoinListScene teamPlayApplyJoinListScene = TeamPlayApplyJoinListScene.this;
                teamPlayApplyJoinListScene.a(teamPlayApplyJoinListScene.i, true);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("teamPlayApplyPermit failed message:");
            sb.append(baseGamePlayResp != null ? baseGamePlayResp.getA() : null);
            sb.append(", prompts:");
            sb.append(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", sb.toString());
            n.a.a(baseGamePlayResp != null ? baseGamePlayResp.getB() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        public static final p a = new p();

        p() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            n.a.a(str);
            com.bytedance.android.live.core.b.a.e("TeamPlayApplyJoinListScene", "teamPlayApplyPermit error errorCode=" + i + ", errMsg=" + str);
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TeamPlayApplyJoinListScene(android.content.Context r3, kotlin.jvm.functions.Function0<? extends android.app.Activity> r4, java.lang.String r5, java.util.List<com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser> r6, long r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "activityGetter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "playId"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3, r5, r6)
            r2.p = r4
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$q r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$q
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.c = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$r r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$r
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.d = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a
            r3.<init>()
            r2.e = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$d r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$d
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.f = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$c r3 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$c
            r3.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.g = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k r3 = r2.p()
            r2.h = r3
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k r3 = r2.p()
            r2.i = r3
            r2.m = r7
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.n = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayApplyJoinListScene.<init>(android.content.Context, kotlin.jvm.functions.Function0, java.lang.String, java.util.List, long):void");
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function0<LiveOuterTabLayout> {
        q() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterTabLayout invoke() {
            return (LiveOuterTabLayout) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.a(ZeusTransformUtils.mapRes(R.id.tab_layout, "id", "tab_layout")), LiveOuterTabLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/viewpager2/widget/LiveOuterViewPager2;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<LiveOuterViewPager2> {
        r() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterViewPager2 invoke() {
            return (LiveOuterViewPager2) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.a(ZeusTransformUtils.mapRes(R.id.view_pager, "id", "view_pager")), LiveOuterViewPager2.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$Tab;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<LiveOuterTabLayout.f> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterTabLayout.f invoke() {
            return TeamPlayApplyJoinListScene.this.j().a(0);
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/LiveOuterTabLayout$Tab;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<LiveOuterTabLayout.f> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveOuterTabLayout.f invoke() {
            return TeamPlayApplyJoinListScene.this.j().a(1);
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.l.d(layoutInflater, "inflater");
        kotlin.jvm.internal.l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_apply_list_pager, "layout", "ttlive_layout_team_play_apply_list_pager"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…_pager, container, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void a(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        LiveOuterTabLayout j2 = j();
        LiveOuterTabLayout.f a2 = j2.a();
        LiveOuterTabLayout.h hVar = a2.b;
        kotlin.jvm.internal.l.b(hVar, "it.view");
        hVar.setGravity(51);
        j2.a(a2, true);
        LiveOuterTabLayout.f a3 = j2.a();
        LiveOuterTabLayout.h hVar2 = a3.b;
        kotlin.jvm.internal.l.b(hVar2, "it.view");
        hVar2.setGravity(51);
        j2.a(a3);
        LiveOuterTabLayout.h hVar3 = a3.b;
        kotlin.jvm.internal.l.b(hVar3, "it.view");
        ViewGroup.LayoutParams layoutParams = hVar3.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).leftMargin = ay.b(16);
        k().setAdapter((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(this.e, LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
        k().setOffscreenPageLimit(1);
        new ViewPagerTabBindUtil(k(), j(), (Function1) ZeusTransformUtils.preCheckCast(k.a, Function1.class, "com.byted.broadcast.lite")).a();
        o();
        this.j = Observable.interval(0L, 3000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(), Consumer.class, "com.byted.broadcast.lite"));
        this.k = Observable.interval(2000L, 3000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.scene.Scene
    public void F_() {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n() {
        return this.m > ((long) this.n.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, boolean z2) {
        if (z2 || System.currentTimeMillis() - this.o > 2000) {
            this.o = System.currentTimeMillis();
            GamePlayDataSource.a.a(getE(), z ? this.l : null, (Function1<? super TeamPlayApplyListResp, ab>) ZeusTransformUtils.preCheckCast(new f(z), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new g(z), Function2.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(User user) {
        n nVar = n.a;
        GamePlayDataSource gamePlayDataSource = GamePlayDataSource.a;
        String e2 = getE();
        String str = user.real_id;
        kotlin.jvm.internal.l.b(str, "user.real_id");
        gamePlayDataSource.b(e2, str, (Function1) ZeusTransformUtils.preCheckCast(new o(user), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(p.a, Function2.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(User user) {
        h hVar = h.a;
        GamePlayDataSource gamePlayDataSource = GamePlayDataSource.a;
        String e2 = getE();
        String str = user.real_id;
        kotlin.jvm.internal.l.b(str, "user.real_id");
        gamePlayDataSource.c(e2, str, (Function1) ZeusTransformUtils.preCheckCast(new i(user), Function1.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(j.a, Function2.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListScene
    public void b() {
        this.m = getC();
        this.i.setUsers(c());
        this.h.b(n());
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TeamPlayApplyListResp teamPlayApplyListResp, boolean z) {
        List<TeamPlayApplyUser> d2 = teamPlayApplyListResp.d();
        if (!z) {
            this.n.clear();
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(d2, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            this.n.addAll((Collection) ZeusTransformUtils.preCheckCast(d2, Collection.class, "com.byted.broadcast.lite"));
        }
        this.m = teamPlayApplyListResp.getTotalCount();
        this.l = teamPlayApplyListResp.getNextCursor();
        if (z) {
            this.h.a(d2);
        } else {
            this.h.setUsers(d2);
        }
        this.h.b(n());
        o();
    }

    private final void o() {
        LiveOuterTabLayout.f l2 = l();
        if (l2 != null) {
            l2.a((CharSequence) ZeusTransformUtils.preCheckCast("已申请 (" + this.m + ')', CharSequence.class, "com.byted.broadcast.lite"));
        }
        LiveOuterTabLayout.f m2 = m();
        if (m2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("已通过 (");
            List<TeamPlayMemberUser> c2 = c();
            sb.append(c2 != null ? c2.size() : 0);
            sb.append(')');
            m2.a((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final TeamPlayJoinListView p() {
        TeamPlayJoinListView teamPlayJoinListView = new TeamPlayJoinListView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getD(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), TeamPlayJoinType.Apply);
        teamPlayJoinListView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        teamPlayJoinListView.setActionListener((TeamPlayJoinListView.a) ZeusTransformUtils.preCheckCast(new e(), TeamPlayJoinListView.a.class, "com.byted.broadcast.lite"));
        return teamPlayJoinListView;
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$createListView$1$1", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;", "onAgree", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "onKickOut", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements TeamPlayJoinListView.a {

        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$createListView$1$1$onKickOut$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$e$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<GameConfirmDialog, ab> {
            final /* synthetic */ User a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(User user) {
                super(1);
                this.a = user;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(GameConfirmDialog gameConfirmDialog) {
                kotlin.jvm.internal.l.d(gameConfirmDialog, "dialog");
                FloatWindowEvents.a.a(this.a.real_id, "remove_join", "close");
                gameConfirmDialog.dismiss();
            }
        }

        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$createListView$1$1$onKickOut$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$e$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function1<GameConfirmDialog, ab> {
            final /* synthetic */ User a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(User user) {
                super(1);
                this.a = user;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(GameConfirmDialog gameConfirmDialog) {
                kotlin.jvm.internal.l.d(gameConfirmDialog, "dialog");
                FloatWindowEvents.a.a(this.a.real_id, "remove_join", "cancel");
                gameConfirmDialog.dismiss();
            }
        }

        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameConfirmDialog;", "invoke", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$createListView$1$1$onKickOut$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$e$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass3 extends kotlin.jvm.internal.m implements Function1<GameConfirmDialog, ab> {
            final /* synthetic */ User b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(User user) {
                super(1);
                this.b = user;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((GameConfirmDialog) ZeusTransformUtils.preCheckCast(obj, GameConfirmDialog.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(GameConfirmDialog gameConfirmDialog) {
                kotlin.jvm.internal.l.d(gameConfirmDialog, "dialog");
                gameConfirmDialog.dismiss();
                FloatWindowEvents.a.a(this.b.real_id, "remove_join", "confirm");
                TeamPlayApplyJoinListScene.this.b(this.b);
            }
        }

        e() {
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.a
        public void a(User user) {
            if (user != null) {
                FloatWindowEvents.a.a(user.real_id, true);
                TeamPlayApplyJoinListScene.this.a(user);
            }
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.a
        public void b(User user) {
            if (user != null) {
                FloatWindowEvents.a.a(user.real_id, false);
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.p.invoke(), Activity.class, "com.byted.broadcast.lite");
                if (activity != null) {
                    if (activity.isDestroyed() || activity.isFinishing()) {
                        return;
                    }
                    new GameConfirmDialog.a(activity).a("确认移出该用户吗？").c((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(user), Function1.class, "com.byted.broadcast.lite")).b((Function1<? super GameConfirmDialog, ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass2(user), Function1.class, "com.byted.broadcast.lite")).a((Function1<? super GameConfirmDialog, ab>) ZeusTransformUtils.preCheckCast(new AnonymousClass3(user), Function1.class, "com.byted.broadcast.lite")).i();
                }
            }
        }
    }

    /* compiled from: TeamPlayApplyJoinListScene.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u001e\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene$ApplyPagerAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/SimpleViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayApplyJoinListScene;)V", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class a extends LiveOuterRecyclerView.a<s<TeamPlayJoinListView>> {
        public int a(int i) {
            return i;
        }

        public int b() {
            return 2;
        }

        public a() {
        }

        public /* synthetic */ void a(LiveOuterRecyclerView.v vVar, int i) {
            a((s<TeamPlayJoinListView>) ZeusTransformUtils.preCheckCast(vVar, s.class, "com.byted.broadcast.lite"), i);
        }

        public /* synthetic */ LiveOuterRecyclerView.v b(ViewGroup viewGroup, int i) {
            return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(a(viewGroup, i), LiveOuterRecyclerView.v.class, "com.byted.broadcast.lite");
        }

        public s<TeamPlayJoinListView> a(ViewGroup viewGroup, int i) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            if (i == 0) {
                return new s<>((View) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.h, View.class, "com.byted.broadcast.lite"));
            }
            return new s<>((View) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.i, View.class, "com.byted.broadcast.lite"));
        }

        public void a(s<TeamPlayJoinListView> sVar, int i) {
            kotlin.jvm.internal.l.d(sVar, "holder");
            if (i == 0) {
                TeamPlayJoinListView teamPlayJoinListView = (TeamPlayJoinListView) ZeusTransformUtils.preCheckCast(sVar.A(), TeamPlayJoinListView.class, "com.byted.broadcast.lite");
                teamPlayJoinListView.setEmptyText("暂无申请");
                teamPlayJoinListView.setUsers((List) ZeusTransformUtils.preCheckCast(TeamPlayApplyJoinListScene.this.n, List.class, "com.byted.broadcast.lite"));
                teamPlayJoinListView.b(TeamPlayApplyJoinListScene.this.n());
                teamPlayJoinListView.a((com.a.a.a.g.d) ZeusTransformUtils.preCheckCast(new C0049a(), com.a.a.a.g.d.class, "com.byted.broadcast.lite"));
                teamPlayJoinListView.a((com.a.a.a.g.b) ZeusTransformUtils.preCheckCast(new b(), com.a.a.a.g.b.class, "com.byted.broadcast.lite"));
                return;
            }
            TeamPlayJoinListView teamPlayJoinListView2 = (TeamPlayJoinListView) ZeusTransformUtils.preCheckCast(sVar.A(), TeamPlayJoinListView.class, "com.byted.broadcast.lite");
            teamPlayJoinListView2.setEmptyText("暂无通过");
            teamPlayJoinListView2.setUsers(TeamPlayApplyJoinListScene.this.c());
            teamPlayJoinListView2.b(false);
            teamPlayJoinListView2.a((com.a.a.a.g.d) ZeusTransformUtils.preCheckCast(new c(teamPlayJoinListView2), com.a.a.a.g.d.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onRefresh"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0049a implements com.a.a.a.g.d {
            C0049a() {
            }

            public final void a_(com.a.a.a.a.i iVar) {
                kotlin.jvm.internal.l.d((com.a.a.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.a.a.a.a.i.class, "com.byted.broadcast.lite"), "it");
                TeamPlayApplyJoinListScene.this.a(false, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements com.a.a.a.g.b {
            b() {
            }

            public final void a(com.a.a.a.a.i iVar) {
                kotlin.jvm.internal.l.d((com.a.a.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.a.a.a.a.i.class, "com.byted.broadcast.lite"), "it");
                TeamPlayApplyJoinListScene.this.a(true, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: TeamPlayApplyJoinListScene.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onRefresh"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.g$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements com.a.a.a.g.d {
            final /* synthetic */ TeamPlayJoinListView b;

            c(TeamPlayJoinListView teamPlayJoinListView) {
                this.b = teamPlayJoinListView;
            }

            public final void a_(com.a.a.a.a.i iVar) {
                kotlin.jvm.internal.l.d((com.a.a.a.a.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.a.a.a.a.i.class, "com.byted.broadcast.lite"), "it");
                TeamPlayApplyJoinListScene teamPlayApplyJoinListScene = TeamPlayApplyJoinListScene.this;
                TeamPlayJoinListView teamPlayJoinListView = this.b;
                kotlin.jvm.internal.l.b(teamPlayJoinListView, "memberListView");
                teamPlayApplyJoinListScene.a(teamPlayJoinListView, true);
            }
        }
    }
}
