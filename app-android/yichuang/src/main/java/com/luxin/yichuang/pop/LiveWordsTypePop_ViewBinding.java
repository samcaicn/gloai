package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveWordsTypePop_ViewBinding implements Unbinder {
    public LiveWordsTypePop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LiveWordsTypePop a;

        public a(LiveWordsTypePop_ViewBinding liveWordsTypePop_ViewBinding, LiveWordsTypePop liveWordsTypePop) {
            this.a = liveWordsTypePop;
        }

        public void doClick(View view) {
            this.a.onClick();
        }
    }

    @UiThread
    public LiveWordsTypePop_ViewBinding(LiveWordsTypePop liveWordsTypePop, View view) {
        this.a = liveWordsTypePop;
        liveWordsTypePop.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, liveWordsTypePop));
    }

    @CallSuper
    public void unbind() {
        LiveWordsTypePop liveWordsTypePop = this.a;
        if (liveWordsTypePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        liveWordsTypePop.recyclerView = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
