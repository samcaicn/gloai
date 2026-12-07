package com.yunke.rpa.business.newinteraction;
final class DanmuRecordUploader$uploadAnchorMsgAsync$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $taskId;
    int label;

    public DanmuRecordUploader$uploadAnchorMsgAsync$1(String p1, com.yunke.api.live.model.LiveInfo p2, String p3, kotlin.coroutines.c p4)
    {
        this.$taskId = p1;
        this.$liveInfo = p2;
        this.$content = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadAnchorMsgAsync$1(this.$taskId, this.$liveInfo, this.$content, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.DanmuRecordUploader$uploadAnchorMsgAsync$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        timber.log.Timber$b v1_0 = kotlin.coroutines.intrinsics.a.e();
        Object v2_1 = this.label;
        try {
            if (v2_1 == null) {
                kotlin.e.b(p17);
                int v8_2;
                Object v2_0 = new com.yunke.rpa.data.h();
                String v7 = this.$taskId;
                if (!this.$liveInfo.isBaiduDigitalType()) {
                    v8_2 = 0;
                } else {
                    v8_2 = this.$liveInfo.getHumanRoomId();
                }
                com.yunke.rpa.model.UploadMsgRequest v6_1 = new com.yunke.rpa.model.UploadMsgRequest(v7, 0, v8_2, 1, 1, this.$content, 0, 66, 0);
                this.label = 1;
                if (v2_0.j(v6_1, this) != v1_0) {
                    timber.log.Timber$b v1_5 = timber.log.Timber.a.v("DanmuRecordUploader");
                    kotlin.l v0_4 = this.$content;
                    Object v2_5 = new StringBuilder();
                    v2_5.append("上报主播发言成功 content=");
                    v2_5.append(v0_4);
                    Object v2_6 = new Object[0];
                    v1_5.a(v2_5.toString(), v2_6);
                } else {
                    return v1_0;
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p17);
                }
            }
        } catch (kotlin.l v0_3) {
            Object v2_3 = new Object[0];
            timber.log.Timber.a.v("DanmuRecordUploader").t(v0_3, "上报主播发言失败", v2_3);
        }
        return kotlin.l.a;
    }
}
