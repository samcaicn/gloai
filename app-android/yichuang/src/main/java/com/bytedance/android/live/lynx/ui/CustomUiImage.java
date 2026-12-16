package com.bytedance.android.live.lynx.ui;

import android.content.Context;
import android.view.View;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CustomUiImage extends UIImage<FrescoImageView> {
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public FrescoImageView a(Context context) {
        FrescoImageView a = super.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        a.setFadeDuration(300);
        return a;
    }

    @LynxProp(name = "fade-duration")
    public void setFadeDuration(int i) {
        if (getView() != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(getView(), FrescoImageView.class, "com.byted.broadcast.lite")).setFadeDuration(i);
        }
    }
}
