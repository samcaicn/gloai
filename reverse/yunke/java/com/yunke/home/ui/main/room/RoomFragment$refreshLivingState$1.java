package com.yunke.home.ui.main.room;
final class RoomFragment$refreshLivingState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$refreshLivingState$1(com.yunke.home.ui.main.room.RoomFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.room.RoomFragment$refreshLivingState$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.room.RoomFragment$refreshLivingState$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        androidx.lifecycle.Lifecycle$State v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            boolean v5_4 = kotlinx.coroutines.x0.b();
            androidx.lifecycle.Lifecycle$State v1_0 = new com.yunke.home.ui.main.room.RoomFragment$refreshLivingState$1$currentLivingState$1(0);
            this.label = 1;
            p5 = kotlinx.coroutines.g.e(v5_4, v1_0, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        boolean v5_3 = ((Boolean) p5).booleanValue();
        if (this.this$0.getViewLifecycleOwner().getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.INITIALIZED)) {
            com.yunke.home.ui.main.room.RoomFragment.g0(this.this$0, v5_3);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
