package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialRecommendFilter extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter c;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter d;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter e;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter f;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] g;
    private final String a;
    private final Integer b;

    static MaterialRecommendFilter()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.c = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter("ALL", 0, "全部", 0);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.d = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter("MOMENTS", 1, "朋友圈", Integer.valueOf(-6));
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.e = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter("NEW", 2, "NEW", Integer.valueOf(-8));
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.f = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter("UPDATED", 3, "已更新", Integer.valueOf(-9));
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.g = com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.a();
        return;
    }

    private MaterialRecommendFilter(String p1, int p2, String p3, Integer p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] a()
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] {com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.c, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.d, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.e, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.f});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[]) com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.g.clone());
    }

    public final Integer b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.a;
    }
}
