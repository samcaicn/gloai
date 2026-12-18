package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.MaterialAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.net.requestBean.MaterialSearchRequest;
import com.luxin.yichuang.net.requestBean.ServiceQRRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.ThemePermissionTipPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.ui.fragment.PendantDownLoadSonFragment;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.a0;
import glide.r_.a.p.z;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialSearchActivity extends BaseActivity {

    @BindView(R.id.edit_search)
    public EditText editSearch;

    @BindView(2131362137)
    public FrameLayout flAddFragment;
    public MaterialAdapter h;
    public MaterialHotListBean.HotListBean j;
    public LiveThemeAdapter k;
    public PendantDownLoadSonFragment m;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    public int g = 0;
    public List<MaterialHotListBean.HotListBean> i = new ArrayList();
    public final List<LiveThemeBean> l = new ArrayList();
    public int n = 0;
    public int o = 0;
    public final List<LiveThemeBean> p = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public a(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            MaterialSearchActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {

            /* renamed from: com.luxin.yichuang.ui.act.MaterialSearchActivity$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0054a implements z.f {
                public final /* synthetic */ TemplateEntity a;

                public C0054a(TemplateEntity templateEntity) {
                    this.a = templateEntity;
                }

                /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
                @Override // glide.r_.a.p.z.f
                public void a(HashMap<Object, String> hashMap) {
                    s.i().H(this.a);
                    var r2 = MaterialSearchActivity.this;
                    r2.l();
                    MaterialThemeActivity.U0(r2, b.this.a);
                }
            }

            public a() {
            }

            /* JADX WARN: Type inference failed for: r3v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (!z && !glide.w_.a.b.b.o()) {
                    q.a.a.c.c().l(new s0());
                    var r3 = MaterialSearchActivity.this;
                    r3.l();
                    MaterialThemeActivity.U0(r3, b.this.a);
                    return;
                }
                TemplateEntity f2 = new glide.r_.a.n.a().f(b.this.a, false);
                z.i(f2, new C0054a(f2));
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            }
        }

        /* renamed from: com.luxin.yichuang.ui.act.MaterialSearchActivity$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0055b implements z.f {
            public final /* synthetic */ TemplateEntity a;

            public C0055b(TemplateEntity templateEntity) {
                this.a = templateEntity;
            }

            /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                s.i().H(this.a);
                var r2 = MaterialSearchActivity.this;
                r2.l();
                MaterialThemeActivity.U0(r2, b.this.a);
                glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            }
        }

        public b(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialSearchActivity.this.k.notifyDataSetChanged();
            if (t.a().d(this.a.getId()) == null) {
                ThemeEntity themeEntity = new ThemeEntity();
                themeEntity.setThemeId(this.a.getId());
                themeEntity.setThemeName(this.a.getName());
                themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(this.a));
                t.a().b(themeEntity);
            }
            if (s.i().e() >= glide.w_.a.b.b.j) {
                glide.r_.a.h.c.b(new a());
            } else {
                TemplateEntity f2 = new glide.r_.a.n.a().f(this.a, false);
                z.i(f2, new C0055b(f2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<ServiceQRBean>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            MaterialSearchActivity.this.o();
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ServiceQRBean> baseObjectResponse) {
            MaterialSearchActivity.this.o();
            if (baseObjectResponse.getData() == null) {
                return;
            }
            MaterialSearchActivity.this.V(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            if (MaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            List<LiveThemeBean> data = baseObjectResponse.getData();
            if (data != null && !data.isEmpty()) {
                MaterialSearchActivity.this.l.clear();
                MaterialSearchActivity.this.l.addAll(data);
            }
            MaterialSearchActivity.this.k.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<MaterialHotListBean.HotListBean>>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<MaterialHotListBean.HotListBean>> baseObjectResponse) {
            if (MaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            List<MaterialHotListBean.HotListBean> data = baseObjectResponse.getData();
            if (data != null && !data.isEmpty()) {
                MaterialSearchActivity.this.i.clear();
                MaterialSearchActivity.this.i.addAll(data);
            }
            MaterialSearchActivity.this.h.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TextWatcher {
        public f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            MaterialSearchActivity.this.Z();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements TextView.OnEditorActionListener {
        public g() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            MaterialSearchActivity.this.Z();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.g.d
            public void c() {
                LiveThemeBean liveThemeBean = (LiveThemeBean) MaterialSearchActivity.this.k.getData().get(this.a);
                int vip = liveThemeBean.getVip();
                boolean z = true;
                if (vip == 1) {
                    if (glide.w_.a.b.b.s()) {
                        if (glide.w_.a.b.b.j().getTopicPermission() == 0) {
                            ServiceQRRequest serviceQRRequest = new ServiceQRRequest();
                            serviceQRRequest.setType(2);
                            MaterialSearchActivity.this.U(serviceQRRequest);
                            return;
                        }
                    }
                    z = false;
                } else if (vip != 2) {
                }
                if (z) {
                    MaterialSearchActivity.this.b0(liveThemeBean);
                } else {
                    glide.r_.a.g.e.j(vip);
                }
            }
        }

        public h() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                var r2 = MaterialSearchActivity.this;
                r2.l();
                LoginActivity.i0(r2, 3);
            } else {
                MaterialSearchActivity materialSearchActivity = MaterialSearchActivity.this;
                materialSearchActivity.l();
                new glide.w_.a.g.c(materialSearchActivity).b(new a(i), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.i_.a.a.a.g.d {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends glide.w_.a.g.e {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.g.d
            public void c() {
                MaterialHotListBean.HotListBean hotListBean = (MaterialHotListBean.HotListBean) MaterialSearchActivity.this.i.get(this.a);
                int vip = hotListBean.getVip();
                boolean z = true;
                if (vip != 1 ? !(vip != 2 ? vip != 3 ? vip != 4 ? vip != 5 ? vip != 6 || glide.w_.a.b.b.w() : glide.w_.a.b.b.t() : glide.w_.a.b.b.x() : glide.w_.a.b.b.y() : glide.w_.a.b.b.A()) : !glide.w_.a.b.b.s()) {
                    z = false;
                }
                if (z) {
                    MaterialSearchActivity.this.a0(hotListBean);
                } else {
                    glide.r_.a.g.e.j(vip);
                }
            }
        }

        public i() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.n()) {
                var r2 = MaterialSearchActivity.this;
                r2.l();
                LoginActivity.i0(r2, 3);
            } else {
                MaterialSearchActivity materialSearchActivity = MaterialSearchActivity.this;
                materialSearchActivity.l();
                new glide.w_.a.g.c(materialSearchActivity).b(new a(i), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {
        public final /* synthetic */ MaterialHotListBean.HotListBean a;
        public final /* synthetic */ BgBean b;

        public j(MaterialHotListBean.HotListBean hotListBean, BgBean bgBean) {
            this.a = hotListBean;
            this.b = bgBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialSearchActivity.this.h.setDownloadPosition(-1);
            q.a.a.c.c().l(new s0());
            MaterialSearchActivity.this.Y(this.a);
            if (!TextUtils.isEmpty(this.a.getBgBeanJson()) && this.b.getProductBeanList() != null && this.b.getProductBeanList().size() > 0) {
                for (BgBean.ProductBean productBean : this.b.getProductBeanList()) {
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
            if (MaterialSearchActivity.this.j == null || !MaterialSearchActivity.this.j.equals(this.a)) {
                return;
            }
            MaterialSearchActivity.this.j = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends glide.w_.a.f.h_.l {
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ MaterialHotListBean.HotListBean c;
        public final /* synthetic */ String e;

        public k(HashMap hashMap, String str, MaterialHotListBean.HotListBean hotListBean, String str2) {
            this.a = hashMap;
            this.b = str;
            this.c = hotListBean;
            this.e = str2;
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        public void onComplete() {
            MaterialSearchActivity.this.n++;
            String str = "（" + MaterialSearchActivity.this.n + "/" + MaterialSearchActivity.this.o + "）";
            MaterialSearchActivity.this.C("正在加载\n100%" + str);
            this.a.remove(this.b);
            if (this.a.size() > 0) {
                MaterialSearchActivity.this.S(this.c, this.a, (String) ((Map.Entry) this.a.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) this.a.entrySet().iterator().next()).getValue());
                return;
            }
            MaterialSearchActivity.this.o();
            MaterialHotListBean.HotListBean hotListBean = this.c;
            if (hotListBean != null) {
                MaterialSearchActivity.this.Y(hotListBean);
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(this.c.getBgBeanJson(), BgBean.class);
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
            q.a.a.c.c().l(new s0());
            glide.w_.a.m.b.f("场景下载成功!");
            var r0 = MaterialSearchActivity.this;
            r0.l();
            MaterialDetailsActivity.n0(r0, this.c.getId(), this.c.getName(), -12);
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            glide.w_.a.m.e.e(this.e);
            MaterialSearchActivity.this.o();
            glide.t_.a.f.b("onFail:" + th);
            var r3 = MaterialSearchActivity.this;
            r3.l();
            if (a0.a(r3)) {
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
            String str = "（" + (MaterialSearchActivity.this.n + 1) + "/" + MaterialSearchActivity.this.o + "）";
            MaterialSearchActivity materialSearchActivity = MaterialSearchActivity.this;
            materialSearchActivity.C("正在加载\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends glide.w_.a.f.h_.l {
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
                int indexOf = MaterialSearchActivity.this.h.getData().indexOf(l.this.a);
                if (indexOf != -1 && indexOf != MaterialSearchActivity.this.h.getDownloadPosition()) {
                    MaterialSearchActivity.this.h.setDownloadPosition(indexOf);
                    glide.w_.a.m.a.a("index:" + indexOf);
                }
                MaterialSearchActivity.this.h.setRingProgress(this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialSearchActivity.this.h.setDownloadPosition(-1);
                if (new File(l.this.c).exists()) {
                    q.a.a.c.c().l(new s0());
                    MaterialSearchActivity.this.h.notifyDataSetChanged();
                    l lVar = l.this;
                    MaterialSearchActivity.this.Y(lVar.a);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MaterialSearchActivity.this.j.equals(l.this.a)) {
                    MaterialSearchActivity.this.j = null;
                }
                MaterialSearchActivity.this.h.setDownloadPosition(-1);
            }
        }

        public l(MaterialHotListBean.HotListBean hotListBean, String str, String str2) {
            this.a = hotListBean;
            this.b = str;
            this.c = str2;
        }

        public void onComplete() {
            if (MaterialSearchActivity.this.recyclerView == null) {
                return;
            }
            glide.w_.a.m.e.A(this.b, this.c);
            MaterialSearchActivity.this.m().post(new b());
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            MaterialSearchActivity materialSearchActivity = MaterialSearchActivity.this;
            if (materialSearchActivity.recyclerView == null) {
                return;
            }
            materialSearchActivity.m().post(new c());
            glide.t_.a.f.b("onFail:" + th);
            var r3 = MaterialSearchActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (MaterialSearchActivity.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            MaterialSearchActivity.this.m().post(new a((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            MaterialSearchActivity.this.o();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            LiveThemeBean data = baseObjectResponse.getData();
            if (!MaterialSearchActivity.this.p.contains(data)) {
                MaterialSearchActivity.this.p.add(data);
            }
            MaterialSearchActivity.this.T(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.MaterialSearchActivity$n$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0056a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0056a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    n nVar = n.this;
                    MaterialSearchActivity.this.d0(this.a, this.b, nVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0056a(str, str2)).start();
            }
        }

        public n(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialSearchActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = MaterialSearchActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void S(MaterialHotListBean.HotListBean hotListBean, HashMap<String, String> hashMap, String str, String str2) {
        File file = new File(str2);
        if (file.exists() && file.length() > 0) {
            hashMap.remove(str);
            if (hashMap.size() > 0) {
                S(hotListBean, hashMap, hashMap.entrySet().iterator().next().getKey(), hashMap.entrySet().iterator().next().getValue());
                return;
            }
            this.n++;
            C("正在加载\n100%" + ("（" + this.n + "/" + this.o + "）"));
            o();
            if (hotListBean != null) {
                Y(hotListBean);
                BgBean bgBean = (BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class);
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
            q.a.a.c.c().l(new s0());
            glide.w_.a.m.b.f("场景下载成功!");
            l();
            MaterialDetailsActivity.n0(this, hotListBean.getId(), hotListBean.getName(), -12);
            return;
        }
        glide.w_.a.m.c.e(str2);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str, new k(hashMap, str, hotListBean, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            MaterialThemeActivity.U0(this, liveThemeBean);
            finish();
        } else {
            l();
            new glide.w_.a.g.c(this).b(new n(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    public void U(ServiceQRRequest serviceQRRequest) {
        B();
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).z(serviceQRRequest), new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void V(ServiceQRBean serviceQRBean) {
        l();
        ThemePermissionTipPop themePermissionTipPop = new ThemePermissionTipPop(this);
        themePermissionTipPop.h0(serviceQRBean);
        themePermissionTipPop.a0();
    }

    public final void W(String str) {
        MaterialSearchRequest materialSearchRequest = new MaterialSearchRequest();
        materialSearchRequest.setName(str);
        int i2 = this.g;
        if (i2 == 0) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).n(materialSearchRequest), new d());
        } else if (i2 == 1) {
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                materialSearchRequest.setLiveType(1);
            }
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l0(materialSearchRequest), new e());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void X(MaterialHotListBean.HotListBean hotListBean) {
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
        BgBean bgBean = (BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class);
        HashMap hashMap = new HashMap();
        hashMap.put(bgBean.getDownloadUrl(), sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
        bgBean.setBgPath(sb2 + glide.w_.a.m.c.q(bgBean.getDownloadUrl()));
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
        this.n = 0;
        this.o = hashMap.size();
        hotListBean.setBgBeanJson(glide.w_.a.m.f.a(bgBean));
        y(200);
        if (hashMap.size() > 0) {
            S(hotListBean, hashMap, (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getKey(), (String) ((Map.Entry) hashMap.entrySet().iterator().next()).getValue());
            return;
        }
        this.n++;
        C("正在加载\n100%" + ("（" + this.n + "/" + this.o + "）"));
        o();
        m().post(new j(hotListBean, bgBean));
    }

    public final void Y(MaterialHotListBean.HotListBean hotListBean) {
        DownloadedSceneEntity a2 = glide.r_.a.n.g.f.b().a(hotListBean.getId());
        if (a2 == null) {
            glide.r_.a.n.g.f.b().c(new DownloadedSceneEntity(null, hotListBean.getId(), hotListBean.getName(), hotListBean.getPicUrl(), hotListBean.getPicUrlTwo(), hotListBean.getVideoUrl(), hotListBean.getVip(), hotListBean.getIsHot(), hotListBean.getTips(), hotListBean.getSketchUrl(), hotListBean.getFileSize(), hotListBean.getType(), hotListBean.getRemark(), hotListBean.getForePic(), hotListBean.getMaterialTypeId(), hotListBean.getLiveType(), hotListBean.getBgBeanJson()));
        } else {
            a2.setBgBeanJson(hotListBean.getBgBeanJson());
            glide.r_.a.n.g.f.b().f(a2);
        }
    }

    public final void Z() {
        String obj = this.editSearch.getText().toString();
        if (this.g == 2) {
            PendantDownLoadSonFragment pendantDownLoadSonFragment = this.m;
            if (pendantDownLoadSonFragment != null) {
                pendantDownLoadSonFragment.F(obj);
                return;
            }
            return;
        }
        this.recyclerView.getAdapter().getData().clear();
        if (TextUtils.isEmpty(obj)) {
            this.recyclerView.getAdapter().notifyDataSetChanged();
        } else {
            W(this.editSearch.getText().toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(MaterialHotListBean.HotListBean hotListBean) {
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
        if (d2) {
            l();
            MaterialDetailsActivity.n0(this, hotListBean.getId(), hotListBean.getName(), -12);
            finish();
        } else {
            if (TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
                MaterialHotListBean.HotListBean hotListBean2 = this.j;
                if (hotListBean2 == null) {
                    glide.w_.a.f.h_.m.j().f();
                    this.j = hotListBean;
                    c0(str4, sb2, hotListBean);
                    return;
                } else {
                    if (hotListBean2.equals(hotListBean)) {
                        return;
                    }
                    glide.w_.a.f.h_.m.j().f();
                    this.j = hotListBean;
                    c0(str4, sb2, hotListBean);
                    return;
                }
            }
            X(hotListBean);
        }
    }

    public final void b0(LiveThemeBean liveThemeBean) {
        LiveThemeBean liveThemeBean2;
        Iterator<LiveThemeBean> it = this.p.iterator();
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
            B();
            TdzZtRequest tdzZtRequest = new TdzZtRequest();
            tdzZtRequest.setId(liveThemeBean.getId());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).n0(tdzZtRequest).f(k()), new m());
            return;
        }
        T(liveThemeBean2);
    }

    public final void c0(String str, String str2, MaterialHotListBean.HotListBean hotListBean) {
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(hotListBean.getVideoUrl(), new l(hotListBean, str, str2));
    }

    public final void d0(String str, String str2, LiveThemeBean liveThemeBean) {
        if (!glide.w_.a.m.e.q(str)) {
            return;
        }
        y(200);
        C("场景组解压中，当前进度：0%");
        Timer timer = null;
        try {
            n.a.a.a.c cVar = new n.a.a.a.c(str);
            cVar.j("UTF-8");
            Timer timer2 = new Timer();
            try {
                timer2.schedule(new a(cVar), 0L, 500L);
                cVar.f(str2);
                timer2.cancel();
                if (this.recyclerView == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                m().post(new b(liveThemeBean));
            } catch (Exception e2) {
                e = e2;
                timer = timer2;
                e.printStackTrace();
                if (this.recyclerView == null) {
                    return;
                }
                if (timer != null) {
                    timer.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                o();
                glide.w_.a.m.e.e(str2);
            }
        } catch (Exception e3) {
            e = e3;
        }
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
        glide.w_.a.f.h_.m.j().f();
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.editSearch.addTextChangedListener(new f());
        this.editSearch.setOnEditorActionListener(new g());
        if (this.g == 2) {
            this.flAddFragment.setVisibility(0);
            this.recyclerView.setVisibility(8);
            this.m = PendantDownLoadSonFragment.E(-2, false);
            getSupportFragmentManager().beginTransaction().add(2131362137, this.m).commit();
            this.m.F("");
        } else {
            this.flAddFragment.setVisibility(8);
            this.recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        int i2 = this.g;
        if (i2 == 0) {
            LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_centre, this.l);
            this.k = liveThemeAdapter;
            this.recyclerView.setAdapter(liveThemeAdapter);
            l();
            this.k.setEmptyView(new NoDataView(this));
            this.k.setOnItemClickListener(new h());
            return;
        }
        if (i2 == 1) {
            MaterialAdapter materialAdapter = new MaterialAdapter(R.layout.item_scene_centre, this.i);
            this.h = materialAdapter;
            this.recyclerView.setAdapter(materialAdapter);
            l();
            this.h.setEmptyView(new NoDataView(this));
            this.h.setOnItemClickListener(new i());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("searchType", 0);
    }
}
