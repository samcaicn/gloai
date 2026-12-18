package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScMeAdapter;
import com.luxin.yichuang.bean.BannerBean;
import com.luxin.yichuang.bean.TgCountBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScTgActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.luxin.yichuang.ui.act.ScTgMeTgActivity;
import com.luxin.yichuang.ui.act.VipActivity;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.d.g0;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTgFragment extends BaseFragment {
    public TgScMeAdapter i;
    public int l;

    @BindView(R.id.ll_no_tg)
    public LinearLayout llNoTg;

    @BindView(R.id.ll_publish_cj)
    public LinearLayout llPublishCj;

    @BindView(R.id.ll_publish_cjz)
    public LinearLayout llPublishCjz;

    @BindView(R.id.ll_publish_gj)
    public LinearLayout llPublishGj;

    @BindView(R.id.rv_tg_info)
    public RecyclerView rvTgInfo;

    @BindView(R.id.top_banner)
    public MyImgVideoBannerView topBanner;

    @BindView(R.id.tv_cur_residue_cunt)
    public TextView tvCurResidueCunt;

    @BindView(R.id.tv_jp_tg_cunt)
    public TextView tvJpTgCunt;

    @BindView(R.id.tv_more_look)
    public TextView tvMoreLook;
    public final List<glide.r_.a.q.u.a> g = new ArrayList();
    public final List<BannerBean> h = new ArrayList();
    public boolean j = false;
    public boolean k = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements MyImgVideoBannerView.d {
        public a() {
        }

        @Override // com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView.d
        public void a(int i) {
            BannerBean bannerBean;
            if (glide.w_.a.b.b.m()) {
                return;
            }
            glide.w_.a.m.a.c("position" + i);
            if (MaterialTgFragment.this.h.size() > 0 && (bannerBean = (BannerBean) MaterialTgFragment.this.h.get(i)) != null) {
                int to_type = bannerBean.getTo_type();
                if (to_type == 2) {
                    if (glide.w_.a.b.b.n()) {
                        VipActivity.W0(MaterialTgFragment.this.e());
                        return;
                    } else {
                        LoginActivity.i0(MaterialTgFragment.this.e(), 3);
                        return;
                    }
                }
                if (to_type == 4) {
                    if (glide.w_.a.b.b.n()) {
                        WebViewActivity.d0(MaterialTgFragment.this.e(), "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                        return;
                    } else {
                        LoginActivity.i0(MaterialTgFragment.this.e(), 3);
                        return;
                    }
                }
                if (to_type == 7) {
                    if (TextUtils.isEmpty(bannerBean.getTo_where())) {
                        return;
                    }
                    MaterialTgFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(bannerBean.getTo_where())));
                } else if (to_type == 8 && !TextUtils.isEmpty(bannerBean.getTo_where())) {
                    WebViewActivity.e0(MaterialTgFragment.this.e(), "返回", bannerBean.getTo_where(), false, true);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            TgScMainBean tgScMainBean = (TgScMainBean) MaterialTgFragment.this.i.getItem(i);
            ScTgBuyActivity.B0(MaterialTgFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<BannerBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("getBannerData:" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<BannerBean>> baseObjectResponse) {
            MaterialTgFragment.this.k = true;
            if (MaterialTgFragment.this.topBanner == null || baseObjectResponse.getData() == null) {
                return;
            }
            MaterialTgFragment.this.h.clear();
            MaterialTgFragment.this.h.addAll(baseObjectResponse.getData());
            if (MaterialTgFragment.this.h.size() > 0) {
                MaterialTgFragment.this.g.clear();
                for (BannerBean bannerBean : MaterialTgFragment.this.h) {
                    MaterialTgFragment.this.g.add(new glide.r_.a.q.u.a(bannerBean.getUrl(), "", bannerBean.getType(), bannerBean.getTime(), System.currentTimeMillis(), -1L));
                }
                MaterialTgFragment materialTgFragment = MaterialTgFragment.this;
                materialTgFragment.topBanner.setData(materialTgFragment.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MaterialTgFragment.this.k = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialTgFragment materialTgFragment = MaterialTgFragment.this;
            if (materialTgFragment.llNoTg == null) {
                return;
            }
            materialTgFragment.rvTgInfo.setVisibility(8);
            MaterialTgFragment.this.llNoTg.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialTgFragment.this.j = true;
            if (MaterialTgFragment.this.llNoTg == null) {
                return;
            }
            if (baseObjectResponse.getData().size() > 0) {
                MaterialTgFragment.this.rvTgInfo.setVisibility(0);
                MaterialTgFragment.this.llNoTg.setVisibility(8);
            } else {
                MaterialTgFragment.this.rvTgInfo.setVisibility(8);
                MaterialTgFragment.this.llNoTg.setVisibility(0);
            }
            MaterialTgFragment.this.i.setList(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MaterialTgFragment.this.j = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<TgCountBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgCountBean> baseObjectResponse) {
            TgCountBean data = baseObjectResponse.getData();
            MaterialTgFragment.this.tvJpTgCunt.setText("仅金牌用户上传，每月可上传素材" + data.getSum() + "次，当前");
            MaterialTgFragment.this.l = data.getSum() - data.getCount();
            if (MaterialTgFragment.this.l < 0) {
                MaterialTgFragment.this.l = 0;
            }
            MaterialTgFragment.this.tvCurResidueCunt.setText("剩余" + MaterialTgFragment.this.l + "次");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MaterialTgFragment D() {
        return new MaterialTgFragment();
    }

    public final void B() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B1().f(b()), new d());
    }

    public final void C() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).i1().f(b()), new c());
    }

    public void E() {
        B();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_tg;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.llNoTg.setVisibility(8);
        this.g.add(new glide.r_.a.q.u.a(Integer.valueOf(R.drawable.img_tg_page_top), "", 1, 3000L));
        this.topBanner.setShowPlaceholder(true);
        this.topBanner.getLayoutParams().height = (int) (glide.w_.a.m.c.y() * 0.576f);
        this.topBanner.setBannerItemClickListener(new a());
        this.topBanner.setData(this.g);
        this.rvTgInfo.setLayoutManager(new LinearLayoutManager(e(), 0, false));
        TgScMeAdapter tgScMeAdapter = new TgScMeAdapter(new ArrayList());
        this.i = tgScMeAdapter;
        tgScMeAdapter.setOnItemClickListener(new b());
        this.rvTgInfo.setAdapter(this.i);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @OnClick({R.id.ll_publish_gj, R.id.ll_publish_cj, R.id.ll_publish_cjz, R.id.tv_more_look})
    public void onClick(View view) {
        if (!glide.w_.a.b.b.n()) {
            LoginActivity.i0(e(), 3);
            return;
        }
        if (!glide.w_.a.b.b.t()) {
            glide.r_.a.g.e.f(glide.r_.a.g.e.Q);
            return;
        }
        if (view.getId() == 2131365048) {
            ScTgMeTgActivity.F(e());
            return;
        }
        if (this.l <= 0) {
            glide.w_.a.m.b.f("本月上传素材的次数已用完\n每月1日刷新上传次数");
            return;
        }
        switch (view.getId()) {
            case R.id.ll_publish_cj /* 2131363345 */:
                ScTgActivity.j0(e(), 0, 2);
                return;
            case R.id.ll_publish_cjz /* 2131363346 */:
                ScTgActivity.j0(e(), 0, 1);
                return;
            case R.id.ll_publish_gj /* 2131363347 */:
                ScTgActivity.j0(e(), 0, 3);
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (!this.j) {
            B();
        }
        if (!this.k) {
            C();
        }
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).O0().f(b()), new e());
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshTgEvent(g0 g0Var) {
        if (g0Var.f()) {
            B();
        }
    }
}
