package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NotifyPop_ViewBinding extends CustomBasePop_ViewBinding {
    public NotifyPop d;

    @UiThread
    public NotifyPop_ViewBinding(NotifyPop notifyPop, View view) {
        super(notifyPop, view);
        this.d = notifyPop;
        notifyPop.tvTensMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_minute, "field 'tvTensMinute'", TextView.class);
        notifyPop.tvSingleMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_minute, "field 'tvSingleMinute'", TextView.class);
        notifyPop.tvTensSecond = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_second, "field 'tvTensSecond'", TextView.class);
        notifyPop.tvSingleSecond = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_second, "field 'tvSingleSecond'", TextView.class);
        notifyPop.tvTensMilli = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tens_milli, "field 'tvTensMilli'", TextView.class);
        notifyPop.tvSingleMilli = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_singe_milli, "field 'tvSingleMilli'", TextView.class);
    }

    @Override // com.luxin.yichuang.pop.CustomBasePop_ViewBinding
    public void unbind() {
        NotifyPop notifyPop = this.d;
        if (notifyPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.d = null;
        notifyPop.tvTensMinute = null;
        notifyPop.tvSingleMinute = null;
        notifyPop.tvTensSecond = null;
        notifyPop.tvSingleSecond = null;
        notifyPop.tvTensMilli = null;
        notifyPop.tvSingleMilli = null;
        super.unbind();
    }
}
