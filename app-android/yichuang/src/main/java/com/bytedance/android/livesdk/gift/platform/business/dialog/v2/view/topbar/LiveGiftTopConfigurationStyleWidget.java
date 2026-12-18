package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftTopDetailWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftTopConfigurationStyleWidget extends LiveRecyclableWidget implements Observer<d> {
    private final r a;
    private View b;
    private View c;
    private LiveGiftTopDetailWidget d;
    private View e;
    private LiveGiftGroupView f;
    private LiveGiftGroupViewNew g;
    private LiveTopDefaultView h;
    private View i;
    private View j;
    private long k;

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public LiveGiftTopConfigurationStyleWidget(r rVar) {
        this.a = rVar;
    }

    public void a(Object[] objArr) {
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.gift_honor_level_container, "id", "gift_honor_level_container"));
        this.c = findViewById(ZeusTransformUtils.mapRes(R.id.gitf_top_detail_container, "id", "gitf_top_detail_container"));
        this.f = (LiveGiftGroupView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_container, "id", "gift_group_container")), LiveGiftGroupView.class, "com.byted.broadcast.lite");
        this.g = (LiveGiftGroupViewNew) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.gift_group_container_new, "id", "gift_group_container_new")), LiveGiftGroupViewNew.class, "com.byted.broadcast.lite");
        this.h = (LiveTopDefaultView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.default_text, "id", "default_text")), LiveTopDefaultView.class, "com.byted.broadcast.lite");
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.close_btn_view, "id", "close_btn_view"));
        this.j = findViewById(ZeusTransformUtils.mapRes(R.id.top_gift_divider, "id", "top_gift_divider"));
        this.d = new LiveGiftTopDetailWidget();
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            this.e.setBackground(null);
            this.e.setBackgroundColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_transparent, "color", "ttlive_transparent")));
            this.j.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_panel_divider, "drawable", "ttlive_bg_gift_panel_divider")));
        }
        LiveAccessibilityHelper.a(this.e, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_close, "string", "ttlive_a11y_close")));
    }

    public void b(Object[] objArr) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.f.a(this.a, room);
        this.g.a(this.a, room);
        this.h.setViewModel(this.a);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            b();
            c();
        }
        if (this.h.a(Boolean.valueOf(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()))) {
            a(this.h);
        } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(this.b, true);
        }
        this.dataCenter.a("data_first_charge_in_room", new androidx.lifecycle.Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$unr7wb-mdpSEr-kO5VC_yRpwN38
            public final void onChanged(Object obj) {
                LiveGiftTopConfigurationStyleWidget.this.a((d) obj);
            }
        });
        this.a.a((LifecycleOwner) this, new androidx.lifecycle.Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftTopConfigurationStyleWidget$ZZDcXz4fUzpybzDwRgexUmNnZ5E
            public final void onChanged(Object obj) {
                LiveGiftTopConfigurationStyleWidget.this.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GiftTabViewModel", this, new androidx.lifecycle.Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftTopConfigurationStyleWidget$BaT9KuT2fQr9ruXE7J2UB1O1f64
            public final void onChanged(Object obj) {
                LiveGiftTopConfigurationStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", this, new androidx.lifecycle.Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftTopConfigurationStyleWidget$BaT9KuT2fQr9ruXE7J2UB1O1f64
            public final void onChanged(Object obj) {
                LiveGiftTopConfigurationStyleWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.-$$Lambda$LiveGiftTopConfigurationStyleWidget$Zhyp358OBvtxuts47vJAPB4cOrs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveGiftTopConfigurationStyleWidget.b(view);
            }
        });
        this.e.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.g.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.rightMargin = (int) bs.b(this.context, 16.0f);
        this.g.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.c.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams2.rightMargin = (int) bs.b(this.context, 16.0f);
        this.c.setLayoutParams(marginLayoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(View view) {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.d());
    }

    private void b() {
        enableSubWidgetManager();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.gitf_top_detail_container, "id", "gitf_top_detail_container"), this.d);
    }

    private void c() {
        enableSubWidgetManager();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.gift_honor_level_container, "id", "gift_honor_level_container"), new LiveGiftHonorLevelWidget(this.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GiftStateMachineConfig.g gVar) {
        b<?> d;
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        boolean d2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.g.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.b.class)) {
            if (this.h.a(Boolean.valueOf(d2))) {
                a(this.h);
            } else if (((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(this.a.s(), false)) {
                a(this.b, true);
            }
            this.k = 0L;
        }
        if (!ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.f.class) || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_NEW_GROUP, true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (d = glide.d()) == null || this.k == d.s()) {
            return;
        }
        this.k = d.s();
        if (this.g.a(d)) {
            a(this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        if (eVar == null) {
            return;
        }
        boolean d = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
        int a = eVar.a();
        if (a != 1 && a != 2 && a != 3) {
            if (a == 5) {
                b b = eVar.b();
                if (b == null || this.k == b.s()) {
                    return;
                }
                this.k = b.s();
                if (this.g.a(b)) {
                    a(this.g);
                    return;
                }
                return;
            }
            if (a != 6 && a != 7) {
                return;
            }
        }
        if (this.h.a(Boolean.valueOf(d))) {
            a(this.h);
        } else if (((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(this.a.s(), false)) {
            a(this.b, true);
        }
        this.k = 0L;
    }

    private void a(View view) {
        a(view, false);
    }

    private void a(View view, boolean z) {
        if (view == null) {
            return;
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.i = view;
        view.setVisibility(0);
        this.c.setVisibility(z ? 0 : 8);
    }

    public void a_() {
        this.a.a((LifecycleOwner) this);
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) this);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_top_widget, "layout", "ttlive_base_gift_top_widget");
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_first_charge_in_room") && ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(this.a.s(), true)) {
            a(this.b, true);
        }
    }
}
