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
public class FenShenPop_ViewBinding implements Unbinder {
    public FenShenPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ FenShenPop a;

        public a(FenShenPop_ViewBinding fenShenPop_ViewBinding, FenShenPop fenShenPop) {
            this.a = fenShenPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ FenShenPop a;

        public b(FenShenPop_ViewBinding fenShenPop_ViewBinding, FenShenPop fenShenPop) {
            this.a = fenShenPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public FenShenPop_ViewBinding(FenShenPop fenShenPop, View view) {
        this.a = fenShenPop;
        fenShenPop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        fenShenPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_fen_shen_sm, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, fenShenPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, fenShenPop));
    }

    @CallSuper
    public void unbind() {
        FenShenPop fenShenPop = this.a;
        if (fenShenPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        fenShenPop.recyclerView = null;
        fenShenPop.llRootView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
