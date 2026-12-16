package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosPreviewFragment_ViewBinding implements Unbinder {
    public PhotosPreviewFragment a;

    @UiThread
    public PhotosPreviewFragment_ViewBinding(PhotosPreviewFragment photosPreviewFragment, View view) {
        this.a = photosPreviewFragment;
        photosPreviewFragment.videoPlayView = (VideoPlayView2) Utils.findRequiredViewAsType(view, R.id.videoPlayView, "field 'videoPlayView'", VideoPlayView2.class);
        photosPreviewFragment.ivPhotoDetails = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_photo_details, "field 'ivPhotoDetails'", ImageView.class);
    }

    @CallSuper
    public void unbind() {
        PhotosPreviewFragment photosPreviewFragment = this.a;
        if (photosPreviewFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        photosPreviewFragment.videoPlayView = null;
        photosPreviewFragment.ivPhotoDetails = null;
    }
}
