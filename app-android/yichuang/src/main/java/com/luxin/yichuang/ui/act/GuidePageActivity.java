package com.luxin.yichuang.ui.act;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GuideViewPagerAdapter;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.ui.fragment.GuidePageFragment1;
import com.six.common.view.NoScrollViewPager;
import f.r.a.p.g;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageActivity extends MyActivity {
    public final List<Fragment> i = new ArrayList();
    public float j;
    public int k;

    @BindView(R.id.ll_dot)
    public LinearLayout llDot;

    @BindView(R.id.guide_viewpager)
    public NoScrollViewPager mGuideViewPager;

    @BindView(R.id.tv_left_move)
    public TextView tvLeftMove;

    @BindView(R.id.tv_next_page)
    public TextView tvNextPage;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f2, int i2) {
        }

        public void onPageSelected(int i) {
            GuidePageActivity.this.k = i;
            if (i == GuidePageActivity.this.i.size() - 1) {
                GuidePageActivity.this.tvNextPage.setText("立即开始");
            } else {
                GuidePageActivity.this.tvNextPage.setText("下一步");
            }
            if (GuidePageActivity.this.i.size() > 0) {
                for (int i2 = 0; i2 < GuidePageActivity.this.llDot.getChildCount(); i2++) {
                    GuidePageActivity.this.llDot.getChildAt(i2).setEnabled(false);
                    if (i == i2) {
                        GuidePageActivity.this.llDot.getChildAt(i2).setEnabled(true);
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 || GuidePageActivity.this.mGuideViewPager.getCurrentItem() != GuidePageActivity.this.i.size() - 1 || GuidePageActivity.this.j - motionEvent.getRawX() <= 50.0f) {
                    return false;
                }
                GuidePageActivity.this.l0();
                return false;
            }
            GuidePageActivity.this.j = motionEvent.getRawX();
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GuidePageActivity.c0(GuidePageActivity.this);
            if (GuidePageActivity.this.k >= GuidePageActivity.this.i.size()) {
                GuidePageActivity.this.l0();
            } else {
                GuidePageActivity guidePageActivity = GuidePageActivity.this;
                guidePageActivity.j0(guidePageActivity.k);
            }
        }
    }

    public static /* synthetic */ int c0(GuidePageActivity guidePageActivity) {
        int i = guidePageActivity.k;
        guidePageActivity.k = i + 1;
        return i;
    }

    public static void k0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) GuidePageActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        GuidePageFragment1 o = GuidePageFragment1.o(1);
        GuidePageFragment1 o2 = GuidePageFragment1.o(2);
        GuidePageFragment1 o3 = GuidePageFragment1.o(3);
        this.i.add(o);
        this.i.add(o2);
        this.i.add(o3);
        this.llDot.removeAllViews();
        if (this.i.size() > 1) {
            for (int i = 0; i < this.i.size(); i++) {
                l();
                ImageView imageView = new ImageView(this);
                imageView.setEnabled(false);
                if (i == 0) {
                    imageView.setEnabled(true);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(f.w.a.m.c.i(5.0f), 0, f.w.a.m.c.i(5.0f), 0);
                imageView.setLayoutParams(layoutParams);
                imageView.setImageResource(R.drawable.sel_banner_dot2);
                this.llDot.addView(imageView);
            }
        }
        this.mGuideViewPager.setAdapter(new GuideViewPagerAdapter(getSupportFragmentManager(), this.i));
        this.mGuideViewPager.setOffscreenPageLimit(this.i.size());
        this.tvNextPage.setText("下一步");
        j0(0);
    }

    public final void j0(int i) {
        NoScrollViewPager noScrollViewPager = this.mGuideViewPager;
        if (noScrollViewPager != null) {
            noScrollViewPager.setCurrentItem(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        f.w.a.b.b.F(f.w.a.b.b.a() + 1);
        l();
        MainActivity.C1(this);
        finish();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_guide_page;
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        i0();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void q() {
        g.a(this.tvLeftMove);
        this.mGuideViewPager.setNoScroll(false);
        this.mGuideViewPager.addOnPageChangeListener(new a());
        this.mGuideViewPager.setOnTouchListener(new b());
        this.tvNextPage.setOnClickListener(new c());
    }
}
