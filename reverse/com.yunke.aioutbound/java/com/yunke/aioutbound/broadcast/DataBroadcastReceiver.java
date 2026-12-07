package com.yunke.aioutbound.broadcast;
public final class DataBroadcastReceiver extends android.content.BroadcastReceiver {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    public DataBroadcastReceiver()
    {
        this.a = "com.yunke.aioutbound.outCall.end";
        this.b = "com.yunke.aioutbound.outCall.deleteCustomer";
        this.c = "com.yunke.aioutbound.outCall.addCustomer";
        this.d = "com.yunke.aioutbound.outCall.call";
        this.e = "com.yunke.aioutbound.call.out.task";
        this.f = "com.yunke.aioutbound.addwechattask.finish";
        this.g = "com.yunke.aioutbound.execute.task";
        this.h = "com.yunke.aioutbound.call.kaxincall";
        this.i = "com.yunke.enterprisep.logout";
        this.j = "ai_call_out_send_pc_create_task";
        return;
    }

    public final void onReceive(android.content.Context p9, android.content.Intent p10)
    {
        String v4_1;
        String v1_1 = this.j;
        if (p10 == null) {
            v4_1 = 0;
        } else {
            v4_1 = p10.getAction();
        }
        String v4_0;
        ec4.w("来自工作台的广播 ", v4_1, "DataBroadcastReceiver");
        if (p10 == null) {
            v4_0 = 0;
        } else {
            v4_0 = p10.getAction();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.a)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.d)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.e)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.c)) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.f)) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.g)) {
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.h)) && (kotlin.jvm.internal.Intrinsics.areEqual(v4_0, this.i))) {
                                        q40.H(6, "action_exit_app", 0, 0);
                                    }
                                } else {
                                    q40.H(6, "action_execute_task", 0, 0);
                                    return;
                                }
                            } else {
                                q40.H(6, "action_add_wechat_task_finish", 0, 0);
                                return;
                            }
                        } else {
                            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_broadcast_add_customer").postLiveData(Boolean.TRUE);
                            return;
                        }
                    } else {
                        String v8_26 = p10.getStringExtra("ai_call_task");
                        ec4.w("收到拨打任务-taskJson=", v8_26, "DataBroadcastReceiver");
                        if (com.yunke.lib_common.util.GSonUtil.fromJson(v8_26, ym3) != null) {
                            String v8_28 = new ClassCastException;
                            v8_28();
                            throw v8_28;
                        } else {
                            String v8_30 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                            if (v8_30 != null) {
                                String v10_15 = new android.content.Intent();
                                v10_15.setAction("action_ai_task");
                                v10_15.putExtra("taskId", "null");
                                v10_15.putExtra("name", "null");
                                v10_15.putExtra("title", "null");
                                v10_15.setClass(v8_30, com.yunke.lib_call.service.CallingService);
                                v8_30.startForegroundService(v10_15);
                            }
                            String v8_31 = kotlin.jvm.internal.Intrinsics.areEqual(0, v1_1);
                            StringBuilder v9_2 = new StringBuilder("收到拨打任务  判断是否是定时任务 ");
                            v9_2.append(v8_31);
                            v9_2.append("  pushType=null");
                            com.yunke.lib_common.util.LogUtil.w("DataBroadcastReceiver", v9_2.toString());
                            if (kotlin.jvm.internal.Intrinsics.areEqual(0, v1_1)) {
                                com.yunke.lib_common.util.LogUtil.w("DataBroadcastReceiver", "[创建任务推送] 本机空闲 → 立即刷新定时任务列表");
                                wy3.X("收到广播下发定时任务");
                            }
                            String v8_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        }
                        StringBuilder v9_3 = kotlin.Result.exceptionOrNull-impl(v8_6);
                        if (v9_3 != null) {
                            new StringBuilder("解析任务失败 可能是混淆问题导致的  ").append(v9_3);
                            if (!y35.d) {
                                br2.j("Do you forget to initialize XLog?");
                                return;
                            } else {
                                StringBuilder v9_5 = y35.a;
                                ((ue2) v9_5.b).getClass();
                                v9_5.N(5, "DataBroadcastReceiver");
                            }
                        }
                        if (kotlin.Result.isSuccess-impl(v8_6)) {
                            String v8_10 = ((kotlin.Unit) v8_6);
                            StringBuilder v9_8 = new StringBuilder("解析任务成功 taskBean=");
                            v9_8.append(v8_10);
                            com.yunke.lib_common.util.LogUtil.w("DataBroadcastReceiver", v9_8.toString());
                        }
                    }
                } else {
                    String v8_13 = p10.getStringExtra("customerName");
                    StringBuilder v9_10 = p10.getStringExtra("callPhone");
                    String v10_8 = new StringBuilder("收到广播 拨打电话 callPhone=");
                    v10_8.append(v9_10);
                    v10_8.append("  customerName=");
                    v10_8.append(v8_13);
                    com.yunke.lib_common.util.LogUtil.w("DataBroadcastReceiver", v10_8.toString());
                    qq0.r("收到广播 拨打电话 callPhone=", v9_10, "DataBroadcastReceiver");
                    return;
                }
            } else {
                String v8_16 = p10.getStringExtra("id");
                if (v8_16 == null) {
                    v8_16 = "";
                }
                com.yunke.lib_common.util.LogUtil.w("DataBroadcastReceiver", "收到广播 删除客户 id=".concat(v8_16));
                StringBuilder v9_13 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
                v9_13.with("event_broadcast_delete_customer").postLiveData(v8_16);
                v9_13.with("event_broadcast_add_customer").postLiveData(Boolean.TRUE);
                return;
            }
        }
        return;
    }
}
