package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.bean.TgScGzBean;
import com.luxin.yichuang.net.requestBean.TgScRequest;
import com.luxin.yichuang.ui.fragment.MaterialVipTgUserFragment;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgUserActivity extends BaseActivity {
    public String g;
    public TgScGzBean h;

    @BindView(R.id.iv_tg_user_tx)
    public ImageView ivTgUserTx;

    @BindView(R.id.ll_gz)
    public LinearLayout llGz;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_no_gz)
    public TextView tvNoGz;

    @BindView(R.id.tv_tg_num)
    public TextView tvTgNum;

    @BindView(R.id.tv_tg_user_name)
    public TextView tvTgUserName;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TabLayout.OnTabSelectedListener {
        public a() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            tab.getPosition();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgUserActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (ScTgUserActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + tab.getPosition());
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = ScTgUserActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScTgUserActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = ScTgUserActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<TgScGzBean>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgScGzBean> baseObjectResponse) {
            ScTgUserActivity scTgUserActivity = ScTgUserActivity.this;
            if (scTgUserActivity.tvTgUserName == null) {
                return;
            }
            scTgUserActivity.h = baseObjectResponse.getData();
            if (ScTgUserActivity.this.h.getFollow() == 0) {
                ScTgUserActivity.this.llGz.setVisibility(0);
            } else if (ScTgUserActivity.this.h.getFollow() == 1) {
                ScTgUserActivity.this.tvNoGz.setVisibility(0);
            }
            ScTgUserActivity scTgUserActivity2 = ScTgUserActivity.this;
            scTgUserActivity2.l();
            glide.g_.a.b.w(scTgUserActivity2).t(ScTgUserActivity.this.h.getHeadImage()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(ScTgUserActivity.this.ivTgUserTx);
            ScTgUserActivity.this.tvTgNum.setText(ScTgUserActivity.this.h.getCount() + "个素材");
            ScTgUserActivity scTgUserActivity3 = ScTgUserActivity.this;
            scTgUserActivity3.tvTgUserName.setText(scTgUserActivity3.h.getName());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<Object>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (ScTgUserActivity.this.tvTgUserName == null) {
                return;
            }
            glide.w_.a.m.b.f("关注成功");
            ScTgUserActivity.this.llGz.setVisibility(8);
            ScTgUserActivity.this.tvNoGz.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (ScTgUserActivity.this.tvTgUserName == null) {
                return;
            }
            glide.w_.a.m.b.f("关注已取消");
            ScTgUserActivity.this.llGz.setVisibility(0);
            ScTgUserActivity.this.tvNoGz.setVisibility(8);
        }
    }

    public static void H(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ScTgUserActivity.class);
        intent.putExtra("userId", str);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_user;
    }

    @OnClick({R.id.ll_gz, R.id.tv_no_gz})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363157) {
            TgScRequest tgScRequest = new TgScRequest();
            tgScRequest.setUserId(this.g);
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).r1(tgScRequest).f(k()), new c());
        } else {
            if (id != 2131365075) {
                return;
            }
            TgScRequest tgScRequest2 = new TgScRequest();
            tgScRequest2.setUserId(this.g);
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x2(tgScRequest2).f(k()), new d());
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        TgScRequest tgScRequest = new TgScRequest();
        tgScRequest.setUserId(this.g);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).S2(tgScRequest).f(k()), new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("个人主页");
        this.llGz.setVisibility(8);
        this.tvNoGz.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        arrayList.add(MaterialVipTgUserFragment.y(0, this.g));
        arrayList.add(MaterialVipTgUserFragment.y(1, this.g));
        arrayList.add(MaterialVipTgUserFragment.y(2, this.g));
        arrayList.add(MaterialVipTgUserFragment.y(3, this.g));
        arrayList.add(MaterialVipTgUserFragment.y(4, this.g));
        arrayList.add(MaterialVipTgUserFragment.y(5, this.g));
        this.viewPager.setAdapter(new TabFragmentAdapter(getSupportFragmentManager(), arrayList, new String[]{"全部", "场景组", "场景", "视频挂件", "图片挂件", "SVGA特效"}));
        this.viewPager.setOffscreenPageLimit(arrayList.size());
        this.tabLayout.setupWithViewPager(this.viewPager);
        this.tabLayout.addOnTabSelectedListener(new a());
        TabLayout.Tab tabAt = this.tabLayout.getTabAt(0);
        if (tabAt.getCustomView() == null) {
            tabAt.setCustomView(R.layout.tab_text_layout);
        }
        TextView textView = (TextView) tabAt.getCustomView().findViewById(android.R.id.text1);
        l();
        textView.setTextAppearance(this, R.style.TabSel2);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("userId");
    }
}
