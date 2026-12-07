package com.yunke.aioutbound.view.main.mine;
public final class MineViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;

    public MineViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final void b(com.yunke.aioutbound.view.main.mine.MineViewModel p8, int p9)
    {
        p8.getClass();
        androidx.lifecycle.MutableLiveData v0_5 = ee.h("balance_tip_shown_date_", com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId());
        com.yunke.module_base.view.activity.bean.TipMsgBean v1_0 = java.time.LocalDate.now().toString();
        v1_0.getClass();
        int v2_0 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0.getString(v0_5), v1_0)) {
            int v8_2;
            v2_0.putString(v0_5, v1_0);
            androidx.lifecycle.MutableLiveData v0_1 = p8.getTipMsgLd();
            int v8_1 = p8.getContext();
            if (v8_1 == 0) {
                v8_2 = 0;
            } else {
                v8_2 = v8_1.getString(p9);
            }
            v0_1.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v8_2, 0, 0, 13, 0));
            return;
        } else {
            int v8_3 = p8.getTAG();
            v8_3.getClass();
            androidx.lifecycle.MutableLiveData v0_4 = new StringBuilder("余额提醒今日已弹过，跳过 contentRes=");
            v0_4.append(p9);
            com.yunke.lib_common.util.LogUtil.w(v8_3, v0_4.toString());
            return;
        }
    }

    public final void c()
    {
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isLogin()) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xl2(2, 0), new ul2(this, 2), 0, 0, 0, 0, 0, 124, 0);
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new yl2(2, 0), new ul2(this, 4), 0, 0, 0, 0, 0, 124, 0);
            return;
        } else {
            com.yunke.aioutbound.view.main.mine.MineViewModel v0_1 = this.getTAG();
            v0_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_1, "getCompanyBalance  没有登录账号 isLogin=false");
            return;
        }
    }

    public final void d()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (v0_0.isLogin()) {
            this.c();
            if (!v0_0.isPersonal()) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new wl2(this, 0), 2, 0);
            }
            androidx.lifecycle.MutableLiveData v1_1 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
            int v4_1 = com.yunke.module_api.bean.WorkModelEnum.LOCAL;
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(v1_1.getType()), v4_1.getCode())) || (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()), v4_1.getCode()))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(v1_1.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new vl2(this, 0), 2, 0);
                } else {
                    androidx.lifecycle.MutableLiveData v1_6 = this.getTAG();
                    v1_6.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v1_6, "呼出工作模型为百融，跳过余额不足提示");
                }
            }
            if ((!v0_0.isPublicDomain()) && (!v0_0.isYiPai())) {
                this.g.postValue(Boolean.FALSE);
                return;
            } else {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new zl2(2, 0), new ul2(this, 3), 0, 0, 0, 0, 0, 124, 0);
                return;
            }
        } else {
            androidx.lifecycle.MutableLiveData v11_2 = this.getTAG();
            v11_2.getClass();
            com.yunke.lib_common.util.LogUtil.w(v11_2, "首页getData  没有登录账号 isLogin=false");
            return;
        }
    }

    public final void e()
    {
        int v2_0;
        Boolean v0_1 = new java.util.ArrayList();
        int v2_3 = this.getContext();
        if (v2_3 == 0) {
            v2_0 = "";
        } else {
            v2_0 = v2_3.getString(com.yunke.lib_common.R$string.consumption_details);
            if (v2_0 == 0) {
            }
        }
        String v9_0;
        Boolean v13 = Boolean.FALSE;
        int v1_0 = new u34(v2_0, "", "", 1, v13);
        v1_0.m(ep3.ic_mine_item_consumption);
        v0_1.add(v1_0);
        int v1_2 = this.getContext();
        if (v1_2 == 0) {
            v9_0 = "";
        } else {
            int v1_3 = v1_2.getString(com.yunke.lib_common.R$string.feedback);
            if (v1_3 != 0) {
                v9_0 = v1_3;
            }
        }
        String v9_1;
        u34 v8_1 = new u34(v9_0, "", "", 1, v13);
        v8_1.m(ep3.ic_mine_item_feedback);
        v0_1.add(v8_1);
        int v1_5 = this.getContext();
        if (v1_5 == 0) {
            v9_1 = "";
        } else {
            int v1_6 = v1_5.getString(com.yunke.lib_common.R$string.help_center);
            if (v1_6 != 0) {
                v9_1 = v1_6;
            }
        }
        String v9_2;
        u34 v8_3 = new u34(v9_1, "", "", 1, v13);
        v8_3.m(ep3.ic_mine_item_help);
        v0_1.add(v8_3);
        com.yunke.aioutbound.bridge.VoiceBrowserBridge.a.getClass();
        int v1_9 = this.getContext();
        if (v1_9 == 0) {
            v9_2 = "";
        } else {
            int v1_10 = v1_9.getString(com.yunke.lib_common.R$string.about_us);
            if (v1_10 != 0) {
                v9_2 = v1_10;
            }
        }
        u34 v8_5 = new u34(v9_2, "", "", 1, v13);
        v8_5.m(ep3.ic_mine_item_about);
        v0_1.add(v8_5);
        if ((!tm2.e0()) && (com.yunke.lib_http.account.AccountManage.INSTANCE.isPublicDomain())) {
            String v9_3;
            int v1_15 = this.getContext();
            if (v1_15 == 0) {
                v9_3 = "";
            } else {
                int v1_16 = v1_15.getString(com.yunke.lib_common.R$string.prov_assistant);
                if (v1_16 != 0) {
                    v9_3 = v1_16;
                }
            }
            u34 v8_7 = new u34(v9_3, "", "", 1, v13);
            v8_7.m(ep3.ic_mine_item_setting);
            v0_1.add(v8_7);
        }
        this.a.postValue(v0_1);
        this.getRefreshLiveData().postValue(Boolean.TRUE);
        return;
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.d();
        this.e();
        return;
    }
}
