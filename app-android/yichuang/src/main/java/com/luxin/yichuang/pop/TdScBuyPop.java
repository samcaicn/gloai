package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TdScBuyAdapter;
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.pop.JhTipPop;
import com.luxin.yichuang.pop.PlayPop;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.PayVipBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBuyPop extends BasePopupWindow {

    @BindView(2131361977)
    public CheckBox checkbox;
    public final BaseActivity k;
    public TdScBuyAdapter l;
    public List<TdScPackBean> m;
    public TdScPackBean n;
    public int o;
    public String p;
    public e q;
    public PlayPop r;

    @BindView(R.id.rv_buy_item)
    public RecyclerView rvBuyItem;

    @BindView(R.id.tv_get)
    public TextView tvGet;

    @BindView(R.id.tv_xy)
    public TextView tvXy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (TdScBuyPop.this.l.b() != i) {
                TdScBuyPop.this.l.c(i);
                TdScBuyPop.this.l.notifyDataSetChanged();
                TdScBuyPop tdScBuyPop = TdScBuyPop.this;
                tdScBuyPop.n = (TdScPackBean) tdScBuyPop.l.getItem(i);
                TdScBuyPop.this.tvGet.setText("同意协议并支付" + glide.w_.a.m.c.k(TdScBuyPop.this.n.getPrice().doubleValue()) + "元");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PayVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements PlayPop.h {

            /* renamed from: com.luxin.yichuang.pop.TdScBuyPop$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0013a implements Runnable {

                /* renamed from: com.luxin.yichuang.pop.TdScBuyPop$b$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0014a implements JhTipPop.a {
                    public C0014a() {
                    }

                    @Override // com.luxin.yichuang.pop.JhTipPop.a
                    public void a() {
                        if (TdScBuyPop.this.q != null) {
                            TdScBuyPop.this.q.a();
                        }
                        TdScBuyPop.this.f();
                    }
                }

                public RunnableC0013a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    JhTipPop jhTipPop = new JhTipPop(TdScBuyPop.this.i());
                    jhTipPop.g0("购买成功");
                    jhTipPop.e0("您已成功购买");
                    jhTipPop.h0(TdScBuyPop.this.p + "的团队素材-" + TdScBuyPop.this.n.getName());
                    jhTipPop.f0(new C0014a());
                    jhTipPop.a0();
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.PlayPop.h
            public void a() {
                TdScBuyPop.this.k.m().post(new RunnableC0013a());
                TdScBuyPop.this.r.f();
            }
        }

        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            if (TdScBuyPop.this.r == null) {
                TdScBuyPop.this.r = new PlayPop(TdScBuyPop.this.k);
                TdScBuyPop.this.r.I0(new a());
            }
            TdScBuyPop.this.r.L0(baseObjectResponse.getData());
            TdScBuyPop.this.r.M0("团队素材购买");
            TdScBuyPop.this.r.J0(baseObjectResponse.getData().getSumPrice());
            TdScBuyPop.this.r.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements JhTipPop.a {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.JhTipPop.a
            public void a() {
                if (TdScBuyPop.this.q != null) {
                    TdScBuyPop.this.q.a();
                }
                TdScBuyPop.this.f();
            }
        }

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JhTipPop jhTipPop = new JhTipPop(TdScBuyPop.this.i());
            jhTipPop.g0("购买成功");
            jhTipPop.e0("您已成功购买");
            jhTipPop.h0(TdScBuyPop.this.p + "的团队素材-" + TdScBuyPop.this.n.getName());
            jhTipPop.f0(new a());
            jhTipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.v_.a.f.c_.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            /* renamed from: com.luxin.yichuang.pop.TdScBuyPop$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0015a implements JhTipPop.a {
                public C0015a() {
                }

                @Override // com.luxin.yichuang.pop.JhTipPop.a
                public void a() {
                    if (TdScBuyPop.this.q != null) {
                        TdScBuyPop.this.q.a();
                    }
                    TdScBuyPop.this.f();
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
                JhTipPop jhTipPop = new JhTipPop(TdScBuyPop.this.i());
                jhTipPop.g0("购买成功");
                jhTipPop.e0("您已成功购买");
                jhTipPop.h0(TdScBuyPop.this.p + "的团队素材-" + TdScBuyPop.this.n.getName());
                jhTipPop.f0(new C0015a());
                jhTipPop.a0();
            }
        }

        public d() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            TdScBuyPop.this.k.m().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a();
    }

    public TdScBuyPop(Context context) {
        super(context);
        this.m = new ArrayList();
        this.k = (BaseActivity) i();
        Q(context.getResources().getColor(2131099698));
        W(80);
        P(true);
        T(true);
        SpannableString spannableString = new SpannableString("使用前请先阅读并了解《团队素材服务协议》");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(R.color.color_467AF1)), 10, 20, 17);
        spannableString.setSpan(new glide.w_.a.k.a(i(), "团队素材服务协议", "http://api.ycxj.top/upload/qingquanxieyi.html"), 10, 20, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
        this.rvBuyItem.setLayoutManager(new LinearLayoutManager(i()));
        TdScBuyAdapter tdScBuyAdapter = new TdScBuyAdapter(new ArrayList());
        this.l = tdScBuyAdapter;
        tdScBuyAdapter.setOnItemClickListener(new a());
        this.rvBuyItem.setAdapter(this.l);
    }

    public View b() {
        View e2 = e(R.layout.pop_td_sc_buy);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void m0() {
        PlayPop playPop = this.r;
        if (playPop != null) {
            playPop.y0();
        }
    }

    public void n0(int i, int i2, @Nullable Intent intent) {
        PlayPop playPop = this.r;
        if (playPop != null) {
            playPop.C0(i, i2, intent);
        }
        if (i == glide.v_.a.e.a.q && i2 == glide.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                this.k.m().post(new c());
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new d());
            }
        }
    }

    public final void o0(int i) {
        this.k.B();
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setSellerUserId(this.o);
        paymentviprequest.setVipItemId(i);
        glide.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(this.k.k()), new b());
    }

    @OnClick({R.id.tv_get})
    public void onViewClicked(View view) {
        if (view.getId() == 2131364828 && this.n != null) {
            this.checkbox.setChecked(true);
            o0(this.n.getId());
        }
    }

    public void p0(e eVar) {
        this.q = eVar;
    }

    public void q0(int i) {
        this.o = i;
    }

    public void r0(String str) {
        this.p = str;
    }

    public void s0(List<TdScPackBean> list, boolean z, boolean z2, boolean z3, int i) {
        this.l.c(0);
        this.m.clear();
        if (z) {
            return;
        }
        if (z2) {
            for (TdScPackBean tdScPackBean : list) {
                if (tdScPackBean.getId() == 2012) {
                    this.m.add(tdScPackBean);
                }
            }
            this.l.setList(this.m);
            if (this.m.size() > 0) {
                this.n = this.m.get(0);
                this.tvGet.setText("同意协议并补差价支付" + glide.w_.a.m.c.k(this.n.getPrice().doubleValue()) + "元");
                return;
            }
            return;
        }
        for (TdScPackBean tdScPackBean2 : list) {
            if (tdScPackBean2.getId() == 2010 || tdScPackBean2.getId() == 2011) {
                this.m.add(tdScPackBean2);
            }
            if (!z3 && tdScPackBean2.getId() == 2015) {
                this.m.add(tdScPackBean2);
            }
        }
        this.l.c(i);
        this.l.setList(this.m);
        if (this.m.size() > 0) {
            this.n = this.m.get(0);
            this.tvGet.setText("同意协议并支付" + glide.w_.a.m.c.k(this.n.getPrice().doubleValue()) + "元");
        }
        if (this.m.size() > i) {
            this.n = this.m.get(i);
            this.tvGet.setText("同意协议并支付" + glide.w_.a.m.c.k(this.n.getPrice().doubleValue()) + "元");
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
