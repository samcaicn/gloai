package com.bytedance.android.livesdkapi.view;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.ImageModel;
import kotlin.Metadata;

/* compiled from: IWebpAnimationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "", "playAnimationOnce", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "setStaticImage", "drawable", "Landroid/graphics/drawable/Drawable;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IWebpAnimationView {
    void playAnimationOnce(ImageModel imageModel);

    void setStaticImage(Drawable drawable);
}
