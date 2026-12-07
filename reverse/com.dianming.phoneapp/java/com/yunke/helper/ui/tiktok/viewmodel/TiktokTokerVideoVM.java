package com.yunke.helper.ui.tiktok.viewmodel;
public final class TiktokTokerVideoVM extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int j = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;
    private final androidx.lifecycle.MutableLiveData h;
    private final androidx.lifecycle.MutableLiveData i;

    static TiktokTokerVideoVM()
    {
        return;
    }

    public TiktokTokerVideoVM()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        Boolean v0_10 = new androidx.lifecycle.MutableLiveData();
        this.c = v0_10;
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        androidx.lifecycle.MutableLiveData v1_5 = new androidx.lifecycle.MutableLiveData();
        this.f = v1_5;
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        v0_10.setValue(Boolean.FALSE);
        v1_5.setValue(Boolean.valueOf((android.text.TextUtils.isEmpty(com.yunke.login.l0.C().getCompanyCode()) ^ 1)));
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.h;
    }

    public final String b()
    {
        if (!android.text.TextUtils.isEmpty(((CharSequence) this.h.getValue()))) {
            return String.valueOf(this.h.getValue());
        } else {
            return "获取AI点数失败，请退出重新获取";
        }
    }

    public final int c()
    {
        int v0_7 = ((com.yunke.common.net.entity.AiReminderEntity) this.e.getValue());
        if (v0_7 == 0) {
            return -1;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Boolean) this.f.getValue()), Boolean.TRUE)) {
                if (((double) v0_7.getRechargePointsMust()) < v0_7.getRemainingTimes()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c.getValue(), Boolean.FALSE)) {
                        return 0;
                    } else {
                        return 2;
                    }
                } else {
                    return 3;
                }
            } else {
                if (((double) v0_7.getRechargePointsMust()) < v0_7.getRemainingTimes()) {
                    if (((double) v0_7.getRechargePoints()) < v0_7.getRemainingTimes()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c.getValue(), Boolean.FALSE)) {
                            return 0;
                        } else {
                            return 1;
                        }
                    } else {
                        return 5;
                    }
                } else {
                    return 4;
                }
            }
        }
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.c;
    }

    public final void e()
    {
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            com.yunke.common.net.d.F().a().enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$getAiQuota$2(this));
        } else {
            com.yunke.common.net.d.A().f("WXZ").enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$getAiQuota$1(this));
        }
        com.yunke.common.net.d.witchNewWxz().L().enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$getAiQuota$3(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.f;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.b;
    }

    public final void j(com.yunke.repository.model.TiktokTaskConfigModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        p3.setGenerateReply(0);
        if ((p3.getCommentSwitch() != 1) || (p3.getCommentAiSwitch() != 1)) {
            if ((p3.getDirectMsgSwitch() == 1) && (p3.getDirectMsgAiSwitch() == 1)) {
                p3.setGenerateReply(1);
            }
        } else {
            p3.setGenerateReply(1);
        }
        com.yunke.common.net.d.witchNewWxz().v2(p3).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$getExecuteId$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData m()
    {
        return this.i;
    }

    public final void n(int p3)
    {
        com.yunke.common.net.d.F().k(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("id", Integer.valueOf(p3)))).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$getWebViewUrl$1(this));
        return;
    }

    public final void o(int p3)
    {
        com.yunke.common.net.d.witchNewWxz().d(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("type", Integer.valueOf(p3)))).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$taskConfigInfo$1(this));
        return;
    }

    public final void p(com.yunke.repository.model.TiktokTaskConfigModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        com.yunke.common.net.d.witchNewWxz().B2(p2).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM$taskConfigUpdate$1(this));
        return;
    }
}
