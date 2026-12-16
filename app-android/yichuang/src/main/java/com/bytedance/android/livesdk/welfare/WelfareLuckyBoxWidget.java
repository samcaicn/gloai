package com.bytedance.android.livesdk.welfare;

import android.content.DialogInterface;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.chatroom.n.r;
import com.bytedance.android.livesdk.chatroom.ui.h;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.chatroom.widget.AnimationLayer;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.welfare.a;
import com.bytedance.android.livesdk.welfare.b;
import com.bytedance.android.livesdk.welfare.model.WelfareLuckyBoxResult;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WelfareLuckyBoxWidget extends LiveRecyclableWidget implements DialogInterface.OnDismissListener, b.a {
    private b a;
    private Disposable b;
    private TextView c;
    private View d;
    private HSImageView e;
    private View f;
    private boolean g = false;
    private IShortTermIndicatorManager h;
    private Disposable i;
    private ShortTermIcon j;
    private a k;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_welfare_lucky_box_banner, "layout", "ttlive_view_welfare_lucky_box_banner");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object... objArr) {
        this.a = new b();
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_welfare_count_down, "id", "tv_welfare_count_down")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_welfare_go, "id", "layout_welfare_go"));
        this.f = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_welfare_count_down, "id", "layout_welfare_count_down"));
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.bg_red_envelope_banner_preview, "id", "bg_red_envelope_banner_preview")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.contentView.setOnClickListener(new h() { // from class: com.bytedance.android.livesdk.welfare.WelfareLuckyBoxWidget.1
            public void a(View view) {
                WelfareLuckyBoxWidget.this.a(view);
            }
        });
        this.k = new a((AnimationLayer) ZeusTransformUtils.preCheckCast(this.containerView.getRootView().findViewById(ZeusTransformUtils.mapRes(R.id.animation_layer, "id", "animation_layer")), AnimationLayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        l.a(this.e, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_bg_welfare_count_donwn.png");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object... objArr) {
        IShortTermIndicatorManager shortTermIndicatorManager = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getShortTermIndicatorManager(this.dataCenter);
        this.h = shortTermIndicatorManager;
        if (shortTermIndicatorManager != null && this.contentView.getParent() != null) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(this.contentView);
        }
        this.a.a((b.a) this);
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        ShortTermIcon shortTermIcon;
        this.a.detachView();
        this.contentView.setVisibility(8);
        this.g = false;
        a(this.b);
        IShortTermIndicatorManager iShortTermIndicatorManager = this.h;
        if (iShortTermIndicatorManager != null && (shortTermIcon = this.j) != null) {
            iShortTermIndicatorManager.remove(shortTermIcon);
        }
        this.h = null;
        this.j = null;
        a(this.i);
        a aVar = this.k;
        if (aVar != null) {
            aVar.a();
            this.k = null;
        }
    }

    public void a(b.C0018b c0018b) {
        WelfareLuckyBoxResult d;
        if (c0018b == null || (d = c0018b.d()) == null || this.g) {
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.c();
        }
        if (TextUtils.isEmpty(d.getE())) {
            return;
        }
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).actionHandler().handle(this.context, d.getE());
    }

    @Override // com.bytedance.android.livesdk.welfare.b.a
    public void c() {
        int i;
        a(this.i);
        final b.C0018b a = this.a.a();
        WelfareLuckyBoxResult d = a == null ? null : a.d();
        if (this.h != null) {
            if (d == null || d.e() || d.f()) {
                this.contentView.setVisibility(8);
                ShortTermIcon shortTermIcon = this.j;
                if (shortTermIcon != null) {
                    this.h.remove(shortTermIcon);
                    this.j = null;
                    return;
                }
                return;
            }
            this.contentView.setPadding(0, an.a(2.0f), 0, 0);
            if (this.j == null) {
                if (a.b() || this.k == null) {
                    this.contentView.setVisibility(0);
                    this.j = new ShortTermIcon(ShortTermIndicatorConfig.ElementType.OfficialInteractiveLuckyBox.typeId, this.contentView);
                    b(a);
                } else {
                    ShortTermIcon shortTermIcon2 = new ShortTermIcon(ShortTermIndicatorConfig.ElementType.OfficialInteractiveLuckyBox.typeId, this.contentView, 1990L);
                    this.j = shortTermIcon2;
                    this.k.a(shortTermIcon2, this.h, new a.InterfaceC0017a() { // from class: com.bytedance.android.livesdk.welfare.WelfareLuckyBoxWidget.2
                        @Override // com.bytedance.android.livesdk.welfare.a.InterfaceC0017a
                        public void a() {
                            WelfareLuckyBoxWidget.this.contentView.setVisibility(0);
                            WelfareLuckyBoxWidget.this.b(a);
                            a.c();
                        }
                    });
                }
                this.h.add(this.j);
            }
            this.containerView.setPadding(0, 0, 0, 0);
            return;
        }
        this.contentView.setPadding(0, 0, 0, 0);
        if (d == null || d.e() || d.f()) {
            this.contentView.setVisibility(8);
            return;
        }
        int[] iArr = new int[2];
        boolean a2 = r.a(this.dataCenter);
        this.containerView.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        if (!a2 || iArr[0] >= an.a(6.0f)) {
            i = 0;
        } else {
            i = an.a(9.0f) - iArr[0];
            this.containerView.setPadding(i, this.containerView.getPaddingTop(), this.containerView.getPaddingRight(), this.containerView.getPaddingBottom());
        }
        if (a.b() || this.k == null) {
            this.contentView.setVisibility(0);
            b(a);
            return;
        }
        rect.left = iArr[0] + i;
        rect.top = iArr[1] - (a2 ? an.a(36.0f) / 2 : 0);
        rect.right = rect.left + an.a(36.0f);
        rect.bottom = rect.top + an.a(36.0f);
        this.k.a(rect, new a.InterfaceC0017a() { // from class: com.bytedance.android.livesdk.welfare.WelfareLuckyBoxWidget.3
            @Override // com.bytedance.android.livesdk.welfare.a.InterfaceC0017a
            public void a() {
                WelfareLuckyBoxWidget.this.contentView.setVisibility(0);
                WelfareLuckyBoxWidget.this.b(a);
                a.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        ShortTermIcon shortTermIcon;
        b bVar = this.a;
        if (bVar == null || this.g) {
            return;
        }
        bVar.e();
        IShortTermIndicatorManager iShortTermIndicatorManager = this.h;
        if (iShortTermIndicatorManager != null && (shortTermIcon = this.j) != null) {
            com.bytedance.android.livesdk.chatroom.indicator.shortterm.h.b(this.j, iShortTermIndicatorManager.indexOf(shortTermIcon));
        }
        if (!((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
            d();
        } else {
            this.a.a(new Runnable() { // from class: com.bytedance.android.livesdk.welfare.WelfareLuckyBoxWidget.4
                @Override // java.lang.Runnable
                public void run() {
                    WelfareLuckyBoxWidget welfareLuckyBoxWidget = WelfareLuckyBoxWidget.this;
                    welfareLuckyBoxWidget.a(welfareLuckyBoxWidget.a.a());
                    WelfareLuckyBoxWidget.this.contentView.setVisibility(8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b.C0018b c0018b) {
        if (c0018b == null || c0018b.d() == null) {
            return;
        }
        this.a.d();
        WelfareLuckyBoxResult d = c0018b.d();
        if (d.h()) {
            e();
            return;
        }
        if (d.g()) {
            this.e.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(0);
            this.c.setVisibility(0);
            this.g = true;
            Observable<Integer> a = c0018b.a();
            if (a != null) {
                this.i = ((y) ZeusTransformUtils.preCheckCast(a.as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareLuckyBoxWidget$FC3ghtSpcnpX2CTO6u72KkskfLc
                    public final void accept(Object obj) {
                        WelfareLuckyBoxWidget.this.a((Integer) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareLuckyBoxWidget$KZV7u2CXM24z5stbAqYVKenTlIw
                    public final void accept(Object obj) {
                        com.bytedance.android.live.core.b.a.b("OfficialLuckyBoxWidget", (Throwable) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) throws Exception {
        if (num.intValue() <= 0) {
            e();
            b bVar = this.a;
            if (bVar != null) {
                bVar.a((Runnable) null);
                return;
            }
            return;
        }
        this.c.setText(br.e(num.intValue()));
    }

    private void d() {
        this.b = ((y) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_red_envelope, "string", "ttlive_login_dialog_red_envelope"))).setFromType(5).setEnterFrom("event_welfare").setActionType("red_envelope").setSource("red_package").build()).as(d.a(this.contentView)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    private void e() {
        this.g = false;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.e.setVisibility(8);
        a(this.i);
    }

    private void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }
}
