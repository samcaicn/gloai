package com.yunke.aioutbound.view.main.intention;
public final class IntentionViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public static final java.util.List g;
    public final androidx.lifecycle.MutableLiveData a;
    public java.util.ArrayList b;
    public String c;
    public String d;
    public Integer e;
    public Integer f;

    static IntentionViewModel()
    {
        com.yunke.aioutbound.view.main.intention.IntentionViewModel.g = kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(1), Integer.valueOf(9), Integer.valueOf(10)}));
        return;
    }

    public IntentionViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b()
    {
        su1 v2_0 = this.b;
        int v5_0 = this.e;
        tu1 v1_0 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        int v3_0 = this.c;
        if (v3_0 == 0) {
            v3_0 = "2023-01-01";
        }
        int v4_0 = this.d;
        if (v4_0 != 0) {
            v1_0 = v4_0;
        }
        tu1 v1_5;
        tu1 v1_1 = kotlin.TuplesKt.to(v3_0, v1_0);
        if ((v2_0 != null) && (!v2_0.isEmpty())) {
            v1_5 = 0;
        } else {
            v1_5 = com.yunke.aioutbound.view.main.intention.IntentionViewModel.g;
        }
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new tu1(this, v2_0, ((String) v1_1.component1()), ((String) v1_1.component2()), v5_0, v1_5, 0), new su1(this, 0), 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    public final void c(android.content.Context p7, String p8, String p9)
    {
        p7.getClass();
        p8.getClass();
        if (!kotlin.text.StringsKt.isBlank(p8)) {
            q40.x(p7, p8, p9, 0, new qh(this, 16), 24);
            return;
        } else {
            this.getToastLd().postValue("号码为空，无法拨号");
            return;
        }
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.b();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.b();
        return;
    }
}
