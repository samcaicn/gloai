package com.luxin.yichuang.ui.act;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.theartofdev.edmodo.cropper.CropImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ImgCropActivity_ViewBinding implements Unbinder {
    public ImgCropActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ImgCropActivity a;

        public a(ImgCropActivity_ViewBinding imgCropActivity_ViewBinding, ImgCropActivity imgCropActivity) {
            this.a = imgCropActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ImgCropActivity_ViewBinding(ImgCropActivity imgCropActivity, View view) {
        this.a = imgCropActivity;
        imgCropActivity.cropImageView = (CropImageView) Utils.findRequiredViewAsType(view, 2131362021, "field 'cropImageView'", CropImageView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, imgCropActivity));
    }

    @CallSuper
    public void unbind() {
        ImgCropActivity imgCropActivity = this.a;
        if (imgCropActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        imgCropActivity.cropImageView = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
