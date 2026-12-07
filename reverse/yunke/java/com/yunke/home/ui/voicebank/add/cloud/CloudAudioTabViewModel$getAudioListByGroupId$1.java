package com.yunke.home.ui.voicebank.add.cloud;
final class CloudAudioTabViewModel$getAudioListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic Integer $pageSize;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel this$0;

    public CloudAudioTabViewModel$getAudioListByGroupId$1(com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel p1, String p2, int p3, Integer p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        this.$pageSize = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$getAudioListByGroupId$1(this.this$0, this.$groupId, this.$pageNum, this.$pageSize, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$getAudioListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p27)
    {
        androidx.lifecycle.MutableLiveData v0_9;
        androidx.lifecycle.MutableLiveData v0_1;
        com.yunke.home.model.vo.TreeGroupVO v1_3;
        int v4_1;
        java.util.Iterator v2_1;
        long v3_1;
        com.yunke.home.model.vo.TreeGroupVO v1_1;
        Object v8 = kotlin.coroutines.intrinsics.a.e();
        androidx.lifecycle.MutableLiveData v0_10 = this.label;
        try {
            if (v0_10 == null) {
                kotlin.e.b(p27);
                long v3_5;
                androidx.lifecycle.MutableLiveData v0_3 = com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.b(this.this$0);
                com.yunke.home.model.vo.TreeGroupVO v1_4 = this.$groupId;
                java.util.Iterator v2_6 = this.$pageNum;
                long v3_4 = this.$pageSize;
                if (v3_4 == 0) {
                    v3_5 = 10000;
                } else {
                    v3_5 = v3_4.intValue();
                }
                this.label = 1;
                v0_9 = com.yunke.home.data.HomeRepository.Z(v0_3, v1_4, v2_6, v3_5, 0, this, 8, 0);
                if (v0_9 != v8) {
                    androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.home.model.response.AudioTreeList) v0_9);
                    java.util.Iterator v2_9 = new StringBuilder();
                    v2_9.append("getTreeAudioByGroup result: ");
                    v2_9.append(v0_11);
                    long v3_7 = new Object[0];
                    timber.log.Timber.a.a(v2_9.toString(), v3_7);
                    v1_3 = new java.util.ArrayList();
                    java.util.Iterator v2_11 = this.$groupId;
                    if (((v2_11 == null) || (v2_11.length() == 0)) && (v0_11 != null)) {
                        java.util.Iterator v2_13 = v0_11.getGroups();
                        if (v2_13 != null) {
                            java.util.Iterator v2_14 = v2_13.iterator();
                            while (v2_14.hasNext()) {
                                int v18_1;
                                long v3_10 = ((com.yunke.home.model.response.TreeGroup) v2_14.next());
                                String v14_1 = v3_10.getId();
                                String v15_1 = v3_10.getName();
                                if (v3_10.getHasChild() != 1) {
                                    v18_1 = 0;
                                } else {
                                    v18_1 = 1;
                                }
                                v1_3.add(new com.yunke.home.model.vo.TreeGroupVO(v14_1, v15_1, 1, v3_10.getCount(), v18_1, (v3_10.getDuration() * ((long) 1000)), 0, 0, 0, 384, 0));
                            }
                        }
                    }
                    if (v0_11 == null) {
                        java.util.Iterator v2_3 = new StringBuilder();
                        v2_3.append("getAudioListByGroupId: ");
                        v2_3.append(v1_3);
                        long v3_3 = new Object[0];
                        timber.log.Timber.a.a(v2_3.toString(), v3_3);
                        com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_3));
                    } else {
                        androidx.lifecycle.MutableLiveData v0_12 = v0_11.getMaterials();
                        if (v0_12 == null) {
                        } else {
                            v3_1 = this.this$0;
                            v2_1 = v0_12.iterator();
                            v0_1 = v1_3;
                            if (!v2_1.hasNext()) {
                                v1_3 = v0_1;
                            } else {
                                com.yunke.home.model.vo.TreeGroupVO v1_7 = ((com.yunke.home.model.response.AudioLibrary) v2_1.next());
                                v1_7.setDuration((v1_7.getDuration() * ((long) 1000)));
                                com.yunke.home.model.vo.TreeGroupVO v12_2 = new com.yunke.home.model.vo.TreeGroupVO(v1_7.getId(), v1_7.getName(), 0, 0, 0, v1_7.getDuration(), v1_7, 0, 0, 384, 0);
                                this.L$0 = v0_1;
                                this.L$1 = v3_1;
                                this.L$2 = v2_1;
                                this.L$3 = v12_2;
                                this.L$4 = v0_1;
                                this.label = 2;
                                if (com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.a(v3_1, v12_2, v1_7, this) != v8) {
                                    v4_1 = v0_1;
                                    v1_1 = v12_2;
                                    do {
                                        v0_1.add(v1_1);
                                        v0_1 = v4_1;
                                    } while(com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.a(v3_1, v12_2, v1_7, this) != v8);
                                } else {
                                    return v8;
                                }
                            }
                        }
                    }
                } else {
                    return v8;
                }
            } else {
                if (v0_10 == 1) {
                    kotlin.e.b(p27);
                    v0_9 = p27;
                } else {
                    if (v0_10 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = ((java.util.List) this.L$4);
                        v1_1 = ((com.yunke.home.model.vo.TreeGroupVO) this.L$3);
                        v2_1 = ((java.util.Iterator) this.L$2);
                        v3_1 = ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel) this.L$1);
                        v4_1 = ((java.util.List) this.L$0);
                        kotlin.e.b(p27);
                    }
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v0_6) {
            timber.log.Timber.a.s(v0_6);
            com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_6));
        }
        return kotlin.l.a;
    }
}
