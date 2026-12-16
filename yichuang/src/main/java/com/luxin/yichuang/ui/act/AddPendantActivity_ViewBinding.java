package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantActivity_ViewBinding implements Unbinder {
    public AddPendantActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ AddPendantActivity a;

        public a(AddPendantActivity_ViewBinding addPendantActivity_ViewBinding, AddPendantActivity addPendantActivity) {
            this.a = addPendantActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public AddPendantActivity_ViewBinding(AddPendantActivity addPendantActivity, View view) {
        this.a = addPendantActivity;
        addPendantActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        addPendantActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        addPendantActivity.tvSelNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sel_num, "field 'tvSelNum'", TextView.class);
        addPendantActivity.ivNoSelBg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_no_sel_bg, "field 'ivNoSelBg'", ImageView.class);
        addPendantActivity.tvNoSelBg = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_sel_bg, "field 'tvNoSelBg'", TextView.class);
        addPendantActivity.rvSelPendant = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_sel_pendant, "field 'rvSelPendant'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_complete, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, addPendantActivity));
    }

    @CallSuper
    public void unbind() {
        AddPendantActivity addPendantActivity = this.a;
        if (addPendantActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addPendantActivity.tabLayout = null;
        addPendantActivity.viewPager = null;
        addPendantActivity.tvSelNum = null;
        addPendantActivity.ivNoSelBg = null;
        addPendantActivity.tvNoSelBg = null;
        addPendantActivity.rvSelPendant = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
