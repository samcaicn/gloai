package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SupportingTaibenPop_ViewBinding implements Unbinder {
    public SupportingTaibenPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SupportingTaibenPop a;

        public a(SupportingTaibenPop_ViewBinding supportingTaibenPop_ViewBinding, SupportingTaibenPop supportingTaibenPop) {
            this.a = supportingTaibenPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SupportingTaibenPop_ViewBinding(SupportingTaibenPop supportingTaibenPop, View view) {
        this.a = supportingTaibenPop;
        supportingTaibenPop.tvTiTle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTiTle'", TextView.class);
        supportingTaibenPop.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, supportingTaibenPop));
    }

    @CallSuper
    public void unbind() {
        SupportingTaibenPop supportingTaibenPop = this.a;
        if (supportingTaibenPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        supportingTaibenPop.tvTiTle = null;
        supportingTaibenPop.tvContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
