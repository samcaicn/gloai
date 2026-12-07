package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$Companion G = None;
    public static final int H = 0;
    public static final String I = "d3e5d685-59f0-496b-b474-00c98d5a8218";
    private final androidx.lifecycle.MutableLiveData A;
    private final androidx.lifecycle.MutableLiveData B;
    private final androidx.lifecycle.MutableLiveData C;
    private final androidx.lifecycle.MutableLiveData D;
    private final androidx.lifecycle.MutableLiveData E;
    private final androidx.lifecycle.MutableLiveData F;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final kotlin.Lazy d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final com.yunke.helper.utils.MutableLiveDataStatus g;
    private final com.yunke.helper.utils.MutableLiveDataStatus h;
    private final com.yunke.helper.utils.MutableLiveDataStatus i;
    private final com.yunke.helper.utils.MutableLiveDataStatus j;
    private final com.yunke.helper.utils.MutableLiveDataStatus k;
    private final com.yunke.helper.utils.MutableLiveDataStatus l;
    private final androidx.lifecycle.MutableLiveData m;
    private final androidx.lifecycle.MutableLiveData n;
    private final androidx.lifecycle.MutableLiveData o;
    private final androidx.lifecycle.MutableLiveData p;
    private final androidx.lifecycle.MediatorLiveData q;
    private final androidx.lifecycle.MutableLiveData r;
    private final androidx.lifecycle.MutableLiveData s;
    private final androidx.lifecycle.MutableLiveData t;
    private final java.util.List u;
    private final androidx.lifecycle.MutableLiveData v;
    private final androidx.lifecycle.MutableLiveData w;
    private final androidx.lifecycle.MutableLiveData x;
    private final androidx.lifecycle.MutableLiveData y;
    private final androidx.lifecycle.MutableLiveData z;

    static AiNetModel()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$Companion(0);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.H = 8;
        return;
    }

    public AiNetModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$enterpriseSettingType$2.a);
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.h = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.i = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.j = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.k = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.l = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.m = new androidx.lifecycle.MutableLiveData();
        this.n = new androidx.lifecycle.MutableLiveData();
        this.o = new androidx.lifecycle.MutableLiveData();
        this.p = new androidx.lifecycle.MutableLiveData();
        this.q = new androidx.lifecycle.MediatorLiveData();
        this.r = new androidx.lifecycle.MutableLiveData();
        this.s = new androidx.lifecycle.MutableLiveData();
        this.t = new androidx.lifecycle.MutableLiveData();
        String v3 = "434q64";
        String v5 = "act7fa";
        this.u = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"z769u2", "kdgb4d"}));
        this.v = new androidx.lifecycle.MutableLiveData();
        this.w = new androidx.lifecycle.MutableLiveData();
        this.x = new androidx.lifecycle.MutableLiveData();
        this.y = new androidx.lifecycle.MutableLiveData();
        this.z = new androidx.lifecycle.MutableLiveData();
        this.A = new androidx.lifecycle.MutableLiveData();
        this.B = new androidx.lifecycle.MutableLiveData();
        this.C = new androidx.lifecycle.MutableLiveData();
        this.D = new androidx.lifecycle.MutableLiveData();
        this.E = new androidx.lifecycle.MutableLiveData();
        this.F = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void D(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p0, String p1, Integer p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = Integer.valueOf(1);
        }
        if ((p4 & 4) != 0) {
            p3 = Integer.valueOf(100);
        }
        p0.C(p1, p2, p3);
        return;
    }

    private final varargs java.util.List b(String[] p12)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1 = p12.length;
        int v3 = 0;
        while (v3 < v1) {
            java.util.List v4_1 = p12[v3];
            int v6_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "mContext");
            java.util.List v4_0 = com.yunke.repository.db.AppDB.Companion.get(v6_1).getAppInstanceDao().getAccountsByCategory(v4_1);
            if (v4_0 != null) {
                int v5_2 = v4_0.size();
                int v6_0 = 0;
                while (v6_0 < v5_2) {
                    if (((com.yunke.repository.db.table.AppInstanceModel) v4_0.get(v6_0)).getErrorType() <= 0) {
                        int v9_0 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "mContext");
                        com.yunke.repository.db.AppDB.Companion.get(v9_0).getAppInstanceDao().updateSelectById(((com.yunke.repository.db.table.AppInstanceModel) v4_0.get(v6_0)).getId(), 1);
                    }
                    v6_0++;
                }
            }
            v3++;
        }
        return v0_1;
    }

    private final java.util.List d0(String p24)
    {
        boolean v4_11;
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        String v3_4 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v3_4.setName("微信");
        v3_4.setLogo(2131231993);
        v3_4.setType("wechat");
        int v6_0 = 1;
        if ((android.text.TextUtils.isEmpty(p24)) || (!this.n0(p24, "wechat"))) {
            v4_11 = 0;
        } else {
            v4_11 = 1;
        }
        String v3_33;
        v3_4.setChoose(v4_11);
        v2_1.add(v3_4);
        com.yunke.repository.model.GetNumberChooseReplyModel v8_4 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v8_4.setName("抖音");
        v8_4.setLogo(2131231418);
        v8_4.setType("tiktok");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "tiktok", 0, 2, 0))) {
            v3_33 = 0;
        } else {
            v3_33 = 1;
        }
        String v3_38;
        v8_4.setChoose(v3_33);
        v2_1.add(v8_4);
        int v10_4 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v10_4.setName("小红书");
        v10_4.setLogo(2131231997);
        v10_4.setType("xhs");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "xhs", 0, 2, 0))) {
            v3_38 = 0;
        } else {
            v3_38 = 1;
        }
        String v3_1;
        v10_4.setChoose(v3_38);
        v2_1.add(v10_4);
        int v11_4 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v11_4.setName("TikTok");
        v11_4.setLogo(2131231446);
        v11_4.setType("tki");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "tki", 0, 2, 0))) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        String v3_7;
        v11_4.setChoose(v3_1);
        v2_1.add(v11_4);
        int v12_1 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v12_1.setName("快手");
        v12_1.setLogo(2131231569);
        v12_1.setType("ks");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "ks", 0, 2, 0))) {
            v3_7 = 0;
        } else {
            v3_7 = 1;
        }
        String v3_12;
        v12_1.setChoose(v3_7);
        v2_1.add(v12_1);
        int v13_2 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v13_2.setName("企业微信");
        v13_2.setLogo(2131232175);
        v13_2.setType("qw");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "qw", 0, 2, 0))) {
            v3_12 = 0;
        } else {
            v3_12 = 1;
        }
        String v3_17;
        v13_2.setChoose(v3_12);
        v2_1.add(v13_2);
        int v14_3 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v14_3.setName("WhatsApp");
        v14_3.setLogo(2131232179);
        v14_3.setType("whatsapp");
        if ((android.text.TextUtils.isEmpty(p24)) || (!kotlin.text.StringsKt.contains$default(p24, "whatsapp", 0, 2, 0))) {
            v3_17 = 0;
        } else {
            v3_17 = 1;
        }
        String v3_22;
        v14_3.setChoose(v3_17);
        v2_1.add(v14_3);
        int v15_4 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
        v15_4.setName("微信视频号");
        v15_4.setLogo(2131232178);
        v15_4.setType("wechatv");
        if ((android.text.TextUtils.isEmpty(p24)) || (!this.n0(p24, "wechatv"))) {
            v3_22 = 0;
        } else {
            v3_22 = 1;
        }
        v15_4.setChoose(v3_22);
        v2_1.add(v15_4);
        if (this.u.contains(com.yunke.login.l0.C().companyCode)) {
            com.yunke.repository.model.GetNumberChooseReplyModel v8_2 = new com.yunke.repository.model.GetNumberChooseReplyModel(0, 0, 0, 0, 0, 31, 0);
            v8_2.setName("安居客");
            v8_2.setLogo(2131232184);
            v8_2.setType("ajk");
            if ((android.text.TextUtils.isEmpty(p24)) || (!this.n0(p24, "ajk"))) {
                v6_0 = 0;
            }
            v8_2.setChoose(v6_0);
            v2_1.add(v8_2);
        }
        return v2_1;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.d(p2, p3, p4, p5);
        return;
    }

    public static synthetic void i0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.h0(p1, p2);
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p0, String p1, Integer p2, String p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = Integer.valueOf(1);
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.j(p1, p2, p3);
        return;
    }

    private final boolean n0(String p8, String p9)
    {
        boolean v8_5 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
        java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_5, 10));
        boolean v8_1 = v8_5.iterator();
        while (v8_1.hasNext()) {
            v0_2.add(kotlin.text.StringsKt.trim(((String) v8_1.next())).toString());
        }
        boolean v8_3 = new java.util.ArrayList();
        java.util.Iterator v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            Object v1_4 = v0_3.next();
            if (((String) v1_4).length() > 0) {
                v8_3.add(v1_4);
            }
        }
        return v8_3.contains(p9);
    }

    private final java.util.List o0(java.util.List p4, java.util.List p5)
    {
        try {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$compareBy$1 v5_1 = kotlin.collections.CollectionsKt.withIndex(p5);
            java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_1, 10)), 16));
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$compareBy$1 v5_2 = v5_1.iterator();
        } catch (Exception) {
            return p4;
        }
        while (v5_2.hasNext()) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$thenBy$1 v0_5 = ((kotlin.collections.IndexedValue) v5_2.next());
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$thenBy$1 v0_8 = kotlin.TuplesKt.to(((String) v0_5.component2()), Integer.valueOf(v0_5.component1()));
            v1_1.put(v0_8.getFirst(), v0_8.getSecond());
        }
        p4 = kotlin.collections.CollectionsKt.sortedWith(p4, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$thenBy$1(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$orderReplyList$$inlined$compareBy$1(v1_1), p4));
        return p4;
    }

    public static synthetic void r0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p0, String p1, com.yunke.repository.model.UpdateAgentBodyModel p2, Integer p3, String p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = Integer.valueOf(1);
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.q0(p1, p2, p3, p4);
        return;
    }

    public static synthetic void t(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p1, String p2, String p3, Integer p4, Integer p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = Integer.valueOf(0);
        }
        if ((p6 & 8) != 0) {
            p5 = Integer.valueOf(500);
        }
        p1.s(p2, p3, p4, p5);
        return;
    }

    private final void u0(com.yunke.common.net.entity.MaterialMsgsEntity p9)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$uploadFileForOtherTypes$1 v1_0;
        retrofit2.Call v0_1 = new java.util.LinkedHashMap();
        if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
            v1_0 = "2";
        } else {
            v1_0 = "3";
        }
        okhttp3.MultipartBody$Part v2_0 = okhttp3.RequestBody.Companion;
        String v3_0 = okhttp3.MediaType.Companion;
        v0_1.put("type", v2_0.create("1", v3_0.parse("multipart/form-data")));
        v0_1.put("source", v2_0.create(v1_0, v3_0.parse("multipart/form-data")));
        com.yunke.common.net.d.witchNewWxz().u1(v0_1, okhttp3.MultipartBody$Part.Companion.createFormData("file", p9.getFileName(), v2_0.create(new java.io.File(p9.getContent()), v3_0.parse("*/*")))).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$uploadFileForOtherTypes$1(this, p9));
        return;
    }

    private final void v0(com.yunke.common.net.entity.MaterialMsgsEntity p8)
    {
        com.yunke.common.net.d.E().r(okhttp3.MultipartBody$Part.Companion.createFormData("file", p8.getFileName(), okhttp3.RequestBody.Companion.create(new java.io.File(p8.getContent()), okhttp3.MediaType.Companion.parse("*/*")))).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$uploadFileForType5$1(this, p8));
        return;
    }

    public static synthetic void w(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel p0, Integer p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = Integer.valueOf(1);
        }
        if ((p3 & 2) != 0) {
            p2 = Integer.valueOf(100);
        }
        p0.v(p1, p2);
        return;
    }

    public final void A(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "documentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "datasetId");
        String v0_3 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            if (!android.text.TextUtils.isEmpty(p10)) {
                if (!android.text.TextUtils.isEmpty(p11)) {
                    String v1_6;
                    if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                        v1_6 = com.yunke.common.i.d().getUserCompanyId();
                    } else {
                        v1_6 = "";
                    }
                    com.yunke.repository.model.GetDocumentBodyModel v2_1 = new com.yunke.repository.model.GetDocumentBodyModel(0, 0, 0, 0, 15, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "companyCode");
                    v2_1.setCompany_code(v1_6);
                    v2_1.setDataset_id(p11);
                    v2_1.setId(p10);
                    com.yunke.common.net.d.z().e(String.valueOf(v0_3), v2_1).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getDocumentDetail$1(this));
                    return;
                } else {
                    com.yunke.util.j.a("LogInterceptor===", "getDocumentDetail--datasetId为空");
                    return;
                }
            } else {
                com.yunke.util.j.a("LogInterceptor===", "getDocumentDetail--documentId为空");
                return;
            }
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getDocumentDetail--key为空");
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData B()
    {
        return this.C;
    }

    public final void C(String p11, Integer p12, Integer p13)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getDocumentsList$1 v12_1 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v12_1)) {
            String v13_4;
            com.yunke.repository.model.ListDocumentsBodyModel v0_0 = new com.yunke.repository.model.ListDocumentsBodyModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                v13_4 = com.yunke.common.i.d().getUserCompanyId();
            } else {
                v13_4 = "";
            }
            v0_0.setCompany_code(v13_4);
            v0_0.setDataset_id(p11);
            v0_0.setLimit(Integer.valueOf(100));
            v0_0.setOffset(Integer.valueOf(0));
            com.yunke.common.net.d.z().f(String.valueOf(v12_1), v0_0).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getDocumentsList$1(this));
            return;
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getDocumentsList--key为空");
            return;
        }
    }

    public final void E()
    {
        com.yunke.common.net.d.H().h().enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEmployeesAiList$1(this));
        return;
    }

    public final void F()
    {
        retrofit2.Call v0_2 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            com.yunke.common.net.d.z().l(String.valueOf(v0_2)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEmployeesAiTwoList$1(this));
            return;
        } else {
            return;
        }
    }

    public final void G(String p5)
    {
        retrofit2.Call v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "1")) {
            v0_1 = "";
        } else {
            v0_1 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getUser().userId");
        }
        com.yunke.common.net.d.H().c(new com.yunke.common.net.request.GetEnterpriseListBody().getCode(com.yunke.common.i.d().getUserCompanyId()).getUid(v0_1)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterprise$1(p5, this));
        return;
    }

    public final void H()
    {
        com.yunke.common.net.d.A().c("WXZ", new com.yunke.repository.model.PostALRoodModel(0, 1, 0, 0, 13, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseAL$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus I()
    {
        return this.k;
    }

    public final androidx.lifecycle.MutableLiveData J()
    {
        return this.n;
    }

    public final androidx.lifecycle.MutableLiveData K()
    {
        return this.o;
    }

    public final androidx.lifecycle.MutableLiveData L()
    {
        return this.f;
    }

    public final void M(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotId");
        com.yunke.common.net.d.witchNewWxz().F0(new com.yunke.repository.model.ChooseEnterpriseBodyNewModel(p3, p4)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseDetailsSetting$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData N()
    {
        return this.m;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus O()
    {
        return this.g;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus P()
    {
        return this.h;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus Q()
    {
        return this.j;
    }

    public final void R()
    {
        com.yunke.common.net.d.A().d(new com.yunke.repository.model.PostALRoodModel(0, 1, 0, 0, 13, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseOtherMy$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus S()
    {
        return this.l;
    }

    public final androidx.lifecycle.MutableLiveData T()
    {
        return ((androidx.lifecycle.MutableLiveData) this.d.getValue());
    }

    public final void U(String p10)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseTwo$1 v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "1")) {
            v1_0 = "";
        } else {
            v1_0 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getUser().userId");
        }
        String v7 = v1_0;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseTwo$1 v1_2 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v1_2)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "1")) {
                com.yunke.common.net.d.z().n(String.valueOf(v1_2), 100, 0, 1, v7, 1).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseTwo$2(this));
                return;
            } else {
                com.yunke.common.net.d.z().n(String.valueOf(v1_2), 100, 0, 2, v7, 1).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getEnterpriseTwo$1(this, p10));
                return;
            }
        } else {
            return;
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus V()
    {
        return this.i;
    }

    public final androidx.lifecycle.MutableLiveData W()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData X()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData Y()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData Z()
    {
        return this.t;
    }

    public final void a(com.yunke.repository.model.AddEnterpriseBodyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "addBean");
        com.yunke.common.net.d.H().d(p2).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$addEnterpriseDetailsOne$1());
        return;
    }

    public final void a0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.witchNewWxz().g(new com.yunke.repository.model.ChooseEnterpriseBodyModel(p3)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getIntentLiveData$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b0()
    {
        return this.s;
    }

    public final void c(String p4, int p5, String p6)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robtTypeStr");
        int v0_10 = p6.hashCode();
        if (v0_10 == 49) {
            if (p6.equals("1")) {
                v0_2 = 1;
            } else {
                v0_2 = 2;
            }
        } else {
            if (v0_10 == 51) {
                if (p6.equals("3")) {
                    v0_2 = 3;
                }
            } else {
                if ((v0_10 == 53) && (p6.equals("5"))) {
                    v0_2 = 5;
                }
            }
        }
        com.yunke.common.net.d.witchNewWxz().d0(new com.yunke.repository.model.ChooseEnterpriseBodyModelType(p4, p5, v0_2)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$chooseEnterprise$1(this, p4, p6));
        return;
    }

    public final void c0()
    {
        com.yunke.common.net.d.witchNewWxz().Y().enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getPhotoList$1(this));
        return;
    }

    public final void d(String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "url");
        String v0_2 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            if (!android.text.TextUtils.isEmpty(p13)) {
                retrofit2.Call v13_5;
                com.yunke.repository.model.CreateDocumentByUrlBodyModel v3_1 = new com.yunke.repository.model.CreateDocumentByUrlBodyModel(0, 0, 0, 0, 0, 0, 63, 0);
                v3_1.setUrl(p13);
                if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                    v13_5 = com.yunke.common.i.d().getUserCompanyId();
                } else {
                    v13_5 = "";
                }
                v3_1.setCompany_code(v13_5);
                v3_1.setDataset_id(p14);
                v3_1.setName(p15);
                v3_1.setDescription(p16);
                retrofit2.Call v13_7 = com.yunke.common.net.d.z();
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$createDocumentByUrl$1 v14_2 = new StringBuilder();
                v14_2.append(v0_2);
                v13_7.d(v14_2.toString(), v3_1).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$createDocumentByUrl$1(this));
                return;
            } else {
                com.yunke.util.j.a("LogInterceptor===", "createDocumentByUrl--url为空");
                return;
            }
        } else {
            com.yunke.util.j.a("LogInterceptor===", "createDocumentByUrl--key为空");
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData e0()
    {
        return this.v;
    }

    public final void f(com.yunke.repository.model.CreateAgentBodyModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bodyModel");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$createNewModel$1 v0_7 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            p3.setBusiness_id(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G.a());
            com.yunke.common.net.d.z().c(String.valueOf(v0_7), p3).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$createNewModel$1(this));
            return;
        } else {
            com.yunke.util.j.a("LogInterceptor===", "createNewModel--key为空");
            this.y.setValue("");
            return;
        }
    }

    public final void f0(String p9)
    {
        boolean v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (android.text.TextUtils.isEmpty(p9)) {
            v2_0 = p9;
        } else {
            v2_0 = p9;
            java.util.List v9_1 = kotlin.text.StringsKt.split$default(p9, new String[] {","}), 0, 0, 6, 0);
            java.util.Iterator v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_1, 10));
            java.util.List v9_2 = v9_1.iterator();
            while (v9_2.hasNext()) {
                v1_1.add(kotlin.text.StringsKt.trim(((String) v9_2.next())).toString());
            }
            java.util.List v9_4 = new java.util.ArrayList();
            java.util.Iterator v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                Object v3_5 = v1_2.next();
                if (((String) v3_5).length() > 0) {
                    v9_4.add(v3_5);
                }
            }
            v0_2.addAll(v9_4);
        }
        java.util.List v9_5 = this.d0(v2_0);
        java.util.Iterator v1_3 = this.v;
        if (!v0_2.isEmpty()) {
            v9_5 = this.o0(v9_5, v0_2);
        }
        v1_3.setValue(v9_5);
        return;
    }

    public final void g()
    {
        retrofit2.Call v0_4 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            com.yunke.common.net.d.z().h(String.valueOf(v0_4)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$fetchBusinessId$1(this));
            return;
        } else {
            com.yunke.util.j.a("LogInterceptor===", "fetchBusinessId--key为空");
            this.F.setValue(Boolean.FALSE);
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData g0()
    {
        return this.x;
    }

    public final void h(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robotId");
        com.yunke.common.net.d.H().g(new com.yunke.repository.model.FindEnterpriseBodyModel(p6, 0, 2, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$findEnterpriseDetail$1(this));
        return;
    }

    public final void h0(java.util.List p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.common.net.entity.MaterialMsgsEntity v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) p2.get(0));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "5")) {
            this.u0(v2_2);
            return;
        } else {
            this.v0(v2_2);
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.w;
    }

    public final void j(String p4, Integer p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "agentId");
        String v0_3 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            if (!android.text.TextUtils.isEmpty(p4)) {
                com.yunke.common.net.d.z().i(String.valueOf(v0_3), p4, p5, p6).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getAgentDetail$1(this));
                return;
            } else {
                com.yunke.util.j.a("LogInterceptor===", "getAgentDetail--agentId为空");
                return;
            }
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getAgentDetail--key为空");
            return;
        }
    }

    public final androidx.lifecycle.MediatorLiveData j0()
    {
        return this.q;
    }

    public final androidx.lifecycle.MutableLiveData k0()
    {
        return this.p;
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.r;
    }

    public final void l0()
    {
        com.yunke.common.net.d.F().l("WXZ", new com.yunke.repository.model.GetWorksModel(0, 0, 3, 0)).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getWorksList$1(this));
        return;
    }

    public final java.util.List m()
    {
        return this.u;
    }

    public final androidx.lifecycle.MutableLiveData m0()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData n()
    {
        return this.F;
    }

    public final void o()
    {
        com.yunke.common.net.d.witchNewWxz().q2().enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getChooseRobot$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData p()
    {
        return this.B;
    }

    public final void p0(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "fileId");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$postFile$2 v0_1 = com.yunke.common.i.d().getUserCompanyId();
        com.yunke.common.net.q v1 = com.yunke.common.net.d.H();
        com.yunke.repository.model.PostAiFileDetails v2_0 = new com.yunke.repository.model.PostAiFileDetails(0, 0, 3, 0);
        v2_0.setFile_id(p6);
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "code");
        } else {
            v0_1 = "personal";
        }
        v2_0.setCompany_code(v0_1);
        v1.b(v2_0).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$postFile$2(this));
        return;
    }

    public final void q(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "chunkId");
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getChunkDetail$1 v0_5 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            if (!android.text.TextUtils.isEmpty(p5)) {
                com.yunke.repository.model.GetChunkBodyModel v1_2 = new com.yunke.repository.model.GetChunkBodyModel(0, 0, 3, 0);
                v1_2.setBusiness_id(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G.a());
                v1_2.setChunk_id(p5);
                com.yunke.common.net.d.z().b(String.valueOf(v0_5), v1_2).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getChunkDetail$1(this));
                return;
            } else {
                com.yunke.util.j.a("LogInterceptor===", "getChunkDetail--chunkId为空");
                return;
            }
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getChunkDetail--key为空");
            return;
        }
    }

    public final void q0(String p9, com.yunke.repository.model.UpdateAgentBodyModel p10, Integer p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "updateModel");
        String v0_3 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            if (!android.text.TextUtils.isEmpty(p9)) {
                p10.setBusiness_id(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel.G.a());
                com.yunke.common.net.d.z().o(String.valueOf(v0_3), p9, p11, p12, p10).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$updateAgent$1(this));
                return;
            } else {
                com.yunke.util.j.a("LogInterceptor===", "updateAgent--agentId为空");
                return;
            }
        } else {
            com.yunke.util.j.a("LogInterceptor===", "updateAgent--key为空");
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData r()
    {
        return this.A;
    }

    public final void s(String p13, String p14, Integer p15, Integer p16)
    {
        String v0_1 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            String v2_4;
            com.yunke.repository.model.ListChunksBodyModel v1_0 = new com.yunke.repository.model.ListChunksBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                v2_4 = com.yunke.common.i.d().getUserCompanyId();
            } else {
                v2_4 = "";
            }
            v1_0.setCompany_code(v2_4);
            v1_0.setDocument_id(p13);
            v1_0.setDataset_id(p14);
            v1_0.setLimit(p16);
            v1_0.setOffset(p15);
            com.yunke.common.net.d.z().a(String.valueOf(v0_1), v1_0).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getChunksList$1(this));
            return;
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getChunksList--key为空");
            return;
        }
    }

    public final void s0()
    {
        String v2 = "小红书";
        this.b(new String[] {"微信", "企业微信"}));
        return;
    }

    public final void t0(com.yunke.repository.model.UpdateEnterpriseSettingBodyModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.common.net.d.witchNewWxz().G2(p2).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$updateEnterpriseDetailsSetting$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData u()
    {
        return this.E;
    }

    public final void v(Integer p10, Integer p11)
    {
        retrofit2.Call v10_1 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v10_1)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getCompanyDatasetsList$1 v11_4;
            com.yunke.repository.model.ListCompanyDatasetsBodyModel v0_0 = new com.yunke.repository.model.ListCompanyDatasetsBodyModel(0, 0, 0, 0, 0, 0, 63, 0);
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                v11_4 = com.yunke.common.i.d().getUserCompanyId();
            } else {
                v11_4 = "";
            }
            v0_0.setCompany_code(v11_4);
            v0_0.setLimit(Integer.valueOf(100));
            v0_0.setOffset(Integer.valueOf(0));
            com.yunke.common.net.d.z().j(String.valueOf(v10_1), v0_0).enqueue(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel$getCompanyDatasetsList$1(this));
            return;
        } else {
            com.yunke.util.j.a("LogInterceptor===", "getCompanyDatasetsList--key为空");
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData x()
    {
        return this.y;
    }

    public final androidx.lifecycle.MutableLiveData y()
    {
        return this.z;
    }

    public final androidx.lifecycle.MutableLiveData z()
    {
        return this.D;
    }
}
