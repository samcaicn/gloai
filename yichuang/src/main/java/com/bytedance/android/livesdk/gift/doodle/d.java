package com.bytedance.android.livesdk.gift.doodle;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import kotlin.ab;
import kotlin.jvm.functions.Function2;

/* compiled from: DoodleGiftManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends SimpleGiftPlugin {
    private DoodleWidget a;
    private PanelTopView b;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b c;
    private User d;
    private boolean e;
    private boolean f;
    private BehaviorSubject<Boolean> g;

    private boolean a(Room room) {
        return true;
    }

    public d(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        super(aVar, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.g = BehaviorSubject.createDefault(false);
        this.e = false;
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private void b(Context context) {
        View inflate;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.b != null || context2 == null) {
            return;
        }
        if (e()) {
            inflate = ZeusTransformUtils.inflate(context2, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_doodle_area_new, "layout", "ttlive_layout_doodle_area_new"), (ViewGroup) null, "com.byted.broadcast.lite");
        } else {
            inflate = ZeusTransformUtils.inflate(context2, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_doodle_area, "layout", "ttlive_layout_doodle_area"), (ViewGroup) null, "com.byted.broadcast.lite");
        }
        FrameLayout.LayoutParams a = ae.a(inflate.getLayoutParams());
        a.width = -1;
        a.height = -1;
        PanelTopView panelTopView = new PanelTopView(inflate, a);
        this.b = panelTopView;
        panelTopView.getView().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$d$-Z1l7wGXp2C5Mt34RHPyjNLWQgw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        IGiftInternalService b = com.bytedance.android.livesdk.gift.util.a.b();
        if (b == null || this.c == null) {
            return;
        }
        this.e = true;
        k();
        this.a.b(8);
        this.a.a(0);
        this.a.a(new com.bytedance.android.livesdk.gift.a_.b(this.c.s(), this.d, (String) ZeusTransformUtils.preCheckCast(getB().e("log_enter_live_source"), String.class, "com.byted.broadcast.lite")));
        b.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        this.c = bVar;
        a(true);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        this.c = bVar;
        this.a.a(8);
        this.a.b(8);
        this.g.onNext(false);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        this.c = bVar;
        a(false);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a() {
        if (!this.e) {
            this.a.a(8);
            this.a.b(8);
            this.e = false;
        }
        this.e = false;
        this.c = null;
        this.g.onNext(false);
        this.b = null;
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        this.c = bVar;
        this.a.a(8);
        this.a.b(8);
        this.g.onNext(false);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(User user) {
        this.d = user;
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.core.d b() {
        if (this.a == null) {
            this.a = new DoodleWidget();
        }
        return new com.bytedance.android.livesdk.gift.platform.core.d(null, this.a, 3, true);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public PanelTopViewController<?> c() {
        return new PanelTopViewController<>(this.g, new Function2() { // from class: com.bytedance.android.livesdk.gift.doodle.-$$Lambda$d$epCUqD8qfGrP1gNGASTPreud2Gs
            public final Object invoke(Object obj, Object obj2) {
                ab a;
                a = d.this.a((Boolean) obj, (IPanelTopViewService) obj2);
                return a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ab a(Boolean bool, IPanelTopViewService iPanelTopViewService) {
        IPanelTopViewService iPanelTopViewService2 = (IPanelTopViewService) ZeusTransformUtils.wrapperContextForParams(iPanelTopViewService, IPanelTopViewService.class, "com.byted.broadcast.lite");
        if (bool.booleanValue()) {
            b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            if (this.b != null) {
                f();
                iPanelTopViewService2.a(this.b);
            }
        } else {
            iPanelTopViewService2.b();
        }
        return ab.a;
    }

    private void f() {
        if (this.b == null || this.c == null || !e()) {
            return;
        }
        l.a((HSImageView) ZeusTransformUtils.preCheckCast(this.b.getView().findViewById(ZeusTransformUtils.mapRes(R.id.gift_icon, "id", "gift_icon")), HSImageView.class, "com.byted.broadcast.lite"), this.c.r());
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void d() {
        this.g.onNext(false);
        this.b = null;
        this.a = null;
        super.d();
    }

    private void a(boolean z) {
        IGiftInternalService b = com.bytedance.android.livesdk.gift.util.a.b();
        if (!f(this.c)) {
            if (g()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_doodle_tip, "string", "ttlive_no_doodle_tip"));
                return;
            }
            this.g.onNext(false);
            this.a.a(8);
            this.a.b(8);
            return;
        }
        if (b == null) {
            return;
        }
        if (z) {
            j();
        }
        this.g.onNext(true);
        if (e()) {
            this.a.b(0);
        } else {
            this.a.a(0);
        }
    }

    private boolean g() {
        if (this.f || !ZeusTransformUtils.instanceOf(this.c, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.d.class) || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dD.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.b.dD.setValue(false);
        return true;
    }

    private boolean f(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        com.bytedance.android.livesdk.gift.model.c cVar;
        boolean j;
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(getB().b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Room room = (Room) ZeusTransformUtils.preCheckCast(getB().b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        User user = (User) ZeusTransformUtils.preCheckCast(getB().b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        if (!booleanValue || !a(room) || (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() & 4) != 4 || room == null || room.getOwner() == null || bVar == null || bVar.z() || !((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).isDownloaded(bVar.r()) || !ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class) || !(j = (cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).j())) {
            return false;
        }
        if (cVar.A()) {
            return GiftManager.inst().canSendNobleGift(user, cVar);
        }
        if (cVar.w()) {
            return GiftManager.inst().canSendHonorGift(user, cVar);
        }
        return cVar.x() ? GiftManager.inst().canSendFansClubGift(room.getOwner(), user, cVar) : j;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.SimpleGiftPlugin, com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (cVar.j()) {
            return new com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.d(cVar);
        }
        return super.a(cVar);
    }

    private void j() {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_doodling_gift_canvas_show", hashMap, new Object[]{Room.class, new s()});
    }

    private void k() {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_doodling_gift_click", hashMap, new Object[]{Room.class, new s()});
    }

    public static boolean e() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_SELECT_AND_DOODLE_SETTING.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        return intValue == 3 || intValue == 2;
    }
}
