package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class ImageComponentEngine$onAddImage$1 implements p1.l {
    public final synthetic boolean a;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine b;

    public ImageComponentEngine$onAddImage$1(boolean p1, com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.ArrayList p8)
    {
        if ((p8 != null) && (!p8.isEmpty())) {
            com.android.lib.base.utils.l v8_3 = ((com.luck.picture.lib.entity.LocalMedia) p8.get(0));
            if (v8_3 != null) {
                int v2_0 = v8_3.getMimeType();
                int v3_1 = new StringBuilder();
                v3_1.append("mineType:");
                v3_1.append(v2_0);
                String v0_0 = new Object[0];
                timber.log.Timber.a.a(v3_1.toString(), v0_0);
                if ((!this.a) || (kotlin.text.t.u(v8_3.getMimeType(), "image/gif", 1))) {
                    kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.b.g()), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine$onAddImage$1$onResult$1(this.b, v8_3, 0), 3, 0);
                } else {
                    android.content.Context v7_4 = this.b.g().requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v7_4, "GIF组件只能选择GIF图片");
                    return;
                }
            } else {
                return;
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
