package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjHsPop_ViewBinding implements Unbinder {
    public UseCjHsPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjHsPop a;

        public a(UseCjHsPop_ViewBinding useCjHsPop_ViewBinding, UseCjHsPop useCjHsPop) {
            this.a = useCjHsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ UseCjHsPop a;

        public b(UseCjHsPop_ViewBinding useCjHsPop_ViewBinding, UseCjHsPop useCjHsPop) {
            this.a = useCjHsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public UseCjHsPop_ViewBinding(UseCjHsPop useCjHsPop, View view) {
        this.a = useCjHsPop;
        useCjHsPop.tvHs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_hs, "field 'tvHs'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_copy_hs, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, useCjHsPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, useCjHsPop));
    }

    @CallSuper
    public void unbind() {
        UseCjHsPop useCjHsPop = this.a;
        if (useCjHsPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        useCjHsPop.tvHs = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
