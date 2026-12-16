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
public class FenShenAddSelPop_ViewBinding implements Unbinder {
    public FenShenAddSelPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ FenShenAddSelPop a;

        public a(FenShenAddSelPop_ViewBinding fenShenAddSelPop_ViewBinding, FenShenAddSelPop fenShenAddSelPop) {
            this.a = fenShenAddSelPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public FenShenAddSelPop_ViewBinding(FenShenAddSelPop fenShenAddSelPop, View view) {
        this.a = fenShenAddSelPop;
        fenShenAddSelPop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, fenShenAddSelPop));
    }

    @CallSuper
    public void unbind() {
        FenShenAddSelPop fenShenAddSelPop = this.a;
        if (fenShenAddSelPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        fenShenAddSelPop.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
