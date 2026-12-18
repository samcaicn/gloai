package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgCjzCjAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.PayTgBean;
import com.luxin.yichuang.bean.TgCjDetailsBean;
import com.luxin.yichuang.bean.TgGjDetailsBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.JhTipPop;
import com.luxin.yichuang.pop.PlayPop;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScBuyPop extends BasePopupWindow {

    @BindView(2131361977)
    public CheckBox checkbox;

    @BindView(R.id.iv_tg_user_head)
    public ImageView ivTgUserHead;
    public final BaseActivity k;
    public double l;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;

    @BindView(R.id.ll_typ_cjz)
    public LinearLayout llTypCjz;
    public int m;
    public String n;
    public String o;
    public int p;
    public String q;
    public d r;

    @BindView(R.id.rv_cjz_cj)
    public RecyclerView rvCjzCj;
    public PlayPop s;

    @BindView(R.id.tv_buy)
    public TextView tvBuy;

    @BindView(R.id.tv_buy_tg_type)
    public TextView tvBuyTgType;

    @BindView(R.id.tv_cjz_cj_num)
    public TextView tvCjzCjNum;

    @BindView(R.id.tv_tg_sc_price)
    public TextView tvTgScPrice;

    @BindView(R.id.tv_tg_user_name)
    public TextView tvTgUserName;

    @BindView(R.id.tv_xy)
    public TextView tvXy;

    @BindView(R.id.view_typ_cjz_no)
    public View viewTypCjzNo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PayTgBean>> {

        /* renamed from: com.luxin.yichuang.pop.TgScBuyPop$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0019a implements PlayPop.h {

            /* renamed from: com.luxin.yichuang.pop.TgScBuyPop$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0020a implements Runnable {

                /* renamed from: com.luxin.yichuang.pop.TgScBuyPop$a$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0021a implements JhTipPop.a {
                    public C0021a() {
                    }

                    @Override // com.luxin.yichuang.pop.JhTipPop.a
                    public void a() {
                        if (TgScBuyPop.this.r != null) {
                            TgScBuyPop.this.r.a();
                        }
                        TgScBuyPop.this.f();
                    }
                }

                public RunnableC0020a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    JhTipPop jhTipPop = new JhTipPop(TgScBuyPop.this.i());
                    jhTipPop.g0("购买成功");
                    jhTipPop.e0("您已成功购买该投稿素材");
                    jhTipPop.f0(new C0021a());
                    jhTipPop.a0();
                }
            }

            public C0019a() {
            }

            @Override // com.luxin.yichuang.pop.PlayPop.h
            public void a() {
                TgScBuyPop.this.k.m().post(new RunnableC0020a());
                TgScBuyPop.this.s.f();
            }
        }

        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayTgBean> baseObjectResponse) {
            if (TgScBuyPop.this.s == null) {
                TgScBuyPop.this.s = new PlayPop(TgScBuyPop.this.k);
                TgScBuyPop.this.s.I0(new C0019a());
            }
            if (TextUtils.isEmpty(TgScBuyPop.this.q)) {
                TgScBuyPop.this.q = "投稿素材购买";
            }
            TgScBuyPop.this.s.K0(baseObjectResponse.getData());
            TgScBuyPop.this.s.M0(TgScBuyPop.this.q);
            TgScBuyPop.this.s.J0(String.valueOf(baseObjectResponse.getData().getPrice()));
            TgScBuyPop.this.s.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements JhTipPop.a {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.JhTipPop.a
            public void a() {
                if (TgScBuyPop.this.r != null) {
                    TgScBuyPop.this.r.a();
                }
                TgScBuyPop.this.f();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JhTipPop jhTipPop = new JhTipPop(TgScBuyPop.this.i());
            jhTipPop.g0("购买成功");
            jhTipPop.e0("您已成功购买该投稿素材");
            jhTipPop.f0(new a());
            jhTipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.v_.a.f.c_.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            /* renamed from: com.luxin.yichuang.pop.TgScBuyPop$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0022a implements JhTipPop.a {
                public C0022a() {
                }

                @Override // com.luxin.yichuang.pop.JhTipPop.a
                public void a() {
                    if (TgScBuyPop.this.r != null) {
                        TgScBuyPop.this.r.a();
                    }
                    TgScBuyPop.this.f();
                }
            }

            public a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != 1) {
                    glide.w_.a.m.b.f(this.b);
                    return;
                }
                JhTipPop jhTipPop = new JhTipPop(TgScBuyPop.this.i());
                jhTipPop.g0("购买成功");
                jhTipPop.e0("您已成功购买该投稿素材");
                jhTipPop.f0(new C0022a());
                jhTipPop.a0();
            }
        }

        public c() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            TgScBuyPop.this.k.m().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();
    }

    public TgScBuyPop(Context context) {
        super(context);
        this.k = (BaseActivity) i();
        Q(context.getResources().getColor(2131099698));
        W(80);
        P(true);
        T(true);
        SpannableString spannableString = new SpannableString("购买前请先阅读并了解《用户素材购买协议》");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), 10, 20, 17);
        spannableString.setSpan(new glide.w_.a.k.a(i(), "用户素材购买协议", "http://api.ycxj.top/upload/qingquanxieyi.html"), 10, 20, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
    }

    public View b() {
        View e = e(R.layout.pop_tg_sc_buy);
        ButterKnife.bind(this, e);
        return e;
    }

    public void k0() {
        PlayPop playPop = this.s;
        if (playPop != null) {
            playPop.y0();
        }
    }

    public void l0(int i, int i2, @Nullable Intent intent) {
        PlayPop playPop = this.s;
        if (playPop != null) {
            playPop.C0(i, i2, intent);
        }
        if (i == glide.v_.a.e.a.q && i2 == glide.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                this.k.m().post(new b());
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new c());
            }
        }
    }

    public void m0(TgCjDetailsBean tgCjDetailsBean) {
        this.q = "易创相机APP购买场景-" + tgCjDetailsBean.getName();
        this.llRootView.setBackgroundResource(R.drawable.bg_td_sc_free_get_pop2);
        this.llTypCjz.setVisibility(8);
        this.viewTypCjzNo.setVisibility(8);
        this.tvBuyTgType.setText("购买场景：" + tgCjDetailsBean.getName());
        this.viewTypCjzNo.setVisibility(0);
        double price = tgCjDetailsBean.getPrice();
        this.l = price;
        this.p = 2;
        this.tvTgScPrice.setText(glide.w_.a.m.c.k(price));
        this.tvTgUserName.setText(tgCjDetailsBean.getUserName());
        glide.g_.a.b.t(i()).t(tgCjDetailsBean.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(this.ivTgUserHead);
    }

    public void n0(LiveThemeBean liveThemeBean) {
        this.q = "易创相机APP购买场景组-" + liveThemeBean.getName();
        this.llRootView.setBackgroundResource(R.drawable.bg_td_sc_free_get_pop);
        this.llTypCjz.setVisibility(8);
        this.viewTypCjzNo.setVisibility(8);
        this.tvBuyTgType.setText("购买场景组：" + liveThemeBean.getName());
        this.llTypCjz.setVisibility(0);
        this.rvCjzCj.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvCjzCj.setAdapter(new TgCjzCjAdapter(liveThemeBean.getList()));
        double price = liveThemeBean.getPrice();
        this.l = price;
        this.p = 1;
        this.tvTgScPrice.setText(glide.w_.a.m.c.k(price));
        this.tvTgUserName.setText(liveThemeBean.getUserName());
        glide.g_.a.b.t(i()).t(liveThemeBean.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(this.ivTgUserHead);
        this.tvCjzCjNum.setText("包含以下" + liveThemeBean.getList().size() + "个场景");
    }

    public void o0(TgGjDetailsBean tgGjDetailsBean) {
        this.q = "易创相机APP购买挂件-" + tgGjDetailsBean.getPendantName();
        this.llRootView.setBackgroundResource(R.drawable.bg_td_sc_free_get_pop2);
        this.llTypCjz.setVisibility(8);
        this.viewTypCjzNo.setVisibility(8);
        this.tvBuyTgType.setText("购买挂件：" + tgGjDetailsBean.getPendantName());
        this.viewTypCjzNo.setVisibility(0);
        double price = tgGjDetailsBean.getPrice();
        this.l = price;
        this.p = 3;
        this.tvTgScPrice.setText(glide.w_.a.m.c.k(price));
        this.tvTgUserName.setText(tgGjDetailsBean.getUserName());
        glide.g_.a.b.t(i()).t(tgGjDetailsBean.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(this.ivTgUserHead);
    }

    @OnClick({R.id.tv_buy})
    public void onViewClicked(View view) {
        if (view.getId() != 2131364558) {
            return;
        }
        if (!this.checkbox.isChecked()) {
            glide.w_.a.m.b.f("请先阅读并同意《用户素材购买协议》");
            return;
        }
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setSucaiId(this.m);
        tdzZtRequest.setSucaiUserId(this.n);
        tdzZtRequest.setSucai_name(this.o);
        tdzZtRequest.setType(this.p);
        tdzZtRequest.setPrice(this.l);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w1(tdzZtRequest).f(this.k.k()), new a());
    }

    public void p0(d dVar) {
        this.r = dVar;
    }

    public void q0(int i, String str, String str2) {
        this.m = i;
        this.n = str;
        this.o = str2;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
