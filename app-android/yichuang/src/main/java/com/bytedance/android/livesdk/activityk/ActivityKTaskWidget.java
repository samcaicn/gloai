package com.bytedance.android.livesdk.activityk;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.activityk.a;
import com.bytedance.android.livesdk.activityk.b;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskResult;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.chatroom.ui.h;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.widget.AnimationLayer;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ActivityKTaskWidget extends LiveRecyclableWidget implements DialogInterface.OnDismissListener, Observer<d>, b.InterfaceC0038b {
    private b a;
    private Disposable b;
    private TextView c;
    private View d;
    private View e;
    private View f;
    private boolean g = false;
    private IShortTermIndicatorManager h;
    private Disposable i;
    private ShortTermIcon j;
    private a k;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_activityk_task, "layout", "ttlive_view_activityk_task");
    }

    public void a(Object... objArr) {
        this.a = new b();
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_activityk_count_down, "id", "tv_activityk_count_down")), TextView.class, "com.byted.broadcast.lite");
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_go, "id", "layout_activityk_go"));
        this.f = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_activityk_count_down, "id", "layout_activityk_count_down"));
        this.e = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.bg_activityk_preview, "id", "bg_activityk_preview"));
        this.contentView.setOnClickListener(new h() { // from class: com.bytedance.android.livesdk.activityk.ActivityKTaskWidget.1
            @Override // com.bytedance.android.livesdk.chatroom.ui.h
            public void a(View view) {
                ActivityKTaskWidget.this.a(view);
            }
        });
        this.k = new a((AnimationLayer) ZeusTransformUtils.preCheckCast(this.containerView.getRootView().findViewById(ZeusTransformUtils.mapRes(R.id.animation_layer, "id", "animation_layer")), AnimationLayer.class, "com.byted.broadcast.lite"));
    }

    public void b(Object... objArr) {
        IShortTermIndicatorManager shortTermIndicatorManager = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getShortTermIndicatorManager(this.dataCenter);
        this.h = shortTermIndicatorManager;
        if (shortTermIndicatorManager != null && this.contentView.getParent() != null) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).removeView(this.contentView);
        }
        this.a.a2((b.InterfaceC0038b) this);
        this.dataCenter.b("data_keyboard_status_douyin", this);
    }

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

    public void a(b.a aVar) {
        ActivityKTaskResult d;
        if (aVar == null || (d = aVar.d()) == null || this.g || TextUtils.isEmpty(d.getE())) {
            return;
        }
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle(this.context, d.getE());
    }

    @Override // com.bytedance.android.livesdk.activityk.b.InterfaceC0038b
    public void b() {
        int i;
        a(this.i);
        final b.a a = this.a.a();
        ActivityKTaskResult d = a == null ? null : a.d();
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
                    this.k.a(shortTermIcon2, this.h, new a.InterfaceC0037a() { // from class: com.bytedance.android.livesdk.activityk.ActivityKTaskWidget.2
                        @Override // com.bytedance.android.livesdk.activityk.a.InterfaceC0037a
                        public void a() {
                            ActivityKTaskWidget.this.contentView.setVisibility(0);
                            ActivityKTaskWidget.this.b(a);
                            a.c();
                        }
                    });
                }
                this.h.add(this.j);
            } else {
                b(a);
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
        this.k.a(rect, new a.InterfaceC0037a() { // from class: com.bytedance.android.livesdk.activityk.ActivityKTaskWidget.3
            @Override // com.bytedance.android.livesdk.activityk.a.InterfaceC0037a
            public void a() {
                ActivityKTaskWidget.this.contentView.setVisibility(0);
                ActivityKTaskWidget.this.b(a);
                a.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        f user;
        ShortTermIcon shortTermIcon;
        if (this.a == null || this.g) {
            return;
        }
        IShortTermIndicatorManager iShortTermIndicatorManager = this.h;
        if (iShortTermIndicatorManager != null && (shortTermIcon = this.j) != null) {
            ShortTermIndicatorUtils.b(this.j, iShortTermIndicatorManager.indexOf(shortTermIcon));
        }
        if (e.a(IUserService.class) != null && (user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user()) != null && !user.d()) {
            c();
        } else {
            this.a.a(new Runnable() { // from class: com.bytedance.android.livesdk.activityk.ActivityKTaskWidget.4
                @Override // java.lang.Runnable
                public void run() {
                    if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ActivityKTaskWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_network_error, "string", "ttlive_core_load_status_network_error"));
                        return;
                    }
                    ActivityKTaskWidget activityKTaskWidget = ActivityKTaskWidget.this;
                    activityKTaskWidget.a(activityKTaskWidget.a.a());
                    ActivityKTaskWidget.this.contentView.setVisibility(8);
                    if (ActivityKTaskWidget.this.j == null || ActivityKTaskWidget.this.h == null) {
                        return;
                    }
                    ActivityKTaskWidget.this.h.remove(ActivityKTaskWidget.this.j);
                    ActivityKTaskWidget.this.j = null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(b.a aVar) {
        if (aVar == null || aVar.d() == null) {
            return;
        }
        this.a.c();
        ActivityKTaskResult d = aVar.d();
        if (d.h()) {
            d();
            return;
        }
        if (d.g()) {
            this.e.setVisibility(8);
            this.d.setVisibility(8);
            this.f.setVisibility(0);
            this.c.setVisibility(0);
            this.g = true;
            Observable<Integer> a = aVar.a();
            if (a != null) {
                this.i = ((y) ZeusTransformUtils.preCheckCast(a.as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$ActivityKTaskWidget$QohHo3PeYGBISpvItp7N-4JzAhg
                    public final void accept(Object obj) {
                        ActivityKTaskWidget.this.a((Integer) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$ActivityKTaskWidget$_PNr15zBrFHY4zAstMzq9cdv9-s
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
            d();
            b bVar = this.a;
            if (bVar != null) {
                bVar.a((Runnable) null);
            }
            this.a.e();
            return;
        }
        this.c.setText(br.e(num.intValue()));
    }

    private void c() {
        this.b = ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_red_envelope, "string", "ttlive_login_dialog_red_envelope"))).setFromType(5).setEnterFrom("live_merge_activity").setActionType("red_envelope").setSource("red_package").build()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.contentView)), y.class, "com.byted.broadcast.lite")).a();
    }

    private void d() {
        this.g = false;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.e.setVisibility(8);
        a(this.i);
    }

    private void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_keyboard_status_douyin")) {
            UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
        }
    }
}
