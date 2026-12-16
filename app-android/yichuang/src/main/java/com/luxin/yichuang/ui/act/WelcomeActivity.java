package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.KeFuConfigInfoBean;
import com.luxin.yichuang.bean.LeadBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.bean.EquipmentBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.EquipmentRequest;
import com.six.common.pop.AgreementPop;
import com.six.common.pop.TipPop;
import f.r.a.p.k;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WelcomeActivity extends MyActivity {
    public Uri i;

    @BindView(2131362373)
    public ImageView ivBg;
    public long j;
    public Timer k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {

        /* renamed from: com.luxin.yichuang.ui.act.WelcomeActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0091a implements f.w.a.i.b.a {
            public C0091a() {
            }

            @Override // f.w.a.i.b.a
            public void affirm() {
                MyApp.q().d();
                MyApp.q().u(true);
                WelcomeActivity.this.g0();
            }

            @Override // f.w.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.WelcomeActivity] */
        @Override // java.lang.Runnable
        public void run() {
            ?? r1 = WelcomeActivity.this;
            r1.l();
            AgreementPop agreementPop = new AgreementPop(r1);
            agreementPop.a0();
            agreementPop.i0(new C0091a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<KeFuConfigInfoBean>> {
        public b(WelcomeActivity welcomeActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w.a.m.a.f("testxxx", "onError");
            f.r.a.n.d.q = 0;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<KeFuConfigInfoBean> baseObjectResponse) {
            KeFuConfigInfoBean data = baseObjectResponse.getData();
            if (data != null) {
                f.r.a.n.d.q = data.getKf_switch();
            }
            f.w.a.m.a.f("testxxx", "onSuccessHaveData");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            f.w.a.m.a.f("testxxx", "onSuccessNoData");
            f.r.a.n.d.q = 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            WelcomeActivity welcomeActivity = WelcomeActivity.this;
            if (welcomeActivity.ivBg != null) {
                welcomeActivity.n0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<String>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            WelcomeActivity.this.m0("");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            WelcomeActivity.this.m0(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            WelcomeActivity.this.m0("");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends f.g.a.n.h.h<Bitmap> {
        public e() {
        }

        public void d(@Nullable Drawable drawable) {
            super/*f.g.a.n.h.a*/.d(drawable);
            WelcomeActivity.this.ivBg.setImageResource(R.drawable.bg_welcome);
            WelcomeActivity.this.l0();
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable f.g.a.n.i.b<? super Bitmap> bVar) {
            WelcomeActivity.this.ivBg.setImageBitmap(bitmap);
            WelcomeActivity.this.l0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<EquipmentBean>> {
        public f(WelcomeActivity welcomeActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w.a.m.a.c("onError");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<EquipmentBean> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            f.w.a.m.a.c("onSuccessNoData");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<LeadBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            WelcomeActivity.this.n0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LeadBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            f.w.a.m.i.k("key_is_show_video_guide", baseObjectResponse.getData().getIsShow());
            f.w.a.m.i.m("key_lead_video_url", baseObjectResponse.getData().getUrl());
            WelcomeActivity.this.n0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            WelcomeActivity.this.n0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WelcomeActivity.this.o0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements f.w.a.i.b.a {
        public i() {
        }

        @Override // f.w.a.i.b.a
        public void affirm() {
            WelcomeActivity.this.finish();
        }

        @Override // f.w.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public j(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            WelcomeActivity.this.h0("0");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (WelcomeActivity.this.ivBg == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            f.w.a.m.a.b("getConfigNew", "是否开启_引导页：" + value123);
            WelcomeActivity.this.h0(value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            WelcomeActivity.this.h0("0");
        }
    }

    public final void g0() {
        this.j = System.currentTimeMillis();
        Timer timer = new Timer();
        this.k = timer;
        timer.schedule(new c(), 4000L);
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).V0().f(k()), new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(String str) {
        if (TextUtils.equals("1", str) && this.i == null) {
            if (f.w.a.b.b.a() <= 2) {
                l();
                GuidePageActivity.k0(this);
            } else {
                l();
                MainActivity.D1(this, this.i);
            }
        } else {
            l();
            MainActivity.D1(this, this.i);
        }
        finish();
    }

    public void i0() {
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).m2(), new b(this));
    }

    public void j0() {
        f.w.a.f.f.a(((f.r.a.h.d.a) f.w.a.f.e.a().b(f.r.a.h.d.a.class)).I(), new g());
    }

    public final void k0() {
        EquipmentRequest equipmentRequest = new EquipmentRequest();
        f.w.a.b.b.I(f.w.a.f.k.a.a(f.w.a.b.a.i, new Gson().toJson(equipmentRequest)));
        f.w.a.f.f.a(((f.w.a.f.g.a) f.w.a.f.e.a().b(f.w.a.f.g.a.class)).a(equipmentRequest).f(k()), new f(this));
    }

    public final void l0() {
        k0();
        K();
        j0();
        i0();
    }

    public final void m0(String str) {
        if (this.ivBg == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            l();
            f.g.a.e i2 = f.g.a.b.w(this).i();
            i2.G0(str);
            i2.Y(Integer.MIN_VALUE, Integer.MIN_VALUE).x0(new e());
            return;
        }
        this.ivBg.setImageResource(R.drawable.bg_welcome);
        l0();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_welcome;
    }

    public final void n0() {
        long currentTimeMillis = System.currentTimeMillis() - this.j;
        if (currentTimeMillis < 800) {
            m().postDelayed(new h(), 800 - currentTimeMillis);
        } else {
            o0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        String str = k.c() ? "不支持在已经root了的设备运行" : "";
        if (!TextUtils.isEmpty(str)) {
            l();
            TipPop tipPop = new TipPop(this);
            tipPop.g0();
            tipPop.r0();
            tipPop.h0("我知道了");
            tipPop.l0(str);
            tipPop.p0(new i());
            tipPop.a0();
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("yichuang_opc_pic");
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean).f(j()), new j(false));
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        if (!f.w.a.b.b.l()) {
            m().postDelayed(new a(), 1000L);
        } else {
            g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        String action = intent.getAction();
        f.w.a.m.a.b("aaat", "action:" + action);
        if ("android.intent.action.VIEW".equals(action)) {
            this.i = intent.getData();
            if (f.w.a.b.c.i().b(MainActivity.class)) {
                l();
                ShareZtDaoRuActivity.P(this, this.i);
            }
        }
        if ((intent.getFlags() & NvsStreamingContext.STREAMING_CONTEXT_FLAG_USE_FIXED_DEFAULT_CAPTION_CONTEXT_RESOLUTION) != 0) {
            f.w.a.m.a.b("aaat", "finish:");
            finish();
        }
    }
}
