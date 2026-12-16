package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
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
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.widget.CountDownTextView;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

/* compiled from: AirdropDefaultGiftViewHolderNew.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends f {
    final int a;
    final int b;
    final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i c;
    LiveSendGiftAnimationView d;
    View e;
    CountDownTextView f;
    boolean g;
    private HSImageView j;
    private HSImageView k;
    private View l;
    private TextView m;
    private LiveGiftComboViewNew n;
    private final float o;
    private int p;
    private boolean q;
    private Disposable r;
    private Disposable s;
    private LottieAnimationView t;

    public static /* synthetic */ void a(Boolean bool) {
    }

    boolean i() {
        return true;
    }

    static /* synthetic */ Disposable a(b bVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        bVar.r = disposable2;
        return disposable2;
    }

    static /* synthetic */ Disposable b(b bVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        bVar.s = disposable2;
        return disposable2;
    }

    public b(View view, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        super(view);
        this.a = 500;
        this.b = 20;
        this.g = true;
        this.p = 0;
        this.q = true;
        this.r = null;
        this.s = null;
        this.c = iVar;
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.left_logo, "id", "left_logo")), HSImageView.class, "com.byted.broadcast.lite");
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_left_icon, "id", "diamond_left_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.l = view.findViewById(ZeusTransformUtils.mapRes(R.id.select, "id", "select"));
        this.m = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.container_view, "id", "container_view"));
        this.d = (LiveSendGiftAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_animation_view, "id", "send_gift_animation_view")), LiveSendGiftAnimationView.class, "com.byted.broadcast.lite");
        this.n = (LiveGiftComboViewNew) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_combo_view_new, "id", "send_gift_combo_view_new")), LiveGiftComboViewNew.class, "com.byted.broadcast.lite");
        this.f = (CountDownTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_operation, "id", "gift_operation")), CountDownTextView.class, "com.byted.broadcast.lite");
        this.t = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.group_guide_view, "id", "group_guide_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$b$3sgZVNAc49BVnOQNrmW3iWYv70E
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a;
                a = b.this.a(view2, motionEvent);
                return a;
            }
        });
        this.d.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$b$lu6zj3PgBE--dbH0GQSYBka617I
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean b;
                b = b.this.b(view2, motionEvent);
                return b;
            }
        });
        this.n.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$b$gzwifcm3bZVX2_aMXgAGVCOlsW0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean c;
                c = b.this.c(view2, motionEvent);
                return c;
            }
        });
        this.o = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 13.0f);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.f, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        Prop prop;
        super.a(bVar);
        if (this.h == null) {
            return;
        }
        b();
        a(a());
        b(a());
        c();
        if (!e()) {
            if (this.h.A()) {
                j();
            } else {
                c(this.h.w());
            }
        }
        if (this.n != null) {
            if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class)) {
                this.n.setGiftId(bVar.s());
            } else if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class) && (prop = (Prop) ZeusTransformUtils.preCheckCast(bVar.y(), Prop.class, "com.byted.broadcast.lite")) != null && prop.gift != null) {
                this.n.setGiftId(prop.gift.d());
            }
            this.n.setPanel(bVar);
            if (s()) {
                return;
            }
            this.n.a();
        }
    }

    boolean a() {
        if (ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).f();
        }
        return false;
    }

    void b() {
        if (this.h.t() != null) {
            this.k.setVisibility(0);
            x.a(this.k, this.h.t(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.1
                public void a(ImageModel imageModel) {
                }

                AnonymousClass1() {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = b.this.k.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    b.this.k.setLayoutParams(layoutParams);
                    b.this.k.setVisibility(0);
                }

                public void a(ImageModel imageModel, Exception exc) {
                    b.this.k.setVisibility(8);
                }
            });
        } else {
            this.k.setVisibility(8);
        }
    }

    /* compiled from: AirdropDefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b$1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 implements z.a {
        public void a(ImageModel imageModel) {
        }

        AnonymousClass1() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            ViewGroup.LayoutParams layoutParams = b.this.k.getLayoutParams();
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            b.this.k.setLayoutParams(layoutParams);
            b.this.k.setVisibility(0);
        }

        public void a(ImageModel imageModel, Exception exc) {
            b.this.k.setVisibility(8);
        }
    }

    void c() {
        if (ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(cVar.K())) {
                this.f.setVisibility(8);
            } else {
                this.f.setText(cVar.K());
                this.f.setVisibility(0);
            }
        }
    }

    void a(boolean z) {
        String a;
        String str;
        String str2;
        int d = d();
        int k = z ? this.c.k() * d : d;
        if (d > 0) {
            DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class) && ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"))) {
                a = d + " " + diamondConfig.getG();
                str2 = k + " " + diamondConfig.getG();
            } else {
                a = d + " " + diamondConfig.getF();
                str2 = k + " " + diamondConfig.getE();
            }
            str = str2;
        } else {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_free, "string", "ttlive_live_free"));
            str = a;
        }
        this.m.setText(a);
        this.m.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")));
        this.d.a(this.h.r(), str, an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_send, "string", "ttlive_send")), false);
    }

    int d() {
        if (ZeusTransformUtils.instanceOf(this.h, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            return ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(this.h, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).a();
        }
        if (ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
        }
        return 0;
    }

    void b(boolean z) {
        if (this.h.q() != null) {
            this.j.setVisibility(0);
            this.l.setVisibility(8);
            x.a(this.j, this.h.q(), new z.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.2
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
                    ViewGroup.LayoutParams layoutParams = b.this.j.getLayoutParams();
                    layoutParams.width = (int) (i * (b.this.o / i2));
                    b.this.j.setLayoutParams(layoutParams);
                }
            });
        } else if (z) {
            this.j.setVisibility(8);
            this.l.setVisibility(0);
        } else {
            this.j.setVisibility(8);
            this.l.setVisibility(8);
        }
    }

    /* compiled from: AirdropDefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b$2 */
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
            ViewGroup.LayoutParams layoutParams = b.this.j.getLayoutParams();
            layoutParams.width = (int) (i * (b.this.o / i2));
            b.this.j.setLayoutParams(layoutParams);
        }
    }

    boolean e() {
        if (this.h.u()) {
            this.itemView.setAlpha(0.4f);
        } else {
            this.itemView.setAlpha(1.0f);
        }
        return this.h.u();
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
            this.q = false;
            this.p = 0;
            com.bytedance.android.livesdk.utils.c.b.a(20L, 20L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.3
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
                    b.a(b.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void a(Long l) {
                    b.this.p += 20;
                    if (b.this.p >= 500) {
                        b.this.a(r2, r3);
                        b.this.v();
                    }
                }

                public void onError(Throwable th) {
                    b.this.v();
                }

                public void onComplete() {
                    b.this.v();
                }
            });
        }
        if (this.q) {
            return true;
        }
        if (motionEvent.getAction() == 2 && this.p >= 500) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < 0.0f || x > view2.getWidth() || y < 0.0f || y > view2.getHeight()) {
                m();
                this.q = true;
                v();
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.p < 500) {
                if (motionEvent.getAction() != 3) {
                    a(i, view2);
                }
            } else {
                m();
            }
            this.q = true;
            v();
        }
        return true;
    }

    /* compiled from: AirdropDefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b$3 */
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
            b.a(b.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        public void a(Long l) {
            b.this.p += 20;
            if (b.this.p >= 500) {
                b.this.a(r2, r3);
                b.this.v();
            }
        }

        public void onError(Throwable th) {
            b.this.v();
        }

        public void onComplete() {
            b.this.v();
        }
    }

    public void a(int i, View view) {
        if (i == 0) {
            a(view);
            return;
        }
        if (i == 1) {
            c(view);
        } else if (i == 2) {
            h();
        } else {
            if (i != 3) {
                return;
            }
            f();
        }
    }

    public void f() {
        if (s() && this.c.a()) {
            this.n.a(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$b$zw-K2hv1G_k6MfH2vNnk-WcDp0s
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.w();
                }
            }, true);
            this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(19, true));
        }
    }

    public /* synthetic */ void w() {
        this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(7, Integer.valueOf(this.n.getComboCount())));
    }

    private void m() {
        if (s()) {
            this.n.b(new $$Lambda$b$vbajK5JxQVciOhFQhJ4b6KR6Jes(this));
            this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(19, false));
        }
    }

    private void c(View view) {
        d(false);
        if (this.c.g().a() == 5) {
            c(false);
            this.n.b();
            this.n.setVisibility(8);
            this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(18, null));
            return;
        }
        d(view);
        if (g() && q()) {
            n();
        }
    }

    void a(View view) {
        p();
        d(true);
        if (r()) {
            d(view);
            com.bytedance.android.livesdk.ao.b.ak.setValue(true);
            this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(16, null));
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(this.h.s());
            return;
        }
        au.a((String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.SUPPORT_GIFT_GROUP_TIPS.getValue(), String.class, "com.byted.broadcast.lite"));
        this.d.setVisibility(8);
        this.e.setVisibility(0);
        ObjectAnimator.ofPropertyValuesHolder(this.e, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -20.0f), Keyframe.ofFloat(0.26f, 20.0f), Keyframe.ofFloat(0.42f, -20.0f), Keyframe.ofFloat(0.58f, 20.0f), Keyframe.ofFloat(0.74f, -20.0f), Keyframe.ofFloat(0.9f, 20.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L).start();
        this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(18, null));
    }

    private void n() {
        this.t.setImageAssetsFolder("images");
        this.t.setAnimation("ttlive_gift_group_guide.json");
        this.t.loop(true);
        o();
        com.bytedance.android.livesdk.ao.b.ak.setValue(true);
    }

    private void o() {
        p();
        Observable.timer(4000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b.4
            AnonymousClass4() {
            }

            public /* synthetic */ void onNext(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                b.this.t.setVisibility(0);
                b.this.t.playAnimation();
                b.b(b.this, disposable2);
                b.this.c.a(b.this.t, b.this.s);
            }

            public void a(Long l) {
                b.this.p();
            }

            public void onError(Throwable th) {
                b.this.p();
            }

            public void onComplete() {
                b.this.p();
            }
        });
    }

    /* compiled from: AirdropDefaultGiftViewHolderNew.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.b$4 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass4 implements Observer<Long> {
        AnonymousClass4() {
        }

        public /* synthetic */ void onNext(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void onSubscribe(Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            b.this.t.setVisibility(0);
            b.this.t.playAnimation();
            b.b(b.this, disposable2);
            b.this.c.a(b.this.t, b.this.s);
        }

        public void a(Long l) {
            b.this.p();
        }

        public void onError(Throwable th) {
            b.this.p();
        }

        public void onComplete() {
            b.this.p();
        }
    }

    public void p() {
        this.c.p();
    }

    private boolean q() {
        if (((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")) != null) {
            return ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter().b(1L);
        }
        return false;
    }

    private boolean r() {
        if (this.h == null || !ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return false;
        }
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).g();
    }

    private boolean s() {
        if (this.h == null || !ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return false;
        }
        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        cVar.getType();
        return cVar.h();
    }

    boolean g() {
        return r() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ak.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void c(boolean z) {
        this.n.b();
        this.n.setVisibility(8);
        if (z) {
            this.d.setVisibility(0);
            this.d.a(1.08f);
            this.e.setVisibility(8);
        } else {
            this.d.setVisibility(8);
            this.e.setVisibility(0);
        }
    }

    private void d(boolean z) {
        this.d.a(z, false);
        this.h.a(z);
    }

    private void d(View view) {
        if (this.h == null || this.h.w() || !this.g) {
            return;
        }
        if (this.h.u()) {
            if (TextUtils.isEmpty(this.h.v())) {
                return;
            }
            ActionManager.getInstance().action(this.h.v());
            return;
        }
        this.n.b();
        this.n.setVisibility(8);
        if (this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(6, this.h)) && this.h != null && ZeusTransformUtils.instanceOf(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom(), (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(this.h.y(), com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
        }
    }

    public void h() {
        d(false);
        p();
        if (this.c.a()) {
            t();
            if (this.c.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.-$$Lambda$b$eeI7USXm-_WJJiOdmAQbPtyAq7U
                public final void accept(Object obj) {
                    b.a((Boolean) obj);
                }
            }, this.n.getComboCount())) {
                return;
            }
            this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(7, Integer.valueOf(this.n.getComboCount())));
        }
    }

    private void t() {
        this.d.setVisibility(8);
        this.n.setVisibility(0);
        this.n.a(new $$Lambda$b$vbajK5JxQVciOhFQhJ4b6KR6Jes(this));
    }

    public void u() {
        this.n.setVisibility(8);
        if (i()) {
            this.d.setVisibility(0);
        } else {
            c(false);
        }
        this.c.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(12, null));
        if (g()) {
            n();
        }
    }

    public void v() {
        Disposable disposable = this.r;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.r.dispose();
    }

    public void a(int i) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || this.d == null) {
            return;
        }
        LiveGiftComboViewNew liveGiftComboViewNew = this.n;
        if (liveGiftComboViewNew != null && liveGiftComboViewNew.getVisibility() == 0) {
            this.n.setVisibility(8);
            this.d.setVisibility(0);
        }
        if (i > 0) {
            this.d.a(i + " " + ((DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.g()), DiamondConfig.class, "com.byted.broadcast.lite")).getE());
        }
    }

    public void j() {
        this.h.b(false);
        this.n.b();
        this.n.setVisibility(8);
        this.d.setVisibility(0);
        this.e.setVisibility(8);
        this.d.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g
    public void k() {
        this.d.c();
        super.k();
    }
}
