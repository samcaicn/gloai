package com.yunke.helper.service;
public final class BackgroundService extends android.app.IntentService {
    public static final int a;

    static BackgroundService()
    {
        return;
    }

    public BackgroundService()
    {
        super(com.yunke.helper.service.BackgroundService.getName());
        return;
    }

    private final void c()
    {
        com.yunke.common.net.d.witchNewWxz().a0(new com.yunke.common.net.request.TypeIntBody().setType(1)).enqueue(new com.yunke.helper.service.BackgroundService$fetchNewMenu$1());
        return;
    }

    private final void d(int p6, String p7)
    {
        retrofit2.Call v0_1 = new StringBuilder();
        v0_1.append("--BackgroundService----getWindowFunctionList--type=");
        v0_1.append(p6);
        v0_1.append("---newKey--");
        v0_1.append(p7);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.common.net.d.witchNewWxz().M0(new com.yunke.common.net.request.FunctionListBody(p6, 1, 100, 0)).enqueue(new com.yunke.helper.service.BackgroundService$fetchWindowFunctionList$1(p6, p7));
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        String v0_8 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getWindowsReplyEntity();
        com.yunke.util.j.c("BackgroundService", "----checkWindowNotificationReply----");
        if (v0_8 != null) {
            com.yunke.util.j.c("BackgroundService", "----对比两个是否一样----");
            if ((v0_8.getCustomReply() != null) && (p8.getCustomReply() != null)) {
                com.yunke.util.j.c("BackgroundService", "----公司ID一样，只是修改了里面的内容，直接更新配置----");
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_8.getCustomReply().getId(), p8.getCustomReply().getId())) {
                    com.yunke.common.utils.b0.s("key_window_notification_reply", com.yunke.util.GsonUtils.a.d(p8));
                    return;
                }
            }
        }
        com.yunke.util.j.c("BackgroundService", "----新打开，删除，更换，都需要删除现有的然后更新配置----");
        com.yunke.helper.ui.notificationAuto.PendingReplySync.a.b();
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.service.BackgroundService$a(this, p8, 0), 3, 0);
        return;
    }

    public final Object b(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.service.BackgroundService$b(this, 0), p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final void e(int p2)
    {
        switch (p2) {
            case 1:
                this.c();
                return;
            case 2:
                this.d(2, "key_new_window_main_menu");
                return;
            case 3:
                this.d(3, "key_new_window_chat_menu");
                return;
            case 4:
                this.d(4, "key_new_window_group_chat_menu");
                return;
            case 5:
            case 6:
            default:
                return;
            case 7:
                this.d(7, "key_new_window_chat_menu_qiwei");
                return;
            case 8:
                this.d(8, "key_new_window_group_chat_menu_qiwei");
                return;
            case 9:
                this.d(9, "key_new_window_chat_menu_douyin");
                return;
            case 10:
                this.d(10, "key_new_window_chat_menu_xhs");
                return;
        }
    }

    public final void f()
    {
        boolean v3_0 = com.yunke.common.utils.b0.f("key_frequency_switch", 0);
        if ((v3_0 <= 0) || (!com.blankj.utilcode.util.p1.J0(v3_0))) {
            com.yunke.common.utils.b0.r("key_frequency_switch", 0);
            com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.service.BackgroundService$getFunctionalFrequency$1(this));
            return;
        } else {
            com.yunke.util.j.c("BackgroundService", "---这个人是激进模式，并且今天已经获取过了");
            return;
        }
    }

    public final void g(boolean p3)
    {
        retrofit2.Call v0_1 = new StringBuilder();
        v0_1.append("---getWindowNotificationReply---update--");
        v0_1.append(p3);
        com.yunke.util.j.c("BackgroundService", v0_1.toString());
        com.yunke.common.net.d.witchNewWxz().a3("4").enqueue(new com.yunke.helper.service.BackgroundService$getWindowNotificationReply$1(p3, this));
        return;
    }

    public final void h(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.util.j.c("BackgroundService", "----updatePendingReply----");
        com.yunke.common.net.d.witchNewWxz().I0(p3).enqueue(new com.yunke.helper.service.BackgroundService$updatePendingReply$1());
        return;
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        if (p4 != 0) {
            String v0_1 = p4.getStringExtra("type");
            if (v0_1 != null) {
                String v1_4 = new StringBuilder();
                v1_4.append("type: ");
                v1_4.append(v0_1);
                com.yunke.util.j.c("BackgroundService", v1_4.toString());
                switch (v0_1.hashCode()) {
                    case -2088739350:
                        if (v0_1.equals("wxz_update_company_frequency")) {
                            this.f();
                        }
                        break;
                    case -1071384975:
                        if (v0_1.equals("wxz_func_config_update")) {
                            this.e(p4.getIntExtra("functionType", 0));
                            return;
                        }
                    case -77912950:
                        if (v0_1.equals("wxz_update_auto_reply")) {
                            this.g(1);
                            return;
                        }
                    case 1489692485:
                        if (v0_1.equals("window_notification_reply")) {
                            this.g(0);
                            return;
                        }
                    default:
                }
            }
        }
        return;
    }
}
