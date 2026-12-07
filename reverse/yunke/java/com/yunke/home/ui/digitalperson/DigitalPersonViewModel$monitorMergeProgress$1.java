package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$monitorMergeProgress$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $intervalMs;
    final synthetic j4.q $onProgress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int I$0;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$monitorMergeProgress$1(long p1, com.yunke.home.ui.digitalperson.DigitalPersonViewModel p3, com.yunke.home.model.response.HBScriptInfo p4, j4.q p5, kotlin.coroutines.c p6)
    {
        this.$intervalMs = p1;
        this.this$0 = p3;
        this.$scriptInfo = p4;
        this.$onProgress = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorMergeProgress$1 v0_1 = new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorMergeProgress$1(this.$intervalMs, this.this$0, this.$scriptInfo, this.$onProgress, p9);
        v0_1.L$0 = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorMergeProgress$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v1_0;
        String v11_2;
        kotlinx.coroutines.m0 v5_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p11);
                v5_0 = ((kotlinx.coroutines.m0) this.L$0);
                v11_2 = 1;
                if ((!kotlinx.coroutines.n0.e(v5_0)) || (v11_2 == null)) {
                    return kotlin.l.a;
                } else {
                    int v6_1 = this.$intervalMs;
                    this.L$0 = v5_0;
                    this.I$0 = v11_2;
                    this.label = 1;
                    v1_0 = kotlinx.coroutines.DelayKt.b(v6_1, this);
                    if (v1_0 != v0) {
                        v1_0 = v11_2;
                        String v11_11 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                        int v6_4 = ((long) this.$scriptInfo.getId());
                        this.L$0 = v5_0;
                        this.I$0 = v1_0;
                        this.label = 2;
                        p11 = v11_11.d(v6_4, this);
                        if (p11 == v0) {
                            return v0;
                        } else {
                            String v11_4 = ((com.yunke.home.model.response.HBScriptInfo) p11);
                            if (v11_4 != null) {
                                Boolean v9_0;
                                String v11_5 = v11_4.getExternal_room_info();
                                int v6_0 = v11_5.getPush_status();
                                String v7_2 = com.yunke.home.model.response.StreamPushStatus.INSTANCE.getStatusDescription(v6_0, v11_5.getRoom_id());
                                this.$scriptInfo.getExternal_room_info().setRoom_id(v11_5.getRoom_id());
                                this.$scriptInfo.getExternal_room_info().setPush_status(v6_0);
                                String v11_9 = this.$onProgress;
                                Integer v8_4 = d4.a.c(v6_0);
                                if (v6_0 == 0) {
                                    v9_0 = 0;
                                } else {
                                    v9_0 = 1;
                                }
                                v11_9.invoke(v8_4, v7_2, d4.a.a(v9_0));
                                if (v6_0 != 0) {
                                }
                            }
                            v11_2 = v1_0;
                        }
                    }
                }
            } else {
                if (v1_1 == 1) {
                    v1_0 = this.I$0;
                    v5_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p11);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v10_1 = new IllegalStateException;
                        v10_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_1;
                    } else {
                        v1_0 = this.I$0;
                        v5_0 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p11);
                    }
                }
            }
        } catch (String v11_15) {
            String v1_3 = this.$onProgress;
            int v6_7 = d4.a.c(-999);
            String v11_16 = v11_15.getMessage();
            String v7_4 = new StringBuilder();
            v7_4.append("网络请求失败: ");
            v7_4.append(v11_16);
            v1_3.invoke(v6_7, v7_4.toString(), d4.a.a(1));
        } catch (String v11_13) {
            timber.log.Timber.a.s(v11_13);
            v11_4 = 0;
        }
        v11_2 = 0;
    }
}
