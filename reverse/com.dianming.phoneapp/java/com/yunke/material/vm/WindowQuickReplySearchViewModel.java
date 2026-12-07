package com.yunke.material.vm;
public final class WindowQuickReplySearchViewModel extends com.yunke.material.base.base.BaseViewModel {
    private androidx.lifecycle.MutableLiveData a;
    private final com.yunke.material.MaterialMutableLiveDataStatus b;
    private int c;
    private int d;
    private String e;
    private String f;

    public WindowQuickReplySearchViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        this.e = "";
        this.f = "1";
        this.a.setValue(Integer.valueOf(0));
        this.e = "";
        return;
    }

    public static synthetic void e(com.yunke.material.vm.WindowQuickReplySearchViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.a;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus c()
    {
        return this.b;
    }

    public final void d(boolean p4)
    {
        if (p4 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.b.setStart();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, "4")) {
            retrofit2.Call v4_2 = com.yunke.common.net.d.with();
            com.yunke.material.vm.WindowQuickReplySearchViewModel$loadMaterialData$2 v0_4 = new com.yunke.common.net.request.material.RequestMaterialBody().pageNum(this.c).pageSize(this.d);
            String v1_3 = this.a.getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            v4_2.R0(v0_4.type(((Number) v1_3).intValue()).content(this.e).materialType(Integer.valueOf(3)).groupType(this.f)).enqueue(new com.yunke.material.vm.WindowQuickReplySearchViewModel$loadMaterialData$2(this));
            return;
        } else {
            com.yunke.util.LogUtils.a.c("-----当前事个人素材");
            retrofit2.Call v4_7 = com.yunke.common.net.d.with();
            String v1_12 = new com.yunke.common.net.request.material.RequestMaterialBody();
            String v2_1 = this.a.getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v4_7.W(v1_12.type(((Number) v2_1).intValue()).content(this.e).materialType(Integer.valueOf(1)).pageNum(this.c).pageSize(this.d)).enqueue(new com.yunke.material.vm.WindowQuickReplySearchViewModel$loadMaterialData$1(this));
            return;
        }
    }

    public final void f(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void g(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.e = p2;
        this.f = p3;
        com.yunke.material.vm.WindowQuickReplySearchViewModel.e(this, 0, 1, 0);
        return;
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void h(int p2)
    {
        this.a.setValue(Integer.valueOf(p2));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
