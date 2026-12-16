package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.CSwipeRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenFragment_ViewBinding implements Unbinder {
    public TaibenFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenFragment a;

        public a(TaibenFragment_ViewBinding taibenFragment_ViewBinding, TaibenFragment taibenFragment) {
            this.a = taibenFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TaibenFragment_ViewBinding(TaibenFragment taibenFragment, View view) {
        this.a = taibenFragment;
        taibenFragment.mCSwipeRefreshLayout = (CSwipeRefreshLayout) Utils.findRequiredViewAsType(view, R.id.cswipeRefreshLayout, "field 'mCSwipeRefreshLayout'", CSwipeRefreshLayout.class);
        taibenFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_add_taiben, "field 'rlAddTaiben' and method 'onClick'");
        taibenFragment.rlAddTaiben = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_add_taiben, "field 'rlAddTaiben'", RelativeLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, taibenFragment));
    }

    @CallSuper
    public void unbind() {
        TaibenFragment taibenFragment = this.a;
        if (taibenFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        taibenFragment.mCSwipeRefreshLayout = null;
        taibenFragment.recyclerView = null;
        taibenFragment.rlAddTaiben = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
