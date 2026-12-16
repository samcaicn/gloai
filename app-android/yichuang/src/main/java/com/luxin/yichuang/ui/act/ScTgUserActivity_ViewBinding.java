package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgUserActivity_ViewBinding implements Unbinder {
    public ScTgUserActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgUserActivity a;

        public a(ScTgUserActivity_ViewBinding scTgUserActivity_ViewBinding, ScTgUserActivity scTgUserActivity) {
            this.a = scTgUserActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgUserActivity a;

        public b(ScTgUserActivity_ViewBinding scTgUserActivity_ViewBinding, ScTgUserActivity scTgUserActivity) {
            this.a = scTgUserActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScTgUserActivity_ViewBinding(ScTgUserActivity scTgUserActivity, View view) {
        this.a = scTgUserActivity;
        scTgUserActivity.ivTgUserTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_user_tx, "field 'ivTgUserTx'", ImageView.class);
        scTgUserActivity.tvTgUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_user_name, "field 'tvTgUserName'", TextView.class);
        scTgUserActivity.tvTgNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_num, "field 'tvTgNum'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_gz, "field 'llGz' and method 'onClick'");
        scTgUserActivity.llGz = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_gz, "field 'llGz'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgUserActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_no_gz, "field 'tvNoGz' and method 'onClick'");
        scTgUserActivity.tvNoGz = (TextView) Utils.castView(findRequiredView2, R.id.tv_no_gz, "field 'tvNoGz'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgUserActivity));
        scTgUserActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        scTgUserActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        ScTgUserActivity scTgUserActivity = this.a;
        if (scTgUserActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgUserActivity.ivTgUserTx = null;
        scTgUserActivity.tvTgUserName = null;
        scTgUserActivity.tvTgNum = null;
        scTgUserActivity.llGz = null;
        scTgUserActivity.tvNoGz = null;
        scTgUserActivity.tabLayout = null;
        scTgUserActivity.viewPager = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
