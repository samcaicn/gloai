package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.GameRoleCheckInfo;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyUser;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinStatus;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayUser;
import com.bytedance.android.livesdk.chatroom.utils.x;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.f;
import com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TeamPlayJoinListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0006%&'()*B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001bJ\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"J\u0016\u0010#\u001a\u00020\u001a2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00060\u0014R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;", "Lcom/scwang/smartrefresh/layout/SmartRefreshLayout;", "context", "Landroid/content/Context;", "joinType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;)V", "actionListener", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;", "getActionListener", "()Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;", "setActionListener", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;)V", "emptyText", "", "getEmptyText", "()Ljava/lang/String;", "setEmptyText", "(Ljava/lang/String;)V", "joinListAdapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$TeamPlayJoinListAdapter;", "users", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayUser;", "Lkotlin/collections/ArrayList;", "addUsers", "", "", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "removeUser", "user", "Lcom/bytedance/android/live/base/model/user/User;", "setUsers", "userList", "ActionListener", "ApplyJoinViewHolder", "DirectJoinViewHolder", "EmptyViewHolder", "JoinViewHolder", "TeamPlayJoinListAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TeamPlayJoinListView extends com.a.a.a.a {
    private final f aQ;
    private String aR;
    private a aS;
    private ArrayList<TeamPlayUser> aT;
    private final TeamPlayJoinType aU;

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;", "", "onAgree", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "onKickOut", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(User user);

        void b(User user);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TeamPlayJoinListView(android.content.Context r5, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "joinType"
            kotlin.jvm.internal.l.d(r6, r0)
            r4.<init>(r5)
            r4.aU = r6
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$f r6 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$f
            r6.<init>()
            r4.aQ = r6
            java.lang.String r0 = ""
            r4.aR = r0
            r0 = 1103101952(0x41c00000, float:24.0)
            r4.d(r0)
            com.bytedance.android.livesdk.broadcast.view.a r0 = new com.bytedance.android.livesdk.broadcast.view.a
            r0.<init>(r5)
            java.lang.Class<com.a.a.a.a_.f> r2 = com.a.a.a.a_.f.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.a.a.a.a_.f r0 = (com.a.a.a.a_.f) r0
            r4.a(r0)
            com.bytedance.android.livesdk.broadcast.view.d r0 = new com.bytedance.android.livesdk.broadcast.view.d
            r0.<init>(r5)
            java.lang.Class<com.a.a.a.a_.e> r2 = com.a.a.a.a_.e.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            com.a.a.a.a_.e r0 = (com.a.a.a.a_.e) r0
            r4.a(r0)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView r0 = new com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView
            r0.<init>(r5)
            r2 = 8
            int r2 = com.bytedance.android.live.core.utils.ay.b(r2)
            r0.setPadding(r2, r2, r2, r2)
            r2 = 0
            r0.setClipToPadding(r2)
            r0.setVerticalScrollBarEnabled(r2)
            r0.setHorizontalScrollBarEnabled(r2)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$ItemAnimator> r2 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator.class
            r3 = 0
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r2, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$ItemAnimator r2 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator) r2
            r0.setItemAnimator(r2)
            r2 = 2
            r0.setOverScrollMode(r2)
            com.bytedance.android.livesdk.widget.n r2 = new com.bytedance.android.livesdk.widget.n
            r2.<init>(r5)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g> r5 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r5 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g) r5
            r0.setLayoutManager(r5)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$a> r5 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r5, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$a r5 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a) r5
            r0.setAdapter(r5)
            java.lang.Class<android.view.View> r5 = android.view.View.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r5, r1)
            android.view.View r5 = (android.view.View) r5
            r6 = -1
            r4.addView(r5, r6, r6)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.aT = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a.o):void");
    }

    /* renamed from: getEmptyText, reason: from getter */
    public final String getAR() {
        return this.aR;
    }

    public final void setEmptyText(String str) {
        l.d(str, "<set-?>");
        this.aR = str;
    }

    /* renamed from: getActionListener, reason: from getter */
    public final a getAS() {
        return this.aS;
    }

    public final void setActionListener(a aVar) {
        this.aS = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(ay.b(102), 1073741824));
    }

    public final void setUsers(List<? extends TeamPlayUser> userList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(userList, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if ((collection == null || collection.isEmpty()) && this.aT.isEmpty()) {
            return;
        }
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
        if (collection2 == null || collection2.isEmpty()) {
            this.aT.clear();
            this.aQ.d();
        } else if (this.aT.isEmpty()) {
            this.aT.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
            this.aQ.d();
        } else {
            ArrayList<TeamPlayUser> arrayList = this.aT;
            ArrayList<TeamPlayUser> arrayList2 = new ArrayList<>((Collection<? extends TeamPlayUser>) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
            this.aT = arrayList2;
            com.bytedance.android.livesdk.widget.recyclerview.f.a((glide.a) ZeusTransformUtils.preCheckCast(new g(arrayList, arrayList2), glide.a_.class, "com.byted.broadcast.lite")).a((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(this.aQ, LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$setUsers$1", "Lcom/bytedance/android/livesdk/widget/recyclerview/DiffUtil$Callback;", "areContentsTheSame", "", "oldItemPosition", "", "newItemPosition", "areItemsTheSame", "getNewListSize", "getOldListSize", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends glide.a {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ ArrayList b;

        g(ArrayList arrayList, ArrayList arrayList2) {
            this.a = arrayList;
            this.b = arrayList2;
        }

        public int a() {
            return this.a.size();
        }

        public int b() {
            return this.b.size();
        }

        public boolean a(int i, int i2) {
            Object obj = this.a.get(i);
            l.b(obj, "oldUsers[oldItemPosition]");
            TeamPlayUser teamPlayUser = (TeamPlayUser) ZeusTransformUtils.preCheckCast(obj, TeamPlayUser.class, "com.byted.broadcast.lite");
            TeamPlayUser teamPlayUser2 = (TeamPlayUser) ZeusTransformUtils.preCheckCast(this.b.get(i2), TeamPlayUser.class, "com.byted.broadcast.lite");
            if (l.a(teamPlayUser.getClass(), teamPlayUser2.getClass())) {
                User a = teamPlayUser.getA();
                String str = a != null ? a.real_id : null;
                User a2 = teamPlayUser2.getA();
                if (l.a(str, a2 != null ? a2.real_id : null)) {
                    return true;
                }
            }
            return false;
        }

        public boolean b(int i, int i2) {
            if (i != i2) {
                return false;
            }
            Object obj = this.a.get(i);
            l.b(obj, "oldUsers[oldItemPosition]");
            TeamPlayUser teamPlayUser = (TeamPlayUser) ZeusTransformUtils.preCheckCast(obj, TeamPlayUser.class, "com.byted.broadcast.lite");
            TeamPlayUser teamPlayUser2 = (TeamPlayUser) ZeusTransformUtils.preCheckCast(this.b.get(i2), TeamPlayUser.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(teamPlayUser, TeamPlayMemberUser.class)) {
                if (teamPlayUser2 != null) {
                    return ((TeamPlayMemberUser) ZeusTransformUtils.preCheckCast(teamPlayUser, TeamPlayMemberUser.class, "com.byted.broadcast.lite")).a() == ((TeamPlayMemberUser) ZeusTransformUtils.preCheckCast(teamPlayUser2, TeamPlayMemberUser.class, "com.byted.broadcast.lite")).a();
                }
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayMemberUser");
            }
            if (!ZeusTransformUtils.instanceOf(teamPlayUser, TeamPlayApplyUser.class)) {
                return false;
            }
            if (teamPlayUser2 != null) {
                GameRoleCheckInfo b = teamPlayUser.getB();
                Boolean valueOf = b != null ? Boolean.valueOf(b.getIsMeetTeamRequirement()) : null;
                GameRoleCheckInfo b2 = teamPlayUser2.getB();
                if (!l.a(valueOf, b2 != null ? Boolean.valueOf(b2.getIsMeetTeamRequirement()) : null)) {
                    return false;
                }
                GameRoleCheckInfo b3 = teamPlayUser.getB();
                String reason = b3 != null ? b3.getReason() : null;
                GameRoleCheckInfo b4 = teamPlayUser2.getB();
                return l.a(reason, b4 != null ? b4.getReason() : null);
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyUser");
        }
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ApplyJoinViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$JoinViewHolder;", "parent", "Landroid/view/ViewGroup;", "actionListener", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;", "(Landroid/view/ViewGroup;Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$ActionListener;)V", "agreeView", "Landroid/widget/TextView;", "layoutId", "", "getLayoutId", "()I", "tipView", "bind", "", "position", "data", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayUser;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends e {
        private final TextView a;
        private final TextView c;
        private final a d;

        /* compiled from: BaseGameBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T> implements Consumer<Object> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;
            final /* synthetic */ TeamPlayUser c;

            public a(View view, b bVar, TeamPlayUser teamPlayUser) {
                this.a = view;
                this.b = bVar;
                this.c = teamPlayUser;
            }

            public final void accept(Object obj) {
                a aVar = this.b.d;
                if (aVar != null) {
                    aVar.a(this.c.getA());
                }
            }
        }

        /* compiled from: BaseGameBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0050b<T> implements Consumer<Object> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;
            final /* synthetic */ TeamPlayUser c;

            public C0050b(View view, b bVar, TeamPlayUser teamPlayUser) {
                this.a = view;
                this.b = bVar;
                this.c = teamPlayUser;
            }

            public final void accept(Object obj) {
                a aVar = this.b.d;
                if (aVar != null) {
                    aVar.b(this.c.getA());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup viewGroup, a aVar) {
            super(viewGroup);
            a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
            l.d(viewGroup, "parent");
            this.d = aVar2;
            View findViewById = getA().findViewById(ZeusTransformUtils.mapRes(R.id.tip, "id", "tip"));
            l.b(findViewById, "rootView.findViewById(R.id.tip)");
            this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = getA().findViewById(ZeusTransformUtils.mapRes(R.id.agree, "id", "agree"));
            l.b(findViewById2, "rootView.findViewById(R.id.agree)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.e
        public int b() {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_apply_list_item, "layout", "ttlive_layout_team_play_apply_list_item");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.e
        public void a(int i, TeamPlayUser teamPlayUser) {
            l.d(teamPlayUser, "data");
            super.a(i, teamPlayUser);
            if (ZeusTransformUtils.instanceOf(teamPlayUser, TeamPlayApplyUser.class)) {
                GameRoleCheckInfo b = teamPlayUser.getB();
                if (b != null ? b.getIsMeetTeamRequirement() : false) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
                    this.c.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
                    BaseGameBroadcastDialog.a aVar = BaseGameBroadcastDialog.a;
                    View view = (View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite");
                    com.bytedance.android.live.core.rxutils.a.a.a(view).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(view, this, teamPlayUser), Consumer.class, "com.byted.broadcast.lite"));
                } else {
                    this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(b != null ? b.getReason() : null, CharSequence.class, "com.byted.broadcast.lite"));
                    ay.c((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
                    this.c.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_std_text_disable, "color", "ttlive_std_text_disable")));
                    this.c.setOnClickListener(null);
                }
                this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast("通过", CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            TeamPlayJoinStatus a2 = ((TeamPlayMemberUser) ZeusTransformUtils.preCheckCast(teamPlayUser, TeamPlayMemberUser.class, "com.byted.broadcast.lite")).a();
            this.a.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.getF(), CharSequence.class, "com.byted.broadcast.lite"));
            ay.c((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
            if (a2 == TeamPlayJoinStatus.JoinGameRoom) {
                this.a.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_game_white_60, "color", "ttlive_game_white_60")));
                this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast("已进入", CharSequence.class, "com.byted.broadcast.lite"));
                this.c.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.ttlive_std_text_disable, "color", "ttlive_std_text_disable")));
                this.c.setOnClickListener(null);
                return;
            }
            this.a.setTextColor(Color.parseColor("#F03A49"));
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast("移除", CharSequence.class, "com.byted.broadcast.lite"));
            this.c.setTextColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getA().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            BaseGameBroadcastDialog.a aVar2 = BaseGameBroadcastDialog.a;
            View view2 = (View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.rxutils.a.a.a(view2).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new C0050b(view2, this, teamPlayUser), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(List<? extends TeamPlayUser> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (this.aT.isEmpty()) {
            this.aT.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            this.aQ.d();
        } else {
            int size = this.aT.size();
            this.aT.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            this.aQ.b(size, list2.size());
        }
    }

    public final void a(User user) {
        l.d(user, "user");
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(this.aT, List.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            User a2 = ((TeamPlayUser) ZeusTransformUtils.preCheckCast(it.next(), TeamPlayUser.class, "com.byted.broadcast.lite")).getA();
            if (l.a(a2 != null ? a2.real_id : null, user.real_id)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        this.aT.remove(i);
        this.aQ.d(i);
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$TeamPlayJoinListAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView;)V", "getItemCount", "", "getItemViewType", "position", "onBindViewTypeHolder", "", "holder", "onCreateViewTypeHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class f extends v<v.b> {
        public f() {
        }

        public v.b a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            if (i == 0) {
                return (v.b) ZeusTransformUtils.preCheckCast(new d(viewGroup), v.b.class, "com.byted.broadcast.lite");
            }
            return (v.b) ZeusTransformUtils.preCheckCast(TeamPlayJoinListView.this.aU == TeamPlayJoinType.Direct ? (e) ZeusTransformUtils.preCheckCast(new c(viewGroup), e.class, "com.byted.broadcast.lite") : (e) ZeusTransformUtils.preCheckCast(new b(viewGroup, TeamPlayJoinListView.this.getAS()), e.class, "com.byted.broadcast.lite"), v.b.class, "com.byted.broadcast.lite");
        }

        public void a(v.b bVar, int i) {
            l.d(bVar, "holder");
            if (TeamPlayJoinListView.this.aT.isEmpty()) {
                ((d) ZeusTransformUtils.preCheckCast(bVar, d.class, "com.byted.broadcast.lite")).a(TeamPlayJoinListView.this.getAR());
                return;
            }
            e eVar = (e) ZeusTransformUtils.preCheckCast(bVar, e.class, "com.byted.broadcast.lite");
            Object obj = TeamPlayJoinListView.this.aT.get(i);
            l.b(obj, "users[position]");
            eVar.a(i, (TeamPlayUser) ZeusTransformUtils.preCheckCast(obj, TeamPlayUser.class, "com.byted.broadcast.lite"));
        }

        public int b() {
            if (TeamPlayJoinListView.this.aT.isEmpty()) {
                return 1;
            }
            return TeamPlayJoinListView.this.aT.size();
        }

        public int a(int i) {
            return !TeamPlayJoinListView.this.aT.isEmpty() ? 1 : 0;
        }
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$JoinViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "avatarView", "Landroid/widget/ImageView;", "getAvatarView", "()Landroid/widget/ImageView;", "layoutId", "", "getLayoutId", "()I", "nameView", "Landroid/widget/TextView;", "getNameView", "()Landroid/widget/TextView;", "positionView", "getPositionView", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "bind", "", "position", "data", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayUser;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static abstract class e extends v.b {
        private final View a;
        private final TextView c;
        private final ImageView d;
        private final TextView e;

        public abstract int b();

        public e(ViewGroup viewGroup) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), b(), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…(layoutId, parent, false)");
            this.a = inflate;
            View findViewById = getA().findViewById(ZeusTransformUtils.mapRes(R.id.position, "id", "position"));
            l.b(findViewById, "rootView.findViewById(R.id.position)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = getA().findViewById(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"));
            l.b(findViewById2, "rootView.findViewById(R.id.avatar)");
            this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
            View findViewById3 = getA().findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name"));
            l.b(findViewById3, "rootView.findViewById(R.id.name)");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public View getA() {
            return this.a;
        }

        public void a(int i, TeamPlayUser teamPlayUser) {
            l.d(teamPlayUser, "data");
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i + 1), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView = this.e;
            User a = teamPlayUser.getA();
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a != null ? a.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
            ImageView imageView = this.d;
            User a2 = teamPlayUser.getA();
            x.a(imageView, a2 != null ? a2.getAvatarThumb() : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$DirectJoinViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$JoinViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "layoutId", "", "getLayoutId", "()I", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class c extends e {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup viewGroup) {
            super(viewGroup);
            l.d(viewGroup, "parent");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.TeamPlayJoinListView.e
        public int b() {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_direct_list_item, "layout", "ttlive_layout_team_play_direct_list_item");
        }
    }

    /* compiled from: TeamPlayJoinListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/TeamPlayJoinListView$EmptyViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "emptyTextView", "Landroid/widget/TextView;", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "bind", "", "emptyText", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class d extends v.b {
        private final View a;
        private final TextView c;

        public d(ViewGroup viewGroup) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_team_play_apply_empty_item, "layout", "ttlive_layout_team_play_apply_empty_item"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…mpty_item, parent, false)");
            this.a = inflate;
            View findViewById = getA().findViewById(ZeusTransformUtils.mapRes(R.id.empty_text, "id", "empty_text"));
            l.b(findViewById, "rootView.findViewById(R.id.empty_text)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public View getA() {
            return this.a;
        }

        public final void a(String str) {
            l.d(str, "emptyText");
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
