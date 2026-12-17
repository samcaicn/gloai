package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.k;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.q;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.model.interact.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.MessageTextUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkPKMvpWidget extends LinkCrossRoomWidget.SubWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, q.a {
    public int d;
    public int e;
    private ViewGroup f;
    private HSImageView g;
    private TextView h;
    private Disposable i;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a<LinearLayout> j;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a<LinearLayout> k;
    private List<a> l;
    private List<a> m;
    private BaseWebDialogFragment n;
    private q o;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b p;
    private ObjectAnimator q;
    private ObjectAnimator r;
    private int s;
    private CompositeDisposable t;
    private View u;
    private boolean v;
    private boolean w;
    private int x;
    private int y;
    private boolean z;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public LinkPKMvpWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = null;
        this.t = new CompositeDisposable();
        this.x = -1;
        this.z = true;
        this.d = an.a(4.0f);
        this.e = an.a(20.0f);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1741072192:
                if (a2.equals("cmd_pk_team_task_notice_is_showing")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1540323875:
                if (a2.equals("cmd_pk_state_change")) {
                    c2 = 1;
                    break;
                }
                break;
            case -81738768:
                if (a2.equals("cmd_adjust_video_interact_stream_bottom")) {
                    c2 = 2;
                    break;
                }
                break;
            case 1608385910:
                if (a2.equals("cmd_pk_show_interface")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1619041129:
                if (a2.equals("cmd_pk_mvp_show_list")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                a(booleanValue);
                this.z = !booleanValue;
                return;
            case 1:
                e();
                return;
            case 2:
                if (dVar != null) {
                    com.bytedance.android.live.core.b.a.b("LinkPKMvpWidget", "video interact stream bottom changed: " + dVar.b());
                }
                a(2000L);
                return;
            case 3:
                d();
                return;
            case 4:
                b(true);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.v = true;
        this.y = 0;
        this.u = findViewById(ZeusTransformUtils.mapRes(R.id.content_layout, "id", "content_layout"));
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.mvp_punish_notification, "id", "mvp_punish_notification")), ViewGroup.class, "com.byted.broadcast.lite");
        this.f = viewGroup;
        this.g = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.img_avatar, "id", "img_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b bVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b(this.f4483a, this.contentView);
        this.p = bVar;
        this.j = bVar.a(ZeusTransformUtils.mapRes(R.id.left_mvp_container, "id", "left_mvp_container")).a(new a.c() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$1YhXj2td9UbMs8vA7f1LYSXvY4I
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.c
            public final void onInit(View view) {
                LinkPKMvpWidget.this.b((LinearLayout) view);
            }
        }).a("data_pk_mvp_list_anchor", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$mKlyrTbQgJ04N4SWeOQZ58s1ss8
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKMvpWidget.this.b((LinearLayout) view, (List) obj);
            }
        }).a("data_pk_state", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$mEu2faSc-Ky_vmV5p7xHzwpckXw
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKMvpWidget.this.b((LinearLayout) view, (c.f) obj);
            }
        }).a();
        this.k = this.p.a(ZeusTransformUtils.mapRes(R.id.right_mvp_container, "id", "right_mvp_container")).a(new a.c() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$SW9S99bpCxoeAGeBLTXBAy7q4t8
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.c
            public final void onInit(View view) {
                LinkPKMvpWidget.this.a((LinearLayout) view);
            }
        }).a("data_pk_mvp_list_guest", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$TVq__gwSj_oJIs0xGaUuNwoEnoA
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKMvpWidget.this.a((LinearLayout) view, (List) obj);
            }
        }).a("data_pk_state", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$m-WIBkbWM6iUfHXRKJy6rFqYJUM
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKMvpWidget.this.a((LinearLayout) view, (c.f) obj);
            }
        }).a();
        a(true, true);
        this.f4483a.a("cmd_pk_mvp_show_list", this).a("cmd_pk_show_interface", this).a("cmd_pk_team_task_notice_is_showing", this);
        q qVar = new q(this.dataCenter);
        this.o = qVar;
        qVar.a((q.a) this);
        if (this.f4485c) {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LinearLayout linearLayout) {
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$AdlosR8aeUbOnsWMg92h84dms98
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkPKMvpWidget.this.c(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LinearLayout linearLayout, List list) {
        a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), this.l, linearLayout, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LinearLayout linearLayout, c.f fVar) {
        if (fVar == c.f.PENAL) {
            a((List) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_mvp_list_anchor"), List.class, "com.byted.broadcast.lite"), this.l, linearLayout, true);
        } else if (fVar == c.f.FINISHED) {
            linearLayout.setVisibility(8);
        }
        if (fVar != c.f.DISABLED) {
            this.y = 0;
            if (fVar == c.f.PK) {
                c();
            } else {
                a(3000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LinearLayout linearLayout) {
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$KQVLdgl5Az5f8KeKquKgOUvUHLg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkPKMvpWidget.this.b(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LinearLayout linearLayout, List list) {
        a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), this.m, linearLayout, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LinearLayout linearLayout, c.f fVar) {
        if (fVar == c.f.PENAL) {
            a((List) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_mvp_list_guest"), List.class, "com.byted.broadcast.lite"), this.m, linearLayout, false);
        } else if (fVar == c.f.FINISHED) {
            linearLayout.setVisibility(8);
        }
    }

    private void a(long j) {
        View view = this.u;
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget.1
                @Override // java.lang.Runnable
                public void run() {
                    LinkPKMvpWidget.this.e();
                }
            }, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.u != null && this.v && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_MESSAGE_LAYOUT_OPTIMIZE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.u.postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget.2
                @Override // java.lang.Runnable
                public void run() {
                    if (LinkPKMvpWidget.this.y != 0) {
                        LinkPKMvpWidget.this.e();
                    } else {
                        LinkPKMvpWidget.this.c();
                    }
                }
            }, 3000L);
        }
    }

    public void onDestroy() {
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.q;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.v = false;
        this.o.detachView();
        this.f4483a.a(this);
        this.p.a();
        CompositeDisposable compositeDisposable = this.t;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        super.onDestroy();
    }

    private void a(List<MvpListInfo.MvpExtra> list, List<a> list2, LinearLayout linearLayout, boolean z) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list3)) {
            if (z) {
                a(true, false);
                return;
            } else {
                a(false, true);
                return;
            }
        }
        if (list4.size() > list3.size()) {
            if (z) {
                a(true, false);
            } else {
                a(false, true);
            }
        }
        while (linearLayout.getChildCount() < list3.size()) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_mvp, "layout", "ttlive_view_pk_mvp"), linearLayout, false, "com.byted.broadcast.lite");
            if (z) {
                linearLayout.addView(inflate, 0);
            } else {
                linearLayout.addView(inflate);
            }
            list4.add(new a(inflate));
        }
        c.e eVar = (c.e) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_result"), c.e.class, "com.byted.broadcast.lite");
        for (int i = 0; i < list3.size(); i++) {
            ((a) ZeusTransformUtils.preCheckCast(list4.get(i), a.class, "com.byted.broadcast.lite")).a((MvpListInfo.MvpExtra) ZeusTransformUtils.preCheckCast(list3.get(i), MvpListInfo.MvpExtra.class, "com.byted.broadcast.lite"), z, i, eVar);
        }
    }

    private void d() {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_BRAND_OPT_AUDIENCE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2 && !this.f4485c) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setVisibility(8);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setVisibility(8);
        } else {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setVisibility(0);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setVisibility(0);
        }
    }

    private void a(boolean z) {
        if (z) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setAlpha(0.2f);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setAlpha(0.2f);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setClickable(false);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setClickable(false);
            return;
        }
        ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).setClickable(true);
        ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        boolean z;
        try {
            z = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (RuntimeException unused) {
            z = false;
        }
        if (this.u != null) {
            if (z || ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_MESSAGE_LAYOUT_OPTIMIZE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.s = h();
                if (n() || this.v) {
                    this.u.post(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget.3
                        @Override // java.lang.Runnable
                        public void run() {
                            LinkPKMvpWidget.this.f();
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        int i;
        int i2;
        float f;
        float dip2Px;
        int a2;
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.left_mvp_container, "id", "left_mvp_container"));
        if (this.contentView == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.contentView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.u == null || findViewById == null || ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.contentView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite") == null || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bt.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        boolean z = findViewById.getVisibility() == 0;
        if (!z) {
            if (this.u.getHeight() == 0 && this.v) {
                a(2000L);
                return;
            }
            findViewById = this.u;
        }
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (this.v && fVar == c.f.DISABLED) {
            a(50L);
            return;
        }
        Rect rect = new Rect();
        findViewById.getGlobalVisibleRect(rect);
        View decorView = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.contentView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDecorView();
        View a3 = a(decorView);
        if (a3 == null) {
            i = decorView.getHeight();
        } else {
            Rect rect2 = new Rect();
            a3.getGlobalVisibleRect(rect2);
            i = rect2.bottom;
        }
        if (z) {
            i2 = (i - rect.top) - this.s;
            f = i - rect.bottom;
            dip2Px = UIUtils.dip2Px(this.context, 4.0f);
        } else {
            i2 = (i - rect.bottom) - this.s;
            f = i - rect.bottom;
            dip2Px = UIUtils.dip2Px(this.context, 4.0f);
        }
        int i3 = (int) (f - dip2Px);
        if (a3 == null && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (Build.VERSION.SDK_INT >= 20) {
                int i4 = this.x;
                if (i4 == -1) {
                    if (bc.a.a(activity)) {
                        a2 = bc.a.a(activity);
                        i3 -= a2;
                        i2 -= a2;
                    }
                } else if (this.w) {
                    i3 -= i4;
                    i2 -= i4;
                }
            } else if (bc.a.b(activity)) {
                a2 = bc.a.a(activity);
                i3 -= a2;
                i2 -= a2;
            }
        }
        bj bjVar = new bj(i2);
        bjVar.b = true;
        this.dataCenter.a("cmd_normal_gift_layout_bottom_margin_update", bjVar);
        bj bjVar2 = new bj(i3);
        bjVar2.b = true;
        this.dataCenter.a("cmd_enter_widget_layout_change", bjVar2);
        com.bytedance.android.live.core.b.a.b("LinkPKMvpWidget", "calculate pk gift margin: " + bjVar + ", enter margin: " + bjVar2);
        if (g()) {
            int i5 = i3 - (this.e + (this.d * 2));
            this.dataCenter.a("cmd_live_request_text_message_height_change", Integer.valueOf(i5));
            com.bytedance.android.live.core.b.a.b("LinkPKMvpWidget", "calculate pk text message top: " + i5);
        }
    }

    private boolean g() {
        return !this.f4484b.isMediaRoom();
    }

    private View a(View view) {
        if (this.contentView == null) {
            return null;
        }
        ViewParent parent = this.contentView.getParent();
        while (parent != null && !ZeusTransformUtils.instanceOf(parent, GestureDetectLayout.class)) {
            parent = parent.getParent();
            if (parent == view) {
                return null;
            }
        }
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            return (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private int h() {
        float dimension;
        int i = 0;
        if (this.context == null) {
            return 0;
        }
        if (!i()) {
            dimension = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
            i = (int) ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
        } else {
            dimension = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
        }
        return (int) (i + dimension);
    }

    private boolean i() {
        return !j() && com.bytedance.android.livesdk.utils.b.b.a(this.f4485c, false);
    }

    private boolean j() {
        return (this.context == null || ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite") == null || ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getConfiguration() == null || ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getConfiguration().orientation != 1) ? false : true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.q.a
    public void a(boolean z, boolean z2) {
        if (z) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.j.b(), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
            this.l.clear();
            a aVar = new a(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_mvp, "layout", "ttlive_view_pk_mvp"), (ViewGroup) ZeusTransformUtils.preCheckCast(this.j.b(), ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite"));
            aVar.f4507b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mvp_ring3, "drawable", "ttlive_bg_mvp_ring3"));
            aVar.f4508c.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_mvp_anchor_empty, "drawable", "ttlive_ic_pk_mvp_anchor_empty"));
            this.l.add(aVar);
        }
        if (z2) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(this.k.b(), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
            this.m.clear();
            a aVar2 = new a(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_mvp, "layout", "ttlive_view_pk_mvp"), (ViewGroup) ZeusTransformUtils.preCheckCast(this.k.b(), ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite"));
            aVar2.f4507b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mvp_ring3, "drawable", "ttlive_bg_mvp_ring3"));
            aVar2.f4508c.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_mvp_guest_empty, "drawable", "ttlive_ic_pk_mvp_guest_empty"));
            this.m.add(aVar2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.q.a
    public void a(final User user, User user2, final l lVar) {
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = ((y) ZeusTransformUtils.preCheckCast(Observable.just(user2).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$g5YS_jtN2xPpl8Zfhf2N-UjZpOg
            public final Object apply(Object obj) {
                SpannableStringBuilder a2;
                a2 = LinkPKMvpWidget.this.a(user, lVar, (User) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$lvlqEfRgr-g_4z5wDAdqv79hLeo
            public final void accept(Object obj) {
                LinkPKMvpWidget.this.a(user, (SpannableStringBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SpannableStringBuilder a(User user, l lVar, User user2) throws Exception {
        String string;
        String nickName = user.getNickName();
        String nickName2 = user2.getNickName();
        if (lVar.a != 0) {
            string = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_pk_mvp_punish_notification_content, "string", "ttlive_pk_mvp_punish_notification_content"), nickName, nickName2, lVar.b);
        } else {
            string = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_pk_mvp_punish_notification_no_effect_content, "string", "ttlive_pk_mvp_punish_notification_no_effect_content"), nickName, nickName2);
        }
        int indexOf = string.indexOf(nickName);
        int indexOf2 = string.indexOf(nickName2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffd064")), indexOf, nickName.length() + indexOf, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffd064")), indexOf2, nickName2.length() + indexOf2, 33);
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(User user, SpannableStringBuilder spannableStringBuilder) throws Exception {
        int b2 = an.b();
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.g, user.getAvatarThumb());
        this.h.setText(spannableStringBuilder);
        if (this.q == null || this.r == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f, "translationX", b2, 0.0f);
            this.q = ofFloat;
            ofFloat.addListener(new AnonymousClass4());
            this.q.setDuration(1000L);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f, "translationX", 0.0f, -b2);
            this.r = ofFloat2;
            ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LinkPKMvpWidget.this.f.setVisibility(8);
                }
            });
            this.r.setDuration(1000L);
        }
        this.q.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKMvpWidget$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass4 extends AnimatorListenerAdapter {
@Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LinkPKMvpWidget.this.f.setVisibility(0);
            ((ac) ZeusTransformUtils.preCheckCast(Single.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(LinkPKMvpWidget.this.autoDispose()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$4$xKkSC7hWKAg-KtSA72rhv449n2I
                public final void accept(Object obj) {
                    LinkPKMvpWidget.AnonymousClass4.this.a((Long) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Long l) throws Exception {
            LinkPKMvpWidget.this.r.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        List list;
        if (this.z) {
            HashMap hashMap = new HashMap();
            hashMap.put("click_identity", this.f4485c ? "anchor" : "audience");
            hashMap.put("click_from", "seat");
            hashMap.put("show_object", this.f4485c ? "anchor" : "audience");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_mvpseats_click", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().l(), Room.class, s.class});
            String m = m();
            if (TextUtils.isEmpty(m)) {
                return;
            }
            c.e eVar = (c.e) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_result"), c.e.class, "com.byted.broadcast.lite");
            if (z && eVar == c.e.LEFT_WON) {
                list = (List) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_mvp_list_anchor"), List.class, "com.byted.broadcast.lite");
            } else {
                list = (z || eVar != c.e.RIGHT_WON) ? null : (List) ZeusTransformUtils.preCheckCast(this.f4483a.e("data_pk_mvp_list_guest"), List.class, "com.byted.broadcast.lite");
            }
            String str = "";
            String str2 = !af.a(list) ? ((MvpListInfo.MvpExtra) ZeusTransformUtils.preCheckCast(list.get(0), MvpListInfo.MvpExtra.class, "com.byted.broadcast.lite")).userId : "";
            User user = (User) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_guest_user", null), User.class, "com.byted.broadcast.lite");
            String str3 = this.f4483a.e;
            if (user != null) {
                str3 = user.getId();
                str = user.getSecUid();
            }
            String id = z ? this.f4484b.getOwner().getId() : str3;
            String secUid = z ? this.f4484b.getOwner().getSecUid() : str;
            if (!z) {
                str3 = this.f4484b.getOwner().getId();
            }
            if (!z) {
                str = this.f4484b.getOwner().getSecUid();
            }
            Uri.Builder appendQueryParameter = Uri.parse(m).buildUpon().appendQueryParameter("channel_id", String.valueOf(this.f4483a.f4368c)).appendQueryParameter("anchor_id", String.valueOf(id)).appendQueryParameter("sec_anchor_id", secUid).appendQueryParameter("opposite_anchor_id", String.valueOf(str3)).appendQueryParameter("opposite_sec_anchor_id", str).appendQueryParameter("enable_show_contribute_list_optimize", "0").appendQueryParameter("is_admin", l() ? "1" : "0").appendQueryParameter("room_id", String.valueOf(this.f4484b.getId())).appendQueryParameter("user_id", String.valueOf(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()));
            if (!TextUtils.isEmpty(str2)) {
                appendQueryParameter.appendQueryParameter("mvp_id", String.valueOf(str2));
            }
            int e = (int) an.e(an.b());
            this.n = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(appendQueryParameter.build().toString()).c(e).d((e / 16) * 15).a(8, 8, 0, 0).g(80).i(true).a();
            BaseWebDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), this.n);
            k();
        }
    }

    private void k() {
        String str;
        com.bytedance.android.livesdk.chatroom.RoomContext a2 = com.bytedance.android.livesdk.chatroom.RoomContext.b.a(this.dataCenter, 0L);
        if (a2 == null || a2.a() == null || a2.a().a() == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(a2.a().a(), Room.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(room.getOwner().getId()));
        hashMap.put("room_id", String.valueOf(room.getId()));
        hashMap.put("channel_id", String.valueOf(this.f4483a.f4368c));
        hashMap.put("is_anchor", this.f4485c ? "1" : "0");
        hashMap.put("click_user_id", String.valueOf(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()));
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            String str2 = null;
            if (s.f(64)) {
                str2 = "anchor";
            } else if (s.f(4)) {
                int i = this.f4483a.O;
                if (i != 0) {
                    str = i == 1 ? "random_pk" : "manual_pk";
                }
                str2 = str;
            } else if (s.f(16)) {
                str2 = "non_connection_screen";
            }
            if (!TextUtils.isEmpty(str2)) {
                hashMap.put("connection_type", str2);
            }
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_list_click", hashMap, new Object[]{room});
    }

    private boolean l() {
        k userAttr = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a().getUserAttr();
        if (userAttr == null) {
            return false;
        }
        if (userAttr.b()) {
            return true;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        return !(user == null || user.getUserAttr() == null || !user.getUserAttr().b()) || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b() == this.f4484b.getOwner().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a {

        /* renamed from: b, reason: collision with root package name */
        private View f4507b;

        /* renamed from: c, reason: collision with root package name */
        private VHeadView f4508c;
        private TextView d;
        private View e;
        private View f;

        private a(View view) {
            this.f = view;
            this.f4507b = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_ring, "id", "iv_ring"));
            this.f4508c = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_rank, "id", "tv_rank")), TextView.class, "com.byted.broadcast.lite");
            this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_mvp_icon, "id", "iv_mvp_icon"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(final MvpListInfo.MvpExtra mvpExtra, final boolean z, int i, c.e eVar) {
            this.d.setText(String.valueOf(i + 1));
            try {
                this.d.setTypeface(Typeface.createFromAsset(LinkPKMvpWidget.this.context.getAssets(), "fonts/pk_random.ttf"));
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.bytedance.android.livesdk.chatroom.utils.l.b(this.f4508c, mvpExtra.avatar);
            if (i == 0) {
                this.f4507b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mvp_ring1, "drawable", "ttlive_bg_mvp_ring1"));
                this.d.setTextColor(Color.parseColor("#FFF1B1"));
            } else if (i == 1) {
                this.f4507b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mvp_ring2, "drawable", "ttlive_bg_mvp_ring2"));
                this.d.setTextColor(Color.parseColor("#DAECFD"));
            } else {
                this.f4507b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mvp_ring3, "drawable", "ttlive_bg_mvp_ring3"));
                this.d.setTextColor(Color.parseColor("#FFCFB5"));
            }
            this.d.setVisibility(0);
            this.f4507b.setVisibility(0);
            c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
            if (i == 0 && (((z && eVar == c.e.LEFT_WON) || (!z && eVar == c.e.RIGHT_WON)) && (fVar == c.f.PENAL || fVar == c.f.PK))) {
                this.e.setVisibility(0);
                this.d.setVisibility(8);
            } else {
                this.e.setVisibility(8);
            }
            this.f4508c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKMvpWidget$a$Ez16TiScrLsIbtALefEaf9-W7x8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkPKMvpWidget.a.this.a(z, mvpExtra, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, MvpListInfo.MvpExtra mvpExtra, View view) {
            if (!TextUtils.isEmpty(LinkPKMvpWidget.this.m())) {
                LinkPKMvpWidget.this.b(z);
            } else {
                if (LinkPKMvpWidget.this.dataCenter == null) {
                    return;
                }
                UserProfileEvent userProfileEvent = new UserProfileEvent(mvpExtra.userId);
                userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
                LinkPKMvpWidget.this.dataCenter.a("cmd_show_user_profile", userProfileEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m() {
        String str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_MVP_CLICK_URL.getValue(), String.class, "com.byted.broadcast.lite");
        return !TextUtils.isEmpty(str) ? str : "https://webcast.amemv.com/falcon/webcast_douyin/page/pk_mvp_rank/index.html";
    }

    private boolean n() {
        if (this.dataCenter == null) {
            return false;
        }
        try {
            this.dataCenter.b("data_link_state", 0);
        } catch (ClassCastException unused) {
        }
        return com.bytedance.android.live.liveinteract.api.l.b(0, 4);
    }

    public void a() {
        int i = this.y;
        if (i < 5) {
            this.y = i + 1;
            e();
        }
    }
}
