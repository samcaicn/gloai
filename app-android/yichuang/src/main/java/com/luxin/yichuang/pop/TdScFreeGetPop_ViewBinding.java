package com.luxin.yichuang.pop;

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
public class TdScFreeGetPop_ViewBinding implements Unbinder {
    public TdScFreeGetPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScFreeGetPop a;

        public a(TdScFreeGetPop_ViewBinding tdScFreeGetPop_ViewBinding, TdScFreeGetPop tdScFreeGetPop) {
            this.a = tdScFreeGetPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public TdScFreeGetPop_ViewBinding(TdScFreeGetPop tdScFreeGetPop, View view) {
        this.a = tdScFreeGetPop;
        tdScFreeGetPop.tvState1 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_state1, "field 'tvState1'", TextView.class);
        tdScFreeGetPop.tvState2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_state2, "field 'tvState2'", TextView.class);
        tdScFreeGetPop.tvState3 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_state3, "field 'tvState3'", TextView.class);
        tdScFreeGetPop.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        tdScFreeGetPop.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_get, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScFreeGetPop));
    }

    @CallSuper
    public void unbind() {
        TdScFreeGetPop tdScFreeGetPop = this.a;
        if (tdScFreeGetPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScFreeGetPop.tvState1 = null;
        tdScFreeGetPop.tvState2 = null;
        tdScFreeGetPop.tvState3 = null;
        tdScFreeGetPop.checkbox = null;
        tdScFreeGetPop.tvXy = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
