package com.yunke.helper.ui.newMain;
public final class NewMainActivity$getOldgetOprateLimit$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$getOldgetOprateLimit$1(com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.newMain.NewMainActivity p0, com.yunke.entity.YunkeDataEntity p1)
    {
        com.yunke.helper.ui.newMain.NewMainActivity$getOldgetOprateLimit$1.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.helper.ui.newMain.NewMainActivity p2, com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.repository.db.dao.FunctionalFrequencyDao v0_3 = com.yunke.repository.db.AppDB.Companion.get(p2).getFunctionalFrequencyDao();
        com.yunke.repository.db.table.FunctionalFrequencyModel v2_2 = com.yunke.helper.ui.newMain.NewMainActivity.T(p2);
        com.yunke.common.net.entity.FunctionOprateLimitEntity v3_1 = p3.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data");
        v0_3.insertAll(v2_2.u(((com.yunke.common.net.entity.FunctionOprateLimitEntity) v3_1)));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            com.yunke.repository.db.AppDB.Companion.get(this.a).runInTransaction(new com.yunke.helper.ui.newMain.c(this.a, p4));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
