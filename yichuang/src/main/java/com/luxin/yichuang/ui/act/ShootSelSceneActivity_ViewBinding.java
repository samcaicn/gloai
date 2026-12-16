package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.GuidePageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSelSceneActivity_ViewBinding implements Unbinder {
    public ShootSelSceneActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShootSelSceneActivity a;

        public a(ShootSelSceneActivity_ViewBinding shootSelSceneActivity_ViewBinding, ShootSelSceneActivity shootSelSceneActivity) {
            this.a = shootSelSceneActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShootSelSceneActivity a;

        public b(ShootSelSceneActivity_ViewBinding shootSelSceneActivity_ViewBinding, ShootSelSceneActivity shootSelSceneActivity) {
            this.a = shootSelSceneActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ShootSelSceneActivity_ViewBinding(ShootSelSceneActivity shootSelSceneActivity, View view) {
        this.a = shootSelSceneActivity;
        shootSelSceneActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        shootSelSceneActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_zt_gl, "field 'tvZtGl' and method 'onClick'");
        shootSelSceneActivity.tvZtGl = (TextView) Utils.castView(findRequiredView, R.id.tv_zt_gl, "field 'tvZtGl'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shootSelSceneActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_ts, "field 'tvTs' and method 'onClick'");
        shootSelSceneActivity.tvTs = (TextView) Utils.castView(findRequiredView2, R.id.tv_ts, "field 'tvTs'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shootSelSceneActivity));
        shootSelSceneActivity.guidePageView = (GuidePageView) Utils.findRequiredViewAsType(view, R.id.guidePageView, "field 'guidePageView'", GuidePageView.class);
    }

    @CallSuper
    public void unbind() {
        ShootSelSceneActivity shootSelSceneActivity = this.a;
        if (shootSelSceneActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shootSelSceneActivity.tabLayout = null;
        shootSelSceneActivity.viewPager = null;
        shootSelSceneActivity.tvZtGl = null;
        shootSelSceneActivity.tvTs = null;
        shootSelSceneActivity.guidePageView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
