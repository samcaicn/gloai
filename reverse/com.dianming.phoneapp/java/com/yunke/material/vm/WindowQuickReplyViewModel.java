package com.yunke.material.vm;
public final class WindowQuickReplyViewModel extends com.yunke.material.base.base.BaseViewModel {
    private final com.yunke.material.MaterialMutableLiveDataStatus a;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;
    private String e;
    private String f;

    public WindowQuickReplyViewModel()
    {
        this.a = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = 1;
        this.d = 10;
        this.e = "1";
        this.f = "";
        return;
    }

    public static synthetic void f(com.yunke.material.vm.WindowQuickReplyViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.e(p1);
        return;
    }

    public final String b()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus d()
    {
        return this.a;
    }

    public final void e(boolean p4)
    {
        if (p4 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.a.setStart();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "4")) {
            com.yunke.common.net.d.with().R0(new com.yunke.common.net.request.material.RequestMaterialBody().pageNum(this.c).pageSize(this.d).type(0).materialType(Integer.valueOf(3)).groupId(this.f).groupType(this.e)).enqueue(new com.yunke.material.vm.WindowQuickReplyViewModel$loadMaterialData$2(this));
            return;
        } else {
            com.yunke.util.LogUtils.a.c("-----当前事个人素材");
            com.yunke.common.net.d.with().W(new com.yunke.common.net.request.material.RequestMaterialBody().type(0).materialType(Integer.valueOf(1)).pageNum(this.c).pageSize(this.d).groupId(this.f)).enqueue(new com.yunke.material.vm.WindowQuickReplyViewModel$loadMaterialData$1(this));
            return;
        }
    }

    public void extras(android.os.Bundle p3)
    {
        super.extras(p3);
        if (p3 != null) {
            String v3_1 = p3.getString("type", "1");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "arguments.getString(\"type\", \"1\")");
            this.e = v3_1;
            this.f = "";
        }
        return;
    }

    public final void g()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "4")) {
            com.yunke.common.net.d.with().u0(new com.yunke.common.net.request.material.MaterialLabelBody().setGroupType(this.e)).enqueue(new com.yunke.material.vm.WindowQuickReplyViewModel$loadMaterialGroupList$2(this));
            return;
        } else {
            com.yunke.common.net.d.with().i(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.material.vm.WindowQuickReplyViewModel$loadMaterialGroupList$1(this));
            return;
        }
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void h(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.f = p3;
        com.yunke.material.vm.WindowQuickReplyViewModel.f(this, 0, 1, 0);
        return;
    }

    public final void i(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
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
