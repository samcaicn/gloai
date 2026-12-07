package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseCommentRemoteViewModel$getAllTypeGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel this$0;

    public ChooseCommentRemoteViewModel$getAllTypeGroup$1(com.yunke.api.live.model.RoomType p1, String p2, com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p3, kotlin.coroutines.c p4)
    {
        this.$roomType = p1;
        this.$groupId = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllTypeGroup$1(this.$roomType, this.$groupId, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllTypeGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v14_1 = new IllegalStateException;
            v14_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v14_1;
        } else {
            kotlin.e.b(p15);
            com.android.lib.base.data.Resource v15_14;
            if (this.$roomType == com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
                v15_14 = kotlin.collections.o.m(new com.yunke.home.model.vo.GroupVO[] {new com.yunke.home.model.vo.GroupVO("全部", this.$groupId, -1), new com.yunke.home.model.vo.GroupVO("评论", this.$groupId, 3), new com.yunke.home.model.vo.GroupVO("定时互动", this.$groupId, 4)}));
                com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v15_14));
            } else {
                if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService()) {
                    com.yunke.home.model.vo.GroupVO v7_1 = new com.yunke.home.model.vo.GroupVO("全部", this.$groupId, -1);
                    new com.yunke.home.model.vo.GroupVO("评论", this.$groupId, 3);
                    new com.yunke.home.model.vo.GroupVO("入场", this.$groupId, 0);
                    new com.yunke.home.model.vo.GroupVO("点赞", this.$groupId, 1);
                    new com.yunke.home.model.vo.GroupVO("关注", this.$groupId, 2);
                    new com.yunke.home.model.vo.GroupVO("定时互动", this.$groupId, 4);
                    v15_14 = kotlin.collections.o.m(new com.yunke.home.model.vo.GroupVO[] {v7_1, new com.yunke.home.model.vo.GroupVO("关播前互动", this.$groupId, 5)}));
                } else {
                }
            }
            return kotlin.l.a;
        }
    }
}
