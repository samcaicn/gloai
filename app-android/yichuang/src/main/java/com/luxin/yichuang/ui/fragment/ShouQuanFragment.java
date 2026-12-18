package com.luxin.yichuang.ui.fragment;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ShouQuanUserAdapter;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.TdScAuthUserBean;
import com.luxin.yichuang.net.requestBean.TdScAuthRequestBean;
import com.luxin.yichuang.pop.ShouQuanTdScPop;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.ui.act.MyFragmentActivity;
import com.six.common.base.BaseActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShouQuanFragment extends BaseFragment {
    public ShouQuanUserAdapter g;
    public boolean h = false;

    @BindView(R.id.ll_bottom)
    public LinearLayout llBottom;

    @BindView(R.id.rv_shou_quan_user)
    public RecyclerView rvShouQuanUser;

    @BindView(R.id.sv_no_data)
    public NestedScrollView svNoData;

    @BindView(R.id.tv_look_help)
    public TextView tvLookHelp;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.ShouQuanFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0117a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ TdScAuthUserBean d;
            public final /* synthetic */ TdScAuthRequestBean e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f158f;

            public C0117a(TdScAuthUserBean tdScAuthUserBean, TdScAuthRequestBean tdScAuthRequestBean, int i) {
                this.d = tdScAuthUserBean;
                this.e = tdScAuthRequestBean;
                this.f158f = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                if (ShouQuanFragment.this.rvShouQuanUser == null) {
                    return;
                }
                this.d.setDownloadStatus(this.e.getDownloadStatus());
                ShouQuanFragment.this.g.notifyItemChanged(this.f158f);
                glide.w_.a.m.b.f("修改成功");
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362738) {
                return;
            }
            TdScAuthUserBean tdScAuthUserBean = (TdScAuthUserBean) ShouQuanFragment.this.g.getItem(i);
            int downloadStatus = tdScAuthUserBean.getDownloadStatus();
            TdScAuthRequestBean tdScAuthRequestBean = new TdScAuthRequestBean();
            tdScAuthRequestBean.setAuthId(tdScAuthUserBean.getAuthId());
            if (downloadStatus == 1) {
                tdScAuthRequestBean.setDownloadStatus(0);
            } else if (downloadStatus == 0) {
                tdScAuthRequestBean.setDownloadStatus(1);
            }
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f1(tdScAuthRequestBean).f(ShouQuanFragment.this.b()), new C0117a(tdScAuthUserBean, tdScAuthRequestBean, i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<TdScAuthUserBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ShouQuanFragment.this.svNoData.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdScAuthUserBean>> baseObjectResponse) {
            if (baseObjectResponse.getData().size() <= 0) {
                ShouQuanFragment.this.svNoData.setVisibility(0);
                return;
            }
            ShouQuanFragment.this.g.setList(baseObjectResponse.getData());
            ShouQuanFragment.this.rvShouQuanUser.setVisibility(0);
            ShouQuanFragment.this.tvLookHelp.setVisibility(0);
            ShouQuanFragment.this.y("已授权非本人学员 用我的团队素材");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ShouQuanTdScPop.c {
        public c() {
        }

        @Override // com.luxin.yichuang.pop.ShouQuanTdScPop.c
        public void a() {
            glide.w_.a.m.b.f("授权成功");
            ShouQuanFragment.this.t();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public final /* synthetic */ String d;

        public d(String str) {
            this.d = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            if (TextUtils.equals(this.d, "shouquanxueyuan")) {
                HelpPlayActivity.a0(ShouQuanFragment.this.e(), value123, "如何授权 非本人学员 教程");
            } else if (TextUtils.equals(this.d, "yishouquanrenxiazai")) {
                HelpPlayActivity.a0(ShouQuanFragment.this.e(), value123, "已授权的人 如何下载 教程");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static ShouQuanFragment w() {
        return new ShouQuanFragment();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_shou_quan;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        t();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvShouQuanUser.setLayoutManager(new LinearLayoutManager(e()));
        ShouQuanUserAdapter shouQuanUserAdapter = new ShouQuanUserAdapter(new ArrayList());
        this.g = shouQuanUserAdapter;
        shouQuanUserAdapter.addChildClickViewIds(new int[]{R.id.iv_shou_quan_type});
        this.g.setOnItemChildClickListener(new a());
        this.rvShouQuanUser.setAdapter(this.g);
    }

    @OnClick({R.id.ll_auth_help, R.id.ll_auth_down_help, R.id.tv_add_shou_quan_user, R.id.tv_look_help})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_auth_down_help /* 2131362966 */:
                x("yishouquanrenxiazai");
                return;
            case R.id.ll_auth_help /* 2131362967 */:
                x("shouquanxueyuan");
                return;
            case R.id.tv_add_shou_quan_user /* 2131364293 */:
                ShouQuanTdScPop shouQuanTdScPop = new ShouQuanTdScPop(e());
                shouQuanTdScPop.n0(new c());
                shouQuanTdScPop.a0();
                return;
            case R.id.tv_look_help /* 2131365012 */:
                this.h = true;
                this.rvShouQuanUser.setVisibility(8);
                this.svNoData.setVisibility(0);
                this.llBottom.setVisibility(8);
                y("授权团队素材下载权限 功能说明");
                return;
            default:
                return;
        }
    }

    public final void t() {
        this.rvShouQuanUser.setVisibility(8);
        this.svNoData.setVisibility(8);
        this.tvLookHelp.setVisibility(8);
        y("授权团队素材下载权限");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P0().f(b()), new b());
    }

    public void u() {
        this.h = false;
        this.rvShouQuanUser.setVisibility(0);
        this.svNoData.setVisibility(8);
        this.llBottom.setVisibility(0);
        y("已授权非本人学员 用我的团队素材");
    }

    public boolean v() {
        return this.h;
    }

    public final void x(String str) {
        if (((BaseActivity) glide.w_.a.b.c.i().j()) == null) {
            return;
        }
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123(str);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new d(str));
    }

    public final void y(String str) {
        MyFragmentActivity myFragmentActivity = (MyFragmentActivity) e();
        if (myFragmentActivity != null) {
            myFragmentActivity.G(str);
        }
    }
}
