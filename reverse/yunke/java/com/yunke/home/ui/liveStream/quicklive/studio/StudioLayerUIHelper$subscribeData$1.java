package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLayerUIHelper$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper this$0;

    public StudioLayerUIHelper$subscribeData$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.this$0).dismissLoadingDialog();
                    }
                    return;
                } else {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.this$0).dismissLoadingDialog();
                    String v0_7 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p3).c()).getFirst());
                    com.android.lib.base.utils.l v3_6 = ((Boolean) ((kotlin.Pair) ((p.a) p3).c()).getSecond()).booleanValue();
                    String v0_8 = v0_7.getRealPath();
                    if ((v0_8 != null) && (v0_8.length() != 0)) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v2_3 = this.this$0;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                        v2_3.H(v0_8, v3_6);
                        return;
                    } else {
                        com.android.lib.base.utils.l.a.d(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.m(this.this$0), "图片路径无效");
                        return;
                    }
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.this$0).showLoadingDialog();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.this$0).dismissLoadingDialog();
            return;
        }
    }
}
