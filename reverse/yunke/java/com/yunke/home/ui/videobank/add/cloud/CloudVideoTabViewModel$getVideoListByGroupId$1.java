package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoTabViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $name;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel this$0;

    public CloudVideoTabViewModel$getVideoListByGroupId$1(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$name = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, this.$name, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p26)
    {
        long v3_1;
        java.util.Iterator v1_4;
        java.util.Iterator v0_21;
        java.util.Iterator v0_7;
        java.util.Iterator v1_5;
        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v2_1;
        Object v6 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v0_22 = this.label;
        java.util.List v10_4 = 0;
        int v11_0 = 1;
        try {
            if (v0_22 == null) {
                kotlin.e.b(p26);
                java.util.Iterator v1_13;
                java.util.Iterator v0_9 = this.this$0.n();
                java.util.Iterator v1_8 = this.$groupId;
                if (v1_8 == null) {
                    v1_13 = 0;
                } else {
                    if (v1_8.length() != 0) {
                        v1_13 = this.$groupId;
                    } else {
                    }
                }
                int v4_0 = this.$name;
                this.label = 1;
                v0_21 = v0_9.a0(v1_13, 1, 1000, v4_0, this);
                if (v0_21 != v6) {
                    java.util.Iterator v1_14;
                    java.util.Iterator v0_23 = ((com.yunke.home.model.response.VideoTreeList) v0_21);
                    if (v0_23 == null) {
                        v1_14 = 0;
                    } else {
                        v1_14 = v0_23.getMaterials();
                    }
                    if ((v1_14 == null) || (v1_14.isEmpty())) {
                        if (v0_23 != null) {
                            v10_4 = v0_23.getGroups();
                        }
                        if (v10_4 != null) {
                            if (!v10_4.isEmpty()) {
                                v1_5 = new java.util.ArrayList();
                                com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v2_5 = this.$groupId;
                                if (((v2_5 == null) || (v2_5.length() == 0)) && (v0_23 != null)) {
                                    com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v2_7 = v0_23.getGroups();
                                    if (v2_7 != null) {
                                        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v2_8 = v2_7.iterator();
                                        while (v2_8.hasNext()) {
                                            int v17;
                                            long v3_5 = ((com.yunke.home.model.response.TreeGroup) v2_8.next());
                                            String v13_1 = v3_5.getId();
                                            int v16_1 = v3_5.getCount();
                                            if (v3_5.getHasChild() != v11_0) {
                                                v17 = 0;
                                            } else {
                                                v17 = v11_0;
                                            }
                                            com.yunke.home.model.vo.TreeGroupVO v12_3 = new com.yunke.home.model.vo.TreeGroupVO(v13_1, v3_5.getName(), 1, v16_1, v17, (v3_5.getDuration() * ((long) 1000)), 0, 0, 0, 448, 0);
                                            v12_3.setSelected(0);
                                            v1_5.add(v12_3);
                                            v11_0 = 1;
                                        }
                                    }
                                }
                                if (v0_23 == null) {
                                    if (v1_5.isEmpty()) {
                                        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                                    } else {
                                        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_5));
                                    }
                                } else {
                                    java.util.Iterator v0_24 = v0_23.getMaterials();
                                    if (v0_24 == null) {
                                    } else {
                                        v2_1 = this.this$0;
                                        v3_1 = v1_5;
                                        v1_4 = v0_24.iterator();
                                        if (!v1_4.hasNext()) {
                                            v1_5 = v3_1;
                                        } else {
                                            java.util.Iterator v0_16 = ((com.yunke.home.model.response.VideoLibrary) v1_4.next());
                                            v0_16.setDuration((v0_16.getDuration() * ((long) 1000)));
                                            java.util.List v10_3 = new com.yunke.home.model.vo.TreeGroupVO(v0_16.getId(), v0_16.getName(), 0, 0, 0, v0_16.getDuration(), v0_16, 0, 0, 384, 0);
                                            this.L$0 = v3_1;
                                            this.L$1 = v2_1;
                                            this.L$2 = v1_4;
                                            this.L$3 = v10_3;
                                            this.label = 2;
                                            if (com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.a(v2_1, v10_3, v0_16, this) != v6) {
                                                v0_7 = v10_3;
                                                while(true) {
                                                    v0_7.setSelected(0);
                                                    v3_1.add(v0_7);
                                                }
                                            } else {
                                                return v6;
                                            }
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                        return kotlin.l.a;
                    }
                } else {
                    return v6;
                }
            } else {
                if (v0_22 == 1) {
                    kotlin.e.b(p26);
                    v0_21 = p26;
                } else {
                    if (v0_22 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_7 = ((com.yunke.home.model.vo.TreeGroupVO) this.L$3);
                        v1_4 = ((java.util.Iterator) this.L$2);
                        v2_1 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel) this.L$1);
                        v3_1 = ((java.util.List) this.L$0);
                        kotlin.e.b(p26);
                    }
                }
            }
        } catch (java.util.Iterator v0_18) {
            com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_18));
        }
        return kotlin.l.a;
    }
}
