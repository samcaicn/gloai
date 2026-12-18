package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.barrage.IGiftBarrage;
import com.bytedance.android.livesdk.chatroom.barrage.LandscapeBarrageFactory;
import com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.utils.shoot.ChatDanmakuShooter;
import com.bytedance.android.livesdk.chatroom.utils.shoot.GiftDanmakuShooter;
import com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver;
import com.bytedance.android.livesdk.chatroom.utils.shoot.PrivilegeDanmakuShooter;
import com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveDanmakuConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.bytedance.android.livesdk.setting.AdminDanmakuSettingConfig;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LandscapeDanmakuBarrageWidget extends LiveWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    private static int a = 5;
    private static int b = 20;
    private static int c = 10;
    private static int d = 5;
    private static int e = 3;
    private static int f = 1;
    private com.ss.ugc.live.b.a.c_.d h;
    private BarrageLayout i;
    private com.ss.ugc.live.barrage.controller.ScrollBarrageController j;
    private BarrageLayout k;
    private com.ss.ugc.live.barrage.c.b l;
    private boolean m;
    private LandscapeBarrageFactory p;
    private com.bytedance.android.livesdk.chatroom.barrage.setting.a q;
    private PrivilegeDanmakuSettingConfig r;
    private int s;
    private int t;
    private AdminDanmakuSettingConfig u;
    private int g = 0;
    private Set<IGiftBarrage> n = new HashSet();
    private LiveDanmakuConfig o = (LiveDanmakuConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DANMAKU_CONFIG.getValue(), LiveDanmakuConfig.class, "com.byted.broadcast.lite");
    private d.h v = new d.h() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$7KaXEP8BN6qucoJqHkhdDjX9MPk
        public final float getSpeed(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
            float a2;
            a2 = LandscapeDanmakuBarrageWidget.a(aVar);
            return a2;
        }
    };
    private boolean w = false;
    private ChatDanmakuShooter x = new ChatDanmakuShooter(new IDanmakuReceiver<s>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget.1
        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public /* synthetic */ void a(s sVar) {
            a2((s) ZeusTransformUtils.preCheckCast(sVar, s.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(s sVar) {
            LandscapeDanmakuBarrageWidget.this.b(sVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public boolean a() {
            return LandscapeDanmakuBarrageWidget.this.isViewValid() && LandscapeDanmakuBarrageWidget.this.i != null && LandscapeDanmakuBarrageWidget.this.j != null && LandscapeDanmakuBarrageWidget.this.j.g() < LandscapeDanmakuBarrageWidget.a;
        }
    });
    private PrivilegeDanmakuShooter y = new PrivilegeDanmakuShooter(new IDanmakuReceiver<dc>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget.2
        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public /* synthetic */ void a(dc dcVar) {
            a2((dc) ZeusTransformUtils.preCheckCast(dcVar, dc.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(dc dcVar) {
            LandscapeDanmakuBarrageWidget.this.b(dcVar);
            if (dcVar.d == dc.g) {
                LandscapeDanmakuBarrageWidget.c(LandscapeDanmakuBarrageWidget.this);
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public boolean a() {
            return LandscapeDanmakuBarrageWidget.this.isViewValid() && LandscapeDanmakuBarrageWidget.this.i != null && LandscapeDanmakuBarrageWidget.this.j != null && LandscapeDanmakuBarrageWidget.this.j.g() < LandscapeDanmakuBarrageWidget.a && LandscapeDanmakuBarrageWidget.this.g <= LandscapeDanmakuBarrageWidget.f;
        }
    });
    private GiftDanmakuShooter z = new GiftDanmakuShooter(new IDanmakuReceiver<GiftDanmakuEvent>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget.3
        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public /* synthetic */ void a(GiftDanmakuEvent giftDanmakuEvent) {
            a2((GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(giftDanmakuEvent, GiftDanmakuEvent.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(GiftDanmakuEvent giftDanmakuEvent) {
            LandscapeDanmakuBarrageWidget.this.a(giftDanmakuEvent);
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver
        public boolean a() {
            return LandscapeDanmakuBarrageWidget.this.isViewValid() && LandscapeDanmakuBarrageWidget.this.i != null && LandscapeDanmakuBarrageWidget.this.j != null && LandscapeDanmakuBarrageWidget.this.j.g() < LandscapeDanmakuBarrageWidget.a && LandscapeDanmakuBarrageWidget.this.n.size() < LandscapeDanmakuBarrageWidget.this.o.getB();
        }
    });
    private a.a A = new a.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget.5
        public void a(String str, String str2) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_name", "on_barrage_print_info");
            hashMap.put("tag", str);
            hashMap.put("msg", str2);
            com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", hashMap);
        }

        public void a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
            if (ZeusTransformUtils.instanceOf(aVar, IGiftBarrage.class)) {
                LandscapeDanmakuBarrageWidget.this.n.add((IGiftBarrage) ZeusTransformUtils.preCheckCast(aVar, IGiftBarrage.class, "com.byted.broadcast.lite"));
            }
        }

        public void b(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
            if (ZeusTransformUtils.instanceOf(aVar, IGiftBarrage.class)) {
                LandscapeDanmakuBarrageWidget.this.n.remove((IGiftBarrage) ZeusTransformUtils.preCheckCast(aVar, IGiftBarrage.class, "com.byted.broadcast.lite"));
                LandscapeDanmakuBarrageWidget.this.z.d();
            } else {
                if (ZeusTransformUtils.instanceOf(aVar, d.e.class) && ((d.e) ZeusTransformUtils.preCheckCast(aVar, d.e.class, "com.byted.broadcast.lite")).a()) {
                    LandscapeDanmakuBarrageWidget.h(LandscapeDanmakuBarrageWidget.this);
                }
                LandscapeDanmakuBarrageWidget.this.y.d();
                LandscapeDanmakuBarrageWidget.this.x.d();
            }
        }
    };

    static /* synthetic */ int c(LandscapeDanmakuBarrageWidget landscapeDanmakuBarrageWidget) {
        int i = landscapeDanmakuBarrageWidget.g;
        landscapeDanmakuBarrageWidget.g = i + 1;
        return i;
    }

    static /* synthetic */ int h(LandscapeDanmakuBarrageWidget landscapeDanmakuBarrageWidget) {
        int i = landscapeDanmakuBarrageWidget.g;
        landscapeDanmakuBarrageWidget.g = i - 1;
        return i;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
        return (ZeusTransformUtils.instanceOf(aVar, d.e.class) && ((d.e) ZeusTransformUtils.preCheckCast(aVar, d.e.class, "com.byted.broadcast.lite")).a()) ? 1.2f : 1.0f;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_landscape_barrage_widget, "layout", "ttlive_layout_landscape_barrage_widget");
    }

    public void onCreate() {
        super.onCreate();
        this.p = new LandscapeBarrageFactory(this.context);
        this.w = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.h = dVar;
        if (dVar != null) {
            dVar.a(MessageType.CHAT.getIntType(), this);
            this.h.a(MessageType.ROOM.getIntType(), this);
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PRIVILEGE_BARRAGE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.h.a(MessageType.PRIVILEGE_BARRAGE.getIntType(), this);
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.h.a(MessageType.SCREEN.getIntType(), this);
            }
        }
        this.m = ((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")).getRoomAuthStatus().isEnableLandscapeChat();
        this.s = this.containerView.getHeight() > 0 ? this.containerView.getHeight() : an.a();
        this.t = (int) ((an.b() / Math.max(this.o.getA(), 1)) * 1000.0f);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aI.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.livesdk.model.a aVar = (com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite");
            aVar.a(75);
            com.bytedance.android.livesdk.ao.b.aW.setValue(aVar);
            com.bytedance.android.livesdk.ao.b.aI.setValue(false);
        }
        this.q = b((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite"));
        e();
        this.containerView.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$p4Ps_X1n0cBzyNwHYg16g6v8Zvw
            @Override // java.lang.Runnable
            public final void run() {
                LandscapeDanmakuBarrageWidget.this.c();
            }
        });
        if (this.m) {
            al.a().a(ToolbarButton.BARRAGE, new a());
        }
        if (!d().booleanValue()) {
            al.c().a(ToolbarButton.BARRAGE_SETTING, new b());
        }
        if (!this.m) {
            this.contentView.setVisibility(4);
        }
        this.x.e();
        this.z.e();
        this.y.e();
        this.dataCenter.a("cmd_barrage_visibility", this);
        a(ToolbarLandscapeBlockEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$7Zb4hx4LM6jKW_8eQczp_k3vGjk
            public final void accept(Object obj) {
                LandscapeDanmakuBarrageWidget.this.a((ToolbarLandscapeBlockEvent) obj);
            }
        });
        a(GiftDanmakuEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$8qJHjVdtaTb6QbPw__5bcFarUeM
            public final void accept(Object obj) {
                LandscapeDanmakuBarrageWidget.this.b((GiftDanmakuEvent) obj);
            }
        });
        a(com.bytedance.android.livesdk.chatroom.barrage.c.a.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$161Qq7stsUBF805fjWzyAGhSesc
            public final void accept(Object obj) {
                LandscapeDanmakuBarrageWidget.this.a((com.bytedance.android.livesdk.chatroom.barrage.c.a) obj);
            }
        });
        if (com.bytedance.android.livesdk.utils.b.a.a(d().booleanValue())) {
            com.bytedance.android.livesdk.c_.a().a.observe(this, new Observer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget.4
                public /* synthetic */ void onChanged(Object obj) {
                    a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
                }

                public void a(Boolean bool) {
                    LandscapeDanmakuBarrageWidget.this.a(bool.booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.barrage.c.a aVar) throws Exception {
        a(aVar.a());
    }

    private <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (this.contentView == null) {
            return;
        }
        if (z) {
            this.contentView.setAlpha(0.6f);
        } else {
            this.contentView.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        BarrageLayout barrageLayout;
        this.s = this.containerView.getHeight() > 0 ? this.containerView.getHeight() : an.a();
        this.s = a(this.q);
        this.t = (int) ((an.b() / Math.max(this.o.getA(), 1)) * 1000.0f);
        BarrageLayout barrageLayout2 = (BarrageLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.scroll_barrage_view, "id", "scroll_barrage_view")), BarrageLayout.class, "com.byted.broadcast.lite");
        this.i = barrageLayout2;
        this.p.a(barrageLayout2);
        int a2 = this.q.b().a();
        d.b bVar = new d.b(a2, (int) UIUtils.dip2Px(this.context, 2.0f), this.s, this.t);
        PrivilegeDanmakuSettingConfig c2 = c((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite"));
        this.r = c2;
        c2.a(bVar.a());
        this.u = d((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.barrage.controller.ScrollBarrageController dVar = new com.ss.ugc.live.barrage.controller.ScrollBarrageController(this.i, bVar, true, this.v);
        this.j = dVar;
        dVar.a(this.A);
        this.j.a(this.q.a());
        this.i.a(this.j);
        this.i.setEnableTouch(false);
        BarrageLayout barrageLayout3 = (BarrageLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.stick_top_barrage_view, "id", "stick_top_barrage_view")), BarrageLayout.class, "com.byted.broadcast.lite");
        this.k = barrageLayout3;
        com.ss.ugc.live.barrage.c.b bVar2 = new com.ss.ugc.live.barrage.c.b(barrageLayout3, a2, 5, 3000L);
        this.l = bVar2;
        this.k.a(bVar2);
        this.k.setEnableTouch(false);
        this.contentView.setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ap.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 0 : 4);
        if (!com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || (barrageLayout = this.i) == null) {
            return;
        }
        UIUtils.updateLayoutMargin(barrageLayout, -UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3, -3, -3);
    }

    public void onDestroy() {
        com.ss.ugc.live.b.a.c_.d dVar = this.h;
        if (dVar != null) {
            dVar.a(this);
        }
        BarrageLayout barrageLayout = this.i;
        if (barrageLayout != null) {
            barrageLayout.a();
        }
        if (this.l != null) {
            this.k.a();
        }
        this.dataCenter.a(this);
        this.x.f();
        this.z.f();
        this.y.f();
        super.onDestroy();
    }

    private void a(s sVar) {
        if (this.m) {
            this.x.a(sVar);
        }
    }

    private void a(dc dcVar) {
        if (this.m) {
            this.y.a(dcVar);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (isViewValid()) {
            com.bytedance.android.livesdk.message.model.i iVar = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
            int i = AnonymousClass6.a[iVar.getMessageType().ordinal()];
            if (i == 1) {
                a((s) ZeusTransformUtils.preCheckCast(iVar, s.class, "com.byted.broadcast.lite"));
                return;
            }
            if (i == 2) {
                dy dyVar = (dy) ZeusTransformUtils.preCheckCast(iVar, dy.class, "com.byted.broadcast.lite");
                if (dyVar.a()) {
                    s sVar = new s();
                    sVar.b(dyVar.b());
                    a(sVar);
                    return;
                }
                return;
            }
            if (i == 4) {
                dc dcVar = (dc) ZeusTransformUtils.preCheckCast(iVar, dc.class, "com.byted.broadcast.lite");
                if (TextUtils.isEmpty(dcVar.b)) {
                    return;
                }
                a(dcVar);
                return;
            }
            if (i != 5) {
                return;
            }
            eg egVar = (eg) ZeusTransformUtils.preCheckCast(iVar, eg.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(egVar.g())) {
                return;
            }
            a(egVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(s sVar) {
        this.j.c(this.p.a(sVar, this.q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(dc dcVar) {
        com.ss.ugc.live.barrage.barrage.AbsBarrage a2 = this.p.a(dcVar, this.j, this.v, false, this.r);
        if (a2 != null) {
            this.j.c(a2);
        }
    }

    private void a(eg egVar) {
        com.ss.ugc.live.barrage.barrage.AbsBarrage a2 = this.p.a(egVar, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().equals(egVar.d().getId()), false, this.u);
        if (a2 != null) {
            this.j.c(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GiftDanmakuEvent giftDanmakuEvent) {
        com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage a2 = this.p.a(giftDanmakuEvent, this.context, this.q);
        a2.c(true);
        this.j.c(a2);
    }

    private void a(com.bytedance.android.livesdk.model.a aVar) {
        com.bytedance.android.livesdk.chatroom.barrage.setting.a b2 = b(aVar);
        this.q = b2;
        this.s = a(b2);
        d.b bVar = new d.b(this.q.b().a(), (int) UIUtils.dip2Px(this.context, 2.0f), this.s, this.t);
        this.j.a(bVar);
        PrivilegeDanmakuSettingConfig c2 = c(aVar);
        this.r = c2;
        c2.a(bVar.a());
        this.u = d(aVar);
        e();
        this.j.a(this.q.a());
    }

    private com.bytedance.android.livesdk.chatroom.barrage.setting.a b(com.bytedance.android.livesdk.model.a aVar) {
        return new com.bytedance.android.livesdk.chatroom.barrage.setting.a(aVar.a(), aVar.b(), aVar.c(), aVar.d());
    }

    private PrivilegeDanmakuSettingConfig c(com.bytedance.android.livesdk.model.a aVar) {
        return new PrivilegeDanmakuSettingConfig(aVar.a(), aVar.b(), aVar.c());
    }

    private AdminDanmakuSettingConfig d(com.bytedance.android.livesdk.model.a aVar) {
        return new AdminDanmakuSettingConfig(aVar.a(), aVar.b(), Float.valueOf(aVar.c()));
    }

    private int a(com.bytedance.android.livesdk.chatroom.barrage.setting.a aVar) {
        double d2;
        double d3;
        int height = this.containerView.getHeight() > 0 ? this.containerView.getHeight() : an.a();
        int i = AnonymousClass6.b[aVar.c().ordinal()];
        if (i == 1) {
            d2 = height;
            d3 = 0.25d;
        } else {
            if (i != 2) {
                return i != 3 ? i != 4 ? height : height * 0 : height * 1;
            }
            d2 = height;
            d3 = 0.5d;
        }
        return (int) (d2 * d3);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (this.m) {
            UIUtils.setViewVisibility(this.contentView, intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        if (toolbarLandscapeBlockEvent.getA()) {
            this.contentView.setVisibility(4);
            return;
        }
        this.contentView.setVisibility(0);
        com.bytedance.android.livesdk.chatroom.barrage.setting.a b2 = b((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite"));
        this.q = b2;
        this.s = a(b2);
        if (this.q.c() == BarrageSettingArea.CLOSE) {
            this.s = (this.containerView.getHeight() > 0 ? this.containerView.getHeight() : an.a()) / 2;
        }
        this.j.a(new d.b(this.q.b().a(), (int) UIUtils.dip2Px(this.context, 2.0f), this.s, this.t));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(GiftDanmakuEvent giftDanmakuEvent) {
        if (this.m && this.q.a()) {
            this.z.a(giftDanmakuEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean d() {
        if (this.dataCenter != null) {
            return (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", false), Boolean.class, "com.byted.broadcast.lite");
        }
        return false;
    }

    private void e() {
        BarrageSettingArea c2 = this.q.c();
        BarrageSettingFont d2 = this.q.d();
        if (c2 == BarrageSettingArea.FULL) {
            int i = AnonymousClass6.c[d2.ordinal()];
            if (i == 1) {
                a = 5;
                return;
            } else if (i == 2) {
                a = 6;
                return;
            } else {
                if (i != 3) {
                    return;
                }
                a = 15;
                return;
            }
        }
        if (c2 == BarrageSettingArea.HALF) {
            int i2 = AnonymousClass6.c[d2.ordinal()];
            if (i2 == 1) {
                a = 3;
                return;
            } else if (i2 == 2) {
                a = 5;
                return;
            } else {
                if (i2 != 3) {
                    return;
                }
                a = 7;
                return;
            }
        }
        if (c2 == BarrageSettingArea.TOP) {
            int i3 = AnonymousClass6.c[d2.ordinal()];
            if (i3 == 1) {
                a = 2;
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                a = 2;
            }
            a = 2;
            a = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.LandscapeDanmakuBarrageWidget$6, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[BarrageSettingFont.values().length];
            c = iArr;
            try {
                iArr[BarrageSettingFont.BIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[BarrageSettingFont.MID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[BarrageSettingFont.SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[BarrageSettingArea.values().length];
            b = iArr2;
            try {
                iArr2[BarrageSettingArea.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[BarrageSettingArea.HALF.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[BarrageSettingArea.FULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[BarrageSettingArea.CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[MessageType.values().length];
            a = iArr3;
            try {
                iArr3[MessageType.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[MessageType.ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[MessageType.AUDIO_CHAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[MessageType.PRIVILEGE_BARRAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[MessageType.SCREEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a implements n.b {
        private Dialog b;
        private View d;
        private boolean e = true;
        private int c = 0;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            this.d = view;
            this.e = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dl.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.c == 1) {
                boolean z = !this.e;
                this.e = z;
                if (z) {
                    this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_official_danmu_open, "drawable", "ttlive_official_danmu_open"));
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_danmu_is_open, "string", "ttlive_danmu_is_open"));
                    LandscapeDanmakuBarrageWidget.this.contentView.setVisibility(0);
                } else {
                    this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_official_danmu_close, "drawable", "ttlive_official_danmu_close"));
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_danmu_is_closed, "string", "ttlive_danmu_is_closed"));
                    LandscapeDanmakuBarrageWidget.this.contentView.setVisibility(4);
                }
                com.bytedance.android.livesdk.ao.b.dl.setValue(Boolean.valueOf(this.e));
                return;
            }
            if (this.b == null) {
                this.b = new com.bytedance.android.livesdk.chatroom.barrage.a(LandscapeDanmakuBarrageWidget.this.context, new com.bytedance.android.livesdk.official.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$LandscapeDanmakuBarrageWidget$a$YUVqom3PXRuNwweflbXXHlE0JdY
                    @Override // com.bytedance.android.livesdk.official.a
                    public final void onCheckedChanged(boolean z2) {
                        LandscapeDanmakuBarrageWidget.a.this.a(z2);
                    }
                });
            }
            if (!this.b.isShowing()) {
                this.b.show();
            }
            HashMap hashMap = new HashMap();
            hashMap.put("room_orientation", LandscapeDanmakuBarrageWidget.this.d().booleanValue() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h.a().a("landscape_barrage_settings_click", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.s().b("live").f("click").a("live_detail"), Room.class});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z) {
            LandscapeDanmakuBarrageWidget.this.contentView.setVisibility(z ? 0 : 4);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            Dialog dialog = this.b;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.b = null;
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            if (this.e) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.b.class)) {
                this.e = ((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.b) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.b.class, "com.byted.broadcast.lite")).a;
            }
            if (this.e) {
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_official_danmu_open, "drawable", "ttlive_official_danmu_open"));
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_danmu_is_open, "string", "ttlive_danmu_is_open"));
                LandscapeDanmakuBarrageWidget.this.contentView.setVisibility(0);
            } else {
                this.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_official_danmu_close, "drawable", "ttlive_official_danmu_close"));
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_danmu_is_closed, "string", "ttlive_danmu_is_closed"));
                LandscapeDanmakuBarrageWidget.this.contentView.setVisibility(4);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private class b implements n.b {
        private Dialog b;
        private View c;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        b() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            this.c = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.bytedance.android.livesdk.model.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aW.getValue(), com.bytedance.android.livesdk.model.a.class, "com.byted.broadcast.lite")).b(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            a();
            if (this.b == null) {
                this.b = new com.bytedance.android.livesdk.chatroom.barrage.setting.b(LandscapeDanmakuBarrageWidget.this.context);
            }
            this.b.getWindow().setDimAmount(0.0f);
            if (this.b.isShowing()) {
                return;
            }
            this.b.show();
        }

        private void a() {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_landscape_barrage_settings_click", (Map) null, new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class});
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            Dialog dialog = this.b;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.b = null;
        }
    }
}
