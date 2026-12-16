package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftTip;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.widget.CountDownTextView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* compiled from: DefaultGiftViewHolderNew.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends n {
    private HSImageView A;
    final r a;
    View b;
    LiveGiftComboViewNew c;
    CountDownTextView d;
    boolean e;
    protected GiftLabelTextView f;
    private final int l;
    private final int m;
    private HSImageView n;
    private HSImageView o;
    private View p;
    private TextView q;
    private LiveSendGiftAnimationView r;
    private final float s;
    private int t;
    private boolean u;
    private Disposable v;
    private Disposable w;
    private LottieAnimationView x;
    private boolean y;
    private boolean z;

    public static /* synthetic */ void a(Boolean bool) {
    }

    boolean m() {
        return true;
    }

    public void o() {
    }

    static /* synthetic */ Disposable a(c cVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        cVar.v = disposable2;
        return disposable2;
    }

    static /* synthetic */ Disposable b(c cVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        cVar.w = disposable2;
        return disposable2;
    }

    public c(View view, r rVar) {
        super(view);
        this.l = 500;
        this.m = 20;
        this.e = true;
        this.t = 0;
        this.u = true;
        this.v = null;
        this.w = null;
        this.y = false;
        this.z = true;
        this.a = rVar;
        this.n = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.left_logo, "id", "left_logo")), HSImageView.class, "com.byted.broadcast.lite");
        this.o = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_left_icon, "id", "diamond_left_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.p = view.findViewById(ZeusTransformUtils.mapRes(R.id.select, "id", "select"));
        this.q = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.b = view.findViewById(ZeusTransformUtils.mapRes(R.id.container_view, "id", "container_view"));
        this.r = (LiveSendGiftAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_animation_view, "id", "send_gift_animation_view")), LiveSendGiftAnimationView.class, "com.byted.broadcast.lite");
        this.c = (LiveGiftComboViewNew) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_combo_view_new, "id", "send_gift_combo_view_new")), LiveGiftComboViewNew.class, "com.byted.broadcast.lite");
        this.d = (CountDownTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_operation, "id", "gift_operation")), CountDownTextView.class, "com.byted.broadcast.lite");
        this.x = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.group_guide_view, "id", "group_guide_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.f = (GiftLabelTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_label, "id", "gift_label")), GiftLabelTextView.class, "com.byted.broadcast.lite");
        this.A = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_logo_for_label, "id", "avatar_logo_for_label")), HSImageView.class, "com.byted.broadcast.lite");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$Q_nTDc6kA8QuGSuurozfVtrng_w
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a;
                a = c.this.a(view2, motionEvent);
                return a;
            }
        });
        this.r.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$iV4DvuK3nW2jzxJ4-iNbaGgo--8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean b;
                b = c.this.b(view2, motionEvent);
                return b;
            }
        });
        this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$6C9I7_f9WkjIgEBs9qo10E7JinI
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean c;
                c = c.this.c(view2, motionEvent);
                return c;
            }
        });
        this.s = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 13.0f);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        Prop prop;
        super.a(bVar);
        b(bVar);
        if (this.g == null) {
            return;
        }
        d();
        a(c());
        b(c());
        e();
        if (!this.g.w()) {
            t();
        }
        if (!g()) {
            if (this.g.A()) {
                if (this.a.k()) {
                    c(this.g.w());
                    if (k()) {
                        r();
                    }
                    if (this.g.w() && ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    n();
                }
            } else {
                c(this.g.w());
            }
        }
        if (this.c != null) {
            if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class)) {
                this.c.setGiftId(bVar.s());
            } else if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class) && (prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite")) != null && prop.gift != null) {
                this.c.setGiftId(prop.gift.d());
            }
            this.c.setPanel(bVar);
            if (v()) {
                return;
            }
            this.c.a();
        }
    }

    boolean c() {
        if (ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).f();
        }
        return false;
    }

    void d() {
        if (this.g.t() != null) {
            this.o.setVisibility(0);
            x.a(this.o, this.g.t(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c.1
                public void a(ImageModel imageModel) {
                }

                AnonymousClass1() {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = c.this.o.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    c.this.o.setLayoutParams(layoutParams);
                    c.this.o.setVisibility(0);
                }

                public void a(ImageModel imageModel, Exception exc) {
                    c.this.o.setVisibility(8);
                }
            });
        } else {
            this.o.setVisibility(8);
        }
    }

    /* compiled from: DefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c$1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 implements z.a {
        public void a(ImageModel imageModel) {
        }

        AnonymousClass1() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            ViewGroup.LayoutParams layoutParams = c.this.o.getLayoutParams();
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            c.this.o.setLayoutParams(layoutParams);
            c.this.o.setVisibility(0);
        }

        public void a(ImageModel imageModel, Exception exc) {
            c.this.o.setVisibility(8);
        }
    }

    void e() {
        if (ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(cVar.K())) {
                this.d.setVisibility(8);
            } else {
                this.d.setText(cVar.K());
                this.d.setVisibility(0);
            }
        }
    }

    void a(boolean z) {
        String a;
        String str;
        String str2;
        int f = f();
        int l = z ? this.a.l() * f : f;
        if (f > 0) {
            DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class) && ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"))) {
                a = f + " " + diamondConfig.getG();
                str2 = l + " " + diamondConfig.getG();
            } else {
                a = f + " " + diamondConfig.getF();
                str2 = l + " " + diamondConfig.getE();
            }
            str = str2;
        } else {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_free, "string", "ttlive_live_free"));
            str = a;
        }
        this.q.setText(a);
        this.q.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")));
        this.r.a(this.g.r(), str, an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_send, "string", "ttlive_send")), false);
    }

    int f() {
        if (ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            return ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).a();
        }
        if (ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
        }
        return 0;
    }

    void b(boolean z) {
        if (this.g.q() != null) {
            this.n.setVisibility(0);
            this.p.setVisibility(8);
            x.a(this.n, this.g.q(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c.2
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                AnonymousClass2() {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z2) {
                    if (i == 0 || i2 == 0) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = c.this.n.getLayoutParams();
                    layoutParams.width = (int) (i * (c.this.s / i2));
                    c.this.n.setLayoutParams(layoutParams);
                }
            });
        } else if (z) {
            this.n.setVisibility(8);
            this.p.setVisibility(0);
        } else {
            this.n.setVisibility(8);
            this.p.setVisibility(8);
        }
    }

    /* compiled from: DefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c$2 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass2 implements z.a {
        public void a(ImageModel imageModel) {
        }

        public void a(ImageModel imageModel, Exception exc) {
        }

        AnonymousClass2() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z2) {
            if (i == 0 || i2 == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = c.this.n.getLayoutParams();
            layoutParams.width = (int) (i * (c.this.s / i2));
            c.this.n.setLayoutParams(layoutParams);
        }
    }

    boolean g() {
        if (this.g.u()) {
            this.itemView.setAlpha(0.4f);
        } else {
            this.itemView.setAlpha(1.0f);
        }
        return this.g.u();
    }

    public boolean a(View view, MotionEvent motionEvent) {
        a(view, motionEvent, 1, 0);
        return true;
    }

    public boolean b(View view, MotionEvent motionEvent) {
        a(view, motionEvent, 2, 0);
        return true;
    }

    public boolean c(View view, MotionEvent motionEvent) {
        a(view, motionEvent, 2, 3);
        return true;
    }

    private boolean a(View view, MotionEvent motionEvent, int i, int i2) {
        if (motionEvent == null) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.u = false;
            this.t = 0;
            com.bytedance.android.livesdk.utils.c.b.a(20L, 20L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c.3
                final /* synthetic */ int a;
                final /* synthetic */ View b;

                AnonymousClass3(int i22, View view2) {
                    r2 = i22;
                    r3 = view2;
                }

                public /* synthetic */ void onNext(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public void onSubscribe(Disposable disposable) {
                    c.a(c.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void a(Long l) {
                    c.this.t += 20;
                    if (c.this.t >= 500) {
                        c.this.a(r2, r3);
                        c.this.y();
                    }
                }

                public void onError(Throwable th) {
                    c.this.y();
                }

                public void onComplete() {
                    c.this.y();
                }
            });
        }
        if (this.u) {
            return true;
        }
        if (motionEvent.getAction() == 2 && this.t >= 500) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < 0.0f || x > view2.getWidth() || y < 0.0f || y > view2.getHeight()) {
                q();
                this.u = true;
                y();
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.t < 500) {
                if (motionEvent.getAction() != 3) {
                    a(i, view2);
                }
            } else {
                q();
            }
            this.u = true;
            y();
        }
        return true;
    }

    /* compiled from: DefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c$3 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass3 implements Observer<Long> {
        final /* synthetic */ int a;
        final /* synthetic */ View b;

        AnonymousClass3(int i22, View view2) {
            r2 = i22;
            r3 = view2;
        }

        public /* synthetic */ void onNext(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void onSubscribe(Disposable disposable) {
            c.a(c.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        public void a(Long l) {
            c.this.t += 20;
            if (c.this.t >= 500) {
                c.this.a(r2, r3);
                c.this.y();
            }
        }

        public void onError(Throwable th) {
            c.this.y();
        }

        public void onComplete() {
            c.this.y();
        }
    }

    public void a(int i, View view) {
        if (i == 0) {
            c(view);
            return;
        }
        if (i == 1) {
            b(view);
        } else if (i == 2) {
            l();
        } else {
            if (i != 3) {
                return;
            }
            h();
        }
    }

    public void h() {
        if (v() && this.a.a()) {
            this.c.a(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$TWxr23r-9uekrMvei8HbKIQEy_A
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.o();
                }
            }, true);
            if (com.bytedance.android.livesdk.gift.util.f.d() != null) {
                this.c.a((Runnable) new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$3T2nCRjotVihUT4ZIWkMnL3mxqQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.A();
                    }
                }, true);
            }
        }
    }

    public static /* synthetic */ void A() {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.m(com.bytedance.android.livesdk.gift.util.f.d(), 1, 3));
    }

    private void q() {
        if (v()) {
            this.c.b(new $$Lambda$c$WdEsEUeBsaKJb3VOwDuiyoOzzKQ(this));
        }
    }

    private void b(View view) {
        d(false);
        if (this.a.g().a() == 5) {
            c(false);
            this.c.b();
            this.c.setVisibility(8);
            com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.k.a);
            return;
        }
        if (com.bytedance.android.livesdk.gift.util.f.b() != null && ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.f.class)) {
            c(false);
            this.c.b();
            this.c.setVisibility(8);
            com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.k.a);
            return;
        }
        d(view);
        if (k()) {
            r();
        }
    }

    private void c(View view) {
        t();
        d(true);
        if (i()) {
            com.bytedance.android.livesdk.ao.b.ak.setValue(true);
            com.bytedance.android.livesdk.ao.b.al.setValue(true);
            d(view);
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.u(this.g));
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(this.g.s());
            return;
        }
        com.bytedance.android.livesdk.gift.util.a.a(GiftStateMachineConfig.b.k.a);
        au.a((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.SUPPORT_GIFT_GROUP_TIPS.getValue(), String.class, "com.byted.broadcast.lite"));
        this.r.setVisibility(8);
        this.b.setVisibility(0);
        ObjectAnimator.ofPropertyValuesHolder(this.b, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -20.0f), Keyframe.ofFloat(0.26f, 20.0f), Keyframe.ofFloat(0.42f, -20.0f), Keyframe.ofFloat(0.58f, 20.0f), Keyframe.ofFloat(0.74f, -20.0f), Keyframe.ofFloat(0.9f, 20.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L).start();
    }

    public boolean i() {
        return ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).d();
    }

    private void r() {
        j();
        this.x.setImageAssetsFolder("images");
        this.x.setAnimation("ttlive_gift_group_guide.json");
        this.x.loop(true);
        s();
    }

    void j() {
        com.bytedance.android.livesdk.ao.b.ak.setValue(true);
    }

    private void s() {
        Observable.timer(4000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c.4
            AnonymousClass4() {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                c.this.x.setVisibility(0);
                c.this.x.playAnimation();
                c.b(c.this, disposable2);
            }

            public void a(Long l) {
                c.this.t();
            }

            public void onError(Throwable th) {
                c.this.t();
            }

            public void onComplete() {
                c.this.t();
            }
        });
    }

    /* compiled from: DefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.c$4 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass4 implements Observer<Long> {
        AnonymousClass4() {
        }

        public /* synthetic */ void onNext(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void onSubscribe(Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            c.this.x.setVisibility(0);
            c.this.x.playAnimation();
            c.b(c.this, disposable2);
        }

        public void a(Long l) {
            c.this.t();
        }

        public void onError(Throwable th) {
            c.this.t();
        }

        public void onComplete() {
            c.this.t();
        }
    }

    public void t() {
        Disposable disposable = this.w;
        if (disposable != null && !disposable.isDisposed()) {
            this.w.dispose();
        }
        LottieAnimationView lottieAnimationView = this.x;
        if (lottieAnimationView == null || !lottieAnimationView.isAnimating()) {
            return;
        }
        this.x.cancelAnimation();
        this.x.setVisibility(8);
    }

    private boolean u() {
        return ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b(1L);
    }

    private boolean v() {
        return ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).e();
    }

    boolean k() {
        return i() && u() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ak.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void c(boolean z) {
        GiftContext a;
        this.c.b();
        this.c.setVisibility(8);
        if (z && (a = com.bytedance.android.livesdk.gift.util.a.a()) != null) {
            a.v().a(Integer.valueOf(getLayoutPosition()));
        }
        if (z) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.a(1.08f);
                this.b.setVisibility(8);
            }
            GiftLogUtils.a(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), this.g.y(), getLayoutPosition(), this.a.e(), this.a.f(), false);
            return;
        }
        this.r.setVisibility(8);
        this.b.setVisibility(0);
    }

    private void d(boolean z) {
        this.y = z;
        this.r.a(z, false);
        this.g.a(z);
    }

    private void d(View view) {
        if (this.g == null || this.g.w() || !this.e) {
            return;
        }
        if (this.g.u()) {
            if (TextUtils.isEmpty(this.g.v())) {
                return;
            }
            ActionManager.getInstance().action(this.g.v());
            return;
        }
        this.c.b();
        this.c.setVisibility(8);
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.l(this.g, b.a.NORMAL_SELECTED, false));
        if (this.g == null || !ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
    }

    public void l() {
        d(false);
        t();
        if (this.a.a()) {
            o();
            w();
            if (this.a.b(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$zyAtHISV4kSOHw_vaFPCZNTQ1Q0
                public final void accept(Object obj) {
                    c.a((Boolean) obj);
                }
            }, 1) || com.bytedance.android.livesdk.gift.util.f.d() == null) {
                return;
            }
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.m(com.bytedance.android.livesdk.gift.util.f.d(), 1, 4));
        }
    }

    private void w() {
        if (ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).h()) {
            return;
        }
        this.r.setVisibility(8);
        this.c.setVisibility(0);
        this.c.a(new $$Lambda$c$WdEsEUeBsaKJb3VOwDuiyoOzzKQ(this));
    }

    public void x() {
        this.c.setVisibility(8);
        if (m()) {
            this.r.setVisibility(0);
        } else {
            c(false);
        }
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.c(this.g));
    }

    public void y() {
        Disposable disposable = this.v;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.v.dispose();
    }

    public void a(int i) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.r == null) {
            return;
        }
        LiveGiftComboViewNew liveGiftComboViewNew = this.c;
        if (liveGiftComboViewNew != null && liveGiftComboViewNew.getVisibility() == 0) {
            this.c.setVisibility(8);
            this.r.setVisibility(0);
        }
        if (i > 0) {
            this.r.a(i + " " + ((DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite")).getE());
        }
    }

    public void n() {
        this.g.b(false);
        this.c.b();
        this.c.setVisibility(8);
        this.r.setVisibility(0);
        this.b.setVisibility(8);
        this.r.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a() {
        this.r.c();
        t();
        super.a();
    }

    public void p() {
        b(this.g);
    }

    private void a(GiftTip giftTip) {
        Spannable a = com.bytedance.android.livesdk.chatroom.textmessage.e.a(giftTip.displayText, "");
        if (TextUtils.isEmpty(a)) {
            this.f.setVisibility(8);
            this.A.setVisibility(8);
        } else {
            this.f.setText(a);
            this.f.setVisibility(0);
        }
    }

    private void b(GiftTip giftTip) {
        if (giftTip.perfixImage != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.b(this.A, giftTip.perfixImage, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            this.f.setPadding(an.a(19.0f), 0, an.a(5.0f), 0);
            this.f.setVisibility(0);
            this.A.setVisibility(0);
            return;
        }
        this.A.setVisibility(8);
        this.f.setVisibility(8);
    }

    private void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.e = this.f.a(cVar.Q * 1000, cVar.R, new Function0() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$c$f2FG0OCZoySpkE_8LNq16-4IYBQ
            public final Object invoke() {
                ab z;
                z = c.this.z();
                return z;
            }
        });
        this.f.setVisibility(0);
    }

    public /* synthetic */ ab z() {
        this.b.setAlpha(0.32f);
        this.e = false;
        return null;
    }

    private void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && this.z) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            GiftTip giftTip = com.bytedance.android.livesdk.gift.util.a.a(cVar.d()).getGiftTip();
            if (giftTip == null) {
                this.f.setVisibility(8);
                this.A.setVisibility(8);
                return;
            }
            this.f.setPadding(an.a(5.0f), 0, an.a(5.0f), 0);
            if (cVar.Q > 0) {
                a(cVar);
            } else if (giftTip.perfixImage != null) {
                if (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.e.a(this.a)) {
                    b(giftTip);
                    a(giftTip);
                } else {
                    this.f.setVisibility(8);
                    this.A.setVisibility(8);
                }
            } else if (giftTip.displayText != null) {
                a(giftTip);
            } else {
                this.f.setVisibility(8);
            }
            if (TextUtils.isEmpty(giftTip.backgroundColor)) {
                return;
            }
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(this.f.getBackground(), GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(giftTip.backgroundColor));
            return;
        }
        this.f.setVisibility(8);
    }
}
