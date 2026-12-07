package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep3$c implements p1.l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 a;

    public LiveGreenStep3$c(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            String v6_3 = ((com.luck.picture.lib.entity.LocalMedia) p6.get(0));
            if (v6_3 != null) {
                String v5_5 = this.a;
                androidx.appcompat.widget.AppCompatImageView v1_1 = a3.a.a.a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(v5_5).R());
                if ((v6_3.getWidth() >= ((Number) v1_1.getFirst()).intValue()) && (v6_3.getHeight() >= ((Number) v1_1.getSecond()).intValue())) {
                    com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.n(v5_5, v6_3);
                    String v2_4 = com.blankj.utilcode.util.i.g(v6_3);
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append("bgCrop=====");
                    v3_7.append(v2_4);
                    com.bumptech.glide.RequestBuilder v0_2 = new Object[0];
                    timber.log.Timber.a.k(v3_7.toString(), v0_2);
                    ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(v5_5)).load(v6_3.getRealPath()).error(com.yunke.home.R$drawable.icon_live_spzb)).placeholder(com.yunke.home.R$drawable.icon_live_spzb)).into(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.h(v5_5).layoutCoverAndSetting.ivCover);
                    com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.m(v5_5, v6_3.getRealPath());
                    return;
                } else {
                    com.bumptech.glide.RequestBuilder v0_11 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(v5_5).requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "requireContext(...)");
                    String v2_7 = v1_1.getFirst();
                    androidx.appcompat.widget.AppCompatImageView v1_9 = v1_1.getSecond();
                    String v5_4 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(v5_5).R());
                    StringBuilder v3_9 = new StringBuilder();
                    v3_9.append("请上传大于");
                    v3_9.append(v2_7);
                    v3_9.append("x");
                    v3_9.append(v1_9);
                    v3_9.append("的图片，否则会导致在【");
                    v3_9.append(v5_4);
                    v3_9.append("】设置失效");
                    com.android.lib.base.utils.l.a.d(v0_11, v3_9.toString());
                }
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
