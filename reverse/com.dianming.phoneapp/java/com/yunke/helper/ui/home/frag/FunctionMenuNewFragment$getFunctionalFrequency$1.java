package com.yunke.helper.ui.home.frag;
public final class FunctionMenuNewFragment$getFunctionalFrequency$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.frag.FunctionMenuNewFragment a;

    FunctionMenuNewFragment$getFunctionalFrequency$1(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p0, com.yunke.entity.DataEntity p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$getFunctionalFrequency$1.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p2, com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.repository.db.dao.FunctionalFrequencyDao v2_2 = p2.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireActivity()");
        com.yunke.repository.db.dao.FunctionalFrequencyDao v2_1 = com.yunke.repository.db.AppDB.Companion.get(v2_2).getFunctionalFrequencyDao();
        Object v3_1 = p3.getData();
        com.yunke.repository.db.table.FunctionalFrequencyModel v0_2 = ((com.yunke.repository.db.table.FunctionalFrequencyModel) v3_1);
        v0_2.setKey(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data.apply {\n      …                        }");
        v2_1.insertAll(v0_2);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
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
        if (p3.code() == 404) {
            com.yunke.common.net.PrivateDomainAddress.a.a();
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            com.yunke.helper.ui.home.frag.FunctionMenuNewFragment v1_2 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireActivity()");
            com.yunke.repository.db.AppDB.Companion.get(v1_2).runInTransaction(new com.yunke.helper.ui.home.frag.n(this.a, p4));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
