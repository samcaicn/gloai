package com.luxin.yichuang.view;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockView_ViewBinding implements Unbinder {
    public ClockView a;

    @UiThread
    public ClockView_ViewBinding(ClockView clockView, View view) {
        this.a = clockView;
        clockView.llClock = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_clock, "field 'llClock'", LinearLayout.class);
        clockView.llTime = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_time, "field 'llTime'", LinearLayout.class);
        clockView.tvClockTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_clock_time, "field 'tvClockTime'", TextView.class);
        clockView.tvClockDate = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_clock_date, "field 'tvClockDate'", TextView.class);
        clockView.rvWeek = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_week, "field 'rvWeek'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ClockView clockView = this.a;
        if (clockView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        clockView.llClock = null;
        clockView.llTime = null;
        clockView.tvClockTime = null;
        clockView.tvClockDate = null;
        clockView.rvWeek = null;
    }
}
