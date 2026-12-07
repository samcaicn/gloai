package com.yunke.helper.ui;
public final class UiTestActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityTestUiBinding a;
    private final kotlin.Lazy b;

    static UiTestActivity()
    {
        return;
    }

    public UiTestActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainViewModel), new com.yunke.helper.ui.UiTestActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.UiTestActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.UiTestActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    private static final void A0(com.yunke.helper.ui.UiTestActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity));
        return;
    }

    private final void A1()
    {
        com.yunke.util.j.a("UiTestActivity", "任务被停止验证：启动脚本，6 秒后触发中断");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startTaskStopTest$1(0), "任务被停止验证");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.UiTestActivity$startTaskStopTest$2(0), 3, 0);
        return;
    }

    private static final void B0(com.yunke.helper.ui.UiTestActivity p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.UiTestActivity$initView$12$1(p6, 0), 3, 0);
        return;
    }

    private final void B1(String p8, int p9, long p10)
    {
        com.yunke.helper.script.CoroutineScriptExecutor v0_1 = new StringBuilder();
        v0_1.append("抖音视频浏览测试启动: keyword=");
        v0_1.append(p8);
        v0_1.append(", browseCount=");
        v0_1.append(p9);
        v0_1.append(", stayMs=");
        v0_1.append(p10);
        com.yunke.util.j.a("UiTestActivity", v0_1.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startTiktokBrowseVideoTest$1(p8, p9, p10, 0), "抖音视频浏览测试");
        return;
    }

    private static final void C0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t1();
        return;
    }

    private final void C1(String p4, String p5, String p6)
    {
        int v0_1 = new org.json.JSONObject();
        v0_1.put("taskKey", "ui_test_tiktok_select_publish");
        v0_1.put("title", p4);
        v0_1.put("condition", new org.json.JSONObject().put("cover", p5).toString());
        v0_1.put("remark", p6);
        v0_1.put("topic", "");
        String v4_5 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "JSONObject().apply {\n   … \"\")\n        }.toString()");
        com.yunke.helper.script.CoroutineScriptExecutor v5_5 = new StringBuilder();
        v5_5.append("抖音精选发布测试启动: taskConfig=");
        v5_5.append(v4_5);
        com.yunke.util.j.a("UiTestActivity", v5_5.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startTiktokSelectPublishTest$1(v4_5, 0), "抖音精选发布测试");
        return;
    }

    private static final void D0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.g1();
        return;
    }

    private static final void E0(com.yunke.helper.ui.UiTestActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_4 = i3.c.b(com.yunke.helper.UiApp.mContext);
        int v0_2 = i3.c.a(com.yunke.helper.UiApp.mContext);
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("isNetworkConnected=");
        v1_4.append(v4_4);
        v1_4.append(", getCurrentNetType=");
        v1_4.append(v0_2);
        com.yunke.util.j.c("网络状态验证", v1_4.toString());
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("connected=");
        v1_2.append(v4_4);
        v1_2.append(", netType=");
        v1_2.append(v0_2);
        android.widget.Toast.makeText(p3, v1_2.toString(), 0).show();
        return;
    }

    private static final void E1()
    {
        com.yunke.helper.task.wework.a.l();
        return;
    }

    private static final void F0(com.yunke.helper.ui.UiTestActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.MessageReplyTestActivity));
        return;
    }

    private final void F1(String p5, String p6, String p7, java.util.List p8)
    {
        if (p7.length() > 0) {
            StringBuilder v0_8 = new com.yunke.common.net.entity.GroupFriendsEntity();
            v0_8.setId((p8.size() + 1));
            v0_8.setNickname(p7);
            v0_8.setType(3);
            v0_8.setAction(3);
            p8.add(v0_8);
        }
        com.yunke.helper.ui.UiTestActivity$startWechatGroupAddTest$2 v7_3 = new com.yunke.common.net.entity.GroupSettingEntity();
        v7_3.setId(1);
        v7_3.setOperateType(4);
        v7_3.setNickname(p5);
        v7_3.setAnnouncement(p6);
        v7_3.setMembers(p8);
        String v6_2 = new com.yunke.common.net.entity.TaskEntity();
        StringBuilder v0_2 = System.currentTimeMillis();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("test40_");
        v2_1.append(v0_2);
        v6_2.setTaskKey(v2_1.toString());
        v6_2.setTaskType("40");
        v6_2.setGroups(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupSettingEntity[] {v7_3})));
        com.yunke.helper.ui.UiTestActivity$startWechatGroupAddTest$2 v7_6 = p8.size();
        int v8_1 = v6_2.getTaskKey();
        StringBuilder v0_7 = new StringBuilder();
        v0_7.append("微信群新建群聊测试启动: name=");
        v0_7.append(p5);
        v0_7.append(", members=");
        v0_7.append(v7_6);
        v0_7.append(", taskKey=");
        v0_7.append(v8_1);
        com.yunke.util.j.a("UiTestActivity", v0_7.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startWechatGroupAddTest$2(v6_2, 0), "微信新建群聊");
        return;
    }

    private static final void G0(com.yunke.helper.ui.UiTestActivity p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        String v7_5 = p6.a;
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        String v7_3;
        String v7_1 = v7_5.editBiliLink.getText();
        if (v7_1 == null) {
            v7_3 = 0;
        } else {
            String v7_2 = v7_1.toString();
            if (v7_2 == null) {
            } else {
                v7_3 = kotlin.text.StringsKt.trim(v7_2).toString();
            }
        }
        if (v7_3 == null) {
            v7_3 = "";
        }
        if (v7_3.length() == 0) {
            v7_3 = "https://b23.tv/YiCxqHo";
        }
        if ((!kotlin.text.StringsKt.startsWith$default(v7_3, "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v7_3, "https://", 0, 2, 0))) {
            String v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        boolean vtmp8 = kotlin.text.StringsKt.startsWith$default(v7_3, "bilibili://", 0, 2, 0);
        if ((v1_5 != null) || (vtmp8)) {
            android.widget.Toast v6_2 = new com.yunke.common.net.entity.TaskEntity();
            String v1_6 = System.currentTimeMillis();
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append("ui_test_bili_link_");
            v4_3.append(v1_6);
            v6_2.setTaskKey(v4_3.toString());
            String v1_9 = new com.yunke.common.net.entity.WaterArmyConfigEntity();
            v1_9.setSubjectType(2);
            v1_9.setSubjectContent(v7_3);
            v6_2.setWaterArmyConfig(v1_9);
            String v1_11 = com.yunke.util.GsonUtils.a.d(v6_2);
            android.widget.Toast v6_3 = v6_2.getTaskKey();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("B站链接任务脚本测试启动: link=");
            v2_2.append(v7_3);
            v2_2.append(", taskKey=");
            v2_2.append(v6_3);
            com.yunke.util.j.a("UiTestActivity", v2_2.toString());
            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$initView$19$1(v1_11, 0), "B站链接任务测试");
            return;
        } else {
            android.widget.Toast.makeText(p6, "仅支持 http/https 或 bilibili:// 链接", 0).show();
            return;
        }
    }

    private final void G1(String p7, int p8, String p9)
    {
        String v0_1 = new com.yunke.common.net.entity.GroupSettingEntity();
        v0_1.setId(1);
        v0_1.setOperateType(p8);
        v0_1.setNickname(p7);
        v0_1.setAnnouncement(p9);
        v0_1.setNewNickname(p9);
        com.yunke.common.net.entity.TaskEntity v1_6 = new com.yunke.common.net.entity.GroupFriendsEntity();
        v1_6.setId(2);
        v1_6.setNickname(p9);
        v0_1.setMembers(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupFriendsEntity[] {v1_6})));
        com.yunke.common.net.entity.TaskEntity v1_4 = new com.yunke.common.net.entity.TaskEntity();
        StringBuilder v2_1 = System.currentTimeMillis();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("test43_");
        v4_1.append(v2_1);
        v1_4.setTaskKey(v4_1.toString());
        v1_4.setTaskType("43");
        v1_4.setGroups(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupSettingEntity[] {v0_1})));
        String v0_4 = v1_4.getTaskKey();
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append("微信群信息变更测试启动: group=");
        v2_5.append(p7);
        v2_5.append(", operateType=");
        v2_5.append(p8);
        v2_5.append(", content=");
        v2_5.append(p9);
        v2_5.append(", taskKey=");
        v2_5.append(v0_4);
        com.yunke.util.j.a("UiTestActivity", v2_5.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startWechatGroupInfoChangeTest$1(v1_4, 0), "微信群信息变更");
        return;
    }

    private static final void H0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.A1();
        return;
    }

    private final void H1(String p7, int p8, java.util.List p9)
    {
        String v0_1 = new com.yunke.common.net.entity.GroupSettingEntity();
        v0_1.setId(1);
        v0_1.setOperateType(p8);
        v0_1.setNickname(p7);
        v0_1.setMembers(p9);
        com.yunke.common.net.entity.TaskEntity v1_2 = new com.yunke.common.net.entity.TaskEntity();
        StringBuilder v2_0 = System.currentTimeMillis();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("test42_");
        v4_1.append(v2_0);
        v1_2.setTaskKey(v4_1.toString());
        v1_2.setTaskType("42");
        v1_2.setGroups(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupSettingEntity[] {v0_1})));
        String v9_1 = p9.size();
        String v0_4 = v1_2.getTaskKey();
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("微信群成员管理测试启动: group=");
        v2_4.append(p7);
        v2_4.append(", type=");
        v2_4.append(p8);
        v2_4.append(", members=");
        v2_4.append(v9_1);
        v2_4.append(", taskKey=");
        v2_4.append(v0_4);
        com.yunke.util.j.a("UiTestActivity", v2_4.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startWechatGroupMemberTest$1(v1_2, 0), "微信群成员管理");
        return;
    }

    private static final void I0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.y1();
        return;
    }

    private final void I1(String p7, int p8, String p9)
    {
        String v3_1;
        String v0_1 = new com.yunke.common.net.entity.GroupSettingEntity();
        v0_1.setId(1);
        v0_1.setNickname(p7);
        if (p8 != 2) {
            v3_1 = -1;
        } else {
            v3_1 = 1;
        }
        v0_1.setDisband(v3_1);
        if (p8 == 1) {
            com.yunke.common.net.entity.TaskEntity v1_1 = new com.yunke.common.net.entity.GroupFriendsEntity();
            v1_1.setId(2);
            v1_1.setNickname(p9);
            v1_1.setAction(3);
            v0_1.setMembers(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupFriendsEntity[] {v1_1})));
        }
        com.yunke.common.net.entity.TaskEntity v1_6 = new com.yunke.common.net.entity.TaskEntity();
        StringBuilder v2_1 = System.currentTimeMillis();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("test41_");
        v4_1.append(v2_1);
        v1_6.setTaskKey(v4_1.toString());
        v1_6.setTaskType("41");
        v1_6.setGroups(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.GroupSettingEntity[] {v0_1})));
        String v0_4 = v1_6.getTaskKey();
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append("微信群设置测试启动: group=");
        v2_5.append(p7);
        v2_5.append(", type=");
        v2_5.append(p8);
        v2_5.append(", member=");
        v2_5.append(p9);
        v2_5.append(", taskKey=");
        v2_5.append(v0_4);
        com.yunke.util.j.a("UiTestActivity", v2_5.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startWechatGroupSettingTest$1(v1_6, 0), "微信群设置");
        return;
    }

    public static synthetic void J(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.h1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static final void J0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.i1();
        return;
    }

    private final void J1(String p6, String p7, int p8)
    {
        com.yunke.common.net.entity.TaskEntity v0_1 = new com.yunke.common.net.entity.TaskEntity();
        String v1_6 = System.currentTimeMillis();
        String v3_2 = new StringBuilder();
        v3_2.append("ui_test_wx_mass_");
        v3_2.append(v1_6);
        v0_1.setTaskKey(v3_2.toString());
        v0_1.setContent(p7);
        v0_1.setCondition(p6);
        v0_1.setSearchType(2);
        v0_1.setType(p8);
        v0_1.setTagSendType(Integer.valueOf(1));
        String v1_4 = v0_1.getTaskKey();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("微信群发助手测试启动: taskKey=");
        v2_1.append(v1_4);
        v2_1.append(", condition=");
        v2_1.append(p6);
        v2_1.append(", content=");
        v2_1.append(p7);
        v2_1.append(", type=");
        v2_1.append(p8);
        com.yunke.util.j.a("UiTestActivity", v2_1.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startWechatMassTextingTest$1(v0_1, 0), "微信群发-整标签测试");
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.O0(p0, p1);
        return;
    }

    private static final void K0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m1();
        return;
    }

    private final void K1()
    {
        String v0_1 = new com.yunke.common.net.entity.TaskEntity();
        v0_1.setTaskKey("ui_test_xhs_combined");
        v0_1.setTaskType("16");
        v0_1.setTaskTypeQ("5");
        com.yunke.helper.ui.UiTestActivity$startXhsCombinedScriptTest$1 v2_0 = new com.yunke.repository.model.WechatVideoCommentTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
        v2_0.setPlatform("xhs");
        v2_0.setNewReplyCheckThreshold(20);
        v0_1.setInteractConfig(v2_0);
        com.yunke.helper.script.CoroutineScriptExecutor v1_4 = v0_1.getTaskKey();
        com.yunke.helper.ui.UiTestActivity$startXhsCombinedScriptTest$1 v2_2 = new StringBuilder();
        v2_2.append("小红书组合脚本测试启动：taskKey=");
        v2_2.append(v1_4);
        com.yunke.util.j.a("UiTestActivity", v2_2.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startXhsCombinedScriptTest$1(v0_1, 0), "小红书组合脚本测试");
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.G0(p0, p1);
        return;
    }

    private static final void L0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.q1();
        return;
    }

    private final void L1()
    {
        com.yunke.helper.script.CoroutineScriptExecutor v1_2 = new com.yunke.common.net.entity.TaskEntity();
        v1_2.setTaskKey("ui_test_xhs_private_msg");
        v1_2.setTaskType("16");
        String v0_2 = com.yunke.util.GsonUtils.a.d(v1_2);
        com.yunke.util.j.a("UiTestActivity", "小红书私信获取测试启动");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startXhsPrivateMsgGetTest$1(v0_2, 0), "小红书私信获取测试");
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.L0(p0, p1);
        return;
    }

    private static final void M0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.k1();
        return;
    }

    private final void M1()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v11 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
        String v1_0 = java.util.Calendar.getInstance();
        v1_0.add(10, 1);
        String v12 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v1_0.getTime());
        String v1_2 = System.currentTimeMillis();
        String v3_1 = new StringBuilder();
        v3_1.append("抖音发布_模拟测试_");
        v3_1.append(v1_2);
        String v5 = v3_1.toString();
        if (v0_1.length() == 0) {
            v0_1 = "AAD4017558094FE6900F1061F0CD9468";
        }
        String v7 = v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "now");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "endTime");
        String v0_4 = com.yunke.util.GsonUtils.a;
        String v0_6 = com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v0_4.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("PushType", "ai_task_douyin_publish_config"), kotlin.TuplesKt.to("text", v0_4.d(new com.yunke.helper.mqtt.AiTaskEntity(v5, "测试抖音发布", v7, "DOUYIN_PUBLISH", "https://cdn.pixabay.com/photo/2026/02/03/07/06/face-10102086_1280.png", "模拟测试内容666", v11, v12, v11, "ai_task_douyin_publish_config", 0, 1024, 0)))}))));
        String v1_11 = new StringBuilder();
        v1_11.append("抖音发布任务测试 result=");
        v1_11.append(v0_6);
        com.yunke.util.j.a("UiTestActivity", v1_11.toString());
        return;
    }

    public static synthetic void N(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.r1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static final void N0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.o1();
        return;
    }

    private final void N1()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v11 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
        String v1_0 = java.util.Calendar.getInstance();
        v1_0.add(10, 1);
        String v12 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v1_0.getTime());
        String v1_2 = System.currentTimeMillis();
        String v3_1 = new StringBuilder();
        v3_1.append("抖音拓客_模拟测试_");
        v3_1.append(v1_2);
        String v5 = v3_1.toString();
        if (v0_1.length() == 0) {
            v0_1 = "AAD4017558094FE6900F1061F0CD9468";
        }
        String v7 = v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "now");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "endTime");
        String v0_4 = com.yunke.util.GsonUtils.a;
        String v0_6 = com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v0_4.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("PushType", "ai_task_douyin_customer_config"), kotlin.TuplesKt.to("text", v0_4.d(new com.yunke.helper.mqtt.AiTaskEntity(v5, "测试抖音拓客", v7, "TOKER_TIKTOK_VIDEO", "", "{\"keywords\":[\"测试关键词\"],\"followMax\":10,\"commentContent\":\"666\"}", v11, v12, v11, "ai_task_douyin_customer_config", 0, 1024, 0)))}))));
        String v1_11 = new StringBuilder();
        v1_11.append("抖音拓客任务测试 result=");
        v1_11.append(v0_6);
        com.yunke.util.j.a("UiTestActivity", v1_11.toString());
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.S0(p0, p1);
        return;
    }

    private static final void O0(com.yunke.helper.ui.UiTestActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent();
        if (com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            v3_2.putExtra("robotType", "5");
            v3_2.putExtra("isCreateTwo", 1);
        }
        v3_2.setClass(p2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity);
        p2.startActivity(v3_2);
        return;
    }

    private final void O1()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v11 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
        String v1_0 = java.util.Calendar.getInstance();
        v1_0.add(10, 1);
        String v12 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v1_0.getTime());
        String v1_2 = System.currentTimeMillis();
        String v3_1 = new StringBuilder();
        v3_1.append("朋友圈_模拟测试_");
        v3_1.append(v1_2);
        String v5 = v3_1.toString();
        if (v0_1.length() == 0) {
            v0_1 = "AAD4017558094FE6900F1061F0CD9468";
        }
        String v7 = v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "now");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "endTime");
        String v0_4 = com.yunke.util.GsonUtils.a;
        String v0_6 = com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v0_4.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("PushType", "ai_task_wx_circle_of_friends_config"), kotlin.TuplesKt.to("text", v0_4.d(new com.yunke.helper.mqtt.AiTaskEntity(v5, "测试发朋友圈", v7, "WECHAT_MOMENTS", "https://cdn.pixabay.com/photo/2026/02/03/07/06/face-10102086_1280.png", "模拟测试内容666", v11, v12, v11, "ai_task_wx_circle_of_friends_config", 0, 1024, 0)))}))));
        String v1_11 = new StringBuilder();
        v1_11.append("微信朋友圈任务测试 result=");
        v1_11.append(v0_6);
        com.yunke.util.j.a("UiTestActivity", v1_11.toString());
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.I0(p0, p1);
        return;
    }

    private static final void P0(com.yunke.helper.ui.UiTestActivity p8, android.view.View p9)
    {
        String v9_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            v9_3 = "2";
        } else {
            v9_3 = "5";
        }
        p8.startActivity(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.f.a(p8, "", "", v9_3, 1, 0, 1));
        return;
    }

    private final void P1()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v11 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
        String v1_0 = java.util.Calendar.getInstance();
        v1_0.add(10, 1);
        String v12 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v1_0.getTime());
        String v1_2 = System.currentTimeMillis();
        String v3_1 = new StringBuilder();
        v3_1.append("小红书拓客_模拟测试_");
        v3_1.append(v1_2);
        String v5 = v3_1.toString();
        if (v0_1.length() == 0) {
            v0_1 = "AAD4017558094FE6900F1061F0CD9468";
        }
        String v7 = v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "now");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "endTime");
        String v0_4 = com.yunke.util.GsonUtils.a;
        String v0_6 = com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v0_4.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("PushType", "ai_task_xhs_customer_config"), kotlin.TuplesKt.to("text", v0_4.d(new com.yunke.helper.mqtt.AiTaskEntity(v5, "测试小红书拓客", v7, "XHS_EXTENSION_GUEST", "", "{\"keywords\":[\"测试关键词\"],\"followMax\":10,\"commentContent\":\"666\"}", v11, v12, v11, "ai_task_xhs_customer_config", 0, 1024, 0)))}))));
        String v1_11 = new StringBuilder();
        v1_11.append("小红书拓客任务测试 result=");
        v1_11.append(v0_6);
        com.yunke.util.j.a("UiTestActivity", v1_11.toString());
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.R0(p0, p1);
        return;
    }

    private static final void Q0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.L1();
        return;
    }

    private final void Q1()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v11 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date());
        String v1_0 = java.util.Calendar.getInstance();
        v1_0.add(10, 1);
        String v12 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v1_0.getTime());
        String v1_2 = System.currentTimeMillis();
        String v3_1 = new StringBuilder();
        v3_1.append("小红书发布_模拟测试_");
        v3_1.append(v1_2);
        String v5 = v3_1.toString();
        if (v0_1.length() == 0) {
            v0_1 = "AAD4017558094FE6900F1061F0CD9468";
        }
        String v7 = v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "now");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "endTime");
        String v0_4 = com.yunke.util.GsonUtils.a;
        String v0_6 = com.yunke.helper.mqtt.AiTaskQueueManager.a.l(v0_4.d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("PushType", "ai_task_xhs_publish_config"), kotlin.TuplesKt.to("text", v0_4.d(new com.yunke.helper.mqtt.AiTaskEntity(v5, "测试小红书发布", v7, "XHS_PUBLISH", "https://cdn.pixabay.com/photo/2026/02/03/07/06/face-10102086_1280.png", "模拟测试内容666", v11, v12, v11, "ai_task_xhs_publish_config", 0, 1024, 0)))}))));
        String v1_11 = new StringBuilder();
        v1_11.append("小红书发布任务测试 result=");
        v1_11.append(v0_6);
        com.yunke.util.j.a("UiTestActivity", v1_11.toString());
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.B0(p0, p1);
        return;
    }

    private static final void R0(com.yunke.helper.ui.UiTestActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_2 = p2.x0();
        if (v3_2 != null) {
            com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.a.a(v3_2);
            int v0_6 = new StringBuilder();
            v0_6.append("拓客成功缓存已存入SP：");
            v0_6.append(v3_2);
            com.yunke.util.j.a("UiTestActivity", v0_6.toString());
            int v0_2 = new StringBuilder();
            v0_2.append("已存入拓客成功缓存：");
            v0_2.append(v3_2);
            android.widget.Toast.makeText(p2, v0_2.toString(), 0).show();
            return;
        } else {
            return;
        }
    }

    private final void R1()
    {
        retrofit2.Call v0_1 = new com.yunke.common.net.request.AiQuestionBody();
        com.yunke.helper.ui.UiTestActivity$text$2 v1_4 = new java.util.ArrayList();
        int v2_1 = new com.yunke.common.net.request.AiSnsContentsBody();
        v2_1.setContent("给我介绍下黄鹤楼");
        v1_4.add(v2_1);
        v0_1.setQuestionType(2);
        v0_1.setContents(v1_4);
        com.yunke.common.net.d.witchNewWxz().t2(v0_1).enqueue(new com.yunke.helper.ui.UiTestActivity$text$2());
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.N0(p0, p1);
        return;
    }

    private static final void S0(com.yunke.helper.ui.UiTestActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_2 = p2.x0();
        if (v3_2 != null) {
            com.yunke.helper.script.xhs.XhsTokerSuccessPersonCacheUtil.a.e(v3_2);
            int v0_6 = new StringBuilder();
            v0_6.append("拓客成功缓存已从SP清除：");
            v0_6.append(v3_2);
            com.yunke.util.j.a("UiTestActivity", v0_6.toString());
            int v0_2 = new StringBuilder();
            v0_2.append("已从拓客成功缓存清除：");
            v0_2.append(v3_2);
            android.widget.Toast.makeText(p2, v0_2.toString(), 0).show();
            return;
        } else {
            return;
        }
    }

    public static synthetic void T(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.z0(p0, p1);
        return;
    }

    private static final void T0(com.yunke.helper.ui.UiTestActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity));
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.C0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.y0(p0, p1);
        return;
    }

    public static synthetic void W()
    {
        com.yunke.helper.ui.UiTestActivity.E1();
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.UiTestActivity p0, String p1, int p2, String p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.s1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private final void X0()
    {
        android.media.AudioManager v0_1 = this.getSystemService("audio");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.media.AudioManager");
        ((android.media.AudioManager) v0_1).setStreamMute(3, 1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.E0(p0, p1);
        return;
    }

    public static synthetic void Z(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.n1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private final java.util.List Z0(String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (p10 != null) {
            java.util.Iterator v10_1 = kotlin.text.StringsKt.split$default(p10, new String[] {"，", ","}), 0, 0, 6, 0);
            if (v10_1 != null) {
                java.util.Iterator v10_2 = v10_1.iterator();
                while (v10_2.hasNext()) {
                    int v1_4 = kotlin.text.StringsKt.trim(((String) v10_2.next())).toString();
                    if (v1_4.length() != 0) {
                        com.yunke.common.net.entity.GroupFriendsEntity v2_2 = new com.yunke.common.net.entity.GroupFriendsEntity();
                        v2_2.setId((v0_1.size() + 1));
                        if (!kotlin.text.StringsKt.startsWith$default(v1_4, "标签:", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(v1_4, "@", 0, 2, 0)) {
                                v2_2.setNickname(v1_4);
                                v2_2.setType(3);
                            } else {
                                v2_2.setNickname(v1_4);
                                v2_2.setType(5);
                            }
                        } else {
                            v2_2.setNickname(kotlin.text.StringsKt.removePrefix(v1_4, "标签:"));
                            v2_2.setType(6);
                        }
                        v0_1.add(v2_2);
                    }
                }
            }
        }
        return v0_1;
    }

    public static synthetic void a0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.A0(p0, p1);
        return;
    }

    private final boolean a1(java.util.List p11, com.yunke.helper.ui.UiTestActivity$ClickStrategy p12)
    {
        if ((p11 != null) && (!p11.isEmpty())) {
            float v3_0;
            String v11_20 = ((com.yunke.repository.model.TextNetItemModel) p11.get(0));
            String v2_2 = 0;
            if (v11_20 == null) {
                v3_0 = 0;
            } else {
                v3_0 = v11_20.getBbox();
            }
            if ((v3_0 != 0) && (v11_20.getBbox().size() >= 4)) {
                StringBuilder v8_1;
                String v2_6 = ((Number) v11_20.getBbox().get(0)).floatValue();
                float v3_6 = ((Number) v11_20.getBbox().get(1)).floatValue();
                float v5_3 = ((Number) v11_20.getBbox().get(2)).floatValue();
                String v11_18 = ((Number) v11_20.getBbox().get(3)).floatValue();
                switch (com.yunke.helper.ui.UiTestActivity$WhenMappings.a[p12.ordinal()]) {
                    case 1:
                        v8_1 = new kotlin.Pair(Float.valueOf(((v2_6 + v5_3) / ((float) 2))), Float.valueOf(((v3_6 + v11_18) / ((float) 2))));
                        break;
                    case 2:
                        v8_1 = new kotlin.Pair(Float.valueOf(v2_6), Float.valueOf(v3_6));
                        break;
                    case 3:
                        v8_1 = new kotlin.Pair(Float.valueOf(v5_3), Float.valueOf(v11_18));
                        break;
                    case 4:
                        v8_1 = new kotlin.Pair(Float.valueOf(((v2_6 + v5_3) / ((float) 2))), Float.valueOf(v3_6));
                        break;
                    case 5:
                        v8_1 = new kotlin.Pair(Float.valueOf(((v2_6 + v5_3) / ((float) 2))), Float.valueOf(v11_18));
                        break;
                    case 6:
                        v8_1 = new kotlin.Pair(Float.valueOf(((v2_6 + v5_3) / ((float) 2))), Float.valueOf((((v11_18 - v3_6) / ((float) 3)) + v3_6)));
                        break;
                    default:
                        throw new kotlin.NoWhenBranchMatchedException();
                }
                float v6_4 = ((Number) v8_1.component1()).floatValue();
                float v7_5 = ((Number) v8_1.component2()).floatValue();
                StringBuilder v12_1 = p12.b();
                StringBuilder v8_3 = new StringBuilder();
                v8_3.append("矩形区域[");
                v8_3.append(v2_6);
                v8_3.append(", ");
                v8_3.append(v3_6);
                v8_3.append(", ");
                v8_3.append(v5_3);
                v8_3.append(", ");
                v8_3.append(v11_18);
                v8_3.append("], ");
                v8_3.append(v12_1);
                v8_3.append("点击坐标[");
                v8_3.append(v6_4);
                v8_3.append(", ");
                v8_3.append(v7_5);
                v8_3.append("]");
                com.yunke.util.j.a("坐标点击", v8_3.toString());
                try {
                    com.yunke.helper.accessibility.n.S0(v6_4, v7_5);
                    com.yunke.util.j.a("坐标点击", "点击执行成功");
                    return 1;
                } catch (String v11_6) {
                    String v11_7 = v11_6.getMessage();
                    StringBuilder v12_3 = new StringBuilder();
                    v12_3.append("点击执行失败: ");
                    v12_3.append(v11_7);
                    com.yunke.util.j.c("坐标点击", v12_3.toString());
                    return 0;
                }
            } else {
                if (v11_20 != null) {
                    v2_2 = v11_20.getBbox();
                }
                String v11_12 = new StringBuilder();
                v11_12.append("坐标数据格式错误: ");
                v11_12.append(v2_2);
                com.yunke.util.j.c("坐标点击", v11_12.toString());
                return 0;
            }
        } else {
            com.yunke.util.j.a("坐标点击", "AI识别结果为空，无法执行点击");
            return 0;
        }
    }

    public static synthetic void b0(android.widget.EditText p0, android.widget.EditText p1, com.yunke.helper.ui.UiTestActivity p2, android.widget.EditText p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.p1(p0, p1, p2, p3, p4, p5);
        return;
    }

    static synthetic boolean b1(com.yunke.helper.ui.UiTestActivity p0, java.util.List p1, com.yunke.helper.ui.UiTestActivity$ClickStrategy p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        return p0.a1(p1, p2);
    }

    public static synthetic void c0(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.u1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private final void c1()
    {
        retrofit2.Call v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.UiTestActivity$postCommentHistory$2 v1_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v1_1.setType("message_reply_qw");
        v1_1.setThirdFriendId("涛");
        v1_1.setThirdFriendNickName("涛");
        v1_1.setThirdUserId("1024");
        v1_1.setThirdUserNickName("1024");
        com.yunke.repository.model.GetCommentContentModel v2_3 = v1_1.getUnreads();
        String v3_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v3_1.setContent("多类型");
        v3_1.setType("1");
        v2_3.add(v3_1);
        v0_1.add(v1_1);
        com.yunke.helper.ui.UiTestActivity$postCommentHistory$2 v1_2 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.model.GetCommentContentModel v2_6 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v2_6.setAnalysisType("13");
        v2_6.setMsgReplys(v0_1);
        v1_2.b(v2_6).enqueue(new com.yunke.helper.ui.UiTestActivity$postCommentHistory$2());
        return;
    }

    public static synthetic void d0(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        com.yunke.helper.ui.UiTestActivity.j1(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic void e0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.K0(p0, p1);
        return;
    }

    private final void e1()
    {
        android.app.AlertDialog$Builder v1_2 = new android.app.AlertDialog$Builder(com.yunke.helper.UiApp.mContext);
        v1_2.setTitle("选择AI任务测试类型");
        v1_2.setItems(((CharSequence[]) new String[] {"1. 抖音拓客任务测试", "2. 小红书拓客任务测试", "3. 抖音发布任务测试", "4. 小红书发布任务测试", "5. 微信朋友圈任务测试"})), new com.yunke.helper.ui.d8(this));
        v1_2.setNegativeButton("取消", 0);
        v1_2.show();
        return;
    }

    public static synthetic void f0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.Q0(p0, p1);
        return;
    }

    private static final void f1(com.yunke.helper.ui.UiTestActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 == 0) {
            p0.N1();
            return;
        } else {
            if (p2 == 1) {
                p0.P1();
                return;
            } else {
                if (p2 == 2) {
                    p0.M1();
                    return;
                } else {
                    if (p2 == 3) {
                        p0.Q1();
                        return;
                    } else {
                        if (p2 == 4) {
                            p0.O1();
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public static synthetic void g0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.T0(p0, p1);
        return;
    }

    private final void g1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_3 = new android.widget.EditText(this);
        v2_3.setHint("搜索关键词（默认 旅游）");
        v2_3.setInputType(1);
        v2_3.setText(android.text.Editable$Factory.getInstance().newEditable("旅游"));
        String v1_4 = new android.widget.EditText(this);
        v1_4.setHint("浏览视频条数（默认 3）");
        v1_4.setInputType(2);
        v1_4.setText(android.text.Editable$Factory.getInstance().newEditable("3"));
        android.widget.EditText v4_3 = new android.widget.EditText(this);
        v4_3.setHint("每条停留秒数（默认 10）");
        v4_3.setInputType(2);
        v4_3.setText(android.text.Editable$Factory.getInstance().newEditable("10"));
        v0_1.addView(v2_3);
        v0_1.addView(v1_4);
        v0_1.addView(v4_3);
        new android.app.AlertDialog$Builder(this).setTitle("抖音视频浏览测试参数").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.u7(v2_3, v1_4, v4_3, this)).setNegativeButton("取消", 0).show();
        return;
    }

    public static synthetic void h0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.P0(p0, p1);
        return;
    }

    private static final void h1(android.widget.EditText p4, android.widget.EditText p5, android.widget.EditText p6, com.yunke.helper.ui.UiTestActivity p7, android.content.DialogInterface p8, int p9)
    {
        String v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$keywordInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$countInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$stayInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        String v4_4 = p4.getText();
        long v8_1 = 0;
        if (v4_4 == null) {
            v4_2 = 0;
        } else {
            String v4_1 = v4_4.toString();
            if (v4_1 == null) {
            } else {
                v4_2 = kotlin.text.StringsKt.trim(v4_1).toString();
            }
        }
        if (v4_2 == null) {
            v4_2 = "";
        }
        if (v4_2.length() == 0) {
            v4_2 = "旅游";
        }
        int v5_6;
        int v5_1 = p5.getText();
        if (v5_1 == 0) {
            v5_6 = 3;
        } else {
            int v5_2 = v5_1.toString();
            if (v5_2 == 0) {
            } else {
                int v5_4 = kotlin.text.StringsKt.trim(v5_2).toString();
                if (v5_4 == 0) {
                } else {
                    int v5_5 = kotlin.text.StringsKt.toIntOrNull(v5_4);
                    if (v5_5 == 0) {
                    } else {
                        if (v5_5.intValue() <= 0) {
                            v5_5 = 0;
                        }
                        if (v5_5 == 0) {
                        } else {
                            v5_6 = v5_5.intValue();
                        }
                    }
                }
            }
        }
        long v8_5;
        Long v6_1 = p6.getText();
        if (v6_1 == null) {
            v8_5 = 10;
        } else {
            Long v6_2 = v6_1.toString();
            if (v6_2 == null) {
            } else {
                Long v6_4 = kotlin.text.StringsKt.trim(v6_2).toString();
                if (v6_4 == null) {
                } else {
                    Long v6_5 = kotlin.text.StringsKt.toLongOrNull(v6_4);
                    if (v6_5 == null) {
                    } else {
                        if (v6_5.longValue() > 0) {
                            v8_1 = v6_5;
                        }
                        if (v8_1 == 0) {
                        } else {
                            v8_5 = v8_1.longValue();
                        }
                    }
                }
            }
        }
        p7.B1(v4_2, v5_6, (v8_5 * 1000));
        return;
    }

    public static synthetic void i0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.M0(p0, p1);
        return;
    }

    private final void i1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_3 = new android.widget.EditText(this);
        v2_3.setHint("作品标题（必填）");
        v2_3.setInputType(1);
        v2_3.setText(android.text.Editable$Factory.getInstance().newEditable("试试"));
        android.widget.EditText v3_4 = new android.widget.EditText(this);
        v3_4.setHint("封面图片URL（必填，http/https 公网地址）");
        v3_4.setInputType(1);
        v3_4.setText(android.text.Editable$Factory.getInstance().newEditable("https://www.baidu.com/img/PCtm_d9c8750bed0b3c7d089fa7d55720d6cf.png"));
        String v1_4 = new android.widget.EditText(this);
        v1_4.setHint("发布描述（可空）");
        v1_4.setInputType(131073);
        v1_4.setMinLines(2);
        v1_4.setText(android.text.Editable$Factory.getInstance().newEditable("试试"));
        v0_1.addView(v2_3);
        v0_1.addView(v3_4);
        v0_1.addView(v1_4);
        new android.app.AlertDialog$Builder(this).setTitle("抖音精选发布视频测试参数").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.y6(v2_3, v3_4, v1_4, this)).setNegativeButton("取消", 0).show();
        return;
    }

    public static synthetic void j0(java.util.ArrayList p0, com.yunke.helper.ui.UiTestActivity p1)
    {
        com.yunke.helper.ui.UiTestActivity.w1(p0, p1);
        return;
    }

    private static final void j1(android.widget.EditText p0, android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.content.DialogInterface p4, int p5)
    {
        android.widget.Toast v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$titleInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$coverInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$descInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.widget.Toast v0_6 = p0.getText();
        String v4_1 = 0;
        if (v0_6 == null) {
            v0_2 = 0;
        } else {
            android.widget.Toast v0_1 = v0_6.toString();
            if (v0_1 == null) {
            } else {
                v0_2 = kotlin.text.StringsKt.trim(v0_1).toString();
            }
        }
        p5 = "";
        if (v0_2 == null) {
            v0_2 = "";
        }
        int v1_3;
        int v1_1 = p1.getText();
        if (v1_1 == 0) {
            v1_3 = 0;
        } else {
            int v1_2 = v1_1.toString();
            if (v1_2 == 0) {
            } else {
                v1_3 = kotlin.text.StringsKt.trim(v1_2).toString();
            }
        }
        if (v1_3 == 0) {
            v1_3 = "";
        }
        int v2_1 = p2.getText();
        if (v2_1 != 0) {
            int v2_2 = v2_1.toString();
            if (v2_2 != 0) {
                v4_1 = kotlin.text.StringsKt.trim(v2_2).toString();
            }
        }
        if (v4_1 != null) {
            p5 = v4_1;
        }
        if ((v0_2.length() != 0) && (v1_3.length() != 0)) {
            p3.C1(v0_2, v1_3, p5);
            return;
        } else {
            android.widget.Toast.makeText(p3, "标题与封面URL必填", 0).show();
            return;
        }
    }

    public static synthetic void k0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.J0(p0, p1);
        return;
    }

    private final void k1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        android.widget.EditText v8_1 = new android.widget.EditText(this);
        v8_1.setHint("群名（可空=不改名）");
        v8_1.setInputType(1);
        v8_1.setText(android.text.Editable$Factory.getInstance().newEditable("csyq40"));
        android.widget.EditText v9_1 = new android.widget.EditText(this);
        v9_1.setHint("群公告（可空=不设置）");
        v9_1.setInputType(1);
        v9_1.setText(android.text.Editable$Factory.getInstance().newEditable("40建群验证"));
        android.widget.EditText v10_1 = new android.widget.EditText(this);
        v10_1.setHint("管理员昵称（可空=不设管理员）");
        v10_1.setInputType(1);
        android.widget.EditText v7_1 = new android.widget.EditText(this);
        v7_1.setHint("成员（逗号分隔，支持 标签:xxx / 姓名@公司 / 普通昵称）");
        v7_1.setInputType(1);
        v7_1.setText(android.text.Editable$Factory.getInstance().newEditable("韩涛@云客yunke,涛1024_云客,标签:群发"));
        String v1_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.EditText[] {v8_1, v9_1, v10_1, v7_1})).iterator();
        while (v1_5.hasNext()) {
            v0_1.addView(((android.widget.EditText) v1_5.next()));
        }
        new android.app.AlertDialog$Builder(this).setTitle("微信群新建群聊测试(40)").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.b8(this, v7_1, v8_1, v9_1, v10_1)).setNegativeButton("取消", 0).show();
        return;
    }

    public static synthetic void l0(com.yunke.helper.ui.UiTestActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.helper.ui.UiTestActivity.f1(p0, p1, p2);
        return;
    }

    private static final void l1(com.yunke.helper.ui.UiTestActivity p0, android.widget.EditText p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.EditText p4, android.content.DialogInterface p5, int p6)
    {
        String v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$membersInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$nameInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$announceInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$adminInput");
        String v1_1 = p1.getText();
        String v5_1 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.toString();
        }
        String v1_3 = p0.Z0(v1_2);
        if (!v1_3.isEmpty()) {
            String v2_3;
            String v2_1 = p2.getText();
            if (v2_1 == null) {
                v2_3 = 0;
            } else {
                String v2_2 = v2_1.toString();
                if (v2_2 == null) {
                } else {
                    v2_3 = kotlin.text.StringsKt.trim(v2_2).toString();
                }
            }
            String v6_1 = "";
            if (v2_3 == null) {
                v2_3 = "";
            }
            String v3_3;
            String v3_1 = p3.getText();
            if (v3_1 == null) {
                v3_3 = 0;
            } else {
                String v3_2 = v3_1.toString();
                if (v3_2 == null) {
                } else {
                    v3_3 = kotlin.text.StringsKt.trim(v3_2).toString();
                }
            }
            if (v3_3 == null) {
                v3_3 = "";
            }
            CharSequence v4_1 = p4.getText();
            if (v4_1 != null) {
                CharSequence v4_2 = v4_1.toString();
                if (v4_2 != null) {
                    v5_1 = kotlin.text.StringsKt.trim(v4_2).toString();
                }
            }
            if (v5_1 != null) {
                v6_1 = v5_1;
            }
            p0.F1(v2_3, v3_3, v6_1, v1_3);
            return;
        } else {
            android.widget.Toast.makeText(p0, "成员不能为空", 0).show();
            return;
        }
    }

    public static synthetic void m0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.F0(p0, p1);
        return;
    }

    private final void m1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_4 = new android.widget.EditText(this);
        v2_4.setHint("群名（默认 csyq43）");
        v2_4.setInputType(1);
        v2_4.setText(android.text.Editable$Factory.getInstance().newEditable("csyq43"));
        android.widget.EditText v3_4 = new android.widget.EditText(this);
        v3_4.setHint("操作类型：1群公告 2群名 3群主转移（默认 1）");
        v3_4.setInputType(2);
        v3_4.setText(android.text.Editable$Factory.getInstance().newEditable("1"));
        android.widget.EditText v4_6 = new android.widget.EditText(this);
        v4_6.setHint("内容：1=公告文本 2=新群名 3=新群主昵称");
        v4_6.setInputType(1);
        v4_6.setText(android.text.Editable$Factory.getInstance().newEditable("43脚本验证公告"));
        v0_1.addView(v2_4);
        v0_1.addView(v3_4);
        v0_1.addView(v4_6);
        new android.app.AlertDialog$Builder(this).setTitle("微信群信息变更测试(43)").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.z7(v2_4, v3_4, v4_6, this)).setNegativeButton("取消", 0).show();
        return;
    }

    public static synthetic void n0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.H0(p0, p1);
        return;
    }

    private static final void n1(android.widget.EditText p1, android.widget.EditText p2, android.widget.EditText p3, com.yunke.helper.ui.UiTestActivity p4, android.content.DialogInterface p5, int p6)
    {
        android.widget.Toast v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$groupInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$typeInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$contentInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        android.widget.Toast v1_8 = p1.getText();
        int v5_1 = 0;
        if (v1_8 == null) {
            v1_2 = 0;
        } else {
            android.widget.Toast v1_1 = v1_8.toString();
            if (v1_1 == null) {
            } else {
                v1_2 = kotlin.text.StringsKt.trim(v1_1).toString();
            }
        }
        p6 = "";
        if (v1_2 == null) {
            v1_2 = "";
        }
        if (v1_2.length() == 0) {
            v1_2 = "csyq43";
        }
        int v2_6;
        int v2_1 = p2.getText();
        if (v2_1 == 0) {
            v2_6 = 1;
        } else {
            int v2_2 = v2_1.toString();
            if (v2_2 == 0) {
            } else {
                int v2_4 = kotlin.text.StringsKt.trim(v2_2).toString();
                if (v2_4 == 0) {
                } else {
                    int v2_5 = kotlin.text.StringsKt.toIntOrNull(v2_4);
                    if (v2_5 == 0) {
                    } else {
                        v2_6 = v2_5.intValue();
                    }
                }
            }
        }
        int v3_1 = p3.getText();
        if (v3_1 != 0) {
            int v3_2 = v3_1.toString();
            if (v3_2 != 0) {
                v5_1 = kotlin.text.StringsKt.trim(v3_2).toString();
            }
        }
        if (v5_1 != 0) {
            p6 = v5_1;
        }
        if (kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3)})).contains(Integer.valueOf(v2_6))) {
            if (p6.length() != 0) {
                p4.G1(v1_2, v2_6, p6);
                return;
            } else {
                android.widget.Toast.makeText(p4, "内容不能为空", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(p4, "操作类型须为 1/2/3", 0).show();
            return;
        }
    }

    public static synthetic void o0(com.yunke.helper.ui.UiTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.UiTestActivity.D0(p0, p1);
        return;
    }

    private final void o1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_4 = new android.widget.EditText(this);
        v2_4.setHint("群名（默认 csyq43）");
        v2_4.setInputType(1);
        v2_4.setText(android.text.Editable$Factory.getInstance().newEditable("csyq43"));
        android.widget.EditText v3_4 = new android.widget.EditText(this);
        v3_4.setHint("操作类型：4拉人 5踢人（默认 4）");
        v3_4.setInputType(2);
        v3_4.setText(android.text.Editable$Factory.getInstance().newEditable("4"));
        android.widget.EditText v4_6 = new android.widget.EditText(this);
        v4_6.setHint("成员（逗号分隔，支持 标签:xxx / 姓名@公司 / 普通昵称）");
        v4_6.setInputType(1);
        v4_6.setText(android.text.Editable$Factory.getInstance().newEditable("韩涛@云客yunke,涛1024_云客,标签:群发"));
        String v1_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.EditText[] {v2_4, v3_4, v4_6})).iterator();
        while (v1_5.hasNext()) {
            v0_1.addView(((android.widget.EditText) v1_5.next()));
        }
        new android.app.AlertDialog$Builder(this).setTitle("微信群成员管理测试(42)").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.j7(v2_4, v3_4, this, v4_6)).setNegativeButton("取消", 0).show();
        return;
    }

    public static synthetic void p0(com.yunke.helper.ui.UiTestActivity p0, android.widget.EditText p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.EditText p4, android.content.DialogInterface p5, int p6)
    {
        com.yunke.helper.ui.UiTestActivity.l1(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static final void p1(android.widget.EditText p0, android.widget.EditText p1, com.yunke.helper.ui.UiTestActivity p2, android.widget.EditText p3, android.content.DialogInterface p4, int p5)
    {
        android.widget.Toast v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$groupInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$typeInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$membersInput");
        android.widget.Toast v0_8 = p0.getText();
        boolean v4_1 = 0;
        if (v0_8 == null) {
            v0_2 = 0;
        } else {
            android.widget.Toast v0_1 = v0_8.toString();
            if (v0_1 == null) {
            } else {
                v0_2 = kotlin.text.StringsKt.trim(v0_1).toString();
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        if (v0_2.length() == 0) {
            v0_2 = "csyq43";
        }
        int v1_6;
        int v1_1 = p1.getText();
        if (v1_1 == 0) {
            v1_6 = 4;
        } else {
            int v1_2 = v1_1.toString();
            if (v1_2 == 0) {
            } else {
                int v1_4 = kotlin.text.StringsKt.trim(v1_2).toString();
                if (v1_4 == 0) {
                } else {
                    int v1_5 = kotlin.text.StringsKt.toIntOrNull(v1_4);
                    if (v1_5 == 0) {
                    } else {
                        v1_6 = v1_5.intValue();
                    }
                }
            }
        }
        java.util.List v3_1 = p3.getText();
        if (v3_1 != null) {
            v4_1 = v3_1.toString();
        }
        java.util.List v3_2 = p2.Z0(v4_1);
        if (kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(4), Integer.valueOf(5)})).contains(Integer.valueOf(v1_6))) {
            if (!v3_2.isEmpty()) {
                p2.H1(v0_2, v1_6, v3_2);
                return;
            } else {
                android.widget.Toast.makeText(p2, "成员不能为空", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(p2, "操作类型须为 4/5", 0).show();
            return;
        }
    }

    public static final synthetic void q0(com.yunke.helper.ui.UiTestActivity p0)
    {
        p0.e1();
        return;
    }

    private final void q1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_4 = new android.widget.EditText(this);
        v2_4.setHint("群名（默认 csyq43）");
        v2_4.setInputType(1);
        v2_4.setText(android.text.Editable$Factory.getInstance().newEditable("csyq43"));
        android.widget.EditText v3_4 = new android.widget.EditText(this);
        v3_4.setHint("操作类型：1设置管理员 2解散群（默认 1）");
        v3_4.setInputType(2);
        v3_4.setText(android.text.Editable$Factory.getInstance().newEditable("1"));
        android.widget.EditText v4_6 = new android.widget.EditText(this);
        v4_6.setHint("管理员成员昵称（类型1用，默认 涛1024_云客）");
        v4_6.setInputType(1);
        v4_6.setText(android.text.Editable$Factory.getInstance().newEditable("涛1024_云客"));
        v0_1.addView(v2_4);
        v0_1.addView(v3_4);
        v0_1.addView(v4_6);
        new android.app.AlertDialog$Builder(this).setTitle("微信群设置测试(41)").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.a8(v2_4, v3_4, v4_6, this)).setNegativeButton("取消", 0).show();
        return;
    }

    private final void r0()
    {
        this.v0().m().observe(this, new com.yunke.helper.ui.UiTestActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.UiTestActivity$checkAppConfig$1.a));
        return;
    }

    private static final void r1(android.widget.EditText p3, android.widget.EditText p4, android.widget.EditText p5, com.yunke.helper.ui.UiTestActivity p6, android.content.DialogInterface p7, int p8)
    {
        android.app.AlertDialog$Builder v3_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$groupInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$typeInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$memberInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        android.app.AlertDialog$Builder v3_10 = p3.getText();
        if (v3_10 == null) {
            v3_8 = 0;
        } else {
            android.app.AlertDialog$Builder v3_7 = v3_10.toString();
            if (v3_7 == null) {
            } else {
                v3_8 = kotlin.text.StringsKt.trim(v3_7).toString();
            }
        }
        p8 = "";
        if (v3_8 == null) {
            v3_8 = "";
        }
        if (v3_8.length() == 0) {
            v3_8 = "csyq43";
        }
        String v4_7;
        String v4_2 = p4.getText();
        if (v4_2 == null) {
            v4_7 = 1;
        } else {
            String v4_3 = v4_2.toString();
            if (v4_3 == null) {
            } else {
                String v4_5 = kotlin.text.StringsKt.trim(v4_3).toString();
                if (v4_5 == null) {
                } else {
                    String v4_6 = kotlin.text.StringsKt.toIntOrNull(v4_5);
                    if (v4_6 == null) {
                    } else {
                        v4_7 = v4_6.intValue();
                    }
                }
            }
        }
        android.app.AlertDialog$Builder v5_3;
        android.app.AlertDialog$Builder v5_1 = p5.getText();
        if (v5_1 == null) {
            v5_3 = 0;
        } else {
            android.app.AlertDialog$Builder v5_2 = v5_1.toString();
            if (v5_2 == null) {
            } else {
                v5_3 = kotlin.text.StringsKt.trim(v5_2).toString();
            }
        }
        if (v5_3 != null) {
            p8 = v5_3;
        }
        if (kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(1), Integer.valueOf(2)})).contains(Integer.valueOf(v4_7))) {
            if ((v4_7 != 1) || (p8.length() != 0)) {
                if (v4_7 != 2) {
                    p6.I1(v3_8, v4_7, p8);
                    return;
                } else {
                    android.app.AlertDialog$Builder v5_12 = new android.app.AlertDialog$Builder(p6).setTitle("解散群不可逆");
                    com.yunke.helper.ui.c8 v0_4 = new StringBuilder();
                    v0_4.append("确认解散群「");
                    v0_4.append(v3_8);
                    v0_4.append("」？");
                    v5_12.setMessage(v0_4.toString()).setPositiveButton("解散", new com.yunke.helper.ui.c8(p6, v3_8, v4_7, p8)).setNegativeButton("取消", 0).show();
                    return;
                }
            } else {
                android.widget.Toast.makeText(p6, "设置管理员需填成员昵称", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(p6, "操作类型须为 1/2", 0).show();
            return;
        }
    }

    private final android.content.Intent s0(android.net.Uri p8)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setAction("android.intent.action.SEND");
        v0_1.addFlags(268435456);
        v0_1.addCategory("android.intent.category.DEFAULT");
        v0_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.tools.ShareImgUI"));
        v0_1.setAction("android.intent.action.SEND");
        v0_1.addCategory("android.intent.category.DEFAULT");
        v0_1.setType("*/*");
        v0_1.putExtra("android.intent.extra.STREAM", p8);
        v0_1.addFlags(268435456);
        v0_1.addFlags(1);
        java.util.Iterator v2_1 = this.getPackageManager().queryIntentActivities(v0_1, 65536);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "this\n                .ge…nager.MATCH_DEFAULT_ONLY)");
        java.util.Iterator v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            this.grantUriPermission(((android.content.pm.ResolveInfo) v2_2.next()).activityInfo.packageName, p8, 1);
        }
        return v0_1;
    }

    private static final void s1(com.yunke.helper.ui.UiTestActivity p0, String p1, int p2, String p3, android.content.DialogInterface p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$memberName");
        p0.I1(p1, p2, p3);
        return;
    }

    private final void t1()
    {
        android.app.AlertDialog$Builder v0_1 = new android.widget.LinearLayout(this);
        v0_1.setOrientation(1);
        v0_1.setPadding(48, 32, 48, 16);
        int v2_3 = new android.widget.EditText(this);
        v2_3.setHint("标签关键词,逗号/分号分隔(例:VIP客户,潜客)");
        v2_3.setInputType(1);
        v2_3.setText(android.text.Editable$Factory.getInstance().newEditable("测试,哈哈哈"));
        String v1_4 = new android.widget.EditText(this);
        v1_4.setHint("发送内容(可为空,空则只发媒体)");
        v1_4.setInputType(131073);
        v1_4.setMinLines(2);
        v1_4.setText(android.text.Editable$Factory.getInstance().newEditable("下午好"));
        android.widget.EditText v4_3 = new android.widget.EditText(this);
        v4_3.setHint("素材类型:1=文本 2=图片 3=视频(默认 1)");
        v4_3.setInputType(2);
        v4_3.setText(android.text.Editable$Factory.getInstance().newEditable("1"));
        v0_1.addView(v2_3);
        v0_1.addView(v1_4);
        v0_1.addView(v4_3);
        new android.app.AlertDialog$Builder(this).setTitle("群发助手测试参数").setView(v0_1).setPositiveButton("启动", new com.yunke.helper.ui.w7(v2_3, v1_4, v4_3, this)).setNegativeButton("取消", 0).show();
        return;
    }

    private static final void u1(android.widget.EditText p2, android.widget.EditText p3, android.widget.EditText p4, com.yunke.helper.ui.UiTestActivity p5, android.content.DialogInterface p6, int p7)
    {
        android.widget.Toast v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$tagInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$contentInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$typeInput");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        android.widget.Toast v2_6 = p2.getText();
        Integer v6_1 = 0;
        if (v2_6 == null) {
            v2_1 = 0;
        } else {
            v2_1 = v2_6.toString();
        }
        int v7_0 = "";
        if (v2_1 == null) {
            v2_1 = "";
        }
        int v3_2;
        android.widget.Toast v2_3 = kotlin.text.StringsKt.trim(v2_1).toString();
        int v3_1 = p3.getText();
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = v3_1.toString();
        }
        if (v3_2 != 0) {
            v7_0 = v3_2;
        }
        int v3_4 = kotlin.text.StringsKt.trim(v7_0).toString();
        Integer v4_1 = p4.getText();
        int v7_1 = 1;
        if (v4_1 != null) {
            Integer v4_2 = v4_1.toString();
            if (v4_2 != null) {
                Integer v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_2);
                if (v4_3 != null) {
                    int v0 = v4_3.intValue();
                    if ((1 <= v0) && (v0 < 4)) {
                        v6_1 = v4_3;
                    }
                    if (v6_1 != null) {
                        v7_1 = v6_1.intValue();
                    }
                }
            }
        }
        if (v2_3.length() != 0) {
            p5.J1(v2_3, v3_4, v7_1);
            return;
        } else {
            android.widget.Toast.makeText(p5, "标签不能为空", 0).show();
            return;
        }
    }

    private final void w0()
    {
        boolean v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            boolean v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if ((v0_2) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_2.g(), Boolean.TRUE))) {
                this.R1();
            }
        }
        return;
    }

    private static final void w1(java.util.ArrayList p8, com.yunke.helper.ui.UiTestActivity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "this$0");
        com.yunke.helper.task.TaskId.start(2);
        com.yunke.helper.task.data.k.M(2, p8, "message", 0, 1, "", 0);
        p9.finish();
        return;
    }

    private final String x0()
    {
        android.widget.Toast v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.Toast v0_2;
        android.widget.Toast v0_8 = v0_0.editXhsTokerSuccessId.getText();
        if (v0_8 == null) {
            v0_2 = 0;
        } else {
            android.widget.Toast v0_1 = v0_8.toString();
            if (v0_1 == null) {
            } else {
                v0_2 = kotlin.text.StringsKt.trim(v0_1).toString();
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        if (v0_2.length() != 0) {
            return v0_2;
        } else {
            android.widget.Toast.makeText(this, "请输入小红书号", 0).show();
            return 0;
        }
    }

    private static final void y0(com.yunke.helper.ui.UiTestActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_5 = com.yunke.login.l0.C().userId;
        if (v4_5 == null) {
            v4_5 = "";
        }
        if (v4_5.length() != 0) {
            android.content.ClipboardManager v0_1 = p3.getSystemService("clipboard");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((android.content.ClipboardManager) v0_1).setPrimaryClip(android.content.ClipData.newPlainText("userId", v4_5));
            android.widget.Toast.makeText(p3, "已复制到剪贴板", 0).show();
            return;
        } else {
            android.widget.Toast.makeText(p3, "用户ID为空", 0).show();
            return;
        }
    }

    private final void y1()
    {
        com.yunke.helper.script.CoroutineScriptExecutor v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.script.CoroutineScriptExecutor v0_8;
        com.yunke.helper.script.CoroutineScriptExecutor v0_11 = v0_0.editPromotionType.getText();
        if (v0_11 == null) {
            v0_8 = 0;
        } else {
            com.yunke.helper.script.CoroutineScriptExecutor v0_5 = v0_11.toString();
            if (v0_5 == null) {
            } else {
                v0_8 = kotlin.text.StringsKt.trim(v0_5).toString();
            }
        }
        com.yunke.helper.ui.UiTestActivity$startPromotionTest$1 v3_0 = "";
        if (v0_8 == null) {
            v0_8 = "";
        }
        String v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        String v4_4;
        String v4_2 = v4_0.editPromotionKeyword.getText();
        if (v4_2 == null) {
            v4_4 = 0;
        } else {
            String v4_3 = v4_2.toString();
            if (v4_3 == null) {
            } else {
                v4_4 = kotlin.text.StringsKt.trim(v4_3).toString();
            }
        }
        if (v4_4 == null) {
            v4_4 = "";
        }
        StringBuilder v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        String v1_4;
        String v1_2 = v5_0.editPromotionTitle.getText();
        if (v1_2 == null) {
            v1_4 = 0;
        } else {
            String v1_3 = v1_2.toString();
            if (v1_3 == null) {
            } else {
                v1_4 = kotlin.text.StringsKt.trim(v1_3).toString();
            }
        }
        if (v1_4 != null) {
            v3_0 = v1_4;
        }
        if (kotlin.collections.CollectionsKt.listOf(new String[] {"0", "1", "2", "3"})).contains(v0_8)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, "0")) {
                if (v4_4.length() != 0) {
                    String v1_13 = new com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity();
                    v1_13.setPromotionType(v0_8);
                    v1_13.setPromotionKeyword(v4_4);
                    v1_13.setPromotionTitle(v3_0);
                    v1_13.setNoPermissionAction("1");
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("视频推广测试启动：type=");
                    v5_4.append(v0_8);
                    v5_4.append(", keyword=");
                    v5_4.append(v4_4);
                    v5_4.append(", title=");
                    v5_4.append(v3_0);
                    com.yunke.util.j.a("UiTestActivity", v5_4.toString());
                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.UiTestActivity$startPromotionTest$1(v1_13, 0), "视频推广测试");
                    return;
                } else {
                    android.widget.Toast.makeText(this, "请输入推广搜索词", 0).show();
                    return;
                }
            } else {
                android.widget.Toast.makeText(this, "0 不添加推广，无需测试", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "推广类型须为 0/1/2/3", 0).show();
            return;
        }
    }

    private static final void z0(com.yunke.helper.ui.UiTestActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivity(new android.content.Intent(p1, com.yunke.helper.ui.SocialMediaScriptTestActivity));
        return;
    }

    private final void z1()
    {
        return;
    }

    public final void D1()
    {
        if (com.yunke.helper.task.m4.V4(this)) {
            java.util.ArrayList v2_1 = new java.util.ArrayList();
            Thread v0_4 = new com.yunke.common.net.entity.AddFriendItemEntity();
            v0_4.setFriendKey("17612256497");
            v2_1.add(v0_4);
            com.yunke.helper.task.data.a.X(123, v2_1, 0, "", 0, 0);
            new Thread(new com.yunke.helper.ui.x7()).start();
        }
        return;
    }

    public final android.net.Uri U0(android.content.Context p4, java.io.File p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageFile");
        android.content.ContentValues v0_3 = new android.content.ContentValues();
        v0_3.put("_display_name", p5.getName());
        v0_3.put("mime_type", "image/png");
        v0_3.put("_data", p5.getAbsolutePath());
        return p4.getContentResolver().insert(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, v0_3);
    }

    public final android.net.Uri V0(android.content.Context p5, java.io.File p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "videoFile");
        Throwable v0_6 = new android.content.ContentValues();
        v0_6.put("_display_name", p6.getName());
        v0_6.put("mime_type", "video/mp4");
        v0_6.put("relative_path", "Movies/WeiXiaoZhu");
        Throwable v0_2 = p5.getContentResolver().insert(android.provider.MediaStore$Video$Media.EXTERNAL_CONTENT_URI, v0_6);
        if (v0_2 != null) {
            java.io.OutputStream v5_2 = p5.getContentResolver().openOutputStream(v0_2);
            if (v5_2 != null) {
                try {
                    java.io.FileInputStream v1_4 = new java.io.FileInputStream(p6);
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "outputStream");
                        kotlin.io.ByteStreamsKt.copyTo$default(v1_4, v5_2, 0, 2, 0);
                    } catch (Throwable v6_3) {
                        try {
                            throw v6_3;
                        } catch (Throwable v0_3) {
                            kotlin.io.CloseableKt.closeFinally(v1_4, v6_3);
                            throw v0_3;
                        }
                    }
                    kotlin.io.CloseableKt.closeFinally(v1_4, 0);
                    kotlin.io.CloseableKt.closeFinally(v5_2, 0);
                    return v0_2;
                } catch (Throwable v6_4) {
                    try {
                        throw v6_4;
                    } catch (Throwable v0_5) {
                        kotlin.io.CloseableKt.closeFinally(v5_2, v6_4);
                        throw v0_5;
                    }
                }
            }
        }
        return v0_2;
    }

    public final void W0(android.content.Context p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.setAction("android.intent.action.MAIN");
        v0_2.putExtra("nofification_type", "new_msg_nofification");
        v0_2.putExtra("Contact_User", p5);
        v0_2.putExtra("Main_User", p6);
        v0_2.putExtra("biz_chat_from_scene", 4);
        android.content.ComponentName v5_4 = new android.os.Bundle();
        v5_4.putInt("Chat_Mode", 1);
        v5_4.putInt("chat_from_scene", 1);
        v0_2.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
        p4.startActivity(v0_2);
        return;
    }

    public final String Y0(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "raw");
        kotlin.sequences.Sequence v1_0 = kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.trim(p11).toString(), "["), "]");
        int v2_0 = new char[1];
        v2_0[0] = 44;
        return kotlin.sequences.SequencesKt.joinToString$default(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.text.StringsKt.splitToSequence$default(v1_0, v2_0, 0, 0, 6, 0), com.yunke.helper.ui.UiTestActivity$parseListString$1.a), com.yunke.helper.ui.UiTestActivity$parseListString$2.a), 0, 0, 0, 0, 0, com.yunke.helper.ui.UiTestActivity$parseListString$3.a, 31, 0);
    }

    public final void d1(android.content.Context p4, android.net.Uri p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fileUri");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mimeType");
        android.content.Intent v0_4 = new android.content.Intent("android.intent.action.SEND");
        v0_4.setType(p6);
        v0_4.putExtra("android.intent.extra.STREAM", p5);
        v0_4.addFlags(1);
        java.util.Iterator v5_3 = p4.getPackageManager().queryIntentActivities(v0_4, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "packageManager.queryIntentActivities(intent, 0)");
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            android.content.pm.ResolveInfo v6_5 = v5_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((android.content.pm.ResolveInfo) v6_5).activityInfo.packageName, "com.tencent.mm")) {
            }
            if (((android.content.pm.ResolveInfo) v6_5) != null) {
                v0_4.setPackage("com.tencent.mm");
                p4.startActivity(v0_4);
            }
            return;
        }
        v6_5 = 0;
    }

    protected void initView()
    {
        android.widget.Button v1_51 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_51, "window.decorView");
        v1_51.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(17170445));
        android.widget.Button v1_17 = com.yunke.login.l0.C().userId;
        if (v1_17 == null) {
            v1_17 = "";
        }
        com.yunke.helper.ui.m7 v2_22 = this.a;
        if (v2_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_22 = 0;
        }
        if (v1_17.length() == 0) {
            v1_17 = "（未登录）";
        }
        v2_22.tvUserId.setText(v1_17);
        android.widget.Button v1_49 = this.a;
        if (v1_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_49 = 0;
        }
        v1_49.btnCopyUserId.setOnClickListener(new com.yunke.helper.ui.e8(this));
        android.widget.Button v1_52 = this.a;
        if (v1_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_52 = 0;
        }
        v1_52.layoutFirst.tvFirstTitle.setText("是否通过wxid搜索");
        android.widget.Button v1_55 = this.a;
        if (v1_55 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_55 = 0;
        }
        int v5_0 = 1;
        v1_55.layoutFirst.swFirstBtn.setChecked(com.yunke.common.utils.b0.b("key_wxid_search", 1));
        android.widget.Button v1_58 = this.a;
        if (v1_58 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_58 = 0;
        }
        v1_58.edit.setText("zhangboyang / VAvZJKIQYemEYLpn");
        android.widget.Button v1_60 = this.a;
        if (v1_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_60 = 0;
        }
        v1_60.btn.setOnClickListener(new com.yunke.helper.ui.k7(this));
        android.widget.Button v1_62 = this.a;
        if (v1_62 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_62 = 0;
        }
        v1_62.btn2.setOnClickListener(new com.yunke.helper.ui.n7(this));
        android.widget.Button v1_64 = this.a;
        if (v1_64 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_64 = 0;
        }
        v1_64.btn3.setOnClickListener(new com.yunke.helper.ui.o7(this));
        android.widget.Button v1_66 = this.a;
        if (v1_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_66 = 0;
        }
        v1_66.btnXhsPrivateMsgTest.setOnClickListener(new com.yunke.helper.ui.p7(this));
        android.widget.Button v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.btnXhsTokerSuccessAdd.setOnClickListener(new com.yunke.helper.ui.q7(this));
        android.widget.Button v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.btnXhsTokerSuccessRemove.setOnClickListener(new com.yunke.helper.ui.r7(this));
        android.widget.Button v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.btn4.setOnClickListener(new com.yunke.helper.ui.s7(this));
        android.widget.Button v1_7 = this.a;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_7 = 0;
        }
        v1_7.btnSocialMediaScript.setOnClickListener(new com.yunke.helper.ui.t7(this));
        android.widget.Button v1_9 = this.a;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_9 = 0;
        }
        v1_9.btn5.setOnClickListener(new com.yunke.helper.ui.v7(this));
        android.widget.Button v1_11 = this.a;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        v1_11.btnAiTaskTest.setOnClickListener(new com.yunke.helper.ui.z6(this));
        android.widget.Button v1_15 = com.yunke.repository.db.AppDB.Companion.get(this).getCrashLogUploadDao();
        com.yunke.helper.ui.m7 v2_14 = com.yunke.common.utils.e.r();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "getToday()");
        com.yunke.helper.ui.m7 v2_15 = v1_15.getAllByDayKey(v2_14);
        if (v2_15 != null) {
            int v11_0 = this.a;
            if (v11_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v11_0 = 0;
            }
            com.yunke.helper.ui.m7 v2_17;
            int v11_1 = v11_0.tody;
            int v12_0 = v2_15.getErrorCount();
            int v13 = v2_15.getCrashCount();
            int v14 = v2_15.getScriptErrorCount();
            if (v2_15.getUploadStatus() != 2) {
                v2_17 = 0;
            } else {
                v2_17 = 1;
            }
            StringBuilder v15_1 = new StringBuilder();
            v15_1.append("今日记录错误信息 ");
            v15_1.append(v12_0);
            v15_1.append(" 次，其中崩溃 ");
            v15_1.append(v13);
            v15_1.append(" 次，脚本中断 ");
            v15_1.append(v14);
            v15_1.append(" 次，当前是否上传：");
            v15_1.append(v2_17);
            v11_1.setText(v15_1.toString());
        }
        com.yunke.helper.ui.m7 v2_19 = com.yunke.common.utils.e.s();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_19, "getYestoday()");
        android.widget.Button v1_18 = v1_15.getAllByDayKey(v2_19);
        if (v1_18 != null) {
            com.yunke.helper.ui.m7 v2_20 = this.a;
            if (v2_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_20 = 0;
            }
            com.yunke.helper.ui.m7 v2_21 = v2_20.tody;
            com.yunke.helper.ui.databinding.ActivityTestUiBinding v3_3 = v1_18.getErrorCount();
            int v11_2 = v1_18.getCrashCount();
            int v12_1 = v1_18.getScriptErrorCount();
            if (v1_18.getUploadStatus() != 2) {
                v5_0 = 0;
            }
            android.widget.Button v1_22 = new StringBuilder();
            v1_22.append("昨日记录错误信息 ");
            v1_22.append(v3_3);
            v1_22.append(" 次，其中崩溃 ");
            v1_22.append(v11_2);
            v1_22.append(" 次，脚本中断 ");
            v1_22.append(v12_1);
            v1_22.append(" 次，当前是否上传：");
            v1_22.append(v5_0);
            v2_21.setText(v1_22.toString());
        }
        void v0_1 = this.r0();
        android.widget.Button v1_24 = v0_1.a;
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_24 = 0;
        }
        v1_24.layoutFirst.swFirstBtn.u(new com.yunke.helper.ui.UiTestActivity$initView$15());
        android.widget.Button v1_27 = v0_1.a;
        if (v1_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_27 = 0;
        }
        v1_27.btnWechatMassTextingTest.setOnClickListener(new com.yunke.helper.ui.a7(v0_1));
        android.widget.Button v1_29 = v0_1.a;
        if (v1_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_29 = 0;
        }
        v1_29.btnTiktokBrowseVideoTest.setOnClickListener(new com.yunke.helper.ui.b7(v0_1));
        android.widget.Button v1_31 = v0_1.a;
        if (v1_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_31 = 0;
        }
        v1_31.btnNetworkTest.setOnClickListener(new com.yunke.helper.ui.c7(v0_1));
        android.widget.Button v1_33 = v0_1.a;
        if (v1_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_33 = 0;
        }
        v1_33.btnBiliLinkTest.setOnClickListener(new com.yunke.helper.ui.d7(v0_1));
        android.widget.Button v1_35 = v0_1.a;
        if (v1_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_35 = 0;
        }
        v1_35.btnTaskStopTest.setOnClickListener(new com.yunke.helper.ui.e7(v0_1));
        android.widget.Button v1_37 = v0_1.a;
        if (v1_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_37 = 0;
        }
        v1_37.btnPromotionTest.setOnClickListener(new com.yunke.helper.ui.f7(v0_1));
        android.widget.Button v1_39 = v0_1.a;
        if (v1_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_39 = 0;
        }
        v1_39.btnTiktokSelectPublishTest.setOnClickListener(new com.yunke.helper.ui.g7(v0_1));
        android.widget.Button v1_41 = v0_1.a;
        if (v1_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_41 = 0;
        }
        v1_41.btnWechatGroupInfoChangeTest.setOnClickListener(new com.yunke.helper.ui.h7(v0_1));
        android.widget.Button v1_43 = v0_1.a;
        if (v1_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_43 = 0;
        }
        v1_43.btnWechatGroupSettingTest.setOnClickListener(new com.yunke.helper.ui.i7(v0_1));
        android.widget.Button v1_45 = v0_1.a;
        if (v1_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_45 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityTestUiBinding v3_4;
        v1_45.btnWechatGroupAddTest.setOnClickListener(new com.yunke.helper.ui.l7(v0_1));
        android.widget.Button v1_47 = v0_1.a;
        if (v1_47 != null) {
            v3_4 = v1_47;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.btnWechatGroupMemberTest.setOnClickListener(new com.yunke.helper.ui.m7(v0_1));
        return;
    }

    public void onClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTestUiBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this@UiTestActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final java.util.ArrayList t0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v1_5 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_5.setFriendKey("hanhai010");
        v0_1.add(v1_5);
        com.yunke.common.net.entity.AddFriendItemEntity v1_7 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_7.setFriendKey("Changyixin66");
        v0_1.add(v1_7);
        com.yunke.common.net.entity.AddFriendItemEntity v1_1 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_1.setFriendKey("17612256497");
        v0_1.add(v1_1);
        com.yunke.common.net.entity.AddFriendItemEntity v1_3 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_3.setFriendKey("13811916497");
        v0_1.add(v1_3);
        return v0_1;
    }

    public final android.net.Uri u0(android.content.Context p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "filePath");
        StringBuilder v1_7 = new java.io.File(p5);
        if (v1_7.exists()) {
            if (v1_7.canRead()) {
                String v5_1 = p4.getPackageName();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append(v5_1);
                v2_2.append(".fileProvider");
                return androidx.core.content.FileProvider.getUriForFile(p4, v2_2.toString(), v1_7);
            } else {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("getFileUri: 文件不可读: ");
                v1_1.append(p5);
                com.yunke.util.LogUtils.a.c(v1_1.toString());
                return 0;
            }
        } else {
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("getFileUri: 文件不存在: ");
            v1_3.append(p5);
            com.yunke.util.LogUtils.a.c(v1_3.toString());
            return 0;
        }
    }

    public final com.yunke.helper.ui.home.viewmodel.MainViewModel v0()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainViewModel) this.b.getValue());
    }

    public final void v1()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add("13611275438");
        v0_1.add("13843898769");
        v0_1.add("15825361254");
        com.yunke.helper.a0.n().B(this, new com.yunke.helper.ui.y7(v0_1, this));
        return;
    }

    public final void x1()
    {
        boolean v1_1 = new java.util.ArrayList();
        com.yunke.helper.ui.UiTestActivity v0_2 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v0_2.setFriendKey("17612256497");
        v1_1.add(v0_2);
        com.yunke.helper.ui.UiTestActivity v0_4 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v0_4.setFriendKey("15701056497");
        v1_1.add(v0_4);
        if (com.yunke.helper.task.m4.m4(this, v1_1, "1", 0, 1, 0)) {
            this.finish();
        }
        return;
    }
}
