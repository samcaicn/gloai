package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.TitleBar;
import com.theartofdev.edmodo.cropper.CropImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveTitleCropActivity_ViewBinding implements Unbinder {
    public LiveTitleCropActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LiveTitleCropActivity a;

        public a(LiveTitleCropActivity_ViewBinding liveTitleCropActivity_ViewBinding, LiveTitleCropActivity liveTitleCropActivity) {
            this.a = liveTitleCropActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LiveTitleCropActivity_ViewBinding(LiveTitleCropActivity liveTitleCropActivity, View view) {
        this.a = liveTitleCropActivity;
        liveTitleCropActivity.tvTitle = (TitleBar) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TitleBar.class);
        liveTitleCropActivity.cropImageView = (CropImageView) Utils.findRequiredViewAsType(view, 2131362021, "field 'cropImageView'", CropImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_save, "field 'tvBtnSave' and method 'onClick'");
        liveTitleCropActivity.tvBtnSave = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_save, "field 'tvBtnSave'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, liveTitleCropActivity));
        liveTitleCropActivity.rlTitle = (RelativeLayout) Utils.findRequiredViewAsType(view, 2131363896, "field 'rlTitle'", RelativeLayout.class);
    }

    @CallSuper
    public void unbind() {
        LiveTitleCropActivity liveTitleCropActivity = this.a;
        if (liveTitleCropActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        liveTitleCropActivity.tvTitle = null;
        liveTitleCropActivity.cropImageView = null;
        liveTitleCropActivity.tvBtnSave = null;
        liveTitleCropActivity.rlTitle = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
