package com.yunke.helper.script.growup;
final class GrowUpHomeLookTiktokVideoScript$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;

    GrowUpHomeLookTiktokVideoScript$a(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.growup.GrowUpHomeLookTiktokVideoScript$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_1 = this.b.iterator();
            while (v5_1.hasNext()) {
                com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v0_3 = ((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) v5_1.next());
                android.app.Application v2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v2).getTiktokLocalityLookHistoryDao().insertLookHistory(v0_3);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
