package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $currentName;
    final synthetic String $currentPlatform;
    final synthetic String $currentRoomId;
    final synthetic String $thumbnailUrl;
    int label;

    public StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1$1(String p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.$currentRoomId = p1;
        this.$currentName = p2;
        this.$currentPlatform = p3;
        this.$thumbnailUrl = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1$1(this.$currentRoomId, this.$currentName, this.$currentPlatform, this.$thumbnailUrl, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                Object[] v1_3 = new com.yunke.home.model.request.UpdateRoomInfoRequest(this.$currentRoomId, this.$currentName, this.$currentPlatform, this.$thumbnailUrl);
                this.label = 1;
                if (((com.yunke.home.data.m) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.m)).d(v1_3, this) != v0_0) {
                    kotlin.l v8_3 = this.$thumbnailUrl;
                    String v0_3 = new StringBuilder();
                    v0_3.append("自动补封面成功: ");
                    v0_3.append(v8_3);
                    String v0_4 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_4);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    kotlin.e.b(p9);
                }
            }
        } catch (kotlin.l v8_2) {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.t(v8_2, "自动补封面回写房间信息失败", v1_4);
        }
        return kotlin.l.a;
    }
}
