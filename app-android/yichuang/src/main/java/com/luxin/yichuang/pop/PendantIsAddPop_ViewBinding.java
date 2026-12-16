package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantIsAddPop_ViewBinding implements Unbinder {
    public PendantIsAddPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PendantIsAddPop a;

        public a(PendantIsAddPop_ViewBinding pendantIsAddPop_ViewBinding, PendantIsAddPop pendantIsAddPop) {
            this.a = pendantIsAddPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PendantIsAddPop a;

        public b(PendantIsAddPop_ViewBinding pendantIsAddPop_ViewBinding, PendantIsAddPop pendantIsAddPop) {
            this.a = pendantIsAddPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PendantIsAddPop a;

        public c(PendantIsAddPop_ViewBinding pendantIsAddPop_ViewBinding, PendantIsAddPop pendantIsAddPop) {
            this.a = pendantIsAddPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PendantIsAddPop_ViewBinding(PendantIsAddPop pendantIsAddPop, View view) {
        this.a = pendantIsAddPop;
        pendantIsAddPop.ivTemplateCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_template_cover, "field 'ivTemplateCover'", ImageView.class);
        pendantIsAddPop.tvName = (TextView) Utils.findRequiredViewAsType(view, 2131365057, "field 'tvName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_add, "field 'tvAdd' and method 'onClick'");
        pendantIsAddPop.tvAdd = (TextView) Utils.castView(findRequiredView, R.id.tv_add, "field 'tvAdd'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pendantIsAddPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, pendantIsAddPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, pendantIsAddPop));
    }

    @CallSuper
    public void unbind() {
        PendantIsAddPop pendantIsAddPop = this.a;
        if (pendantIsAddPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantIsAddPop.ivTemplateCover = null;
        pendantIsAddPop.tvName = null;
        pendantIsAddPop.tvAdd = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
