package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.adapter.TemplateAdapter3;
import com.luxin.yichuang.adapter.TgCjMainAdapter;
import com.luxin.yichuang.adapter.TgCjzSonAdapter;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TgGjSelBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.pop.ScTgBhTipPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.fragment.AddBgPhotoFragment;
import com.luxin.yichuang.ui.fragment.AddPendantMyFragment;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.d.r0;
import glide.r_.a.n.g.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgSelActivity extends BaseActivity {
    public String g;
    public AddPendantMyFragment h;
    public AddBgPhotoFragment i;
    public AddPendantBean j;
    public AddBgBean k;
    public TemplateEntity l;

    @BindView(R.id.ll_cjz)
    public LinearLayout llCjz;

    @BindView(R.id.ll_gj)
    public LinearLayout llGj;

    @BindView(R.id.ll_zt_son)
    public LinearLayout llZtSon;
    public BgBean m;
    public TgCjzSonAdapter n;
    public String o;
    public long p;
    public int q;
    public List<BgBean> r = new ArrayList();

    @BindView(R.id.rv_cj)
    public RecyclerView rvCj;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;

    @BindView(R.id.rv_zt_son)
    public RecyclerView rvZtSon;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(R.id.tv_no_tg_reason)
    public TextView tvNoTgReason;

    @BindView(R.id.tv_no_tg_tip)
    public TextView tvNoTgTip;

    @BindView(R.id.tv_tg_me_sc)
    public TextView tvTgMeSc;

    @BindView(R.id.view_line_margin)
    public View viewLineMargin;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ScTgSelActivity.this.tvAffirm.setVisibility(8);
            ScTgSelActivity.this.rvZt.setVisibility(8);
            ScTgSelActivity.this.llZtSon.setVisibility(0);
            ScTgSelActivity.this.n.setList(this.a);
            ScTgSelActivity.this.e.setTitle(ScTgSelActivity.this.l.getTemplateName());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(ScTgSelActivity scTgSelActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgSelActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362248) {
                return;
            }
            var r3 = ScTgSelActivity.this;
            r3.l();
            ScTgBhTipPop scTgBhTipPop = new ScTgBhTipPop(r3);
            scTgBhTipPop.g0(ScTgSelActivity.this.o);
            if (TextUtils.equals(ScTgSelActivity.this.o, "不可分享")) {
                scTgBhTipPop.f0("您分享的素材中包含不能分享的素材，出于对创作者的作品保护，所以您无法分享，请移除或替换相关素材");
                scTgBhTipPop.h0("限制分享的素材：");
            }
            if (TextUtils.equals(ScTgSelActivity.this.o, "不可上传")) {
                scTgBhTipPop.f0("您上传的素材中包含不能上传的素材，出于对创作者的作品保护，所以您无法上传，请移除或替换相关素材");
                scTgBhTipPop.h0("限制上传的素材：");
            }
            scTgBhTipPop.e0((BgBean) ScTgSelActivity.this.n.getItem(i));
            scTgBhTipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ List a;
        public final /* synthetic */ TemplateAdapter3 b;

        public d(List list, TemplateAdapter3 templateAdapter3) {
            this.a = list;
            this.b = templateAdapter3;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id != 2131361957) {
                if (id != 2131362249) {
                    return;
                }
                glide.w_.a.m.b.f("非投稿素材");
            } else {
                ScTgSelActivity.this.l = (TemplateEntity) this.a.get(i);
                if (this.b.b() != i) {
                    this.b.d(i);
                }
                ScTgSelActivity.this.tvAffirm.setVisibility(0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public final /* synthetic */ List d;
        public final /* synthetic */ TemplateAdapter3 e;

        public e(List list, TemplateAdapter3 templateAdapter3) {
            this.d = list;
            this.e = templateAdapter3;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            this.d.addAll(baseObjectResponse.getData());
            if (ScTgSelActivity.this.rvZt == null) {
                return;
            }
            this.e.e(this.d);
            this.e.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<TgScMainBean>>> {
        public final /* synthetic */ List d;
        public final /* synthetic */ TemplateAdapter3 e;

        public f(List list, TemplateAdapter3 templateAdapter3) {
            this.d = list;
            this.e = templateAdapter3;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TgScMainBean>> baseObjectResponse) {
            this.d.addAll(baseObjectResponse.getData());
            if (ScTgSelActivity.this.rvZt == null) {
                return;
            }
            this.e.c(this.d);
            this.e.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.b {
        public g() {
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgSelActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131362248) {
                return;
            }
            var r2 = ScTgSelActivity.this;
            r2.l();
            ScTgBhTipPop scTgBhTipPop = new ScTgBhTipPop(r2);
            scTgBhTipPop.e0((BgBean) ScTgSelActivity.this.n.getItem(i));
            scTgBhTipPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements TgCjMainAdapter.c {
        public final /* synthetic */ TgCjMainAdapter a;
        public final /* synthetic */ LinearLayoutManager b;

        public h(TgCjMainAdapter tgCjMainAdapter, LinearLayoutManager linearLayoutManager) {
            this.a = tgCjMainAdapter;
            this.b = linearLayoutManager;
        }

        @Override // com.luxin.yichuang.adapter.TgCjMainAdapter.c
        public void a(BgBean bgBean) {
            ScTgSelActivity.this.m = bgBean;
            ScTgSelActivity.this.P(this.a, this.b);
            if (ScTgSelActivity.this.m != null) {
                ScTgSelActivity.this.tvAffirm.setVisibility(0);
            } else {
                ScTgSelActivity.this.tvAffirm.setVisibility(8);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements TabLayout.OnTabSelectedListener {
        public i() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            int position = tab.getPosition();
            if (ScTgSelActivity.this.i == null || position != 0) {
                return;
            }
            ScTgSelActivity.this.i.p0();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgSelActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (ScTgSelActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                int position = tab.getPosition();
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + position);
                if (position == 1) {
                    ScTgSelActivity.this.viewLineMargin.setVisibility(8);
                } else {
                    ScTgSelActivity.this.viewLineMargin.setVisibility(0);
                }
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = ScTgSelActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgSelActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = ScTgSelActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<BgBean>> {
        public j(ScTgSelActivity scTgSelActivity) {
        }
    }

    public static void Q(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) ScTgSelActivity.class);
        intent.putExtra("selTgType", str);
        activity.startActivityForResult(intent, 100);
    }

    public static void R(Activity activity, String str, long j2) {
        Intent intent = new Intent(activity, (Class<?>) ScTgSelActivity.class);
        intent.putExtra("tip", str);
        intent.putExtra("cjzId", j2);
        activity.startActivityForResult(intent, 100);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        O();
    }

    public final void O() {
        if (!TextUtils.equals(this.g, "场景组")) {
            finish();
            return;
        }
        if (this.llZtSon.getVisibility() != 0) {
            finish();
            return;
        }
        this.rvZt.setVisibility(0);
        this.llZtSon.setVisibility(8);
        this.e.setTitle("选择" + this.g);
        this.tvAffirm.setVisibility(0);
    }

    public final void P(TgCjMainAdapter tgCjMainAdapter, LinearLayoutManager linearLayoutManager) {
        RecyclerView findViewById;
        if (tgCjMainAdapter != null) {
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = (linearLayoutManager.findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1;
            for (int i2 = 0; i2 < findLastVisibleItemPosition; i2++) {
                View findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition + i2);
                if (findViewByPosition != null && (findViewById = findViewByPosition.findViewById(R.id.recycler_view)) != null && findViewById.getAdapter() != null) {
                    findViewById.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        glide.w_.a.h.c.a();
        glide.r_.a.n.c.d();
        glide.r_.a.n.b.b();
        super.finish();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_sel;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        AddBgPhotoFragment addBgPhotoFragment = this.i;
        if (addBgPhotoFragment != null) {
            addBgPhotoFragment.onActivityResult(i2, i3, intent);
        }
    }

    public void onBackPressed() {
        O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({2131364299, R.id.tv_no_tg_reason, R.id.tv_tg_me_sc})
    public void onViewClicked(View view) {
        String str;
        int id = view.getId();
        if (id != 2131364299) {
            if (id == 2131365087) {
                if (TextUtils.isEmpty("")) {
                    str = "不可投稿的场景包含以下素材\n1.从平台下载的素材\n2.从团队素材下载的素材\n3.购买的素材\n4.别人分享的素材\n\n可投稿的场景只有\n从手机相册添加的素材";
                } else {
                    str = TextUtils.equals("", "不可分享") ? "不可分享的场景包含以下素材\n1.从平台下载的素材\n2.从团队素材下载的素材\n3.购买的素材\n4.别人分享的素材\n\n可分享的场景只有\n从手机相册添加的素材" : "";
                    if (TextUtils.equals(str, "不可上传")) {
                        str = "不可上传的场景包含以下素材\n1.从平台下载的素材\n2.从团队素材下载的素材\n3.购买的素材\n4.别人分享的素材\n\n可上传的场景只有\n从手机相册添加的素材";
                    }
                }
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.q0("说明");
                tipPop.l0(str);
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("我知道了");
                tipPop.a0();
                return;
            }
            if (id != 2131365480) {
                return;
            }
            if (this.r.size() <= 0) {
                if (TextUtils.isEmpty(this.o)) {
                    glide.w_.a.m.b.f("所有素材都不可投稿");
                    return;
                }
                if (TextUtils.equals(this.o, "不可分享")) {
                    glide.w_.a.m.b.f("所有素材都不可分享");
                }
                if (TextUtils.equals(this.o, "不可上传")) {
                    glide.w_.a.m.b.f("所有素材都不可上传");
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(this.o)) {
                if (TextUtils.equals(this.o, "不可分享")) {
                    l();
                    ShareZtActivity.X(this, this.l.getId().longValue());
                    finish();
                }
                if (TextUtils.equals(this.o, "不可上传")) {
                    q.a.a.c.c().l(new r0());
                    finish();
                    return;
                }
                return;
            }
            long j2 = 0;
            for (BgBean bgBean : this.r) {
                j2 += new File(bgBean.getBgPath()).length();
                Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                while (it.hasNext()) {
                    j2 += new File(it.next().getPendantBgPath()).length();
                }
            }
            if ((((float) j2) / 1024.0f) / 1024.0f > 500.0d) {
                glide.w_.a.m.b.f("上传的场景组 不能超过500MB");
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("cjzId", this.l.getId());
            setResult(200, intent);
            finish();
            return;
        }
        String str2 = this.g;
        str2.hashCode();
        char c2 = 65535;
        switch (str2.hashCode()) {
            case 718453:
                if (str2.equals("场景")) {
                    c2 = 0;
                    break;
                }
                break;
            case 805940:
                if (str2.equals("挂件")) {
                    c2 = 1;
                    break;
                }
                break;
            case 22304495:
                if (str2.equals("场景组")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                if (this.m == null) {
                    glide.w_.a.m.b.f("请先选择需要投稿的场景素材");
                    return;
                }
                long length = new File(this.m.getBgPath()).length();
                Iterator<BgBean.RelevancePendantBean> it2 = this.m.getRelevancePendantBeanList().iterator();
                while (it2.hasNext()) {
                    length += new File(it2.next().getPendantBgPath()).length();
                }
                if ((((float) length) / 1024.0f) / 1024.0f > 100.0d) {
                    glide.w_.a.m.b.f("上传的场景 不能超过100MB");
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("bgBeanJson", glide.w_.a.m.f.a(this.m));
                setResult(200, intent2);
                finish();
                return;
            case 1:
                if (this.k == null && this.j == null) {
                    glide.w_.a.m.b.f("请先选择投稿的挂件素材");
                    return;
                }
                TgGjSelBean tgGjSelBean = new TgGjSelBean();
                tgGjSelBean.setAddBgBean(this.k);
                tgGjSelBean.setAddPendantBean(this.j);
                if (this.k != null && (((float) new File(r2.getAddBgOrQgLocalPath()).length()) / 1024.0f) / 1024.0f > 50.0d) {
                    glide.w_.a.m.b.f("上传的挂件 不能超过50MB");
                    return;
                }
                AddPendantBean addPendantBean = this.j;
                if (addPendantBean != null && addPendantBean.getPendantCustomEntity() != null && (((float) new File(this.j.getPendantCustomEntity().getPendantBgPath()).length()) / 1024.0f) / 1024.0f > 50.0d) {
                    glide.w_.a.m.b.f("上传的挂件 不能超过50MB");
                    return;
                }
                Intent intent3 = new Intent();
                intent3.putExtra("tgGjSelBeanJson", glide.w_.a.m.f.a(tgGjSelBean));
                setResult(200, intent3);
                finish();
                return;
            case 2:
                if (this.l == null) {
                    glide.w_.a.m.b.f("请先选择需要投稿的场景组素材");
                    return;
                }
                List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(this.l.getBgBeanJson(), new j(this).getType());
                l();
                String absolutePath = getExternalFilesDir("bg_file").getAbsolutePath();
                String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
                this.r.clear();
                int i2 = 0;
                for (BgBean bgBean2 : list) {
                    String bgPath = bgBean2.getBgPath();
                    boolean z = (bgPath.contains(absolutePath) || !bgPath.contains(absolutePath2) || bgPath.contains("material/jie_ping") || bgPath.contains(glide.w_.a.b.b.i())) ? false : true;
                    Iterator<BgBean.RelevancePendantBean> it3 = bgBean2.getRelevancePendantBeanList().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            String pendantBgPath = it3.next().getPendantBgPath();
                            if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        i2++;
                    } else {
                        this.r.add(bgBean2);
                    }
                }
                this.q = this.r.size();
                String str3 = "仅投稿本人素材（" + this.q + "个场景）";
                this.tvNoTgTip.setText("当前场景组共" + list.size() + "个场景，其中" + i2 + "个场景不可投稿");
                this.tvTgMeSc.setText(str3);
                if (this.q > 0) {
                    this.tvTgMeSc.setBackgroundResource(2131232580);
                } else {
                    this.tvTgMeSc.setBackgroundResource(R.drawable.sel_login_btn_un);
                }
                if (i2 > 0) {
                    l();
                    TipPop tipPop2 = new TipPop(this);
                    tipPop2.q0("无法投稿");
                    tipPop2.l0("您投稿的素材中包含不可投稿素材，您可以选择仅投稿本人素材");
                    tipPop2.j0("取消投稿");
                    tipPop2.i0("查看详情");
                    tipPop2.p0(new a(list));
                    tipPop2.a0();
                    return;
                }
                long j3 = 0;
                for (BgBean bgBean3 : list) {
                    j3 += new File(bgBean3.getBgPath()).length();
                    Iterator<BgBean.RelevancePendantBean> it4 = bgBean3.getRelevancePendantBeanList().iterator();
                    while (it4.hasNext()) {
                        j3 += new File(it4.next().getPendantBgPath()).length();
                    }
                }
                if ((((float) j3) / 1024.0f) / 1024.0f > 500.0d) {
                    glide.w_.a.m.b.f("上传的场景组 不能超过500MB");
                    return;
                }
                Intent intent4 = new Intent();
                intent4.putExtra("cjzId", this.l.getId());
                setResult(200, intent4);
                finish();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        String str;
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("选择" + this.g);
        this.llCjz.setVisibility(8);
        this.rvCj.setVisibility(8);
        this.llGj.setVisibility(8);
        this.tvAffirm.setVisibility(8);
        if (this.p == 0) {
            String str2 = this.g;
            str2.hashCode();
            char c2 = 65535;
            switch (str2.hashCode()) {
                case 718453:
                    if (str2.equals("场景")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 805940:
                    if (str2.equals("挂件")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 22304495:
                    if (str2.equals("场景组")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    this.rvCj.setVisibility(0);
                    l();
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                    this.rvCj.setLayoutManager(linearLayoutManager);
                    TgCjMainAdapter tgCjMainAdapter = new TgCjMainAdapter(s.i().m());
                    tgCjMainAdapter.f(new h(tgCjMainAdapter, linearLayoutManager));
                    this.rvCj.setAdapter(tgCjMainAdapter);
                    return;
                case 1:
                    glide.w_.a.h.c.c(true, false, true);
                    glide.w_.a.h.c.d = 1;
                    this.e.setIvBg(2131099969);
                    this.e.f(0);
                    this.llGj.setVisibility(0);
                    ArrayList arrayList = new ArrayList();
                    AddBgPhotoFragment m0 = AddBgPhotoFragment.m0(0);
                    this.i = m0;
                    m0.o0(true);
                    this.h = AddPendantMyFragment.v(1, true);
                    arrayList.add(this.i);
                    arrayList.add(this.h);
                    this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, new String[]{"本地相册", "我的挂件"}));
                    this.viewPager.setOffscreenPageLimit(arrayList.size());
                    this.tabLayout.setupWithViewPager(this.viewPager);
                    this.tabLayout.addOnTabSelectedListener(new i());
                    TabLayout.Tab tabAt = this.tabLayout.getTabAt(0);
                    if (tabAt.getCustomView() == null) {
                        tabAt.setCustomView(R.layout.tab_text_layout);
                    }
                    TextView textView = (TextView) tabAt.getCustomView().findViewById(android.R.id.text1);
                    l();
                    textView.setTextAppearance(this, R.style.TabSel2);
                    return;
                case 2:
                    this.llCjz.setVisibility(0);
                    this.rvZt.setVisibility(0);
                    RecyclerView recyclerView = this.rvZt;
                    l();
                    recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
                    List<TemplateEntity> m = s.i().m();
                    TemplateAdapter3 templateAdapter3 = new TemplateAdapter3(m);
                    templateAdapter3.addChildClickViewIds(new int[]{R.id.fl_sc_no_tg, R.id.card_content});
                    templateAdapter3.setOnItemChildClickListener(new d(m, templateAdapter3));
                    this.rvZt.setAdapter(templateAdapter3);
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).U2().f(k()), new e(new ArrayList(), templateAdapter3));
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w0().f(k()), new f(new ArrayList(), templateAdapter3));
                    this.llZtSon.setVisibility(8);
                    RecyclerView recyclerView2 = this.rvZtSon;
                    l();
                    recyclerView2.setLayoutManager(new GridLayoutManager(this, 3));
                    TgCjzSonAdapter tgCjzSonAdapter = new TgCjzSonAdapter(new ArrayList());
                    this.n = tgCjzSonAdapter;
                    tgCjzSonAdapter.addChildClickViewIds(new int[]{R.id.fl_sc_bh});
                    this.n.setOnItemChildClickListener(new g());
                    this.rvZtSon.setAdapter(this.n);
                    return;
                default:
                    return;
            }
        }
        this.l = s.i().B(Long.valueOf(this.p));
        this.llZtSon.setVisibility(8);
        RecyclerView recyclerView3 = this.rvZtSon;
        l();
        recyclerView3.setLayoutManager(new GridLayoutManager(this, 3));
        List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(this.l.getBgBeanJson(), new b(this).getType());
        l();
        String absolutePath = getExternalFilesDir("bg_file").getAbsolutePath();
        String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
        this.r.clear();
        int i2 = 0;
        for (BgBean bgBean : list) {
            String bgPath = bgBean.getBgPath();
            boolean z = (bgPath.contains(absolutePath) || !bgPath.contains(absolutePath2) || bgPath.contains("material/jie_ping") || bgPath.contains(glide.w_.a.b.b.i())) ? false : true;
            Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String pendantBgPath = it.next().getPendantBgPath();
                if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                i2++;
            } else {
                this.r.add(bgBean);
            }
        }
        this.q = this.r.size();
        String str3 = "";
        if (TextUtils.equals(this.o, "不可分享")) {
            str3 = "仅分享本人素材（" + this.q + "个场景）";
            str = "当前场景组共" + list.size() + "个场景，其中" + i2 + "个场景不可分享";
        } else {
            str = "";
        }
        if (TextUtils.equals(this.o, "不可上传")) {
            str3 = "仅上传本人素材（" + this.q + "个场景）";
            str = "当前场景组共" + list.size() + "个场景，其中" + i2 + "个场景不可上传";
        }
        this.tvNoTgTip.setText(str);
        this.tvTgMeSc.setText(str3);
        if (this.q > 0) {
            this.tvTgMeSc.setBackgroundResource(2131232580);
        } else {
            this.tvTgMeSc.setBackgroundResource(R.drawable.sel_login_btn_un);
        }
        TgCjzSonAdapter tgCjzSonAdapter2 = new TgCjzSonAdapter(list);
        this.n = tgCjzSonAdapter2;
        tgCjzSonAdapter2.b(this.o);
        this.n.addChildClickViewIds(new int[]{R.id.fl_sc_bh});
        this.n.setOnItemChildClickListener(new c());
        this.rvZtSon.setAdapter(this.n);
        this.tvAffirm.setVisibility(8);
        this.rvZt.setVisibility(8);
        this.llZtSon.setVisibility(0);
        this.llCjz.setVisibility(0);
        this.e.setTitle(this.l.getTemplateName());
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelPendantEvent(glide.r_.a.d.f fVar) {
        boolean z;
        this.k = null;
        if (glide.r_.a.n.b.c.size() > 0) {
            this.j = glide.r_.a.n.b.c.get(0);
            z = false;
        } else {
            this.j = null;
            z = true;
        }
        if (this.i != null) {
            glide.r_.a.n.c.l.clear();
            this.i.n0();
        }
        AddPendantMyFragment addPendantMyFragment = this.h;
        if (addPendantMyFragment != null) {
            addPendantMyFragment.w();
        }
        if (z) {
            this.tvAffirm.setVisibility(8);
        } else {
            this.tvAffirm.setVisibility(0);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(glide.r_.a.d.b bVar) {
        if (bVar.a() == 3) {
            if (this.h != null) {
                glide.r_.a.n.b.c.clear();
                this.h.w();
            }
            this.j = null;
            if (glide.r_.a.n.c.l.size() > 0) {
                this.k = glide.r_.a.n.c.l.get(0);
                this.tvAffirm.setVisibility(0);
            } else {
                this.k = null;
                this.tvAffirm.setVisibility(8);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("selTgType");
        this.o = intent.getStringExtra("tip");
        this.p = intent.getLongExtra("cjzId", 0L);
    }
}
