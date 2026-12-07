package com.yunke.helper.ui.contactAddress;
final class ContactAddressHomeActivity$getContactData$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity b;

    ContactAddressHomeActivity$getContactData$1(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public static synthetic void a(com.yunke.repository.db.dao.PhoneAddressBookDao p0, java.util.List p1, kotlin.jvm.internal.Ref$BooleanRef p2)
    {
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$getContactData$1.b(p0, p1, p2);
        return;
    }

    private static final void b(com.yunke.repository.db.dao.PhoneAddressBookDao p5, java.util.List p6, kotlin.jvm.internal.Ref$BooleanRef p7)
    {
        StringBuilder v0_3 = kotlin.collections.CollectionsKt.toSet(p5.getAllPhones());
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        com.yunke.util.LogUtils v6_4 = p6.iterator();
        while (v6_4.hasNext()) {
            String v2_1 = v6_4.next();
            boolean v3_1 = ((com.yunke.repository.db.table.PhoneAddressBookModel) v2_1);
            if ((!android.text.TextUtils.isEmpty(v3_1.getPhone())) && (!v0_3.contains(v3_1.getPhone()))) {
                v1_1.add(v2_1);
            }
        }
        if (!v1_1.isEmpty()) {
            p7.element = 1;
            String v7_1 = v1_1.size();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("批量添加 ");
            v0_2.append(v7_1);
            v0_2.append(" 个号码");
            com.yunke.util.LogUtils.a.c(v0_2.toString());
            p5.phoneAddressBookInsertBatch(v1_1);
        }
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$getContactData$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$getContactData$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_11 = new kotlin.jvm.internal.Ref$BooleanRef();
            long v0_3 = new com.yunke.helper.ui.contactAddress.ContactAddressUtil().d(this.b);
            if (!v0_3.isEmpty()) {
                int v1_3 = com.yunke.repository.db.AppDB.Companion.get(this.b);
                v1_3.runInTransaction(new com.yunke.helper.ui.contactAddress.e(v1_3.getPhoneAddressBookDao(), v0_3, v5_11));
                com.yunke.common.utils.b0.r("key_contact_address_date", new java.util.Date().getTime());
            }
            if (v5_11.element) {
                com.yunke.util.LogUtils.a.c("刷新数据");
                com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel.j(com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.L(this.b), 0, 1, 0);
            }
            kotlin.Unit v5_7 = com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity.K(this.b);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_7);
            v5_7.p(500);
            return kotlin.Unit.INSTANCE;
        }
    }
}
