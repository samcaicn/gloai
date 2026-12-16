package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LogoffActivity_ViewBinding implements Unbinder {
    public LogoffActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LogoffActivity a;

        public a(LogoffActivity_ViewBinding logoffActivity_ViewBinding, LogoffActivity logoffActivity) {
            this.a = logoffActivity;
        }

        public void doClick(View view) {
            this.a.onClick();
        }
    }

    @UiThread
    public LogoffActivity_ViewBinding(LogoffActivity logoffActivity, View view) {
        this.a = logoffActivity;
        logoffActivity.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_logoff, "field 'tvLogoff' and method 'onClick'");
        logoffActivity.tvLogoff = (TextView) Utils.castView(findRequiredView, R.id.tv_logoff, "field 'tvLogoff'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, logoffActivity));
        logoffActivity.tvVipInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_vip_info, "field 'tvVipInfo'", TextView.class);
        logoffActivity.tvTip2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tip2, "field 'tvTip2'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        LogoffActivity logoffActivity = this.a;
        if (logoffActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        logoffActivity.checkbox = null;
        logoffActivity.tvLogoff = null;
        logoffActivity.tvVipInfo = null;
        logoffActivity.tvTip2 = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
