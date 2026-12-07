package com.yunke.helper.newScript.wechat;
public final class WechatGroupMemberManagementScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int j = 8;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private final java.util.List h;
    private boolean i;

    static WechatGroupMemberManagementScript()
    {
        return;
    }

    public WechatGroupMemberManagementScript(com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        this.e = p2;
        this.f = p3;
        this.g = "微信群成员管理任务";
        this.h = new java.util.ArrayList();
        return;
    }

    public synthetic WechatGroupMemberManagementScript(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.e0(p1, p2);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.g0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    public static final synthetic boolean S(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0)
    {
        return p0.i;
    }

    public static final synthetic java.util.List T(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.common.net.entity.TaskEntity U(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0)
    {
        return p0.e;
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic com.yunke.common.net.request.GroupOperateLogsBody W(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupFriendsEntity p1, String p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    public static final synthetic void Y(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p0(p1, p2);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r0(p1, p2, p3);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t0(p1, p2);
    }

    public static final synthetic void d0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, boolean p1)
    {
        p0.i = p1;
        return;
    }

    private final Object e0(com.yunke.common.net.entity.GroupSettingEntity p15, kotlin.coroutines.Continuation p16)
    {
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_1;
        if (!(p16 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a)) {
            v1_1 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a(this, p16);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a) p16);
            java.util.List v2_8 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a) p16).c;
            if ((v2_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a) p16).c = (v2_8 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$a v12 = v1_1;
        Object v0_1 = v12.a;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_2 = v12.c;
        if (v2_2 == null) {
            Object v0_9;
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备拉人进群，请勿操作屏幕");
            Object v0_7 = p15.getMembers();
            if (v0_7 == null) {
                v0_9 = new java.util.ArrayList();
            } else {
                java.util.List v2_5 = new java.util.ArrayList();
                Object v0_8 = v0_7.iterator();
                while (v0_8.hasNext()) {
                    int v4_1 = v0_8.next();
                    int v5_2 = ((com.yunke.common.net.entity.GroupFriendsEntity) v4_1);
                    if ((v5_2.getType() == 6) || (v5_2.getType() == 4)) {
                        int v5_3 = v5_2.getNickname();
                        if ((v5_3 != 0) && (v5_3.length() != 0)) {
                            v2_5.add(v4_1);
                        }
                    }
                    if (((Boolean) v0_1).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("拉人进群完成");
                    }
                    return kotlin.Unit.INSTANCE;
                }
                v0_9 = kotlin.collections.CollectionsKt.toMutableList(v2_5);
                if (v0_9 == null) {
                }
            }
            Object v0_13;
            int v4_3 = v0_9;
            Object v0_11 = p15.getMembers();
            if (v0_11 == null) {
                v0_13 = new java.util.ArrayList();
            } else {
                java.util.List v2_7 = new java.util.ArrayList();
                Object v0_12 = v0_11.iterator();
                while (v0_12.hasNext()) {
                    int v5_0 = v0_12.next();
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b v6_1 = ((com.yunke.common.net.entity.GroupFriendsEntity) v5_0);
                    if ((v6_1.getType() == 3) || (v6_1.getType() == 5)) {
                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b v6_2 = v6_1.getNickname();
                        if ((v6_2 != null) && (v6_2.length() != 0)) {
                            v2_7.add(v5_0);
                        }
                    }
                }
                v0_13 = kotlin.collections.CollectionsKt.toMutableList(v2_7);
                if (v0_13 == null) {
                }
            }
            int v5_6 = v0_13;
            if ((!v4_3.isEmpty()) || (!v5_6.isEmpty())) {
                int v11;
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b v6_7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(p15.getCreateCount());
                if (v6_7.intValue() <= 1) {
                    v11 = 0;
                } else {
                    v11 = v6_7;
                }
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b v6_9 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b(this, 0);
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$c v7_6 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$c(this, p15, 0);
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$f v10_0 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$d(this, 0);
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$e v9_3 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$e(this, p15, 0);
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$d v13 = v10_0;
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$f v10_2 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$f(this, p15, 0);
                v12.c = 1;
                v0_1 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.h(p15, v4_3, v5_6, v6_9, v7_6, v13, v9_3, v10_2, v11, v12);
                if (v0_1 == v1_3) {
                    return v1_3;
                }
            } else {
                this.h.add(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(this, p15, 3, 0, 4, 0));
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
    }

    private final Object f0(kotlin.coroutines.Continuation p5)
    {
        try {
            com.yunke.helper.script.util.WechatScriptUtil.a.h0();
        } catch (Object v0_4) {
            String v1 = this.v();
            Object v0_5 = v0_4.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("---backToHomeQuiet---");
            v2_1.append(v0_5);
            com.yunke.util.j.c(v1, v2_1.toString());
        }
        kotlin.Unit v5_1 = kotlinx.coroutines.DelayKt.delay(1000, p5);
        if (v5_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v5_1;
        }
    }

    private final Object g0(com.yunke.common.net.entity.GroupSettingEntity p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$l)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$l(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$l) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$l) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$l) p7).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            StringBuilder v7_2 = p6.getOperateType();
            if (v7_2 == 4) {
                v0_2.c = 1;
                if (this.e0(p6, v0_2) != v1_1) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            } else {
                if (v7_2 == 5) {
                    v0_2.c = 2;
                    if (this.p0(p6, v0_2) != v1_1) {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                } else {
                    Object v6_3 = p6.getOperateType();
                    StringBuilder v7_4 = new StringBuilder();
                    v7_4.append("未支持的operateType=");
                    v7_4.append(v6_3);
                    this.x(v7_4.toString());
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            }
            return v1_1;
        } else {
            if ((v2_0 != 1) && (v2_0 != 2)) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object h0(com.yunke.common.net.entity.GroupSettingEntity p11, kotlin.coroutines.Continuation p12)
    {
        Exception v0_6;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$m)) {
            v0_6 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$m(this, p12);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$m) p12);
            String v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$m) p12).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$m) p12).f = (v1_5 - -2147483648);
            }
        }
        com.yunke.common.net.entity.GroupSettingEntity v11_1;
        int v12_1;
        int v12_2 = v0_6.d;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v2_3 = v0_6.f;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v12_2);
            if (!this.h.isEmpty()) {
                com.yunke.common.net.entity.GroupSettingEntity v5;
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v4_1;
                v12_1 = new java.util.ArrayList();
                if (((com.yunke.common.net.request.GroupOperateLogsBody) this.h.get(0)).getOperateObjectType() != 1) {
                    v4_1 = this;
                    v5 = p11;
                    v12_1.add(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(this, p11, 0, 0, 6, 0));
                } else {
                    v12_1.add(this.h.remove(0));
                    v4_1 = this;
                    v5 = p11;
                }
                v12_1.addAll(v4_1.h);
                v4_1.h.clear();
                try {
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v2_12 = new com.yunke.common.net.request.TaskCompleteBody();
                    v2_12.setTaskKey(v4_1.e.getTaskKey());
                    v2_12.setDoStatus(2);
                    v2_12.setUserId(com.yunke.login.l0.C().userId);
                    v2_12.setGroupOperateLogs(v12_1);
                    v0_6.a = v4_1;
                    v0_6.b = v5;
                    v0_6.c = v12_1;
                    v0_6.f = 1;
                } catch (Exception v0_7) {
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v2_13 = v4_1;
                    v11_1 = v5;
                    String v1_1 = v2_13.v();
                    Exception v0_1 = v0_7.getMessage();
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v2_1 = new StringBuilder();
                    v2_1.append("---flushMemberLogs上报异常---");
                    v2_1.append(v0_1);
                    com.yunke.util.j.c(v1_1, v2_1.toString());
                }
                if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v2_12, v0_6) != v1_4) {
                    v11_1 = v5;
                } else {
                    return v1_4;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                com.yunke.common.net.entity.GroupSettingEntity v11_15 = ((java.util.List) v0_6.c);
                String v1_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_6.b);
                v2_13 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v0_6.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v12_2);
                    v12_1 = v11_15;
                    v11_1 = v1_7;
                } catch (Exception v0_7) {
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v4 = this;
                    v12_1 = v11_1;
                    v11_1 = v1_7;
                }
            }
        }
        Exception v0_4 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.entity.GroupSettingEntity v11_2 = v11_1.getNickname();
        int v12_3 = v12_1.size();
        String v1_3 = new StringBuilder();
        v1_3.append("---群成员管理批次增量上报---group=");
        v1_3.append(v11_2);
        v1_3.append(" logs=");
        v1_3.append(v12_3);
        com.yunke.util.j.c(v0_4, v1_3.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody i0(com.yunke.common.net.entity.GroupSettingEntity p3, int p4, int p5)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(1);
        v0_1.setObjectId(Integer.valueOf(p3.getId()));
        v0_1.setCreateGroupStatus(1);
        v0_1.setAddMemberStatus(p4);
        v0_1.setRemoveMemberStatus(p5);
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody j0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p1, com.yunke.common.net.entity.GroupSettingEntity p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        return p1.i0(p2, p3, p4);
    }

    private final Object k0(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.core.StepResult$Success v5_5 = this.e.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "taskEntity.taskKey");
        if (v5_5.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v5_1 = this.e.getGroups();
            if ((v5_1 != null) && (!v5_1.isEmpty())) {
                int v1_1;
                com.yunke.helper.newScript.core.StepResult$Success v5_4 = this.e.getTaskKey();
                int v0_2 = this.e.getGroups().size();
                int v1_0 = this.f;
                if (v1_0 == 0) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_0.getName();
                }
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("任务配置解析完成: taskKey=");
                v2_1.append(v5_4);
                v2_1.append(", 群数=");
                v2_1.append(v0_2);
                v2_1.append(", model=");
                v2_1.append(v1_1);
                this.x(v2_1.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("群列表数据为空");
            }
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("taskKey为空");
        }
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody l0(com.yunke.common.net.entity.GroupFriendsEntity p3, String p4)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(2);
        v0_1.setObjectId(0);
        v0_1.setNickname(p4);
        v0_1.setParentId(Integer.valueOf(p3.getId()));
        v0_1.setAddMemberStatus(1);
        return v0_1;
    }

    private final Object m0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$n)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$n(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$n) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$n) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$n) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$o v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.newScript.core.StepResult$Success v7_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$o v2_2 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$o(0);
            v0_2.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2) != v1_1) {
                if (com.yunke.helper.script.util.WechatScriptUtil.a.h0()) {
                    v0_2.c = 2;
                    if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.b(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody n0(com.yunke.common.net.entity.GroupFriendsEntity p3, int p4, int p5)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(2);
        v0_1.setObjectId(Integer.valueOf(p3.getId()));
        v0_1.setNickname(p3.getNickname());
        v0_1.setAddMemberStatus(p4);
        v0_1.setRemoveMemberStatus(p5);
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody o0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p1, com.yunke.common.net.entity.GroupFriendsEntity p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        return p1.n0(p2, p3, p4);
    }

    private final Object p0(com.yunke.common.net.entity.GroupSettingEntity p33, kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$p)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$p(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$p) p34);
            int v3_40 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$p) p34).j;
            if ((v3_40 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$p) p34).j = (v3_40 - -2147483648);
            }
        }
        int v6_1 = v2_1;
        long v4_5;
        com.yunke.common.net.request.GroupOperateLogsBody v5_32;
        Object v7_40;
        long v9_26;
        long v14_10;
        com.yunke.common.net.request.GroupOperateLogsBody v5_15;
        int v3_27;
        long v4_7;
        long v4_43;
        com.yunke.common.net.request.GroupOperateLogsBody v5_35;
        String v23_0;
        com.yunke.common.net.request.GroupOperateLogsBody v5_17;
        int v16_8;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_55;
        long v14_4;
        int v3_11;
        long v4_9;
        com.yunke.common.net.request.GroupOperateLogsBody v5_18;
        com.yunke.common.net.request.GroupOperateLogsBody v5_0;
        long v9_12;
        String v23_2;
        int v3_49;
        int v3_31;
        int v8_31;
        Object v7_9;
        int v8_33;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_63;
        int v19_4;
        long v9_16;
        int v3_16;
        int v8_16;
        Object v7_13;
        int v6_2;
        com.yunke.common.net.request.GroupOperateLogsBody v5_7;
        long v9_2;
        long v9_20;
        long v14_13;
        int v8_20;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_68;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_1;
        long v4_37;
        Object v7_17;
        long v9_4;
        int v6_5;
        long v9_22;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_61;
        Object v7_18;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_14;
        int v8_4;
        int v21_1;
        com.yunke.common.net.request.GroupOperateLogsBody v5_11;
        int v3_23;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_24;
        Object v7_20;
        long v4_22;
        Object v7_2;
        int v8_6;
        int v3_7;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_13 = v6_1.h;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v15_1 = "android.widget.TextView";
        int v8_9 = 3;
        switch (v6_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_13);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备移出群成员，请勿操作屏幕");
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_17 = p33.getMembers();
                if (v1_17 == null) {
                    v1_17 = kotlin.collections.CollectionsKt.emptyList();
                }
                int v3_19 = new java.util.ArrayList();
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_18 = v1_17.iterator();
                while (v1_18.hasNext()) {
                    Object v7_5 = v1_18.next();
                    long v9_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_5);
                    if ((v9_6.getType() == v8_9) || (v9_6.getType() == 5)) {
                        long v9_7 = v9_6.getNickname();
                        if ((v9_7 != 0) && (v9_7.length() != 0)) {
                            v3_19.add(v7_5);
                        }
                    }
                    v8_9 = 3;
                }
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_19 = this.v();
                Object v7_26 = p33.getNickname();
                long v9_27 = v3_19.size();
                long v14_15 = new java.util.ArrayList();
                int v16_1 = v3_19.iterator();
                while (v16_1.hasNext()) {
                    int v8_7 = ((com.yunke.common.net.entity.GroupFriendsEntity) v16_1.next()).getNickname();
                    if (v8_7 != 0) {
                        v14_15.add(v8_7);
                    }
                }
                int v8_23 = new StringBuilder();
                v8_23.append("---踢人开始 group=");
                v8_23.append(v7_26);
                v8_23.append(" 待移除");
                v8_23.append(v9_27);
                v8_23.append("人: ");
                v8_23.append(v14_15);
                v8_23.append("---");
                com.yunke.util.j.c(v1_19, v8_23.toString());
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_21 = com.yunke.rpa.api.By.a.z("删除成员");
                v6_1.a = this;
                v6_1.b = p33;
                v6_1.c = v3_19;
                v6_1.j = 1;
                v1_13 = v1_21.l0(5000, v6_1);
                if (v1_13 != v2_3) {
                    v9_26 = v3_19;
                    v21_1 = p33;
                    v3_16 = this;
                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_22 = ((com.yunke.rpa.uni.UiObject) v1_13);
                    if (v1_22 != null) {
                        long v4_16 = v3_16;
                        int v3_20 = v21_1;
                        v6_1.a = v4_16;
                        v6_1.b = v3_20;
                        v6_1.c = v9_26;
                        v6_1.j = 3;
                        v14_13 = 3;
                        v1_14 = 5;
                        if (com.yunke.rpa.uni.UiObject.B(v1_22, 0, 0, v6_1, 3, 0) != v2_3) {
                            v3_11 = v9_26;
                            v9_22 = v4_16;
                            v7_20 = v3_20;
                            v6_1.a = v9_22;
                            v6_1.b = v7_20;
                            v6_1.c = v3_11;
                            v6_1.j = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v6_1) != v2_3) {
                                v4_9 = v7_20;
                                v5_17 = v9_22;
                                Object v7_31 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("移出成员").w0(1);
                                v6_1.a = v5_17;
                                v6_1.b = v4_9;
                                v6_1.c = v3_11;
                                v6_1.j = v1_14;
                                v7_18 = v7_31.l0(5000, v6_1);
                                if (v7_18 != v2_3) {
                                    int v17_1 = v4_9;
                                    if (v7_18 != null) {
                                        v7_2 = v3_11.iterator();
                                        v9_2 = v5_17;
                                        v8_6 = v17_1;
                                        v3_27 = 0;
                                        if (!v7_2.hasNext()) {
                                            int v17_2 = v8_6;
                                            v23_2 = v15_1;
                                            if (v3_27 != 0) {
                                                v4_22 = v9_2;
                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_23 = v17_2;
                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("完成").w0(1);
                                                v6_1.a = v4_22;
                                                v6_1.b = v1_23;
                                                v6_1.c = 0;
                                                v6_1.d = 0;
                                                v6_1.e = 0;
                                                v6_1.j = 18;
                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_6 = v0_5.l0(3000, v6_1);
                                                if (v0_6 != v2_3) {
                                                    v3_31 = v1_23;
                                                    v1_13 = v0_6;
                                                    v1_24 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                    if (v1_24 != null) {
                                                        v5_18 = v23_2;
                                                        int v17_3 = v3_31;
                                                        if (v1_24 != null) {
                                                            v3_23 = v17_3;
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_11 = v4_22.v();
                                                            Object v7_33 = v1_24.Q0();
                                                            int v8_29 = new StringBuilder();
                                                            v8_29.append("---踢人：点提交完成按钮 文本=");
                                                            v8_29.append(v7_33);
                                                            v8_29.append("---");
                                                            com.yunke.util.j.c(v0_11, v8_29.toString());
                                                            v6_1.a = v4_22;
                                                            v6_1.b = v3_23;
                                                            v6_1.j = 21;
                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v1_24, v6_1) != v2_3) {
                                                                v6_1.a = v4_22;
                                                                v6_1.b = v3_23;
                                                                v6_1.j = 22;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_1) != v2_3) {
                                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_26 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_26, "ID_POP_WINDOW_OK_BUTTON");
                                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_17 = com.yunke.rpa.api.By.a.X(v1_26);
                                                                    v6_1.a = v4_22;
                                                                    v6_1.b = v3_23;
                                                                    v6_1.j = 23;
                                                                    v1_13 = v0_17.l0(3000, v6_1);
                                                                    if (v1_13 != v2_3) {
                                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_28 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                                        if (v1_28 != null) {
                                                                            v6_1.a = 0;
                                                                            v6_1.b = 0;
                                                                            v6_1.j = 27;
                                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v1_28, v6_1) != v2_3) {
                                                                                v6_1.j = 28;
                                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6_1) != v2_3) {
                                                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_25 = com.yunke.rpa.api.By.a.q(v5_18).n0("群聊名称").w0(1);
                                                                                    v6_1.j = 29;
                                                                                    if (v0_25.l0(8000, v6_1) != v2_3) {
                                                                                        v6_1.j = 30;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_3) {
                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("移出群成员完成");
                                                                                            return kotlin.Unit.INSTANCE;
                                                                                        } else {
                                                                                            return v2_3;
                                                                                        }
                                                                                    } else {
                                                                                        return v2_3;
                                                                                    }
                                                                                } else {
                                                                                    return v2_3;
                                                                                }
                                                                            } else {
                                                                                return v2_3;
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_33 = v4_22.v();
                                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_32 = v3_23.getNickname();
                                                                            com.yunke.common.net.request.GroupOperateLogsBody v5_23 = new StringBuilder();
                                                                            v5_23.append("---踢人失败：未找到[移出]确认弹窗 group=");
                                                                            v5_23.append(v1_32);
                                                                            v5_23.append("---");
                                                                            com.yunke.util.j.c(v0_33, v5_23.toString());
                                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_34 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_CANCEL_BUTTON;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_34, "ID_POP_WINDOW_CANCEL_BUTTON");
                                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_35 = com.yunke.rpa.api.By.a.X(v1_34);
                                                                            v6_1.a = v4_22;
                                                                            v6_1.b = v3_23;
                                                                            v6_1.j = 24;
                                                                            v1_13 = v0_35.l0(1000, v6_1);
                                                                            if (v1_13 != v2_3) {
                                                                                int v8_30 = v6_1;
                                                                                com.yunke.common.net.request.GroupOperateLogsBody v5_26 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                                                if (v5_26 == null) {
                                                                                    v6_1 = v8_30;
                                                                                    v7_40 = v4_22;
                                                                                    v8_31 = v3_23;
                                                                                    v7_40.h.add(0, com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(v7_40, v8_31, 0, 3, 2, 0));
                                                                                    v6_1.a = 0;
                                                                                    v6_1.b = 0;
                                                                                    v6_1.j = 26;
                                                                                    if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6_1) != v2_3) {
                                                                                        return kotlin.Unit.INSTANCE;
                                                                                    } else {
                                                                                        return v2_3;
                                                                                    }
                                                                                } else {
                                                                                    v8_30.a = v4_22;
                                                                                    v8_30.b = v3_23;
                                                                                    v8_30.j = 25;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v5_26, 0, 0, v8_30, 3, 0) != v2_3) {
                                                                                        v6_1 = v8_30;
                                                                                        v8_31 = v3_23;
                                                                                        v7_40 = v4_22;
                                                                                    } else {
                                                                                        return v2_3;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                } else {
                                                                    return v2_3;
                                                                }
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_42 = v4_22.v();
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_38 = v17_3.getNickname();
                                                            int v3_41 = new StringBuilder();
                                                            v3_41.append("---踢人失败：未找到[完成]按钮 group=");
                                                            v3_41.append(v1_38);
                                                            v3_41.append("---");
                                                            com.yunke.util.j.c(v0_42, v3_41.toString());
                                                            v4_22.h.add(0, com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(v4_22, v17_3, 0, 3, 2, 0));
                                                            v6_1.a = 0;
                                                            v6_1.b = 0;
                                                            v6_1.j = 20;
                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6_1) != v2_3) {
                                                                return kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        }
                                                    } else {
                                                        v5_18 = v23_2;
                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_10 = com.yunke.rpa.api.By.a.q(v5_18).r0("完成").w0(1);
                                                        v6_1.a = v4_22;
                                                        v6_1.b = v3_31;
                                                        v6_1.j = 19;
                                                        v1_13 = v0_10.l0(2000, v6_1);
                                                        if (v1_13 != v2_3) {
                                                            v1_24 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    }
                                                } else {
                                                    return v2_3;
                                                }
                                            } else {
                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_47 = v9_2.v();
                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_42 = v17_2.getNickname();
                                                int v3_45 = new StringBuilder();
                                                v3_45.append("---踢人失败：一个成员都没勾选 group=");
                                                v3_45.append(v1_42);
                                                v3_45.append("---");
                                                com.yunke.util.j.c(v0_47, v3_45.toString());
                                                v9_2.h.add(0, com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(v9_2, v17_2, 0, 3, 2, 0));
                                                v6_1.a = 0;
                                                v6_1.b = 0;
                                                v6_1.c = 0;
                                                v6_1.d = 0;
                                                v6_1.e = 0;
                                                v6_1.j = 17;
                                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6_1) != v2_3) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v2_3;
                                                }
                                            }
                                        } else {
                                            com.yunke.common.net.request.GroupOperateLogsBody v5_29 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_2.next());
                                            long v4_33 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                            v6_1.a = v9_2;
                                            v6_1.b = v8_6;
                                            v6_1.c = v7_2;
                                            v6_1.d = v5_29;
                                            v6_1.e = 0;
                                            v6_1.f = v3_27;
                                            v6_1.g = 0;
                                            v6_1.j = 7;
                                            long v33_1 = v7_2;
                                            int v17_4 = v8_6;
                                            v4_7 = v4_33.l0(3000, v6_1);
                                            if (v4_7 != v2_3) {
                                                v8_20 = v33_1;
                                                v7_17 = v6_1;
                                                v14_10 = v9_2;
                                                v9_20 = v17_4;
                                                v6_2 = v5_29;
                                                v5_15 = v3_27;
                                                v3_7 = 0;
                                                int v16_6 = ((com.yunke.rpa.uni.UiObject) v4_7);
                                                if (v16_6 != 0) {
                                                    v23_0 = v15_1;
                                                    v7_17.a = v14_10;
                                                    v7_17.b = v9_20;
                                                    v7_17.c = v8_20;
                                                    v7_17.d = v6_2;
                                                    v7_17.f = v5_15;
                                                    v7_17.g = v3_7;
                                                    v7_17.j = 8;
                                                    int v19_3 = v7_17;
                                                    if (com.yunke.rpa.uni.UiObject.B(v16_6, 0, 0, v19_3, 3, 0) != v2_3) {
                                                        v4_5 = v5_15;
                                                        v5_11 = v6_2;
                                                        v7_13 = v8_20;
                                                        v8_16 = v9_20;
                                                        v9_16 = v14_10;
                                                        v6_1 = v19_3;
                                                        v6_1.a = v9_16;
                                                        v6_1.b = v8_16;
                                                        v6_1.c = v7_13;
                                                        v6_1.d = v5_11;
                                                        v6_1.f = v4_5;
                                                        v6_1.g = v3_7;
                                                        v6_1.j = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_3) {
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_46 = v5_11.getNickname();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_46, "member.nickname");
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_57 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.H(v1_46, v5_11.getType());
                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_49 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                            v6_1.a = v9_16;
                                                            v6_1.b = v8_16;
                                                            v6_1.c = v7_13;
                                                            v6_1.d = v5_11;
                                                            v6_1.e = v0_57;
                                                            v6_1.f = v4_5;
                                                            v6_1.g = v3_7;
                                                            v6_1.j = 10;
                                                            v1_13 = v1_49.l0(3000, v6_1);
                                                            if (v1_13 != v2_3) {
                                                                v14_10 = v9_16;
                                                                v9_12 = v8_16;
                                                                v8_4 = v7_13;
                                                                v7_9 = v5_11;
                                                                v5_7 = v0_57;
                                                                int v25_2 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                                if (v25_2 == 0) {
                                                                    Object v29 = v6_1;
                                                                    v0_61 = 0;
                                                                    if (v0_61 == null) {
                                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_62 = v14_10.v();
                                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_53 = v7_9.getNickname();
                                                                        com.yunke.common.net.request.GroupOperateLogsBody v5_34 = new StringBuilder();
                                                                        v5_34.append("---踢人：输入未落地(聚焦后重找搜索框落空/超时6秒文本仍不等于关键词) member=");
                                                                        v5_34.append(v1_53);
                                                                        v5_34.append("---");
                                                                        com.yunke.util.j.c(v0_62, v5_34.toString());
                                                                        v19_4 = v6_1;
                                                                        v5_35 = v7_9;
                                                                        v0_63 = v8_4;
                                                                        v1_55 = v9_12;
                                                                        v6_5 = v3_7;
                                                                        v3_27 = v4_5;
                                                                        v4_43 = v14_10;
                                                                        long v9_0;
                                                                        Object v7_50 = v4_43.v();
                                                                        int v8_0 = v5_35.getNickname();
                                                                        if (v6_5 == 0) {
                                                                            v9_0 = 0;
                                                                        } else {
                                                                            v9_0 = 1;
                                                                        }
                                                                        Object v7_1;
                                                                        long v14_1 = new StringBuilder();
                                                                        v14_1.append("---踢人：成员处理完成 member=");
                                                                        v14_1.append(v8_0);
                                                                        v14_1.append(" selected=");
                                                                        v14_1.append(v9_0);
                                                                        v14_1.append("---");
                                                                        com.yunke.util.j.c(v7_50, v14_1.toString());
                                                                        long v14_2 = v4_43.h;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_35, "member");
                                                                        if (v6_5 == 0) {
                                                                            v7_1 = 2;
                                                                        } else {
                                                                            v7_1 = 1;
                                                                        }
                                                                        v14_2.add(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.o0(v4_43, v5_35, 0, v7_1, 2, 0));
                                                                        v7_2 = v0_63;
                                                                        v8_6 = v1_55;
                                                                        v9_2 = v4_43;
                                                                        v6_1 = v19_4;
                                                                        v15_1 = v23_0;
                                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0 = this;
                                                                    } else {
                                                                        v6_1.a = v14_10;
                                                                        v6_1.b = v9_12;
                                                                        v6_1.c = v8_4;
                                                                        v6_1.d = v7_9;
                                                                        v6_1.e = v5_7;
                                                                        v6_1.f = v4_5;
                                                                        v6_1.g = v3_7;
                                                                        v6_1.j = 12;
                                                                        if (kotlinx.coroutines.DelayKt.delay(3000, v6_1) != v2_3) {
                                                                            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_56 = v7_9.getNickname();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_56, "member.nickname");
                                                                            String v15_5 = v7_9.getType();
                                                                            v6_1.a = v14_10;
                                                                            v6_1.b = v9_12;
                                                                            v6_1.c = v8_4;
                                                                            v6_1.d = v7_9;
                                                                            v6_1.e = v5_7;
                                                                            v6_1.f = v4_5;
                                                                            v6_1.g = v3_7;
                                                                            int v16_7 = v3_7;
                                                                            v6_1.j = 13;
                                                                            v1_13 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.x(v1_56, v15_5, 1, v6_1);
                                                                            if (v1_13 != v2_3) {
                                                                                v14_4 = v9_12;
                                                                                v9_4 = v14_10;
                                                                                v0_1 = v5_7;
                                                                                v5_0 = v7_9;
                                                                                v3_7 = v16_7;
                                                                                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_57 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                                                if (v1_57 != null) {
                                                                                    v16_8 = v1_57;
                                                                                    v0_68 = v6_1;
                                                                                    v1_55 = v14_4;
                                                                                    int v6_4 = v5_0;
                                                                                    v14_10 = v9_4;
                                                                                    if (v16_8 == 0) {
                                                                                        v19_4 = v0_68;
                                                                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_71 = v14_10.v();
                                                                                        com.yunke.common.net.request.GroupOperateLogsBody v5_37 = v6_4.getNickname();
                                                                                        Object v7_46 = new StringBuilder();
                                                                                        v7_46.append("---踢人：搜索结果未命中 member=");
                                                                                        v7_46.append(v5_37);
                                                                                        v7_46.append("---");
                                                                                        com.yunke.util.j.c(v0_71, v7_46.toString());
                                                                                        v5_35 = v6_4;
                                                                                        v0_63 = v8_4;
                                                                                    } else {
                                                                                        int v3_53 = v14_10.v();
                                                                                        long v4_39 = v16_8.l();
                                                                                        com.yunke.common.net.request.GroupOperateLogsBody v5_39 = v6_4.getNickname();
                                                                                        Object v7_48 = new StringBuilder();
                                                                                        v7_48.append("---踢人：命中行bounds=");
                                                                                        v7_48.append(v4_39);
                                                                                        v7_48.append(" member=");
                                                                                        v7_48.append(v5_39);
                                                                                        v7_48.append(" 点击勾选---");
                                                                                        com.yunke.util.j.c(v3_53, v7_48.toString());
                                                                                        v0_68.a = v14_10;
                                                                                        v0_68.b = v1_55;
                                                                                        v0_68.c = v8_4;
                                                                                        v0_68.d = v6_4;
                                                                                        v0_68.e = 0;
                                                                                        v0_68.j = 15;
                                                                                        int v19_5 = v0_68;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v16_8, 0, 0, v19_5, 3, 0) != v2_3) {
                                                                                            v5_32 = v1_55;
                                                                                            v3_49 = v6_4;
                                                                                            v4_37 = v8_4;
                                                                                            v8_33 = v14_10;
                                                                                            v6_1 = v19_5;
                                                                                            v6_1.a = v8_33;
                                                                                            v6_1.b = v5_32;
                                                                                            v6_1.c = v4_37;
                                                                                            v6_1.d = v3_49;
                                                                                            v6_1.j = 16;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_3) {
                                                                                                v0_63 = v4_37;
                                                                                                v1_55 = v5_32;
                                                                                                v19_4 = v6_1;
                                                                                                v4_43 = v8_33;
                                                                                                v6_5 = 1;
                                                                                                v5_35 = v3_49;
                                                                                                v3_27 = 1;
                                                                                            } else {
                                                                                                return v2_3;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_3;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (v5_0.getType() == 5) {
                                                                                        v0_68 = v6_1;
                                                                                        v1_55 = v14_4;
                                                                                        v16_8 = 0;
                                                                                    } else {
                                                                                        v6_1.a = v9_4;
                                                                                        v6_1.b = v14_4;
                                                                                        v6_1.c = v8_4;
                                                                                        v6_1.d = v5_0;
                                                                                        v6_1.e = 0;
                                                                                        v6_1.f = v4_5;
                                                                                        v6_1.g = v3_7;
                                                                                        v6_1.j = 14;
                                                                                        v1_13 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.v(v0_1, v6_1);
                                                                                        if (v1_13 != v2_3) {
                                                                                            v16_8 = ((com.yunke.rpa.uni.UiObject) v1_13);
                                                                                        } else {
                                                                                            return v2_3;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_3;
                                                                            }
                                                                        } else {
                                                                            return v2_3;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_58 = v7_9.getNickname();
                                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_51 = new StringBuilder();
                                                                    v1_51.append("踢人 member=");
                                                                    v1_51.append(v0_58);
                                                                    String v27 = v1_51.toString();
                                                                    v6_1.a = v14_10;
                                                                    v6_1.b = v9_12;
                                                                    v6_1.c = v8_4;
                                                                    v6_1.d = v7_9;
                                                                    v6_1.e = v5_7;
                                                                    v6_1.f = v4_5;
                                                                    v6_1.g = v3_7;
                                                                    v6_1.j = 11;
                                                                    Object v26 = v5_7;
                                                                    v29 = v6_1;
                                                                    v1_13 = com.yunke.helper.newScript.wechat.WechatGroupPicker.D(com.yunke.helper.newScript.wechat.WechatGroupPicker.a, v25_2, v26, v27, 0, v29, 8, 0);
                                                                    if (v1_13 != v2_3) {
                                                                        v5_7 = v26;
                                                                        v6_1 = v29;
                                                                        if (!((Boolean) v1_13).booleanValue()) {
                                                                        } else {
                                                                            v0_61 = 1;
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    } else {
                                                        return v2_3;
                                                    }
                                                } else {
                                                    long v4_44 = v14_10.v();
                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_60 = v6_2.getNickname();
                                                    com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v0_76 = new StringBuilder();
                                                    v23_0 = v15_1;
                                                    v0_76.append("---踢人：未找到搜索框 member=");
                                                    v0_76.append(v1_60);
                                                    v0_76.append("---");
                                                    com.yunke.util.j.c(v4_44, v0_76.toString());
                                                    v6_5 = v3_7;
                                                    v3_27 = v5_15;
                                                    v5_35 = v6_2;
                                                    v19_4 = v7_17;
                                                    v0_63 = v8_20;
                                                    v1_55 = v9_20;
                                                }
                                            } else {
                                                return v2_3;
                                            }
                                        }
                                    } else {
                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_1 = v5_17.v();
                                        int v3_0 = v17_1.getNickname();
                                        long v4_1 = new StringBuilder();
                                        v4_1.append("---踢人失败：未进入[移出成员]页 group=");
                                        v4_1.append(v3_0);
                                        v4_1.append("---");
                                        com.yunke.util.j.c(v1_1, v4_1.toString());
                                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_2 = v5_17.h;
                                        int v3_2 = com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(v5_17, v17_1, 0, 0, 6, 0);
                                        v3_2.setCreateGroupStatus(v14_13);
                                        v1_2.add(v3_2);
                                        v6_1.a = 0;
                                        v6_1.b = 0;
                                        v6_1.c = 0;
                                        v6_1.j = 6;
                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6_1) != v2_3) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return v2_3;
                                        }
                                    }
                                } else {
                                    return v2_3;
                                }
                            } else {
                                return v2_3;
                            }
                        } else {
                            return v2_3;
                        }
                    } else {
                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_6 = v3_16.v();
                        long v4_2 = v21_1.getNickname();
                        com.yunke.common.net.request.GroupOperateLogsBody v5_3 = new StringBuilder();
                        v5_3.append("---踢人失败：未找到[删除成员]入口(非群主/管理员?) group=");
                        v5_3.append(v4_2);
                        v5_3.append("---");
                        com.yunke.util.j.c(v1_6, v5_3.toString());
                        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_7 = v3_16.h;
                        int v3_5 = com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(v3_16, v21_1, 0, 0, 6, 0);
                        v3_5.setCreateGroupStatus(3);
                        v1_7.add(v3_5);
                        v6_1.a = 0;
                        v6_1.b = 0;
                        v6_1.c = 0;
                        v6_1.j = 2;
                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6_1) != v2_3) {
                        } else {
                            return v2_3;
                        }
                    }
                } else {
                    return v2_3;
                }
            case 1:
                int v3_15 = ((java.util.List) v6_1.c);
                Object v7_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                long v9_25 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v9_26 = v3_15;
                v3_16 = v9_25;
                v21_1 = v7_23;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_13);
                break;
            case 3:
                v3_11 = ((java.util.List) v6_1.c);
                v7_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v9_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v14_13 = 3;
                v1_14 = 5;
                break;
            case 4:
                v3_11 = ((java.util.List) v6_1.c);
                v7_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v9_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v14_13 = 3;
                v1_14 = 5;
                break;
            case 5:
                v3_11 = ((java.util.List) v6_1.c);
                v4_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v5_17 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v7_18 = v1_13;
                v14_13 = 3;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_13);
                return kotlin.Unit.INSTANCE;
            case 7:
                v3_7 = v6_1.g;
                long v4_6 = v6_1.f;
                com.yunke.common.net.request.GroupOperateLogsBody v5_14 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                Object v7_16 = ((java.util.Iterator) v6_1.c);
                int v8_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                long v9_19 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v14_10 = v9_19;
                v9_20 = v8_19;
                v8_20 = v7_16;
                v7_17 = v6_1;
                v6_2 = v5_14;
                v5_15 = v4_6;
                v4_7 = v1_13;
                break;
            case 8:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_11 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v7_13 = ((java.util.Iterator) v6_1.c);
                v8_16 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v9_16 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 9:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_11 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v7_13 = ((java.util.Iterator) v6_1.c);
                v8_16 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v9_16 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 10:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_7 = ((String) v6_1.e);
                v7_9 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v8_4 = ((java.util.Iterator) v6_1.c);
                v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v14_10 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 11:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_7 = ((String) v6_1.e);
                v7_9 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v8_4 = ((java.util.Iterator) v6_1.c);
                v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v14_10 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 12:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_7 = ((String) v6_1.e);
                v7_9 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v8_4 = ((java.util.Iterator) v6_1.c);
                v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v14_10 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 13:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                com.yunke.common.net.request.GroupOperateLogsBody v5_5 = ((String) v6_1.e);
                int v8_11 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                long v9_10 = ((java.util.Iterator) v6_1.c);
                v14_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                Object v7_7 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v0_1 = v5_5;
                v5_0 = v8_11;
                v8_4 = v9_10;
                v23_0 = "android.widget.TextView";
                v9_4 = v7_7;
                break;
            case 14:
                v3_7 = v6_1.g;
                v4_5 = v6_1.f;
                v5_0 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v8_4 = ((java.util.Iterator) v6_1.c);
                v14_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v9_4 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 15:
                v3_49 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v4_37 = ((java.util.Iterator) v6_1.c);
                v5_32 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v8_33 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 16:
                v3_49 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6_1.d);
                v4_37 = ((java.util.Iterator) v6_1.c);
                v5_32 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v8_33 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_0 = "android.widget.TextView";
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_13);
                return kotlin.Unit.INSTANCE;
            case 18:
                v3_31 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v23_2 = "android.widget.TextView";
                break;
            case 19:
                v3_31 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_13);
                return kotlin.Unit.INSTANCE;
            case 21:
                v3_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 22:
                v3_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 23:
                v3_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 24:
                v3_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                break;
            case 25:
                v3_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_1.b);
                v4_22 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_13);
                break;
            case 26:
                kotlin.ResultKt.throwOnFailure(v1_13);
                return kotlin.Unit.INSTANCE;
            case 27:
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_13);
                v5_18 = "android.widget.TextView";
                break;
            case 29:
                kotlin.ResultKt.throwOnFailure(v1_13);
                break;
            case 30:
                kotlin.ResultKt.throwOnFailure(v1_13);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("移出群成员完成");
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object q0(com.yunke.common.net.entity.GroupSettingEntity p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q) p10);
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_3 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q) p10).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q) p10).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v9_2;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$q v4 = v0_3;
        int v10_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v4.a = this;
            v4.d = 1;
            if (com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.s0(this, p9, 0, v4, 2, 0) != v0_1) {
                v9_2 = this;
                v4.a = 0;
                v4.d = 2;
                if (v9_2.f0(v4) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                v9_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object r0(com.yunke.common.net.entity.GroupSettingEntity p11, int p12, kotlin.coroutines.Continuation p13)
    {
        Exception v0_7;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$r)) {
            v0_7 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$r(this, p13);
        } else {
            v0_7 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$r) p13);
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_7 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$r) p13).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$r) p13).f = (v1_7 - -2147483648);
            }
        }
        int v13_1;
        kotlin.Unit v11_1;
        int v13_3 = v0_7.d;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_7.f;
        if (v2_1 == null) {
            kotlin.Unit v5;
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v4_1;
            kotlin.ResultKt.throwOnFailure(v13_3);
            v13_1 = new java.util.ArrayList();
            if (p12 != 1) {
                v4_1 = this;
                v5 = p11;
                kotlin.Unit v11_7 = new com.yunke.common.net.request.GroupOperateLogsBody();
                v11_7.setOperateObjectType(1);
                v11_7.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(p11.getId()));
                v11_7.setCreateGroupStatus(p12);
                v13_1.add(v11_7);
            } else {
                if ((!this.h.isEmpty()) && (((com.yunke.common.net.request.GroupOperateLogsBody) this.h.get(0)).getOperateObjectType() == 1)) {
                    v13_1.add(this.h.remove(0));
                    v4_1 = this;
                    v5 = p11;
                } else {
                    v4_1 = this;
                    v5 = p11;
                    v13_1.add(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(this, p11, 0, 0, 6, 0));
                }
                v13_1.addAll(v4_1.h);
            }
            v4_1.h.clear();
            try {
                Exception v12_17 = new com.yunke.common.net.request.TaskCompleteBody();
                v12_17.setTaskKey(v4_1.e.getTaskKey());
                v12_17.setDoStatus(2);
                v12_17.setUserId(com.yunke.login.l0.C().userId);
                v12_17.setGroupOperateLogs(v13_1);
                v0_7.a = v4_1;
                v0_7.b = v5;
                v0_7.c = v13_1;
                v0_7.f = 1;
            } catch (Exception v0_9) {
                Exception v12_3 = v0_9;
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_2 = v4_1;
                v11_1 = v5;
                Exception v0_3 = v1_2.v();
                Exception v12_4 = v12_3.getMessage();
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_4 = new StringBuilder();
                v1_4.append("---reportGroupLog上报异常---");
                v1_4.append(v12_4);
                com.yunke.util.j.c(v0_3, v1_4.toString());
            }
            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v12_17, v0_7) != v1_6) {
                v11_1 = v5;
            } else {
                return v1_6;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.Unit v11_17 = ((java.util.List) v0_7.c);
                Exception v12_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_7.b);
                v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v0_7.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v13_3);
                    v13_1 = v11_17;
                    v11_1 = v12_2;
                } catch (Exception v0_2) {
                    v13_1 = v11_1;
                    v11_1 = v12_2;
                    v12_3 = v0_2;
                }
            }
        }
        Exception v12_7 = com.yunke.helper.script.Script.a.n();
        kotlin.Unit v11_2 = v11_1.getNickname();
        int v13_4 = v13_1.size();
        Exception v0_5 = new StringBuilder();
        v0_5.append("---群成员管理上报---group=");
        v0_5.append(v11_2);
        v0_5.append(" logs=");
        v0_5.append(v13_4);
        com.yunke.util.j.c(v12_7, v0_5.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object s0(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.r0(p1, p2, p3);
    }

    private final Object t0(com.yunke.common.net.entity.GroupSettingEntity p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s) p11);
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s) p11).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s) p11).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$FailedSkip v10_1;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_6;
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$s v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$FailedSkip v11_3 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_1 = v4.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_3);
            this.h.clear();
            this.i = 0;
            com.yunke.helper.newScript.core.StepResult$FailedSkip v11_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript v1_2 = p10.getNickname();
            int v3_1 = new StringBuilder();
            v3_1.append("准备搜索群聊：");
            v3_1.append(v1_2);
            v11_7.f(v3_1.toString());
            int v2_1 = p10.getNickname();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "group.nickname");
            v4.a = this;
            v4.b = p10;
            v4.e = 1;
            v11_3 = com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.d(com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a, v2_1, 0, v4, 2, 0);
            if (v11_3 != v0_1) {
                v1_6 = this;
                com.yunke.helper.newScript.core.StepResult$FailedSkip v11_9 = ((kotlin.Pair) v11_3);
                if (v11_9 == null) {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    int v2_5 = ((Number) v11_9.component1()).intValue();
                    com.yunke.helper.newScript.core.StepResult$FailedSkip v11_11 = ((String) v11_9.component2());
                    v4.a = v1_6;
                    v4.b = v11_11;
                    v4.e = 2;
                    if (v1_6.r0(p10, v2_5, v4) != v0_1) {
                        v10_1 = v11_11;
                        v4.a = v10_1;
                        v4.b = 0;
                        v4.e = 3;
                        if (v1_6.f0(v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((com.yunke.common.net.entity.GroupSettingEntity) v4.b);
                v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
            } else {
                if (v1_1 == 2) {
                    v10_1 = ((String) v4.b);
                    v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v10_1 = ((String) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_3);
                    }
                }
            }
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v10_1);
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        int v2_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并导航到主页", new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_2 = new com.yunke.helper.newScript.core.ScriptStep$Loop("逐群执行群成员管理", new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$i(v1_1, this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$j(this, 0), 0, new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$k(this, 0), 0, 3, 0, 0, 852, 0);
        java.util.List v1_5 = new com.yunke.helper.newScript.core.ScriptStep[3];
        v1_5[0] = v2_0;
        v1_5[1] = v12_1;
        v1_5[2] = v13_2;
        return kotlin.collections.CollectionsKt.listOf(v1_5);
    }

    protected java.util.List t()
    {
        return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.newScript.nodes.WechatNodes.a.e());
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p3, kotlin.coroutines.Continuation p4)
    {
        String v0_1 = this.e.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "taskEntity.taskKey");
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.e(v0_1, (p3 instanceof com.yunke.helper.newScript.core.ScriptResult$Success));
        return kotlin.Unit.INSTANCE;
    }
}
