package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ForegroundAdapter;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.ForegroundBean;
import com.luxin.yichuang.bean.ForegroundPageBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.d.s0;
import glide.r_.a.p.a0;
import glide.w_.a.f.h_.l;
import glide.w_.a.f.h_.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgMaterialSearchActivity extends BaseActivity {

    @BindView(R.id.edit_search)
    public EditText editSearch;
    public MaterialAdapter h;
    public MaterialHotListBean.HotListBean j;
    public ForegroundAdapter k;
    public ForegroundBean.ForesDTO m;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    public int g = 1;
    public List<MaterialHotListBean.HotListBean> i = new ArrayList();
    public final List<ForegroundBean.ForesDTO> l = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0) {
                AddBgMaterialSearchActivity.this.T();
            } else {
                AddBgMaterialSearchActivity.this.recyclerView.getAdapter().getData().clear();
                AddBgMaterialSearchActivity.this.recyclerView.getAdapter().notifyDataSetChanged();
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
    public class b implements TextView.OnEditorActionListener {
        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            AddBgMaterialSearchActivity.this.T();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        /* JADX WARN: Type inference failed for: r8v15, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        /* JADX WARN: Type inference failed for: r8v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            boolean z = false;
            boolean z2 = true;
            if (id == 2131362668) {
                if (!glide.w_.a.b.b.n()) {
                    var r8 = AddBgMaterialSearchActivity.this;
                    r8.l();
                    LoginActivity.i0(r8, 3);
                    return;
                }
                MaterialHotListBean.HotListBean hotListBean = (MaterialHotListBean.HotListBean) AddBgMaterialSearchActivity.this.h.getData().get(i);
                int vip = hotListBean.getVip();
                if (vip != 1 ? vip != 2 ? vip != 3 ? vip != 4 ? vip != 5 ? vip != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A() : glide.w_.a.b.b.s()) {
                    z = true;
                }
                if (z) {
                    AddBgMaterialSearchActivity.this.U(hotListBean, true);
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
                var r82 = AddBgMaterialSearchActivity.this;
                r82.l();
                LoginActivity.i0(r82, 3);
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = (MaterialHotListBean.HotListBean) AddBgMaterialSearchActivity.this.h.getData().get(i);
            int vip2 = hotListBean2.getVip();
            if (vip2 != 1 ? !(vip2 != 2 ? vip2 != 3 ? vip2 != 4 ? vip2 != 5 ? vip2 != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A()) : !glide.w_.a.b.b.s()) {
                z2 = false;
            }
            if (z2) {
                AddBgMaterialSearchActivity.this.U(hotListBean2, false);
            } else {
                glide.r_.a.g.e.j(vip2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {
            public final /* synthetic */ ForegroundBean.ForesDTO a;

            public a(ForegroundBean.ForesDTO foresDTO) {
                this.a = foresDTO;
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (z) {
                    AddBgMaterialSearchActivity.this.V(this.a, true);
                } else {
                    glide.r_.a.g.e.j(0);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.r_.a.f.b {
            public final /* synthetic */ ForegroundBean.ForesDTO a;

            public b(ForegroundBean.ForesDTO foresDTO) {
                this.a = foresDTO;
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (z) {
                    AddBgMaterialSearchActivity.this.V(this.a, false);
                } else {
                    glide.r_.a.g.e.j(0);
                }
            }
        }

        public d() {
        }

        /* JADX WARN: Type inference failed for: r3v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ForegroundBean.ForesDTO foresDTO = (ForegroundBean.ForesDTO) AddBgMaterialSearchActivity.this.l.get(i);
            int id = view.getId();
            if (id == 2131362668) {
                if (!glide.w_.a.b.b.n()) {
                    var r3 = AddBgMaterialSearchActivity.this;
                    r3.l();
                    LoginActivity.i0(r3, 3);
                    return;
                } else if (foresDTO.getVip() == 1) {
                    glide.r_.a.h.c.b(new a(foresDTO));
                    return;
                } else {
                    AddBgMaterialSearchActivity.this.V(foresDTO, true);
                    return;
                }
            }
            if (id != 2131362795) {
                return;
            }
            if (!glide.w_.a.b.b.n()) {
                var r32 = AddBgMaterialSearchActivity.this;
                r32.l();
                LoginActivity.i0(r32, 3);
            } else if (foresDTO.getVip() == 1) {
                glide.r_.a.h.c.b(new b(foresDTO));
            } else {
                AddBgMaterialSearchActivity.this.V(foresDTO, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends l {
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
                int indexOf = AddBgMaterialSearchActivity.this.h.getData().indexOf(e.this.a);
                if (indexOf != -1 && indexOf != AddBgMaterialSearchActivity.this.h.getDownloadPosition()) {
                    AddBgMaterialSearchActivity.this.h.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                AddBgMaterialSearchActivity.this.h.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v14, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
            @Override // java.lang.Runnable
            public void run() {
                AddBgMaterialSearchActivity.this.h.setDownloadPosition(-1);
                if (new File(e.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    AddBgMaterialSearchActivity.this.h.notifyDataSetChanged();
                    if (glide.r_.a.n.c.g(e.this.a.getVideoUrl()) != null) {
                        glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                        bVar.b(1);
                        q.a.a.c.c().l(bVar);
                    }
                    var r0 = AddBgMaterialSearchActivity.this;
                    r0.l();
                    e eVar = e.this;
                    PreviewSceneActivity.L(r0, eVar.c, eVar.a.getForePic());
                    e eVar2 = e.this;
                    AddBgMaterialSearchActivity.this.S(eVar2.a);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AddBgMaterialSearchActivity.this.j.equals(e.this.a)) {
                    AddBgMaterialSearchActivity.this.j = null;
                }
                AddBgMaterialSearchActivity.this.h.setDownloadPosition(-1);
            }
        }

        public e(MaterialHotListBean.HotListBean hotListBean, String str, String str2) {
            this.a = hotListBean;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (AddBgMaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            AddBgMaterialSearchActivity.this.m().post(new b());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            AddBgMaterialSearchActivity addBgMaterialSearchActivity = AddBgMaterialSearchActivity.this;
            if (addBgMaterialSearchActivity.recyclerView == null) {
                return;
            }
            addBgMaterialSearchActivity.m().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddBgMaterialSearchActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddBgMaterialSearchActivity.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            AddBgMaterialSearchActivity.this.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends l {
        public final /* synthetic */ ForegroundBean.ForesDTO a;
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
                int indexOf = AddBgMaterialSearchActivity.this.k.getData().indexOf(glide.this.a);
                if (indexOf != -1 && indexOf != AddBgMaterialSearchActivity.this.k.getDownloadPosition()) {
                    AddBgMaterialSearchActivity.this.k.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                AddBgMaterialSearchActivity.this.k.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
            @Override // java.lang.Runnable
            public void run() {
                AddBgMaterialSearchActivity.this.k.setDownloadPosition(-1);
                if (new File(glide.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    if (glide.r_.a.n.c.g(glide.this.a.getFore_url()) != null) {
                        glide.r_.a.d.b bVar = new glide.r_.a.d.b();
                        bVar.b(1);
                        q.a.a.c.c().l(bVar);
                    }
                    var r0 = AddBgMaterialSearchActivity.this;
                    r0.l();
                    String fore_url = glide.this.a.getFore_url();
                    f fVar = glide.this;
                    ForegroundPreviewActivity.F(r0, fore_url, fVar.c, fVar.a.getName());
                    if (AddBgMaterialSearchActivity.this.m == null || !AddBgMaterialSearchActivity.this.m.equals(glide.this.a)) {
                        return;
                    }
                    AddBgMaterialSearchActivity.this.m = null;
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (AddBgMaterialSearchActivity.this.m.equals(glide.this.a)) {
                    AddBgMaterialSearchActivity.this.m = null;
                }
                AddBgMaterialSearchActivity.this.k.setDownloadPosition(-1);
            }
        }

        public f(ForegroundBean.ForesDTO foresDTO, String str, String str2) {
            this.a = foresDTO;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (AddBgMaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            AddBgMaterialSearchActivity.this.m().post(new b());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.AddBgMaterialSearchActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            AddBgMaterialSearchActivity addBgMaterialSearchActivity = AddBgMaterialSearchActivity.this;
            if (addBgMaterialSearchActivity.recyclerView == null) {
                return;
            }
            addBgMaterialSearchActivity.m().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            var r3 = AddBgMaterialSearchActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (AddBgMaterialSearchActivity.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            AddBgMaterialSearchActivity.this.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.HotListBean>>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.HotListBean>> baseObjectResponse) {
            if (AddBgMaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            List<MaterialHotListBean.HotListBean> data = baseObjectResponse.getData();
            if (data != null && !data.isEmpty()) {
                AddBgMaterialSearchActivity.this.i.clear();
                AddBgMaterialSearchActivity.this.i.addAll(data);
            }
            AddBgMaterialSearchActivity.this.h.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<ForegroundPageBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ForegroundPageBean> baseObjectResponse) {
            if (AddBgMaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            ForegroundPageBean data = baseObjectResponse.getData();
            AddBgMaterialSearchActivity.this.l.clear();
            AddBgMaterialSearchActivity.this.l.addAll(data.getList());
            AddBgMaterialSearchActivity.this.k.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void W(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) AddBgMaterialSearchActivity.class);
        intent.putExtra("searchType", i);
        context.startActivity(intent);
    }

    public final void R(String str) {
        MaterialSearchRequest materialSearchRequest = new MaterialSearchRequest();
        materialSearchRequest.setName(str);
        int i = this.g;
        if (i == 1) {
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                materialSearchRequest.setLiveType(1);
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l0(materialSearchRequest), new g());
        } else if (i == 2) {
            CommonRequest commonRequest = new CommonRequest();
            commonRequest.setPageSize(1000);
            commonRequest.setPageNum(1);
            commonRequest.setName(str);
            commonRequest.setFore_type_id(-2);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).v2(commonRequest).f(k()), new h());
        }
    }

    public final void S(MaterialHotListBean.HotListBean hotListBean) {
        glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
    }

    public final void T() {
        this.recyclerView.getAdapter().getData().clear();
        R(this.editSearch.getText().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(MaterialHotListBean.HotListBean hotListBean, boolean z) {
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
                l();
                PreviewSceneActivity.L(this, sb2, hotListBean.getForePic());
                return;
            }
            MaterialHotListBean.HotListBean hotListBean2 = this.j;
            if (hotListBean2 == null) {
                m.j().f();
                this.j = hotListBean;
                Y(str4, sb2, hotListBean);
                return;
            } else {
                if (hotListBean2.equals(hotListBean)) {
                    return;
                }
                m.j().f();
                this.j = hotListBean;
                Y(str4, sb2, hotListBean);
                return;
            }
        }
        AddBgBean g2 = glide.r_.a.n.c.g(hotListBean.getVideoUrl());
        if (g2 == null) {
            g2 = glide.r_.a.n.c.g(sb2);
        }
        int i = glide.r_.a.n.c.a;
        if (i == 3 || i == 4) {
            glide.r_.a.n.c.l.clear();
        }
        if (g2 != null) {
            glide.r_.a.n.c.l.remove(g2);
        } else {
            AddBgBean addBgBean = new AddBgBean();
            if (!TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
                addBgBean.setBgBeanJson(hotListBean.getBgBeanJson());
            }
            addBgBean.setForePath(hotListBean.getForePic());
            addBgBean.setAddBgOrQgLocalPath(sb2);
            addBgBean.setBgOrQgName(hotListBean.getName());
            addBgBean.setAddBgOrQgDownloadPath(hotListBean.getVideoUrl());
            addBgBean.setHotListBean(hotListBean);
            if (!glide.r_.a.n.c.a(addBgBean)) {
                return;
            }
        }
        q.a.a.c.c().l(new glide.r_.a.d.b());
        this.h.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(ForegroundBean.ForesDTO foresDTO, boolean z) {
        String[] split = foresDTO.getFore_url().split("\\.");
        String str = foresDTO.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("foreground");
        sb.append(str3);
        sb.append(str);
        String sb2 = sb.toString();
        String str4 = str2 + str3 + "foreground" + str3 + foresDTO.getName() + ".temp";
        File file = new File(sb2);
        boolean z2 = file.exists() && file.length() > 0;
        if (!z) {
            AddBgBean g2 = glide.r_.a.n.c.g(foresDTO.getFore_url());
            if (g2 == null) {
                g2 = glide.r_.a.n.c.g(sb2);
            }
            if (g2 != null) {
                glide.r_.a.n.c.l.remove(g2);
            } else {
                AddBgBean addBgBean = new AddBgBean();
                addBgBean.setAddBgOrQgLocalPath(sb2);
                addBgBean.setBgOrQgName(foresDTO.getName());
                addBgBean.setAddBgOrQgDownloadPath(foresDTO.getFore_url());
                if (!glide.r_.a.n.c.a(addBgBean)) {
                    return;
                }
            }
            q.a.a.c.c().l(new glide.r_.a.d.b());
            this.k.notifyDataSetChanged();
            return;
        }
        if (z2) {
            l();
            ForegroundPreviewActivity.F(this, foresDTO.getFore_url(), sb2, foresDTO.getName());
            return;
        }
        ForegroundBean.ForesDTO foresDTO2 = this.m;
        if (foresDTO2 == null) {
            m.j().f();
            this.m = foresDTO;
            X(str4, sb2, foresDTO);
        } else {
            if (foresDTO2.equals(foresDTO)) {
                return;
            }
            m.j().f();
            this.m = foresDTO;
            X(str4, sb2, foresDTO);
        }
    }

    public final void X(String str, String str2, ForegroundBean.ForesDTO foresDTO) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(foresDTO.getFore_url(), new f(foresDTO, str, str2));
    }

    public final void Y(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        m.j().s(file);
        m.j().r(hotListBean.getVideoUrl(), new e(hotListBean, str, str2));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_material_search;
    }

    @OnClick({2131364579, R.id.iv_search})
    public void onClick(View view) {
        if (view.getId() != 2131364579) {
            return;
        }
        finish();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        m.j().f();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.editSearch.addTextChangedListener(new a());
        this.editSearch.setOnEditorActionListener(new b());
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        int i = this.g;
        if (i == 1) {
            this.h = new MaterialAdapter(R.layout.item_scene_add_bg, this.i);
            this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            this.h.addChildClickViewIds(new int[]{R.id.iv_preview, R.id.iv_theme_scene_cover});
            this.h.setOnItemChildClickListener(new c());
            this.recyclerView.setAdapter(this.h);
            return;
        }
        if (i == 2) {
            ForegroundAdapter foregroundAdapter = new ForegroundAdapter(R.layout.item_scene_add_bg, this.l);
            this.k = foregroundAdapter;
            this.recyclerView.setAdapter(foregroundAdapter);
            this.k.addChildClickViewIds(new int[]{R.id.iv_preview, R.id.iv_theme_scene_cover});
            this.k.setOnItemChildClickListener(new d());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("searchType", 0);
    }
}
