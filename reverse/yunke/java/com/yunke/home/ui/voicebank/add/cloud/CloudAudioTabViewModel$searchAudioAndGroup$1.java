package com.yunke.home.ui.voicebank.add.cloud;
final class CloudAudioTabViewModel$searchAudioAndGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel this$0;

    public CloudAudioTabViewModel$searchAudioAndGroup$1(com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$name = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$searchAudioAndGroup$1(this.this$0, this.$name, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$searchAudioAndGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p25)
    {
        boolean v0_1;
        java.util.Iterator v2_12;
        com.yunke.home.model.vo.TreeGroupVO v1_7;
        long v3_6;
        boolean v4_1;
        com.yunke.home.model.vo.TreeGroupVO v1_1;
        boolean v0_9;
        Object v6 = kotlin.coroutines.intrinsics.a.e();
        boolean v0_11 = this.label;
        int v10_4 = 1;
        try {
            if (!v0_11) {
                kotlin.e.b(p25);
                boolean v0_5 = com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.b(this.this$0);
                boolean v4_0 = this.$name;
                this.label = 1;
                v0_9 = v0_5.Y(0, 1, 1000, v4_0, this);
                if (v0_9 != v6) {
                    boolean v0_10 = ((com.yunke.home.model.response.AudioTreeList) v0_9);
                    java.util.Iterator v2_7 = new StringBuilder();
                    v2_7.append("searchAudioAndGroup result: ");
                    v2_7.append(v0_10);
                    long v3_4 = new Object[0];
                    timber.log.Timber.a.a(v2_7.toString(), v3_4);
                    v1_1 = new java.util.ArrayList();
                    if (v0_10) {
                        java.util.Iterator v2_9 = v0_10.getGroups();
                        if (v2_9 != null) {
                            java.util.Iterator v2_10 = v2_9.iterator();
                            while (v2_10.hasNext()) {
                                int v16_1;
                                long v3_8 = ((com.yunke.home.model.response.TreeGroup) v2_10.next());
                                String v12_2 = v3_8.getId();
                                String v13_1 = v3_8.getName();
                                if (v3_8.getHasChild() != v10_4) {
                                    v16_1 = 0;
                                } else {
                                    v16_1 = v10_4;
                                }
                                v1_1.add(new com.yunke.home.model.vo.TreeGroupVO(v12_2, v13_1, 1, v3_8.getCount(), v16_1, (v3_8.getDuration() * ((long) 1000)), 0, 0, 0, 384, 0));
                                v10_4 = 1;
                            }
                        }
                    }
                    if (!v0_10) {
                        java.util.Iterator v2_1 = new StringBuilder();
                        v2_1.append("searchAudioAndGroup: ");
                        v2_1.append(v1_1);
                        long v3_1 = new Object[0];
                        timber.log.Timber.a.a(v2_1.toString(), v3_1);
                        com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_1));
                    } else {
                        boolean v0_12 = v0_10.getMaterials();
                        if (!v0_12) {
                        } else {
                            v3_6 = this.this$0;
                            v2_12 = v0_12.iterator();
                            v0_1 = v1_1;
                            if (!v2_12.hasNext()) {
                                v1_1 = v0_1;
                            } else {
                                com.yunke.home.model.vo.TreeGroupVO v1_4 = ((com.yunke.home.model.response.AudioLibrary) v2_12.next());
                                v1_4.setDuration((v1_4.getDuration() * ((long) 1000)));
                                int v10_3 = new com.yunke.home.model.vo.TreeGroupVO(v1_4.getId(), v1_4.getName(), 0, 0, 0, v1_4.getDuration(), v1_4, 0, 0, 384, 0);
                                this.L$0 = v0_1;
                                this.L$1 = v3_6;
                                this.L$2 = v2_12;
                                this.L$3 = v10_3;
                                this.L$4 = v0_1;
                                this.label = 2;
                                if (com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.a(v3_6, v10_3, v1_4, this) != v6) {
                                    v4_1 = v0_1;
                                    v1_7 = v10_3;
                                    v0_1.add(v1_7);
                                    v0_1 = v4_1;
                                } else {
                                    return v6;
                                }
                            }
                        }
                    }
                } else {
                    return v6;
                }
            } else {
                if (v0_11 == 1) {
                    kotlin.e.b(p25);
                    v0_9 = p25;
                } else {
                    if (v0_11 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = ((java.util.List) this.L$4);
                        v1_7 = ((com.yunke.home.model.vo.TreeGroupVO) this.L$3);
                        v2_12 = ((java.util.Iterator) this.L$2);
                        v3_6 = ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel) this.L$1);
                        v4_1 = ((java.util.List) this.L$0);
                        kotlin.e.b(p25);
                    }
                }
            }
        } catch (boolean v0_6) {
            timber.log.Timber.a.s(v0_6);
            com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_6));
        }
        return kotlin.l.a;
    }
}
