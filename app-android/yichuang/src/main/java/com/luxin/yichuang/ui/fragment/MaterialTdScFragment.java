package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.TdzAdapter;
import com.luxin.yichuang.bean.DaiLiShanInfo;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.luxin.yichuang.bean.UpTdscBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.YpNoEquityTipPop;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.ui.act.CloudDiskActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MaterialThemeActivity;
import com.luxin.yichuang.ui.act.TdzTdScActivity;
import com.luxin.yichuang.ui.act.YpOpenActivity;
import com.luxin.yichuang.view.MyLL2;
import com.six.common.base.BaseFragment;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTdScFragment extends BaseFragment {

    @BindView(R.id.edit_search_tdz)
    public EditText editSearchTdz;

    @BindView(R.id.fl_add_fragment_me)
    public FrameLayout flAddFragmentMe;

    @BindView(R.id.fl_add_fragment_up)
    public FrameLayout flAddFragmentUp;

    @BindView(R.id.fl_info)
    public FrameLayout flInfo;
    public TdzAdapter g;
    public TdScPackBean h;
    public LiveThemeAdapter i;

    @BindView(R.id.iv_tdz_tx)
    public ImageView ivTdzTx;
    public boolean k;
    public int l;

    @BindView(R.id.ll_sel_sc_type)
    public LinearLayout llSelScType;

    @BindView(R.id.ll_tip)
    public LinearLayout llTip;
    public DaiLiShanInfo m;

    @BindView(R.id.myLL2)
    public MyLL2 myLL2;
    public boolean n;
    public TdScMeFragment o;
    public TdScOpenFragment p;
    public ThemeYpFragment q;
    public boolean r;

    @BindView(R.id.rv_dls_zt)
    public RecyclerView rvDlsZt;

    @BindView(R.id.rv_tdz)
    public RecyclerView rvTdz;
    public int s;
    public boolean t;

    @BindView(R.id.tab_layout_dls)
    public TabLayout tabLayoutDls;

    @BindView(R.id.tv_manage_td)
    public TextView tvManageTd;

    @BindView(R.id.tv_sel_td_sc)
    public TextView tvSelTdSc;

    @BindView(R.id.tv_sel_yun_yin_sc)
    public TextView tvSelYunYinSc;

    @BindView(R.id.tv_show_name)
    public TextView tvShowName;

    @BindView(R.id.tv_show_name_info)
    public TextView tvShowNameInfo;

    @BindView(2131365523)
    public TextView tvTip;
    public UpTdscBean u;
    public final List<LiveThemeBean> j = new ArrayList();
    public final List<LiveThemeBean> v = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements MyLL2.a {
        public a() {
        }

        @Override // com.luxin.yichuang.view.MyLL2.a
        public void a() {
            int selectedTabPosition;
            glide.w_.a.m.a.b("aaat", "向左滑");
            if (MaterialTdScFragment.this.tabLayoutDls.getTabAt(0) != null && (selectedTabPosition = MaterialTdScFragment.this.tabLayoutDls.getSelectedTabPosition()) < 4) {
                int i = selectedTabPosition + 1;
                if (MaterialTdScFragment.this.tabLayoutDls.getTabAt(i) != null) {
                    MaterialTdScFragment.this.tabLayoutDls.getTabAt(i).select();
                }
            }
        }

        @Override // com.luxin.yichuang.view.MyLL2.a
        public void b() {
            int selectedTabPosition;
            if (MaterialTdScFragment.this.tabLayoutDls.getTabAt(0) != null && (selectedTabPosition = MaterialTdScFragment.this.tabLayoutDls.getSelectedTabPosition()) > 0) {
                int i = selectedTabPosition - 1;
                if (MaterialTdScFragment.this.tabLayoutDls.getTabAt(i) != null) {
                    MaterialTdScFragment.this.tabLayoutDls.getTabAt(i).select();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TabLayout.OnTabSelectedListener {
        public b() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (MaterialTdScFragment.this.tabLayoutDls.isEnabled()) {
                View customView = tab.getCustomView();
                MaterialTdScFragment.this.l = tab.getPosition();
                MaterialTdScFragment.this.k0();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(MaterialTdScFragment.this.e(), R.style.TabSel2);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(MaterialTdScFragment.this.e(), R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            MaterialTdScFragment.this.f();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            LiveThemeBean data = baseObjectResponse.getData();
            if (!MaterialTdScFragment.this.v.contains(data)) {
                MaterialTdScFragment.this.v.add(data);
            }
            MaterialTdScFragment.this.c0(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.fragment.MaterialTdScFragment$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0102a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0102a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    d dVar = d.this;
                    MaterialTdScFragment.this.p0(this.a, this.b, dVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0102a(str, str2)).start();
            }
        }

        public d(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(MaterialTdScFragment.this.e());
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public e(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            MaterialTdScFragment.this.n("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public a(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                MaterialTdScFragment.this.i.notifyDataSetChanged();
                s.i().H(this.a);
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                MaterialThemeActivity.U0(MaterialTdScFragment.this.e(), glide.this.a);
            }
        }

        public f(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
            z.i(f2, new a(f2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ LiveThemeBean b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialTdScFragment.this.i.notifyDataSetChanged();
                q.a.a.c.c().l(new s0());
                MaterialThemeActivity.U0(MaterialTdScFragment.this.e(), g.this.b);
            }
        }

        public g(TemplateEntity templateEntity, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            s.i().H(this.a);
            glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            MaterialTdScFragment.this.c().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.d {
        public h() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(MaterialTdScFragment.this.e(), 3);
                return;
            }
            int userId = ((TdzInfoBean) MaterialTdScFragment.this.g.getItem(i)).getUserId();
            if (TextUtils.equals(glide.w_.a.b.b.i(), String.valueOf(userId))) {
                CloudDiskActivity.e0(MaterialTdScFragment.this.e());
            } else {
                TdzTdScActivity.z0(MaterialTdScFragment.this.e(), userId);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements TextWatcher {
        public i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                glide.w_.a.m.a.b("aaat", "s.length() == 0");
                MaterialTdScFragment.this.f0("", true);
                if (MaterialTdScFragment.this.i != null) {
                    MaterialTdScFragment.this.k0();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements TextView.OnEditorActionListener {
        public j() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            String obj = MaterialTdScFragment.this.editSearchTdz.getText().toString();
            if (MaterialTdScFragment.this.k) {
                if (!TextUtils.isEmpty(obj)) {
                    MaterialTdScFragment.this.k0();
                } else {
                    glide.w_.a.m.b.f("请输入主题名称");
                }
            } else if (!TextUtils.isEmpty(obj)) {
                MaterialTdScFragment.this.f0(obj, true);
            } else {
                glide.w_.a.m.b.f("请输入老师名称或者邀请码");
            }
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<UpTdscBean>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialTdScFragment.this.t = true;
            MaterialTdScFragment.this.i0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UpTdscBean> baseObjectResponse) {
            MaterialTdScFragment.this.t = true;
            MaterialTdScFragment materialTdScFragment = MaterialTdScFragment.this;
            if (materialTdScFragment.tvSelTdSc == null) {
                return;
            }
            materialTdScFragment.u = baseObjectResponse.getData();
            if (MaterialTdScFragment.this.u.getTeamBianpaiAuth() != null) {
                MaterialTdScFragment.this.r = true;
            }
            MaterialTdScFragment.this.i0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MaterialTdScFragment.this.t = true;
            MaterialTdScFragment.this.i0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<DaiLiShanInfo>> {
        public l() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialTdScFragment.this.l0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<DaiLiShanInfo> baseObjectResponse) {
            MaterialTdScFragment.this.m = baseObjectResponse.getData();
            MaterialTdScFragment.this.g0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MaterialTdScFragment.this.l0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.i_.a.a.a.g.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.g.d
            public void c() {
                LiveThemeBean liveThemeBean = (LiveThemeBean) MaterialTdScFragment.this.i.getData().get(this.a);
                boolean z = true;
                if (liveThemeBean.getAuth() == 1 && liveThemeBean.getId() > 100000 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.O);
                    return;
                }
                YpNoEquityTipPop ypNoEquityTipPop = new YpNoEquityTipPop(MaterialTdScFragment.this.e());
                int auth = liveThemeBean.getAuth();
                if (auth == 5) {
                    z = glide.w_.a.b.b.t();
                    ypNoEquityTipPop.f0("金牌会员专属素材下载");
                    ypNoEquityTipPop.e0("此场景组是老师的专属素材，仅开放给金牌会员下载");
                } else if (auth == 3) {
                    if (!glide.w_.a.b.b.t() && !glide.w_.a.b.b.B() && !glide.w_.a.b.b.u()) {
                        z = false;
                    }
                    ypNoEquityTipPop.f0("高级会员专属素材下载");
                    ypNoEquityTipPop.e0("此场景组是老师的专属素材，仅开放给SVIP终身、SVIP年卡、金牌会员下载");
                } else if (auth == 2) {
                    if (!glide.w_.a.b.b.t() && !glide.w_.a.b.b.s() && !glide.w_.a.b.b.o()) {
                        z = false;
                    }
                    ypNoEquityTipPop.f0("普遍VIP专属素材下载");
                    ypNoEquityTipPop.e0("此场景组是老师的专属素材，仅开放给普通VIP、SVIP终身、SVIP年卡、金牌会员下载");
                }
                if (z) {
                    MaterialTdScFragment.this.n0(liveThemeBean);
                } else {
                    ypNoEquityTipPop.a0();
                }
            }
        }

        public m() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(MaterialTdScFragment.this.e(), 3);
            } else {
                new glide.w_.a.g.c(MaterialTdScFragment.this.e()).b(new a(i), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends BaseObserver<BaseObjectResponse<TdScPackBean>> {
        public n() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialTdScFragment.this.tvShowNameInfo.setVisibility(0);
            if (glide.w_.a.b.b.n()) {
                MaterialTdScFragment.this.tvShowNameInfo.setText("未开通团队素材");
                if (MaterialTdScFragment.this.p == null) {
                    FragmentTransaction beginTransaction = MaterialTdScFragment.this.getChildFragmentManager().beginTransaction();
                    MaterialTdScFragment.this.p = TdScOpenFragment.G();
                    beginTransaction.add(R.id.fl_add_fragment_me, MaterialTdScFragment.this.p).commit();
                }
                MaterialTdScFragment.this.s = 3;
                MaterialTdScFragment.this.o0(true);
                return;
            }
            MaterialTdScFragment.this.tvShowName.setText("未登录");
            MaterialTdScFragment.this.tvShowNameInfo.setText("登录查看更多信息");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScPackBean> baseObjectResponse) {
            MaterialTdScFragment.this.h = baseObjectResponse.getData();
            MaterialTdScFragment.this.tvShowNameInfo.setVisibility(4);
            MaterialTdScFragment.this.tvManageTd.setVisibility(0);
            if (MaterialTdScFragment.this.o == null) {
                FragmentTransaction beginTransaction = MaterialTdScFragment.this.getChildFragmentManager().beginTransaction();
                MaterialTdScFragment.this.o = TdScMeFragment.T();
                beginTransaction.add(R.id.fl_add_fragment_me, MaterialTdScFragment.this.o).commit();
            }
            MaterialTdScFragment.this.s = 3;
            MaterialTdScFragment.this.o0(true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            MaterialTdScFragment.this.tvShowNameInfo.setVisibility(0);
            MaterialTdScFragment.this.tvShowNameInfo.setText("未开通团队素材");
            if (MaterialTdScFragment.this.p == null) {
                FragmentTransaction beginTransaction = MaterialTdScFragment.this.getChildFragmentManager().beginTransaction();
                MaterialTdScFragment.this.p = TdScOpenFragment.G();
                beginTransaction.add(R.id.fl_add_fragment_me, MaterialTdScFragment.this.p).commit();
            }
            MaterialTdScFragment.this.s = 3;
            MaterialTdScFragment.this.o0(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<List<TdzInfoBean>>> {
        public o() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdzInfoBean>> baseObjectResponse) {
            MaterialTdScFragment materialTdScFragment = MaterialTdScFragment.this;
            if (materialTdScFragment.rvTdz == null) {
                return;
            }
            materialTdScFragment.g.setList(baseObjectResponse.getData());
            MaterialTdScFragment.this.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public p() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            MaterialTdScFragment.this.j.clear();
            MaterialTdScFragment.this.j.addAll(baseObjectResponse.getData());
            MaterialTdScFragment.this.k0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MaterialTdScFragment j0() {
        return new MaterialTdScFragment();
    }

    public final void a0() {
        if (this.g.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setIvNoDataImg(R.drawable.img_no_tdz_info);
            noDataView.setHint("请在上方输入老师邀请码/昵称搜索");
            noDataView.setMarginTop(320);
            this.g.setEmptyView(noDataView);
        }
    }

    public final void b0() {
        if (this.i.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setIvNoDataImg(R.drawable.img_no_tdz_info);
            noDataView.setHint("暂未发现数据");
            noDataView.setMarginTop(320);
            this.i.setEmptyView(noDataView);
        }
    }

    public final void c0(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            MaterialThemeActivity.U0(e(), liveThemeBean);
        } else {
            new glide.w_.a.g.c(e()).b(new d(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_td_sc;
    }

    public final void d0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).A(), new p());
    }

    public String e0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    public final void f0(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.rvTdz.setVisibility(8);
            if (glide.w_.a.b.b.n()) {
                if (this.m != null) {
                    m0();
                    return;
                } else {
                    o0(false);
                    return;
                }
            }
            return;
        }
        this.myLL2.setVisibility(8);
        this.llTip.setVisibility(8);
        this.flAddFragmentMe.setVisibility(8);
        this.flAddFragmentUp.setVisibility(8);
        this.rvTdz.setVisibility(0);
        n("正在搜索，请稍后...");
        l(200);
        j();
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFlot(1);
        if (z) {
            tdScRequest.setFlot(2);
        }
        tdScRequest.setStr(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).R0(tdScRequest), new o());
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.n = !TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId());
    }

    public final void g0() {
        this.s = 1;
        if (this.m == null) {
            return;
        }
        this.rvDlsZt.setLayoutManager(new GridLayoutManager(e(), 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_dls, new ArrayList());
        this.i = liveThemeAdapter;
        liveThemeAdapter.setOnItemClickListener(new m());
        this.rvDlsZt.setAdapter(this.i);
        b0();
        h0();
        m0();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.llSelScType.setVisibility(8);
        this.tvShowNameInfo.setVisibility(4);
        this.tvManageTd.setVisibility(4);
        this.llTip.setVisibility(8);
        this.rvTdz.setVisibility(8);
        this.flAddFragmentUp.setVisibility(8);
        this.flAddFragmentMe.setVisibility(8);
        this.rvTdz.setLayoutManager(new GridLayoutManager(e(), 2));
        TdzAdapter tdzAdapter = new TdzAdapter(new ArrayList());
        this.g = tdzAdapter;
        tdzAdapter.setOnItemClickListener(new h());
        this.rvTdz.setAdapter(this.g);
        this.editSearchTdz.addTextChangedListener(new i());
        this.editSearchTdz.setOnEditorActionListener(new j());
    }

    public final void h0() {
        this.myLL2.setOnLeftOrRightSlideCallback(new a());
        String[] strArr = {"全部", "金牌会员专属", "高级会员专属", "普通VIP", "体验场景组"};
        this.tabLayoutDls.removeAllTabs();
        for (int i2 = 0; i2 < 5; i2++) {
            TabLayout tabLayout = this.tabLayoutDls;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayoutDls.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setText(strArr[i2]);
            }
        }
        this.l = 0;
        this.tabLayoutDls.addOnTabSelectedListener(new b());
        TabLayout.Tab tabAt2 = this.tabLayoutDls.getTabAt(0);
        if (tabAt2.getCustomView() == null) {
            tabAt2.setCustomView(R.layout.tab_text_layout);
        }
        ((TextView) tabAt2.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(e(), R.style.TabSel2);
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    public final void i0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).a(), new l());
    }

    public final void k0() {
        if (this.i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String obj = this.editSearchTdz.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            this.tabLayoutDls.setVisibility(8);
            ((LinearLayout.LayoutParams) this.rvDlsZt.getLayoutParams()).topMargin = glide.w_.a.m.c.i(8.0f);
            for (LiveThemeBean liveThemeBean : this.j) {
                if (liveThemeBean.getName().contains(obj)) {
                    arrayList.add(liveThemeBean);
                }
            }
        } else {
            ((LinearLayout.LayoutParams) this.rvDlsZt.getLayoutParams()).topMargin = glide.w_.a.m.c.i(0.0f);
            this.tabLayoutDls.setVisibility(0);
            int i2 = this.l;
            if (i2 == 0) {
                arrayList.addAll(this.j);
            } else if (i2 == 1) {
                for (LiveThemeBean liveThemeBean2 : this.j) {
                    if (liveThemeBean2.getAuth() == 5) {
                        arrayList.add(liveThemeBean2);
                    }
                }
            } else if (i2 == 2) {
                for (LiveThemeBean liveThemeBean3 : this.j) {
                    if (liveThemeBean3.getAuth() == 3) {
                        arrayList.add(liveThemeBean3);
                    }
                }
            } else if (i2 == 3) {
                for (LiveThemeBean liveThemeBean4 : this.j) {
                    if (liveThemeBean4.getAuth() == 2) {
                        arrayList.add(liveThemeBean4);
                    }
                }
            } else if (i2 == 4) {
                for (LiveThemeBean liveThemeBean5 : this.j) {
                    if (liveThemeBean5.getAuth() == 1) {
                        arrayList.add(liveThemeBean5);
                    }
                }
            }
        }
        this.i.setList(arrayList);
    }

    public final void l0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t0(), new n());
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void lqOrBuyTdOkEvent(glide.r_.a.d.z zVar) {
        TdScMeFragment tdScMeFragment;
        if (zVar.a() == 0) {
            if (this.p != null) {
                getChildFragmentManager().beginTransaction().remove(this.p).commit();
            }
            l0();
        } else {
            if (zVar.a() != 1 || (tdScMeFragment = this.o) == null) {
                return;
            }
            tdScMeFragment.U();
        }
    }

    public final void m0() {
        if (this.m == null) {
            return;
        }
        if (this.n) {
            if (this.r) {
                this.tvSelTdSc.setVisibility(0);
                UpTdscBean upTdscBean = this.u;
                if (upTdscBean != null && upTdscBean.getCount() > 0) {
                    if (this.q == null) {
                        this.q = ThemeYpFragment.v0(true);
                        getChildFragmentManager().beginTransaction().add(R.id.fl_add_fragment_up, this.q).commit();
                    }
                } else {
                    this.tvTip.setText("老师暂未上传团队素材");
                }
            } else {
                this.tvTip.setText("老师暂未开启团队素材");
            }
        } else {
            this.tvSelTdSc.setVisibility(0);
        }
        this.llSelScType.setVisibility(0);
        int i2 = this.s;
        if (i2 != 1) {
            if (i2 == 2) {
                this.flInfo.setVisibility(4);
                this.editSearchTdz.setHint("输入老师邀请码/昵称搜索");
                this.k = false;
                this.tvSelTdSc.setTextColor(glide.w_.a.m.c.p(2131099969));
                this.tvSelTdSc.setBackgroundResource(R.drawable.shape_dff_r8);
                this.tvSelYunYinSc.setTextColor(glide.w_.a.m.c.p(2131099817));
                this.tvSelYunYinSc.setBackgroundResource(0);
                this.myLL2.setVisibility(8);
                if (this.q == null) {
                    this.llTip.setVisibility(0);
                    this.flAddFragmentUp.setVisibility(8);
                    return;
                } else {
                    this.llTip.setVisibility(8);
                    this.flAddFragmentUp.setVisibility(0);
                    return;
                }
            }
            return;
        }
        this.tvManageTd.setVisibility(8);
        glide.g_.a.e i3 = glide.g_.a.b.w(e()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i3.G0(this.m.getLogo());
        i3.A0(this.ivTdzTx);
        this.tvShowName.setText(this.m.getName());
        this.tvShowNameInfo.setVisibility(0);
        this.tvShowNameInfo.setText(this.m.getName() + "学员专属素材");
        this.tvSelYunYinSc.setText(this.m.getName() + "素材");
        glide.w_.a.m.a.b("aaat", "daiLiShanInfo.getName():" + this.m.getName());
        this.flInfo.setVisibility(0);
        this.myLL2.setVisibility(0);
        this.llTip.setVisibility(8);
        this.flAddFragmentUp.setVisibility(8);
        this.editSearchTdz.setHint("输入主题名称进行搜索");
        this.k = true;
        this.tvSelTdSc.setTextColor(glide.w_.a.m.c.p(2131099817));
        this.tvSelTdSc.setBackgroundResource(0);
        this.tvSelYunYinSc.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.tvSelYunYinSc.setBackgroundResource(R.drawable.shape_dff_r8);
        d0();
    }

    public final void n0(LiveThemeBean liveThemeBean) {
        LiveThemeBean liveThemeBean2;
        Iterator<LiveThemeBean> it = this.v.iterator();
        while (true) {
            if (!it.hasNext()) {
                liveThemeBean2 = null;
                break;
            } else {
                liveThemeBean2 = it.next();
                if (liveThemeBean.getId() == liveThemeBean2.getId()) {
                    break;
                }
            }
        }
        if (liveThemeBean2 == null) {
            m();
            TdzZtRequest tdzZtRequest = new TdzZtRequest();
            tdzZtRequest.setId(liveThemeBean.getId());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j(tdzZtRequest).f(b()), new c());
            return;
        }
        c0(liveThemeBean2);
    }

    public final void o0(boolean z) {
        this.flInfo.setVisibility(4);
        UserBean j2 = glide.w_.a.b.b.j();
        glide.g_.a.e i2 = glide.g_.a.b.w(e()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i2.G0(j2.getHeadImage());
        i2.A0(this.ivTdzTx);
        if (!TextUtils.isEmpty(j2.getName())) {
            this.tvShowName.setText(j2.getName());
        } else {
            this.tvShowName.setText("尾号：" + e0(j2.getPhone()));
        }
        this.tvSelYunYinSc.setText("本人团队素材");
        if (this.n) {
            if (this.r) {
                this.tvSelTdSc.setVisibility(0);
                UpTdscBean upTdscBean = this.u;
                if (upTdscBean != null && upTdscBean.getCount() > 0) {
                    if (this.q == null) {
                        this.q = ThemeYpFragment.v0(true);
                        getChildFragmentManager().beginTransaction().add(R.id.fl_add_fragment_up, this.q).commit();
                    }
                    if (z) {
                        this.s = 2;
                    }
                } else {
                    this.tvTip.setText("老师暂未上传团队素材");
                }
            } else {
                this.tvTip.setText("老师暂未开启团队素材");
            }
        } else {
            this.tvSelTdSc.setVisibility(0);
        }
        this.llSelScType.setVisibility(0);
        this.myLL2.setVisibility(8);
        this.k = false;
        int i3 = this.s;
        if (i3 == 3) {
            this.tvSelTdSc.setTextColor(glide.w_.a.m.c.p(2131099817));
            this.tvSelTdSc.setBackgroundResource(0);
            this.tvSelYunYinSc.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.tvSelYunYinSc.setBackgroundResource(R.drawable.shape_dff_r8);
            this.llTip.setVisibility(8);
            this.flAddFragmentUp.setVisibility(8);
            this.flAddFragmentMe.setVisibility(0);
        } else if (i3 == 2) {
            this.tvSelTdSc.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.tvSelTdSc.setBackgroundResource(R.drawable.shape_dff_r8);
            this.tvSelYunYinSc.setTextColor(glide.w_.a.m.c.p(2131099817));
            this.tvSelYunYinSc.setBackgroundResource(0);
            if (this.q == null) {
                this.llTip.setVisibility(0);
                this.flAddFragmentUp.setVisibility(8);
            } else {
                this.llTip.setVisibility(8);
                this.flAddFragmentUp.setVisibility(0);
            }
        }
        if (this.h != null) {
            this.tvShowNameInfo.setVisibility(4);
            this.tvManageTd.setVisibility(0);
        } else {
            this.tvShowNameInfo.setVisibility(0);
            this.tvShowNameInfo.setText("未开通团队素材");
        }
        this.editSearchTdz.setHint("输入老师邀请码/昵称搜索");
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        TdScMeFragment tdScMeFragment = this.o;
        if (tdScMeFragment != null) {
            tdScMeFragment.onActivityResult(i2, i3, intent);
        }
        TdScOpenFragment tdScOpenFragment = this.p;
        if (tdScOpenFragment != null) {
            tdScOpenFragment.onActivityResult(i2, i3, intent);
        }
    }

    @OnClick({R.id.fl_info, R.id.tv_sel_td_sc, R.id.tv_sel_yun_yin_sc, R.id.tv_search_tdz})
    public void onClick(View view) {
        if (view.getId() == 2131362199 && !glide.w_.a.b.b.n()) {
            LoginActivity.i0(e(), 3);
            return;
        }
        switch (view.getId()) {
            case R.id.fl_info /* 2131362199 */:
                if (this.h == null) {
                    YpOpenActivity.W(e());
                    return;
                } else {
                    CloudDiskActivity.e0(e());
                    return;
                }
            case R.id.tv_search_tdz /* 2131365311 */:
                String obj = this.editSearchTdz.getText().toString();
                if (this.k) {
                    if (TextUtils.isEmpty(obj)) {
                        glide.w_.a.m.b.f("请输入主题名称");
                        return;
                    } else {
                        k0();
                        return;
                    }
                }
                if (TextUtils.isEmpty(obj)) {
                    glide.w_.a.m.b.f("请输入老师名称或者邀请码");
                    return;
                } else {
                    f0(obj, true);
                    return;
                }
            case R.id.tv_sel_td_sc /* 2131365329 */:
                this.editSearchTdz.setText("");
                this.s = 2;
                if (this.m != null) {
                    m0();
                    return;
                } else {
                    o0(false);
                    return;
                }
            case R.id.tv_sel_yun_yin_sc /* 2131365331 */:
                this.editSearchTdz.setText("");
                if (this.m != null) {
                    this.s = 1;
                    m0();
                    return;
                } else {
                    this.s = 3;
                    o0(false);
                    return;
                }
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.t) {
            return;
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p0(), new k());
    }

    public final void p0(String str, String str2, LiveThemeBean liveThemeBean) {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(str)) {
            l(200);
            n("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new e(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.rvDlsZt == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                f();
                glide.w_.a.m.e.e(str);
                if (t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    t.a().b(themeEntity);
                }
                if (s.i().e() >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new f(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                TemplateEntity f2 = new glide.r_.a.n.a().f(liveThemeBean, false);
                z.i(f2, new g(f2, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.rvDlsZt == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                f();
                glide.w_.a.m.e.e(str2);
            }
        }
    }
}
