package com.yunke.home.ui.main.quick;
final class QuickBroadcastingViewModel$getPreLiveTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $fromRemote;
    int label;
    final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel this$0;

    public QuickBroadcastingViewModel$getPreLiveTask$1(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p1, boolean p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$fromRemote = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1(this.this$0, this.$fromRemote, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        androidx.lifecycle.MutableLiveData v1_6 = this.label;
        java.util.List v3_0 = 0;
        try {
            if (v1_6 == null) {
                kotlin.e.b(p7);
                com.android.lib.base.data.Resource v7_11 = kotlinx.coroutines.x0.b();
                androidx.lifecycle.MutableLiveData v1_1 = new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1$liveInfoList$1(this.$fromRemote, 0);
                this.label = 1;
                p7 = kotlinx.coroutines.g.e(v7_11, v1_1, this);
                if (p7 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_6 != 1) {
                    kotlin.l v6_7 = new IllegalStateException;
                    v6_7("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_7;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (Exception) {
            return kotlin.l.a;
        }
        int v0_1 = 0;
        if ((((java.util.List) p7) != null) && (!((java.util.List) p7).isEmpty())) {
            androidx.lifecycle.MutableLiveData v1_0;
            int v0_5;
            androidx.lifecycle.MutableLiveData v1_9 = ((com.yunke.api.live.model.LiveInfo) kotlin.collections.CollectionsKt___CollectionsKt.c0(((java.util.List) p7)));
            int v2_5 = v1_9.getTaskInfo();
            if (v2_5.isLiveStudio()) {
                androidx.lifecycle.MutableLiveData v1_11 = v1_9.getComponents().iterator();
                int v2_6 = 0;
                while (v1_11.hasNext()) {
                    java.util.List v3_3 = ((com.yunke.api.studio.model.BaseComponent) v1_11.next());
                    if ((v3_3 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        java.util.List v3_4 = ((com.yunke.api.studio.model.VideoComponent) v3_3);
                        v0_1 += v3_4.getVideoList().size();
                        v2_6 += com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.a(this.this$0, v3_4.getVideoList());
                    }
                }
                v1_0 = v0_1;
                v0_5 = v2_6;
            } else {
                androidx.lifecycle.MutableLiveData v1_15;
                androidx.lifecycle.MutableLiveData v1_12 = v2_5.getLiveVideoLayerConfig();
                if (v1_12 == null) {
                    v1_15 = 0;
                } else {
                    androidx.lifecycle.MutableLiveData v1_13 = v1_12.getVideoLayerItemInfo();
                    if (v1_13 == null) {
                    } else {
                        androidx.lifecycle.MutableLiveData v1_14 = v1_13.getVideoInfos();
                        if (v1_14 == null) {
                        } else {
                            v1_15 = v1_14.size();
                        }
                    }
                }
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_15;
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_12 = v2_5.getLiveMixLayerConfig();
                if (v4_12 == null) {
                    v4_15 = 0;
                } else {
                    com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_13 = v4_12.getVideoLayerItemInfo();
                    if (v4_13 == null) {
                    } else {
                        com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_14 = v4_13.getVideoInfos();
                        if (v4_14 == null) {
                        } else {
                            v4_15 = v4_14.size();
                        }
                    }
                }
                androidx.lifecycle.MutableLiveData v1_17 = (v1_15 + v4_15);
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_16 = v2_5.getLiveGreenLayerConfig();
                if (v4_16 != null) {
                    com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_17 = v4_16.getFrontVideoLayerItemInfo();
                    if (v4_17 != null) {
                        com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_18 = v4_17.getVideoInfos();
                        if (v4_18 != null) {
                            v0_1 = v4_18.size();
                        }
                    }
                }
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_3;
                v1_0 = (v1_17 + v0_1);
                int v0_2 = this.this$0;
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_1 = v2_5.getLiveVideoLayerConfig();
                if (v4_1 == null) {
                    v4_3 = 0;
                } else {
                    com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_2 = v4_1.getVideoLayerItemInfo();
                    if (v4_2 == null) {
                    } else {
                        v4_3 = v4_2.getVideoInfos();
                    }
                }
                java.util.List v5_2;
                int v0_3 = com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.a(v0_2, v4_3);
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_4 = this.this$0;
                java.util.List v5_0 = v2_5.getLiveMixLayerConfig();
                if (v5_0 == null) {
                    v5_2 = 0;
                } else {
                    java.util.List v5_1 = v5_0.getVideoLayerItemInfo();
                    if (v5_1 == null) {
                    } else {
                        v5_2 = v5_1.getVideoInfos();
                    }
                }
                int v0_4 = (v0_3 + com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.a(v4_4, v5_2));
                com.yunke.home.ui.main.quick.QuickBroadcastingViewModel v4_6 = this.this$0;
                int v2_0 = v2_5.getLiveGreenLayerConfig();
                if (v2_0 != 0) {
                    int v2_1 = v2_0.getFrontVideoLayerItemInfo();
                    if (v2_1 != 0) {
                        v3_0 = v2_1.getVideoInfos();
                    }
                }
                v0_5 = (v0_4 + com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.a(v4_6, v3_0));
            }
            int v2_3 = 100;
            if (v1_0 != null) {
                v2_3 = ((v0_5 * 100) / v1_0);
            }
            int v0_8 = new com.yunke.home.model.vo.PreLiveInfoVO(((com.yunke.api.live.model.LiveInfo) kotlin.collections.CollectionsKt___CollectionsKt.c0(((java.util.List) p7))), v2_3);
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.e(this.this$0).setValue(d4.a.c(((java.util.List) p7).size()));
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_8));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.e(this.this$0).setValue(d4.a.c(0));
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
            return kotlin.l.a;
        }
    }
}
