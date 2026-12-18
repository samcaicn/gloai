package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeSubAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.pop.SupportingTaibenPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.fragment.ThemeDetailsFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.youth.banner.transformer.ZoomOutPageTransformer;
import glide.r_.a.d.i0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.a0;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialThemeActivity extends MyActivity {
    public TemplateEntity A;

    @BindView(R.id.iv_is_need_vip)
    public ImageView ivIsNeedVip;
    public LiveThemeBean k;

    @BindView(R.id.ll_bottom)
    public LinearLayout llBottom;

    @BindView(R.id.ll_downlaod_material)
    public LinearLayout llDownloadMaterial;
    public boolean p;
    public String q;
    public String r;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_download_material)
    public RelativeLayout rlDownloadMaterial;

    @BindView(R.id.rl_top)
    public RelativeLayout rlTop;
    public boolean s;
    public LiveThemeSubAdapter t;

    @BindView(R.id.tv_downlaod_info)
    public TextView tvDownlaodInfo;

    @BindView(R.id.tv_downlaod_title)
    public TextView tvDownlaodTitle;

    @BindView(2131365057)
    public TextView tvName;

    @BindView(R.id.tv_show_or_hide_foreground)
    public TextView tvShowOrHideForeground;

    @BindView(R.id.tv_theme_help)
    public TextView tvThemeHelp;

    @BindView(R.id.tv_use_func)
    public TextView tvUseFunc;
    public int u;

    @BindView(R.id.view_pager2)
    public ViewPager2 viewPager2;

    @BindView(R.id.view_progress)
    public View viewProgress;
    public String w;
    public int y;
    public glide.w_.a.g.c z;
    public int i = 2000;
    public Runnable j = new i();
    public MaterialHotListBean.HotListBean l = new MaterialHotListBean.HotListBean();
    public String m = "";
    public String n = "";
    public String o = "";
    public boolean v = true;
    public final List<ThemeDetailsFragment> x = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public a() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            MaterialThemeActivity.this.rlDownloadMaterial.performClick();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            MaterialThemeActivity.this.y = 0;
            MaterialThemeActivity.this.viewProgress.getLayoutParams().width = 0;
            MaterialThemeActivity.this.viewProgress.requestLayout();
            glide.w_.a.m.e.e(MaterialThemeActivity.this.m);
            MaterialThemeActivity.this.R0();
            MaterialThemeActivity.this.viewProgress.setVisibility(8);
            MaterialThemeActivity.this.rlDownloadMaterial.setBackgroundResource(2131232576);
            if (glide.w_.a.b.b.m()) {
                return;
            }
            MaterialThemeActivity.this.ivIsNeedVip.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.w_.a.g.e {
        public b() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            MaterialThemeActivity.this.J0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            MaterialThemeActivity.this.rlDownloadMaterial.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialThemeActivity materialThemeActivity = MaterialThemeActivity.this;
            materialThemeActivity.u = materialThemeActivity.rlDownloadMaterial.getWidth();
            glide.t_.a.f.b("viewProgressWidth:" + MaterialThemeActivity.this.u);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends glide.w_.a.f.h_.l {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            @RequiresApi(api = 24)
            public void run() {
                MaterialThemeActivity.this.V0();
            }
        }

        public d(String str) {
            this.a = str;
        }

        public void onComplete() {
            MaterialThemeActivity materialThemeActivity = MaterialThemeActivity.this;
            if (materialThemeActivity.tvDownlaodTitle == null) {
                return;
            }
            materialThemeActivity.p = false;
            glide.w_.a.m.a.c("onComplete:");
            MaterialThemeActivity.this.tvDownlaodInfo.setVisibility(8);
            MaterialThemeActivity.this.tvDownlaodTitle.setVisibility(0);
            MaterialThemeActivity.this.tvDownlaodTitle.setText("已下载，正在解压...");
            MaterialThemeActivity.this.viewProgress.setVisibility(8);
            MaterialThemeActivity.this.rlDownloadMaterial.setBackgroundResource(2131232576);
            MaterialThemeActivity.this.B0();
            glide.w_.a.m.e.A(MaterialThemeActivity.this.m, MaterialThemeActivity.this.n);
            new Thread(new a()).start();
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialThemeActivity] */
        @Override // glide.w_.a.f.h_.l
        public void onError(Throwable th) {
            super.onError(th);
            if (MaterialThemeActivity.this.tvDownlaodTitle == null) {
                return;
            }
            glide.t_.a.f.b("onFail:" + th);
            var r3 = MaterialThemeActivity.this;
            r3.l();
            if (!a0.a(r3)) {
                glide.w_.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
            }
            MaterialThemeActivity.this.p = false;
            MaterialThemeActivity.this.tvDownlaodTitle.setText("继续下载高清场景组（" + MaterialThemeActivity.this.y + "%）");
        }

        @Override // glide.w_.a.f.h_.l
        public void onNext(glide.w_.a.f.h_.e eVar) {
            super.onNext(eVar);
            if (MaterialThemeActivity.this.tvDownlaodTitle == null || eVar.c() <= 0) {
                return;
            }
            MaterialThemeActivity.this.p = true;
            MaterialThemeActivity.this.y = (int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d);
            MaterialThemeActivity.this.tvDownlaodTitle.setText(this.a + "（" + MaterialThemeActivity.this.y + "%）");
            if (MaterialThemeActivity.this.u == 0 || MaterialThemeActivity.this.y == 0) {
                return;
            }
            int i = (MaterialThemeActivity.this.u * MaterialThemeActivity.this.y) / 100;
            if (i >= MaterialThemeActivity.this.u) {
                MaterialThemeActivity.this.viewProgress.getLayoutParams().width = -1;
            } else {
                MaterialThemeActivity.this.viewProgress.getLayoutParams().width = i;
            }
            MaterialThemeActivity.this.viewProgress.requestLayout();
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
            MaterialThemeActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialThemeActivity.this.tvThemeHelp.setVisibility(0);
            MaterialThemeActivity.this.tvUseFunc.setVisibility(0);
            ((LinearLayout.LayoutParams) MaterialThemeActivity.this.tvUseFunc.getLayoutParams()).weight = 2.0f;
            MaterialThemeActivity.this.tvDownlaodInfo.setVisibility(8);
            MaterialThemeActivity.this.A = s.i().C(MaterialThemeActivity.this.k.getName(), MaterialThemeActivity.this.k.getId());
            if (MaterialThemeActivity.this.A == null) {
                MaterialThemeActivity.this.tvDownlaodTitle.setText("添加到直播场景组");
                MaterialThemeActivity.this.tvUseFunc.setText("添加到拍摄场景组");
            } else {
                MaterialThemeActivity.this.tvDownlaodTitle.setText("去直播间");
                MaterialThemeActivity.this.tvUseFunc.setText("去拍视频");
            }
            if (glide.w_.a.b.b.m()) {
                glide.w_.a.b.b.C();
            }
            i0 i0Var = new i0();
            i0Var.j(1);
            q.a.a.c.c().l(i0Var);
            if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
                if (glide.r_.a.g.f.a) {
                    MaterialThemeActivity.this.rlDownloadMaterial.setVisibility(8);
                } else {
                    MaterialThemeActivity.this.tvUseFunc.setVisibility(8);
                }
            }
            if (MaterialThemeActivity.this.k.getLiveType() == 1) {
                MaterialThemeActivity.this.tvUseFunc.setVisibility(8);
            }
            if (MaterialThemeActivity.this.k.getLiveType() == 2) {
                MaterialThemeActivity.this.rlDownloadMaterial.setVisibility(8);
            }
            ((ThemeDetailsFragment) MaterialThemeActivity.this.x.get(MaterialThemeActivity.this.viewPager2.getCurrentItem())).u();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialThemeActivity.this.tvDownlaodTitle.setText("场景组已下载，解压失败！");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<Object>> {
        public h(MaterialThemeActivity materialThemeActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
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
            MaterialThemeActivity.this.E0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends ViewPager2.OnPageChangeCallback {
        public j() {
        }

        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
        }

        public void onPageScrolled(int i, float f2, int i2) {
            super.onPageScrolled(i, f2, i2);
        }

        public void onPageSelected(int i) {
            super.onPageSelected(i);
            MaterialThemeActivity.this.t.c(i);
            MaterialThemeActivity.this.t.notifyDataSetChanged();
            MaterialThemeActivity.this.tvName.setText(((MaterialHotListBean.HotListBean) MaterialThemeActivity.this.t.getItem(i)).getName() + "  " + (i + 1) + "/" + MaterialThemeActivity.this.t.getItemCount());
            MaterialThemeActivity materialThemeActivity = MaterialThemeActivity.this;
            materialThemeActivity.Q0(R.drawable.icon_show_foreground, materialThemeActivity.tvShowOrHideForeground);
            MaterialThemeActivity.this.v = true;
            ((ThemeDetailsFragment) MaterialThemeActivity.this.x.get(MaterialThemeActivity.this.viewPager2.getCurrentItem())).r(true);
            MaterialThemeActivity materialThemeActivity2 = MaterialThemeActivity.this;
            materialThemeActivity2.l = materialThemeActivity2.k.getList().get(i);
            MaterialThemeActivity materialThemeActivity3 = MaterialThemeActivity.this;
            materialThemeActivity3.w = materialThemeActivity3.l.getForePic();
            MaterialThemeActivity.this.H0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.d {
        public k() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            MaterialThemeActivity.this.t.c(i);
            MaterialThemeActivity.this.t.notifyDataSetChanged();
            MaterialThemeActivity.this.viewPager2.setCurrentItem(i, false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<LiveTaibenBean>> {
        public l() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.MaterialThemeActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveTaibenBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                glide.w_.a.m.a.c("null");
                return;
            }
            var r0 = MaterialThemeActivity.this;
            r0.l();
            SupportingTaibenPop supportingTaibenPop = new SupportingTaibenPop(r0);
            for (LiveTaibenBean.WordsBean wordsBean : baseObjectResponse.getData().getScriptList()) {
                if (((MaterialHotListBean.HotListBean) MaterialThemeActivity.this.t.getData().get(MaterialThemeActivity.this.t.b())).getWordsTypeId() == wordsBean.getWordsTypeId()) {
                    supportingTaibenPop.e0(wordsBean);
                }
            }
            supportingTaibenPop.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.b.f("没有设置配套台词！");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends glide.w_.a.g.e {
        public final /* synthetic */ int a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.r_.a.f.b {
            public a() {
            }

            @Override // glide.r_.a.f.b
            public void a(boolean z) {
                if (MaterialThemeActivity.this.k.getId() > 100000 && MaterialThemeActivity.this.k.getAuth() == 1) {
                    z = true;
                }
                if (!z && !glide.w_.a.b.b.o()) {
                    glide.r_.a.g.e.m();
                } else {
                    m mVar = m.this;
                    MaterialThemeActivity.this.O0(mVar.a);
                }
            }
        }

        public m(int i) {
            this.a = i;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            if (s.i().e() >= glide.w_.a.b.b.j) {
                glide.r_.a.h.c.b(new a());
            } else {
                MaterialThemeActivity.this.O0(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TypeToken<List<BgBean>> {
        public n(MaterialThemeActivity materialThemeActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends TypeToken<List<BgBean>> {
        public o(MaterialThemeActivity materialThemeActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends TypeToken<List<BgBean>> {
        public p(MaterialThemeActivity materialThemeActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements ViewTreeObserver.OnGlobalLayoutListener {
        public q() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            MaterialThemeActivity.this.rlDownloadMaterial.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialThemeActivity materialThemeActivity = MaterialThemeActivity.this;
            materialThemeActivity.u = materialThemeActivity.rlDownloadMaterial.getWidth();
            glide.t_.a.f.b("viewProgressWidth:" + MaterialThemeActivity.this.u);
            if (MaterialThemeActivity.this.u == 0 || MaterialThemeActivity.this.y == 0) {
                return;
            }
            int i = (MaterialThemeActivity.this.u * MaterialThemeActivity.this.y) / 100;
            if (i >= MaterialThemeActivity.this.u) {
                MaterialThemeActivity.this.viewProgress.getLayoutParams().width = -1;
            } else {
                MaterialThemeActivity.this.viewProgress.getLayoutParams().width = i;
            }
            MaterialThemeActivity.this.viewProgress.requestLayout();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class r extends FragmentStateAdapter {
        public List<ThemeDetailsFragment> a;

        public r(@NonNull FragmentActivity fragmentActivity, List<ThemeDetailsFragment> list) {
            super(fragmentActivity);
            this.a = list;
        }

        @NonNull
        public Fragment createFragment(int i) {
            return this.a.get(i);
        }

        public int getItemCount() {
            return this.a.size();
        }
    }

    public static void U0(Context context, LiveThemeBean liveThemeBean) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) MaterialThemeActivity.class);
        glide.r_.a.g.c.a = glide.w_.a.m.f.a(liveThemeBean);
        context.startActivity(intent);
    }

    public final void A0(String str, String str2) {
        this.ivIsNeedVip.setVisibility(8);
        this.rlDownloadMaterial.setBackgroundResource(R.drawable.shape_download_progress);
        this.viewProgress.setVisibility(0);
        this.rlDownloadMaterial.setBackgroundResource(R.drawable.shape_download_progress);
        this.viewProgress.setVisibility(0);
        this.tvDownlaodInfo.setText(this.r);
        this.tvUseFunc.setText("取消下载");
        this.tvUseFunc.setVisibility(0);
        this.rlDownloadMaterial.getViewTreeObserver().addOnGlobalLayoutListener(new c());
        File file = new File(str);
        glide.w_.a.m.c.e(str);
        String str3 = this.tvDownlaodTitle.getText().toString().split("（")[0];
        glide.w_.a.f.h_.m.j().s(file);
        glide.w_.a.f.h_.m.j().r(str2, new d(str3));
    }

    public final void B0() {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setId(this.k.getId());
        commonRequest.setType(0);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).o0(commonRequest), new h(this));
    }

    public String C0() {
        return this.o;
    }

    public void D0(int i2) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Q0(i2), new l());
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        super.E();
        glide.r_.a.g.f.a = false;
        glide.w_.a.m.a.b("aaae", "场景组详情界面_顶部返回");
    }

    public void E0() {
        ThemeDetailsFragment themeDetailsFragment = this.x.get(this.viewPager2.getCurrentItem());
        if (this.rlTop == null || themeDetailsFragment == null || themeDetailsFragment.q() == null) {
            return;
        }
        if (this.rlTop.getVisibility() == 0) {
            this.rlTop.setVisibility(8);
            this.llBottom.setVisibility(8);
            themeDetailsFragment.q().setLlBtnHideOrShow(8);
            m().postDelayed(this.j, this.i);
            return;
        }
        if (this.rlTop.getVisibility() == 8) {
            m().removeCallbacks(this.j);
            this.rlTop.setVisibility(0);
            this.llBottom.setVisibility(0);
            if (glide.w_.a.m.e.q(this.o)) {
                themeDetailsFragment.q().setLlBtnHideOrShow(0);
            }
            this.recyclerView.scrollToPosition(this.viewPager2.getCurrentItem());
            if (this.u == 0) {
                this.rlDownloadMaterial.getViewTreeObserver().addOnGlobalLayoutListener(new q());
            }
        }
    }

    public void F0(int i2) {
        this.i = i2;
        m().removeCallbacks(this.j);
        m().postDelayed(this.j, this.i);
    }

    public boolean G0() {
        return this.v;
    }

    public final void H0() {
        if (this.l.getForeList().size() > 0) {
            this.tvShowOrHideForeground.setVisibility(0);
        } else {
            this.tvShowOrHideForeground.setVisibility(8);
        }
    }

    public final void I0() {
        glide.w_.a.b.c.i().e(MaterialSearchActivity.class);
        glide.w_.a.b.c.i().e(MyFragmentActivity.class);
    }

    public final void J0() {
        if (this.k == null) {
            glide.w_.a.m.b.f("数据错误！");
            return;
        }
        if (this.p) {
            this.tvDownlaodTitle.setText("继续下载高清场景组（" + this.y + "%）");
            glide.w_.a.f.h_.m.j().f();
            return;
        }
        this.tvDownlaodTitle.setText("正在下载高清场景组（" + this.y + "%）");
        A0(this.m, this.k.getZipUrl());
    }

    public final void K0() {
        l();
        new glide.w_.a.g.c(this).b(new b(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    public final void L0() {
        i0 i0Var = new i0();
        i0Var.h(this.A);
        q.a.a.c.c().l(i0Var);
        glide.w_.a.b.c.i().e(MaterialSearchActivity.class);
        glide.w_.a.b.c.i().e(MyFragmentActivity.class);
    }

    public final void M0() {
        for (int i2 = 0; i2 < this.k.getList().size(); i2++) {
            this.x.add(ThemeDetailsFragment.t(this.k.getList().get(i2)));
        }
        RecyclerView childAt = this.viewPager2.getChildAt(0);
        childAt.getLayoutManager().setItemPrefetchEnabled(false);
        childAt.setItemViewCacheSize(0);
        this.viewPager2.setPageTransformer(new ZoomOutPageTransformer());
        this.viewPager2.setAdapter(new r(this, this.x));
        this.viewPager2.registerOnPageChangeCallback(new j());
    }

    public void N0() {
        m().removeCallbacks(this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0(int i2) {
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            x0(i2);
            I0();
            i0 i0Var = new i0();
            i0Var.h(this.A);
            q.a.a.c.c().l(i0Var);
            glide.w_.a.b.c.i().e(ScDetailsActivity.class);
            finish();
            return;
        }
        x0(i2);
        if (i2 != 2131363861) {
            if (i2 == 2131365575) {
                L0();
                if (!glide.w_.a.b.b.n()) {
                    l();
                    LoginActivity.i0(this, 3);
                    return;
                } else {
                    l();
                    LmZbActivity.o6(this);
                    finish();
                    return;
                }
            }
            return;
        }
        I0();
        if (!glide.w_.a.b.b.n()) {
            l();
            LoginActivity.i0(this, 3);
            return;
        }
        List<TemplateEntity> m2 = s.i().m();
        glide.t_.a.f.f("testccc").d("场景组数据库:" + glide.w_.a.m.f.a(m2), new Object[0]);
        l();
        LmZbActivity.m6(this);
        finish();
    }

    public final void P0(int i2) {
        this.z.b(new m(i2), "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    public final void Q0(int i2, TextView textView) {
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    public final void R0() {
        LiveThemeBean liveThemeBean = this.k;
        if (liveThemeBean == null) {
            this.tvDownlaodInfo.setText("马上体验");
            return;
        }
        if (this.p) {
            return;
        }
        MaterialHotListBean.HotListBean hotListBean = liveThemeBean.getList().get(0);
        this.l = hotListBean;
        this.w = hotListBean.getForePic();
        glide.w_.a.m.a.c("forePic:" + this.w);
        H0();
        this.q = "(高清场景组大小：" + this.k.getFileSize() + "，下载大概需要" + glide.w_.a.m.j.l(((int) Math.ceil(((double) ((float) (((double) Float.parseFloat(this.k.getFileSize().substring(0, this.k.getFileSize().length() - 2))) + 0.3d))) / 1.0d)) * 300) + ")";
        StringBuilder sb = new StringBuilder();
        sb.append("高清场景组大小：");
        sb.append(this.k.getFileSize());
        this.r = sb.toString();
        if (!glide.w_.a.m.e.q(this.m) && !glide.w_.a.m.e.q(this.n) && !glide.w_.a.m.e.q(this.o)) {
            T0();
            return;
        }
        if (glide.w_.a.m.e.q(this.m)) {
            this.y = (int) (new BigDecimal(new File(this.m).length()).divide(new BigDecimal(r0 * 1024.0f * 1024.0f), 2, 4).doubleValue() * 100.0d);
            this.tvDownlaodTitle.setText("继续下载高清场景组（" + this.y + "%）");
            this.tvUseFunc.setText("取消下载");
            this.tvUseFunc.setVisibility(0);
            this.rlDownloadMaterial.setBackgroundResource(R.drawable.shape_download_progress);
            this.viewProgress.setVisibility(0);
            this.tvDownlaodInfo.setText(this.r);
            return;
        }
        if (!glide.r_.a.n.c.t(this.k)) {
            glide.w_.a.m.e.e(this.o);
            T0();
            return;
        }
        this.A = s.i().C(this.k.getName(), this.k.getId());
        this.tvThemeHelp.setVisibility(0);
        this.tvUseFunc.setVisibility(0);
        ((LinearLayout.LayoutParams) this.tvUseFunc.getLayoutParams()).weight = 2.0f;
        this.tvDownlaodInfo.setVisibility(8);
        if (this.A == null) {
            this.tvDownlaodTitle.setText("添加到直播场景组");
            this.tvUseFunc.setText("添加到拍摄场景组");
        } else {
            this.tvDownlaodTitle.setText("去直播间");
            this.tvUseFunc.setText("去拍视频");
        }
        if (glide.w_.a.b.b.m()) {
            glide.w_.a.b.b.C();
        }
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) != null) {
            if (glide.r_.a.g.f.a) {
                this.rlDownloadMaterial.setVisibility(8);
            } else {
                this.tvUseFunc.setVisibility(8);
            }
        }
        if (this.k.getLiveType() == 1) {
            this.tvUseFunc.setVisibility(8);
        }
        if (this.k.getLiveType() == 2) {
            this.rlDownloadMaterial.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S0() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.t = new LiveThemeSubAdapter(this.k.getList());
        if (this.k.getList().size() > 0) {
            this.tvName.setText(this.k.getList().get(0).getName() + "  1/" + this.k.getList().size());
        }
        this.t.setOnItemClickListener(new k());
        this.recyclerView.setAdapter(this.t);
    }

    public final void T0() {
        this.tvDownlaodInfo.setText(this.q);
        this.tvDownlaodInfo.setVisibility(0);
        this.tvDownlaodTitle.setText("下载此高清直播场景组");
        if (glide.w_.a.b.b.m()) {
            glide.w_.a.b.b.C();
        }
        this.tvUseFunc.setVisibility(8);
        if (glide.w_.a.b.b.m()) {
            return;
        }
        this.ivIsNeedVip.setVisibility(0);
    }

    public final void V0() {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(this.n)) {
            y(200);
            C("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(this.n);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new e(cVar), 0L, 500L);
                cVar.f(this.o);
                timer.cancel();
                if (this.tvDownlaodTitle == null) {
                    return;
                }
                this.s = false;
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(this.n);
                m().post(new f());
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.tvDownlaodTitle == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                m().post(new g());
                o();
                glide.w_.a.m.e.e(this.o);
            }
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_material_theme;
    }

    public void onBackPressed() {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        glide.r_.a.g.f.a = false;
        glide.w_.a.m.a.b("aaae", "场景组详情界面_手势返回");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_use_func, R.id.rl_download_material, R.id.tv_show_or_hide_foreground, R.id.tv_theme_help, R.id.tv_supporting_table})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rl_download_material /* 2131363861 */:
                if (!glide.w_.a.b.b.n()) {
                    l();
                    LoginActivity.i0(this, 3);
                    return;
                } else if (this.k == null) {
                    glide.w_.a.m.b.f("获取资源失败~");
                    return;
                } else if (glide.w_.a.m.e.q(this.o)) {
                    P0(R.id.rl_download_material);
                    return;
                } else {
                    K0();
                    return;
                }
            case R.id.tv_show_or_hide_foreground /* 2131365376 */:
                if (this.v) {
                    Q0(R.drawable.icon_hide_foreground, this.tvShowOrHideForeground);
                    this.v = false;
                } else {
                    Q0(R.drawable.icon_show_foreground, this.tvShowOrHideForeground);
                    this.v = true;
                }
                this.x.get(this.viewPager2.getCurrentItem()).r(this.v);
                return;
            case R.id.tv_supporting_table /* 2131365422 */:
                D0(this.k.getScriptId());
                return;
            case R.id.tv_theme_help /* 2131365500 */:
                if (glide.w_.a.m.e.q(this.o)) {
                    l();
                    UseTipsActivity.F(this);
                    return;
                }
                return;
            case R.id.tv_use_func /* 2131365575 */:
                if (glide.w_.a.m.e.q(this.m)) {
                    glide.w_.a.f.h_.m.j().f();
                    y0();
                    return;
                } else {
                    if (glide.w_.a.m.e.q(this.o)) {
                        P0(R.id.tv_use_func);
                        return;
                    }
                    return;
                }
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        m().removeCallbacks(this.j);
        if (this.p) {
            glide.w_.a.f.h_.m.j().f();
        }
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        l();
        this.z = new glide.w_.a.g.c(this);
        glide.w_.a.m.a.c("" + this.k.toString());
        if (this.k.getList().size() > 0 && this.k.getList().get(0).getPendantList() != null) {
            glide.w_.a.m.a.c("ddd" + this.k.getList().get(0).getPendantList().size());
        }
        String substring = this.k.getZipUrl().substring(this.k.getZipUrl().lastIndexOf("."), this.k.getZipUrl().length());
        this.m = glide.r_.a.n.c.l(this.k) + ".temp";
        this.n = glide.r_.a.n.c.l(this.k) + substring;
        this.o = glide.r_.a.n.c.l(this.k);
        S0();
        M0();
        R0();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        A();
        LiveThemeBean liveThemeBean = this.k;
        if (liveThemeBean != null) {
            this.e.setTitle(liveThemeBean.getName(), 2131099969);
        } else {
            this.e.setTitle("主题详情", 2131099969);
        }
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.k = (LiveThemeBean) glide.w_.a.m.f.c().fromJson(glide.r_.a.g.c.a, LiveThemeBean.class);
        glide.r_.a.g.c.a = "";
    }

    public final void x0(int i2) {
        glide.r_.a.g.f.a = false;
        if (i2 == 2131365575) {
            glide.r_.a.g.f.a = true;
            glide.r_.a.g.f.d = this.t.b();
            this.l.getName();
        }
        if (glide.r_.a.g.f.a) {
            glide.r_.a.n.a aVar = new glide.r_.a.n.a();
            aVar.o(this.k.getUserName());
            TemplateEntity f2 = aVar.f(this.k, true);
            this.A = f2;
            f2.setRecentlyUsedTime(System.currentTimeMillis());
            List list = (List) glide.w_.a.m.f.c().fromJson(this.A.getBgBeanJson(), new p(this).getType());
            ((BgBean) list.get(0)).setRecentlyUsedTime(System.currentTimeMillis());
            for (int i3 = 0; i3 < list.size(); i3++) {
                List<BgBean.ProductBean> productBeanList = ((BgBean) list.get(i3)).getProductBeanList();
                if (productBeanList != null && productBeanList.size() != 0) {
                    productBeanList.get(0).setRecentlyUsedTime(System.currentTimeMillis());
                }
            }
            String a2 = glide.w_.a.m.f.a(list);
            glide.t_.a.f.f("testccc").d("matertheme的:" + a2, new Object[0]);
            this.A.setBgBeanJson(a2);
            s.i().H(this.A);
            return;
        }
        s.i().d();
        if (this.A != null) {
            TemplateEntity w = s.i().w();
            if (w != null) {
                w.setTemplateIsSel(false);
                s.i().H(w);
            }
            if (this.A.getIsHide()) {
                this.A.setIsHide(false);
            }
            this.A.setTemplateIsSel(true);
            this.A.setRecentlyUsedTime(System.currentTimeMillis());
            List list2 = (List) glide.w_.a.m.f.c().fromJson(this.A.getBgBeanJson(), new n(this).getType());
            ((BgBean) list2.get(0)).setRecentlyUsedTime(System.currentTimeMillis());
            for (int i4 = 0; i4 < list2.size(); i4++) {
                List<BgBean.ProductBean> productBeanList2 = ((BgBean) list2.get(i4)).getProductBeanList();
                if (productBeanList2 != null && productBeanList2.size() != 0) {
                    productBeanList2.get(0).setRecentlyUsedTime(System.currentTimeMillis());
                }
            }
            this.A.setBgBeanJson(glide.w_.a.m.f.a(list2));
            s.i().H(this.A);
            glide.w_.a.m.i.k("template_quit_sel_bg_index", this.t.b());
            glide.w_.a.m.i.l("template_quit_sel_id", this.A.getId().longValue());
            return;
        }
        glide.r_.a.n.a aVar2 = new glide.r_.a.n.a();
        aVar2.o(this.k.getUserName());
        TemplateEntity f3 = aVar2.f(this.k, true);
        this.A = f3;
        f3.setRecentlyUsedTime(System.currentTimeMillis());
        List list3 = (List) glide.w_.a.m.f.c().fromJson(this.A.getBgBeanJson(), new o(this).getType());
        ((BgBean) list3.get(0)).setRecentlyUsedTime(System.currentTimeMillis());
        for (int i5 = 0; i5 < list3.size(); i5++) {
            List<BgBean.ProductBean> productBeanList3 = ((BgBean) list3.get(i5)).getProductBeanList();
            if (productBeanList3 != null && productBeanList3.size() != 0) {
                productBeanList3.get(0).setRecentlyUsedTime(System.currentTimeMillis());
            }
        }
        String a3 = glide.w_.a.m.f.a(list3);
        glide.t_.a.f.f("testccc").d("matertheme的:" + a3, new Object[0]);
        this.A.setBgBeanJson(a3);
        s.i().H(this.A);
        glide.w_.a.m.i.k("template_quit_sel_bg_index", this.t.b());
        glide.w_.a.m.i.l("template_quit_sel_id", this.A.getId().longValue());
        if (glide.w_.a.b.c.i().h(LmZbActivity.class) == null) {
            i0 i0Var = new i0();
            i0Var.j(1);
            q.a.a.c.c().l(i0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0() {
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("您确定要放弃下载此场景组吗？");
        tipPop.j0("放弃下载");
        tipPop.i0("继续下载");
        tipPop.p0(new a());
        tipPop.a0();
    }

    public void z0() {
        this.rlTop.setVisibility(8);
        this.llBottom.setVisibility(8);
    }
}
