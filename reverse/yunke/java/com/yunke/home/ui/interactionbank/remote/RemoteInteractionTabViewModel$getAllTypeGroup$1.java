package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionTabViewModel$getAllTypeGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel this$0;

    public RemoteInteractionTabViewModel$getAllTypeGroup$1(String p1, com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p2, kotlin.coroutines.c p3)
    {
        this.$groupId = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getAllTypeGroup$1(this.$groupId, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getAllTypeGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v9_1 = new IllegalStateException;
            v9_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v9_1;
        } else {
            kotlin.e.b(p10);
            com.android.lib.base.data.Resource v10_8;
            if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService()) {
                androidx.lifecycle.MutableLiveData v0_3 = new com.yunke.home.model.vo.GroupVO("全部", this.$groupId, -1);
                new com.yunke.home.model.vo.GroupVO("评论", this.$groupId, 3);
                new com.yunke.home.model.vo.GroupVO("入场", this.$groupId, 0);
                new com.yunke.home.model.vo.GroupVO("点赞", this.$groupId, 1);
                new com.yunke.home.model.vo.GroupVO("关注", this.$groupId, 2);
                new com.yunke.home.model.vo.GroupVO("定时互动", this.$groupId, 4);
                v10_8 = kotlin.collections.o.m(new com.yunke.home.model.vo.GroupVO[] {v0_3, new com.yunke.home.model.vo.GroupVO("关播前互动", this.$groupId, 5)}));
                com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel.g(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v10_8));
            } else {
                v10_8 = kotlin.collections.o.m(new com.yunke.home.model.vo.GroupVO[] {new com.yunke.home.model.vo.GroupVO("全部", this.$groupId, -1), new com.yunke.home.model.vo.GroupVO("评论", this.$groupId, 3), new com.yunke.home.model.vo.GroupVO("定时互动", this.$groupId, 4)}));
            }
            return kotlin.l.a;
        }
    }
}
