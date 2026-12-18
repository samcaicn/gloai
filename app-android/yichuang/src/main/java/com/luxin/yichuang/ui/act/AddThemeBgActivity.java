package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddBgSelAdapter;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.fragment.AddBgDownloadFragment;
import com.luxin.yichuang.ui.fragment.AddBgPhotoFragment;
import com.luxin.yichuang.ui.fragment.AddBgSceneFragment;
import com.luxin.yichuang.ui.fragment.ForegroundFragment;
import com.luxin.yichuang.ui.fragment.LiveThemeSceneFragment;
import com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment;
import com.luxin.yichuang.ui.fragment.SceneOneFragment;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.r_.a.d.s0;
import glide.r_.a.p.a0;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddThemeBgActivity extends BaseActivity {
    public SceneOneFragment g;
    public AddBgDownloadFragment h;
    public AddBgPhotoFragment i;

    @BindView(R.id.iv_no_sel_bg)
    public ImageView ivNoSelBg;
    public AddBgSelAdapter j;
    public TemplateEntity k;

    @BindView(R.id.ll_complete)
    public LinearLayout llComplete;
    public int m;
    public int n;
    public int o;
    public ForegroundFragment p;
    public LiveThemeSceneFragment q;
    public String[] r;

    @BindView(R.id.rv_sel_bg)
    public RecyclerView rvSelBg;
    public AddBgSceneFragment s;
    public MaterialVipTgYetBuySonFragment t;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_no_sel_bg)
    public TextView tvNoSelBg;

    @BindView(R.id.tv_sel_num)
    public TextView tvSelNum;
    public int u;
    public int v;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;
    public final List<AddBgBean> l = new ArrayList();
    public int w = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            int position = tab.getPosition();
            if (AddThemeBgActivity.this.i == null || position != 0) {
                return;
            }
            AddThemeBgActivity.this.i.p0();
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (AddThemeBgActivity.this.tabLayout.isEnabled()) {
                if (TextUtils.equals(AddThemeBgActivity.this.r[tab.getPosition()], "复制\n场景")) {
                    AddThemeBgActivity.this.e.setTitle("从“我的场景组”复制");
                } else {
                    int i = glide.r_.a.n.c.a;
                    if (i == 1) {
                        AddThemeBgActivity.this.e.setTitle("选择要添加的场景素材");
                    } else if (i == 3) {
                        AddThemeBgActivity.this.e.setTitle("选择要替换的场景素材");
                    }
                }
                AddThemeBgActivity.this.m0();
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AddThemeBgActivity.this.m0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362429) {
                return;
            }
            glide.r_.a.n.c.l.remove(AddThemeBgActivity.this.j.getItem(i));
            q.a.a.c.c().l(new glide.r_.a.d.b());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public d() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            AddThemeBgActivity.this.finish();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends glide.w_.a.g.e {
        public e() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            if (glide.r_.a.n.c.a == 1) {
                AddThemeBgActivity.this.m = 0;
                AddThemeBgActivity.this.n = glide.r_.a.n.c.l.size();
                AddBgBean addBgBean = (AddBgBean) AddThemeBgActivity.this.l.get(0);
                AddThemeBgActivity.this.C("正在加载\n（" + AddThemeBgActivity.this.m + "/" + AddThemeBgActivity.this.n + "）");
                AddThemeBgActivity.this.h0(addBgBean, addBgBean.getAddBgOrQgLocalPath(), addBgBean.getAddBgOrQgDownloadPath());
                return;
            }
            AddThemeBgActivity.this.m = 0;
            AddThemeBgActivity.this.n = glide.r_.a.n.c.l.size();
            AddBgBean addBgBean2 = (AddBgBean) AddThemeBgActivity.this.l.get(0);
            AddThemeBgActivity.this.C("正在加载\n（" + AddThemeBgActivity.this.m + "/" + AddThemeBgActivity.this.n + "）");
            AddThemeBgActivity.this.h0(addBgBean2, addBgBean2.getAddBgOrQgLocalPath(), addBgBean2.getAddBgOrQgDownloadPath());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(f fVar) {
            }
        }

        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str;
            long j;
            List list;
            File file;
            Class<BgBean> cls;
            ArrayList arrayList;
            ArrayList arrayList2;
            f fVar;
            Class<BgBean> cls2;
            File file2;
            int i;
            int i2;
            BgBean.ProductBean productBean;
            String bgPath;
            ArrayList arrayList3;
            int i3;
            BgBean bgBean;
            String str2;
            Class<BgBean> cls3;
            String str3;
            File file3;
            List list2;
            long j2;
            String str4;
            f fVar2 = this;
            Class<BgBean> cls4 = BgBean.class;
            File externalFilesDir = CommonApp.e().getExternalFilesDir("bg_file");
            File externalFilesDir2 = CommonApp.e().getExternalFilesDir("product_file");
            ArrayList arrayList4 = new ArrayList();
            List list3 = (List) glide.w_.a.m.f.c().fromJson(AddThemeBgActivity.this.k.getBgBeanJson(), new a(fVar2).getType());
            if (list3 == null) {
                list3 = new ArrayList();
            }
            int i4 = 0;
            int i5 = 0;
            long j3 = 0;
            while (i4 < glide.r_.a.n.c.l.size()) {
                AddBgBean addBgBean = glide.r_.a.n.c.l.get(i4);
                long j4 = j3 + 1;
                if (glide.r_.a.n.c.a == 1) {
                    int i6 = i4;
                    long currentTimeMillis = System.currentTimeMillis();
                    int size = list3.size() + 1 + arrayList4.size();
                    if (addBgBean.getBgBean() != null) {
                        i3 = i6;
                        bgBean = addBgBean.getBgBean();
                        String bgPath2 = bgBean.getBgPath();
                        if (glide.r_.a.n.c.m(bgPath2)) {
                            arrayList3 = arrayList4;
                            cls3 = cls4;
                            String str5 = bgBean.getBgPath().split("\\.")[r4.length - 1];
                            StringBuilder sb = new StringBuilder();
                            sb.append(externalFilesDir);
                            str = "前景";
                            sb.append(File.separator);
                            sb.append(currentTimeMillis);
                            sb.append(".");
                            sb.append(str5);
                            str3 = sb.toString();
                            glide.w_.a.m.e.x(new File(bgBean.getBgPath()), new File(str3));
                        } else {
                            cls3 = cls4;
                            arrayList3 = arrayList4;
                            str = "前景";
                            str3 = bgPath2;
                        }
                        Iterator<BgBean.ProductBean> it = bgBean.getProductBeanList().iterator();
                        int i7 = 1;
                        while (it.hasNext()) {
                            Iterator<BgBean.ProductBean> it2 = it;
                            BgBean.ProductBean next = it.next();
                            String productPath = next.getProductPath();
                            if (glide.r_.a.n.c.m(productPath)) {
                                list2 = list3;
                                file3 = externalFilesDir;
                                i7++;
                                j2 = j4;
                                currentTimeMillis += i7;
                                str4 = externalFilesDir2 + File.separator + currentTimeMillis + "." + next.getProductPath().split("\\.")[r5.length - 1];
                                glide.w_.a.m.e.x(new File(next.getProductPath()), new File(str4));
                            } else {
                                file3 = externalFilesDir;
                                list2 = list3;
                                j2 = j4;
                                str4 = productPath;
                            }
                            next.setProductPath(str4);
                            next.setCreteTime(currentTimeMillis);
                            next.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                            next.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                            it = it2;
                            list3 = list2;
                            externalFilesDir = file3;
                            j4 = j2;
                        }
                        File file4 = externalFilesDir;
                        j = j4;
                        bgBean.setBgPath(str3);
                        bgBean.setBgOrder(size);
                        bgBean.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                        bgBean.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                        bgBean.setCreteTime(currentTimeMillis + j);
                        cls = cls3;
                        list = list3;
                        file = file4;
                    } else {
                        Class<BgBean> cls5 = cls4;
                        File file5 = externalFilesDir;
                        arrayList3 = arrayList4;
                        List list4 = list3;
                        j = j4;
                        i3 = i6;
                        if (TextUtils.isEmpty(addBgBean.getBgBeanJson())) {
                            String addBgOrQgLocalPath = addBgBean.getAddBgOrQgLocalPath();
                            if (glide.w_.a.m.e.v(addBgOrQgLocalPath) || addBgOrQgLocalPath.contains(CommonApp.e().getPackageName())) {
                                file = file5;
                            } else {
                                String[] split = addBgOrQgLocalPath.split("\\.");
                                String str6 = split[split.length - 1];
                                StringBuilder sb2 = new StringBuilder();
                                file = file5;
                                sb2.append(file);
                                sb2.append(File.separator);
                                sb2.append(currentTimeMillis);
                                sb2.append(".");
                                sb2.append(str6);
                                String sb3 = sb2.toString();
                                glide.w_.a.m.e.x(new File(addBgOrQgLocalPath), new File(sb3));
                                addBgOrQgLocalPath = sb3;
                            }
                            bgBean = new BgBean();
                            bgBean.setUpdGjAutoShow(2);
                            bgBean.setBgOrder(size);
                            bgBean.setBgName(addBgBean.getBgOrQgName());
                            if (TextUtils.isEmpty(bgBean.getBgName())) {
                                AddThemeBgActivity.this.u = size;
                                list = list4;
                                bgBean.setBgName(AddThemeBgActivity.this.i0(list, "背景" + AddThemeBgActivity.this.u));
                            } else {
                                list = list4;
                            }
                            bgBean.setBgPath(addBgOrQgLocalPath);
                            bgBean.setCreteTime(currentTimeMillis + j);
                            bgBean.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                            bgBean.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                            bgBean.setPromptContent(glide.w_.a.b.a.u);
                            if (TextUtils.isEmpty(addBgBean.getForePath())) {
                                str2 = "前景";
                            } else {
                                ArrayList arrayList5 = new ArrayList();
                                BgBean.ProductBean productBean2 = new BgBean.ProductBean();
                                productBean2.setProductPath(addBgBean.getForePath());
                                productBean2.setName(addBgBean.getBgOrQgName());
                                if (TextUtils.isEmpty(productBean2.getName())) {
                                    AddThemeBgActivity.this.v = arrayList5.size() + 1;
                                    AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
                                    StringBuilder sb4 = new StringBuilder();
                                    str2 = "前景";
                                    sb4.append(str2);
                                    sb4.append(AddThemeBgActivity.this.v);
                                    productBean2.setName(addThemeBgActivity.j0(arrayList5, sb4.toString()));
                                } else {
                                    str2 = "前景";
                                }
                                productBean2.setBgName(bgBean.getBgName());
                                productBean2.setSel(true);
                                productBean2.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                                productBean2.setCreteTime(System.currentTimeMillis());
                                arrayList5.add(productBean2);
                                bgBean.setProductBeanList(arrayList5);
                            }
                            str = str2;
                            cls = cls5;
                        } else {
                            String str7 = "前景";
                            list = list4;
                            file = file5;
                            cls = cls5;
                            bgBean = (BgBean) glide.w_.a.m.f.b(addBgBean.getBgBeanJson(), cls);
                            addBgBean.setAddBgOrQgLocalPath(bgBean.getBgPath());
                            bgBean.setCreteTime(currentTimeMillis + j);
                            bgBean.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                            bgBean.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                            if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                                for (BgBean.ProductBean productBean3 : bgBean.getProductBeanList()) {
                                    productBean3.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                                    productBean3.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                                    productBean3.setCreteTime(System.currentTimeMillis());
                                }
                            }
                            s0 s0Var = new s0();
                            if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
                                for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                                    relevancePendantBean.setPendantId((int) relevancePendantBean.getServiceId());
                                    relevancePendantBean.setThumbnailUrl(relevancePendantBean.getDownloadUrl());
                                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
                                    pendantCustomEntity.setRelevance(true);
                                    pendantCustomEntity.setId(null);
                                    bgBean = bgBean;
                                    relevancePendantBean.setId(glide.r_.a.n.a.c(pendantCustomEntity, false).getId().longValue());
                                    s0Var.b(true);
                                    q.a.a.c.c().l(s0Var);
                                    str7 = str7;
                                }
                            }
                            str = str7;
                        }
                    }
                    if (addBgBean.getHotListBean() != null) {
                        glide.r_.a.n.a.h(bgBean, addBgBean.getBgBeanJson());
                        bgBean.setServiceId(addBgBean.getHotListBean().getId());
                        bgBean.setBgThumbnailUrl(addBgBean.getHotListBean().getPicUrl());
                    }
                    arrayList = arrayList3;
                    arrayList.add(bgBean);
                    i4 = i3;
                    if (i4 == glide.r_.a.n.c.l.size() - 1) {
                        if (glide.r_.a.n.c.j) {
                            list.addAll(glide.r_.a.n.c.b, arrayList);
                            glide.r_.a.n.c.k = arrayList.size();
                        } else {
                            list.addAll(arrayList);
                        }
                    }
                    i5 = 1;
                } else {
                    str = "前景";
                    j = j4;
                    list = list3;
                    file = externalFilesDir;
                    cls = cls4;
                    arrayList = arrayList4;
                }
                if (glide.r_.a.n.c.a == 3) {
                    BgBean bgBean2 = (BgBean) list.get(glide.r_.a.n.c.b);
                    if (addBgBean.getBgBean() != null) {
                        BgBean bgBean3 = addBgBean.getBgBean();
                        bgPath = bgBean3.getBgPath();
                        if (glide.r_.a.n.c.m(bgPath)) {
                            String[] split2 = bgBean3.getBgPath().split("\\.");
                            String str8 = split2[split2.length - 1];
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(file);
                            sb5.append(File.separator);
                            arrayList2 = arrayList;
                            sb5.append(System.currentTimeMillis());
                            sb5.append(".");
                            sb5.append(str8);
                            bgPath = sb5.toString();
                            glide.w_.a.m.e.x(new File(bgBean3.getBgPath()), new File(bgPath));
                        } else {
                            arrayList2 = arrayList;
                        }
                        bgBean2.setDownloadUrl(bgBean3.getDownloadUrl());
                        bgBean2.setServiceId(bgBean3.getServiceId());
                    } else {
                        arrayList2 = arrayList;
                        if (TextUtils.isEmpty(addBgBean.getBgBeanJson())) {
                            String addBgOrQgLocalPath2 = addBgBean.getAddBgOrQgLocalPath();
                            if (glide.w_.a.m.e.v(addBgOrQgLocalPath2) || addBgOrQgLocalPath2.contains(CommonApp.e().getPackageName())) {
                                bgPath = addBgOrQgLocalPath2;
                            } else {
                                String[] split3 = addBgOrQgLocalPath2.split("\\.");
                                String str9 = file + File.separator + System.currentTimeMillis() + "." + split3[split3.length - 1];
                                glide.w_.a.m.e.x(new File(addBgOrQgLocalPath2), new File(str9));
                                bgPath = str9;
                            }
                            bgBean2.setDownloadUrl("");
                            bgBean2.setServiceId(0L);
                        } else {
                            BgBean bgBean4 = (BgBean) glide.w_.a.m.f.b(addBgBean.getBgBeanJson(), cls);
                            bgPath = bgBean4.getBgPath();
                            bgBean2.setDownloadUrl(bgBean4.getDownloadUrl());
                            bgBean2.setServiceId(bgBean4.getServiceId());
                        }
                    }
                    glide.r_.a.n.c.b(bgBean2.getBgPath());
                    glide.r_.a.n.c.b(bgPath);
                    bgBean2.setBgPath(bgPath);
                    if (!TextUtils.isEmpty(addBgBean.getBgOrQgName())) {
                        bgBean2.setBgName(addBgBean.getBgOrQgName());
                    }
                    bgBean2.setBgThumbnailUrl("");
                    if (addBgBean.getHotListBean() != null) {
                        bgBean2.setBgThumbnailUrl(addBgBean.getHotListBean().getPicUrl());
                    }
                    bgBean2.setCreteTime(System.currentTimeMillis());
                    i5 = 1;
                } else {
                    arrayList2 = arrayList;
                }
                if (glide.r_.a.n.c.a != 2) {
                    fVar = this;
                    cls2 = cls;
                    file2 = file;
                    i = i4;
                    i2 = i5;
                } else {
                    if (list.size() == 0) {
                        AddThemeBgActivity.this.o();
                        return;
                    }
                    fVar = this;
                    BgBean bgBean5 = (BgBean) list.get(glide.r_.a.n.c.b);
                    List<BgBean.ProductBean> productBeanList = bgBean5.getProductBeanList();
                    if (productBeanList == null) {
                        productBeanList = new ArrayList<>();
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    int size2 = productBeanList.size() + 1;
                    String addBgOrQgLocalPath3 = addBgBean.getAddBgOrQgLocalPath();
                    cls2 = cls;
                    StringBuilder sb6 = new StringBuilder();
                    file2 = file;
                    sb6.append("原本的sourcePath=");
                    sb6.append(addBgOrQgLocalPath3);
                    glide.w_.a.m.a.f("testhehe", sb6.toString());
                    if (glide.w_.a.m.e.v(addBgOrQgLocalPath3)) {
                        i = i4;
                        i2 = i5;
                    } else {
                        i2 = i5;
                        String str10 = addBgOrQgLocalPath3.split("\\.")[r2.length - 1];
                        StringBuilder sb7 = new StringBuilder();
                        i = i4;
                        sb7.append(externalFilesDir2.getAbsoluteFile());
                        sb7.append(File.separator);
                        sb7.append(currentTimeMillis2);
                        sb7.append(".");
                        sb7.append(str10);
                        String sb8 = sb7.toString();
                        glide.w_.a.m.e.x(new File(addBgOrQgLocalPath3), new File(sb8));
                        addBgOrQgLocalPath3 = sb8;
                    }
                    glide.w_.a.m.a.f("testhehe", "savepath=" + addBgOrQgLocalPath3);
                    if (TextUtils.isEmpty(addBgBean.getForegroundJson())) {
                        productBean = new BgBean.ProductBean();
                        productBean.setName(addBgBean.getBgOrQgName());
                        if (TextUtils.isEmpty(productBean.getName())) {
                            AddThemeBgActivity.this.v = size2;
                            productBean.setName(AddThemeBgActivity.this.j0(productBeanList, str + AddThemeBgActivity.this.v));
                        }
                        productBean.setBgName(bgBean5.getBgName());
                    } else {
                        BgBean.ProductBean productBean4 = (BgBean.ProductBean) glide.w_.a.m.f.b(addBgBean.getForegroundJson(), BgBean.ProductBean.class);
                        glide.t_.a.f.f("testhehe").d("前景为:" + addBgBean.getForegroundJson(), new Object[0]);
                        productBean = productBean4;
                    }
                    productBean.setProductOrder(size2);
                    productBean.setProductPath(addBgOrQgLocalPath3);
                    productBean.setCreteTime(currentTimeMillis2 + j);
                    productBean.setBgName(bgBean5.getBgName());
                    productBean.setThemeName(AddThemeBgActivity.this.k.getTemplateName());
                    productBean.setThemeId(AddThemeBgActivity.this.k.getId().longValue());
                    productBeanList.add(productBean);
                    glide.r_.a.n.c.b(addBgOrQgLocalPath3);
                    if (productBeanList.size() == 1) {
                        productBean.setSel(true);
                    }
                    if (!TextUtils.isEmpty(addBgBean.getForegroundJson()) && glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                        DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                        downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                        downloadForegroundEntity.setService_id(productBean.getServiceId());
                        downloadForegroundEntity.setName(productBean.getName());
                        downloadForegroundEntity.setProductPath(productBean.getProductPath());
                        glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                    }
                    bgBean5.setProductBeanList(productBeanList);
                }
                if (glide.r_.a.n.c.a == 4) {
                    BgBean.ProductBean productBean5 = ((BgBean) list.get(glide.r_.a.n.c.b)).getProductBeanList().get(glide.r_.a.n.c.c);
                    String addBgOrQgLocalPath4 = addBgBean.getAddBgOrQgLocalPath();
                    if (!glide.w_.a.m.e.v(addBgOrQgLocalPath4)) {
                        String[] split4 = addBgOrQgLocalPath4.split("\\.");
                        productBean5.setProductOrder(productBean5.getProductChangeCount() + 1);
                        String str11 = externalFilesDir2.getAbsoluteFile() + File.separator + System.currentTimeMillis() + "." + split4[split4.length - 1];
                        glide.w_.a.m.e.x(new File(addBgOrQgLocalPath4), new File(str11));
                        addBgOrQgLocalPath4 = str11;
                    }
                    glide.r_.a.n.c.b(productBean5.getProductPath());
                    glide.r_.a.n.c.b(addBgOrQgLocalPath4);
                    productBean5.setProductPath(addBgOrQgLocalPath4);
                    if (!TextUtils.isEmpty(addBgBean.getBgOrQgName())) {
                        productBean5.setName(addBgBean.getBgOrQgName());
                    }
                }
                i4 = i + 1;
                fVar2 = fVar;
                list3 = list;
                i5 = i2;
                arrayList4 = arrayList2;
                cls4 = cls2;
                externalFilesDir = file2;
                j3 = j;
            }
            f fVar3 = fVar2;
            glide.r_.a.n.c.o(list3);
            glide.r_.a.n.c.q(true);
            AddThemeBgActivity.this.o();
            q.a.a.c.c().l(new glide.r_.a.d.c(i5));
            AddThemeBgActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends Thread {
        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x036f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0386 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v14, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddThemeBgActivity] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.AddThemeBgActivity.g.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ AddBgBean c;
        public final /* synthetic */ String e;

        public h(HashMap hashMap, String str, AddBgBean addBgBean, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = addBgBean;
            this.e = str2;
        }

        public void onComplete() {
            AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
            if (addThemeBgActivity.tvSelNum == null) {
                return;
            }
            AddThemeBgActivity.Q(addThemeBgActivity);
            this.a.remove(this.b);
            if (this.a.size() > 0) {
                AddThemeBgActivity.this.g0(this.c, this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue());
                return;
            }
            if (this.c.getHotListBean() != null) {
                AddThemeBgActivity.this.l0(this.c.getHotListBean());
                if (!TextUtils.isEmpty(this.c.getHotListBean().getBgBeanJson())) {
                    BgBean bgBean = (BgBean) glide.w_.a.m.f.b(this.c.getHotListBean().getBgBeanJson(), BgBean.class);
                    if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                        for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                            if (glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                                DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                                downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                                downloadForegroundEntity.setService_id(productBean.getServiceId());
                                downloadForegroundEntity.setName(productBean.getName());
                                downloadForegroundEntity.setProductPath(productBean.getProductPath());
                                glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                            }
                        }
                    }
                }
            }
            AddThemeBgActivity.a0(AddThemeBgActivity.this);
            AddThemeBgActivity.this.l.remove(this.c);
            if (AddThemeBgActivity.this.l.size() > 0) {
                AddBgBean addBgBean = (AddBgBean) AddThemeBgActivity.this.l.get(0);
                AddThemeBgActivity.this.h0(addBgBean, addBgBean.getAddBgOrQgLocalPath(), addBgBean.getAddBgOrQgDownloadPath());
                return;
            }
            if (this.c.getHotListBean() != null) {
                AddThemeBgActivity.this.l0(this.c.getHotListBean());
                if (!TextUtils.isEmpty(this.c.getHotListBean().getBgBeanJson())) {
                    BgBean bgBean2 = (BgBean) glide.w_.a.m.f.b(this.c.getHotListBean().getBgBeanJson(), BgBean.class);
                    if (bgBean2.getProductBeanList() != null && bgBean2.getProductBeanList().size() > 0) {
                        for (BgBean.ProductBean productBean2 : bgBean2.getProductBeanList()) {
                            if (glide.r_.a.n.g.e.b().a(productBean2.getServiceId()) == null) {
                                DownloadForegroundEntity downloadForegroundEntity2 = new DownloadForegroundEntity();
                                downloadForegroundEntity2.setForegroundJson(glide.w_.a.m.f.a(productBean2));
                                downloadForegroundEntity2.setService_id(productBean2.getServiceId());
                                downloadForegroundEntity2.setName(productBean2.getName());
                                downloadForegroundEntity2.setProductPath(productBean2.getProductPath());
                                glide.r_.a.n.g.e.b().c(downloadForegroundEntity2);
                            }
                        }
                    }
                }
            }
            q.a.a.c.c().l(new s0());
            AddThemeBgActivity.this.e0();
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddThemeBgActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.e);
            AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
            if (addThemeBgActivity.tvSelNum == null) {
                return;
            }
            addThemeBgActivity.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddThemeBgActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddThemeBgActivity.this.tvSelNum == null || eVar.c() <= 0) {
                return;
            }
            String str = "（" + (AddThemeBgActivity.this.m + 1) + "-" + (AddThemeBgActivity.this.w + 1) + "/" + AddThemeBgActivity.this.n + "）";
            AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
            addThemeBgActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends l {
        public final /* synthetic */ AddBgBean a;
        public final /* synthetic */ String b;

        public i(AddBgBean addBgBean, String str) {
            this.a = addBgBean;
            this.b = str;
        }

        public void onComplete() {
            if (AddThemeBgActivity.this.tvSelNum == null) {
                return;
            }
            if (this.a.getHotListBean() != null) {
                AddThemeBgActivity.this.l0(this.a.getHotListBean());
            }
            AddThemeBgActivity.a0(AddThemeBgActivity.this);
            AddThemeBgActivity.this.l.remove(this.a);
            if (AddThemeBgActivity.this.l.size() > 0) {
                AddBgBean addBgBean = (AddBgBean) AddThemeBgActivity.this.l.get(0);
                AddThemeBgActivity.this.h0(addBgBean, addBgBean.getAddBgOrQgLocalPath(), addBgBean.getAddBgOrQgDownloadPath());
            } else {
                q.a.a.c.c().l(new s0());
                AddThemeBgActivity.this.e0();
            }
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddThemeBgActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.b);
            AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
            if (addThemeBgActivity.tvSelNum == null) {
                return;
            }
            addThemeBgActivity.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddThemeBgActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddThemeBgActivity.this.tvSelNum == null || eVar.c() <= 0) {
                return;
            }
            String str = "（" + (AddThemeBgActivity.this.m + 1) + "/" + AddThemeBgActivity.this.n + "）";
            AddThemeBgActivity addThemeBgActivity = AddThemeBgActivity.this;
            addThemeBgActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    public static /* synthetic */ int Q(AddThemeBgActivity addThemeBgActivity) {
        int i2 = addThemeBgActivity.w;
        addThemeBgActivity.w = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int a0(AddThemeBgActivity addThemeBgActivity) {
        int i2 = addThemeBgActivity.m;
        addThemeBgActivity.m = i2 + 1;
        return i2;
    }

    public static void n0(Activity activity, TemplateEntity templateEntity) {
        Intent intent = new Intent(activity, (Class<?>) AddThemeBgActivity.class);
        intent.putExtra("templateEntity", templateEntity);
        activity.startActivityForResult(intent, 105);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        f0();
    }

    public final void e0() {
        if (glide.r_.a.n.c.l.size() == 0) {
            o();
            return;
        }
        if (this.k.getId() == null) {
            C("正在添加场景到场景组，请稍后~");
            new g().start();
        } else {
            this.f306f.c(200);
            B();
            new f().start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        if (glide.r_.a.n.c.l.size() <= 0) {
            finish();
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("您选择的场景未添加，是否退出？");
        tipPop.i0("退出");
        tipPop.j0("继续添加");
        tipPop.p0(new d());
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        if (!glide.r_.a.n.d.d) {
            glide.w_.a.h.c.a();
            glide.r_.a.n.c.c();
        }
        super.finish();
    }

    public void g0(AddBgBean addBgBean, HashMap<String, String> hashMap, String str, String str2) {
        File file = new File(str2);
        if (!file.exists() || file.length() <= 0) {
            glide.w_.a.m.c.e(str2);
            m.j().s(file);
            m.j().r(str, new h(hashMap, str, addBgBean, str2));
            return;
        }
        this.w++;
        hashMap.remove(str);
        if (hashMap.size() > 0) {
            g0(addBgBean, hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue());
            return;
        }
        this.m++;
        C("正在加载\n100%" + ("（" + this.m + "/" + this.n + "）"));
        if (addBgBean.getHotListBean() != null) {
            l0(addBgBean.getHotListBean());
            if (!TextUtils.isEmpty(addBgBean.getHotListBean().getBgBeanJson())) {
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(addBgBean.getHotListBean().getBgBeanJson(), BgBean.class);
                if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        if (glide.r_.a.n.g.e.b().a(productBean.getServiceId()) == null) {
                            DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                            downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean));
                            downloadForegroundEntity.setService_id(productBean.getServiceId());
                            downloadForegroundEntity.setName(productBean.getName());
                            downloadForegroundEntity.setProductPath(productBean.getProductPath());
                            glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                        }
                    }
                }
            }
        }
        this.l.remove(addBgBean);
        if (this.l.size() > 0) {
            AddBgBean addBgBean2 = this.l.get(0);
            h0(addBgBean2, addBgBean2.getAddBgOrQgLocalPath(), addBgBean2.getAddBgOrQgDownloadPath());
        } else {
            q.a.a.c.c().l(new s0());
            e0();
        }
    }

    public final synchronized void h0(AddBgBean addBgBean, String str, String str2) {
        if (TextUtils.isEmpty(addBgBean.getBgBeanJson())) {
            File file = new File(str);
            if (file.exists() && file.length() > 0) {
                this.m++;
                C("正在加载\n100%" + ("（" + (this.m + 1) + "/" + this.n + "）"));
                if (addBgBean.getHotListBean() != null) {
                    l0(addBgBean.getHotListBean());
                }
                this.l.remove(addBgBean);
                if (this.l.size() > 0) {
                    AddBgBean addBgBean2 = this.l.get(0);
                    h0(addBgBean2, addBgBean2.getAddBgOrQgLocalPath(), addBgBean2.getAddBgOrQgDownloadPath());
                } else {
                    q.a.a.c.c().l(new s0());
                    e0();
                }
                return;
            }
            glide.w_.a.m.c.e(str);
            m.j().s(file);
            m.j().r(str2, new i(addBgBean, str));
        } else {
            k0(addBgBean);
        }
    }

    public final String i0(List<BgBean> list, String str) {
        if (list.size() == 0) {
            return str;
        }
        boolean z = false;
        Iterator<BgBean> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (str.equals(it.next().getBgName())) {
                this.u++;
                str = "背景" + this.u;
                z = true;
                break;
            }
        }
        return z ? i0(list, str) : str;
    }

    public final String j0(List<BgBean.ProductBean> list, String str) {
        if (list.size() == 0) {
            return str;
        }
        boolean z = false;
        Iterator<BgBean.ProductBean> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (str.equals(it.next().getName())) {
                this.v++;
                str = "前景" + this.v;
                z = true;
                break;
            }
        }
        return z ? j0(list, str) : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k0(AddBgBean addBgBean) {
        StringBuilder sb = new StringBuilder();
        String str = glide.w_.a.b.a.f415f;
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("template_material");
        sb.append(str2);
        String sb2 = sb.toString();
        String str3 = str + str2 + "foreground" + str2;
        String str4 = getExternalFilesDir("pendant").getAbsolutePath() + str2;
        BgBean bgBean = (BgBean) glide.w_.a.m.f.b(addBgBean.getBgBeanJson(), BgBean.class);
        HashMap hashMap = new HashMap();
        File file = new File(bgBean.getBgPath());
        String q = glide.w_.a.m.c.q(bgBean.getDownloadUrl());
        if (!file.isFile() || !bgBean.getBgPath().contains(q)) {
            hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
            bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        }
        if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
            for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                File file2 = new File(productBean.getProductPath());
                String q2 = glide.w_.a.m.c.q(productBean.getDownloadUrl());
                if (!file2.isFile() || !productBean.getProductPath().contains(q2)) {
                    hashMap.put(productBean.getDownloadUrl(), str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                    productBean.setProductPath(str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                }
            }
        }
        if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                File file3 = new File(relevancePendantBean.getPendantBgPath());
                String q3 = glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl());
                if (!file3.isFile() || !relevancePendantBean.getPendantBgPath().contains(q3)) {
                    hashMap.put(relevancePendantBean.getDownloadUrl(), str4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                    relevancePendantBean.setPendantBgPath(str4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                }
            }
        }
        if (!TextUtils.isEmpty(addBgBean.getBgBeanJson())) {
            addBgBean.setBgBeanJson(glide.w_.a.m.f.a(bgBean));
            if (addBgBean.getHotListBean() != null && !TextUtils.isEmpty(addBgBean.getHotListBean().getBgBeanJson())) {
                addBgBean.getHotListBean().setBgBeanJson(glide.w_.a.m.f.a(bgBean));
            }
        }
        this.w = 0;
        hashMap.size();
        if (hashMap.size() > 0) {
            addBgBean.setBgBeanJson(glide.w_.a.m.f.a(bgBean));
            g0(addBgBean, hashMap, (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getValue());
            return;
        }
        this.m++;
        C("正在加载\n100%" + ("（" + this.m + "/" + this.n + "）"));
        if (addBgBean.getHotListBean() != null) {
            l0(addBgBean.getHotListBean());
            if (!TextUtils.isEmpty(addBgBean.getHotListBean().getBgBeanJson())) {
                BgBean bgBean2 = (BgBean) glide.w_.a.m.f.b(addBgBean.getHotListBean().getBgBeanJson(), BgBean.class);
                if (bgBean2.getProductBeanList() != null && bgBean2.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean2 : bgBean2.getProductBeanList()) {
                        if (glide.r_.a.n.g.e.b().a(productBean2.getServiceId()) == null) {
                            DownloadForegroundEntity downloadForegroundEntity = new DownloadForegroundEntity();
                            downloadForegroundEntity.setForegroundJson(glide.w_.a.m.f.a(productBean2));
                            downloadForegroundEntity.setService_id(productBean2.getServiceId());
                            downloadForegroundEntity.setName(productBean2.getName());
                            downloadForegroundEntity.setProductPath(productBean2.getProductPath());
                            glide.r_.a.n.g.e.b().c(downloadForegroundEntity);
                        }
                    }
                }
            }
        }
        this.l.remove(addBgBean);
        if (this.l.size() > 0) {
            AddBgBean addBgBean2 = this.l.get(0);
            h0(addBgBean2, addBgBean2.getAddBgOrQgLocalPath(), addBgBean2.getAddBgOrQgDownloadPath());
        } else {
            q.a.a.c.c().l(new s0());
            e0();
        }
    }

    public final void l0(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        StringBuilder sb = new StringBuilder();
        sb.append("downloadedSceneEntity == null:");
        sb.append(a2 == null);
        glide.w_.a.m.a.f("testhehe", sb.toString());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    public final void m0() {
        for (int i2 = 0; i2 < this.r.length; i2++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i2 == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_349efd_r16);
                    textView.setTextColor(Color.parseColor("#FFFFFF"));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_e7e8fa_line_r16);
                    textView.setTextColor(Color.parseColor("#8E92AA"));
                }
                textView.setText(this.r[i2]);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_add_theme_bg;
    }

    public void onBackPressed() {
        f0();
    }

    @OnClick({R.id.ll_complete})
    public void onClick(View view) {
        if (view.getId() != 2131363072) {
            return;
        }
        if (this.l.size() == 0) {
            glide.w_.a.m.b.f("请先选择要添加的场景");
        } else {
            l();
            new glide.w_.a.g.c(this).b(new e(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.ivNoSelBg.setVisibility(0);
        this.tvNoSelBg.setVisibility(0);
        this.rvSelBg.setVisibility(8);
        this.o = glide.w_.a.h.c.d;
        this.r = new String[]{"本地\n相册", "场景\n下载", "已下载\n场景", "复制\n场景", "已购\n场景"};
        ArrayList arrayList = new ArrayList();
        AddBgPhotoFragment m0 = AddBgPhotoFragment.m0(0);
        this.i = m0;
        arrayList.add(m0);
        int i2 = glide.r_.a.n.c.a;
        if (i2 == 1) {
            this.e.setTitle("选择要添加的场景素材");
            AddBgSceneFragment G = AddBgSceneFragment.G();
            this.s = G;
            arrayList.add(G);
            this.h = AddBgDownloadFragment.C(1);
        } else if (i2 == 3) {
            this.e.setTitle("选择要替换的场景素材");
            AddBgSceneFragment G2 = AddBgSceneFragment.G();
            this.s = G2;
            arrayList.add(G2);
            this.h = AddBgDownloadFragment.C(1);
        }
        this.e.a();
        this.e.setIvBg(2131099969);
        this.e.f(0);
        arrayList.add(this.h);
        int i3 = glide.r_.a.n.c.a;
        if (i3 == 1 || i3 == 3) {
            LiveThemeSceneFragment y = LiveThemeSceneFragment.y(0);
            this.q = y;
            arrayList.add(y);
        }
        MaterialVipTgYetBuySonFragment O = MaterialVipTgYetBuySonFragment.O(2);
        this.t = O;
        arrayList.add(O);
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, this.r));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.removeAllTabs();
        for (int i4 = 0; i4 < this.r.length; i4++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i4);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.tab_sel_cjz_view);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new a());
        m().post(new b());
        RecyclerView recyclerView = this.rvSelBg;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        AddBgSelAdapter addBgSelAdapter = new AddBgSelAdapter(glide.r_.a.n.c.l);
        this.j = addBgSelAdapter;
        addBgSelAdapter.addChildClickViewIds(new int[]{R.id.iv_delete});
        this.j.setOnItemChildClickListener(new c());
        this.rvSelBg.setAdapter(this.j);
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(glide.r_.a.d.b bVar) {
        this.l.clear();
        this.l.addAll(glide.r_.a.n.c.l);
        int i2 = 0;
        if (bVar.a() != 0) {
            if (bVar.a() == 1) {
                for (AddBgBean addBgBean : glide.r_.a.n.c.l) {
                    if (!TextUtils.isEmpty(addBgBean.getAddBgOrQgLocalPath())) {
                        File file = new File(addBgBean.getAddBgOrQgLocalPath());
                        if (!file.exists() || file.length() <= 0) {
                            i2++;
                        }
                    }
                }
                glide.w_.a.m.a.b("aatt", "noLocalPathNum:" + i2);
                return;
            }
            return;
        }
        int size = glide.r_.a.n.c.l.size();
        if (size > 0) {
            this.ivNoSelBg.setVisibility(8);
            this.tvNoSelBg.setVisibility(8);
            this.rvSelBg.setVisibility(0);
        } else {
            this.ivNoSelBg.setVisibility(0);
            this.tvNoSelBg.setVisibility(0);
            this.rvSelBg.setVisibility(8);
        }
        this.tvSelNum.setText(size + "/" + this.o);
        this.j.notifyDataSetChanged();
        SceneOneFragment sceneOneFragment = this.g;
        if (sceneOneFragment != null) {
            sceneOneFragment.q();
        }
        AddBgSceneFragment addBgSceneFragment = this.s;
        if (addBgSceneFragment != null) {
            addBgSceneFragment.H();
        }
        ForegroundFragment foregroundFragment = this.p;
        if (foregroundFragment != null) {
            foregroundFragment.w();
        }
        AddBgDownloadFragment addBgDownloadFragment = this.h;
        if (addBgDownloadFragment != null) {
            addBgDownloadFragment.D();
        }
        AddBgPhotoFragment addBgPhotoFragment = this.i;
        if (addBgPhotoFragment != null) {
            addBgPhotoFragment.n0();
        }
        LiveThemeSceneFragment liveThemeSceneFragment = this.q;
        if (liveThemeSceneFragment != null) {
            liveThemeSceneFragment.A();
        }
        MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = this.t;
        if (materialVipTgYetBuySonFragment != null) {
            materialVipTgYetBuySonFragment.Q();
        }
        for (AddBgBean addBgBean2 : glide.r_.a.n.c.l) {
            if (!TextUtils.isEmpty(addBgBean2.getAddBgOrQgLocalPath())) {
                File file2 = new File(addBgBean2.getAddBgOrQgLocalPath());
                if (!file2.exists() || file2.length() <= 0) {
                    i2++;
                }
            }
        }
        glide.w_.a.m.a.b("aatt", "noLocalPathNum:" + i2);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.k = (TemplateEntity) intent.getParcelableExtra("templateEntity");
    }
}
