package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenDetailsActivity_ViewBinding implements Unbinder {
    public TaibenDetailsActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenDetailsActivity a;

        public a(TaibenDetailsActivity_ViewBinding taibenDetailsActivity_ViewBinding, TaibenDetailsActivity taibenDetailsActivity) {
            this.a = taibenDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenDetailsActivity a;

        public b(TaibenDetailsActivity_ViewBinding taibenDetailsActivity_ViewBinding, TaibenDetailsActivity taibenDetailsActivity) {
            this.a = taibenDetailsActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TaibenDetailsActivity_ViewBinding(TaibenDetailsActivity taibenDetailsActivity, View view) {
        this.a = taibenDetailsActivity;
        taibenDetailsActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_taiben_edit, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, taibenDetailsActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_start_inscription, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, taibenDetailsActivity));
    }

    @CallSuper
    public void unbind() {
        TaibenDetailsActivity taibenDetailsActivity = this.a;
        if (taibenDetailsActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        taibenDetailsActivity.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
