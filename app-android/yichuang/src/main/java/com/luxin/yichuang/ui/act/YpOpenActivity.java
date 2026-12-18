package com.luxin.yichuang.ui.act;

import android.app.Activity;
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
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.PayVipBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpOpenActivity extends BaseActivity {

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

        /* JADX WARN: Type inference failed for: r3v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YpOpenActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TdScPackBean tdScPackBean = (TdScPackBean) YpOpenActivity.this.g.getItem(i);
            int id = view.getId();
            if (id != 2131363886) {
                if (id != 2131364795) {
                    return;
                }
                var r3 = YpOpenActivity.this;
                r3.l();
                new TdScFreeGetPop(r3).a0();
                return;
            }
            if (YpOpenActivity.this.g.b() != i) {
                YpOpenActivity.this.g.d(i);
                YpOpenActivity.this.g.notifyDataSetChanged();
                YpOpenActivity.this.h = tdScPackBean;
                YpOpenActivity.this.V();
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
            YpOpenActivity ypOpenActivity = YpOpenActivity.this;
            if (ypOpenActivity.rvOpenType == null) {
                return;
            }
            ypOpenActivity.j = baseObjectResponse.getData();
            YpOpenActivity.this.R();
            YpOpenActivity.this.X(baseObjectResponse.getData().getId());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            YpOpenActivity.this.X(0);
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
            if (YpOpenActivity.this.tvTdScType == null) {
                return;
            }
            YpOpenActivity.this.tvTdScTimeOut.setText(baseObjectResponse.getData().getTimeout());
            if (YpOpenActivity.this.j != null) {
                YpOpenActivity.this.flOpenOtherType.setVisibility(0);
                YpOpenActivity.this.tvTdScType.setText("已购买：" + YpOpenActivity.this.j.getName());
                YpOpenActivity.this.tvCanUpZtNum.setText(YpOpenActivity.this.j.getNumber() + "个");
                YpOpenActivity.this.tvCanUpZtSize.setText(YpOpenActivity.this.j.getSize() + "MB");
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
            if (YpOpenActivity.this.rvOpenType == null) {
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
            YpOpenActivity.this.g.c(YpOpenActivity.this.i);
            YpOpenActivity.this.g.d(i);
            YpOpenActivity.this.g.setList(arrayList);
            YpOpenActivity.this.h = (TdScPackBean) arrayList.get(i);
            YpOpenActivity.this.V();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TdScNoJpOpenTipPop.a {
        public e() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.six.common.base.BaseActivity, android.app.Activity, com.luxin.yichuang.ui.act.YpOpenActivity] */
        @Override // com.luxin.yichuang.pop.TdScNoJpOpenTipPop.a
        public void a() {
            var r0 = YpOpenActivity.this;
            r0.l();
            VipActivity.W0(r0);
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

        /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YpOpenActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            if (YpOpenActivity.this.rvOpenType == null) {
                return;
            }
            glide.w_.a.m.b.f("领取成功");
            var r1 = YpOpenActivity.this;
            r1.l();
            CloudDiskActivity.e0(r1);
            YpOpenActivity.this.finish();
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
                YpOpenActivity.this.Y();
                YpOpenActivity.this.k.f();
            }
        }

        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YpOpenActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            if (YpOpenActivity.this.k == null) {
                YpOpenActivity ypOpenActivity = YpOpenActivity.this;
                var r1 = YpOpenActivity.this;
                r1.l();
                ypOpenActivity.k = new PlayPop(r1);
                YpOpenActivity.this.k.I0(new a());
            }
            YpOpenActivity.this.k.L0(baseObjectResponse.getData());
            YpOpenActivity.this.k.M0("团队素材套餐购买");
            YpOpenActivity.this.k.J0(baseObjectResponse.getData().getSumPrice());
            YpOpenActivity.this.k.a0();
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
                    YpOpenActivity.this.Y();
                } else {
                    glide.w_.a.m.b.f(this.b);
                }
            }
        }

        public h() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            YpOpenActivity.this.runOnUiThread(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements JhTipPop.a {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.JhTipPop.a
            public void a() {
                YpOpenActivity.this.finish();
            }
        }

        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("购买成功");
            YpOpenActivity.this.finish();
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YpOpenActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (YpOpenActivity.this.tvOpen == null) {
                return;
            }
            var r3 = YpOpenActivity.this;
            r3.l();
            JhTipPop jhTipPop = new JhTipPop(r3);
            jhTipPop.g0("购买成功");
            jhTipPop.e0("您已成功购买" + YpOpenActivity.this.h.getName());
            jhTipPop.f0(new a());
            jhTipPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void W(Activity activity) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) YpOpenActivity.class), 5);
    }

    public final void R() {
        this.tvTdScType.setText("---");
        this.tvCanUpZtNum.setText("---");
        this.tvCanUpZtSize.setText("---");
        this.tvTdScTimeOut.setText("---");
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(glide.w_.a.b.b.i()));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new c());
    }

    public final void S() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t0(), new b());
    }

    public final void T(int i2) {
        B();
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setVipItemId(i2);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(k()), new g());
    }

    public final void U() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e(), new f());
    }

    public final void V() {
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

    public final void X(int i2) {
        this.i = i2;
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).O2(), new d(i2));
    }

    public final void Y() {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(glide.w_.a.b.b.i()));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new i());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_yp_open;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        PlayPop playPop = this.k;
        if (playPop != null) {
            playPop.C0(i2, i3, intent);
        }
        if (i2 == glide.v_.a.e.a.q && i3 == glide.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(glide.v_.a.e.a.l);
            if (glide.v_.a.e.a.g.equals(stringExtra)) {
                Y();
            } else if (glide.v_.a.e.a.h.equals(stringExtra)) {
                glide.w_.a.m.b.f("支付失败");
            } else {
                glide.v_.a.a.f().d(stringExtra, new h());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_open})
    public void onClick(View view) {
        if (view.getId() != 2131365098) {
            return;
        }
        if (!glide.w_.a.b.b.t()) {
            l();
            TdScNoJpOpenTipPop tdScNoJpOpenTipPop = new TdScNoJpOpenTipPop(this);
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
                U();
            } else {
                T(this.h.getId());
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.flOpenOtherType.setVisibility(8);
        S();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("团队素材");
        this.e.f(8);
        SpannableString spannableString = new SpannableString("使用前请先阅读并了解《团队素材服务协议》");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(R.color.color_467AF1)), 10, 20, 17);
        l();
        spannableString.setSpan(new glide.w_.a.k.a(this, "团队素材服务协议", "http://api.ycxj.top/upload/qingquanxieyi.html"), 10, 20, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
        RecyclerView recyclerView = this.rvOpenType;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        TdScOpenAdapter tdScOpenAdapter = new TdScOpenAdapter(new ArrayList());
        this.g = tdScOpenAdapter;
        tdScOpenAdapter.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.tv_free_get});
        this.g.setOnItemChildClickListener(new a());
        this.rvOpenType.setAdapter(this.g);
    }
}
