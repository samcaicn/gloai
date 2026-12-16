package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewActivity2_ViewBinding implements Unbinder {
    public PreviewActivity2 a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PreviewActivity2 a;

        public a(PreviewActivity2_ViewBinding previewActivity2_ViewBinding, PreviewActivity2 previewActivity2) {
            this.a = previewActivity2;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PreviewActivity2_ViewBinding(PreviewActivity2 previewActivity2, View view) {
        this.a = previewActivity2;
        previewActivity2.viewPager = (ViewPager2) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager2.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_save, "field 'ivSave' and method 'onClick'");
        previewActivity2.ivSave = (ImageView) Utils.castView(findRequiredView, R.id.iv_save, "field 'ivSave'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, previewActivity2));
        previewActivity2.rvPhoto = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_photo, "field 'rvPhoto'", RecyclerView.class);
        previewActivity2.llBottom = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_bottom, "field 'llBottom'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        PreviewActivity2 previewActivity2 = this.a;
        if (previewActivity2 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        previewActivity2.viewPager = null;
        previewActivity2.ivSave = null;
        previewActivity2.rvPhoto = null;
        previewActivity2.llBottom = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
