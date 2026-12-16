package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.github.chrisbanes.photoview.PhotoView;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordSavePhotoActivity_ViewBinding implements Unbinder {
    public RecordSavePhotoActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSavePhotoActivity a;

        public a(RecordSavePhotoActivity_ViewBinding recordSavePhotoActivity_ViewBinding, RecordSavePhotoActivity recordSavePhotoActivity) {
            this.a = recordSavePhotoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSavePhotoActivity a;

        public b(RecordSavePhotoActivity_ViewBinding recordSavePhotoActivity_ViewBinding, RecordSavePhotoActivity recordSavePhotoActivity) {
            this.a = recordSavePhotoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSavePhotoActivity a;

        public c(RecordSavePhotoActivity_ViewBinding recordSavePhotoActivity_ViewBinding, RecordSavePhotoActivity recordSavePhotoActivity) {
            this.a = recordSavePhotoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ RecordSavePhotoActivity a;

        public d(RecordSavePhotoActivity_ViewBinding recordSavePhotoActivity_ViewBinding, RecordSavePhotoActivity recordSavePhotoActivity) {
            this.a = recordSavePhotoActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public RecordSavePhotoActivity_ViewBinding(RecordSavePhotoActivity recordSavePhotoActivity, View view) {
        this.a = recordSavePhotoActivity;
        recordSavePhotoActivity.photoView = (PhotoView) Utils.findRequiredViewAsType(view, R.id.photoView, "field 'photoView'", PhotoView.class);
        recordSavePhotoActivity.llSave = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_save, "field 'llSave'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_anew, "field 'tvAnew' and method 'onClick'");
        recordSavePhotoActivity.tvAnew = (TextView) Utils.castView(findRequiredView, R.id.tv_anew, "field 'tvAnew'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, recordSavePhotoActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_save, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, recordSavePhotoActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_finish, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, recordSavePhotoActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_share, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, recordSavePhotoActivity));
    }

    @CallSuper
    public void unbind() {
        RecordSavePhotoActivity recordSavePhotoActivity = this.a;
        if (recordSavePhotoActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        recordSavePhotoActivity.photoView = null;
        recordSavePhotoActivity.llSave = null;
        recordSavePhotoActivity.tvAnew = null;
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
