package com.yunke.aioutbound.view.pay;
public final class MonthlySubscriptionViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public MonthlySubscriptionViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static String b(Long p4, String p5)
    {
        if ((p4 != null) && (p4.longValue() > 0)) {
            return com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(p4, new String[] {p5}));
        } else {
            return "";
        }
    }

    public static pp2 c(com.yunke.module_api.bean.MonthlySubscriptionItem p14, String p15, String p16, String p17, op2 p18)
    {
        String v0_5;
        if (p14.getSubscriberType() != 2) {
            v0_5 = np2.b;
        } else {
            v0_5 = np2.a;
        }
        String v0_1;
        String v0_2;
        mp2 v12;
        np2 v11 = v0_5;
        String v0_8 = p14.getPackageCategory();
        if (v0_8 == 2) {
            v0_1 = mp2.a;
            v12 = v0_1;
            v0_2 = 0;
        } else {
            if (v0_8 == 3) {
                v0_1 = mp2.b;
            } else {
                v0_2 = 0;
                v12 = 0;
            }
        }
        String v1_2 = p14.getPackageName();
        if (v1_2 == null) {
            v1_2 = "";
        }
        String v4_1;
        String v3 = v1_2;
        String v1_3 = p14.getLargeModelNames();
        p15.getClass();
        if (v1_3 == null) {
            v4_1 = p15;
        } else {
            if (!kotlin.text.StringsKt.isBlank(v1_3)) {
                v0_2 = v1_3;
            }
            if (v0_2 != null) {
                v4_1 = v0_2;
            }
        }
        Long v15_1 = p14.getRemainingMinutes();
        String v0_4 = new StringBuilder();
        v0_4.append(v15_1);
        v0_4.append(p16);
        return new pp2(v3, v4_1, v0_4.toString(), com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel.b(p14.getCreateTime(), "yyyy-MM-dd HH:mm"), com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel.b(p14.getEffectiveStart(), "yyyy-MM-dd HH:mm:ss"), p17, com.yunke.aioutbound.view.pay.MonthlySubscriptionViewModel.b(p14.getEffectiveEnd(), "yyyy-MM-dd HH:mm:ss"), p14.getEffectiveEnd(), v11, v12, p18);
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new qp2(2, 0), new bv0(this, 24), 0, 0, 0, 0, 0, 124, 0);
        return;
    }
}
