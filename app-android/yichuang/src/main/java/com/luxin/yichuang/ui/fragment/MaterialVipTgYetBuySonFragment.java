package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScMainAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.MaterialThemeActivity;
import com.luxin.yichuang.ui.act.PreviewSceneActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.luxin.yichuang.ui.act.ScTgUserActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgYetBuySonFragment extends BaseFragment {

    @BindView(R.id.edit_search_sc)
    public EditText editSearchSc;
    public int g;
    public TgScMainAdapter h;
    public NoDataView j;
    public boolean l;
    public LiveThemeBean m;

    @BindView(R.id.rv_sc)
    public RecyclerView rvSc;
    public final List<TgScMainBean> i = new ArrayList();
    public boolean k = false;
    public int n = 0;
    public int o = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TgScMainBean tgScMainBean = (TgScMainBean) MaterialVipTgYetBuySonFragment.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131362668) {
                if (MaterialVipTgYetBuySonFragment.this.l && MaterialVipTgYetBuySonFragment.this.g == 2) {
                    MaterialVipTgYetBuySonFragment.this.P(tgScMainBean, true);
                    return;
                }
                return;
            }
            if (id == 2131363517) {
                ScTgUserActivity.H(MaterialVipTgYetBuySonFragment.this.e(), tgScMainBean.getUserId());
                return;
            }
            if (id != 2131363886) {
                return;
            }
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(MaterialVipTgYetBuySonFragment.this.e(), 3);
                return;
            }
            if (!MaterialVipTgYetBuySonFragment.this.l) {
                ScTgBuyActivity.B0(MaterialVipTgYetBuySonFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType());
                return;
            }
            int i2 = MaterialVipTgYetBuySonFragment.this.g;
            if (i2 == 1) {
                if (MaterialVipTgYetBuySonFragment.this.m == null) {
                    MaterialVipTgYetBuySonFragment.this.S((int) tgScMainBean.getId());
                    return;
                } else {
                    MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = MaterialVipTgYetBuySonFragment.this;
                    materialVipTgYetBuySonFragment.M(materialVipTgYetBuySonFragment.m);
                    return;
                }
            }
            if (i2 == 2) {
                MaterialVipTgYetBuySonFragment.this.P(tgScMainBean, false);
                return;
            }
            if (i2 == 3 && glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                AddPendantBean e = glide.r_.a.n.b.e(tgScMainBean.getJson());
                if (e != null) {
                    glide.r_.a.n.b.g(e);
                } else {
                    AddPendantBean addPendantBean = new AddPendantBean();
                    addPendantBean.setBuyGjJson(tgScMainBean.getJson());
                    addPendantBean.setTgGjDetailsBeanId((int) tgScMainBean.getId());
                    addPendantBean.setPendantBeanName(tgScMainBean.getName());
                    String str = (MaterialVipTgYetBuySonFragment.this.e().getExternalFilesDir("pendant").getAbsolutePath() + File.separator) + glide.w_.a.m.c.q(tgScMainBean.getUrl());
                    if (glide.w_.a.m.e.r(str)) {
                        addPendantBean.setBuyGjUrl(str);
                    } else {
                        addPendantBean.setBuyGjUrl(tgScMainBean.getUrl());
                    }
                    glide.r_.a.n.b.a(addPendantBean);
                }
                q.a.a.c.c().l(new glide.r_.a.d.f());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                MaterialVipTgYetBuySonFragment.this.h.setList(new ArrayList(MaterialVipTgYetBuySonFragment.this.i));
                if (MaterialVipTgYetBuySonFragment.this.j != null) {
                    MaterialVipTgYetBuySonFragment.this.j.setHint("未购买该类型素材");
                    return;
                }
                return;
            }
            String obj = editable.toString();
            ArrayList arrayList = new ArrayList();
            for (TgScMainBean tgScMainBean : MaterialVipTgYetBuySonFragment.this.i) {
                if (!TextUtils.isEmpty(tgScMainBean.getName()) && tgScMainBean.getName().contains(obj)) {
                    arrayList.add(tgScMainBean);
                }
                if (!TextUtils.isEmpty(tgScMainBean.getUserName()) && tgScMainBean.getUserName().contains(obj)) {
                    arrayList.add(tgScMainBean);
                }
            }
            if (MaterialVipTgYetBuySonFragment.this.j != null) {
                MaterialVipTgYetBuySonFragment.this.j.setHint("未搜索到购买的该类型素材");
            }
            MaterialVipTgYetBuySonFragment.this.h.setList(arrayList);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            MaterialVipTgYetBuySonFragment.this.m = baseObjectResponse.getData();
            MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = MaterialVipTgYetBuySonFragment.this;
            materialVipTgYetBuySonFragment.M(materialVipTgYetBuySonFragment.m);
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

            /* renamed from: com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment$d$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0106a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0106a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    d dVar = d.this;
                    MaterialVipTgYetBuySonFragment.this.T(this.a, this.b, dVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0106a(str, str2)).start();
            }
        }

        public d(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(MaterialVipTgYetBuySonFragment.this.e());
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
            MaterialVipTgYetBuySonFragment.this.n("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;
            public final /* synthetic */ glide.r_.a.n.a b;

            /* renamed from: com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment$f$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0107a implements Runnable {

                /* renamed from: com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment$f$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0108a implements glide.w_.a.i.b.a {
                    public C0108a() {
                    }

                    @Override // glide.w_.a.i.b.a
                    public void affirm() {
                        MaterialThemeActivity.U0(MaterialVipTgYetBuySonFragment.this.e(), glide.this.a);
                    }

                    @Override // glide.w_.a.i.b.a
                    public void cancel() {
                    }
                }

                public RunnableC0107a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String m = a.this.b.m();
                    if (TextUtils.isEmpty(m)) {
                        glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                        MaterialThemeActivity.U0(MaterialVipTgYetBuySonFragment.this.e(), glide.this.a);
                        return;
                    }
                    TipPop tipPop = new TipPop(MaterialVipTgYetBuySonFragment.this.e());
                    String str = "此场景组名称本地已存在，将改名为：" + m;
                    int indexOf = str.indexOf(m);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                    tipPop.l0(spannableString);
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("知道了");
                    tipPop.p0(new C0108a());
                    tipPop.a0();
                }
            }

            public a(TemplateEntity templateEntity, glide.r_.a.n.a aVar) {
                this.a = templateEntity;
                this.b = aVar;
            }

            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                s.i().H(this.a);
                MaterialVipTgYetBuySonFragment.this.c().post(new RunnableC0107a());
            }
        }

        public f(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            glide.r_.a.n.a aVar = new glide.r_.a.n.a();
            aVar.n(true);
            TemplateEntity f2 = aVar.f(this.a, false);
            z.i(f2, new a(f2, aVar));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ BgBean c;
        public final /* synthetic */ String e;

        public g(HashMap hashMap, String str, BgBean bgBean, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = bgBean;
            this.e = str2;
        }

        public void onComplete() {
            MaterialVipTgYetBuySonFragment.this.n++;
            String str = "（" + MaterialVipTgYetBuySonFragment.this.n + "/" + MaterialVipTgYetBuySonFragment.this.o + "）";
            MaterialVipTgYetBuySonFragment.this.n("正在加载\n100%" + str);
            this.a.remove(this.b);
            if (this.a.size() <= 0) {
                MaterialVipTgYetBuySonFragment.this.f();
                PreviewSceneActivity.L(MaterialVipTgYetBuySonFragment.this.e(), this.c.getBgPath(), "");
            } else {
                MaterialVipTgYetBuySonFragment.this.L(this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue(), this.c);
            }
        }

        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.e);
            MaterialVipTgYetBuySonFragment.this.f();
            glide.t_.a.f.b("onFail:" + th);
            if (a0.a(MaterialVipTgYetBuySonFragment.this.e())) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (eVar.c() <= 0) {
                return;
            }
            String str = "（" + (MaterialVipTgYetBuySonFragment.this.n + 1) + "/" + MaterialVipTgYetBuySonFragment.this.o + "）";
            MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = MaterialVipTgYetBuySonFragment.this;
            materialVipTgYetBuySonFragment.n("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            MaterialVipTgYetBuySonFragment.this.k = true;
            MaterialVipTgYetBuySonFragment.this.R(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static MaterialVipTgYetBuySonFragment N(int i) {
        MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = new MaterialVipTgYetBuySonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        materialVipTgYetBuySonFragment.setArguments(bundle);
        return materialVipTgYetBuySonFragment;
    }

    public static MaterialVipTgYetBuySonFragment O(int i) {
        MaterialVipTgYetBuySonFragment materialVipTgYetBuySonFragment = new MaterialVipTgYetBuySonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        bundle.putBoolean("isSelShow", true);
        materialVipTgYetBuySonFragment.setArguments(bundle);
        return materialVipTgYetBuySonFragment;
    }

    public final void K() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            this.j = noDataView;
            noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
            this.j.setHint("未购买该类型素材");
            this.j.setMarginTop(220);
            this.h.setEmptyView(this.j);
        }
    }

    public void L(HashMap<String, String> hashMap, String str, String str2, BgBean bgBean) {
        File file = new File(str2);
        if (!file.exists() || file.length() <= 0) {
            glide.w_.a.m.c.e(str2);
            m.j().s(file);
            m.j().r(str, new g(hashMap, str, bgBean, str2));
            return;
        }
        hashMap.remove(str);
        if (hashMap.size() > 0) {
            L(hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue(), bgBean);
            return;
        }
        this.n++;
        n("正在加载\n100%" + ("（" + this.n + "/" + this.o + "）"));
        f();
        glide.w_.a.m.b.f("场景下载成功!");
        PreviewSceneActivity.L(e(), bgBean.getBgPath(), "");
    }

    public final void M(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            MaterialThemeActivity.U0(e(), liveThemeBean);
        } else {
            new glide.w_.a.g.c(e()).b(new d(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    public void P(TgScMainBean tgScMainBean, boolean z) {
        StringBuilder sb = new StringBuilder();
        String str = glide.w_.a.b.a.f415f;
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("template_material");
        sb.append(str2);
        String sb2 = sb.toString();
        String str3 = str + str2 + "foreground" + str2;
        String str4 = e().getExternalFilesDir("pendant").getAbsolutePath() + str2;
        BgBean bgBean = (BgBean) glide.w_.a.m.f.b(tgScMainBean.getJson(), BgBean.class);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        if (!z) {
            int i = glide.r_.a.n.c.a;
            if (i == 3 || i == 4) {
                glide.r_.a.n.c.l.clear();
            }
            AddBgBean j = glide.r_.a.n.c.j(tgScMainBean.getUrl(), (int) tgScMainBean.getId());
            if (j != null) {
                glide.r_.a.n.c.l.remove(j);
            } else {
                AddBgBean addBgBean = new AddBgBean();
                addBgBean.setAddBgOrQgLocalPath(bgBean.getBgPath());
                addBgBean.setBgOrQgName(tgScMainBean.getName());
                addBgBean.setAddBgOrQgDownloadPath(tgScMainBean.getUrl());
                addBgBean.setBgBeanJson(tgScMainBean.getJson());
                addBgBean.setTgScMainBean(tgScMainBean);
                if (!glide.r_.a.n.c.a(addBgBean)) {
                    return;
                }
            }
            q.a.a.c.c().l(new glide.r_.a.d.b());
            return;
        }
        if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
            for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                hashMap.put(productBean.getDownloadUrl(), str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
                productBean.setProductPath(str3 + glide.w_.a.m.c.q(productBean.getDownloadUrl()));
            }
        }
        if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                hashMap.put(relevancePendantBean.getDownloadUrl(), str4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
                relevancePendantBean.setPendantBgPath(str4 + glide.w_.a.m.c.q(relevancePendantBean.getDownloadUrl()));
            }
        }
        this.o = hashMap.size();
        Iterator<Map.Entry<String, String>> it = hashMap.entrySet().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (!glide.w_.a.m.e.r(it.next().getValue())) {
                z2 = false;
            }
        }
        if (z2) {
            if (z) {
                PreviewSceneActivity.L(e(), bgBean.getBgPath(), "");
                return;
            }
            return;
        }
        l(200);
        if (hashMap.size() > 0) {
            L(hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue(), bgBean);
            return;
        }
        this.n++;
        n("正在加载\n100%" + ("（" + this.n + "/" + this.o + "）"));
        f();
    }

    public void Q() {
        TgScMainAdapter tgScMainAdapter = this.h;
        if (tgScMainAdapter != null) {
            tgScMainAdapter.notifyDataSetChanged();
        }
    }

    public final void R(List<TgScMainBean> list) {
        this.h.setList(list);
        this.i.clear();
        this.i.addAll(list);
        K();
    }

    public final void S(int i) {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(i);
        tdzZtRequest.setType(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s1(tdzZtRequest).f(b()), new c());
    }

    public final void T(String str, String str2, LiveThemeBean liveThemeBean) {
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
                if (this.rvSc == null) {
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
                glide.r_.a.h.c.b(new f(liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.rvSc == null) {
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

    public final void U() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setType(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X2(tdzZtRequest).f(b()), new h());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        int i = this.g;
        if (i == 0) {
            this.editSearchSc.setHint("请输入素材名称/投稿人昵称搜索");
            return;
        }
        if (i == 1) {
            this.editSearchSc.setHint("请输入场景组名称/投稿人昵称搜索");
        } else if (i == 2) {
            this.editSearchSc.setHint("请输入场景名称/投稿人昵称搜索");
        } else {
            if (i != 3) {
                return;
            }
            this.editSearchSc.setHint("请输入挂件名称/投稿人昵称搜索");
        }
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvSc.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScMainAdapter tgScMainAdapter = new TgScMainAdapter(new ArrayList());
        this.h = tgScMainAdapter;
        tgScMainAdapter.b(this.g);
        this.h.c(true);
        this.rvSc.setAdapter(this.h);
        if (this.l) {
            this.h.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.iv_preview});
        } else {
            this.h.addChildClickViewIds(new int[]{R.id.rl_root_view, R.id.iv_preview, R.id.ll_user_head_name});
        }
        this.h.setOnItemChildClickListener(new a());
        this.editSearchSc.addTextChangedListener(new b());
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
        this.l = bundle.getBoolean("isSelShow", false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.k) {
            return;
        }
        U();
    }
}
