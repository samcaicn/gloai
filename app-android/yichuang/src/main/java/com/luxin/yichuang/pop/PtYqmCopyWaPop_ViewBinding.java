package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PtYqmCopyWaPop_ViewBinding implements Unbinder {
    public PtYqmCopyWaPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PtYqmCopyWaPop a;

        public a(PtYqmCopyWaPop_ViewBinding ptYqmCopyWaPop_ViewBinding, PtYqmCopyWaPop ptYqmCopyWaPop) {
            this.a = ptYqmCopyWaPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PtYqmCopyWaPop a;

        public b(PtYqmCopyWaPop_ViewBinding ptYqmCopyWaPop_ViewBinding, PtYqmCopyWaPop ptYqmCopyWaPop) {
            this.a = ptYqmCopyWaPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ PtYqmCopyWaPop a;

        public c(PtYqmCopyWaPop_ViewBinding ptYqmCopyWaPop_ViewBinding, PtYqmCopyWaPop ptYqmCopyWaPop) {
            this.a = ptYqmCopyWaPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PtYqmCopyWaPop_ViewBinding(PtYqmCopyWaPop ptYqmCopyWaPop, View view) {
        this.a = ptYqmCopyWaPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_copy_wa1, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ptYqmCopyWaPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_copy_wa2, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ptYqmCopyWaPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ptYqmCopyWaPop));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
