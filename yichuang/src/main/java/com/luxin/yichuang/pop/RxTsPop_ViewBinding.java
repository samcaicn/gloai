package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RxTsPop_ViewBinding implements Unbinder {
    public RxTsPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RxTsPop a;

        public a(RxTsPop_ViewBinding rxTsPop_ViewBinding, RxTsPop rxTsPop) {
            this.a = rxTsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RxTsPop a;

        public b(RxTsPop_ViewBinding rxTsPop_ViewBinding, RxTsPop rxTsPop) {
            this.a = rxTsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RxTsPop_ViewBinding(RxTsPop rxTsPop, View view) {
        this.a = rxTsPop;
        rxTsPop.rvTs = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_ts, "field 'rvTs'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, rxTsPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, rxTsPop));
    }

    @CallSuper
    public void unbind() {
        RxTsPop rxTsPop = this.a;
        if (rxTsPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        rxTsPop.rvTs = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
