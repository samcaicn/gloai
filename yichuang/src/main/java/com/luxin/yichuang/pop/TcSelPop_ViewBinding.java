package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcSelPop_ViewBinding implements Unbinder {
    public TcSelPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TcSelPop a;

        public a(TcSelPop_ViewBinding tcSelPop_ViewBinding, TcSelPop tcSelPop) {
            this.a = tcSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TcSelPop_ViewBinding(TcSelPop tcSelPop, View view) {
        this.a = tcSelPop;
        tcSelPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        tcSelPop.rvTc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tc, "field 'rvTc'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tcSelPop));
    }

    @CallSuper
    public void unbind() {
        TcSelPop tcSelPop = this.a;
        if (tcSelPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tcSelPop.llRootView = null;
        tcSelPop.rvTc = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
