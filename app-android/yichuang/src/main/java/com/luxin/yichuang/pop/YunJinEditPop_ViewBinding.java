package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinEditPop_ViewBinding implements Unbinder {
    public YunJinEditPop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinEditPop a;

        public a(YunJinEditPop_ViewBinding yunJinEditPop_ViewBinding, YunJinEditPop yunJinEditPop) {
            this.a = yunJinEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinEditPop a;

        public b(YunJinEditPop_ViewBinding yunJinEditPop_ViewBinding, YunJinEditPop yunJinEditPop) {
            this.a = yunJinEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinEditPop a;

        public c(YunJinEditPop_ViewBinding yunJinEditPop_ViewBinding, YunJinEditPop yunJinEditPop) {
            this.a = yunJinEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ YunJinEditPop a;

        public d(YunJinEditPop_ViewBinding yunJinEditPop_ViewBinding, YunJinEditPop yunJinEditPop) {
            this.a = yunJinEditPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YunJinEditPop_ViewBinding(YunJinEditPop yunJinEditPop, View view) {
        this.a = yunJinEditPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_fold, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, yunJinEditPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_change_name, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, yunJinEditPop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_change_index, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, yunJinEditPop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_delete, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, yunJinEditPop));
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
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
