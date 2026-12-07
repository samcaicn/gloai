package com.yunke.aioutbound.view.main.customer.create;
public final class CreateCustomerViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public static final kotlin.text.Regex B;
    public static long C;
    public String A;
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final java.util.ArrayList f;
    public final java.util.ArrayList g;
    public boolean h;
    public volatile java.util.LinkedHashMap i;
    public kotlinx.coroutines.Job j;
    public kotlinx.coroutines.Job k;
    public kotlinx.coroutines.Job l;
    public String m;
    public boolean n;
    public boolean o;
    public String p;
    public String q;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public String x;
    public final java.util.LinkedHashSet y;
    public final java.util.LinkedHashSet z;

    static CreateCustomerViewModel()
    {
        com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.B = new kotlin.text.Regex("^[A-Za-z0-9\一-\龥]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$");
        return;
    }

    public CreateCustomerViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.m = "";
        this.y = new java.util.LinkedHashSet();
        this.z = new java.util.LinkedHashSet();
        return;
    }

    public static final void b(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p2, com.yunke.module_db.bean.CustomerDbBean p3, String p4, boolean p5)
    {
        p2.getClass();
        p2.p = p3.getId();
        p2.x = 0;
        p2.v("customerName", p3.getCustomerName());
        p2.y(p4, p5);
        p2.v("company", p3.getCompany());
        p2.v("position", p3.getPosition());
        p2.v("groups", p3.getGroupName());
        return;
    }

    public static final void c(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p4, com.yunke.module_api.bean.PlanCustomerBean p5, String p6, boolean p7)
    {
        int v0_0 = p4.f;
        p4.p = p5.getId();
        p4.q = p5.getUserKey();
        String v1_14 = p5.getId();
        if ((v1_14 != null) && (v1_14.length() != 0)) {
            p4.u = 1;
            kotlin.collections.CollectionsKt.s(v0_0, new t70(9));
        }
        p4.y(p6, p7);
        p4.m(p5);
        p4.x = p5.getId();
        java.util.LinkedHashSet v5_2 = p4.y;
        v5_2.clear();
        java.util.LinkedHashSet v6_1 = p4.z;
        v6_1.clear();
        java.util.Iterator v4_4 = ((Iterable) kotlin.collections.CollectionsKt.plus(v0_0, p4.g)).iterator();
        while (v4_4.hasNext()) {
            Integer v7_3 = ((wo0) v4_4.next());
            String v1_4 = v7_3.e;
            if ((v7_3.g()) && (com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v7_3.l) != null)) {
                v5_2.add(v1_4);
            }
            if (!com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.n(v7_3)) {
                if (com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v7_3.l) == null) {
                } else {
                    v5_2.add(v1_4);
                }
            } else {
                int v0_11;
                if (!v7_3.h()) {
                    int v0_7 = ((Iterable) v7_3.m);
                    if ((!(v0_7 instanceof java.util.Collection)) || (!((java.util.Collection) v0_7).isEmpty())) {
                        int v0_8 = v0_7.iterator();
                        while (v0_8.hasNext()) {
                            if (com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(((String) v0_8.next())) != null) {
                            }
                        }
                        if (com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v7_3.l) == null) {
                            v0_11 = 0;
                            if (v0_11 != 0) {
                                v6_1.add(Integer.valueOf(v7_3.a));
                            }
                        }
                    }
                    v0_11 = 1;
                } else {
                    v0_11 = (v7_3.a().isEmpty() ^ 1);
                }
            }
        }
        return;
    }

    public static final boolean d(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p4, com.yunke.module_api.bean.PlanCustomerBean p5)
    {
        p4.getClass();
        int v4_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        boolean v0_10 = p5.getUserKey();
        String v1 = "";
        if (!v0_10) {
            v0_10 = "";
        }
        if ((v0_10.length() != 0) && ((v4_2.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_10, v4_2)))) {
            java.util.Iterator v5_1 = p5.getEditorID();
            if (v5_1 != null) {
                v1 = v5_1;
            }
            java.util.Iterator v5_5 = ((Iterable) kotlin.text.StringsKt.S(v1, new String[] {","}), 0, 6));
            if ((!(v5_5 instanceof java.util.Collection)) || (!((java.util.Collection) v5_5).isEmpty())) {
                java.util.Iterator v5_6 = v5_5.iterator();
                while (v5_6.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v5_6.next()), v4_2)) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static final Object e(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p6, String p7, String p8, kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        com.yunke.aioutbound.view.main.customer.create.f v0_1;
        p6.getClass();
        if (!(p9 instanceof com.yunke.aioutbound.view.main.customer.create.f)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.create.f(p6, p9);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.create.f) p9);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.create.f) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.create.f) p9).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.module_api.bean.PlanCustomerBean v6_9;
        String v9_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_1.label;
        com.yunke.module_api.bean.PlanCustomerBean v4 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v9_1);
                if ((p8 != null) && (p8.length() != 0)) {
                    String v2_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.getCompany();
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                    v0_1.L$1 = p8;
                    v0_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v9_1 = qe.a.H(p7, v2_2, v0_1);
                    if (v9_1 != v1_1) {
                        v6_9 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v9_1));
                        if (kotlin.Result.isFailure-impl(v6_9)) {
                            v6_9 = 0;
                        }
                        com.yunke.module_api.bean.PlanCustomerBean v6_10 = ((com.yunke.lib_http.bean.ResultBean) v6_9);
                        if ((v6_10 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v6_10.getCode(), "10000")) || (v6_10.getSuccess()))) {
                            com.yunke.module_api.bean.PlanCustomerBean v6_12 = ((com.yunke.module_api.bean.PlanCustomerBean) v6_10.getData());
                            if ((v6_12 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_12.getId(), p8))) {
                                v4 = v6_12;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p8 = ((String) v0_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        } catch (com.yunke.module_api.bean.PlanCustomerBean v6_7) {
            v6_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_7));
        }
        return v4;
    }

    public static final String f(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p1, String p2)
    {
        p1.getClass();
        java.util.Locale v0 = java.util.Locale.ROOT;
        String v2_3 = uk1.b("key_to_qixin_2017!".concat(p2)).toLowerCase(v0);
        v2_3.getClass();
        String v1_4 = uk1.b(v2_3.concat("key_to_qixin_2017!")).toLowerCase(v0);
        v1_4.getClass();
        return v1_4;
    }

    public static String h(String p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = kotlin.text.StringsKt.trim(p2).toString();
        }
        if (v2_1 == null) {
            v2_1 = "";
        }
        if ((v2_1.length() != 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "null")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "请选择")))) {
            return v2_1;
        } else {
            return 0;
        }
    }

    public static wo0 l(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel p16, String p17, String p18, int p19, int p20, int p21)
    {
        int v0_1;
        if ((p21 & 16) == 0) {
            v0_1 = "客户";
        } else {
            v0_1 = "";
        }
        int v0_3;
        if ((p21 & 32) == 0) {
            v0_3 = 1;
        } else {
            v0_3 = 0;
        }
        return new wo0(0, p17, p19, p17, p18, p20, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 0, v0_3, v0_1, 0, 12801);
    }

    public static boolean n(wo0 p3)
    {
        String v1 = p3.e;
        if ((p3.g != 1) && ((!wo0.r.contains(Integer.valueOf(p3.c))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1, "region")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1, "adPlatform"))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String p(String p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = kotlin.text.StringsKt.trim(p2).toString();
        }
        if (v2_1 == null) {
            v2_1 = "";
        }
        if ((v2_1.length() != 0) && (!kotlin.text.StringsKt.v(v2_1, "null"))) {
            return v2_1;
        } else {
            return 0;
        }
    }

    public static String q(String p2)
    {
        return kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(p2, " ", ""), "+86", "");
    }

    public static void r(java.util.LinkedHashMap p1, String p2, String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            p1.put(p2, p3);
        }
        return;
    }

    public final String A(String p5)
    {
        String v4_6 = ((Iterable) kotlin.collections.CollectionsKt.plus(this.f, this.g));
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        String v4_7 = v4_6.iterator();
        while (v4_7.hasNext()) {
            int v1_2 = v4_7.next();
            String v2_5 = ((wo0) v1_2);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_5.e, p5)) && (v2_5.g != 1)) {
                v0_2.add(v1_2);
            }
        }
        String v4_2 = new java.util.ArrayList;
        v4_2();
        int v5_1 = v0_2.size();
        int v1_1 = 0;
        while (v1_1 < v5_1) {
            String v2_0 = v0_2.get(v1_1);
            v1_1++;
            String v2_3 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(((wo0) v2_0).l);
            if (v2_3 != null) {
                v4_2.add(v2_3);
            }
        }
        return ((String) kotlin.collections.CollectionsKt.lastOrNull(v4_2));
    }

    public final java.util.List B(java.util.List p4)
    {
        if (this.v) {
            java.util.List v3_3 = new java.util.ArrayList;
            v3_3();
            java.util.List v4_3 = ((Iterable) p4).iterator();
            while (v4_3.hasNext()) {
                Object v0_0 = v4_3.next();
                if (((wo0) v0_0).f == 1) {
                    v3_3.add(v0_0);
                }
            }
            p4 = v3_3;
        }
        return kotlin.collections.CollectionsKt.toList(((Iterable) p4));
    }

    public final void g()
    {
        java.util.ArrayList v0 = this.f;
        v0.clear();
        java.util.ArrayList v1 = this.g;
        v1.clear();
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "姓名", "customerName", 0, 1, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "手机号", "cellPhone", 1, 1, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "邮箱", "email", 5, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "QQ", "qq", 1, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "微信", "wechatID", 0, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "职位", "position", 0, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "生日", "birthday", 4, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "性别", "gender", 2, 0, 48));
        v0.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "群组", "groups", 2, 0, 32));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "企业名称", "company", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "注册地址", "comAdress", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "企业性质", "econKind", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "经营范围", "scope", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "注册资本", "registCapi", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "企业法人", "operName", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "成立时间", "createdTime", 4, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "人员规模", "employeesNum", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "企业座机", "telephone", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "企业类型", "comType", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "行业分类", "industry", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "主营产品", "mainProduce", 0, 0, 16));
        v1.add(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.l(this, "公司简介", "comInfo", 0, 0, 16));
        return;
    }

    public final boolean i(String p2)
    {
        if ((!this.k()) || (!this.y.contains(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final wo0 j(String p4)
    {
        java.util.ListIterator v3_2 = kotlin.collections.CollectionsKt.plus(this.f, this.g);
        java.util.ListIterator v3_3 = v3_2.listIterator(v3_2.size());
        while (v3_3.hasPrevious()) {
            wo0 v0_1 = v3_3.previous();
            boolean v1_1 = ((wo0) v0_1);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_1.e, p4)) && (v1_1.g())) {
            }
            return ((wo0) v0_1);
        }
        v0_1 = 0;
        return ((wo0) v0_1);
    }

    public final boolean k()
    {
        String v0_0 = this.p;
        if ((v0_0 == null) || ((v0_0.length() == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.p, this.x)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void loadData(android.content.Context p15)
    {
        int v15_7;
        p15.getClass();
        super.loadData(p15);
        if (!kotlin.text.StringsKt.q(com.yunke.lib_http.account.AccountManage.INSTANCE.getUrl(), "youao")) {
            try {
                String v0_2;
                int v15_4;
                int v15_1 = a75.g(p15);
            } catch (String v0_4) {
                v15_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
                if (kotlin.Result.isFailure-impl(v15_4)) {
                    v15_4 = 0;
                }
                int v15_5 = ((org.json.JSONObject) v15_4);
                if ((v15_5 == 0) || (v15_5.optInt("hasCustomerGroupAuth", -1) == 1)) {
                    v15_7 = 0;
                } else {
                    v15_7 = 1;
                }
            }
            if (!kotlin.text.StringsKt.isBlank(v15_1)) {
                v0_2 = new org.json.JSONObject(v15_1);
            } else {
                v0_2 = 0;
            }
            v15_4 = kotlin.Result.constructor-impl(v0_2);
        }
        this.w = v15_7;
        if (v15_7 == 0) {
            this.o();
        }
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new ep0(2, 0), new bp0(this, 0), new bp0(this, 1), 1, "加载中...", 0, 0, 32, 0);
        return;
    }

    public final void m(com.yunke.module_api.bean.PlanCustomerBean p6)
    {
        java.util.Iterator v0_24;
        this.v("customerName", p6.getCustomerName());
        this.v("email", p6.getEmail());
        this.v("qq", p6.getQq());
        this.v("wechatID", p6.getWechatID());
        this.v("position", p6.getPosition());
        this.v("birthday", p6.getBirthday());
        this.v("gender", p6.getGender());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getGroups(), "1")) {
            v0_24 = p6.getGroups();
        } else {
            v0_24 = "客户";
        }
        this.v("groups", v0_24);
        this.v("company", p6.getCompany());
        this.v("comAdress", p6.getComAdress());
        this.v("econKind", p6.getEconKind());
        this.v("scope", p6.getScope());
        this.v("registCapi", p6.getRegistCapi());
        this.v("operName", p6.getOperName());
        this.v("createdTime", p6.getCreateTimeStr());
        this.v("employeesNum", p6.getEmployeesNum());
        this.v("telephone", p6.getTelephone());
        this.v("comType", p6.getComType());
        this.v("industry", p6.getIndustry());
        this.v("mainProduce", p6.getMainProduce());
        this.v("comInfo", p6.getComInfo());
        this.v("flowUpRecord", p6.getFlowUpRecord());
        java.util.Iterator v0_1 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getGroupId());
        if (v0_1 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "0")) {
                v0_1 = 0;
            }
            if (v0_1 != null) {
                int v2_3 = this.j("groupId");
                if (v2_3 != 0) {
                    boolean v3_2;
                    v2_3.q = v0_1;
                    boolean v3_0 = this.i;
                    if (!v3_0) {
                        v3_2 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getGroupName());
                        if (v3_2) {
                            v0_1 = v3_2;
                        }
                    } else {
                        v3_2 = ((String) v3_0.get(v0_1));
                        if (v3_2) {
                        }
                    }
                    v2_3.l = v0_1;
                    this.o();
                }
            }
        }
        java.util.Iterator v0_3 = p6.getRegion();
        int v2_5 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getRegionName());
        boolean v3_4 = "";
        if (v2_5 != 0) {
            String v4_1 = this.j("region");
            if (v4_1 != null) {
                v4_1.l = v2_5;
                java.util.Iterator v0_4 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v0_3);
                if (v0_4 == null) {
                    v0_4 = "";
                }
                v4_1.q = v0_4;
            }
        }
        java.util.Iterator v0_6 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getAdPlatform());
        if (v0_6 == null) {
            v0_6 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getAdPlatformCode());
            if (v0_6 != null) {
                int v2_7 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getAdAccountId());
                if (v2_7 != 0) {
                    v0_6 = ec4.c(v0_6, "##", v2_7);
                }
            } else {
                v0_6 = 0;
            }
        }
        int v2_9 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(p6.getAdPlatformName());
        if (v2_9 != 0) {
            String v4_4 = this.j("adPlatform");
            if (v4_4 != null) {
                v4_4.l = v2_9;
                java.util.Iterator v0_9 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v0_6);
                if (v0_9 != null) {
                    v3_4 = v0_9;
                }
                v4_4.q = v3_4;
            }
        }
        java.util.Iterator v6_1 = p6.getCustomValues();
        if ((v6_1 != null) && (!kotlin.text.StringsKt.isBlank(v6_1))) {
            java.util.Iterator v6_7;
            java.util.Iterator v6_4;
            java.util.Iterator v6_3 = ((cp0[]) new com.google.gson.Gson().fromJson(v6_1, cp0[]));
            if (v6_3 == null) {
                v6_4 = 0;
            } else {
                v6_4 = kotlin.collections.ArraysKt.toList(v6_3);
            }
            v6_7 = kotlin.Result.constructor-impl(v6_4);
            if (kotlin.Result.isFailure-impl(v6_7)) {
                v6_7 = 0;
            }
            java.util.Iterator v6_8 = ((java.util.List) v6_7);
            if (v6_8 == null) {
                v6_8 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.List v5_2 = kotlin.collections.CollectionsKt.plus(this.f, this.g);
            java.util.Iterator v6_10 = ((Iterable) v6_8).iterator();
            while (v6_10.hasNext()) {
                if (v6_10.next() != null) {
                    wq1.w();
                    break;
                } else {
                    java.util.Iterator v0_20 = ((Iterable) v5_2).iterator();
                    while (v0_20.hasNext()) {
                        if (((wo0) v0_20.next()).a != 0) {
                            throw 0;
                        }
                    }
                }
            }
        }
        return;
    }

    public final void o()
    {
        kotlinx.coroutines.Job v0_0 = this.j;
        if ((v0_0 == null) || (v0_0.isActive() != 1)) {
            if (this.i == null) {
                this.j = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new fp0(this, 0), 2, 0);
                return;
            } else {
                this.x();
                return;
            }
        } else {
            return;
        }
    }

    public final void s(java.util.LinkedHashMap p3, String p4)
    {
        boolean v0_0 = this.A(p4);
        if ((v0_0) && (v0_0.length() != 0)) {
            p3.put(p4, v0_0);
            return;
        } else {
            if ((this.k()) && (this.y.contains(p4))) {
                p3.put(p4, "");
            }
            return;
        }
    }

    public final String t()
    {
        int v0_3 = this.A("cellPhone");
        if (v0_3 == 0) {
            v0_3 = "";
        }
        int v0_4 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.q(v0_3);
        if (v0_4.length() <= 0) {
            int v0_1 = this.p;
            if ((v0_1 != 0) && (v0_1.length() != 0)) {
                String v3_1 = this.A;
                if (v3_1 != null) {
                    return v3_1;
                }
            }
            return "";
        } else {
            return v0_4;
        }
    }

    public final void u(String p9, boolean p10)
    {
        boolean v0_0 = this.k;
        if (v0_0) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        if ((p9.length() >= 5) && (!kotlin.jvm.internal.Intrinsics.areEqual(p9, this.m))) {
            this.k = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new kp0(p10, this, p9, 0), 2, 0);
        }
        return;
    }

    public final void v(String p5, String p6)
    {
        String v6_1;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = kotlin.text.StringsKt.trim(p6).toString();
        }
        if (v6_1 == null) {
            v6_1 = "";
        }
        if ((v6_1.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "null"))) {
            int v4_3 = ((Iterable) kotlin.collections.CollectionsKt.plus(this.f, this.g));
            java.util.ArrayList v0_4 = new java.util.ArrayList();
            int v4_4 = v4_3.iterator();
            while (v4_4.hasNext()) {
                wo0 v1_3 = v4_4.next();
                int v2_1 = ((wo0) v1_3);
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_1.e, p5)) && (v2_1.g != 1)) {
                    v0_4.add(v1_3);
                }
            }
            int v4_5 = v0_4.size();
            int v5_1 = 0;
            while (v5_1 < v4_5) {
                wo0 v1_1 = v0_4.get(v5_1);
                v5_1++;
                wo0 v1_2 = ((wo0) v1_1);
                v1_2.getClass();
                v1_2.l = v6_1;
            }
        }
        return;
    }

    public final void w(String p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        this.v(p4, p5);
        int v0_7 = ((Iterable) kotlin.collections.CollectionsKt.plus(this.f, this.g)).iterator();
        while (v0_7.hasNext()) {
            Integer v1_1 = v0_7.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((wo0) v1_1).e, p4)) {
            }
            Integer v1_2 = ((wo0) v1_1);
            if (v1_2 != null) {
                Boolean v4_1 = v1_2.m;
                if ((v1_2.g == 1) || (wo0.r.contains(Integer.valueOf(v1_2.c)))) {
                    v4_1.clear();
                    if (p5.length() > 0) {
                        v4_1.add(p5);
                    }
                }
            }
            this.b.postValue(Boolean.TRUE);
            return;
        }
        v1_1 = 0;
    }

    public final void x()
    {
        Boolean v0_2 = this.j("groupId");
        if (v0_2 != null) {
            String v1_0 = this.i;
            if (v1_0 != null) {
                String v1_2 = ((String) v1_0.get(v0_2.q));
                if ((v1_2 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2.l, v1_2))) {
                    v0_2.l = v1_2;
                    this.b.postValue(Boolean.TRUE);
                }
            }
        }
        return;
    }

    public final void y(String p7, boolean p8)
    {
        String v0_3 = ((Iterable) kotlin.collections.CollectionsKt.plus(this.f, this.g));
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        String v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            int v2_2 = v0_4.next();
            wo0 v3_8 = ((wo0) v2_2);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_8.e, "cellPhone")) && (v3_8.g != 1)) {
                v1_2.add(v2_2);
            }
        }
        int v2_1 = 0;
        if ((p8) || (((!kotlin.text.StringsKt.Y(p7, "9")) || (p7.length() != 14)) && (!kotlin.text.StringsKt.Y(p7, "tj")))) {
            int v6_1 = v1_2.size();
            while (v2_1 < v6_1) {
                String v4_2;
                wo0 v3_5 = v1_2.get(v2_1);
                v2_1++;
                wo0 v3_6 = ((wo0) v3_5);
                v3_6.f(p7);
                if (p8) {
                    v4_2 = "";
                } else {
                    tm2.B0();
                    if (!tm2.n) {
                    } else {
                        v4_2 = tm2.L(p7);
                    }
                }
                v4_2.getClass();
                v3_6.p = v4_2;
            }
        } else {
            this.A = p7;
            int v6_2 = v1_2.size();
            while (v2_1 < v6_2) {
                wo0 v7_1 = v1_2.get(v2_1);
                v2_1++;
                wo0 v7_2 = ((wo0) v7_1);
                v7_2.getClass();
                v7_2.l = "";
                v7_2.p = "";
            }
        }
        return;
    }

    public final wo0 z(com.yunke.module_api.bean.ShowFieldItem p21, int p22)
    {
        String v1_0 = p21.getShowField();
        if ((v1_0 != null) && ((v1_0.isDelete() != 1) && (v1_0.isShow() != 0))) {
            String v10 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(v1_0.getFieldCode());
            if (((v10 != null) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10, "customerSerial")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10, "userName")) || (!this.u)))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10, "groupId")) || (!this.w))) {
                String v0_13 = kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(v1_0.getSysName()), "联系人所属客户");
                String v3_2 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(v1_0.getShowName());
                if (v3_2 == null) {
                    v3_2 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(v1_0.getSysName());
                    if (v3_2 == null) {
                        v3_2 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(p21.getFn());
                        if (v3_2 == null) {
                            switch (v10.hashCode()) {
                                case -1870959763:
                                    if (v10.equals("registCapi")) {
                                        v3_2 = "注册资本";
                                    } else {
                                        v3_2 = 0;
                                    }
                                    break;
                                case -1727440447:
                                    if (v10.equals("employeesNum")) {
                                        v3_2 = "人员规模";
                                    }
                                    break;
                                case -1249512767:
                                    if (v10.equals("gender")) {
                                        v3_2 = "性别";
                                    }
                                    break;
                                case -1237460524:
                                    if (v10.equals("groups")) {
                                        v3_2 = "群组";
                                    }
                                    break;
                                case -1194513177:
                                    if (v10.equals("mainProduce")) {
                                        v3_2 = "主营产品";
                                    }
                                    break;
                                case -682073407:
                                    if (v10.equals("wechatID")) {
                                        v3_2 = "微信";
                                    }
                                    break;
                                case -501137927:
                                    if (v10.equals("operName")) {
                                        v3_2 = "企业法人";
                                    }
                                    break;
                                case -489909803:
                                    if (v10.equals("createdTime")) {
                                        v3_2 = "成立时间";
                                    }
                                    break;
                                case 3616:
                                    if (v10.equals("qq")) {
                                        v3_2 = "QQ";
                                    }
                                    break;
                                case 96619420:
                                    if (v10.equals("email")) {
                                        v3_2 = "邮箱";
                                    }
                                    break;
                                case 109264468:
                                    if (v10.equals("scope")) {
                                        v3_2 = "经营范围";
                                    }
                                    break;
                                case 127156702:
                                    if (v10.equals("industry")) {
                                        v3_2 = "行业分类";
                                    }
                                    break;
                                case 747804969:
                                    if (v10.equals("position")) {
                                        v3_2 = "职位";
                                    }
                                    break;
                                case 783201284:
                                    if (v10.equals("telephone")) {
                                        v3_2 = "企业座机";
                                    }
                                    break;
                                case 880497713:
                                    if (v10.equals("econKind")) {
                                        v3_2 = "企业性质";
                                    }
                                    break;
                                case 900157321:
                                    if (v10.equals("customerName")) {
                                        v3_2 = "姓名";
                                    }
                                    break;
                                case 949334479:
                                    if (v10.equals("comInfo")) {
                                        v3_2 = "公司简介";
                                    }
                                    break;
                                case 949673051:
                                    if (v10.equals("comType")) {
                                        v3_2 = "企业类型";
                                    }
                                    break;
                                case 950484093:
                                    if (v10.equals("company")) {
                                        v3_2 = "企业名称";
                                    }
                                    break;
                                case 1069376125:
                                    if (v10.equals("birthday")) {
                                        v3_2 = "生日";
                                    }
                                    break;
                                case 1539450711:
                                    if (v10.equals("comAdress")) {
                                        v3_2 = "注册地址";
                                    }
                                    break;
                                case 1616007468:
                                    if (v10.equals("cellPhone")) {
                                        v3_2 = "手机号";
                                    }
                                    break;
                                default:
                            }
                            if (v3_2 == null) {
                                return 0;
                            }
                        }
                    }
                }
                String v7;
                String v9 = v3_2;
                int v6 = p21.getId();
                boolean v2_1 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(p21.getFn());
                if (v2_1) {
                    v7 = v2_1;
                } else {
                    v7 = v9;
                }
                int v13_0;
                int v8 = p21.getFt();
                Iterable v11_0 = v1_0.getRequired();
                String v12_0 = v1_0.isDefine();
                if (v0_13 == null) {
                    v13_0 = v1_0.getEditValue();
                } else {
                    v13_0 = 1;
                }
                boolean v2_3 = p21.getOptions();
                if (!v2_3) {
                    v2_3 = kotlin.collections.CollectionsKt.emptyList();
                }
                boolean v2_4 = ((Iterable) v2_3);
                int v14_1 = new java.util.ArrayList();
                boolean v2_5 = v2_4.iterator();
                while (v2_5.hasNext()) {
                    String v3_44 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(((com.yunke.module_api.bean.ShowFieldOption) v2_5.next()).getN());
                    if (v3_44 != null) {
                        v14_1.add(v3_44);
                    }
                }
                boolean v2_6 = p21.getOptions();
                if (!v2_6) {
                    v2_6 = kotlin.collections.CollectionsKt.emptyList();
                }
                String v0_2;
                String v17;
                int v15_0 = v2_6;
                if (v0_13 == null) {
                    v0_2 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(v1_0.getItemValue());
                    if (v0_2 != null) {
                        v17 = v0_2;
                    } else {
                        v17 = "";
                    }
                } else {
                    v0_2 = "无";
                }
                String v18;
                String v0_4 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.p(p21.getT());
                if (v0_4 != null) {
                    v18 = v0_4;
                } else {
                    v18 = "";
                }
                wo0 v5_1 = new wo0(v6, v7, v8, v9, v10, v11_0, v12_0, v13_0, v14_1, v15_0, p22, v17, v18, 4096);
                String v1_1 = p21.getV();
                if (v1_1 == null) {
                    v1_1 = kotlin.collections.CollectionsKt.emptyList();
                }
                String v1_2 = ((Iterable) v1_1);
                boolean v2_9 = new java.util.ArrayList();
                String v1_3 = v1_2.iterator();
                while (v1_3.hasNext()) {
                    String v3_39 = com.yunke.aioutbound.view.main.customer.create.CreateCustomerViewModel.h(((String) v1_3.next()));
                    if (v3_39 != null) {
                        v2_9.add(v3_39);
                    }
                }
                String v1_4 = v5_1.m;
                v1_4.addAll(v2_9);
                if ((v5_1.g == 1) && ((v5_1.l.length() == 0) && (!((java.util.Collection) v1_4).isEmpty()))) {
                    v5_1.f(kotlin.collections.CollectionsKt.o(((Iterable) v1_4), ",", 0, 0, 0, 62));
                }
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v10, "groups")) && (v5_1.l.length() == 0)) {
                    v5_1.l = "客户";
                }
                return v5_1;
            }
        }
        return 0;
    }
}
