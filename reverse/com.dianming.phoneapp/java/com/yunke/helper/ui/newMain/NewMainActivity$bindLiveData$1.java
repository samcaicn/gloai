package com.yunke.helper.ui.newMain;
final class NewMainActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$bindLiveData$1(com.yunke.helper.ui.newMain.NewMainActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.VipInfoEntity p11)
    {
        com.yunke.helper.dialog.MainImageDialog v1_9 = Boolean.TRUE;
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.NewMainActivity.Q(this.a).N().getValue(), v1_9)) {
            com.yunke.common.utils.b0.p("key_usage_permissions", kotlin.jvm.internal.Intrinsics.areEqual("0", p11.getIsVip()));
            com.lxj.xpopup.core.BasePopupView v0_10 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p11, "it");
            com.yunke.helper.ui.newMain.NewMainActivity.a0(v0_10, p11);
        }
        com.yunke.helper.ui.newMain.NewMainActivity v3_21;
        com.lxj.xpopup.core.BasePopupView v0_18 = com.yunke.util.LogUtils.a;
        v0_18.c("----------vipInfoState=-----");
        com.yunke.helper.ui.newMain.NewMainActivity v3_11 = p11.isProbation();
        Boolean v4_2 = new StringBuilder();
        v4_2.append("----------vipInfoState=111: ");
        v4_2.append(v3_11);
        v0_18.c(v4_2.toString());
        com.yunke.helper.ui.newMain.NewMainActivity v3_14 = kotlin.jvm.internal.Intrinsics.areEqual("0", p11.getIsVip());
        Boolean v4_4 = new StringBuilder();
        v4_4.append("----------vipInfoState=222: ");
        v4_4.append(v3_14);
        v0_18.c(v4_4.toString());
        if (com.yunke.helper.ui.newMain.NewMainActivity.M(this.a) == null) {
            v3_21 = 0;
        } else {
            com.yunke.helper.ui.newMain.NewMainActivity v3_19 = com.yunke.helper.ui.newMain.NewMainActivity.M(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_19);
            if (v3_19.H()) {
            } else {
                v3_21 = 1;
            }
        }
        com.yunke.helper.ui.newMain.NewMainActivity v3_1;
        boolean v6_9 = new StringBuilder();
        v6_9.append("----------vipInfoState=mShowing: ");
        v6_9.append(v3_21);
        v0_18.c(v6_9.toString());
        com.yunke.helper.ui.newMain.NewMainActivity v3_24 = com.yunke.common.utils.b0.h("key_play_vip_window", "");
        if (android.text.TextUtils.isEmpty(v3_24)) {
            v3_1 = 0;
        } else {
            boolean v6_13 = new StringBuilder();
            v6_13.append("----------vipInfoState=playEntity: ");
            v6_13.append(v3_24);
            v0_18.c(v6_13.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "playEntity");
            boolean v6_16 = com.blankj.utilcode.util.p1.J0(Long.parseLong(v3_24));
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("----------vipInfoState=playEntity: ");
            v8_2.append(v6_16);
            v0_18.c(v8_2.toString());
            if ((android.text.TextUtils.isEmpty(v3_24)) || (!com.blankj.utilcode.util.p1.J0(Long.parseLong(v3_24)))) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            boolean v6_3 = new StringBuilder();
            v6_3.append("----------vipInfoState=isTodayy: ");
            v6_3.append(v3_1);
            v0_18.c(v6_3.toString());
        }
        if ((com.yunke.common.utils.b0.b("key_probation_vip", 0)) || (!p11.isProbation())) {
            if ((v3_1 == null) && ((kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.NewMainActivity.Q(this.a).N().getValue(), Boolean.FALSE)) && (kotlin.jvm.internal.Intrinsics.areEqual("0", p11.getIsVip())))) {
                v0_18.c("----------非会员弹=弹窗");
                if (com.yunke.helper.ui.newMain.NewMainActivity.M(this.a) != null) {
                    String v11_7 = com.yunke.helper.ui.newMain.NewMainActivity.M(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_7);
                    if (v11_7.H()) {
                        v0_18.c("----------当前已经开启了弹窗，不用重复开启");
                        return;
                    }
                }
                String v11_10 = this.a;
                com.yunke.helper.ui.newMain.NewMainActivity.Y(v11_10, new com.lxj.xpopup.XPopup$Builder(v11_10).M(v1_9).N(v1_9).t0(new com.yunke.helper.ui.newMain.NewMainActivity$bindLiveData$1$2()).r(new com.yunke.helper.dialog.MainImageDialog(this.a, 0).a0(new com.yunke.helper.ui.newMain.NewMainActivity$bindLiveData$1$3(this.a))).P());
            }
            return;
        } else {
            if (com.yunke.helper.ui.newMain.NewMainActivity.M(this.a) != null) {
                String v11_14 = com.yunke.helper.ui.newMain.NewMainActivity.M(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_14);
                if (v11_14.H()) {
                    v0_18.c("----------000当前已经开启了弹窗，不用重复开启");
                    return;
                }
            }
            v0_18.c("----------首次注册弹窗");
            String v11_18 = this.a;
            com.yunke.helper.dialog.MainImageDialog v1_5 = Boolean.FALSE;
            com.yunke.helper.ui.newMain.NewMainActivity.Y(v11_18, new com.lxj.xpopup.XPopup$Builder(v11_18).M(v1_5).N(v1_5).r(new com.yunke.helper.dialog.MainImageDialog(this.a, 1).a0(new com.yunke.helper.ui.newMain.NewMainActivity$bindLiveData$1$1())).P());
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.VipInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
