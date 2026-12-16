package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiLoopActivity_ViewBinding implements Unbinder {
    public TieZhiLoopActivity a;

    @UiThread
    public TieZhiLoopActivity_ViewBinding(TieZhiLoopActivity tieZhiLoopActivity, View view) {
        this.a = tieZhiLoopActivity;
        tieZhiLoopActivity.rgTzRxUpDown = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_tz_rx_up_down, "field 'rgTzRxUpDown'", RadioGroup.class);
        tieZhiLoopActivity.rgTzLoopMode = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_tz_loop_mode, "field 'rgTzLoopMode'", RadioGroup.class);
        tieZhiLoopActivity.rvTieZhi = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tie_zhi, "field 'rvTieZhi'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        TieZhiLoopActivity tieZhiLoopActivity = this.a;
        if (tieZhiLoopActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tieZhiLoopActivity.rgTzRxUpDown = null;
        tieZhiLoopActivity.rgTzLoopMode = null;
        tieZhiLoopActivity.rvTieZhi = null;
    }
}
