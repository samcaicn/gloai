package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.FloatWindowMenuItem;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.LiveGameControlMenuListAdapter;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.OnMenuBtnListener;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGameEntranceResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGamePlayData;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.broadcast.lottery.model.LotteryInfo;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* compiled from: LiveGameControlView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends FrameLayout implements Observer<com.bytedance.ies.sdk.widgets.d>, LotteryService.a {
    public static int a = b(a(3));
    public static int b = d(c(1));
    private final String c;
    private final com.bytedance.ies.sdk.widgets.a d;
    private LiveOuterRecyclerView e;
    private LiveGameControlMenuListAdapter f;
    private a g;
    private ViewGroup h;
    private TextView i;
    private boolean j;

    /* compiled from: LiveGameControlView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        boolean a(MenuItemType menuItemType, boolean z);

        void b(MenuItemType menuItemType, boolean z);
    }

    private static int a(int i) {
        return (i * 56) + 8;
    }

    private static int b(int i) {
        return i + 44;
    }

    private static int c(int i) {
        return (i * 56) + 8;
    }

    private static int d(int i) {
        return i;
    }

    private int e(int i) {
        if (i > 4) {
            return 3;
        }
        if (i < 4) {
            return i;
        }
        return 4;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(android.content.Context r3, com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.broadcast.floatwindow.game.g$a> r0 = com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.broadcast.floatwindow.game.g$a r4 = (com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a) r4
            r2.<init>(r3)
            java.lang.String r0 = "FloatWindow#LiveGameControlView"
            r2.c = r0
            r0 = 0
            r2.f = r0
            r2.g = r0
            r0 = 0
            r2.j = r0
            com.bytedance.ies.sdk.widgets.a r4 = r4.b()
            r2.d = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.<init>(android.content.Context, com.bytedance.android.livesdk.broadcast.floatwindow.game.g$a):void");
    }

    private void a(Context context) {
        inflate((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), getLayoutId(), this);
        this.e = (LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.container_menu, "id", "container_menu")), LiveOuterRecyclerView.class, "com.byted.broadcast.lite");
        int a2 = an.a(4.0f);
        this.e.setPadding(a2, a2, a2, a2);
        this.h = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.lottery_group, "id", "lottery_group")), ViewGroup.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.time_remain, "id", "time_remain")), TextView.class, "com.byted.broadcast.lite");
        g();
        i();
        LotteryService.a.a((LotteryService.a) this, true);
    }

    private void g() {
        this.f = new LiveGameControlMenuListAdapter(new OnMenuBtnListener() { // from class: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.f.1
            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.OnMenuBtnListener
            public void a() {
                glide.this.h();
                if (glide.this.g != null) {
                    glide.this.g.a();
                } else {
                    com.bytedance.android.live.core.b_.a.c("FloatWindow#LiveGameControlView", "onMenuSizeChanged but listener is null");
                }
            }

            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.OnMenuBtnListener
            public void a(MenuItemType menuItemType, boolean z) {
                glide.this.h();
                if (glide.this.g != null) {
                    glide.this.g.b(menuItemType, z);
                    return;
                }
                com.bytedance.android.live.core.b_.a.c("FloatWindow#LiveGameControlView", "onSpecificMenuRemoveOrAdd but listener is null, menuType=" + menuItemType);
            }

            @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.OnMenuBtnListener
            public boolean b(MenuItemType menuItemType, boolean z) {
                if (glide.this.g == null || glide.this.f == null) {
                    return true;
                }
                boolean a2 = glide.this.g.a(menuItemType, z);
                FloatWindowEvents.a.a(menuItemType, z);
                return a2;
            }
        });
        com.bytedance.android.livesdk.widget.recyclerview.i iVar = new com.bytedance.android.livesdk.widget.recyclerview.i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4);
        this.e.setAdapter(this.f);
        this.e.setLayoutManager(iVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FloatWindowMenuItem(MenuItemType.e.a, true));
        arrayList.add(new FloatWindowMenuItem(MenuItemType.c.a, false));
        arrayList.add(new FloatWindowMenuItem(MenuItemType.a.a, false));
        this.f.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        LiveGameControlMenuListAdapter liveGameControlMenuListAdapter = this.f;
        if (liveGameControlMenuListAdapter == null) {
            com.bytedance.android.live.core.b_.a.e("FloatWindow#LiveGameControlView", "computeControlViewWH mMenuListAdapter is null");
            return;
        }
        int e = e(liveGameControlMenuListAdapter.a());
        int a2 = a(e);
        int c = c(((r0 + e) - 1) / e);
        a = b(a2);
        b = d(c);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.width = an.a(a2);
        layoutParams.height = an.a(c);
        this.e.setLayoutParams(layoutParams);
        com.bytedance.android.livesdk.widget.recyclerview.i iVar = (com.bytedance.android.livesdk.widget.recyclerview.i) ZeusTransformUtils.preCheckCast(this.e.getLayoutManager(), com.bytedance.android.livesdk.widget.recyclerview.i.class, "com.byted.broadcast.lite");
        if (iVar == null || iVar.c() == e) {
            return;
        }
        iVar.a(e);
        this.f.d();
    }

    private void i() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_game_promote_float_window_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(MenuItemType.f.a, true, ((Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_game_promote_float_window_status", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        a((RoomGameEntranceResp) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_game_play_float_window_data", (Object) null), RoomGameEntranceResp.class, "com.byted.broadcast.lite"));
        this.d.b("data_live_anchor_game_play_float_window_data", this);
        this.d.b("data_live_anchor_float_window_team_play_status", this);
        this.d.b("data_live_anchor_game_promote_float_window_show", this);
        this.d.b("data_live_anchor_game_promote_float_window_status", this);
        this.d.b("data_live_anchor_lottery_event", this);
    }

    public int getIconWidth() {
        return an.a(36.0f);
    }

    public void setControlViewMenuListener(a aVar) {
        this.g = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    private int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_float_window_control, "layout", "ttlive_float_window_control");
    }

    public void a() {
        this.e.setVisibility(8);
        if (LotteryService.a.a()) {
            this.h.setVisibility(0);
        }
    }

    public void b() {
        this.j = false;
        if (e() || !LotteryService.a.a()) {
            return;
        }
        this.h.setVisibility(0);
    }

    public void c() {
        this.j = true;
        if (e()) {
            this.e.setVisibility(8);
        }
        this.h.setVisibility(8);
    }

    public void d() {
        this.e.setVisibility(0);
        this.h.setVisibility(8);
    }

    public boolean e() {
        return this.e.getVisibility() == 0;
    }

    public void setMsgBtnActive(boolean z) {
        LiveGameControlMenuListAdapter liveGameControlMenuListAdapter = this.f;
        if (liveGameControlMenuListAdapter != null) {
            liveGameControlMenuListAdapter.a(MenuItemType.e.a, z);
        }
    }

    public void setGamePromoteBtnActive(boolean z) {
        LiveGameControlMenuListAdapter liveGameControlMenuListAdapter = this.f;
        if (liveGameControlMenuListAdapter != null) {
            liveGameControlMenuListAdapter.a(MenuItemType.f.a, z);
        }
    }

    public void setTeamPlayBtnActive(boolean z) {
        LiveGameControlMenuListAdapter liveGameControlMenuListAdapter = this.f;
        if (liveGameControlMenuListAdapter != null) {
            liveGameControlMenuListAdapter.a(MenuItemType.b.C0048b.a, z);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        if ("data_live_anchor_game_promote_float_window_show".equals(dVar.a()) || "data_live_anchor_game_promote_float_window_status".equals(dVar.a())) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_game_promote_float_window_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_game_promote_float_window_status", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            com.bytedance.android.livesdk.broadcast.game.a.a(booleanValue2);
            a(MenuItemType.f.a, booleanValue, booleanValue2);
            return;
        }
        if ("data_live_anchor_lottery_event".equals(dVar.a())) {
            LotteryService.a.a((LotteryEventMessage) ZeusTransformUtils.preCheckCast(dVar.b(), LotteryEventMessage.class, "com.byted.broadcast.lite"));
        } else if ("data_live_anchor_game_play_float_window_data".equals(dVar.a())) {
            a((RoomGameEntranceResp) ZeusTransformUtils.preCheckCast(dVar.b(), RoomGameEntranceResp.class, "com.byted.broadcast.lite"));
        } else if ("data_live_anchor_float_window_team_play_status".equals(dVar.a()) && ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            setTeamPlayBtnActive(true);
        }
    }

    private void a(RoomGameEntranceResp roomGameEntranceResp) {
        if (roomGameEntranceResp != null && com.bytedance.android.livesdk.utils.d.a() >= 309) {
            RoomGamePlayData teamPLayData = roomGameEntranceResp.getTeamPLayData();
            if (teamPLayData != null && teamPLayData.getShowEntrance()) {
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.d.b("data_live_anchor_float_window_team_play_status", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                MenuItemType.b.C0048b.a.a(teamPLayData.getShowRedDot());
                a(MenuItemType.b.C0048b.a, true, booleanValue || teamPLayData.getCurrentActive());
            }
            RoomGamePlayData interactionPLayData = roomGameEntranceResp.getInteractionPLayData();
            if (interactionPLayData != null && interactionPLayData.getShowEntrance()) {
                MenuItemType.b.a.a.a(interactionPLayData.getShowRedDot());
                a(MenuItemType.b.a.a, true, interactionPLayData.getCurrentActive());
            }
            RoomGamePlayData moreEnterData = roomGameEntranceResp.getMoreEnterData();
            if (moreEnterData == null || !moreEnterData.getShowEntrance()) {
                return;
            }
            a(MenuItemType.d.a, true, moreEnterData.getCurrentActive());
        }
    }

    private void a(MenuItemType menuItemType, boolean z, boolean z2) {
        LiveGameControlMenuListAdapter liveGameControlMenuListAdapter = this.f;
        if (liveGameControlMenuListAdapter == null) {
            com.bytedance.android.live.core.b_.a.e("FloatWindow#LiveGameControlView", "manageDynamicMenu mMenuListAdapter is null");
            return;
        }
        if (z) {
            com.bytedance.android.live.core.b_.a.c("FloatWindow#LiveGameControlView", "manageDynamicMenu menuType=" + menuItemType + ", extStatusToShow=" + z + ", isInserted=" + liveGameControlMenuListAdapter.a(menuItemType, z2));
            if (menuItemType == MenuItemType.f.a) {
                FloatWindowEvents.a.b(z2);
                return;
            } else if (ZeusTransformUtils.instanceOf(menuItemType, MenuItemType.b.class)) {
                FloatWindowEvents.a.a((MenuItemType.b) ZeusTransformUtils.preCheckCast(menuItemType, MenuItemType.b.class, "com.byted.broadcast.lite"), z2);
                return;
            } else {
                if (menuItemType == MenuItemType.d.a) {
                    FloatWindowEvents.a.c();
                    return;
                }
                return;
            }
        }
        com.bytedance.android.live.core.b_.a.c("FloatWindow#LiveGameControlView", "manageDynamicMenu menuType=" + menuItemType + ", extStatusToShow=" + z + ", isRemoved=" + liveGameControlMenuListAdapter.a(menuItemType));
    }

    public void f() {
        LotteryService.a.b(this);
        this.d.a(this);
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
    public void a(LotteryInfo lotteryInfo) {
        if (lotteryInfo == null) {
            this.h.setVisibility(8);
            return;
        }
        if (!this.j && !e()) {
            this.h.setVisibility(0);
        }
        int status = lotteryInfo.getStatus();
        if (status == 1) {
            a(com.bytedance.android.livesdk.broadcast.lottery.model.j.a(lotteryInfo));
            return;
        }
        if (status != 2) {
            if (status == 4) {
                this.i.setText("审核中");
                return;
            } else if (status != 5) {
                return;
            }
        }
        this.i.setText("00:00");
    }

    @Override // com.bytedance.android.livesdk.broadcast.lottery.LotteryService.a
    public void a(long j) {
        if (LotteryService.a.a()) {
            this.i.setText(LotteryService.a(j));
        }
    }
}
