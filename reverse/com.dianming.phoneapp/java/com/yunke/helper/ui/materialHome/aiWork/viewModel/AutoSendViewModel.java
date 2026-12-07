package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoSendViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int k = 8;
    private final String b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final com.yunke.helper.utils.MutableLiveDataStatus g;
    private androidx.lifecycle.MutableLiveData h;
    private int i;
    private int j;

    static AutoSendViewModel()
    {
        return;
    }

    public AutoSendViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = com.yunke.login.m1.a().userId;
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        super.e = new androidx.lifecycle.MutableLiveData();
        super.f = new androidx.lifecycle.MutableLiveData();
        super.g = new com.yunke.helper.utils.MutableLiveDataStatus();
        super.h = new androidx.lifecycle.MutableLiveData();
        super.i = 1;
        super.j = 10;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = "1";
        }
        p0.c(p1, p2);
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "1";
        }
        p0.j(p1);
        return;
    }

    public static synthetic void s(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "1";
        }
        p0.r(p1);
        return;
    }

    private final void t(android.content.Context p6)
    {
        android.content.pm.PackageManager v0 = p6.getPackageManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "context.packageManager");
        v0.setComponentEnabledSetting(new android.content.ComponentName(p6, com.yunke.helper.service.NotificationService), 2, 1);
        v0.setComponentEnabledSetting(new android.content.ComponentName(p6, com.yunke.helper.service.NotificationService), 1, 1);
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "source");
        com.yunke.common.net.d.witchNewWxz().a3(p2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel$getAutoReplyMatchingCount$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.f;
    }

    public final void c(boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "source");
        if (p3 == null) {
            this.i = (this.i + 1);
        } else {
            this.i = 1;
        }
        com.yunke.common.net.d.witchNewWxz().n1(new com.yunke.common.net.request.SourcePagingBody().pageSize(this.j).pageNum(this.i).source(p4)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel$getHistoryList$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.c;
    }

    public final void f()
    {
        if ((com.yunke.helper.utils.k.b(this.getApplication(), "com.google.android.projection.gearhead")) && ((com.hjq.permissions.g0.j(this.getApplication(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) && (this.o(this.getApplication())))) {
            int v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        this.c.setValue(Boolean.valueOf(v1_4));
        return;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.h;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getHistoryLiveData()
    {
        return this.g;
    }

    public final int getPageNum()
    {
        return this.i;
    }

    public final int getPageSize()
    {
        return this.j;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.d;
    }

    public final void j(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "source");
        long v0_5 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyGroupDao();
        String v1_1 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "userId");
        long v0_1 = v0_5.autoReplyGroupQueryCount(v1_1);
        String v3_1 = new StringBuilder();
        v3_1.append("--queryCount--");
        v3_1.append(v0_1);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        if (v0_1 <= 0) {
            this.r(p6);
        }
        return;
    }

    public final String l()
    {
        return this.b;
    }

    public final void m()
    {
        if ((com.hjq.permissions.g0.j(this.getApplication(), new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) && ((com.hjq.permissions.g0.j(this.getApplication(), new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) && ((com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) && ((com.hjq.permissions.g0.j(this.getApplication(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) && (this.o(this.getApplication())))))) {
            int v1_9 = 0;
        } else {
            v1_9 = 1;
        }
        this.c.setValue(Boolean.valueOf(v1_9));
        return;
    }

    public final boolean n(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        int v0_5 = p4.getPackageManager().getComponentEnabledSetting(new android.content.ComponentName(p4, com.yunke.helper.service.NotificationService));
        if ((v0_5 != 0) && (v0_5 != 2)) {
            int v4_1 = p4.getSystemService("uimode");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((android.app.UiModeManager) v4_1).getCurrentModeType() == 3) {
                return 1;
            }
        }
        return 0;
    }

    public final boolean o(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        String v0_1 = p6.getPackageName();
        try {
            int v6_6 = android.provider.Settings$Secure.getString(p6.getContentResolver(), "enabled_notification_listeners");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "getString(\n             …eners\",\n                )");
            int v3_1 = new StringBuilder();
            v3_1.append("-----flat--------> ");
            v3_1.append(v6_6);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
        } catch (Exception) {
            return 0;
        }
        if (android.text.TextUtils.isEmpty(v6_6)) {
            return 0;
        } else {
            int v2_5 = new String[0];
            int v6_3 = ((String[]) new kotlin.text.Regex(":").split(v6_6, 0).toArray(v2_5));
            int v2_6 = v6_3.length;
            int v3_4 = 0;
            while (v3_4 < v2_6) {
                boolean v4_2 = android.content.ComponentName.unflattenFromString(v6_3[v3_4]);
                if ((!v4_2) || (!android.text.TextUtils.equals(v0_1, v4_2.getPackageName()))) {
                    v3_4++;
                } else {
                    return 1;
                }
            }
            return 0;
        }
    }

    public final void p(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.t(p2);
        String v2_3 = p2.getSystemService("uimode");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3, "null cannot be cast to non-null type android.app.UiModeManager");
        String v2_4 = ((android.app.UiModeManager) v2_3);
        if (p3 == 0) {
            v2_4.disableCarMode(1);
            com.yunke.helper.util.f.a("关闭成功！");
            return;
        } else {
            v2_4.enableCarMode(0);
            com.yunke.helper.util.f.a("开启成功！");
            return;
        }
    }

    public final void q(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void r(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "source");
        com.yunke.common.net.d.witchNewWxz().B1(new com.yunke.common.net.request.SourcePagingBody().pageNum(1).pageSize(5).source(p5).type(1)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel$syncGroupDap$1(this));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.i = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.j = p1;
        return;
    }
}
