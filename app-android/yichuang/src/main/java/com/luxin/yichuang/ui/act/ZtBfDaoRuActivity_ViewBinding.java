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
public class ZtBfDaoRuActivity_ViewBinding implements Unbinder {
    public ZtBfDaoRuActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZtBfDaoRuActivity a;

        public a(ZtBfDaoRuActivity_ViewBinding ztBfDaoRuActivity_ViewBinding, ZtBfDaoRuActivity ztBfDaoRuActivity) {
            this.a = ztBfDaoRuActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ZtBfDaoRuActivity_ViewBinding(ZtBfDaoRuActivity ztBfDaoRuActivity, View view) {
        this.a = ztBfDaoRuActivity;
        ztBfDaoRuActivity.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_start_bf, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ztBfDaoRuActivity));
    }

    @CallSuper
    public void unbind() {
        ZtBfDaoRuActivity ztBfDaoRuActivity = this.a;
        if (ztBfDaoRuActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ztBfDaoRuActivity.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
