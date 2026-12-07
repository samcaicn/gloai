package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseCommentRemoteViewModel$getRemoteDataList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic java.util.List $selectedList;
    final synthetic int $type;
    int I$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel this$0;

    public ChooseCommentRemoteViewModel$getRemoteDataList$1(com.yunke.api.live.model.RoomType p1, int p2, com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p3, com.yunke.api.live.model.LivePlatform p4, int p5, int p6, String p7, java.util.List p8, kotlin.coroutines.c p9)
    {
        this.$roomType = p1;
        this.$type = p2;
        this.this$0 = p3;
        this.$livePlatform = p4;
        this.$pageNum = p5;
        this.$pageSize = p6;
        this.$groupId = p7;
        this.$selectedList = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.c create(Object p11, kotlin.coroutines.c p12)
    {
        return new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getRemoteDataList$1(this.$roomType, this.$type, this.this$0, this.$livePlatform, this.$pageNum, this.$pageSize, this.$groupId, this.$selectedList, p12);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getRemoteDataList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.android.lib.base.data.Resource v0_3;
        java.util.Iterator v12;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p14);
                try {
                    if ((this.$roomType != com.yunke.api.live.model.RoomType.CAMERA_SCENE) && (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService())) {
                        androidx.lifecycle.MutableLiveData v14_9 = 0;
                    } else {
                        v14_9 = 1;
                    }
                } catch (com.android.lib.base.data.Resource v0_1) {
                    v12 = this;
                    androidx.lifecycle.MutableLiveData v14_4 = v0_1;
                    timber.log.Timber.a.s(v14_4);
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.b(v12.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v14_4));
                }
                String v11;
                com.yunke.api.live.model.InteractionAction v6_0 = 0;
                switch (this.$type) {
                    case -1:
                    default:
                        v11 = v6_0;
                        break;
                    case 0:
                        v6_0 = "incre_user";
                        break;
                    case 1:
                        v6_0 = "incre_like";
                        break;
                    case 2:
                        v6_0 = "incre_follow";
                        break;
                    case 3:
                        v11 = "danmu";
                        break;
                    case 4:
                        v11 = "incre_duration";
                        break;
                    case 5:
                        v6_0 = "incre_before_close";
                        break;
                }
                com.yunke.api.live.model.InteractionAction v6_1 = com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.a(this.this$0);
                String v7_5 = this.$livePlatform;
                int v8_6 = this.$pageNum;
                boolean v9_14 = this.$pageSize;
                String v10_2 = this.$groupId;
                this.I$0 = v14_9;
                this.label = 1;
                v12 = this;
                androidx.lifecycle.MutableLiveData v13_8 = v6_1.D(v7_5, v8_6, v9_14, v10_2, v11, this);
                if (v13_8 != v0_0) {
                    v0_3 = v14_9;
                    p14 = v13_8;
                    androidx.lifecycle.MutableLiveData v13_10 = ((com.yunke.home.model.response.PageData) p14).getList();
                    if (v13_10 != null) {
                        if (!v13_10.isEmpty()) {
                            androidx.lifecycle.MutableLiveData v14_14 = new java.util.ArrayList();
                            Object[] v1_4 = v12.$selectedList;
                            androidx.lifecycle.MutableLiveData v13_11 = v13_10.iterator();
                            while (v13_11.hasNext()) {
                                com.yunke.api.live.model.InteractionAction v6_4 = ((com.yunke.api.live.model.InteractionAction) v13_11.next());
                                if (v0_3 == null) {
                                    int v8_2;
                                    String v7_6 = v6_4.getName();
                                    if ((v1_4 == null) || (!v1_4.isEmpty())) {
                                        int v8_1 = v1_4.iterator();
                                        while (v8_1.hasNext()) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.InteractionAction) v8_1.next()).getId(), v6_4.getId())) {
                                                v8_2 = 1;
                                            }
                                        }
                                        v8_2 = 0;
                                    }
                                    v14_14.add(new com.yunke.home.model.vo.ChooseInteractionVO(v8_2, v7_6, 0, v6_4));
                                } else {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_4.getAction(), "incre_duration")) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v6_4.getAction(), "danmu")) {
                                        }
                                    }
                                    int v8_5;
                                    String v7_4 = v6_4.getName();
                                    if ((v1_4 == null) || (!v1_4.isEmpty())) {
                                        int v8_4 = v1_4.iterator();
                                        while (v8_4.hasNext()) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.InteractionAction) v8_4.next()).getId(), v6_4.getId())) {
                                                v8_5 = 1;
                                            }
                                        }
                                        v8_5 = 0;
                                    }
                                    v14_14.add(new com.yunke.home.model.vo.ChooseInteractionVO(v8_5, v7_4, 0, v6_4));
                                }
                            }
                            com.android.lib.base.data.Resource v0_6 = new StringBuilder();
                            v0_6.append("互动库：");
                            v0_6.append(v14_14);
                            Object[] v1_6 = new Object[0];
                            timber.log.Timber.a.a(v0_6.toString(), v1_6);
                            com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.b(v12.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v14_14));
                        } else {
                        }
                    }
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.b(v12.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    return kotlin.l.a;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    androidx.lifecycle.MutableLiveData v13_9 = new IllegalStateException;
                    v13_9("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_9;
                } else {
                    v0_3 = this.I$0;
                    kotlin.e.b(p14);
                    v12 = this;
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            v14_4 = v0_4;
            v12 = this;
        }
        return kotlin.l.a;
    }
}
