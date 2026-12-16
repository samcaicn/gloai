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
public class YunJinPop_ViewBinding implements Unbinder {
    public YunJinPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinPop a;

        public a(YunJinPop_ViewBinding yunJinPop_ViewBinding, YunJinPop yunJinPop) {
            this.a = yunJinPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinPop a;

        public b(YunJinPop_ViewBinding yunJinPop_ViewBinding, YunJinPop yunJinPop) {
            this.a = yunJinPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinPop a;

        public c(YunJinPop_ViewBinding yunJinPop_ViewBinding, YunJinPop yunJinPop) {
            this.a = yunJinPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YunJinPop_ViewBinding(YunJinPop yunJinPop, View view) {
        this.a = yunJinPop;
        yunJinPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        yunJinPop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_yun_jin_gl, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, yunJinPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, yunJinPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, yunJinPop));
    }

    @CallSuper
    public void unbind() {
        YunJinPop yunJinPop = this.a;
        if (yunJinPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        yunJinPop.llRootView = null;
        yunJinPop.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
