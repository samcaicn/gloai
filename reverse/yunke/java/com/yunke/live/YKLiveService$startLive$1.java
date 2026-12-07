package com.yunke.live;
final class YKLiveService$startLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.live.YKLiveService this$0;

    public YKLiveService$startLive$1(com.yunke.live.YKLiveService p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.YKLiveService$startLive$1(this.this$0, this.$liveInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.YKLiveService$startLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        String v2 = 0;
        if (v1_2 == null) {
            kotlin.e.b(p8);
            com.yunke.api.live.UplinkSpeedProber.a.b();
            com.yunke.api.live.c.a.a(0);
            String v1_1 = com.yunke.base.YKAppContext.Companion.getContext();
            this.label = 1;
            if (com.yunke.live.business.upgrade.UpgradeService.a.b(v1_1, this) != v0) {
                Object v8_6 = com.yunke.live.YKLiveService.access$getDirectorController$p(this.this$0);
                if (v8_6 != null) {
                    v2 = v8_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
                }
                Object v8_8 = this.$liveInfo;
                this.label = 2;
                p8 = v2.C(v8_8, this);
                if (p8 != v0) {
                    if (!((Boolean) p8).booleanValue()) {
                        this.label = 4;
                        if (kotlinx.coroutines.DelayKt.b(3000, this) == v0) {
                            return v0;
                        }
                    } else {
                        com.yunke.live.YKLiveService.access$notifyMainSaveStartLive(this.this$0, this.$liveInfo);
                        Object v8_13 = this.$liveInfo.getYunkeRoomId();
                        if ((v8_13 != null) && (v8_13.length() != 0)) {
                            Object v8_16 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                            String v1_5 = this.$liveInfo.getYunkeRoomId();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                            this.label = 3;
                            if (v8_16.d(v1_5, this) != v0) {
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_2 == 2) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_2 == 3) {
                        kotlin.e.b(p8);
                    } else {
                        if (v1_2 != 4) {
                            kotlin.l v7_2 = new IllegalStateException;
                            v7_2("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_2;
                        } else {
                            kotlin.e.b(p8);
                        }
                    }
                }
            }
        }
        com.yunke.base.YKAppContext.Companion.getContext().startMainProcess();
        return kotlin.l.a;
    }
}
