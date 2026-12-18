package com.luxin.yichuang.ui.fragment;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.ThemeSceneTypeAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.p.a0;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgSceneFragment extends BaseFragment {

    @BindView(R.id.edit_search_cj)
    public EditText editSearchCj;
    public ThemeSceneTypeAdapter h;
    public boolean i;
    public boolean l;

    @BindView(R.id.ll_material_center)
    public LinearLayout llMaterialCenter;
    public MaterialAdapter m;
    public MaterialHotListBean.HotListBean n;

    @BindView(R.id.rv_scene_type)
    public RecyclerView rvSceneType;

    @BindView(R.id.rv_search_cj)
    public RecyclerView rvSearchCj;

    @BindView(R.id.view_pager_center)
    public ViewPager viewPagerCenter;
    public final List<MaterialHotListBean.MaterialTypesBean> g = new ArrayList();
    public final List<Fragment> j = new ArrayList();
    public final List<Integer> k = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (AddBgSceneFragment.this.h.b() != i) {
                AddBgSceneFragment.this.h.c(i);
                AddBgSceneFragment.this.h.notifyDataSetChanged();
                AddBgSceneFragment.this.viewPagerCenter.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ViewPager.OnPageChangeListener {
        public b() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            glide.w_.a.m.a.b("aaax", "position:" + i);
            if (AddBgSceneFragment.this.h.b() != i) {
                AddBgSceneFragment.this.h.c(i);
                AddBgSceneFragment.this.h.notifyDataSetChanged();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            boolean z = false;
            boolean z2 = true;
            if (id == 2131362668) {
                if (!glide.w_.a.b.b.n()) {
                    LoginActivity.i0(AddBgSceneFragment.this.e(), 3);
                    return;
                }
                MaterialHotListBean.HotListBean hotListBean = (MaterialHotListBean.HotListBean) AddBgSceneFragment.this.m.getData().get(i);
                int vip = hotListBean.getVip();
                if (vip != 1 ? vip != 2 ? vip != 3 ? vip != 4 ? vip != 5 ? vip != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A() : glide.w_.a.b.b.s()) {
                    z = true;
                }
                if (z) {
                    AddBgSceneFragment.this.K(hotListBean, true);
                    return;
                } else {
                    glide.r_.a.g.e.j(vip);
                    return;
                }
            }
            if (id != 2131362795) {
                return;
            }
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(AddBgSceneFragment.this.e(), 3);
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = (MaterialHotListBean.HotListBean) AddBgSceneFragment.this.m.getData().get(i);
            int vip2 = hotListBean2.getVip();
            if (vip2 != 1 ? !(vip2 != 2 ? vip2 != 3 ? vip2 != 4 ? vip2 != 5 ? vip2 != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A()) : !glide.w_.a.b.b.s()) {
                z2 = false;
            }
            if (z2) {
                AddBgSceneFragment.this.K(hotListBean2, false);
            } else {
                glide.r_.a.g.e.j(vip2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AddBgSceneFragment.this.J();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TextView.OnEditorActionListener {
        public e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            AddBgSceneFragment.this.J();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.HotListBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.HotListBean>> baseObjectResponse) {
            List<MaterialHotListBean.HotListBean> data;
            if (AddBgSceneFragment.this.rvSearchCj == null || (data = baseObjectResponse.getData()) == null) {
                return;
            }
            AddBgSceneFragment.this.m.setList(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends l {
        public final /* synthetic */ MaterialHotListBean.HotListBean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                int indexOf = AddBgSceneFragment.this.m.getData().indexOf(g.this.a);
                if (indexOf != -1 && indexOf != AddBgSceneFragment.this.m.getDownloadPosition()) {
                    AddBgSceneFragment.this.m.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                AddBgSceneFragment.this.m.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AddBgSceneFragment.this.m.setDownloadPosition(-1);
                if (new File(g.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    if (glide.r_.a.n.c.g(g.this.a.getVideoUrl()) != null) {
                        glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                        bVar.b(1);
                        q.a.a.c.c().l(bVar);
                    }
                    AppCompatActivity e = AddBgSceneFragment.this.e();
                    g gVar = g.this;
                    PreviewSceneActivity.L(e, gVar.c, gVar.a.getForePic());
                    g gVar2 = g.this;
                    AddBgSceneFragment.this.I(gVar2.a);
                    if (AddBgSceneFragment.this.n == null || !AddBgSceneFragment.this.n.equals(g.this.a)) {
                        return;
                    }
                    AddBgSceneFragment.this.n = null;
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AddBgSceneFragment.this.n.equals(g.this.a)) {
                    AddBgSceneFragment.this.n = null;
                }
                AddBgSceneFragment.this.m.setDownloadPosition(-1);
            }
        }

        public g(MaterialHotListBean.HotListBean hotListBean, String str, String str2) {
            this.a = hotListBean;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (AddBgSceneFragment.this.rvSearchCj == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            AddBgSceneFragment.this.c().post(new b());
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            AddBgSceneFragment addBgSceneFragment = AddBgSceneFragment.this;
            if (addBgSceneFragment.rvSearchCj == null) {
                return;
            }
            addBgSceneFragment.c().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            if (a0.a(AddBgSceneFragment.this.e())) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddBgSceneFragment.this.rvSearchCj == null || eVar.c() <= 0) {
                return;
            }
            AddBgSceneFragment.this.c().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<MaterialHotListBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<MaterialHotListBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.b.f("数据获取失败！");
                return;
            }
            AddBgSceneFragment addBgSceneFragment = AddBgSceneFragment.this;
            if (addBgSceneFragment.rvSceneType == null) {
                return;
            }
            addBgSceneFragment.i = true;
            MaterialHotListBean data = baseObjectResponse.getData();
            AddBgSceneFragment.this.g.clear();
            AddBgSceneFragment.this.k.clear();
            MaterialHotListBean.MaterialTypesBean materialTypesBean = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean.setName("全部场景\n(最近更新)");
            materialTypesBean.setId(-2);
            AddBgSceneFragment.this.g.add(materialTypesBean);
            MaterialHotListBean.MaterialTypesBean materialTypesBean2 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean2.setName("热门");
            AddBgSceneFragment.this.g.add(materialTypesBean2);
            MaterialHotListBean.MaterialTypesBean materialTypesBean3 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean3.setName("场景示例");
            AddBgSceneFragment.this.g.add(materialTypesBean3);
            MaterialHotListBean.MaterialTypesBean materialTypesBean4 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean4.setName("金牌会员专属");
            materialTypesBean4.setId(5);
            AddBgSceneFragment.this.g.add(materialTypesBean4);
            MaterialHotListBean.MaterialTypesBean materialTypesBean5 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean5.setName("普通VIP专属");
            materialTypesBean5.setId(6);
            AddBgSceneFragment.this.g.add(materialTypesBean5);
            MaterialHotListBean.MaterialTypesBean materialTypesBean6 = new MaterialHotListBean.MaterialTypesBean();
            materialTypesBean6.setName("特邀会员专属");
            materialTypesBean6.setId(2);
            AddBgSceneFragment.this.g.add(materialTypesBean6);
            AddBgSceneFragment.this.g.addAll(data.getMaterialTypeList());
            AddBgSceneFragment.this.h.setList(AddBgSceneFragment.this.g);
            AddBgSceneFragment.this.F();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            if (glide.w_.a.b.b.t()) {
                i = 3;
            } else if (glide.w_.a.b.b.s()) {
                AddBgSceneFragment.this.viewPagerCenter.setCurrentItem(1, false);
                i = 0;
            } else {
                i = !glide.w_.a.b.b.A() ? 2 : 0;
                if (glide.w_.a.b.b.o()) {
                    i = 4;
                }
                if (glide.w_.a.b.b.r()) {
                    i = 5;
                }
            }
            AddBgSceneFragment.this.viewPagerCenter.setCurrentItem(i, false);
        }
    }

    public static AddBgSceneFragment G() {
        return new AddBgSceneFragment();
    }

    public final void D(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(hotListBean.getVideoUrl(), new g(hotListBean, str, str2));
    }

    public final void E() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setLiveType(0);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            commonRequest.setLiveType(1);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).y1(commonRequest).f(b()), new h());
    }

    public final void F() {
        try {
            this.j.clear();
            for (MaterialHotListBean.MaterialTypesBean materialTypesBean : new ArrayList(this.g)) {
                this.k.add(Integer.valueOf(materialTypesBean.getId()));
                this.j.add(TextUtils.equals("金牌会员专属", materialTypesBean.getName()) ? AddBgSceneSonFragment.N(5, materialTypesBean.getName()) : TextUtils.equals("特邀会员专属", materialTypesBean.getName()) ? AddBgSceneSonFragment.N(2, materialTypesBean.getName()) : TextUtils.equals("场景示例", materialTypesBean.getName()) ? AddBgSceneSonFragment.N(0, materialTypesBean.getName()) : TextUtils.equals("普通VIP专属", materialTypesBean.getName()) ? AddBgSceneSonFragment.N(6, materialTypesBean.getName()) : AddBgSceneSonFragment.M(materialTypesBean.getId()));
            }
            this.viewPagerCenter.setAdapter(new TabFragmentAdapter(getChildFragmentManager(), this.j, this.g));
            c().post(new i());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void H() {
        MaterialAdapter materialAdapter = this.m;
        if (materialAdapter != null) {
            materialAdapter.notifyDataSetChanged();
        }
        Iterator<Fragment> it = this.j.iterator();
        while (it.hasNext()) {
            ((AddBgSceneSonFragment) it.next()).O();
        }
    }

    public final void I(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    public final void J() {
        String obj = this.editSearchCj.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.rvSearchCj.setVisibility(8);
            return;
        }
        MaterialSearchRequest materialSearchRequest = new MaterialSearchRequest();
        materialSearchRequest.setName(obj);
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            materialSearchRequest.setLiveType(1);
        }
        this.rvSearchCj.setVisibility(0);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l0(materialSearchRequest), new f());
    }

    public final void K(MaterialHotListBean.HotListBean hotListBean, boolean z) {
        AddBgBean h2;
        boolean d2 = glide.r_.a.n.g.f.b().d(hotListBean);
        String str = hotListBean.getName() + "." + hotListBean.getVideoUrl().split("\\.")[r1.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("template_material");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        String str4 = str2 + str3 + "template_material" + str3 + hotListBean.getName() + ".temp";
        if (z) {
            if (d2) {
                PreviewSceneActivity.L(e(), sb2, hotListBean.getForePic());
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = this.n;
            if (hotListBean2 == null) {
                m.j().f();
                this.n = hotListBean;
                D(str4, sb2, hotListBean);
                return;
            } else {
                if (hotListBean2.equals(hotListBean)) {
                    return;
                }
                m.j().f();
                this.n = hotListBean;
                D(str4, sb2, hotListBean);
                return;
            }
        }
        int i2 = glide.r_.a.n.c.a;
        if (i2 == 3 || i2 == 4) {
            glide.r_.a.n.c.l.clear();
        }
        if (TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
            h2 = glide.r_.a.n.c.g(hotListBean.getVideoUrl());
            if (h2 == null) {
                h2 = glide.r_.a.n.c.g(sb2);
            }
        } else {
            h2 = glide.r_.a.n.c.h(hotListBean.getVideoUrl(), hotListBean.getId());
        }
        if (h2 != null) {
            glide.r_.a.n.c.l.remove(h2);
        } else {
            TextUtils.isEmpty(hotListBean.getBgBeanJson());
            AddBgBean addBgBean = new AddBgBean();
            addBgBean.setAddBgOrQgLocalPath(sb2);
            addBgBean.setBgOrQgName(hotListBean.getName());
            addBgBean.setForePath(hotListBean.getForePic());
            addBgBean.setAddBgOrQgDownloadPath(hotListBean.getVideoUrl());
            addBgBean.setBgBeanJson(hotListBean.getBgBeanJson());
            addBgBean.setHotListBean(hotListBean);
            if (!glide.r_.a.n.c.a(addBgBean)) {
                return;
            }
        }
        q.a.a.c.c().l(new glide.r_.a.d.b());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_add_bg_scene;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (this.l) {
            return;
        }
        this.llMaterialCenter.setVisibility(8);
        this.llMaterialCenter.setVisibility(0);
        this.rvSceneType.setLayoutManager(new LinearLayoutManager(getContext()));
        ThemeSceneTypeAdapter themeSceneTypeAdapter = new ThemeSceneTypeAdapter(R.layout.item_theme_scene_type, new ArrayList());
        this.h = themeSceneTypeAdapter;
        themeSceneTypeAdapter.setOnItemClickListener(new a());
        this.viewPagerCenter.addOnPageChangeListener(new b());
        this.rvSceneType.setAdapter(this.h);
        this.rvSearchCj.setLayoutManager(new GridLayoutManager(e(), 3));
        this.m = new MaterialAdapter(R.layout.item_scene_add_bg, new ArrayList());
        NoDataView noDataView = new NoDataView(e());
        noDataView.setHint("未搜索到相关场景");
        this.m.setEmptyView(noDataView);
        this.rvSearchCj.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.m.addChildClickViewIds(new int[]{R.id.iv_preview, R.id.iv_theme_scene_cover});
        this.m.setOnItemChildClickListener(new c());
        this.rvSearchCj.setAdapter(this.m);
        this.rvSearchCj.setVisibility(8);
        this.editSearchCj.addTextChangedListener(new d());
        this.editSearchCj.setOnEditorActionListener(new e());
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.w_.a.m.a.a("onDestroyView");
        this.l = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.i) {
            return;
        }
        E();
    }
}
