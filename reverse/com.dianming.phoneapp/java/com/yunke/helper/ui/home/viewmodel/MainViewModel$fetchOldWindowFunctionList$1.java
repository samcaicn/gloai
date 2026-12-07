package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchOldWindowFunctionList$1 extends com.yunke.net.a {
    final synthetic String a;

    MainViewModel$fetchOldWindowFunctionList$1(String p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p7)
    {
        int v2_5;
        int v0 = 0;
        if (p7 == 0) {
            v2_5 = 0;
        } else {
            int v2_9 = p7.getData();
            if ((v2_9 == 0) || (((v2_9.isEmpty() ^ int v1) != 1) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.WindowFunctionEntity) p7.getData().get(0)).getName())))) {
            } else {
                v2_5 = 1;
            }
        }
        int v2_6;
        boolean v3_0 = this.a;
        String v4_0 = 0;
        if (v2_5 == 0) {
            v2_6 = "";
        } else {
            int v5;
            if (p7 == 0) {
                v5 = 0;
            } else {
                v5 = p7.getData();
            }
            v2_6 = com.yunke.util.GsonUtils.a.d(v5);
        }
        com.yunke.common.utils.b0.s(v3_0, v2_6);
        if (p7 != 0) {
            int v7_1 = p7.getData();
            if (v7_1 != 0) {
                int v7_3;
                if (!v7_1.isEmpty()) {
                    int v7_2 = v7_1.iterator();
                    while (v7_2.hasNext()) {
                        int v2_12 = ((com.yunke.common.net.entity.WindowFunctionEntity) v7_2.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_12.getName(), "话术库")) && (v2_12.getValue() == 1)) {
                            v7_3 = 1;
                        }
                    }
                    v7_3 = 0;
                }
                v4_0 = Boolean.valueOf(v7_3);
            }
        }
        int v2_15 = new StringBuilder();
        v2_15.append("------私聊悬浮窗---");
        v2_15.append(v4_0);
        com.yunke.util.LogUtils.a.c(v2_15.toString());
        if (v4_0 != null) {
            v0 = 1;
        }
        com.yunke.common.utils.b0.p("key_script_library_setting", v0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
