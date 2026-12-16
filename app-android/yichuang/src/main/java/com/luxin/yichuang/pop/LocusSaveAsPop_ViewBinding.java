package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusSaveAsPop_ViewBinding implements Unbinder {
    public LocusSaveAsPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSaveAsPop a;

        public a(LocusSaveAsPop_ViewBinding locusSaveAsPop_ViewBinding, LocusSaveAsPop locusSaveAsPop) {
            this.a = locusSaveAsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSaveAsPop a;

        public b(LocusSaveAsPop_ViewBinding locusSaveAsPop_ViewBinding, LocusSaveAsPop locusSaveAsPop) {
            this.a = locusSaveAsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LocusSaveAsPop a;

        public c(LocusSaveAsPop_ViewBinding locusSaveAsPop_ViewBinding, LocusSaveAsPop locusSaveAsPop) {
            this.a = locusSaveAsPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocusSaveAsPop_ViewBinding(LocusSaveAsPop locusSaveAsPop, View view) {
        this.a = locusSaveAsPop;
        locusSaveAsPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        locusSaveAsPop.editLocusName = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_locus_name, "field 'editLocusName'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locusSaveAsPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, locusSaveAsPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, locusSaveAsPop));
    }

    @CallSuper
    public void unbind() {
        LocusSaveAsPop locusSaveAsPop = this.a;
        if (locusSaveAsPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locusSaveAsPop.tvTipTitle = null;
        locusSaveAsPop.editLocusName = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
