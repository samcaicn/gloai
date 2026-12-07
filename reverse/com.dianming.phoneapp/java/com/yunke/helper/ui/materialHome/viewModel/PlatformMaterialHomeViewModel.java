package com.yunke.helper.ui.materialHome.viewModel;
public final class PlatformMaterialHomeViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private com.yunke.common.net.entity.MaterialGroupNameEntity b;
    private int c;
    private int d;

    static PlatformMaterialHomeViewModel()
    {
        return;
    }

    public PlatformMaterialHomeViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel p0, boolean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.c(p1, p2);
        return;
    }

    public final com.yunke.common.net.entity.MaterialGroupNameEntity a()
    {
        return this.b;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.a;
    }

    public final void c(boolean p3, int p4)
    {
        com.yunke.util.j.d("-----loadArticleData-----");
        if (this.b != null) {
            if (p3 == null) {
                this.c = (this.c + 1);
            } else {
                this.c = 1;
            }
            retrofit2.Call v3_4 = new com.yunke.common.net.request.MaterialListBody().setPageNum(this.c).setPageSize(this.d);
            StringBuilder v0_3 = this.b;
            if ((v0_3 == null) || (v0_3.getType() != 2)) {
                StringBuilder v0_6 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                v3_4.setGroupId(v0_6.getId());
                v3_4.setType(0);
            } else {
                StringBuilder v0_9 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                StringBuilder v0_10 = v0_9.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "mEntity!!.id");
                v3_4.setType(Integer.valueOf(Integer.parseInt(v0_10)));
            }
            if (p4 == null) {
                this.a.setStart();
            }
            com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel$loadArticleData$1 v4_3 = com.yunke.util.GsonUtils.a.d(v3_4);
            StringBuilder v0_15 = new StringBuilder();
            v0_15.append("-----loadArticleData-----开始获取内容---");
            v0_15.append(v4_3);
            com.yunke.util.j.d(v0_15.toString());
            com.yunke.common.net.d.witchNewWxz().N2(v3_4).enqueue(new com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel$loadArticleData$1(this));
            return;
        } else {
            return;
        }
    }

    public final void e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.witchNewWxz().S2(new com.yunke.common.net.request.SaveMaterilaCountBody().setMaterialId(p3).setMaterialType(0)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel$materialShare$1());
        return;
    }

    public void extras(android.os.Bundle p3)
    {
        super.extras(p3);
        if (p3 != null) {
            StringBuilder v0_3 = com.yunke.util.GsonUtils.a;
            String v3_1 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v0_3.a(p3.getString("entity", ""), com.yunke.common.net.entity.MaterialGroupNameEntity));
            this.b = v3_1;
            String v3_2 = v0_3.d(v3_1);
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("-----PlatformMaterialHomeViewModel-----mEntity--");
            v0_1.append(v3_2);
            com.yunke.util.j.d(v0_1.toString());
        }
        return;
    }

    public final void f(com.yunke.common.net.entity.MaterialGroupNameEntity p1)
    {
        this.b = p1;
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
