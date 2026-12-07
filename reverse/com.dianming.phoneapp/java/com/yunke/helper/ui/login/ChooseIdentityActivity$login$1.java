package com.yunke.helper.ui.login;
public final class ChooseIdentityActivity$login$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.login.ChooseIdentityActivity a;

    ChooseIdentityActivity$login$1(com.yunke.helper.ui.login.ChooseIdentityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        if (p4 != null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "账号未注册")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "用户不存在"))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "密码输入")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "手机号格式错误")) {
                        com.yunke.helper.ui.login.ChooseIdentityActivity v0_6 = com.yunke.common.utils.g.e(p4.getMessage());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "getReg(body.message)");
                        if (!v0_6.booleanValue()) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "验证码错误")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getMessage(), "管理员账号暂时不可登录")) {
                                    com.yunke.helper.ui.login.ChooseIdentityActivity v0_13 = this.a;
                                    String v4_1 = p4.getMessage();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.message");
                                    com.yunke.helper.ui.login.ChooseIdentityActivity.R(v0_13, v4_1);
                                    return;
                                } else {
                                    com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "管理员账号暂时不可登录");
                                    return;
                                }
                            } else {
                                com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "验证码错误");
                                return;
                            }
                        } else {
                            com.yunke.helper.ui.login.ChooseIdentityActivity v0_15 = this.a;
                            String v4_4 = p4.getMessage();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "body.message");
                            com.yunke.helper.ui.login.ChooseIdentityActivity.R(v0_15, v4_4);
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "手机号格式错误，请重新输入");
                        return;
                    }
                } else {
                    com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "密码输入错误，请重新输入");
                    return;
                }
            } else {
                com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "该手机号尚未注册");
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "网络异常，请检查网络");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if (p2 != null) {
            com.yunke.common.utils.b0.v("2");
            com.yunke.login.m1.d(((com.yunke.common.net.entity.APPUser) p2.getData()));
            com.yunke.login.l0.B().loginOk(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
