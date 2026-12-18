package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TdScOpenAdapter;
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.pop.JhTipPop;
import com.luxin.yichuang.pop.PlayPop;
import com.luxin.yichuang.pop.TdScFreeGetPop;
import com.luxin.yichuang.pop.TdScNoJpOpenTipPop;
import com.luxin.yichuang.ui.act.VipActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseFragment;
import com.six.common.bean.PayVipBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import glide.r_.a.d.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScOpenFragment extends BaseFragment {

    @BindView(2131361977)
    public CheckBox checkbox;

    @BindView(R.id.fl_open_other_type)
    public FrameLayout flOpenOtherType;
    public TdScOpenAdapter g;
    public TdScPackBean h;
    public int i;
    public TdScPackBean j;
    public PlayPop k;

    @BindView(R.id.rv_open_type)
    public RecyclerView rvOpenType;

    @BindView(R.id.tv_can_up_zt_num)
    public TextView tvCanUpZtNum;

    @BindView(R.id.tv_can_up_zt_size)
    public TextView tvCanUpZtSize;

    @BindView(R.id.tv_open)
    public TextView tvOpen;

    @BindView(R.id.tv_td_sc_time_out)
    public TextView tvTdScTimeOut;

    @BindView(R.id.tv_td_sc_type)
    public TextView tvTdScType;

    @BindView(R.id.tv_xy)
    public TextView tvXy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TdScPackBean tdScPackBean = (TdScPackBean) TdScOpenFragment.this.g.getItem(i);
            int id = view.getId();
            if (id != 2131363886) {
                if (id != 2131364795) {
                    return;
                }
                new TdScFreeGetPop(TdScOpenFragment.this.e()).a0();
            } else if (TdScOpenFragment.this.g.b() != i) {
                TdScOpenFragment.this.g.d(i);
                TdScOpenFragment.this.g.notifyDataSetChanged();
                TdScOpenFragment.this.h = tdScPackBean;
                TdScOpenFragment.this.J();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<TdScPackBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScPackBean> baseObjectResponse) {
            TdScOpenFragment tdScOpenFragment = TdScOpenFragment.this;
            if (tdScOpenFragment.rvOpenType == null) {
                return;
            }
            tdScOpenFragment.j = baseObjectResponse.getData();
            TdScOpenFragment.this.E();
            TdScOpenFragment.this.K(baseObjectResponse.getData().getId());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            TdScOpenFragment.this.K(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (TdScOpenFragment.this.tvTdScType == null) {
                return;
            }
            TdScOpenFragment.this.tvTdScTimeOut.setText(baseObjectResponse.getData().getTimeout());
            if (TdScOpenFragment.this.j != null) {
                TdScOpenFragment.this.flOpenOtherType.setVisibility(0);
                TdScOpenFragment.this.tvTdScType.setText("已购买：" + TdScOpenFragment.this.j.getName());
                TdScOpenFragment.this.tvCanUpZtNum.setText(TdScOpenFragment.this.j.getNumber() + "个");
                TdScOpenFragment.this.tvCanUpZtSize.setText(TdScOpenFragment.this.j.getSize() + "MB");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<TdScPackBean>>> {
        public final /* synthetic */ int d;

        public d(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdScPackBean>> baseObjectResponse) {
            if (TdScOpenFragment.this.rvOpenType == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(baseObjectResponse.getData());
            int i = -1;
            if (this.d > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i++;
                    if (((TdScPackBean) it.next()).getId() == this.d) {
                        break;
                    }
                }
            }
            if (arrayList.size() - 1 > i) {
                i++;
            }
            TdScOpenFragment.this.g.c(TdScOpenFragment.this.i);
            TdScOpenFragment.this.g.d(i);
            TdScOpenFragment.this.g.setList(arrayList);
            TdScOpenFragment.this.h = (TdScPackBean) arrayList.get(i);
            TdScOpenFragment.this.J();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TdScNoJpOpenTipPop.a {
        public e() {
        }

        @Override // com.luxin.yichuang.pop.TdScNoJpOpenTipPop.a
        public void a() {
            VipActivity.W0(TdScOpenFragment.this.e());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<String>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            if (TdScOpenFragment.this.rvOpenType == null) {
                return;
            }
            glide.w_.a.m.b.f("领取成功");
            q.a.a.c.c().l(new z(0));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<PayVipBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements PlayPop.h {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.PlayPop.h
            public void a() {
                TdScOpenFragment.this.L();
                TdScOpenFragment.this.k.f();
            }
        }

        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            if (TdScOpenFragment.this.k == null) {
                TdScOpenFragment.this.k = new PlayPop(TdScOpenFragment.this.e());
                TdScOpenFragment.this.k.I0(new a());
            }
            TdScOpenFragment.this.k.L0(baseObjectResponse.getData());
            TdScOpenFragment.this.k.M0("团队素材套餐购买");
            TdScOpenFragment.this.k.J0(baseObjectResponse.getData().getSumPrice());
            TdScOpenFragment.this.k.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.v_.a.f.c_.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == 1) {
                    TdScOpenFragment.this.L();
                } else {
                    glide.w_.a.m.b.f(this.b);
                }
            }
        }

        public h() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            TdScOpenFragment.this.c().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements JhTipPop.a {
            public a(i iVar) {
            }

            @Override // com.luxin.yichuang.pop.JhTipPop.a
            public void a() {
                q.a.a.c.c().l(new z(0));
            }
        }

        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("购买成功");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (TdScOpenFragment.this.tvOpen == null) {
                return;
            }
            JhTipPop jhTipPop = new JhTipPop(TdScOpenFragment.this.e());
            jhTipPop.g0("购买成功");
            jhTipPop.e0("您已成功购买" + TdScOpenFragment.this.h.getName());
            jhTipPop.f0(new a(this));
            jhTipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static TdScOpenFragment G() {
        return new TdScOpenFragment();
    }

    public final void E() {
        this.tvTdScType.setText("---");
        this.tvCanUpZtNum.setText("---");
        this.tvCanUpZtSize.setText("---");
        this.tvTdScTimeOut.setText("---");
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(glide.w_.a.b.b.i()));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new c());
    }

    public final void F() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t0(), new b());
    }

    public final void H(int i2) {
        m();
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setVipItemId(i2);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(b()), new g());
    }

    public final void I() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e(), new f());
    }

    public final void J() {
        this.tvOpen.setText("--- ");
        if (this.h != null) {
            this.tvOpen.setText("购买" + this.h.getName() + glide.w_.a.m.c.k(this.h.getPrice().doubleValue()) + "元");
            if (this.h.getId() == 2006 && this.i == 0 && glide.w_.a.b.b.t()) {
                this.tvOpen.setText("免费领取");
            }
            if (this.h.getId() < this.i) {
                this.tvOpen.setText("选择的套餐不能低于当前套餐");
            }
        }
    }

    public final void K(int i2) {
        this.i = i2;
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).O2(), new d(i2));
    }

    public final void L() {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(glide.w_.a.b.b.i()));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new i());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_td_sc_open;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.flOpenOtherType.setVisibility(8);
        F();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        SpannableString spannableString = new SpannableString("使用前请先阅读并了解《团队素材服务协议》");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(R.color.color_467AF1)), 10, 20, 17);
        spannableString.setSpan(new glide.w_.a.k.a(e(), "团队素材服务协议", "http://api.ycxj.top/upload/qingquanxieyi.html"), 10, 20, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
        this.rvOpenType.setLayoutManager(new LinearLayoutManager(e()));
        TdScOpenAdapter tdScOpenAdapter = new TdScOpenAdapter(new ArrayList());
        this.g = tdScOpenAdapter;
        tdScOpenAdapter.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.tv_free_get});
        this.g.setOnItemChildClickListener(new a());
        this.rvOpenType.setAdapter(this.g);
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        PlayPop playPop = this.k;
        if (playPop != null) {
            playPop.C0(i2, i3, intent);
        }
        if (i2 == glide.v_.a.e.a.q && i3 == glide.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                L();
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new h());
            }
        }
    }

    @OnClick({R.id.tv_open})
    public void onClick(View view) {
        if (view.getId() != 2131365098) {
            return;
        }
        if (!glide.w_.a.b.b.t()) {
            TdScNoJpOpenTipPop tdScNoJpOpenTipPop = new TdScNoJpOpenTipPop(e());
            tdScNoJpOpenTipPop.e0(new e());
            tdScNoJpOpenTipPop.a0();
            return;
        }
        TdScPackBean tdScPackBean = this.h;
        if (tdScPackBean != null && tdScPackBean.getId() < this.i) {
            glide.w_.a.m.b.f("选择的套餐不能低于当前套餐");
            return;
        }
        if (!this.checkbox.isChecked()) {
            glide.w_.a.m.b.f("请先阅读并且同意团队素材服务协议");
            return;
        }
        TdScPackBean tdScPackBean2 = this.h;
        if (tdScPackBean2 != null) {
            if (tdScPackBean2.getId() == 2006) {
                I();
            } else {
                H(this.h.getId());
            }
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }
}
