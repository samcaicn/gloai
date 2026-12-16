package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeInfoActivity_ViewBinding implements Unbinder {
    public MeInfoActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MeInfoActivity a;

        public a(MeInfoActivity_ViewBinding meInfoActivity_ViewBinding, MeInfoActivity meInfoActivity) {
            this.a = meInfoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MeInfoActivity_ViewBinding(MeInfoActivity meInfoActivity, View view) {
        this.a = meInfoActivity;
        meInfoActivity.tvPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_phone, "field 'tvPhone'", TextView.class);
        meInfoActivity.tvBindWx = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_bind_wx, "field 'tvBindWx'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_skip_bind, "field 'tvSkipBind' and method 'onClick'");
        meInfoActivity.tvSkipBind = (TextView) Utils.castView(findRequiredView, R.id.tv_skip_bind, "field 'tvSkipBind'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, meInfoActivity));
    }

    @CallSuper
    public void unbind() {
        MeInfoActivity meInfoActivity = this.a;
        if (meInfoActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        meInfoActivity.tvPhone = null;
        meInfoActivity.tvBindWx = null;
        meInfoActivity.tvSkipBind = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
