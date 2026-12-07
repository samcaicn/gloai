package com.yunke.helper.ui.newMain;
public final class NewMainActivity$getOprateLimit$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$getOprateLimit$1(com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.entity.DataEntity p0, com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        com.yunke.helper.ui.newMain.NewMainActivity$getOprateLimit$1.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.entity.DataEntity p2, com.yunke.helper.ui.newMain.NewMainActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if ((!com.yunke.common.net.PrivateDomainAddress.a.a()) && (((com.yunke.repository.db.table.FunctionalFrequencyModel) p2.getData()).getAddFriendBatchSearchCount() == 0)) {
            com.yunke.util.LogUtils.a.c("----私有部署，没有返回数量---");
            ((com.yunke.repository.db.table.FunctionalFrequencyModel) p2.getData()).setAddFriendBatchSearchCount(60);
        }
        com.yunke.repository.db.dao.FunctionalFrequencyDao v3_2 = com.yunke.repository.db.AppDB.Companion.get(p3).getFunctionalFrequencyDao();
        Object v2_1 = p2.getData();
        com.yunke.repository.db.table.FunctionalFrequencyModel v0_8 = ((com.yunke.repository.db.table.FunctionalFrequencyModel) v2_1);
        v0_8.setKey(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "body.data.apply {\n      …                        }");
        v3_2.insertAll(v0_8);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        if (!com.yunke.common.net.PrivateDomainAddress.a.a()) {
            com.yunke.helper.ui.newMain.NewMainActivity.O(this.a);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        super.onResponse(p2, p3);
        if ((p3.code() == 404) && (!com.yunke.common.net.PrivateDomainAddress.a.a())) {
            com.yunke.helper.ui.newMain.NewMainActivity.O(this.a);
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            com.yunke.repository.db.AppDB.Companion.get(this.a).runInTransaction(new com.yunke.helper.ui.newMain.d(p4, this.a));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
