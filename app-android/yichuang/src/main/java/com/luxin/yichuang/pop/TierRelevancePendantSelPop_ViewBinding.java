package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierRelevancePendantSelPop_ViewBinding implements Unbinder {
    public TierRelevancePendantSelPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TierRelevancePendantSelPop a;

        public a(TierRelevancePendantSelPop_ViewBinding tierRelevancePendantSelPop_ViewBinding, TierRelevancePendantSelPop tierRelevancePendantSelPop) {
            this.a = tierRelevancePendantSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TierRelevancePendantSelPop a;

        public b(TierRelevancePendantSelPop_ViewBinding tierRelevancePendantSelPop_ViewBinding, TierRelevancePendantSelPop tierRelevancePendantSelPop) {
            this.a = tierRelevancePendantSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TierRelevancePendantSelPop_ViewBinding(TierRelevancePendantSelPop tierRelevancePendantSelPop, View view) {
        this.a = tierRelevancePendantSelPop;
        tierRelevancePendantSelPop.recyclerViewAddRelevance = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view_add_relevance, "field 'recyclerViewAddRelevance'", RecyclerView.class);
        tierRelevancePendantSelPop.tvTierName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tier_name, "field 'tvTierName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "field 'ivClose' and method 'onClick'");
        tierRelevancePendantSelPop.ivClose = (ImageView) Utils.castView(findRequiredView, 2131362404, "field 'ivClose'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tierRelevancePendantSelPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.view_line_add_pendant, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tierRelevancePendantSelPop));
    }

    @CallSuper
    public void unbind() {
        TierRelevancePendantSelPop tierRelevancePendantSelPop = this.a;
        if (tierRelevancePendantSelPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tierRelevancePendantSelPop.recyclerViewAddRelevance = null;
        tierRelevancePendantSelPop.tvTierName = null;
        tierRelevancePendantSelPop.ivClose = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
