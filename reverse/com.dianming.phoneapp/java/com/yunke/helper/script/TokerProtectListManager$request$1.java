package com.yunke.helper.script;
public final class TokerProtectListManager$request$1 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic int b;
    final synthetic int c;

    TokerProtectListManager$request$1(int p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void netFail(retrofit2.Call p6, String p7)
    {
        if ((this.a == com.yunke.helper.script.TokerProtectListManager.b()) && (com.yunke.helper.script.TokerProtectListManager.c())) {
            int v0_1 = this.b;
            int v1 = this.c;
            int v2 = this.a;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("netFail=");
            v3_1.append(p7);
            com.yunke.helper.script.TokerProtectListManager.e(com.yunke.helper.script.TokerProtectListManager.a, v0_1, v1, v2, v3_1.toString());
        }
        return;
    }

    public void onError(com.yunke.entity.DataEntity p8)
    {
        if ((this.a == com.yunke.helper.script.TokerProtectListManager.b()) && (com.yunke.helper.script.TokerProtectListManager.c())) {
            String v5_0;
            int v1_1 = this.b;
            int v2 = this.c;
            int v3 = this.a;
            String v4 = 0;
            if (p8 == null) {
                v5_0 = 0;
            } else {
                v5_0 = p8.getCode();
            }
            if (p8 != null) {
                v4 = p8.getMessage();
            }
            String v8_2 = new StringBuilder();
            v8_2.append("code=");
            v8_2.append(v5_0);
            v8_2.append(" message=");
            v8_2.append(v4);
            com.yunke.helper.script.TokerProtectListManager.e(com.yunke.helper.script.TokerProtectListManager.a, v1_1, v2, v3, v8_2.toString());
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p7)
    {
        if ((this.a == com.yunke.helper.script.TokerProtectListManager.b()) && (com.yunke.helper.script.TokerProtectListManager.c())) {
            com.yunke.helper.script.TokerProtectListManager v1_1;
            String v0_1 = 0;
            if (p7 == null) {
                v1_1 = 0;
            } else {
                v1_1 = ((com.yunke.common.net.entity.TokerProtectListEntity) p7.getData());
            }
            if (v1_1 == null) {
                int v2 = this.b;
                int v3 = this.c;
                int v4 = this.a;
                if (p7 != null) {
                    v0_1 = p7.getCode();
                }
                String v7_2 = new StringBuilder();
                v7_2.append("code=");
                v7_2.append(v0_1);
                v7_2.append(" data为null");
                com.yunke.helper.script.TokerProtectListManager.e(com.yunke.helper.script.TokerProtectListManager.a, v2, v3, v4, v7_2.toString());
                return;
            } else {
                com.yunke.helper.script.TokerProtectListManager.a(com.yunke.helper.script.TokerProtectListManager.a, this.b, v1_1);
                return;
            }
        } else {
            String v7_5 = this.b;
            String v0_5 = new StringBuilder();
            v0_5.append("保护名单迟到响应丢弃 source=");
            v0_5.append(v7_5);
            com.yunke.util.j.a("TokerProtectList", v0_5.toString());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
