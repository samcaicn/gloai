package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.VipAdapter;
import com.luxin.yichuang.adapter.VipQyAdapter;
import com.luxin.yichuang.adapter.VipQyBtnAdapter;
import com.luxin.yichuang.adapter.VipQyTopAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.TgVipBean;
import com.luxin.yichuang.bean.VipQyBean;
import com.luxin.yichuang.bean.VipTopQy;
import com.luxin.yichuang.pop.JhTipPop;
import com.luxin.yichuang.pop.PlayPop;
import com.luxin.yichuang.pop.SpecialOfferPop;
import com.six.common.act.WebViewActivity;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.bean.VipRetainBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import com.six.common.view.MyScrollView;
import com.six.common.view.NiceImageView;
import f.r_.a.d.u;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipActivity extends MyActivity {
    public Timer A;
    public VipQyBtnAdapter B;
    public long C;

    @BindView(R.id.fl_jp_vip)
    public FrameLayout flJpVip;
    public VipProductBean2 i;

    @BindView(2131362368)
    public ImageView ivBack;

    @BindView(R.id.iv_djs_yhj)
    public ImageView ivDjsYhj;

    @BindView(R.id.iv_svip_qy)
    public ImageView ivSvipQy;

    @BindView(2131362802)
    public ImageView ivTip;

    @BindView(R.id.iv_user_head)
    public NiceImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public int j;

    @BindView(R.id.ll_activation)
    public ImageView llActivation;

    @BindView(R.id.ll_djs)
    public LinearLayout llDjs;

    @BindView(R.id.ll_djs_title)
    public LinearLayout llDjsTitle;

    @BindView(R.id.ll_top_zd_view)
    public LinearLayout llTopZdView;

    @BindView(R.id.ll_vip_qy_btn)
    public LinearLayout llVipQyBtn;
    public CountDownTimer m;

    @BindView(R.id.member_grad_view)
    public RecyclerView mGridView;

    @BindView(R.id.my_ScrollView)
    public MyScrollView myScrollView;
    public TgVipBean n;
    public VipAdapter p;
    public boolean q;
    public boolean r;

    @BindView(R.id.rl_pt_vip)
    public RelativeLayout rlPtVip;

    @BindView(R.id.rl_top_view)
    public RelativeLayout rlTopView;

    @BindView(R.id.rv_qy)
    public RecyclerView rvQy;

    @BindView(R.id.rv_qy_btn)
    public RecyclerView rvQyBtn;
    public int s;
    public VipProductBean2 t;

    @BindView(R.id.tv_buy2)
    public TextView tvBuy2;

    @BindView(R.id.tv_hour)
    public TextView tvHour;

    @BindView(R.id.tv_jp_bcj)
    public TextView tvJpBcj;

    @BindView(R.id.tv_jp_hxj)
    public TextView tvJpHxj;

    @BindView(R.id.tv_jp_tg_jl)
    public TextView tvJpTgJl;

    @BindView(R.id.tv_jp_vip_tab)
    public TextView tvJpVipTab;

    @BindView(R.id.tv_jp_yhj)
    public TextView tvJpYhj;

    @BindView(R.id.tv_minute)
    public TextView tvMinute;

    @BindView(R.id.tv_ms)
    public TextView tvMs;

    @BindView(R.id.tv_pt_vip_tab)
    public TextView tvPtVipTab;

    @BindView(R.id.tv_pt_yhj)
    public TextView tvPtYhj;

    @BindView(R.id.tv_qy_content)
    public TextView tvQyContent;

    @BindView(R.id.tv_qy_name)
    public TextView tvQyName;

    @BindView(R.id.tv_qy_title)
    public TextView tvQyTitle;

    @BindView(R.id.tv_s)
    public TextView tvS;

    @BindView(R.id.tv_update_fl)
    public TextView tvUpdateFl;

    @BindView(R.id.tv_user_phone)
    public TextView tvUserPhone;

    @BindView(R.id.tv_user_vip_type)
    public TextView tvUserVipType;

    @BindView(R.id.tv_vip_tab)
    public TextView tvVipTab;

    @BindView(R.id.tv_xy)
    public TextView tvXy;
    public VipProductBean2 u;
    public VipProductBean2 v;

    @BindView(R.id.viewPager2)
    public ViewPager2 viewPager;
    public VipQyAdapter w;
    public PlayPop x;
    public List<VipTopQy> y;
    public VipQyTopAdapter z;
    public List<VipProductBean2> k = new ArrayList();
    public boolean l = false;
    public List<PtVipBean> o = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<VipProductBean2>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            VipActivity.this.K0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VipProductBean2> baseObjectResponse) {
            VipActivity.this.t = baseObjectResponse.getData();
            VipActivity.this.tvPtYhj.setText(f.w_.a.m.c.k(VipActivity.this.t.getPrice() - VipActivity.this.t.getReduction()));
            VipActivity.this.K0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<VipProductBean2>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            VipActivity.this.o();
            f.w_.a.m.b.f(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x013c  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e7 A[EDGE_INSN: B:34:0x00e7->B:25:0x00e7 BREAK  A[LOOP:1: B:18:0x00bf->B:22:0x00e4], SYNTHETIC] */
        @Override // com.six.common.net.base.BaseObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void d(java.lang.String r6, com.six.common.net.base.BaseObjectResponse<java.util.List<com.six.common.bean.VipProductBean2>> r7) {
            /*
                Method dump skipped, instructions count: 324
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.VipActivity.b.d(java.lang.String, com.six.common.net.base.BaseObjectResponse):void");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            f.w_.a.m.a.c("user:" + data.toString());
            f.w_.a.m.a.c("update:" + (f.w_.a.b.b.j().equals(data) ^ true));
            if (f.w_.a.b.b.j().equals(data)) {
                return;
            }
            f.w_.a.b.b.N(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            VipActivity.this.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.VipActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w_.a.m.a.b("getConfigNew", "会员权益对比_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            var r4 = VipActivity.this;
            r4.l();
            WebViewActivity.d0(r4, "会员权益对比", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<PayVipBean>> {
        public final /* synthetic */ int d;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements PlayPop.h {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.PlayPop.h
            public void a() {
                VipActivity.this.Q(true);
                VipActivity.this.x.f();
            }
        }

        public e(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w_.a.m.b.f(str);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.VipActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            if (VipActivity.this.x == null) {
                VipActivity vipActivity = VipActivity.this;
                var r1 = VipActivity.this;
                r1.l();
                vipActivity.x = new PlayPop(r1);
                VipActivity.this.x.I0(new a());
            }
            VipActivity.this.x.L0(baseObjectResponse.getData());
            VipActivity.this.x.J0(baseObjectResponse.getData().getSumPrice());
            VipActivity.this.x.N0(true);
            VipActivity.this.x.z0();
            VipActivity.this.x.a0();
            int i = this.d;
            if (i == 2000 || i == 2002) {
                VipActivity.this.x.M0("购买会员-金牌会员");
                VipActivity.this.x.w0();
                return;
            }
            if (i == 138) {
                VipActivity.this.x.M0("购买会员-SVIP终身会员");
                VipActivity.this.x.w0();
            } else if (i == 139) {
                VipActivity.this.x.M0("购买会员-SVIP年度会员");
                VipActivity.this.x.w0();
            } else if (i == 140) {
                VipActivity.this.x.M0("购买会员-SVIP月度会员");
            } else if (VipActivity.this.s == 0) {
                VipActivity.this.x.M0("购买会员-普通会员");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements f.v_.a.f.c_.b {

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
                if (this.a != 1) {
                    f.w_.a.m.b.f(this.b);
                    return;
                }
                f.w_.a.m.b.f("支付成功");
                VipActivity.this.C("正在刷新会员信息，请稍后...");
                VipActivity.this.P();
                if (VipActivity.this.x != null) {
                    VipActivity.this.x.f();
                }
            }
        }

        public f() {
        }

        @Override // f.v_.a.f.c_.b
        public void a(int i, String str) {
            VipActivity.this.runOnUiThread(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements JhTipPop.a {
        public g() {
        }

        @Override // com.luxin.yichuang.pop.JhTipPop.a
        public void a() {
            VipActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<VipRetainBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements SpecialOfferPop.b {
            public a() {
            }

            @Override // com.luxin.yichuang.pop.SpecialOfferPop.b
            public void affirm() {
                if (VipActivity.this.i != null) {
                    VipActivity vipActivity = VipActivity.this;
                    vipActivity.P0(vipActivity.i.getId());
                }
            }

            @Override // com.luxin.yichuang.pop.SpecialOfferPop.b
            public void cancel() {
                VipActivity.this.finish();
            }
        }

        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w_.a.m.a.c(str);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.VipActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VipRetainBean> baseObjectResponse) {
            VipRetainBean data = baseObjectResponse.getData();
            f.w_.a.m.a.c(data.toString());
            if (data == null) {
                return;
            }
            var r0 = VipActivity.this;
            r0.l();
            SpecialOfferPop specialOfferPop = new SpecialOfferPop(r0);
            specialOfferPop.f0(data);
            specialOfferPop.e0(new a());
            specialOfferPop.a0();
            VipActivity.this.l = true;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            VipActivity.this.l = true;
            VipActivity.this.E();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements f.i_.a.a.a.g.d {
        public i() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            f.r_.a.g.e.f(((VipQyBean) VipActivity.this.w.getItem(i)).getFunction());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements f.i_.a.a.a.g.d {
        public j() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            VipTopQy vipTopQy = (VipTopQy) VipActivity.this.B.getItem(i);
            if (VipActivity.this.B.b() != i) {
                VipActivity.this.B.c(i);
                VipActivity.this.B.notifyDataSetChanged();
                VipActivity.this.tvQyName.setText(vipTopQy.getName());
                VipActivity.this.tvQyContent.setText(vipTopQy.getDescribe());
                VipActivity.this.z.d(i);
                VipActivity.this.viewPager.setCurrentItem(i, true);
                VipActivity.this.F0();
                if (f.w_.a.m.e.v(vipTopQy.getVideoUrl())) {
                    return;
                }
                VipActivity.this.X0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements VipQyTopAdapter.c {
        public k() {
        }

        @Override // com.luxin.yichuang.adapter.VipQyTopAdapter.c
        public void a() {
            VipActivity.this.O0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements f.i_.a.a.a.g.d {
        public l() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            for (int i2 = 0; i2 < VipActivity.this.k.size(); i2++) {
                ((VipProductBean2) VipActivity.this.k.get(i2)).setIsSelect(0);
            }
            VipActivity.this.j = i;
            ((VipProductBean2) VipActivity.this.k.get(i)).setIsSelect(1);
            VipActivity.this.p.notifyDataSetChanged();
            VipActivity vipActivity = VipActivity.this;
            vipActivity.v = (VipProductBean2) vipActivity.k.get(i);
            VipActivity vipActivity2 = VipActivity.this;
            vipActivity2.Q0(vipActivity2.v);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<List<VipTopQy>>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipTopQy>> baseObjectResponse) {
            VipActivity vipActivity = VipActivity.this;
            if (vipActivity.tvBuy2 == null) {
                return;
            }
            vipActivity.y.clear();
            VipActivity.this.y.addAll(baseObjectResponse.getData());
            if (VipActivity.this.y.size() > 0) {
                VipActivity vipActivity2 = VipActivity.this;
                vipActivity2.tvQyName.setText(((VipTopQy) vipActivity2.y.get(0)).getName());
                VipActivity vipActivity3 = VipActivity.this;
                vipActivity3.tvQyContent.setText(((VipTopQy) vipActivity3.y.get(0)).getDescribe());
                VipActivity.this.p.notifyDataSetChanged();
                VipActivity.this.z.notifyDataSetChanged();
                VipActivity.this.llVipQyBtn.setVisibility(0);
                VipActivity.this.F0();
                if (f.w_.a.m.e.v(((VipTopQy) VipActivity.this.y.get(0)).getVideoUrl())) {
                    return;
                }
                VipActivity.this.X0();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TimerTask {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VipActivity.this.O0();
            }
        }

        public n() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            VipActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public o() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            VipActivity.this.o.clear();
            VipActivity.this.o.addAll(baseObjectResponse.getData());
            VipActivity.this.L0();
            VipActivity.this.J0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<TgVipBean>> {
        public p() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgVipBean> baseObjectResponse) {
            VipActivity.this.n = baseObjectResponse.getData();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends CountDownTimer {
        public q(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            VipActivity.this.G0();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            VipActivity.this.C -= 17;
            String[] split = f.w_.a.m.j.p(VipActivity.this.C).split(":");
            if (split.length == 4) {
                VipActivity.this.tvHour.setText(split[0]);
                VipActivity.this.tvMinute.setText(split[1]);
                VipActivity.this.tvS.setText(split[2]);
                VipActivity.this.tvMs.setText(split[3]);
            }
        }
    }

    public static void W0(Activity activity) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) VipActivity.class), 1032);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        if (this.l || f.w_.a.b.b.j().getVipStatus() == 1 || !f.w_.a.b.b.n()) {
            super.E();
        } else {
            M0();
        }
    }

    public final void F0() {
        Timer timer = this.A;
        if (timer != null) {
            timer.cancel();
            this.A = null;
        }
    }

    public void G0() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            long time = 86400000 - (currentTimeMillis - simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(currentTimeMillis))).getTime());
            f.w_.a.m.a.b("aaat", "remainTime:" + time);
            CountDownTimer countDownTimer = this.m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.m = null;
            }
            this.C = time;
            q qVar = new q(time, 17L);
            this.m = qVar;
            qVar.start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void H0() {
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("vip_2activit");
        f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.r_.a.h.a.a().b(f.r_.a.h.d.a_.class)).q(ptVipBean).f(k()), new o());
        f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.r_.a.h.a.a().b(f.r_.a.h.d.a_.class)).R1().f(k()), new p());
    }

    public final void I0() {
        this.llVipQyBtn.setVisibility(8);
        f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.r_.a.h.a.a().b(f.r_.a.h.d.a_.class)).i().f(k()), new m());
    }

    public void J0() {
        f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.w_.a.f.e_.a().b(f.r_.a.h.d.a_.class)).i2().f(j()), new c(false));
    }

    public final void K0() {
        f.w_.a.f.f_.a(((f.w_.a.f.g_.a) f.w_.a.f.e_.a().b(f.w_.a.f.g_.a.class)).j().f(k()), new b());
    }

    public final void L0() {
        B();
        f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.w_.a.f.e_.a().b(f.r_.a.h.d.a_.class)).Z1().f(j()), new a());
    }

    public final void M0() {
        f.w_.a.f.f_.a(((f.w_.a.f.g_.a) f.w_.a.f.e_.a().b(f.w_.a.f.g_.a.class)).b(), new h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("专属素材", Integer.valueOf(R.drawable.icon_vip_qy_01sc));
        linkedHashMap.put("高级美颜", Integer.valueOf(R.drawable.icon_vip_qy_02my));
        linkedHashMap.put("遥控器", Integer.valueOf(R.drawable.icon_vip_qy_13ykq));
        linkedHashMap.put("半出镜玩法", Integer.valueOf(R.drawable.icon_vip_qy_30game));
        linkedHashMap.put("滚动字幕", Integer.valueOf(R.drawable.icon_vip_qy_08zm));
        linkedHashMap.put("场景数量不限", Integer.valueOf(R.drawable.icon_vip_qy_05cj_num));
        linkedHashMap.put("人像效果", Integer.valueOf(R.drawable.icon_vip_qy_23rx_xg));
        linkedHashMap.put("挂件效果", Integer.valueOf(R.drawable.icon_vip_qy_24gj_xg));
        linkedHashMap.put("多图层无限制", Integer.valueOf(R.drawable.icon_vip_qy_04tc));
        linkedHashMap.put("AI无绿幕", Integer.valueOf(R.drawable.icon_vip_qy_09wlm));
        linkedHashMap.put("找素材", Integer.valueOf(R.drawable.icon_vip_qy_12qsy));
        linkedHashMap.put("时钟组件", Integer.valueOf(R.drawable.icon_vip_qy_19sz));
        linkedHashMap.put("自动换场景", Integer.valueOf(R.drawable.icon_vip_qy_11zd_hcj));
        linkedHashMap.put("人像替身", Integer.valueOf(R.drawable.icon_rx_ts_vip_qx));
        linkedHashMap.put("人像位置记忆", Integer.valueOf(R.drawable.icon_vip_qy_10rx_wz));
        linkedHashMap.put("幻影分身", Integer.valueOf(R.drawable.icon_vip_qy_03fs));
        linkedHashMap.put("固定贴纸", Integer.valueOf(R.drawable.icon_vip_qy_20tz));
        linkedHashMap.put("多机位", Integer.valueOf(R.drawable.icon_vip_qy_14djw));
        linkedHashMap.put("虚实对比", Integer.valueOf(R.drawable.icon_vip_qy_15db_ms));
        linkedHashMap.put("场景运镜", Integer.valueOf(R.drawable.icon_vip_qy_16yj));
        linkedHashMap.put("场景提词", Integer.valueOf(R.drawable.icon_vip_qy_17cj_tc));
        linkedHashMap.put("素材分享", Integer.valueOf(R.drawable.icon_vip_qy_cjz_fx));
        linkedHashMap.put("素材导入", Integer.valueOf(R.drawable.icon_vip_qy_cjz_dr));
        linkedHashMap.put("团队素材", Integer.valueOf(R.drawable.icon_vip_qy_18td_sc));
        linkedHashMap.put("氛围音效", Integer.valueOf(R.drawable.icon_vip_qy_21yx));
        linkedHashMap.put("音乐歌词", Integer.valueOf(R.drawable.icon_vip_qy_22yy));
        linkedHashMap.put("专属客服", Integer.valueOf(R.drawable.icon_vip_qy_06kf));
        linkedHashMap.put("飞行轨迹", Integer.valueOf(R.drawable.icon_vip_qy_07gj));
        linkedHashMap.put("素材投稿", Integer.valueOf(R.drawable.icon_vip_qy_sctg));
        linkedHashMap.put("脸部特效", Integer.valueOf(R.drawable.icon_vip_qy_face_tx));
        linkedHashMap.put("复制场景组", Integer.valueOf(R.drawable.icon_vip_qy_fz_cjz));
        linkedHashMap.put("更多", Integer.valueOf(R.drawable.icon_vip_qy_25gd));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("专属素材", f.r_.a.g.e.l);
        linkedHashMap2.put("高级美颜", f.r_.a.g.e.b);
        linkedHashMap2.put("遥控器", f.r_.a.g.e.y);
        linkedHashMap2.put("半出镜玩法", f.r_.a.g.e.E);
        linkedHashMap2.put("滚动字幕", f.r_.a.g.e.c);
        linkedHashMap2.put("场景数量不限", f.r_.a.g.e.s);
        linkedHashMap2.put("人像效果", f.r_.a.g.e.o);
        linkedHashMap2.put("挂件效果", f.r_.a.g.e.o);
        linkedHashMap2.put("多图层无限制", f.r_.a.g.e.k);
        linkedHashMap2.put("AI无绿幕", f.r_.a.g.e.A);
        linkedHashMap2.put("找素材", f.r_.a.g.e.x);
        linkedHashMap2.put("时钟组件", f.r_.a.g.e.g);
        linkedHashMap2.put("自动换场景", f.r_.a.g.e.t);
        linkedHashMap2.put("人像替身", f.r_.a.g.e.P);
        linkedHashMap2.put("人像位置记忆", f.r_.a.g.e.p);
        linkedHashMap2.put("幻影分身", f.r_.a.g.e.e);
        linkedHashMap2.put("固定贴纸", f.r_.a.g.e.h);
        linkedHashMap2.put("多机位", f.r_.a.g.e.j);
        linkedHashMap2.put("虚实对比", f.r_.a.g.e.q);
        linkedHashMap2.put("场景运镜", f.r_.a.g.e.d);
        linkedHashMap2.put("场景提词", f.r_.a.g.e.n);
        linkedHashMap2.put("素材分享", f.r_.a.g.e.M);
        linkedHashMap2.put("素材导入", f.r_.a.g.e.L);
        linkedHashMap2.put("团队素材", f.r_.a.g.e.z);
        linkedHashMap2.put("氛围音效", f.r_.a.g.e.i);
        linkedHashMap2.put("音乐歌词", f.r_.a.g.e.B);
        linkedHashMap2.put("专属客服", f.r_.a.g.e.C);
        linkedHashMap2.put("飞行轨迹", f.r_.a.g.e.f357f);
        linkedHashMap2.put("素材投稿", f.r_.a.g.e.Q);
        linkedHashMap2.put("脸部特效", f.r_.a.g.e.b);
        linkedHashMap2.put("复制场景组", f.r_.a.g.e.S);
        linkedHashMap2.put("更多", f.r_.a.g.e.b);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            VipQyBean vipQyBean = new VipQyBean();
            String str = (String) entry.getKey();
            vipQyBean.setVipQyName(str);
            vipQyBean.setVipQyIcon(((Integer) entry.getValue()).intValue());
            vipQyBean.setFunction((String) linkedHashMap2.get(str));
            arrayList.add(vipQyBean);
        }
        RecyclerView recyclerView = this.rvQy;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 5));
        VipQyAdapter vipQyAdapter = new VipQyAdapter(arrayList);
        this.w = vipQyAdapter;
        vipQyAdapter.setOnItemClickListener(new i());
        this.rvQy.setAdapter(this.w);
        RecyclerView recyclerView2 = this.rvQyBtn;
        l();
        recyclerView2.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.y = new ArrayList();
        VipQyBtnAdapter vipQyBtnAdapter = new VipQyBtnAdapter(this.y);
        this.B = vipQyBtnAdapter;
        vipQyBtnAdapter.setOnItemClickListener(new j());
        this.rvQyBtn.setAdapter(this.B);
        this.viewPager.setUserInputEnabled(false);
        RecyclerView childAt = this.viewPager.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        VipQyTopAdapter vipQyTopAdapter = new VipQyTopAdapter(this.y);
        this.z = vipQyTopAdapter;
        vipQyTopAdapter.c(new k());
        this.viewPager.setAdapter(this.z);
    }

    public final void O0() {
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            return;
        }
        int currentItem = viewPager2.getCurrentItem() + 1;
        if (currentItem >= this.y.size()) {
            currentItem = 0;
        }
        this.z.d(currentItem);
        this.viewPager.setCurrentItem(currentItem, true);
        VipTopQy vipTopQy = this.y.get(currentItem);
        this.B.c(currentItem);
        this.B.notifyDataSetChanged();
        this.tvQyName.setText(vipTopQy.getName());
        this.tvQyContent.setText(vipTopQy.getDescribe());
        F0();
        if (f.w_.a.m.e.v(vipTopQy.getVideoUrl())) {
            return;
        }
        X0();
    }

    public final void P0(int i2) {
        B();
        paymentVipRequest paymentviprequest = new paymentVipRequest();
        paymentviprequest.setVipItemId(i2);
        f.w_.a.f.f_.a(((f.w_.a.f.g_.a) f.w_.a.f.e_.a().b(f.w_.a.f.g_.a.class)).g(paymentviprequest).f(k()), new e(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity
    public void Q(boolean z) {
        String str;
        super.Q(z);
        if (this.ivUserHead == null) {
            return;
        }
        f.w_.a.m.a.c("getUserInfoSuccess:" + z);
        o();
        if (!z) {
            f.w_.a.m.b.f("刷新vip信息失败！");
            return;
        }
        q.a.a.c.c().l(new f.w_.a.d.e());
        UserBean j2 = f.w_.a.b.b.j();
        if (j2.getVipStatus() == 1) {
            str = j2.getVipType2() == 4 ? "已激活为金牌会员" : (j2.getVipId() == 138 || j2.getVipId() == 141) ? "已激活为SVIP终身会员" : (j2.getVipId() == 139 || j2.getVipId() == 142) ? "已激活为SVIP年卡会员" : "已激活为SVIP月卡会员";
        } else {
            String str2 = j2.getVipType2() == 1 ? "已激活为特惠会员" : "已激活为会员";
            if (j2.getVipType2() == 5) {
                str2 = "已激活为特供会员";
            }
            str = j2.getVipType2() == 6 ? "已激活为普通VIP" : str2;
        }
        l();
        JhTipPop jhTipPop = new JhTipPop(this);
        jhTipPop.e0("恭喜您，手机号:" + f.w_.a.b.b.j().getPhone() + "\n" + str);
        jhTipPop.f0(new g());
        jhTipPop.a0();
    }

    public final void Q0(VipProductBean2 vipProductBean2) {
        if (vipProductBean2 == null) {
            return;
        }
        this.i = vipProductBean2;
        this.s = 1;
        if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002) {
            this.s = 2;
        }
        if (vipProductBean2.equals(this.t)) {
            this.s = 0;
        }
        if (this.n != null) {
            f.g_.a.n.e Y = new f.g_.a.n.e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
            int i2 = this.s;
            if (i2 == 2) {
                l();
                f.g_.a.b.w(this).t(this.n.getJinpai_quanyi()).q0(Y).A0(this.ivSvipQy);
                this.tvQyTitle.setText("金牌会员权益");
                this.ivDjsYhj.setImageResource(R.drawable.icon_djs_vip_jp);
                this.tvHour.setTextColor(f.w_.a.m.c.p(2131099822));
                this.tvHour.setBackgroundResource(R.drawable.shape_djs_vip_jp);
                this.tvMinute.setTextColor(f.w_.a.m.c.p(2131099822));
                this.tvMinute.setBackgroundResource(R.drawable.shape_djs_vip_jp);
                this.tvS.setTextColor(f.w_.a.m.c.p(2131099822));
                this.tvS.setBackgroundResource(R.drawable.shape_djs_vip_jp);
                this.tvMs.setTextColor(f.w_.a.m.c.p(2131099822));
                this.tvMs.setBackgroundResource(R.drawable.shape_djs_vip_jp);
            } else if (i2 == 1) {
                l();
                f.g_.a.b.w(this).t(this.n.getSvipQuanyi()).q0(Y).A0(this.ivSvipQy);
                this.tvQyTitle.setText("SVIP会员专属权益");
                this.ivDjsYhj.setImageResource(R.drawable.icon_djs_vip);
                this.tvHour.setTextColor(f.w_.a.m.c.p(2131099969));
                this.tvHour.setBackgroundResource(R.drawable.shape_djs_vip);
                this.tvMinute.setTextColor(f.w_.a.m.c.p(2131099969));
                this.tvMinute.setBackgroundResource(R.drawable.shape_djs_vip);
                this.tvS.setTextColor(f.w_.a.m.c.p(2131099969));
                this.tvS.setBackgroundResource(R.drawable.shape_djs_vip);
                this.tvMs.setTextColor(f.w_.a.m.c.p(2131099969));
                this.tvMs.setBackgroundResource(R.drawable.shape_djs_vip);
            } else if (i2 == 0) {
                this.tvQyTitle.setText("普通VIP会员专属权益");
            }
        }
        this.tvJpBcj.setVisibility(8);
        for (PtVipBean ptVipBean : this.o) {
            if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_title")) {
                this.tvUpdateFl.setText(ptVipBean.getValue123());
            }
            if (vipProductBean2.getId() == 2000) {
                this.tvJpBcj.setVisibility(0);
                if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_jinpai_content")) {
                    l();
                    f.g_.a.b.w(this).t(ptVipBean.getValue123()).A0(this.ivTip);
                }
                if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_titlejp")) {
                    this.tvUpdateFl.setText(ptVipBean.getValue123());
                }
            } else if (vipProductBean2.getId() == 2002) {
                if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_zhishengjinpai_content")) {
                    l();
                    f.g_.a.b.w(this).t(ptVipBean.getValue123()).A0(this.ivTip);
                }
                if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_titlejp")) {
                    this.tvUpdateFl.setText(ptVipBean.getValue123());
                }
            } else if (TextUtils.equals(ptVipBean.getKey123(), "vip_2activit_content")) {
                l();
                f.g_.a.b.w(this).t(ptVipBean.getValue123()).A0(this.ivTip);
            }
        }
        this.llDjs.setVisibility(0);
        if (this.r && this.s == 0) {
            this.tvBuy2.setText("您已经是普通VIP");
            if (this.q) {
                this.tvBuy2.setText("您已经是终身会员");
            }
            if (f.w_.a.b.b.t()) {
                this.tvBuy2.setText("您已经是金牌会员");
            }
            this.llDjsTitle.setVisibility(8);
            this.llDjs.setVisibility(8);
            return;
        }
        if (this.q && this.s == 1) {
            this.tvBuy2.setText("您已经是终身会员");
            if (f.w_.a.b.b.t()) {
                this.tvBuy2.setText("您已经是金牌会员");
            }
            this.llDjsTitle.setVisibility(8);
            this.llDjs.setVisibility(8);
            return;
        }
        if (f.w_.a.b.b.j().getVipType2() == 4) {
            this.tvBuy2.setText("您已经是金牌会员");
            this.llActivation.setVisibility(8);
            this.llDjsTitle.setVisibility(8);
            this.llDjs.setVisibility(8);
            return;
        }
        if (vipProductBean2.getReduction() == 0) {
            String k2 = f.w_.a.m.c.k(vipProductBean2.getPrice());
            this.tvBuy2.setText("立即支付￥" + k2 + "元");
            return;
        }
        this.tvBuy2.setText("立即支付￥" + f.w_.a.m.c.k(vipProductBean2.getPrice() - vipProductBean2.getReduction()) + "元（已减免" + vipProductBean2.getReduction() + "元）");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(int i2) {
        ForegroundColorSpan foregroundColorSpan;
        String str = "*本产品为虚拟产品，购买后不支持退款开通即表示认可《会员付费协议》";
        String str2 = "会员付费协议";
        String str3 = "http://api.ycxj.top/yc/xieyi/fufeixieyi_yichuang.html";
        if (i2 == 0) {
            foregroundColorSpan = new ForegroundColorSpan(f.w_.a.m.c.p(2131099816));
        } else if (i2 == 1) {
            foregroundColorSpan = new ForegroundColorSpan(f.w_.a.m.c.p(2131099824));
        } else if (i2 == 2) {
            foregroundColorSpan = new ForegroundColorSpan(f.w_.a.m.c.p(2131099824));
            str = "*本产品为虚拟产品，购买后不支持退款开通即表示认可《金牌会员协议》";
            str2 = "金牌会员协议";
            str3 = "http://api.ycxj.top/yc/xieyi/yichuang_Jinpai.html";
        } else {
            foregroundColorSpan = null;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(foregroundColorSpan, str.indexOf("《"), str.indexOf("》") + 1, 17);
        l();
        spannableString.setSpan(new f.w_.a.k.a(this, str2, str3), str.indexOf("《"), str.indexOf("》") + 1, 17);
        this.tvXy.setHighlightColor(getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
    }

    public void S0(UserBean userBean) {
        if (this.ivUserHead == null) {
            return;
        }
        this.q = false;
        this.r = false;
        if (userBean == null || TextUtils.isEmpty(userBean.getPhone())) {
            return;
        }
        l();
        f.g_.a.e i2 = f.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i2.G0(userBean.getHeadImage());
        i2.A0(this.ivUserHead);
        this.tvUserPhone.setText(f.w_.a.b.b.f());
        this.ivVipType.setImageResource(R.drawable.icon_vip_no);
        this.tvUserVipType.setText("");
        if (userBean.getVipStatus() != 1) {
            TextUtils.isEmpty(userBean.getVipTimeout());
            if (userBean.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (userBean.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (userBean.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (userBean.getVipType2() == 6) {
                this.r = true;
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
                return;
            }
            return;
        }
        if (userBean.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
            this.q = true;
            this.r = true;
            return;
        }
        this.r = true;
        if (userBean.getVipId() == 138 || userBean.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
            this.q = true;
        } else {
            if (TextUtils.isEmpty(userBean.getVipTimeout())) {
                this.tvUserVipType.setVisibility(8);
                return;
            }
            this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
            if (userBean.getVipId() == 1000) {
                this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
            }
            if (userBean.getVipId() == 139 || userBean.getVipId() == 142) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
            }
        }
    }

    public final void T0() {
        this.rlPtVip.setVisibility(8);
        this.mGridView.setVisibility(8);
        this.flJpVip.setVisibility(0);
        this.tvPtVipTab.setText("普通VIP会员");
        this.tvPtVipTab.setBackgroundResource(0);
        this.tvVipTab.setText("超级SVIP会员");
        this.tvVipTab.setBackgroundResource(0);
        this.tvJpVipTab.setText("");
        this.tvJpVipTab.setBackgroundResource(R.drawable.icon_sle_jp_vip_tab);
        this.tvBuy2.setBackgroundResource(R.drawable.shape_buy_jp_vip_bg);
        this.tvBuy2.setTextColor(f.w_.a.m.c.p(2131099822));
        R0(2);
        Q0(this.u);
        this.ivTip.setVisibility(0);
        ((VipQyBean) this.w.getData().get(8)).setVipQyName("多图层无限制");
        this.w.b(false);
        this.w.c(false);
        this.myScrollView.scrollTo(0, 0);
    }

    public final void U0() {
        this.rlPtVip.setVisibility(0);
        this.mGridView.setVisibility(8);
        this.flJpVip.setVisibility(8);
        this.tvPtVipTab.setText("");
        this.tvPtVipTab.setBackgroundResource(R.drawable.icon_sle_pt_vip_tab);
        this.tvVipTab.setText("超级SVIP会员");
        this.tvVipTab.setBackgroundResource(0);
        this.tvJpVipTab.setText("金牌会员");
        this.tvJpVipTab.setBackgroundResource(0);
        this.tvBuy2.setBackgroundResource(R.drawable.shape_buy_vip_pt);
        this.tvBuy2.setTextColor(f.w_.a.m.c.p(2131099816));
        R0(0);
        Q0(this.t);
        this.llDjs.setVisibility(8);
        this.ivTip.setVisibility(8);
        ((VipQyBean) this.w.getData().get(8)).setVipQyName("三图层无限制");
        this.w.b(true);
        this.w.c(false);
        this.myScrollView.scrollTo(0, 0);
    }

    public final void V0() {
        this.rlPtVip.setVisibility(8);
        this.mGridView.setVisibility(0);
        this.flJpVip.setVisibility(8);
        this.tvPtVipTab.setText("普通VIP会员");
        this.tvPtVipTab.setBackgroundResource(0);
        this.tvVipTab.setText("");
        this.tvVipTab.setBackgroundResource(R.drawable.icon_sle_vip_tab);
        this.tvJpVipTab.setText("金牌会员");
        this.tvJpVipTab.setBackgroundResource(0);
        this.tvBuy2.setBackgroundResource(R.drawable.shape_buy_vip_bg);
        this.tvBuy2.setTextColor(f.w_.a.m.c.p(2131099969));
        R0(1);
        Q0(this.v);
        this.ivTip.setVisibility(0);
        ((VipQyBean) this.w.getData().get(8)).setVipQyName("多图层无限制");
        this.w.b(false);
        this.w.c(true);
        this.myScrollView.scrollTo(0, 0);
    }

    public final void X0() {
        Timer timer = new Timer();
        this.A = timer;
        timer.schedule(new n(), 3000L);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_vip;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        f.w_.a.m.a.b("aaax", "requestCode:" + i2);
        f.w_.a.m.a.b("aaax", "resultCode:" + i3);
        PlayPop playPop = this.x;
        if (playPop != null) {
            playPop.C0(i2, i3, intent);
        }
        if (i2 == f.v_.a.e.a.q && i3 == f.v_.a.e.a.k) {
            String stringExtra = intent.getStringExtra(f.v_.a.e.a.l);
            if (f.v_.a.e.a.g.equals(stringExtra)) {
                f.w_.a.m.b.f("支付成功");
                C("正在刷新会员信息，请稍后...");
                P();
            } else if (f.v_.a.e.a.h.equals(stringExtra)) {
                f.w_.a.m.b.f("支付失败");
            } else {
                f.v_.a.a.f().d(stringExtra, new f());
            }
        }
    }

    public void onBackPressed() {
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({2131362368, R.id.tv_buy2, R.id.ll_activation, R.id.tv_qx_db2, R.id.iv_svip_qy, R.id.tv_pt_vip_tab, R.id.tv_vip_tab, R.id.tv_jp_vip_tab})
    public void onClick(View view) {
        if (!f.w_.a.b.b.n()) {
            l();
            LoginActivity.i0(this, 3);
            return;
        }
        switch (view.getId()) {
            case 2131362368:
                finish();
                return;
            case R.id.iv_svip_qy /* 2131362762 */:
            case R.id.tv_qx_db2 /* 2131365232 */:
                PtVipBean ptVipBean = new PtVipBean();
                ptVipBean.setKey123("quanyiduibi_yc");
                f.w_.a.f.f_.a(((f.r_.a.h.d.a) f.r_.a.h.a.a().b(f.r_.a.h.d.a_.class)).h1(ptVipBean), new d());
                return;
            case R.id.ll_activation /* 2131362934 */:
                l();
                ActivationActivity.b0(this, 1);
                return;
            case R.id.tv_buy2 /* 2131364559 */:
                if (this.r && this.s == 0) {
                    if (f.w_.a.b.b.t()) {
                        f.w_.a.m.b.f("您当前已经是金牌会员了，不需要再购买普通VIP");
                        return;
                    } else if (this.q) {
                        f.w_.a.m.b.f("您当前已经是终身会员了，不需要再购买普通VIP");
                        return;
                    } else {
                        f.w_.a.m.b.f("您当前已经是普通VIP了，请勿重复购买");
                        return;
                    }
                }
                if (this.q && this.s == 1) {
                    if (f.w_.a.b.b.t()) {
                        f.w_.a.m.b.f("您当前已经是金牌会员了，不需要再购买超级SVIP");
                        return;
                    } else {
                        f.w_.a.m.b.f("您当前已经是终身会员了，请勿重复购买");
                        return;
                    }
                }
                if (f.w_.a.b.b.j().getVipType2() == 4) {
                    f.w_.a.m.b.f("您当前已经是金牌会员了，请勿重复购买");
                    return;
                }
                if (this.i == null) {
                    L0();
                    f.w_.a.m.b.f("获取VIP信息失败，正在重新获取");
                    return;
                }
                f.w_.a.m.a.c("selItemsBean.getId(): " + this.i.getId());
                P0(this.i.getId());
                return;
            case R.id.tv_jp_vip_tab /* 2131364930 */:
                T0();
                return;
            case R.id.tv_pt_vip_tab /* 2131365221 */:
                U0();
                return;
            case R.id.tv_vip_tab /* 2131365617 */:
                V0();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        CountDownTimer countDownTimer = this.m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.m = null;
        }
        F0();
        super.onDestroy();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void onHuifuMiniappPaySuccess(u uVar) {
        PlayPop playPop = this.x;
        if (playPop == null || uVar == null) {
            return;
        }
        playPop.D0(uVar.a());
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        S0(f.w_.a.b.b.j());
        PlayPop playPop = this.x;
        if (playPop != null) {
            playPop.y0();
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        N0();
        A();
        ((RelativeLayout.LayoutParams) this.ivBack.getLayoutParams()).topMargin = f.w_.a.m.c.z();
        this.rlTopView.getLayoutParams().height = f.w_.a.m.c.y();
        this.llTopZdView.setMinimumHeight((f.w_.a.m.c.y() / 4) * 3);
        this.llDjsTitle.setVisibility(8);
        this.llDjs.setVisibility(8);
        V0();
        G0();
        RecyclerView recyclerView = this.mGridView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        VipAdapter vipAdapter = new VipAdapter(this.k);
        this.p = vipAdapter;
        vipAdapter.setOnItemClickListener(new l());
        this.mGridView.setAdapter(this.p);
        H0();
        I0();
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }
}
