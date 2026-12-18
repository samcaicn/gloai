package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.barrage.IBarrageWidget;
import com.bytedance.android.livesdk.chatroom.barrage.LandscapeBarrageFactory;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.bytedance.android.livesdk.setting.AdminDanmakuSettingConfig;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BarrageWidget extends IBarrageWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, j, com.ss.ugc.live.b.a.c_.g {
    private com.ss.ugc.live.barrage.controller.AbsBarrageController l;
    private BarrageLayout m;
    private com.bytedance.android.livesdk.chatroom.barrage.viewholder.c n;
    private com.bytedance.android.livesdk.chatroom.barrage.viewholder.f o;
    private LandscapeBarrageFactory p;
    private AdminDanmakuSettingConfig q;
    private final float a = 30.0f;
    private final float b = 61.0f;
    private final float c = 50.0f;
    private final float d = 6.0f;
    private final float e = 42.0f;
    private boolean f = false;
    private int g = 0;
    private final float i = 6.0f;
    private final Deque<com.bytedance.android.livesdk.message.model.i> j = new LinkedList();
    private final a.b k = new a.b(NormalGiftView.ALPHA_255, an.a(8.0f), 0, new com.ss.ugc.live.barrage.b.b(3), AsyncTask.THREAD_POOL_EXECUTOR);
    private CompositeDisposable r = new CompositeDisposable();
    private d.h s = new d.h() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BarrageWidget$VlE_SmsbW8wWGqolMO-qhNBQM8Q
        public final float getSpeed(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
            float a;
            a = BarrageWidget.a(aVar);
            return a;
        }
    };

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
        return (ZeusTransformUtils.instanceOf(aVar, d.e.class) && ((d.e) ZeusTransformUtils.preCheckCast(aVar, d.e.class, "com.byted.broadcast.lite")).a()) ? 1.4f : 1.0f;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -2104158356:
                if (a.equals("data_xt_landscape_tab_change")) {
                    c = 0;
                    break;
                }
                break;
            case -2034855137:
                if (a.equals("cmd_normal_gift_layout_bottom_margin_update")) {
                    c = 1;
                    break;
                }
                break;
            case -1540323875:
                if (a.equals("cmd_pk_state_change")) {
                    c = 2;
                    break;
                }
                break;
            case -1349952138:
                if (a.equals("data_hiboard_showing")) {
                    c = 3;
                    break;
                }
                break;
            case 294674590:
                if (a.equals("data_keyboard_status_douyin")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
                    UIUtils.setViewVisibility(this.contentView, 8);
                    return;
                } else {
                    UIUtils.setViewVisibility(this.contentView, 0);
                    return;
                }
            case 1:
                if (dVar.b() == null || !ZeusTransformUtils.instanceOf(dVar.b(), bj.class)) {
                    return;
                }
                a((bj) ZeusTransformUtils.preCheckCast(dVar.b(), bj.class, "com.byted.broadcast.lite"));
                return;
            case 2:
                if (dVar.b() != null) {
                    a((u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 3:
                if (dVar.b() != null) {
                    UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                    return;
                }
                return;
            case 4:
                if (dVar.b() != null) {
                    UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void a(com.bytedance.android.livesdk.message.model.i iVar) {
        if (this.j.size() >= 200) {
            Iterator<com.bytedance.android.livesdk.message.model.i> it = this.j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.android.livesdk.message.model.i iVar2 = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(iVar2, eg.class) && !((eg) ZeusTransformUtils.preCheckCast(iVar2, eg.class, "com.byted.broadcast.lite")).e()) {
                    it.remove();
                    break;
                }
            }
        }
        if (this.j.size() >= 200) {
            this.j.removeLast();
        }
        if (ZeusTransformUtils.instanceOf(iVar, eg.class)) {
            if (((eg) ZeusTransformUtils.preCheckCast(iVar, eg.class, "com.byted.broadcast.lite")).e()) {
                this.j.addFirst(iVar);
                return;
            } else {
                this.j.addLast(iVar);
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(iVar, dc.class)) {
            this.j.addLast(iVar);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_widget, "layout", "ttlive_layout_barrage_widget");
    }

    public void a(Object... objArr) {
        this.m = (BarrageLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.barrage_view, "id", "barrage_view")), BarrageLayout.class, "com.byted.broadcast.lite");
        LandscapeBarrageFactory landscapeBarrageFactory = new LandscapeBarrageFactory(this.context);
        this.p = landscapeBarrageFactory;
        landscapeBarrageFactory.a(this.m);
        this.q = new AdminDanmakuSettingConfig(null, BarrageSettingFont.PORTRAIT, Float.valueOf(100.0f));
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PRIVILEGE_BARRAGE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.l = new com.ss.ugc.live.barrage.controller.ScrollBarrageController(this.m, new d.b((int) UIUtils.dip2Px(this.context, 30.0f), 0, (int) UIUtils.dip2Px(this.context, 61.0f), 5000), false, this.s);
        } else {
            this.l = new com.ss.ugc.live.barrage.c.c(this.m, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_live_barrage_line_height, "dimen", "ttlive_live_barrage_line_height")), 2, 5000);
        }
        this.l.a(new a.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.BarrageWidget.1
            public void a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
                if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) == null) {
                    return;
                }
                if (BarrageWidget.this.l.a() == 1) {
                    ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStart("barrage", (Map) null);
                }
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("show_barrage");
                com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "onBarrageShow");
            }

            public void b(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
                if (BarrageWidget.this.l.a() == 0 && com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
                    ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("barrage");
                }
                com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "onBarrageHide,  tryAddBarrage");
                BarrageWidget.this.c();
            }

            public void a(String str, String str2) {
                HashMap hashMap = new HashMap();
                hashMap.put("event_name", "on_barrage_print_info");
                hashMap.put("tag", str);
                hashMap.put("msg", str2);
                com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", hashMap);
            }
        });
        this.m.a(this.l);
        this.o = new com.bytedance.android.livesdk.chatroom.barrage.viewholder.f(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_admin_new, "layout", "ttlive_layout_barrage_admin_new"), (ViewGroup) null, "com.byted.broadcast.lite"), this.q);
    }

    public void b(Object... objArr) {
        this.dataCenter.a("data_xt_landscape_tab_change", this);
        this.dataCenter.a("data_hiboard_showing", this);
        this.dataCenter.b("data_keyboard_status_douyin", this);
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PRIVILEGE_BARRAGE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.dataCenter.a("cmd_pk_state_change", this);
            this.dataCenter.a("cmd_normal_gift_layout_bottom_margin_update", this, true);
            a(this.g, this.f);
            if (getH() != null && getH().i() != null) {
                getH().i().a(new Function1() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BarrageWidget$61b1kPWPaiUtB9WjpMksd4sjBuk
                    public final Object invoke(Object obj) {
                        ab b;
                        b = BarrageWidget.this.b((com.ss.ugc.live.b.a.c_.d) obj);
                        return b;
                    }
                });
            }
        }
        if (getH() != null && getH().i() != null) {
            getH().i().a(new Function1() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BarrageWidget$h5ixWl6E7uFIlAGdWxA8k5s7zjA
                public final Object invoke(Object obj) {
                    ab a;
                    a = BarrageWidget.this.a((com.ss.ugc.live.b.a.c_.d) obj);
                    return a;
                }
            });
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab b(com.ss.ugc.live.b.a.c_.d dVar) {
        ((com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")).a(MessageType.PRIVILEGE_BARRAGE.getIntType(), this);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab a(com.ss.ugc.live.b.a.c_.d dVar) {
        ((com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")).a(MessageType.SCREEN.getIntType(), this);
        return null;
    }

    public void a_() {
        this.dataCenter.a(this);
        BarrageLayout barrageLayout = this.m;
        if (barrageLayout != null) {
            barrageLayout.a();
        }
        this.j.clear();
        this.l.b();
        this.r.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.ss.ugc.live.barrage.controller.AbsBarrageController aVar;
        if (!isViewValid() || this.m == null || (aVar = this.l) == null || aVar.a() >= 10 || this.j.isEmpty()) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "tryAddBarrage failed");
            return;
        }
        com.bytedance.android.livesdk.message.model.i iVar = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(this.j.removeFirst(), com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iVar, eg.class)) {
            a((eg) ZeusTransformUtils.preCheckCast(iVar, eg.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(iVar, dc.class)) {
            a((dc) ZeusTransformUtils.preCheckCast(iVar, dc.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(eg egVar) {
        com.bytedance.android.livesdk.chatroom.barrage.viewholder.c cVar;
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_BARRAGE_VIEW_REUSE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (cVar = this.n) != null) {
                this.n = null;
            } else {
                cVar = new com.bytedance.android.livesdk.chatroom.barrage.viewholder.c(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_normal, "layout", "ttlive_layout_barrage_normal"), (ViewGroup) null, "com.byted.broadcast.lite"), this);
            }
            cVar.a(egVar);
            com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage gVar = new com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage(cVar.a, this.k);
            cVar.a(egVar, gVar);
            gVar.b(egVar.e());
            final UserProfileEvent userProfileEvent = new UserProfileEvent(egVar.d());
            userProfileEvent.mSource = UserProfileEvent.SOURCE_BARRAGE;
            userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_BARRAGE);
            if (egVar.d() != null && !TextUtils.isEmpty(egVar.d().getSecUid())) {
                userProfileEvent.mCommentReportModel = new com.bytedance.android.livesdk.chatroom.event.g(egVar.d().getSecUid(), egVar.g(), egVar.getMessageId(), 2);
            } else {
                userProfileEvent.mCommentReportModel = new com.bytedance.android.livesdk.chatroom.event.g(egVar.d() == null ? "" : egVar.d().getId(), egVar.g(), egVar.getMessageId(), 2);
            }
            gVar.a(new a.c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.BarrageWidget.2
                public void a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar, float f, float f2) {
                }

                public void b(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar, float f, float f2) {
                    com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
                }
            });
            com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "tryAddBarrage success, message id: " + egVar.getMessageId());
            this.l.a(gVar, egVar.e());
            return;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ENABLE_BARRAGE_VIEWHOLDER_RECREATED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.o = new com.bytedance.android.livesdk.chatroom.barrage.viewholder.f(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_admin_new, "layout", "ttlive_layout_barrage_admin_new"), (ViewGroup) null, "com.byted.broadcast.lite"), this.q);
        } else if (this.o == null) {
            this.o = new com.bytedance.android.livesdk.chatroom.barrage.viewholder.f(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_barrage_admin_new, "layout", "ttlive_layout_barrage_admin_new"), (ViewGroup) null, "com.byted.broadcast.lite"), this.q);
        }
        this.o.a(egVar, true, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().equals(egVar.d().getId()));
        com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage a = this.o.a();
        com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "tryAddBarrage success, message id: " + egVar.getMessageId());
        this.l.a(a, false);
    }

    private void a(dc dcVar) {
        com.ss.ugc.live.barrage.barrage.AbsBarrage a;
        PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig = new PrivilegeDanmakuSettingConfig(BarrageSettingArea.HALF, BarrageSettingFont.PORTRAIT, 100.0f);
        privilegeDanmakuSettingConfig.a(new int[]{0, 1});
        if (!ZeusTransformUtils.instanceOf(this.l, com.ss.ugc.live.barrage.controller.ScrollBarrageController.class) || (a = this.p.a(dcVar, (com.ss.ugc.live.barrage.controller.ScrollBarrageController) ZeusTransformUtils.preCheckCast(this.l, com.ss.ugc.live.barrage.controller.ScrollBarrageController.class, "com.byted.broadcast.lite"), this.s, true, privilegeDanmakuSettingConfig)) == null) {
            return;
        }
        this.l.a(a, false);
    }

    private void d() {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(ToolbarLandscapeBlockEvent.class).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BarrageWidget$0IfvHTIJu9Wnk8MjBhG7Ps-7ZKw
            public final void accept(Object obj) {
                BarrageWidget.this.a((ToolbarLandscapeBlockEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        if (toolbarLandscapeBlockEvent.getA()) {
            this.containerView.setVisibility(8);
        } else {
            this.containerView.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public String j_() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.b(j_(), th.toString());
    }

    public void a(com.bytedance.android.livesdk.chatroom.barrage.viewholder.c cVar) {
        this.n = cVar;
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (isViewValid()) {
            com.bytedance.android.livesdk.message.model.i iVar = (com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite");
            if (iVar.getMessageType() == MessageType.PRIVILEGE_BARRAGE) {
                if (TextUtils.isEmpty(((dc) ZeusTransformUtils.preCheckCast(iVar, dc.class, "com.byted.broadcast.lite")).b)) {
                    return;
                }
                a(iVar);
                c();
                return;
            }
            if (iVar.getMessageType() == MessageType.SCREEN) {
                eg egVar = (eg) ZeusTransformUtils.preCheckCast(bVar2, eg.class, "com.byted.broadcast.lite");
                if (TextUtils.isEmpty(egVar.g())) {
                    return;
                }
                a((com.bytedance.android.livesdk.message.model.i) egVar);
                com.bytedance.android.livesdk.log.j.b().a("ttlive_barrage", "onScreenMessage, message id: " + egVar.getMessageId() + ", wait list size: " + this.j.size());
                c();
            }
        }
    }

    public void a(bj bjVar) {
        if (isViewValid()) {
            boolean z = false;
            try {
                z = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            } catch (Exception unused) {
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_MESSAGE_LAYOUT_OPTIMIZE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !e() || bjVar.b || z) {
                if (e() && !bjVar.b && z) {
                    return;
                }
                int a = bjVar.a();
                this.g = a;
                a(a, this.f);
            }
        }
    }

    private boolean e() {
        if (this.dataCenter == null) {
            return false;
        }
        return com.bytedance.android.live.liveinteract.api.l.b(((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 4);
    }

    public void a(u uVar) {
        int i = uVar.a;
        if (i == 0) {
            this.f = true;
        } else if (i == 1) {
            this.f = false;
        }
        if (isViewValid()) {
            a(this.g, this.f);
        }
    }

    private void a(int i, boolean z) {
        int a;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.m.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (!z) {
            a = an.a(112.0f);
        } else {
            a = an.a(96.0f);
        }
        layoutParams.bottomMargin = i + a;
        this.m.setLayoutParams(layoutParams);
        com.ss.ugc.live.barrage.controller.AbsBarrageController aVar = this.l;
        if (aVar == null || !ZeusTransformUtils.instanceOf(aVar, com.ss.ugc.live.barrage.controller.ScrollBarrageController.class)) {
            return;
        }
        ((com.ss.ugc.live.barrage.controller.ScrollBarrageController) ZeusTransformUtils.preCheckCast(this.l, com.ss.ugc.live.barrage.controller.ScrollBarrageController.class, "com.byted.broadcast.lite")).a(new d.b((int) UIUtils.dip2Px(this.context, z ? 61.0f : 30.0f), 0, (int) UIUtils.dip2Px(this.context, 61.0f), 5000));
    }
}
