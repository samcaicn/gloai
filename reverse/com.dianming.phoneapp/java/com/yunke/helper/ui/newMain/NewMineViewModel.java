package com.yunke.helper.ui.newMain;
public final class NewMineViewModel extends androidx.lifecycle.ViewModel {
    public static final int f = 8;
    private final com.yunke.helper.ui.newMain.repository.MineRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private boolean d;
    private boolean e;

    static NewMineViewModel()
    {
        return;
    }

    public NewMineViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.repository.MineRepository();
        int v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.MineUiState(0, 0, 0, 0, 0, 0, 0, 0, 255, 0));
        this.b = v0_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        this.e = 1;
        this.f();
        this.g();
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.MineRepository a(com.yunke.helper.ui.newMain.NewMineViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic boolean b(com.yunke.helper.ui.newMain.NewMineViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic void c(com.yunke.helper.ui.newMain.NewMineViewModel p0)
    {
        p0.g();
        return;
    }

    public static final synthetic void d(com.yunke.helper.ui.newMain.NewMineViewModel p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    private final void g()
    {
        java.util.List v13;
        com.yunke.helper.ui.newMain.NewMineViewModel v0_1 = com.yunke.helper.u0.a(0);
        if (v0_1 == null) {
            java.util.List v5_1 = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.helper.ui.newMain.MineFunctionUiModel[] {new com.yunke.helper.ui.newMain.MineFunctionUiModel("上传日志", 2131231664)}));
            if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
                v5_1.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("功能介绍", 2131231663));
            }
            v5_1.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("版本更新", 2131231667));
            v5_1.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("AI点数明细", 2131231658));
            v5_1.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("清除缓存", 2131231661));
            v13 = v5_1;
        } else {
            v13 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.MineFunctionUiModel[] {new com.yunke.helper.ui.newMain.MineFunctionUiModel("上传日志", 2131231664), new com.yunke.helper.ui.newMain.MineFunctionUiModel("版本更新", 2131231667), new com.yunke.helper.ui.newMain.MineFunctionUiModel("清除缓存", 2131231661)}));
        }
        kotlinx.coroutines.flow.MutableStateFlow v1_3 = kotlin.collections.CollectionsKt.createListBuilder();
        v1_3.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("关于我们", 2131231657));
        v1_3.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("隐私协议", 2131231665));
        v1_3.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("注销账户", 2131231660));
        if (v0_1 == null) {
            v1_3.add(new com.yunke.helper.ui.newMain.MineFunctionUiModel("在线客服", 2131231666));
        }
        java.util.List v14 = kotlin.collections.CollectionsKt.build(v1_3);
        kotlinx.coroutines.flow.MutableStateFlow v1_4 = this.b;
        do {
            boolean v2_8 = v1_4.getValue();
        } while(!v1_4.compareAndSet(v2_8, com.yunke.helper.ui.newMain.MineUiState.j(((com.yunke.helper.ui.newMain.MineUiState) v2_8), 0, 0, 0, 0, 0, 0, v13, v14, 63, 0)));
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow e()
    {
        return this.c;
    }

    public final void f()
    {
        com.yunke.common.net.entity.APPUser v0 = com.yunke.login.m1.a();
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        if (android.text.TextUtils.isEmpty(v1_0)) {
            v1_0 = com.yunke.material.tools.photo.a.a(v0.headUrl);
        }
        String v6 = v1_0;
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.b;
        do {
            String v4_2;
            Object v14 = v1_1.getValue();
            boolean v3_1 = ((com.yunke.helper.ui.newMain.MineUiState) v14);
            String v4_0 = v0.name;
            if ((v4_0 != null) && (!kotlin.text.StringsKt.isBlank(v4_0))) {
                v4_2 = v0.name;
            } else {
                v4_2 = v0.phone;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "if (user.name.isNullOrBl…user.phone else user.name");
            String v5_1 = v0.getCompany();
            if (v5_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "user.company ?: \"\"");
            } else {
                v5_1 = "";
            }
        } while(!v1_1.compareAndSet(v14, com.yunke.helper.ui.newMain.MineUiState.j(v3_1, v4_2, v5_1, v6, 0, 0, 0, 0, 0, 248, 0)));
        return;
    }

    public final void h(boolean p2)
    {
        int v0_1;
        if (this.d == p2) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        this.d = p2;
        this.f();
        if (v0_1 != 0) {
            this.g();
        }
        return;
    }

    public final void i(boolean p8)
    {
        if (!com.yunke.helper.u0.a(0)) {
            if (p8 == 0) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.NewMineViewModel$refreshSwitchEnterprise$1(this, 0), 3, 0);
                return;
            } else {
                if (this.e) {
                    this.e = 0;
                    this.g();
                }
            }
        }
        return;
    }

    public final void j(boolean p17, com.yunke.common.net.entity.VipInfoEntity p18, String p19)
    {
        String v4_0;
        com.yunke.helper.ui.newMain.model.MineVipTier v0_5;
        boolean v2_2 = 0;
        com.yunke.helper.ui.newMain.model.MineVipTier v3_1 = "";
        if (!p17) {
            if (p18 != null) {
                v2_2 = p18.getIsVip();
            }
            com.yunke.helper.ui.newMain.model.MineVipTier v0_2;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "1")) {
                v0_2 = "会员权益未开通，升级尊享权益";
            } else {
                com.yunke.helper.ui.newMain.model.MineVipTier v0_3 = p18.getMemberType();
                if ((v0_3 == null) || (v0_3.getType() != 2)) {
                    v0_2 = "VIP会员";
                } else {
                    v0_2 = "SVIP会员";
                }
                boolean v2_3 = p18.getDeadLine();
                if (v2_3) {
                    v3_1 = v2_3;
                }
                boolean v2_4 = com.yunke.common.utils.e.e(v3_1);
                com.yunke.helper.ui.newMain.model.MineVipTier v3_3 = new StringBuilder();
                v3_3.append("到期时间 ");
                v3_3.append(v2_4);
                v3_1 = v3_3.toString();
            }
            v4_0 = v0_2;
            v0_5 = com.yunke.helper.ui.newMain.model.MineVipTier.f;
        } else {
            if (p19 == null) {
                v0_5 = com.yunke.helper.ui.newMain.model.MineVipTier.f;
                v4_0 = "标准版会员";
            } else {
                String v4_1 = p19.hashCode();
                if (v4_1 == -905957840) {
                    if (p19.equals("senior")) {
                        v0_5 = com.yunke.helper.ui.newMain.model.MineVipTier.g;
                        v4_0 = "高级版会员";
                    }
                } else {
                    if (v4_1 == 658014001) {
                        if (p19.equals("smartHosting")) {
                            v0_5 = com.yunke.helper.ui.newMain.model.MineVipTier.h;
                            v4_0 = "智能托管版会员";
                        }
                    } else {
                        if ((v4_1 == 1350460320) && (p19.equals("xgzs_chatAssistVersion"))) {
                            v0_5 = com.yunke.helper.ui.newMain.model.MineVipTier.f;
                            v4_0 = "聊天辅助版";
                        }
                    }
                }
            }
            if (p18 != null) {
                v2_2 = p18.getDeadLine();
            }
            if ((v2_2) && (!kotlin.text.StringsKt.isBlank(v2_2))) {
                boolean v2_5 = com.yunke.common.utils.e.e(v2_2);
                com.yunke.helper.ui.newMain.model.MineVipTier v3_5 = new StringBuilder();
                v3_5.append("到期时间 ");
                v3_5.append(v2_5);
                v3_1 = v3_5.toString();
            }
        }
        com.yunke.helper.ui.newMain.model.MineVipTier v11 = v0_5;
        String v10 = v3_1;
        String v9 = v4_0;
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.b;
        do {
            boolean v2_6 = v1_1.getValue();
            com.yunke.helper.ui.newMain.MineUiState v5_0 = ((com.yunke.helper.ui.newMain.MineUiState) v2_6);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.r(), v9)) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.p(), v10)) || (v5_0.q() != v11))) {
                v5_0 = com.yunke.helper.ui.newMain.MineUiState.j(v5_0, 0, 0, 0, v9, v10, v11, 0, 0, 199, 0);
            }
        } while(!v1_1.compareAndSet(v2_6, v5_0));
        return;
    }
}
