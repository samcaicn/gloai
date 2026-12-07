package com.yunke.aioutbound.view.task.create.preciseclue;
public final class AreaSelectActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final cg Companion = None;
    public static final String EXTRA_SELECTED_AREAS = "extra_selected_areas";
    public static final String EXTRA_SINGLE_SELECT = "extra_single_select";
    public static final String RESULT_AREAS = "result_areas";
    private final com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter cityAdapter;
    private final java.util.List cityList;
    private lf0 currentCity;
    private nf0 currentProvince;
    private final kotlin.Lazy districtAdapter$delegate;
    private java.util.List districtList;
    private final com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter provinceAdapter;
    private final java.util.List provinceList;
    private final kotlin.Lazy singleSelect$delegate;

    static AreaSelectActivity()
    {
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity.Companion = new cg();
        return;
    }

    public AreaSelectActivity()
    {
        this.singleSelect$delegate = kotlin.LazyKt.lazy(new bg(this, 0));
        this.provinceList = new java.util.ArrayList();
        this.cityList = new java.util.ArrayList();
        this.districtList = kotlin.collections.CollectionsKt.emptyList();
        this.provinceAdapter = new com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter(1);
        this.cityAdapter = new com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter(0, 1, 0);
        this.districtAdapter$delegate = kotlin.LazyKt.lazy(new bg(this, 1));
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter access$getCityAdapter$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return p0.cityAdapter;
    }

    public static final synthetic java.util.List access$getCityList$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return p0.cityList;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter access$getProvinceAdapter$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return p0.provinceAdapter;
    }

    public static final synthetic java.util.List access$getProvinceList$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return p0.provinceList;
    }

    public static final synthetic void access$loadCities(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        p0.loadCities();
        return;
    }

    public static final synthetic void access$loadDistricts(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, boolean p1)
    {
        p0.loadDistricts(p1);
        return;
    }

    public static final synthetic void access$restoreDistrictSelection(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        p0.restoreDistrictSelection();
        return;
    }

    public static final synthetic void access$setCurrentCity$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, lf0 p1)
    {
        p0.currentCity = p1;
        return;
    }

    public static final synthetic void access$setCurrentProvince$p(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, nf0 p1)
    {
        p0.currentProvince = p1;
        return;
    }

    private final void confirmAndFinish()
    {
        int v0_0 = this.currentProvince;
        android.content.Intent v1_0 = this.currentCity;
        if (v0_0 == 0) {
            int v0_3 = this.viewModel();
            if (v0_3 != 0) {
                int v0_4 = v0_3.getToastLd();
                if (v0_4 != 0) {
                    v0_4.postValue(this.getString(com.yunke.lib_common.R$string.please_select_clue_area));
                }
            }
        } else {
            String v8 = v0_0.a;
            String v5 = v0_0.b;
            if (v1_0 != null) {
                String v3_0 = v1_0.a;
                String v6 = v1_0.c;
                int v0_5 = kotlin.collections.CollectionsKt.toSet(this.getDistrictAdapter().b);
                if (!v0_5.isEmpty()) {
                    if ((this.getSingleSelect()) || ((((java.util.Collection) this.districtList).isEmpty()) || (v0_5.size() != this.districtList.size()))) {
                        android.content.Intent v1_10 = new java.util.ArrayList();
                        int v0_6 = v0_5.iterator();
                        while (v0_6.hasNext()) {
                            com.yunke.aioutbound.bean.PreciseClueAreaBean v2_4 = ((String) v0_6.next());
                            String v4_2 = ((Iterable) this.districtList).iterator();
                            do {
                                String v7_1;
                                com.yunke.aioutbound.bean.PreciseClueAreaBean v9_0 = 0;
                                if (!v4_2.hasNext()) {
                                    v7_1 = 0;
                                    break;
                                } else {
                                    v7_1 = v4_2.next();
                                }
                            } while(!kotlin.jvm.internal.Intrinsics.areEqual(((mf0) v7_1).a, v2_4));
                            String v7_2 = ((mf0) v7_1);
                            if (v7_2 != null) {
                                com.yunke.aioutbound.bean.PreciseClueAreaBean v2_5 = v7_2;
                                String v7_3 = v2_5.c;
                                com.yunke.aioutbound.bean.PreciseClueAreaBean v9_1 = v3_0;
                                String v3_1 = v2_5.a;
                                v3_0 = v9_1;
                                v9_0 = new com.yunke.aioutbound.bean.PreciseClueAreaBean(v3_1, qq0.i(v5, "-", v6, "-", v7_3), v5, v6, v7_3, v8, v9_1, v3_1);
                            }
                            if (v9_0 != null) {
                                v1_10.add(v9_0);
                            }
                            return;
                        }
                        int v0_7 = v1_10;
                    } else {
                        v0_7 = kotlin.collections.CollectionsKt.listOf(new com.yunke.aioutbound.bean.PreciseClueAreaBean(v3_0, ec4.c(v5, "-", v6), v5, v6, "", v8, v3_0, ""));
                    }
                    android.content.Intent v1_12 = new android.content.Intent();
                    v1_12.putExtra("result_areas", new java.util.ArrayList(((java.util.Collection) v0_7)));
                    this.setResult(-1, v1_12);
                    this.finish();
                    return;
                } else {
                    int v0_12 = this.viewModel();
                    if (v0_12 != 0) {
                        int v0_2 = v0_12.getToastLd();
                        if (v0_2 != 0) {
                            v0_2.postValue(this.getString(com.yunke.lib_common.R$string.please_select_clue_area));
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private static final com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter districtAdapter_delegate$lambda$0(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p1)
    {
        return new com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter(p1.getSingleSelect());
    }

    private final com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter getDistrictAdapter()
    {
        return ((com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter) this.districtAdapter$delegate.getValue());
    }

    private final boolean getSingleSelect()
    {
        return ((Boolean) this.singleSelect$delegate.getValue()).booleanValue();
    }

    public static synthetic void l(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity.setListener$lambda$0(p0, p1);
        return;
    }

    private final void loadCities()
    {
        this.cityList.clear();
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_1 = this.currentProvince;
        if (v0_1 != null) {
            fs2 v1_2 = this.cityList;
            int v2_6 = this.getContext();
            com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_6 = v0_1.a;
            v2_6.getClass();
            String v3_0 = r22.J(v2_6);
            com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_2 = v3_0.query("cities", new String[] {"code", "name", "province_code"}), "province_code = ?", new String[] {v0_6}), 0, 0, "code ASC");
            int v2_2 = new java.util.ArrayList();
            while (v0_2.moveToNext()) {
                String v5_3 = v0_2.getString(0);
                String v6_2 = "";
                if (v5_3 == null) {
                    v5_3 = "";
                }
                String v7_2 = v0_2.getString(2);
                if (v7_2 == null) {
                    v7_2 = "";
                } else {
                }
                String v8_2 = v0_2.getString(1);
                if (v8_2 != null) {
                    v6_2 = v8_2;
                }
                v2_2.add(new lf0(v5_3, v7_2, v6_2));
            }
            v0_2.close();
            v3_0.close();
            v1_2.addAll(v2_2);
            com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_3 = this.cityAdapter;
            fs2 v1_1 = ((Iterable) this.cityList);
            int v2_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            fs2 v1_3 = v1_1.iterator();
            while (v1_3.hasNext()) {
                v2_4.add(((lf0) v1_3.next()).c);
            }
            v0_3.setList(v2_4);
            this.cityAdapter.f(-1);
            this.cityAdapter.setOnItemClickListener(new fs2(this, 5));
            return;
        } else {
            return;
        }
    }

    private final void loadDistricts(boolean p11)
    {
        com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v0_0 = this.currentCity;
        if (v0_0 != null) {
            java.util.List v1_2 = this.getContext();
            com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v0_7 = v0_0.a;
            v1_2.getClass();
            mf0 v2_4 = r22.J(v1_2);
            com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v0_2 = v2_4.query("districts", new String[] {"code", "name", "city_code"}), "city_code = ?", new String[] {v0_7}), 0, 0, "code ASC");
            java.util.List v1_1 = new java.util.ArrayList();
            while (v0_2.moveToNext()) {
                z51 v4_5 = v0_2.getString(0);
                String v5_2 = "";
                if (v4_5 == null) {
                    v4_5 = "";
                }
                String v6_2 = v0_2.getString(2);
                if (v6_2 == null) {
                    v6_2 = "";
                } else {
                }
                String v7_2 = v0_2.getString(1);
                if (v7_2 != null) {
                    v5_2 = v7_2;
                }
                v1_1.add(new mf0(v4_5, v6_2, v5_2));
            }
            java.util.List v1_6;
            v0_2.close();
            v2_4.close();
            this.districtList = v1_1;
            if (!this.getSingleSelect()) {
                java.util.List v1_4 = ((Iterable) this.districtList);
                mf0 v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_4));
                java.util.List v1_5 = v1_4.iterator();
                while (v1_5.hasNext()) {
                    v2_1.add(new z51(((mf0) v1_5.next())));
                }
                v1_6 = kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.listOf(y51.a)), v2_1);
            } else {
                com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v0_9 = ((Iterable) this.districtList);
                v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_9));
                com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v0_10 = v0_9.iterator();
                while (v0_10.hasNext()) {
                    v1_6.add(new z51(((mf0) v0_10.next())));
                }
            }
            this.getDistrictAdapter().setList(v1_6);
            if (p11 != null) {
                com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v10_3 = this.getDistrictAdapter();
                v10_3.b.clear();
                v10_3.notifyDataSetChanged();
            }
            return;
        } else {
            this.districtList = kotlin.collections.CollectionsKt.emptyList();
            this.getDistrictAdapter().setList(kotlin.collections.CollectionsKt.emptyList());
            return;
        }
    }

    public static synthetic void loadDistricts$default(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.loadDistricts(p1);
        return;
    }

    private final void loadProvinces()
    {
        this.provinceList.clear();
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_1 = this.provinceList;
        xs3 v1_4 = this.getContext();
        v1_4.getClass();
        int v2_3 = r22.J(v1_4);
        xs3 v1_0 = v2_3.query("provinces", new String[] {"code", "name"}), 0, 0, 0, 0, "code ASC");
        String v3_1 = new java.util.ArrayList();
        while (v1_0.moveToNext()) {
            String v5_2 = v1_0.getString(0);
            String v6_1 = "";
            if (v5_2 == null) {
                v5_2 = "";
            }
            String v7_2 = v1_0.getString(1);
            if (v7_2 != null) {
                v6_1 = v7_2;
            }
            v3_1.add(new nf0(v5_2, v6_1));
        }
        v1_0.close();
        v2_3.close();
        v0_1.addAll(v3_1);
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_2 = this.provinceAdapter;
        xs3 v1_2 = ((Iterable) this.provinceList);
        int v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_2));
        xs3 v1_3 = v1_2.iterator();
        while (v1_3.hasNext()) {
            v2_1.add(((nf0) v1_3.next()).b);
        }
        v0_2.setList(v2_1);
        this.provinceAdapter.f(-1);
        this.provinceAdapter.setOnItemClickListener(new xs3(this, 5));
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter n(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity.districtAdapter_delegate$lambda$0(p0);
    }

    public static synthetic boolean o(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity.singleSelect_delegate$lambda$0(p0);
    }

    private final void restoreDistrictSelection()
    {
        java.util.Set v0_0 = this.currentProvince;
        if (v0_0 != null) {
            java.util.LinkedHashSet v1_0 = this.currentCity;
            if (v1_0 != null) {
                String v2_5 = this.getIntent().getSerializableExtra("extra_selected_areas");
                if (v2_5 != null) {
                    String v2_0;
                    if (!(v2_5 instanceof java.util.ArrayList)) {
                        v2_0 = 0;
                    } else {
                        v2_0 = ((java.util.ArrayList) v2_5);
                    }
                    if (v2_0 != null) {
                        java.util.ArrayList v3_2 = new java.util.ArrayList();
                        int v4 = v2_0.size();
                        int v5 = 0;
                        int v6 = 0;
                        while (v6 < v4) {
                            Object v7 = v2_0.get(v6);
                            v6++;
                            boolean v8_1 = ((com.yunke.aioutbound.bean.PreciseClueAreaBean) v7);
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v8_1.getProvince(), v0_0.b)) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_1.getCity(), v1_0.c))) {
                                v3_2.add(v7);
                            }
                        }
                        java.util.Set v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_2));
                        java.util.LinkedHashSet v1_2 = v3_2.size();
                        while (v5 < v1_2) {
                            String v2_1 = v3_2.get(v5);
                            v5++;
                            v0_2.add(((com.yunke.aioutbound.bean.PreciseClueAreaBean) v2_1).getId());
                        }
                        java.util.Set v0_3 = kotlin.collections.CollectionsKt.toSet(v0_2);
                        com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v11_1 = this.getDistrictAdapter();
                        v11_1.getClass();
                        v0_3.getClass();
                        java.util.LinkedHashSet v1_3 = v11_1.b;
                        v1_3.clear();
                        v1_3.addAll(v0_3);
                        v11_1.notifyDataSetChanged();
                    }
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, android.view.View p1)
    {
        p0.onBackPressed();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p0, android.view.View p1)
    {
        p0.confirmAndFinish();
        return;
    }

    private final void setupRecyclerViews()
    {
        int v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1065353216);
        int v1_2 = this.getContext();
        androidx.recyclerview.widget.RecyclerView v2_8 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v2_8 != null) {
            androidx.recyclerview.widget.RecyclerView v2_0 = v2_8.rvProvince;
            if (v2_0 != null) {
                v2_0.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v1_2));
                if (v2_0.getItemDecorationCount() == 0) {
                    ee.x(0, 0, v0_1, 0, v2_0);
                }
                v2_0.setAdapter(this.provinceAdapter);
            }
        }
        androidx.recyclerview.widget.RecyclerView v2_2 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v2_2 != null) {
            androidx.recyclerview.widget.RecyclerView v2_3 = v2_2.rvCity;
            if (v2_3 != null) {
                v2_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v1_2));
                if (v2_3.getItemDecorationCount() == 0) {
                    ee.x(0, 0, v0_1, 0, v2_3);
                }
                v2_3.setAdapter(this.cityAdapter);
            }
        }
        androidx.recyclerview.widget.RecyclerView v2_5 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v2_5 != null) {
            androidx.recyclerview.widget.RecyclerView v2_6 = v2_5.rvDistrict;
            if (v2_6 != null) {
                v2_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v1_2));
                if (v2_6.getItemDecorationCount() == 0) {
                    ee.x(0, 0, v0_1, 0, v2_6);
                }
                v2_6.setAdapter(this.getDistrictAdapter());
            }
        }
        return;
    }

    private static final boolean singleSelect_delegate$lambda$0(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectActivity p2)
    {
        return p2.getIntent().getBooleanExtra("extra_single_select", 1);
    }

    public void initData()
    {
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_10 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v0_10 != null) {
            com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_14 = v0_10.tvTitle;
            if (v0_14 != null) {
                v0_14.setText(this.getString(com.yunke.lib_common.R$string.select_area));
            }
        }
        this.setupRecyclerViews();
        this.loadProvinces();
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_9 = this.getIntent().getSerializableExtra("extra_selected_areas");
        if (v0_9 != null) {
            com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_11;
            Object v3_0 = 0;
            if (!(v0_9 instanceof java.util.ArrayList)) {
                v0_11 = 0;
            } else {
                v0_11 = ((java.util.ArrayList) v0_9);
            }
            if ((v0_11 != null) && (!v0_11.isEmpty())) {
                com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v0_13 = ((com.yunke.aioutbound.bean.PreciseClueAreaBean) kotlin.collections.CollectionsKt.first(v0_11));
                int v2_4 = ((Iterable) this.provinceList).iterator();
                while (v2_4.hasNext()) {
                    Object v4_1 = v2_4.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((nf0) v4_1).b, v0_13.getProvince())) {
                    }
                    Object v4_2 = ((nf0) v4_1);
                    if (v4_2 != null) {
                        this.currentProvince = v4_2;
                        this.provinceAdapter.f(this.provinceList.indexOf(v4_2));
                        this.loadCities();
                        int v2_8 = ((Iterable) this.cityList).iterator();
                        while (v2_8.hasNext()) {
                            Object v4_5 = v2_8.next();
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((lf0) v4_5).c, v0_13.getCity())) {
                                v3_0 = v4_5;
                                break;
                            }
                        }
                        Object v3_1 = ((lf0) v3_0);
                        if (v3_1 != null) {
                            this.currentCity = v3_1;
                            this.cityAdapter.f(this.cityList.indexOf(v3_1));
                            this.loadDistricts(0);
                            this.restoreDistrictSelection();
                        }
                    }
                }
                v4_1 = 0;
            }
        }
        if ((this.currentProvince == null) && (!((java.util.Collection) this.provinceList).isEmpty())) {
            this.currentProvince = ((nf0) kotlin.collections.CollectionsKt.first(this.provinceList));
            this.provinceAdapter.f(0);
            this.loadCities();
            if (!((java.util.Collection) this.cityList).isEmpty()) {
                this.currentCity = ((lf0) kotlin.collections.CollectionsKt.first(this.cityList));
                this.cityAdapter.f(0);
                this.loadDistricts(0);
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.ibBack;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new ag(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityAreaSelectBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ag(this, 1));
            }
        }
        return;
    }
}
