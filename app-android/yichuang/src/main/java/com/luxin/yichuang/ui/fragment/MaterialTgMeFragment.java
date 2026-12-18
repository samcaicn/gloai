package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScMeAdapter2;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.ui.act.ScTgActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.g0;
import glide.w_.a.f.f_;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTgMeFragment extends BaseFragment {
    public String[] g;
    public int h;
    public TgScMeAdapter2 i;
    public List<TgScMainBean> j = new ArrayList();
    public String k = "全部";
    public TgScMainBean l;
    public int m;

    @BindView(R.id.rv_me_tg)
    public RecyclerView rvMeTg;

    @BindView(R.id.tab_layout_state)
    public TabLayout tabLayoutState;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.MaterialTgMeFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0103a implements glide.w_.a.i.b.a {

            /* renamed from: com.luxin.yichuang.ui.fragment.MaterialTgMeFragment$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0104a extends BaseObserver<BaseObjectResponse<Object>> {
                public C0104a() {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void a(int i, String str) {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void e(String str) {
                    glide.w_.a.m.b.f("删除成功");
                    MaterialTgMeFragment.this.i.getData().remove(MaterialTgMeFragment.this.l);
                    MaterialTgMeFragment.this.i.notifyDataSetChanged();
                    MaterialTgMeFragment.this.j.remove(MaterialTgMeFragment.this.l);
                    q.a.a.c.c().l(new g0());
                }
            }

            public C0103a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TdzZtRequest tdzZtRequest = new TdzZtRequest();
                tdzZtRequest.setId((int) MaterialTgMeFragment.this.l.getId());
                tdzZtRequest.setType(MaterialTgMeFragment.this.l.getType());
                glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Z(tdzZtRequest).f(MaterialTgMeFragment.this.b()), new C0104a());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ String d;
            public final /* synthetic */ int e;

            public b(String str, int i) {
                this.d = str;
                this.e = i;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.b.f(this.d);
                MaterialTgMeFragment.this.l.setStatus1(MaterialTgMeFragment.this.l.getStatus1() == 1 ? 2 : 1);
                MaterialTgMeFragment.this.i.notifyItemChanged(this.e);
                MaterialTgMeFragment.this.J();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements glide.w_.a.i.b.a {
            public c() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                ScTgActivity.k0(MaterialTgMeFragment.this.e(), (int) MaterialTgMeFragment.this.l.getId(), MaterialTgMeFragment.this.l.getType(), MaterialTgMeFragment.this.l.getReason());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            String str;
            LinearLayout linearLayout;
            MaterialTgMeFragment materialTgMeFragment = MaterialTgMeFragment.this;
            materialTgMeFragment.l = (TgScMainBean) materialTgMeFragment.i.getItem(i);
            MaterialTgMeFragment.this.m = i;
            int id = view.getId();
            if (id != 2131364765 && id != 2131364686 && id != 2131364881 && id != 2131365379 && (linearLayout = (LinearLayout) MaterialTgMeFragment.this.i.getViewByPosition(i, R.id.ll_edit_view)) != null && linearLayout.getVisibility() == 0) {
                MaterialTgMeFragment.this.l.setEdit(false);
                MaterialTgMeFragment.this.i.notifyItemChanged(i);
                return;
            }
            switch (id) {
                case R.id.iv_edit_tg /* 2131362460 */:
                    Iterator it = MaterialTgMeFragment.this.i.getData().iterator();
                    while (it.hasNext()) {
                        ((TgScMainBean) it.next()).setEdit(false);
                    }
                    MaterialTgMeFragment.this.l.setEdit(true);
                    MaterialTgMeFragment.this.i.notifyDataSetChanged();
                    return;
                case R.id.ll_no_pass /* 2131363259 */:
                    TipPop tipPop = new TipPop(MaterialTgMeFragment.this.e());
                    tipPop.q0("审核驳回原因提示");
                    tipPop.l0(MaterialTgMeFragment.this.l.getReason());
                    tipPop.i0("重新编辑");
                    tipPop.p0(new c());
                    tipPop.a0();
                    return;
                case R.id.rl_root_view /* 2131363886 */:
                    ScTgBuyActivity.B0(MaterialTgMeFragment.this.e(), (int) MaterialTgMeFragment.this.l.getId(), MaterialTgMeFragment.this.l.getType());
                    return;
                case R.id.tv_del_tg /* 2131364686 */:
                    TipPop tipPop2 = new TipPop(MaterialTgMeFragment.this.e());
                    tipPop2.l0("是否删除该投稿素材？");
                    tipPop2.p0(new C0103a());
                    tipPop2.a0();
                    return;
                case R.id.tv_edit_tg /* 2131364765 */:
                    ScTgActivity.j0(MaterialTgMeFragment.this.e(), (int) MaterialTgMeFragment.this.l.getId(), MaterialTgMeFragment.this.l.getType());
                    return;
                case R.id.tv_hide_tg /* 2131364881 */:
                case R.id.tv_show_tg /* 2131365379 */:
                    TdzZtRequest tdzZtRequest = new TdzZtRequest();
                    tdzZtRequest.setId((int) MaterialTgMeFragment.this.l.getId());
                    tdzZtRequest.setType(MaterialTgMeFragment.this.l.getType());
                    if (MaterialTgMeFragment.this.l.getStatus1() == 1) {
                        tdzZtRequest.setStatus(2);
                        str = "该投稿素材已隐藏";
                    } else if (MaterialTgMeFragment.this.l.getStatus1() == 2) {
                        tdzZtRequest.setStatus(1);
                        str = "该投稿素材已显示";
                    } else {
                        str = "";
                    }
                    glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).V1(tdzZtRequest).f(MaterialTgMeFragment.this.b()), new b(str, i));
                    return;
                default:
                    return;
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
            MaterialTgMeFragment.this.I();
            int position = tab.getPosition();
            glide.w_.a.m.a.b("aaat", "selPosition:" + position);
            MaterialTgMeFragment.this.k = MaterialTgMeFragment.this.g[position];
            MaterialTgMeFragment.this.J();
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialTgMeFragment.this.j.clear();
            MaterialTgMeFragment.this.j.addAll(baseObjectResponse.getData());
            MaterialTgMeFragment.this.J();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialTgMeFragment.this.j.clear();
            MaterialTgMeFragment.this.j.addAll(baseObjectResponse.getData());
            MaterialTgMeFragment.this.J();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialTgMeFragment.this.j.clear();
            for (TgScMainBean tgScMainBean : baseObjectResponse.getData()) {
                if (tgScMainBean.isSvga()) {
                    if (MaterialTgMeFragment.this.h == 5) {
                        MaterialTgMeFragment.this.j.add(tgScMainBean);
                    }
                } else if (MaterialTgMeFragment.this.h == 3) {
                    if (glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                        MaterialTgMeFragment.this.j.add(tgScMainBean);
                    }
                } else if (MaterialTgMeFragment.this.h == 4 && !glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                    MaterialTgMeFragment.this.j.add(tgScMainBean);
                }
            }
            MaterialTgMeFragment.this.J();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MaterialTgMeFragment H(int i) {
        MaterialTgMeFragment materialTgMeFragment = new MaterialTgMeFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        materialTgMeFragment.setArguments(bundle);
        return materialTgMeFragment;
    }

    public final void D() {
        if (this.i.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
            noDataView.setHint("暂无该类型投稿");
            noDataView.setMarginTop(220);
            this.i.setEmptyView(noDataView);
        }
    }

    public final void E() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j2().f(b()), new d());
    }

    public final void F() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).f0().f(b()), new e());
    }

    public final void G() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w0().f(b()), new c());
    }

    public final void I() {
        for (int i = 0; i < this.g.length; i++) {
            TabLayout.Tab tabAt = this.tabLayoutState.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayoutState.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_319afe_r4);
                    textView.setTextColor(glide.w_.a.m.c.p(2131099969));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_cee5fc_r4);
                    textView.setTextColor(glide.w_.a.m.c.p(2131099800));
                }
                textView.setText(this.g[i]);
            }
        }
    }

    public final void J() {
        ArrayList arrayList = new ArrayList();
        String str = this.k;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 683136:
                if (str.equals("全部")) {
                    c2 = 0;
                    break;
                }
                break;
            case 23389270:
                if (str.equals("审核中")) {
                    c2 = 1;
                    break;
                }
                break;
            case 23757918:
                if (str.equals("已上架")) {
                    c2 = 2;
                    break;
                }
                break;
            case 23757949:
                if (str.equals("已下架")) {
                    c2 = 3;
                    break;
                }
                break;
            case 24341169:
                if (str.equals("已隐藏")) {
                    c2 = 4;
                    break;
                }
                break;
            case 34870454:
                if (str.equals("被驳回")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                arrayList.addAll(this.j);
                break;
            case 1:
                for (TgScMainBean tgScMainBean : this.j) {
                    if (tgScMainBean.getStatus1() == 0) {
                        arrayList.add(tgScMainBean);
                    }
                }
                break;
            case 2:
                for (TgScMainBean tgScMainBean2 : this.j) {
                    if (tgScMainBean2.getStatus1() == 1) {
                        arrayList.add(tgScMainBean2);
                    }
                }
                break;
            case 3:
                for (TgScMainBean tgScMainBean3 : this.j) {
                    if (tgScMainBean3.getStatus1() == 3) {
                        arrayList.add(tgScMainBean3);
                    }
                }
                break;
            case 4:
                for (TgScMainBean tgScMainBean4 : this.j) {
                    if (tgScMainBean4.getStatus1() == 2) {
                        arrayList.add(tgScMainBean4);
                    }
                }
                break;
            case 5:
                for (TgScMainBean tgScMainBean5 : this.j) {
                    if (tgScMainBean5.getStatus1() == 4) {
                        arrayList.add(tgScMainBean5);
                    }
                }
                break;
        }
        this.i.setList(arrayList);
        D();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_tg_me;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        int i = this.h;
        if (i == 1) {
            G();
            return;
        }
        if (i == 2) {
            E();
        } else if (i == 3 || i == 4 || i == 5) {
            F();
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvMeTg.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScMeAdapter2 tgScMeAdapter2 = new TgScMeAdapter2(new ArrayList());
        this.i = tgScMeAdapter2;
        tgScMeAdapter2.b(this.h);
        this.i.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.iv_edit_tg, R.id.tv_edit_tg, R.id.tv_del_tg, R.id.tv_hide_tg, R.id.tv_show_tg, R.id.ll_no_pass});
        this.i.setOnItemChildClickListener(new a());
        this.rvMeTg.setAdapter(this.i);
        this.g = new String[]{"全部", "已上架", "审核中", "已隐藏", "已下架", "被驳回"};
        for (int i = 0; i < this.g.length; i++) {
            TabLayout tabLayout = this.tabLayoutState;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayoutState.getTabAt(i);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.tab_tg_state_view);
            }
        }
        I();
        this.tabLayoutState.addOnTabSelectedListener(new b());
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.h = bundle.getInt("type");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onStop() {
        super.onStop();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshTgEvent(g0 g0Var) {
        int a2 = g0Var.a();
        int d2 = g0Var.d();
        TgScMainBean tgScMainBean = this.l;
        if (tgScMainBean != null && tgScMainBean.getId() == a2 && this.l.getType() == d2) {
            this.l.setName(g0Var.b());
            this.l.setPrice(g0Var.c());
            this.l.setCover(g0Var.e());
            this.l.setStatus1(0);
            int size = this.i.getData().size();
            int i = this.m;
            if (size > i) {
                this.i.notifyItemChanged(i);
            }
        }
    }
}
