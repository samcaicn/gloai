package com.yunke.helper.script;
public final class LanTuSettingsManager$getLtSettingInternal$2$1 implements retrofit2.Callback {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    LanTuSettingsManager$getLtSettingInternal$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        kotlinx.coroutines.CancellableContinuation v2_6 = p3.getMessage();
        Object v3_5 = new StringBuilder();
        v3_5.append("网络请求异常: ");
        v3_5.append(v2_6);
        com.yunke.util.j.c("LanTuSettingsManager", v3_5.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void onResponse(retrofit2.Call p4, retrofit2.Response p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "response");
        if (!p5.isSuccessful()) {
            kotlinx.coroutines.CancellableContinuation v4_19 = p5.code();
            Object v5_3 = p5.message();
            String v1_1 = new StringBuilder();
            v1_1.append("HTTP请求失败，状态码: ");
            v1_1.append(v4_19);
            v1_1.append(", 错误信息: ");
            v1_1.append(v5_3);
            com.yunke.util.j.c("LanTuSettingsManager", v1_1.toString());
            if (this.a.isActive()) {
                this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
            }
        } else {
            kotlinx.coroutines.CancellableContinuation v4_9 = ((com.yunke.common.net.entity.LanTuMapDataEntity) p5.body());
            Object v5_7 = new StringBuilder();
            v5_7.append("接口响应成功，body: ");
            v5_7.append(v4_9);
            com.yunke.util.j.a("LanTuSettingsManager", v5_7.toString());
            if ((v4_9 == null) || (!v4_9.isApiSuccess())) {
                kotlinx.coroutines.CancellableContinuation v4_10;
                if (v4_9 == null) {
                    v4_10 = 0;
                } else {
                    v4_10 = v4_9.getMessage();
                }
                if (v4_10 == null) {
                    v4_10 = "响应体为空或数据无效";
                }
                Object v5_11 = new StringBuilder();
                v5_11.append("岚图接口业务失败: ");
                v5_11.append(v4_10);
                com.yunke.util.j.c("LanTuSettingsManager", v5_11.toString());
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
                    return;
                }
            } else {
                Object v5_14 = com.yunke.helper.script.LanTuSettingsManager.a;
                kotlinx.coroutines.CancellableContinuation v4_16 = v4_9.getData();
                if (v4_16 == null) {
                    v4_16 = kotlin.collections.MapsKt.emptyMap();
                }
                com.yunke.helper.script.LanTuSettingsManager.b(v4_16);
                kotlinx.coroutines.CancellableContinuation v4_18 = v5_14.h().size();
                Object v5_15 = v5_14.h();
                String v1_5 = new StringBuilder();
                v1_5.append("岚图变量获取成功，变量数量: ");
                v1_5.append(v4_18);
                v1_5.append(", 内容: ");
                v1_5.append(v5_15);
                com.yunke.util.j.a("LanTuSettingsManager", v1_5.toString());
                if (this.a.isActive()) {
                    this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
                    return;
                }
            }
        }
        return;
    }
}
