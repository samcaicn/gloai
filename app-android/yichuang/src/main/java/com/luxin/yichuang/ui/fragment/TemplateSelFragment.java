package com.luxin.yichuang.ui.fragment;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TemplateAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.pop.DaoRuHelpTipPop;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.luxin.yichuang.pop.TemplateMorePopNew;
import com.luxin.yichuang.recy.RecycleItemTouchHelper2;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.ui.act.AddThemeBgActivity;
import com.luxin.yichuang.ui.act.CjSelActivity;
import com.luxin.yichuang.ui.act.HelpPlayActivity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.ui.act.ScTgSelActivity;
import com.luxin.yichuang.ui.act.ShootSelSceneActivity;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.e0;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateSelFragment extends BaseFragment {

    @BindView(R.id.edit_search_me_zt)
    public EditText editSearch;
    public TemplateAdapter g;
    public TemplateMorePopNew h;
    public LiveThemeBean j;
    public q k;

    @BindView(R.id.ll_search_me_zt)
    public LinearLayout llSearch;
    public int n;
    public int o;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    public boolean i = true;
    public final List<LiveThemeBean> l = new ArrayList();
    public final List<TemplateEntity> m = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends glide.w_.a.g.e {

        /* renamed from: com.luxin.yichuang.ui.fragment.TemplateSelFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0121a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.fragment.TemplateSelFragment$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0122a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0122a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    TemplateSelFragment templateSelFragment = TemplateSelFragment.this;
                    templateSelFragment.i0(this.a, this.b, templateSelFragment.j);
                }
            }

            public C0121a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0122a(str, str2)).start();
            }
        }

        public a() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(TemplateSelFragment.this.e());
            downloadThemeScenePop.z0(TemplateSelFragment.this.j);
            downloadThemeScenePop.y0(new C0121a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public b(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            TemplateSelFragment.this.n("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements z.f {
        public final /* synthetic */ TemplateEntity a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TemplateSelFragment.this.k != null) {
                    TemplateSelFragment.this.k.b();
                }
            }
        }

        public c(TemplateEntity templateEntity) {
            this.a = templateEntity;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            s.i().H(this.a);
            glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
            TemplateSelFragment.this.c().post(new a());
            glide.w_.a.m.i.j("is_add_sl_zt", true);
            TemplateSelFragment.this.j = null;
            TemplateSelFragment.this.d0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ int b;
        public final /* synthetic */ InputMarqueeDialog c;
        public final /* synthetic */ int d;

        public d(TemplateEntity templateEntity, int i, InputMarqueeDialog inputMarqueeDialog, int i2) {
            this.a = templateEntity;
            this.b = i;
            this.c = inputMarqueeDialog;
            this.d = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TemplateEntity B = s.i().B(this.a.getId());
            if (this.b == 0) {
                String a = this.c.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("场景组名不能为空");
                    return;
                }
                if (!(true ^ a.equals(this.a.getTemplateName()))) {
                    glide.w_.a.m.b.f("场景组名未修改");
                    return;
                }
                List<TemplateEntity> m = s.i().m();
                if (m != null) {
                    Iterator<TemplateEntity> it = m.iterator();
                    while (it.hasNext()) {
                        if (it.next().getTemplateName().equals(a)) {
                            glide.w_.a.m.b.f("该场景组名已经存在");
                            return;
                        }
                    }
                }
                B.setTemplateName(a);
                s.i().H(B);
            } else {
                int i = 0;
                boolean z = this.d != this.c.c();
                if (!glide.w_.a.m.i.a("is_add_sl_zt") && TemplateSelFragment.this.j != null) {
                    z = this.d - 1 != this.c.c();
                }
                if (!z) {
                    this.c.dismiss();
                    return;
                }
                glide.w_.a.m.b.f("位置调整成功");
                List<TemplateEntity> m2 = s.i().m();
                m2.remove(B);
                m2.add(this.c.c(), B);
                while (i < m2.size()) {
                    TemplateEntity templateEntity = m2.get(i);
                    i++;
                    templateEntity.setTemplateOrder(i);
                }
                s.i().l(m2);
            }
            TemplateSelFragment.this.d0();
            this.c.dismiss();
            if (TemplateSelFragment.this.h != null) {
                TemplateSelFragment.this.h.f();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ List b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(e eVar) {
            }
        }

        public e(int i, List list) {
            this.a = i;
            this.b = list;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            TemplateEntity templateEntity = (TemplateEntity) TemplateSelFragment.this.m.get(this.a);
            this.b.remove(templateEntity);
            for (BgBean bgBean : (List) glide.w_.a.m.f.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType())) {
                if (glide.r_.a.n.c.m(bgBean.getBgPath())) {
                    glide.w_.a.m.e.e(bgBean.getBgPath());
                }
                for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                    if (glide.r_.a.n.c.m(productBean.getProductPath())) {
                        glide.w_.a.m.e.e(productBean.getProductPath());
                    }
                }
            }
            int i = 0;
            boolean templateIsSel = glide.w_.a.b.c.i().h(LmZbActivity.class) != null ? templateEntity.getTemplateIsSel() : false;
            s.i().g(templateEntity);
            if (this.b.size() > 0) {
                while (i < this.b.size()) {
                    TemplateEntity templateEntity2 = (TemplateEntity) this.b.get(i);
                    glide.w_.a.m.a.c("changeTemplateEntity:" + templateEntity2.getTemplateName() + "-" + templateEntity2.getTemplateIsSel());
                    if (templateIsSel && i == 0 && glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                        templateEntity2.setTemplateIsSel(true);
                    }
                    i++;
                    templateEntity2.setTemplateOrder(i);
                }
                s.i().l(this.b);
            } else {
                new glide.r_.a.n.a().a(templateIsSel);
                s.i().r();
                glide.w_.a.b.c.i().h(LmZbActivity.class);
                glide.w_.a.m.b.f("已经为您重新添加默认场景组~");
            }
            TemplateSelFragment.this.d0();
            if (TemplateSelFragment.this.h != null) {
                TemplateSelFragment.this.h.f();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            TemplateSelFragment.this.j = baseObjectResponse.getData();
            glide.w_.a.m.a.b("aaae", "topicOne");
            if (TemplateSelFragment.this.k != null) {
                TemplateSelFragment.this.k.a();
            }
            TemplateSelFragment.this.d0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends Thread {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(g gVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public final /* synthetic */ List a;

            public b(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TemplateSelFragment.this.editSearch == null) {
                    return;
                }
                if (!glide.w_.a.m.i.a("is_add_sl_zt") && TemplateSelFragment.this.j != null) {
                    TemplateEntity templateEntity = new TemplateEntity();
                    templateEntity.setId(-1L);
                    templateEntity.setTemplateName(TemplateSelFragment.this.j.getName());
                    ArrayList arrayList = new ArrayList();
                    for (MaterialHotListBean.HotListBean hotListBean : TemplateSelFragment.this.j.getList()) {
                        BgBean bgBean = new BgBean();
                        bgBean.setBgPath(hotListBean.getPicUrl());
                        arrayList.add(bgBean);
                    }
                    templateEntity.setBgBeanJson(glide.w_.a.m.f.a(arrayList));
                    this.a.add(0, templateEntity);
                }
                TemplateSelFragment.this.m.clear();
                TemplateSelFragment.this.m.addAll(this.a);
                TemplateSelFragment.this.f0();
            }
        }

        public g() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:71:0x0146, code lost:
        
            if (r7.getTemplateIsSel() != false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0159, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0157, code lost:
        
            if (r7.getTemplateIsSel() != false) goto L57;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 497
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.TemplateSelFragment.g.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            TemplateSelFragment.this.l.clear();
            TemplateSelFragment.this.l.addAll(baseObjectResponse.getData());
            if (TemplateSelFragment.this.g != null) {
                TemplateSelFragment.this.g.c(TemplateSelFragment.this.l);
                TemplateSelFragment.this.g.notifyDataSetChanged();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public final /* synthetic */ List d;

        public i(List list) {
            this.d = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            this.d.addAll(baseObjectResponse.getData());
            if (TemplateSelFragment.this.g != null) {
                TemplateSelFragment.this.g.b(this.d);
                TemplateSelFragment.this.g.notifyDataSetChanged();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements TextWatcher {
        public j() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TemplateSelFragment.this.f0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements TemplateMorePopNew.y {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
                if (TemplateSelFragment.this.h == null) {
                    return;
                }
                TemplateSelFragment.this.l.clear();
                TemplateSelFragment.this.l.addAll(baseObjectResponse.getData());
                TemplateSelFragment.this.h.G0(TemplateSelFragment.this.l);
                if (TemplateSelFragment.this.g != null) {
                    TemplateSelFragment.this.g.c(TemplateSelFragment.this.l);
                    TemplateSelFragment.this.g.notifyDataSetChanged();
                }
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public k() {
        }

        @Override // com.luxin.yichuang.pop.TemplateMorePopNew.y
        public void a() {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U2().f(TemplateSelFragment.this.b()), new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(l lVar) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.w_.a.i.b.a {
            public final /* synthetic */ long a;

            public b(long j) {
                this.a = j;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                ScTgSelActivity.R(TemplateSelFragment.this.e(), "不可分享", this.a);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c extends glide.w_.a.g.e {
            public c() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                TemplateSelFragment.this.Y();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d extends glide.w_.a.g.e {
            public final /* synthetic */ long a;

            public d(long j) {
                this.a = j;
            }

            @Override // glide.w_.a.g.d
            public void c() {
                CjSelActivity.W(TemplateSelFragment.this.e(), this.a);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class e extends glide.w_.a.g.e {
            public e() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                TemplateSelFragment.this.Y();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class f extends glide.w_.a.g.e {
            public f() {
            }

            @Override // glide.w_.a.g.d
            public void c() {
                LmZbActivity.m6(TemplateSelFragment.this.e());
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class g implements TemplateMorePopNew.x {
            public final /* synthetic */ TemplateEntity a;
            public final /* synthetic */ int b;

            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class a extends glide.w_.a.g.e {
                public a() {
                }

                @Override // glide.w_.a.g.d
                public void c() {
                    LmZbActivity.s6(TemplateSelFragment.this.e());
                }
            }

            public g(TemplateEntity templateEntity, int i) {
                this.a = templateEntity;
                this.b = i;
            }

            @Override // com.luxin.yichuang.pop.TemplateMorePopNew.x
            public void a(String str) {
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case 690244:
                        if (str.equals("删除")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 727753:
                        if (str.equals("复制")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 814397:
                        if (str.equals("排序")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 824820:
                        if (str.equals("改名")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1045307:
                        if (str.equals("编辑")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        if (this.a.getIsShootScene() && TextUtils.equals("魔拍专用场景组", this.a.getTemplateName())) {
                            glide.w_.a.m.b.f("该场景组为拍同款专用场景组，不允许删除");
                            return;
                        } else {
                            TemplateSelFragment.this.X(this.a);
                            return;
                        }
                    case 1:
                        TemplateSelFragment.this.d0();
                        return;
                    case 2:
                        TemplateSelFragment.this.e0(this.a, 1);
                        return;
                    case 3:
                        if (this.a.getIsShootScene()) {
                            glide.w_.a.m.b.f("该场景组为拍同款专用场景组，不允许修改名称");
                            return;
                        } else {
                            TemplateSelFragment.this.e0(this.a, 0);
                            return;
                        }
                    case 4:
                        if (glide.w_.a.b.c.i().h(ShootSelSceneActivity.class) != null && glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
                            for (TemplateEntity templateEntity : s.i().x()) {
                                templateEntity.setTemplateIsSel(false);
                                s.i().H(templateEntity);
                            }
                            this.a.setTemplateIsSel(true);
                            glide.w_.a.m.i.k("template_quit_sel_bg_index", this.b);
                            glide.w_.a.m.i.l("template_quit_sel_id", this.a.getId().longValue());
                            glide.w_.a.m.a.b("aaat", "clickTemplateEntity.getServiceId():" + this.a.getServiceId());
                            s.i().H(this.a);
                        }
                        new glide.w_.a.g.c(TemplateSelFragment.this.e()).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
                        return;
                    default:
                        return;
                }
            }
        }

        public l() {
        }

        /* JADX WARN: Removed duplicated region for block: B:88:0x01f2  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0222  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter r8, @androidx.annotation.NonNull android.view.View r9, int r10) {
            /*
                Method dump skipped, instructions count: 734
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.TemplateSelFragment.l.a(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements RecycleItemTouchHelper2.a {
        public m() {
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void a(int i, int i2) {
            glide.w_.a.m.a.b("aaat", "onMove_fromPosition:" + i + ",toPosition:" + i2);
            if (TemplateSelFragment.this.j == null || !(i == 0 || i2 == 0)) {
                TemplateSelFragment.this.o = i2;
                TemplateSelFragment.this.g.notifyItemMoved(i, i2);
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "onEnd_mRvFromPosition:" + TemplateSelFragment.this.n + ",mRvToPosition:" + TemplateSelFragment.this.o);
            if (TemplateSelFragment.this.j == null || !(TemplateSelFragment.this.n == 0 || TemplateSelFragment.this.o == 0)) {
                if (TemplateSelFragment.this.n != TemplateSelFragment.this.o) {
                    TemplateEntity templateEntity = (TemplateEntity) TemplateSelFragment.this.g.getItem(TemplateSelFragment.this.n);
                    List<TemplateEntity> m = s.i().m();
                    m.remove(templateEntity);
                    if (TemplateSelFragment.this.j != null) {
                        m.add(TemplateSelFragment.this.o - 1, templateEntity);
                    } else {
                        m.add(TemplateSelFragment.this.o, templateEntity);
                    }
                    int i = 0;
                    while (i < m.size()) {
                        TemplateEntity templateEntity2 = m.get(i);
                        i++;
                        templateEntity2.setTemplateOrder(i);
                    }
                    s.i().l(m);
                    TemplateSelFragment.this.d0();
                }
                if (viewHolder != null) {
                    viewHolder.itemView.setScaleX(1.0f);
                    viewHolder.itemView.setScaleY(1.0f);
                }
            }
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public void c(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder != null) {
                e0.a(TemplateSelFragment.this.e(), 90);
                viewHolder.itemView.setScaleX(1.05f);
                viewHolder.itemView.setScaleY(1.05f);
                TemplateSelFragment.this.n = viewHolder.getAdapterPosition();
                TemplateSelFragment templateSelFragment = TemplateSelFragment.this;
                templateSelFragment.o = templateSelFragment.n;
            }
            glide.w_.a.m.a.b("aaat", "onSelectedChanged_mRvFromPosition:" + TemplateSelFragment.this.n + ",mRvToPosition:" + TemplateSelFragment.this.o);
        }

        @Override // com.luxin.yichuang.recy.RecycleItemTouchHelper2.a
        public int d(RecyclerView.ViewHolder viewHolder) {
            glide.w_.a.m.a.b("aaat", "MyMovementFlags");
            if (!TextUtils.isEmpty(TemplateSelFragment.this.editSearch.getText().toString())) {
                return 0;
            }
            if (TemplateSelFragment.this.j == null || viewHolder == null || viewHolder.getAdapterPosition() != 0) {
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }
            return 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends glide.w_.a.g.e {
        public n() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            LmZbActivity.m6(TemplateSelFragment.this.e());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.w_.a.i.b.a {
        public o() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            HelpPlayActivity.a0(TemplateSelFragment.this.e(), "http://ycxj.kaolamobi.com/yc/course/Importexportmaterial.mp4", "一键导入场景组 免搭建 教程");
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements glide.r_.a.f.b {
        public final /* synthetic */ int a;

        public p(int i) {
            this.a = i;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (!z && !glide.w_.a.b.b.o()) {
                glide.r_.a.g.e.m();
                return;
            }
            TemplateEntity templateEntity = new TemplateEntity();
            templateEntity.setIsYanBo(true);
            String W = TemplateSelFragment.this.W(this.a);
            glide.w_.a.m.a.b("aaat", "name:" + W);
            templateEntity.setTemplateName(W);
            glide.w_.a.h.c.c(true, false, true);
            glide.w_.a.h.c.d = 100;
            glide.r_.a.n.c.n(1);
            AddThemeBgActivity.n0(TemplateSelFragment.this.e(), templateEntity);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface q {
        void a();

        void b();
    }

    public static TemplateSelFragment c0() {
        return new TemplateSelFragment();
    }

    public final String W(int i2) {
        boolean z;
        int i3 = i2 + 1;
        String str = "新建场景组" + i3;
        Iterator<TemplateEntity> it = s.i().m().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(str, it.next().getTemplateName())) {
                z = true;
                break;
            }
        }
        return z ? W(i3 + 1) : str;
    }

    public final void X(TemplateEntity templateEntity) {
        Iterator<TemplateEntity> it = this.m.iterator();
        boolean z = false;
        int i2 = 0;
        while (it.hasNext() && !it.next().equals(templateEntity)) {
            i2++;
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateEntity templateEntity2 : this.m) {
            if (templateEntity2.getId() != null && templateEntity2.getId().longValue() != -1) {
                arrayList.add(templateEntity2);
                if (!templateEntity2.getIsHide()) {
                    z = true;
                }
            }
        }
        if (!z) {
            glide.w_.a.m.b.f("请保留一个场景组可用！");
            return;
        }
        TipPop tipPop = new TipPop(e());
        tipPop.l0("场景组删除后将不能恢复，是否需要删除？");
        tipPop.i0("同意");
        tipPop.j0("不同意");
        tipPop.p0(new e(i2, arrayList));
        tipPop.a0();
    }

    public void Y() {
        LiveThemeBean liveThemeBean = this.j;
        if (liveThemeBean == null || glide.r_.a.n.c.t(liveThemeBean)) {
            return;
        }
        new glide.w_.a.g.c(e()).b(new a(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    public void Z() {
        TemplateEntity templateEntity = (TemplateEntity) this.g.getData().get(1);
        TemplateEntity B = s.i().B(templateEntity.getId());
        if (B != null) {
            templateEntity = B;
        }
        if (glide.w_.a.b.c.i().h(ShootSelSceneActivity.class) == null || glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            return;
        }
        for (TemplateEntity templateEntity2 : s.i().x()) {
            templateEntity2.setTemplateIsSel(false);
            s.i().H(templateEntity2);
        }
        templateEntity.setTemplateIsSel(true);
        s.i().H(templateEntity);
        new glide.w_.a.g.c(e()).b(new n(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA");
    }

    public final void a0() {
        if (this.g != null) {
            return;
        }
        this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.g = new TemplateAdapter(new ArrayList(), R.layout.item_template2);
        this.h = new TemplateMorePopNew(e());
        this.g.c(this.l);
        this.h.H0(new k());
        d0();
        this.g.addChildClickViewIds(new int[]{R.id.fl_add, R.id.ll_bg_list, R.id.fl_frame, 2131363080, R.id.tv_template_edit, R.id.iv_edite, R.id.iv_zt_share});
        this.g.setOnItemChildClickListener(new l());
        this.recyclerView.setAdapter(this.g);
        b0();
    }

    public final void b0() {
        new ItemTouchHelper(new RecycleItemTouchHelper2(new m())).attachToRecyclerView(this.recyclerView);
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_template_sel;
    }

    public synchronized void d0() {
        glide.w_.a.m.a.b("aaat", "refreshTemplate");
        new g().start();
    }

    public final void e0(TemplateEntity templateEntity, int i2) {
        Iterator<TemplateEntity> it = this.m.iterator();
        int i3 = 0;
        while (it.hasNext() && !it.next().equals(templateEntity)) {
            i3++;
        }
        InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(e());
        inputMarqueeDialog.h(new d(templateEntity, i2, inputMarqueeDialog, i3));
        inputMarqueeDialog.show();
        inputMarqueeDialog.s("改名字");
        inputMarqueeDialog.m(templateEntity.getTemplateName());
        inputMarqueeDialog.k("请输入场景组名称");
        inputMarqueeDialog.j();
        inputMarqueeDialog.r(i3 + 1, this.m.size());
        if (!glide.w_.a.m.i.a("is_add_sl_zt") && this.j != null) {
            inputMarqueeDialog.r(i3, this.m.size() - 1);
        }
        inputMarqueeDialog.e(i2);
    }

    public final void f0() {
        EditText editText = this.editSearch;
        if (editText == null) {
            return;
        }
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.g.setList(new ArrayList(this.m));
            this.g.d(new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 1;
        for (TemplateEntity templateEntity : this.m) {
            if (templateEntity.getId() != null && templateEntity.getId().longValue() != -1) {
                String templateName = templateEntity.getTemplateName();
                if (!TextUtils.isEmpty(templateName) && templateName.contains(obj)) {
                    arrayList2.add(templateEntity);
                    arrayList.add(Integer.valueOf(i2));
                }
                i2++;
            }
        }
        this.g.d(arrayList);
        this.g.setList(arrayList2);
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        if (!glide.w_.a.m.i.a("is_add_sl_zt")) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).I0().f(b()), new f());
            return;
        }
        q qVar = this.k;
        if (qVar != null) {
            qVar.b();
        }
    }

    public void g0(q qVar) {
        this.k = qVar;
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        a0();
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U2().f(b()), new h());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w0().f(b()), new i(new ArrayList()));
        this.editSearch.addTextChangedListener(new j());
    }

    public void h0() {
        int e2 = (int) s.i().e();
        if (e2 >= glide.w_.a.b.b.j) {
            glide.r_.a.h.c.b(new p(e2));
            return;
        }
        TemplateEntity templateEntity = new TemplateEntity();
        templateEntity.setIsYanBo(true);
        templateEntity.setTemplateName(W(e2));
        glide.w_.a.h.c.c(true, false, true);
        glide.w_.a.h.c.d = 100;
        glide.r_.a.n.c.n(1);
        AddThemeBgActivity.n0(e(), templateEntity);
    }

    public final void i0(String str, String str2, LiveThemeBean liveThemeBean) {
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
                timer.schedule(new b(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.recyclerView == null) {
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
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                TemplateEntity f2 = new glide.r_.a.n.a().f(liveThemeBean, false);
                z.i(f2, new c(f2));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.recyclerView == null) {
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

    @OnClick({R.id.ll_add_new_cjz, R.id.ll_dr_cjz})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362945) {
            h0();
        } else {
            if (id != 2131363113) {
                return;
            }
            DaoRuHelpTipPop daoRuHelpTipPop = new DaoRuHelpTipPop(e());
            daoRuHelpTipPop.e0(new o());
            daoRuHelpTipPop.a0();
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.h.c.a();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        d0();
    }
}
