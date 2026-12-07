package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchWindowFunctionList$1 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel d;

    MainViewModel$fetchWindowFunctionList$1(int p1, String p2, String p3, com.yunke.helper.ui.home.viewmodel.MainViewModel p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        String v0_0 = this.a;
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("----getWindowFunctionList--type=");
        v1_2.append(v0_0);
        v1_2.append("---onError---");
        v1_2.append(v4_2);
        com.yunke.util.j.d(v1_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = this.a;
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("----getWindowFunctionList--type=");
        v3_2.append(v2_3);
        v3_2.append("---onFailure---");
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        super.onResponse(p2, p3);
        if ((p3.code() == 404) && (!android.text.TextUtils.isEmpty(this.c))) {
            com.yunke.helper.ui.home.viewmodel.MainViewModel v2_2 = this.a;
            int v3_2 = new StringBuilder();
            v3_2.append("----getWindowFunctionList--type=");
            v3_2.append(v2_2);
            v3_2.append("---404---");
            com.yunke.util.j.d(v3_2.toString());
            com.yunke.helper.ui.home.viewmodel.MainViewModel.c(this.d, this.a, this.c);
        }
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p7)
    {
        String v0_0 = this.a;
        int v1_0 = com.yunke.util.GsonUtils.a;
        int v2_1 = v1_0.d(p7);
        boolean v3_8 = new StringBuilder();
        v3_8.append("----getWindowFunctionList--type=");
        v3_8.append(v0_0);
        v3_8.append("---onSuccess---");
        v3_8.append(v2_1);
        com.yunke.util.j.d(v3_8.toString());
        int v2_0 = 0;
        if (p7 == null) {
            com.yunke.common.utils.b0.s(this.b, "");
            if (com.yunke.helper.ui.wxWindows.WindowFunctionType.a.a(this.a)) {
                com.yunke.common.utils.b0.p("key_script_library_setting", 0);
            }
        } else {
            boolean v3_1 = ((com.yunke.entity.YunkePageListCountEntity) p7.getData());
            if (!v3_1) {
            } else {
                boolean v3_2 = v3_1.getPageList();
                if ((!v3_2) || ((v3_2.isEmpty() ^ 1) != 1)) {
                } else {
                    com.yunke.common.utils.b0.s(this.b, v1_0.d(((com.yunke.entity.YunkePageListCountEntity) p7.getData()).getPageList()));
                    if (com.yunke.helper.ui.wxWindows.WindowFunctionType.a.a(this.a)) {
                        java.util.Iterator v7_6 = ((com.yunke.entity.YunkePageListCountEntity) p7.getData()).getPageList();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "body.data.pageList");
                        if ((v7_6 == null) || (!v7_6.isEmpty())) {
                            java.util.Iterator v7_7 = v7_6.iterator();
                            while (v7_7.hasNext()) {
                                int v1_10 = ((com.yunke.common.net.entity.WindowFunctionListEntity) v7_7.next());
                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_10.getFuncId(), "191")) && (v1_10.getStatus() == 1)) {
                                    v2_0 = 1;
                                    break;
                                }
                            }
                        }
                        com.yunke.common.utils.b0.p("key_script_library_setting", v2_0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
