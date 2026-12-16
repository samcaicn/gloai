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
public class TsActivity_ViewBinding implements Unbinder {
    public TsActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TsActivity a;

        public a(TsActivity_ViewBinding tsActivity_ViewBinding, TsActivity tsActivity) {
            this.a = tsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TsActivity_ViewBinding(TsActivity tsActivity, View view) {
        this.a = tsActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_yj, "field 'tvYj' and method 'onClick'");
        tsActivity.tvYj = (TextView) Utils.castView(findRequiredView, R.id.tv_yj, "field 'tvYj'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tsActivity));
    }

    @CallSuper
    public void unbind() {
        TsActivity tsActivity = this.a;
        if (tsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tsActivity.tvYj = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
