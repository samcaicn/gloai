package com.yunke.rpa.business.scripts;
public final class a {

    static a()
    {
        return;
    }

    public a()
    {
        return;
    }

    public static String a(String p3, String p4, String p5)
    {
        StringBuilder v0_1 = new StringBuilder();
        int v1_2 = new StringBuilder();
        v1_2.append("开启");
        v1_2.append(p3);
        v1_2.append("直播，应用包名为：");
        v1_2.append(p4);
        v1_2.append("。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_2.toString(), "append(...)", 10, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("执行步骤：");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("1. 启动该应用并等待应用完全加载");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "2. 在应用中找到并点击\"开播\"、\"开始直播\"、\"直播\"或类似的按钮", "append(...)", 10, "append(...)");
        if (p5.length() <= 0) {
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "3. 如果出现需要选择封面的界面，直接跳过或使用默认封面", "append(...)", 10, "append(...)");
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "4. 找到并点击\"开始直播\"、\"开播\"或\"确认\"按钮，确认开启直播", "append(...)", 10, "append(...)");
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "5. 等待进入直播界面，确认直播已成功开启", "append(...)", 10, "append(...)");
        } else {
            String v3_11 = new StringBuilder();
            v3_11.append("3. 如果出现需要设置直播标题的界面，请输入标题：");
            v3_11.append(p5);
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v3_11.toString(), "append(...)", 10, "append(...)");
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "4. 如果出现需要选择封面的界面，直接跳过或使用默认封面", "append(...)", 10, "append(...)");
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "5. 找到并点击\"开始直播\"、\"开播\"或\"确认\"按钮，确认开启直播", "append(...)", 10, "append(...)");
            com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "6. 等待进入直播界面，确认直播已成功开启", "append(...)", 10, "append(...)");
        }
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("### 注意事项：");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("- 如果遇到弹窗（如权限请求、更新提示等），先关闭弹窗再继续");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 如果找不到开播按钮，尝试向下滑动或查找底部导航栏", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 如果应用需要登录，确保已经登录。若未登录，直接按失败处理，结束任务。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 如果出现网络错误提示，等待网络恢复后重试", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 遇到无法执行的，直接按失败处理，结束任务", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 每一步操作后等待界面加载完成再继续下一步", "append(...)", 10, "append(...)");
        v0_1.append("- 如果已经进入直播界面，说明任务已完成");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        String v3_25 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_25, "toString(...)");
        return v3_25;
    }

    public static void b(com.yunke.api.live.model.LiveInfo p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.AIScript$startPlatform$1(p7, 0, 0, 0), 3, 0);
        return;
    }
}
