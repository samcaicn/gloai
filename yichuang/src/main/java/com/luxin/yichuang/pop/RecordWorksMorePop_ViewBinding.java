package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksMorePop_ViewBinding implements Unbinder {
    public RecordWorksMorePop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RecordWorksMorePop a;

        public a(RecordWorksMorePop_ViewBinding recordWorksMorePop_ViewBinding, RecordWorksMorePop recordWorksMorePop) {
            this.a = recordWorksMorePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RecordWorksMorePop a;

        public b(RecordWorksMorePop_ViewBinding recordWorksMorePop_ViewBinding, RecordWorksMorePop recordWorksMorePop) {
            this.a = recordWorksMorePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ RecordWorksMorePop a;

        public c(RecordWorksMorePop_ViewBinding recordWorksMorePop_ViewBinding, RecordWorksMorePop recordWorksMorePop) {
            this.a = recordWorksMorePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ RecordWorksMorePop a;

        public d(RecordWorksMorePop_ViewBinding recordWorksMorePop_ViewBinding, RecordWorksMorePop recordWorksMorePop) {
            this.a = recordWorksMorePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RecordWorksMorePop_ViewBinding(RecordWorksMorePop recordWorksMorePop, View view) {
        this.a = recordWorksMorePop;
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, recordWorksMorePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_rename, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, recordWorksMorePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_share, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, recordWorksMorePop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_delete, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, recordWorksMorePop));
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
