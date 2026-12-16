package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenLibraryActivity_ViewBinding implements Unbinder {
    public TaibenLibraryActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TaibenLibraryActivity a;

        public a(TaibenLibraryActivity_ViewBinding taibenLibraryActivity_ViewBinding, TaibenLibraryActivity taibenLibraryActivity) {
            this.a = taibenLibraryActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TaibenLibraryActivity_ViewBinding(TaibenLibraryActivity taibenLibraryActivity, View view) {
        this.a = taibenLibraryActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_help, "field 'tvHelp' and method 'onClick'");
        taibenLibraryActivity.tvHelp = (TextView) Utils.castView(findRequiredView, R.id.tv_help, "field 'tvHelp'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, taibenLibraryActivity));
    }

    @CallSuper
    public void unbind() {
        TaibenLibraryActivity taibenLibraryActivity = this.a;
        if (taibenLibraryActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        taibenLibraryActivity.tvHelp = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
