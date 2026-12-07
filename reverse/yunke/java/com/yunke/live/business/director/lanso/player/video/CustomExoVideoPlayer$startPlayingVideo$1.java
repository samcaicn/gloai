package com.yunke.live.business.director.lanso.player.video;
final class CustomExoVideoPlayer$startPlayingVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.VideoInfo $videoInfo;
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer this$0;

    public CustomExoVideoPlayer$startPlayingVideo$1(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p1, com.yunke.api.live.model.VideoInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$videoInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlayingVideo$1(this.this$0, this.$videoInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlayingVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            kotlin.e.b(p8);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.y(this.this$0), this.$videoInfo.getId())) {
                String v0_3 = com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.z(this.this$0);
                if (v0_3 != null) {
                    com.yunke.live.business.director.lanso.b$a.a(v0_3, this.$videoInfo, 0, 0, 6, 0);
                }
                com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.J(this.this$0, this.$videoInfo.getId());
            }
            com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer v8_6 = com.yunke.live.business.HeadsetDetectionManager.a.e();
            String v0_7 = timber.log.Timber.a.v("VideoPlayer");
            com.yunke.api.live.model.VideoInfo v1_3 = this.$videoInfo.getRealSourceUrl();
            int v2_2 = com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.A(this.this$0);
            int v3_2 = this.$videoInfo.getName();
            int v4_1 = this.$videoInfo.getDuration();
            kotlin.l v7_3 = new StringBuilder;
            v7_3();
            v7_3.append("正在播放: ");
            v7_3.append(v1_3);
            v7_3.append("\n音频输出: ");
            v7_3.append(v2_2);
            v7_3.append("\n内录器: ");
            v7_3.append(v8_6);
            v7_3.append("\n视频名称: ");
            v7_3.append(v3_2);
            v7_3.append("\n视频时长: ");
            v7_3.append(v4_1);
            v7_3.append("ms");
            com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer v8_12 = new Object[0];
            v0_7.k(v7_3.toString(), v8_12);
            return kotlin.l.a;
        }
    }
}
