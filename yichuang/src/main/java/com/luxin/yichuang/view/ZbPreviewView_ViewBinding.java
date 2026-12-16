package com.luxin.yichuang.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbPreviewView_ViewBinding implements Unbinder {
    public ZbPreviewView a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ZbPreviewView a;

        public a(ZbPreviewView_ViewBinding zbPreviewView_ViewBinding, ZbPreviewView zbPreviewView) {
            this.a = zbPreviewView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ZbPreviewView a;

        public b(ZbPreviewView_ViewBinding zbPreviewView_ViewBinding, ZbPreviewView zbPreviewView) {
            this.a = zbPreviewView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ZbPreviewView_ViewBinding(ZbPreviewView zbPreviewView, View view) {
        this.a = zbPreviewView;
        zbPreviewView.viewState = Utils.findRequiredView(view, R.id.view_state, "field 'viewState'");
        zbPreviewView.ivTop = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_top, "field 'ivTop'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_sel_dy_or_ks, "field 'tvSelDyOrKs' and method 'onClick'");
        zbPreviewView.tvSelDyOrKs = (TextView) Utils.castView(findRequiredView, R.id.tv_sel_dy_or_ks, "field 'tvSelDyOrKs'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, zbPreviewView));
        zbPreviewView.ivBottom = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_bottom, "field 'ivBottom'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_close_preview, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, zbPreviewView));
    }

    @CallSuper
    public void unbind() {
        ZbPreviewView zbPreviewView = this.a;
        if (zbPreviewView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        zbPreviewView.viewState = null;
        zbPreviewView.ivTop = null;
        zbPreviewView.tvSelDyOrKs = null;
        zbPreviewView.ivBottom = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
