package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoReplyViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int h = 8;
    private final String b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;

    static AutoReplyViewModel()
    {
        return;
    }

    public AutoReplyViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        androidx.lifecycle.MutableLiveData v2_11 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "getNotNullAPPUser().userId");
        super.b = v2_11;
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        super.e = new androidx.lifecycle.MutableLiveData();
        super.f = new androidx.lifecycle.MutableLiveData();
        super.g = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.l(p1);
        return;
    }

    public static synthetic void s(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.r(p1);
        return;
    }

    public final void A(int p18, String p19, long p20, long p22, String p24, String p25, boolean p26, java.util.List p27, java.util.List p28, java.util.ArrayList p29, int p30, int p31, int p32, String p33)
    {
        String v9_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "wechatLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "accurateWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "fuzzyWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "messageList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "chooseTypeId");
        String v5_6 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_5 = v5_6;
        v5_6.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupUpdate(p19, p20, p22, p24, p25, p26, new java.util.Date(), p18, this.b, p30, p31, p32, p33);
        v0_5.get(this.getApplication()).getAutoReplyKeysDao().autoReplyKeysDelete(p18, this.b);
        this.a(p18, p27);
        this.b(p18, p28);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p19, "默认应答")) {
            String v9_9 = v0_5.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryGroupName(p19, this.b);
            if (v9_9 != null) {
                v9_10 = v9_9.getPid();
                if (v9_10 != null) {
                    com.yunke.repository.db.table.AutoReplyGroupModel v13_1 = v9_10;
                    java.util.ArrayList v10_10 = new StringBuilder();
                    v10_10.append("pid:");
                    v10_10.append(v13_1);
                    com.yunke.util.LogUtils.a.c(v10_10.toString());
                    v0_5.get(this.getApplication()).getAutoReplyMessageDao().autoReplyMessageDelete(p18, this.b);
                    String v9_1 = 1;
                    this.d(p18, p29, new java.util.Date(), 1);
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_3 = this.p(p29);
                    if (!android.text.TextUtils.isEmpty(p24)) {
                        v9_1 = 2;
                    }
                    String v1_2;
                    java.util.ArrayList v10_3 = new java.util.ArrayList();
                    v10_3.addAll(this.o(p28));
                    v10_3.addAll(this.n(p27));
                    boolean v12_0 = "00:00:00";
                    if (p20 != 0) {
                        v1_2 = com.yunke.common.utils.e.N(p20, "HH:mm:ss");
                    } else {
                        v1_2 = "00:00:00";
                    }
                    if (p22 != 0) {
                        v12_0 = com.yunke.common.utils.e.N(p22, "HH:mm:ss");
                    }
                    String v3_1 = String.valueOf(p18);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "start");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "end");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "pid");
                    this.u(v3_1, p19, p25, v9_1, p24, 0, 0, v1_2, v12_0, v10_3, v0_3, p26, v13_1, p30, p33);
                    return;
                }
            }
            v9_10 = "";
        } else {
            String v9_11 = this.b;
            java.util.ArrayList v10_8 = new StringBuilder();
            v10_8.append(v9_11);
            v10_8.append("default");
            v9_10 = com.yunke.common.utils.r.a(v10_8.toString());
        }
    }

    public final void a(int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        if (!p5.isEmpty()) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                com.yunke.repository.db.dao.AutoReplyKeysDao v0_2 = ((String) v5_1.next());
                com.yunke.repository.db.table.AutoReplyKeysModel v1_1 = new com.yunke.repository.db.table.AutoReplyKeysModel();
                v1_1.setUserId(this.b);
                v1_1.setGroupId(p4);
                v1_1.setMatchModel(2);
                v1_1.setKey(v0_2);
                v1_1.setCreateTime(new java.util.Date());
                com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyKeysDao().autoReplyKeysInsert(v1_1);
            }
        }
        return;
    }

    public final void b(int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        if (!p5.isEmpty()) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                com.yunke.repository.db.dao.AutoReplyKeysDao v0_2 = ((String) v5_1.next());
                com.yunke.repository.db.table.AutoReplyKeysModel v1_1 = new com.yunke.repository.db.table.AutoReplyKeysModel();
                v1_1.setUserId(this.b);
                v1_1.setGroupId(p4);
                v1_1.setMatchModel(1);
                v1_1.setKey(v0_2);
                v1_1.setCreateTime(new java.util.Date());
                com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyKeysDao().autoReplyKeysInsert(v1_1);
            }
        }
        return;
    }

    public final void c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        java.util.List v0_3 = ((java.util.List) this.e.getValue());
        if (v0_3 != null) {
            v0_3.add(p2);
        }
        androidx.lifecycle.MutableLiveData v2_1 = this.e;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        v2_1.postValue(v0_3);
        return;
    }

    public final void d(int p4, java.util.ArrayList p5, java.util.Date p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messageList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "createTime");
        if (!p5.isEmpty()) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                com.yunke.repository.db.dao.AutoReplyMessageDao v0_3 = ((String) v5_1.next());
                com.yunke.repository.db.table.AutoReplyMessageModel v1_1 = new com.yunke.repository.db.table.AutoReplyMessageModel();
                v1_1.setGroupId(p4);
                v1_1.setUserId(this.b);
                v1_1.setCreateTime(p6);
                if (p7) {
                    v1_1.setUpdateTime(p6);
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "s");
                v1_1.setMessage(v0_3);
                com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyMessageDao().autoReplyGroupInsert(v1_1);
            }
        }
        return;
    }

    public final void e(String p18, long p19, long p21, String p23, String p24, boolean p25, java.util.List p26, java.util.List p27, java.util.ArrayList p28, int p29, int p30, int p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "wechatLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "accurateWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "fuzzyWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "messageList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "chooseTypeId");
        String v1_9 = com.yunke.repository.db.AppDB.Companion;
        int v4_3 = v1_9.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryGroupName(p18, this.b);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p18, "默认应答")) || (v4_3 == 0)) {
            if (v4_3 == 0) {
                int v4_6;
                int v4_5 = new java.util.Date();
                int v14_4 = new com.yunke.repository.db.table.AutoReplyGroupModel();
                v14_4.setCreateTime(v4_5);
                v14_4.setUpdateTime(v4_5);
                v14_4.setGroupName(p18);
                v14_4.setStartTime(p19);
                v14_4.setEndTime(p21);
                v14_4.setWechatLabel(p23);
                v14_4.setSuffix(p24);
                v14_4.setMessageSwitch(Boolean.valueOf(p25));
                v14_4.setUserId(this.b);
                v14_4.setSendTime(Integer.valueOf(p29));
                v14_4.setLibrary(Integer.valueOf(p30));
                v14_4.setSource(p32);
                v14_4.setLargeLanguageModel(Integer.valueOf(p31));
                int v14_5 = v1_9.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupInsert(v14_4);
                String v3_21 = new StringBuilder();
                v3_21.append("autoReplyGroupInsert:");
                v3_21.append(v14_5);
                com.yunke.util.LogUtils.a.c(v3_21.toString());
                String v1_14 = ((int) v14_5);
                this.a(v1_14, p26);
                this.b(v1_14, p27);
                this.d(v1_14, p28, v4_5, 0);
                if (!android.text.TextUtils.isEmpty(p23)) {
                    v4_6 = 2;
                } else {
                    v4_6 = 1;
                }
                String v8_0;
                String v1_18 = new java.util.ArrayList();
                v1_18.addAll(this.n(p26));
                v1_18.addAll(this.o(p27));
                java.util.ArrayList v11_0 = this.p(p28);
                String v16_0 = "00:00:00";
                if (p19 != 0) {
                    v8_0 = com.yunke.common.utils.e.N(p19, "HH:mm:ss");
                } else {
                    v8_0 = "00:00:00";
                }
                if (p21 != 0) {
                    v16_0 = com.yunke.common.utils.e.N(p21, "HH:mm:ss");
                }
                String v9_0 = v16_0;
                String v3_6;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p18, "默认应答")) {
                    v3_6 = "";
                } else {
                    String v3_7 = this.b;
                    String v5_2 = new StringBuilder();
                    v5_2.append(v3_7);
                    v5_2.append("default");
                    v3_6 = com.yunke.common.utils.r.a(v5_2.toString());
                }
                String v13_0 = v3_6;
                String v3_10 = String.valueOf(v14_5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "start");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "end");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_0, "pid");
                this.u(v3_10, p18, p24, v4_6, p23, 0, 0, v8_0, v9_0, v1_18, v11_0, p25, v13_0, p29, p32);
                return;
            } else {
                this.d.postValue(Integer.valueOf(1));
                return;
            }
        } else {
            this.A(v4_3.getId(), "默认应答", p19, p21, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
            return;
        }
    }

    public final void f(int p2, boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pid");
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.common.net.d.witchNewWxz().o2(new com.yunke.common.net.request.IdBody().id(p4)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel$deleteAutoReply$1(this, p2));
            return;
        } else {
            this.g(p2, 1);
            return;
        }
    }

    public final void g(int p4, boolean p5)
    {
        com.yunke.repository.db.dao.AutoReplyMessageDao v0_0 = com.yunke.repository.db.AppDB.Companion;
        v0_0.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryGroupDelete(p4, this.b);
        v0_0.get(this.getApplication()).getAutoReplyKeysDao().autoReplyKeysDelete(p4, this.b);
        v0_0.get(this.getApplication()).getAutoReplyMessageDao().autoReplyMessageDelete(p4, this.b);
        if (p5 != null) {
            this.d.postValue(Integer.valueOf(3));
        }
        return;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.f;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.e;
    }

    public final void l(int p2)
    {
        if (p2 <= null) {
            this.e.setValue(new java.util.ArrayList());
        }
        return;
    }

    public final java.util.ArrayList n(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "accurateWords");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!p4.isEmpty()) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                int v1_2 = ((String) v4_1.next());
                com.yunke.common.net.request.AutoReplyKeys v2_1 = new com.yunke.common.net.request.AutoReplyKeys();
                v2_1.setKeyword(v1_2);
                v2_1.setMatchMode(2);
                v0_2.add(v2_1);
            }
        }
        return v0_2;
    }

    public final java.util.ArrayList o(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fuzzyWords");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!p4.isEmpty()) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                int v1_2 = ((String) v4_1.next());
                com.yunke.common.net.request.AutoReplyKeys v2_1 = new com.yunke.common.net.request.AutoReplyKeys();
                v2_1.setKeyword(v1_2);
                v2_1.setMatchMode(1);
                v0_2.add(v2_1);
            }
        }
        return v0_2;
    }

    public final java.util.ArrayList p(java.util.ArrayList p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messageList");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!p5.isEmpty()) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                String v1_2 = ((String) v5_1.next());
                com.yunke.common.net.entity.AutoReplyMsgsEntity v2_1 = new com.yunke.common.net.entity.AutoReplyMsgsEntity();
                v2_1.setType(1);
                v2_1.setContent(v1_2);
                v2_1.setTitle("");
                v2_1.setCover("");
                v2_1.setDesc("");
                v0_2.add(v2_1);
            }
        }
        return v0_2;
    }

    public final androidx.lifecycle.MutableLiveData q()
    {
        return this.d;
    }

    public final void r(int p3)
    {
        if (p3 <= 0) {
            int v3_2 = new java.util.ArrayList();
            v3_2.add("添加关键词");
            this.g.setValue(v3_2);
            int v3_6 = new java.util.ArrayList();
            v3_6.add("添加关键词");
            this.f.setValue(v3_6);
            return;
        } else {
            int v3_3 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryGroupId(p3, this.b);
            if (v3_3 != 0) {
                this.c.setValue(v3_3);
                this.y(v3_3.getId());
                this.z(v3_3.getId());
            }
            return;
        }
    }

    public final String t()
    {
        return this.b;
    }

    public final void u(String p7, String p8, String p9, int p10, String p11, int p12, int p13, String p14, String p15, java.util.List p16, java.util.List p17, boolean p18, String p19, int p20, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "msgs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "pid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "chooseTypeId");
        com.yunke.common.net.request.AutoSendGroupBody v5_8 = new com.yunke.common.net.request.AutoSendGroupBody();
        v5_8.setId(p19);
        v5_8.setName(p8);
        v5_8.setSuffix(p9);
        v5_8.setRange(p10);
        v5_8.setLabels(p11);
        v5_8.setLibrary(p12);
        v5_8.setLargeLanguageModel(p13);
        v5_8.setStartTime(p14);
        v5_8.setEndTime(p15);
        v5_8.setKeywords(p16);
        v5_8.setMsgs(p17);
        v5_8.setSource(p21);
        v5_8.setStatus(p18);
        v5_8.setIntervalTime(p20);
        retrofit2.Call v8_4 = com.yunke.util.GsonUtils.a.d(v5_8);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel$pushAutoSendGroup$1 v9_2 = new StringBuilder();
        v9_2.append("--上传智能回复分组---");
        v9_2.append(v8_4);
        com.yunke.util.j.d(v9_2.toString());
        com.yunke.common.net.d.witchNewWxz().J1(v5_8).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel$pushAutoSendGroup$1(p7, this));
        return;
    }

    public final void v(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.g.setValue(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p2));
        return;
    }

    public final void w(android.app.Activity p2, int p3, android.widget.RadioButton p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "radioButton");
        android.graphics.drawable.Drawable v2_2 = p2.getResources().getDrawable(p3);
        v2_2.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v2_2, 0, 0, 0);
        return;
    }

    public final void x(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.f.setValue(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p2));
        return;
    }

    public final void y(int p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.repository.db.dao.AutoReplyKeysDao v1_0 = com.yunke.repository.db.AppDB.Companion;
        v0_1.addAll(v1_0.get(this.getApplication()).getAutoReplyKeysDao().autoReplyQueryKeys(p6, this.b, 1));
        v0_1.add("添加关键词");
        this.f.setValue(v0_1);
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        v0_3.addAll(v1_0.get(this.getApplication()).getAutoReplyKeysDao().autoReplyQueryKeys(p6, this.b, 2));
        v0_3.add("添加关键词");
        this.g.setValue(v0_3);
        return;
    }

    public final void z(int p4)
    {
        java.util.ArrayList v4_2 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyMessageDao().autoReplyGroupQueryMessages(p4, this.b);
        if (v4_2 == null) {
            v4_2 = new java.util.ArrayList();
        }
        String v1_1 = new StringBuilder();
        v1_1.append("strings:");
        v1_1.append(v4_2);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        this.e.postValue(v4_2);
        return;
    }
}
