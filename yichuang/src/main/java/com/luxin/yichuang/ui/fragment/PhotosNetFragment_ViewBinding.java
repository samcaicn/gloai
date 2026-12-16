package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosNetFragment_ViewBinding implements Unbinder {
    public PhotosNetFragment a;

    @UiThread
    public PhotosNetFragment_ViewBinding(PhotosNetFragment photosNetFragment, View view) {
        this.a = photosNetFragment;
        photosNetFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        photosNetFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        photosNetFragment.rvPhotos = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'rvPhotos'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        PhotosNetFragment photosNetFragment = this.a;
        if (photosNetFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        photosNetFragment.ivLoading = null;
        photosNetFragment.smartRefreshLayout = null;
        photosNetFragment.rvPhotos = null;
    }
}
