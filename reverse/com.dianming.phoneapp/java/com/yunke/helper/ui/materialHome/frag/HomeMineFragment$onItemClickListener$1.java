package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$onItemClickListener$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p7, android.view.View p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_41 = com.yunke.util.LogUtils.a;
        boolean v8_5 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.q(this.a);
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment v1_0 = 0;
        if (!v8_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v8_5 = 0;
        }
        boolean v8_15 = v8_5.getData().size();
        String v2_1 = new StringBuilder();
        v2_1.append("mAdapter.data.size");
        v2_1.append(v8_15);
        v2_1.append("---position:");
        v2_1.append(p9);
        v7_41.c(v2_1.toString());
        String v2_4 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.q(this.a);
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_4 = 0;
        }
        String v2_6 = v2_4.getData().size();
        String v4_2 = new StringBuilder();
        v4_2.append("mAdapter.data.size");
        v4_2.append(v2_6);
        v4_2.append("---position:");
        v4_2.append(p9);
        com.yunke.util.j.d(v4_2.toString());
        boolean v8_54 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.q(this.a);
        if (!v8_54) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v8_54 = 0;
        }
        boolean v8_59 = ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v8_54.getData().get(p9)).b();
        int v5 = 1;
        switch (v8_59.hashCode()) {
            case -1481178953:
                if (v8_59.equals("AI点数明细")) {
                    this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.HomeAiHistoryActivity));
                    return;
                } else {
                }
            case -229024331:
                if (v8_59.equals("Stellar")) {
                    boolean v8_49 = this.a.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_49, "requireActivity()");
                    com.yunke.helper.stellar.StellarHomeActivity.b.a(v8_49);
                    return;
                } else {
                }
            case 1159831:
                if (v8_59.equals("赚钱")) {
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_28 = com.yunke.common.utils.b0.h("key_wx_open_id", "");
                    if ((v7_28 != null) && (v7_28.length() != 0)) {
                        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity));
                        return;
                    } else {
                        com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_33 = new com.lxj.xpopup.XPopup$Builder(this.a.requireContext()).N(Boolean.FALSE);
                        String v9_17 = this.a.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_17, "requireActivity()");
                        v7_33.r(new com.yunke.helper.dialog.BindWechatDialog(v9_17)).P();
                        return;
                    }
                } else {
                }
            case 615463784:
                if (v8_59.equals("上传日志")) {
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_25 = new android.content.Intent(this.a.requireContext(), com.yunke.helper.ui.mine.ProblemFeedbackActivity);
                    v7_25.putExtra("setting", 1);
                    this.a.startActivity(v7_25);
                    return;
                } else {
                }
            case 624932473:
                if (v8_59.equals("会员激活")) {
                    com.yunke.helper.ui.mine.VipActiveActivity.J(this.a.requireActivity());
                    return;
                } else {
                }
            case 650677940:
                if (v8_59.equals("切换企业")) {
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_17 = new android.content.Intent();
                    v7_17.setClass(this.a.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                    v7_17.putExtra("userId", com.yunke.common.i.d().getUserId());
                    v7_17.putExtra("phone", com.yunke.common.i.d().getPhone());
                    v7_17.putExtra("type", 1);
                    this.a.startActivity(v7_17);
                    return;
                } else {
                }
            case 662500384:
                if ((v8_59.equals("功能介绍")) && (com.yunke.common.net.PrivateDomainAddress.a.a())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeMineFragment.s(this.a).I().getValue(), Boolean.TRUE)) {
                        boolean v8_20 = ((com.yunke.common.net.entity.VipInfoEntity) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.s(this.a).P().getValue());
                        if (v8_20) {
                            v1_0 = v8_20.getIsVip();
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "1")) {
                            v5 = 0;
                        }
                    } else {
                        v5 = 2;
                    }
                    boolean v8_24 = new StringBuilder();
                    v8_24.append("vipType: ");
                    v8_24.append(v5);
                    v7_41.c(v8_24.toString());
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_12 = this.a;
                    boolean v8_27 = new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.web.WebActivity);
                    v8_27.putExtra("title", "功能介绍");
                    String v0_8 = com.yunke.login.m1.a().getToken();
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v1_2 = System.currentTimeMillis();
                    StringBuilder v3_2 = new StringBuilder();
                    v3_2.append("http://wxz.weitanzhen.com/website/memvershipTable?userId=");
                    v3_2.append(com.yunke.login.m1.a().userId);
                    v3_2.append("&token=");
                    v3_2.append(v0_8);
                    v3_2.append("&vip=");
                    v3_2.append(v5);
                    v3_2.append("&appId=wxbd48fb67ef313a1f&time=");
                    v3_2.append(v1_2);
                    v8_27.putExtra("url", v3_2.toString());
                    v7_12.startActivity(v8_27);
                    return;
                } else {
                }
            case 877093860:
                if (v8_59.equals("清除缓存")) {
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment.n(this.a);
                    return;
                } else {
                }
            case 897790496:
                if (v8_59.equals("版本更新")) {
                    if (com.yunke.helper.utils.k.f()) {
                        com.yunke.helper.util.f.a("暂无新版本!");
                        return;
                    } else {
                        com.yunke.helper.ui.materialHome.frag.HomeMineFragment.y(this.a);
                        return;
                    }
                } else {
                }
            case 990480028:
                if (v8_59.equals("绑定微信")) {
                    boolean v8_66 = com.yunke.common.utils.b0.h("key_wx_open_id", "");
                    if ((v8_66) && (v8_66.length() != 0)) {
                        this.a.X("绑定微信");
                        com.yunke.helper.ui.materialHome.frag.HomeMineFragment v7_2 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.q(this.a);
                        if (v7_2 != null) {
                            v1_0 = v7_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v1_0.notifyDataSetChanged();
                        return;
                    } else {
                        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.login.BindWechatActivity));
                        return;
                    }
                } else {
                }
            case 1134856861:
                if (v8_59.equals("适配教程")) {
                    this.a.startActivity(new android.content.Intent(this.a.requireContext(), com.yunke.helper.ui.materialHome.frag.LReadingActivity));
                    return;
                } else {
                }
            case 1137193893:
                v8_59.equals("邀请好友");
                return;
            case 1513713923:
                if (v8_59.equals("激活码查询")) {
                    com.yunke.common.module.web.WebActivity.O(this.a.requireActivity(), "http://wxz.et-b.cn/share/activation.html", "激活码查询");
                    return;
                } else {
                }
            default:
        }
        return;
    }
}
