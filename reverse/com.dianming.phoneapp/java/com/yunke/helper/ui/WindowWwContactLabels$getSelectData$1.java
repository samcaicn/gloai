package com.yunke.helper.ui;
public final class WindowWwContactLabels$getSelectData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WindowWwContactLabels a;

    WindowWwContactLabels$getSelectData$1(com.yunke.helper.ui.WindowWwContactLabels p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            java.util.Iterator v4_6 = ((com.yunke.common.net.entity.WwCustomerLabelsDataEntity) p4.getData());
            com.yunke.helper.ui.WindowWwContactLabels.h(this.a, new java.util.ArrayList());
            com.yunke.helper.ui.WindowWwContactLabels.i(this.a, new java.util.ArrayList());
            if ((v4_6.getAll() != null) && (v4_6.getAll().size() > 0)) {
                com.yunke.common.net.entity.WwCustomerTagEntity v0_6 = com.yunke.helper.ui.WindowWwContactLabels.c(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                v0_6.clear();
                com.yunke.common.net.entity.WwCustomerTagEntity v0_8 = com.yunke.helper.ui.WindowWwContactLabels.c(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                v0_8.addAll(v4_6.getAll());
            }
            if ((v4_6.getPersonal() != null) && (v4_6.getPersonal().size() > 0)) {
                com.yunke.common.net.entity.WwCustomerTagEntity v0_13 = com.yunke.helper.ui.WindowWwContactLabels.g(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
                v0_13.clear();
                java.util.Iterator v4_3 = v4_6.getPersonal().iterator();
                while (v4_3.hasNext()) {
                    com.yunke.common.net.entity.WwCustomerTagEntity v0_19 = ((com.yunke.common.net.entity.WwCustomerTagEntity) v4_3.next());
                    java.util.ArrayList v1_6 = com.yunke.helper.ui.WindowWwContactLabels.g(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                    v1_6.add(v0_19.getId());
                    java.util.ArrayList v1_9 = com.yunke.helper.ui.WindowWwContactLabels.f(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_9);
                    v1_9.add(v0_19);
                }
            }
            java.util.Iterator v4_5 = com.yunke.helper.ui.WindowWwContactLabels.e(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
            v4_5.b(com.yunke.helper.ui.WindowWwContactLabels.c(this.a), com.yunke.helper.ui.WindowWwContactLabels.g(this.a));
            java.util.Iterator v4_8 = com.yunke.helper.ui.WindowWwContactLabels.d(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
            v4_8.e();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
