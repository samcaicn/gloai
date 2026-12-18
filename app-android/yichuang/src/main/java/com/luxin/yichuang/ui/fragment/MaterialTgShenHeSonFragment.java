package com.luxin.yichuang.ui.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TgScShenHeAdapter;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.ui.act.LoginActivity;
import com.luxin.yichuang.ui.act.ScTgBuyActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTgShenHeSonFragment extends BaseFragment {

    @BindView(R.id.edit_search_sc)
    public EditText editSearchSc;
    public int g;
    public TgScShenHeAdapter h;
    public NoDataView j;
    public String k;
    public boolean m;

    @BindView(R.id.rv_sc)
    public RecyclerView rvSc;
    public final List<TgScMainBean> i = new ArrayList();
    public List<glide.r_.a.a.c> l = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.MaterialTgShenHeSonFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0105a implements glide.w_.a.i.b.a {
            public final /* synthetic */ TgScMainBean a;

            public C0105a(TgScMainBean tgScMainBean) {
                this.a = tgScMainBean;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                glide.r_.a.a.c cVar;
                Iterator it = MaterialTgShenHeSonFragment.this.l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        cVar = null;
                        break;
                    } else {
                        cVar = (glide.r_.a.a.c) it.next();
                        if (cVar.b() == this.a.getId()) {
                            break;
                        }
                    }
                }
                if (cVar != null) {
                    Iterator<String> it2 = cVar.d().iterator();
                    while (it2.hasNext()) {
                        glide.w_.a.m.e.e(it2.next());
                    }
                }
                MaterialTgShenHeSonFragment.this.l.remove(cVar);
                MaterialTgShenHeSonFragment.this.h.getData().remove(this.a);
                MaterialTgShenHeSonFragment.this.h.notifyDataSetChanged();
                glide.w_.a.m.b.f("删除成功");
                MaterialTgShenHeSonFragment materialTgShenHeSonFragment = MaterialTgShenHeSonFragment.this;
                materialTgShenHeSonFragment.J(materialTgShenHeSonFragment.k, glide.w_.a.m.f.a(MaterialTgShenHeSonFragment.this.l));
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                LoginActivity.i0(MaterialTgShenHeSonFragment.this.e(), 3);
                return;
            }
            TgScMainBean tgScMainBean = (TgScMainBean) MaterialTgShenHeSonFragment.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131362244) {
                ScTgBuyActivity.C0(MaterialTgShenHeSonFragment.this.e(), (int) tgScMainBean.getId(), tgScMainBean.getType(), tgScMainBean.getCover());
            } else {
                if (id != 2131364684) {
                    return;
                }
                TipPop tipPop = new TipPop(MaterialTgShenHeSonFragment.this.e());
                tipPop.l0("是否删除该素材？");
                tipPop.p0(new C0105a(tgScMainBean));
                tipPop.a0();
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
                MaterialTgShenHeSonFragment.this.h.setList(new ArrayList(MaterialTgShenHeSonFragment.this.i));
                if (MaterialTgShenHeSonFragment.this.j != null) {
                    MaterialTgShenHeSonFragment.this.j.setHint("暂无该类型投稿");
                    return;
                }
                return;
            }
            String obj = editable.toString();
            ArrayList arrayList = new ArrayList();
            for (TgScMainBean tgScMainBean : MaterialTgShenHeSonFragment.this.i) {
                if (!TextUtils.isEmpty(tgScMainBean.getName()) && tgScMainBean.getName().contains(obj)) {
                    arrayList.add(tgScMainBean);
                }
            }
            if (MaterialTgShenHeSonFragment.this.j != null) {
                MaterialTgShenHeSonFragment.this.j.setHint("暂无搜索到该类型投稿");
            }
            MaterialTgShenHeSonFragment.this.h.setList(arrayList);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
            MaterialTgShenHeSonFragment.this.H(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<glide.r_.a.a.c>> {
            public a(d dVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MaterialTgShenHeSonFragment.this.m) {
                    MaterialTgShenHeSonFragment materialTgShenHeSonFragment = MaterialTgShenHeSonFragment.this;
                    materialTgShenHeSonFragment.I(materialTgShenHeSonFragment.l);
                } else if (MaterialTgShenHeSonFragment.this.h != null) {
                    MaterialTgShenHeSonFragment.this.h.c(MaterialTgShenHeSonFragment.this.l);
                    MaterialTgShenHeSonFragment.this.h.notifyDataSetChanged();
                }
            }
        }

        public d() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            MaterialTgShenHeSonFragment.this.k = MaterialTgShenHeSonFragment.this.e().getExternalFilesDir("data_info") + File.separator + "shenhe.txt";
            String z = glide.w_.a.m.e.z(MaterialTgShenHeSonFragment.this.k);
            if (TextUtils.isEmpty(z)) {
                return;
            }
            List list = (List) glide.w_.a.m.f.c().fromJson(z, new a(this).getType());
            MaterialTgShenHeSonFragment.this.l.clear();
            MaterialTgShenHeSonFragment.this.l.addAll(list);
            MaterialTgShenHeSonFragment.this.c().post(new b());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public e(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.String] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            glide.w_.a.m.c.e(this.a);
            FileOutputStream fileOutputStream2 = null;
            fileOutputStream2 = null;
            fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(this.a), false);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileOutputStream.write(this.b.getBytes());
                var r1 = "写入txt成功";
                glide.w_.a.m.a.b("aaat", "写入txt成功");
                MaterialTgShenHeSonFragment.this.f();
                fileOutputStream.close();
                fileOutputStream2 = r1;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    fileOutputStream2 = fileOutputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialTgShenHeSonFragment.this.h.getData().clear();
                MaterialTgShenHeSonFragment.this.h.notifyDataSetChanged();
            }
        }

        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Iterator it = MaterialTgShenHeSonFragment.this.l.iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = ((glide.r_.a.a.c) it.next()).d().iterator();
                while (it2.hasNext()) {
                    glide.w_.a.m.e.e(it2.next());
                }
            }
            MaterialTgShenHeSonFragment.this.c().post(new a());
            MaterialTgShenHeSonFragment.this.l.clear();
            MaterialTgShenHeSonFragment materialTgShenHeSonFragment = MaterialTgShenHeSonFragment.this;
            materialTgShenHeSonFragment.J(materialTgShenHeSonFragment.k, glide.w_.a.m.f.a(new ArrayList()));
        }
    }

    public static MaterialTgShenHeSonFragment E(int i) {
        MaterialTgShenHeSonFragment materialTgShenHeSonFragment = new MaterialTgShenHeSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        materialTgShenHeSonFragment.setArguments(bundle);
        return materialTgShenHeSonFragment;
    }

    public static MaterialTgShenHeSonFragment F(int i) {
        MaterialTgShenHeSonFragment materialTgShenHeSonFragment = new MaterialTgShenHeSonFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("showType", i);
        bundle.putBoolean("isShenHeOk", true);
        materialTgShenHeSonFragment.setArguments(bundle);
        return materialTgShenHeSonFragment;
    }

    public final void C() {
        if (this.h.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            this.j = noDataView;
            noDataView.setIvNoDataImg(R.drawable.icon_sel_tg_sc, 80);
            this.j.setHint("暂无该类型投稿");
            this.j.setMarginTop(220);
            this.h.setEmptyView(this.j);
        }
    }

    public void D() {
        n("正在处理，请稍后...");
        new f().start();
    }

    public final void G() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setType(this.g);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h2(tdzZtRequest).f(b()), new c());
    }

    public final synchronized void H(List<TgScMainBean> list) {
        this.h.setList(list);
        this.i.clear();
        this.i.addAll(list);
        C();
    }

    public final synchronized void I(List<glide.r_.a.a.c> list) {
        ArrayList arrayList = new ArrayList();
        for (glide.r_.a.a.c cVar : list) {
            if (this.g == cVar.e()) {
                TgScMainBean tgScMainBean = new TgScMainBean();
                tgScMainBean.setId(cVar.b());
                tgScMainBean.setCover(cVar.a());
                tgScMainBean.setName(cVar.c());
                tgScMainBean.setType(cVar.e());
                arrayList.add(tgScMainBean);
            }
        }
        this.h.setList(arrayList);
        this.i.clear();
        this.i.addAll(arrayList);
        C();
    }

    public final void J(String str, String str2) {
        n("正在处理，请稍后...");
        new e(str, str2).start();
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_material_vip_tg_son;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.rvSc.setLayoutManager(new GridLayoutManager(e(), 3));
        TgScShenHeAdapter tgScShenHeAdapter = new TgScShenHeAdapter(new ArrayList());
        this.h = tgScShenHeAdapter;
        this.rvSc.setAdapter(tgScShenHeAdapter);
        if (this.m) {
            this.editSearchSc.setVisibility(8);
            this.h.b(true);
        }
        this.h.addChildClickViewIds(new int[]{R.id.fl_root_view, R.id.tv_del_shen_he});
        this.h.setOnItemChildClickListener(new a());
        this.editSearchSc.addTextChangedListener(new b());
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = bundle.getInt("showType");
        this.m = bundle.getBoolean("isShenHeOk", false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.m) {
            NoDataView noDataView = this.j;
            if (noDataView != null) {
                noDataView.setHint("暂无数据");
            }
        } else {
            G();
        }
        new d().start();
    }
}
