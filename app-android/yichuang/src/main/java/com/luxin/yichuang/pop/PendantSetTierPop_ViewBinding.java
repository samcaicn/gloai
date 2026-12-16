package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantSetTierPop_ViewBinding implements Unbinder {
    public PendantSetTierPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PendantSetTierPop a;

        public a(PendantSetTierPop_ViewBinding pendantSetTierPop_ViewBinding, PendantSetTierPop pendantSetTierPop) {
            this.a = pendantSetTierPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PendantSetTierPop_ViewBinding(PendantSetTierPop pendantSetTierPop, View view) {
        this.a = pendantSetTierPop;
        pendantSetTierPop.ivReadyPendant = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_ready_pendant, "field 'ivReadyPendant'", NiceImageView.class);
        pendantSetTierPop.tvReadyPendantName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ready_pendant_name, "field 'tvReadyPendantName'", TextView.class);
        pendantSetTierPop.tvCurrentBgName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_current_bg_name, "field 'tvCurrentBgName'", TextView.class);
        pendantSetTierPop.rvPendantTier = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_pendant_tier, "field 'rvPendantTier'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pendantSetTierPop));
    }

    @CallSuper
    public void unbind() {
        PendantSetTierPop pendantSetTierPop = this.a;
        if (pendantSetTierPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantSetTierPop.ivReadyPendant = null;
        pendantSetTierPop.tvReadyPendantName = null;
        pendantSetTierPop.tvCurrentBgName = null;
        pendantSetTierPop.rvPendantTier = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
