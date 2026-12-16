package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBhSetPop_ViewBinding implements Unbinder {
    public TdScBhSetPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScBhSetPop a;

        public a(TdScBhSetPop_ViewBinding tdScBhSetPop_ViewBinding, TdScBhSetPop tdScBhSetPop) {
            this.a = tdScBhSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TdScBhSetPop a;

        public b(TdScBhSetPop_ViewBinding tdScBhSetPop_ViewBinding, TdScBhSetPop tdScBhSetPop) {
            this.a = tdScBhSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TdScBhSetPop a;

        public c(TdScBhSetPop_ViewBinding tdScBhSetPop_ViewBinding, TdScBhSetPop tdScBhSetPop) {
            this.a = tdScBhSetPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdScBhSetPop_ViewBinding(TdScBhSetPop tdScBhSetPop, View view) {
        this.a = tdScBhSetPop;
        tdScBhSetPop.ivCover1 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover1, "field 'ivCover1'", ImageView.class);
        tdScBhSetPop.ivCover2 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover2, "field 'ivCover2'", ImageView.class);
        tdScBhSetPop.ivCover3 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover3, "field 'ivCover3'", ImageView.class);
        tdScBhSetPop.ivCover4 = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover4, "field 'ivCover4'", ImageView.class);
        tdScBhSetPop.tvCjzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cjz_name, "field 'tvCjzName'", TextView.class);
        tdScBhSetPop.switchScBh = (Switch) Utils.findRequiredViewAsType(view, R.id.switch_sc_bh, "field 'switchScBh'", Switch.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScBhSetPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tdScBhSetPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131362404, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tdScBhSetPop));
    }

    @CallSuper
    public void unbind() {
        TdScBhSetPop tdScBhSetPop = this.a;
        if (tdScBhSetPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScBhSetPop.ivCover1 = null;
        tdScBhSetPop.ivCover2 = null;
        tdScBhSetPop.ivCover3 = null;
        tdScBhSetPop.ivCover4 = null;
        tdScBhSetPop.tvCjzName = null;
        tdScBhSetPop.switchScBh = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
