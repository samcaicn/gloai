package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.bean.TdScBuyTdzBean;
import com.luxin.yichuang.ui.fragment.AddBgPhotoFragment;
import com.luxin.yichuang.ui.fragment.LiveThemeSceneFragment;
import com.luxin.yichuang.ui.fragment.MaterialVipTgYetBuySonFragment;
import com.luxin.yichuang.ui.fragment.SceneFragment;
import com.luxin.yichuang.ui.fragment.ShootSceneFragment;
import com.luxin.yichuang.ui.fragment.TemplateSelFragment;
import com.luxin.yichuang.ui.fragment.ThemeFragment;
import com.luxin.yichuang.ui.fragment.ThemeYpFragment;
import com.luxin.yichuang.view.GuidePageView;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSelSceneActivity extends BaseActivity {
    public int g;

    @BindView(R.id.guidePageView)
    public GuidePageView guidePageView;
    public AddBgPhotoFragment h;
    public boolean i;
    public ThemeYpFragment j;
    public String[] k;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_ts)
    public TextView tvTs;

    @BindView(R.id.tv_zt_gl)
    public TextView tvZtGl;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a(ShootSelSceneActivity shootSelSceneActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "抖音推流是否开启：" + value123);
            glide.r_.a.n.d.u = TextUtils.equals("1", value123);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<TdScBuyTdzBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ShootSelSceneActivity.this.K();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScBuyTdzBean> baseObjectResponse) {
            if (ShootSelSceneActivity.this.tvZtGl == null) {
                return;
            }
            if (baseObjectResponse.getData().getUpName() != null) {
                ShootSelSceneActivity.this.i = true;
            }
            if (baseObjectResponse.getData().getSellerName().size() > 0) {
                ShootSelSceneActivity.this.i = true;
            }
            ShootSelSceneActivity.this.K();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            ShootSelSceneActivity.this.K();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.r_.a.r.b {
        public final /* synthetic */ TemplateSelFragment a;

        public c(TemplateSelFragment templateSelFragment) {
            this.a = templateSelFragment;
        }

        @Override // glide.r_.a.r.b
        public void a(int i) {
            glide.r_.a.r.a a = glide.r_.a.r.a.a();
            switch (i) {
                case R.id.ll_add_new_cjz /* 2131362945 */:
                    this.a.h0();
                    a.j(true);
                    break;
                case R.id.tv_enter /* 2131364774 */:
                    if (ShootSelSceneActivity.this.guidePageView.getShowGuideIndex() != 1) {
                        if (ShootSelSceneActivity.this.guidePageView.getShowGuideIndex() == 2) {
                            this.a.Z();
                            a.i(true);
                            break;
                        }
                    } else {
                        this.a.Y();
                        a.h(true);
                        break;
                    }
                    break;
                case R.id.tv_me_know1 /* 2131365035 */:
                    if (ShootSelSceneActivity.this.guidePageView.getShowGuideIndex() != 1) {
                        if (ShootSelSceneActivity.this.guidePageView.getShowGuideIndex() == 2) {
                            a.i(true);
                            break;
                        }
                    } else {
                        a.h(true);
                        break;
                    }
                    break;
                case R.id.tv_me_know3 /* 2131365036 */:
                    a.j(true);
                    break;
            }
            ShootSelSceneActivity.this.guidePageView.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements TemplateSelFragment.q {
        public final /* synthetic */ glide.r_.a.r.a a;

        public d(glide.r_.a.r.a aVar) {
            this.a = aVar;
        }

        @Override // com.luxin.yichuang.ui.fragment.TemplateSelFragment.q
        public void a() {
            if (this.a.c()) {
                return;
            }
            ShootSelSceneActivity.this.guidePageView.a();
            ShootSelSceneActivity.this.guidePageView.setVisibility(0);
        }

        @Override // com.luxin.yichuang.ui.fragment.TemplateSelFragment.q
        public void b() {
            this.a.h(true);
            if (!this.a.d()) {
                ShootSelSceneActivity.this.guidePageView.b();
                ShootSelSceneActivity.this.guidePageView.setVisibility(0);
            } else {
                if (this.a.e()) {
                    return;
                }
                ShootSelSceneActivity.this.guidePageView.c();
                ShootSelSceneActivity.this.guidePageView.setVisibility(0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TabLayout.OnTabSelectedListener {
        public e() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            if (ShootSelSceneActivity.this.g == 2) {
                int position = tab.getPosition();
                if (ShootSelSceneActivity.this.h == null || position != 2) {
                    return;
                }
                ShootSelSceneActivity.this.h.p0();
            }
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (ShootSelSceneActivity.this.tabLayout.isEnabled()) {
                int position = tab.getPosition();
                ShootSelSceneActivity.this.tvTs.setVisibility(8);
                ShootSelSceneActivity.this.tvZtGl.setVisibility(8);
                if (ShootSelSceneActivity.this.g == 1) {
                    if (position == 0) {
                        ShootSelSceneActivity.this.tvZtGl.setVisibility(0);
                    }
                } else if (position == 1) {
                    ShootSelSceneActivity.this.tvTs.setVisibility(0);
                }
                ShootSelSceneActivity.this.L();
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShootSelSceneActivity.this.L();
            TabLayout.Tab tabAt = ShootSelSceneActivity.this.tabLayout.getTabAt(0);
            if (tabAt != null) {
                tabAt.select();
            }
        }
    }

    public static void M(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) ShootSelSceneActivity.class);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    public final void K() {
        TabFragmentAdapter tabFragmentAdapter;
        ArrayList arrayList = new ArrayList();
        TextView textView = this.tvZtGl;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
        this.tvTs.setVisibility(8);
        this.k = new String[]{""};
        int i = this.g;
        if (i == 1) {
            this.tvZtGl.setVisibility(0);
            this.k = new String[]{"我的\n场景组", "选择\n场景", "场景组\n下载", "团队\n素材", "已购\n场景组"};
            TemplateSelFragment c0 = TemplateSelFragment.c0();
            this.guidePageView.setOnClickBtnCallback(new c(c0));
            c0.g0(new d(glide.r_.a.r.a.a()));
            LiveThemeSceneFragment y = LiveThemeSceneFragment.y(1);
            arrayList.add(c0);
            arrayList.add(y);
            arrayList.add(ThemeFragment.D(2));
            ThemeYpFragment u0 = ThemeYpFragment.u0();
            this.j = u0;
            arrayList.add(u0);
            arrayList.add(MaterialVipTgYetBuySonFragment.O(1));
            tabFragmentAdapter = new TabFragmentAdapter(getSupportFragmentManager(), arrayList, this.k);
        } else if (i == 2) {
            this.k = new String[]{"拍同款", "我的\n场景", "从相册\n选素材", "素材\n中心", "已购\n场景"};
            arrayList.add(ShootSceneFragment.z(1));
            arrayList.add(LiveThemeSceneFragment.y(2));
            glide.w_.a.h.c.c(true, false, true);
            glide.w_.a.h.c.d = 1;
            AddBgPhotoFragment m0 = AddBgPhotoFragment.m0(0);
            this.h = m0;
            arrayList.add(m0);
            arrayList.add(SceneFragment.D(1));
            arrayList.add(MaterialVipTgYetBuySonFragment.N(2));
            tabFragmentAdapter = new TabFragmentAdapter(getSupportFragmentManager(), arrayList, this.k);
        } else {
            tabFragmentAdapter = null;
        }
        this.viewPager.setAdapter(tabFragmentAdapter);
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        if (this.k.length > 4) {
            this.tabLayout.setTabMode(1);
        } else {
            this.tabLayout.setTabMode(0);
        }
        this.tabLayout.removeAllTabs();
        for (int i2 = 0; i2 < this.k.length; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.tab_sel_cjz_view);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new e());
        m().post(new f());
    }

    public final void L() {
        for (int i = 0; i < this.k.length; i++) {
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.getCustomView() != null) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tv_tab_title);
                if (i == this.tabLayout.getSelectedTabPosition()) {
                    textView.setBackgroundResource(R.drawable.shape_349efd_r16);
                    textView.setTextColor(Color.parseColor("#FFFFFF"));
                } else {
                    textView.setBackgroundResource(R.drawable.shape_e7e8fa_line_r16);
                    textView.setTextColor(Color.parseColor("#8E92AA"));
                }
                if (this.k.length <= 4) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams.rightMargin = glide.w_.a.m.c.i(9.0f);
                    layoutParams.leftMargin = glide.w_.a.m.c.i(9.0f);
                    textView.requestLayout();
                }
                textView.setText(this.k[i]);
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sel_scene;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        ThemeYpFragment themeYpFragment = this.j;
        if (themeYpFragment != null) {
            themeYpFragment.onActivityResult(i, i2, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_zt_gl, R.id.tv_ts})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131365548) {
            l();
            TsActivity.F(this);
        } else {
            if (id != 2131365720) {
                return;
            }
            l();
            TemplateManageActivity.O(this);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        int i = this.g;
        if (i == 1) {
            glide.r_.a.g.f.a = false;
        }
        if (i == 2) {
            glide.r_.a.g.f.a = true;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        if (this.g == 1) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j1(), new b());
        } else {
            K();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        int i = this.g;
        if (i == 1) {
            this.e.setTitle("直播场景组");
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("douyin_tuiliu");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new a(this));
        } else if (i == 2) {
            this.e.setTitle("拍视频");
        }
        this.e.f(0);
        this.e.setIvBg(2131099969);
        this.e.a();
        glide.r_.a.g.a.a();
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("type", 1);
    }
}
