package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareZtActivity_ViewBinding implements Unbinder {
    public ShareZtActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtActivity a;

        public a(ShareZtActivity_ViewBinding shareZtActivity_ViewBinding, ShareZtActivity shareZtActivity) {
            this.a = shareZtActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtActivity a;

        public b(ShareZtActivity_ViewBinding shareZtActivity_ViewBinding, ShareZtActivity shareZtActivity) {
            this.a = shareZtActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ShareZtActivity a;

        public c(ShareZtActivity_ViewBinding shareZtActivity_ViewBinding, ShareZtActivity shareZtActivity) {
            this.a = shareZtActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ShareZtActivity_ViewBinding(ShareZtActivity shareZtActivity, View view) {
        this.a = shareZtActivity;
        shareZtActivity.rvBg = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_bg, "field 'rvBg'", RecyclerView.class);
        shareZtActivity.tvInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_info, "field 'tvInfo'", TextView.class);
        shareZtActivity.tvShareFileInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_share_file_info, "field 'tvShareFileInfo'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_share_wx, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shareZtActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_share_dd, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shareZtActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_share_bd, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, shareZtActivity));
    }

    @CallSuper
    public void unbind() {
        ShareZtActivity shareZtActivity = this.a;
        if (shareZtActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shareZtActivity.rvBg = null;
        shareZtActivity.tvInfo = null;
        shareZtActivity.tvShareFileInfo = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
