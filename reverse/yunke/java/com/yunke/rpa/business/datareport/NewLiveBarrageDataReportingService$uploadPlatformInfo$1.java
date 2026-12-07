package com.yunke.rpa.business.datareport;
final class NewLiveBarrageDataReportingService$uploadPlatformInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $headUrl;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic com.yunke.api.live.model.LiveLoginInfo $liveLoginInfo;
    int label;

    public NewLiveBarrageDataReportingService$uploadPlatformInfo$1(com.yunke.api.live.model.LiveLoginInfo p1, kotlin.jvm.internal.Ref$ObjectRef p2, com.yunke.api.live.model.LiveInfo p3, kotlin.coroutines.c p4)
    {
        this.$liveLoginInfo = p1;
        this.$headUrl = p2;
        this.$liveInfo = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadPlatformInfo$1(this.$liveLoginInfo, this.$headUrl, this.$liveInfo, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadPlatformInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        String v2_3;
        timber.log.Timber$a v1_0 = kotlin.coroutines.intrinsics.a.e();
        String v2_5 = this.label;
        try {
            if (v2_5 == null) {
                kotlin.e.b(p20);
                String v2_0 = this.$liveLoginInfo.getHeadUrl();
                if ((v2_0 != null) && (v2_0.length() != 0)) {
                    StringBuilder v5_1 = this.$liveLoginInfo.getHeadUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1);
                    this.label = 1;
                    v2_3 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v5_1, this);
                    if (v2_3 != v1_0) {
                        String v2_4 = ((String) v2_3);
                        if (v2_4 == null) {
                            String v2_8 = new com.yunke.rpa.data.h();
                            String v6_1 = this.$liveInfo.getLiveTaskId();
                            if (v6_1 != null) {
                                StringBuilder v5_5 = new com.yunke.rpa.model.TaskReportRequest(v6_1, 0, 0, this.$liveLoginInfo.getName(), this.$liveLoginInfo.getName(), this.$liveLoginInfo.getId(), ((String) this.$headUrl.element), this.$liveLoginInfo.getBeLikeCount(), this.$liveLoginInfo.getFollowEachCount(), this.$liveLoginInfo.getBeFollowCount(), this.$liveLoginInfo.getFollowOtherCount(), 6, 0);
                                this.label = 2;
                                if (v2_8.d(v5_5, this) == v1_0) {
                                    return v1_0;
                                }
                            } else {
                                return kotlin.l.a;
                            }
                        } else {
                            kotlin.jvm.internal.Ref$ObjectRef v4_0 = this.$headUrl;
                            StringBuilder v5_3 = new StringBuilder();
                            v5_3.append("https://yk-livem-cdn.yunkecn.com/");
                            v5_3.append(v2_4);
                            v4_0.element = v5_3.toString();
                        }
                    }
                }
            } else {
                if (v2_5 == 1) {
                    kotlin.e.b(p20);
                    v2_3 = p20;
                } else {
                    if (v2_5 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p20);
                    }
                }
            }
        } catch (kotlin.l v0_5) {
            timber.log.Timber.a.s(v0_5);
        }
        return kotlin.l.a;
    }
}
