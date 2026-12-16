package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjDetailsActivity_ViewBinding implements Unbinder {
    public HbCjDetailsActivity a;

    @UiThread
    public HbCjDetailsActivity_ViewBinding(HbCjDetailsActivity hbCjDetailsActivity, View view) {
        this.a = hbCjDetailsActivity;
        hbCjDetailsActivity.ivTopBg = (ImageView) Utils.findRequiredViewAsType(view, 2131362840, "field 'ivTopBg'", ImageView.class);
        hbCjDetailsActivity.tvContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'tvContent'", TextView.class);
        hbCjDetailsActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        hbCjDetailsActivity.rvTheme = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_theme, "field 'rvTheme'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        HbCjDetailsActivity hbCjDetailsActivity = this.a;
        if (hbCjDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        hbCjDetailsActivity.ivTopBg = null;
        hbCjDetailsActivity.tvContent = null;
        hbCjDetailsActivity.recyclerView = null;
        hbCjDetailsActivity.rvTheme = null;
    }
}
