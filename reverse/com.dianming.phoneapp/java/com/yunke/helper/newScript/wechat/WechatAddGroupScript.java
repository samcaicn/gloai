package com.yunke.helper.newScript.wechat;
public final class WechatAddGroupScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int p = 8;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private int h;
    private int i;
    private int j;
    private final java.util.List k;
    private boolean l;
    private final java.util.List m;
    private final java.util.List n;
    private final java.util.Set o;

    static WechatAddGroupScript()
    {
        return;
    }

    public WechatAddGroupScript(com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskEntity");
        this.e = p2;
        this.f = p3;
        this.g = "微信新建群聊任务";
        this.k = new java.util.ArrayList();
        this.m = new java.util.ArrayList();
        this.n = new java.util.ArrayList();
        this.o = new java.util.LinkedHashSet();
        return;
    }

    public synthetic WechatAddGroupScript(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody A0(com.yunke.common.net.entity.GroupFriendsEntity p3, int p4)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(2);
        v0_1.setObjectId(Integer.valueOf(p3.getId()));
        v0_1.setNickname(p3.getNickname());
        v0_1.setAddMemberStatus(p4);
        return v0_1;
    }

    private final Object B0(java.util.List p6, kotlin.coroutines.Continuation p7)
    {
        StringBuilder v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$q)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$q) p7);
            String v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$q) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$q) p7).d = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.TaskCompleteBody v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            try {
                com.yunke.common.net.request.TaskCompleteBody v2_2 = new com.yunke.common.net.request.TaskCompleteBody();
                v2_2.setTaskKey(this.e.getTaskKey());
                v2_2.setDoStatus(2);
                v2_2.setUserId(com.yunke.login.l0.C().userId);
                v2_2.setGroupOperateLogs(p6);
                v0_2.a = this;
                v0_2.d = 1;
            } catch (String v7_3) {
                String v6_2 = this;
                String v6_6 = v6_2.v();
                String v7_5 = v7_3.getMessage();
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append("---pushLogs上报异常---");
                v0_4.append(v7_5);
                com.yunke.util.j.c(v6_6, v0_4.toString());
            }
            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.a(v2_2, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v6_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v0_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } catch (String v7_3) {
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object C0(com.yunke.common.net.entity.GroupSettingEntity p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$r)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$r(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$r) p10);
            com.yunke.helper.newScript.wechat.WechatAddGroupScript v1_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$r) p10).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$r) p10).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v9_2;
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$r v4 = v0_3;
        int v10_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v4.a = this;
            v4.d = 1;
            if (com.yunke.helper.newScript.wechat.WechatAddGroupScript.E0(this, p9, 0, v4, 2, 0) != v0_1) {
                v9_2 = this;
                v4.a = 0;
                v4.d = 2;
                if (v9_2.o0(v4) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                v9_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v4.a);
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

    private final Object D0(com.yunke.common.net.entity.GroupSettingEntity p6, int p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$s)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$s(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$s) p8);
            int v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$s) p8).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$s) p8).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v0_3;
        Object v8_1 = v0_2.d;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_2.f;
        if (v2_0 == null) {
            Object v8_6;
            kotlin.ResultKt.throwOnFailure(v8_1);
            Object v8_4 = ((com.yunke.common.net.request.GroupOperateLogsBody) kotlin.collections.CollectionsKt.firstOrNull(this.k));
            if ((v8_4 == null) || (v8_4.getOperateObjectType() != 1)) {
                v8_6 = this.u0(p6, p7);
            } else {
                v8_6 = ((com.yunke.common.net.request.GroupOperateLogsBody) this.k.remove(0));
                v8_6.setCreateGroupStatus(p7);
                v8_6.setUpdateGroupNameStatus(this.h);
                v8_6.setUpdateAnnouncementStatus(this.i);
                v8_6.setSetAdminStatus(this.j);
                v8_6.setForbidRenameStatus(0);
                v8_6.setForbidAddContactStatus(0);
            }
            Object v8_10 = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.request.GroupOperateLogsBody[] {v8_6}));
            v8_10.addAll(this.k);
            this.k.clear();
            v0_2.a = this;
            v0_2.b = p6;
            v0_2.c = p7;
            v0_2.f = 1;
            if (this.B0(v8_10, v0_2) != v1_1) {
                v0_3 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = v0_2.c;
                p6 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_2.b);
                v0_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Object v8_13 = com.yunke.helper.script.Script.a.n();
        kotlin.Unit v6_4 = p6.getNickname();
        int v1_3 = v0_3.h;
        java.util.List v2_5 = v0_3.i;
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v0_5 = v0_3.j;
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("---新建群聊上报---group=");
        v3_3.append(v6_4);
        v3_3.append(" create=");
        v3_3.append(p7);
        v3_3.append(" name=");
        v3_3.append(v1_3);
        v3_3.append(" announcement=");
        v3_3.append(v2_5);
        v3_3.append(" admin=");
        v3_3.append(v0_5);
        com.yunke.util.j.c(v8_13, v3_3.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object E0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.D0(p1, p2, p3);
    }

    private final Object F0(String p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$t)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$t(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$t) p23);
            int v3_42 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$t) p23).e;
            if ((v3_42 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$t) p23).e = (v3_42 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$t v6 = v2_1;
        int v10_4;
        int v4_4;
        int v10_1;
        int v10_6;
        int v3_7;
        int v3_14;
        int v13_3;
        int v3_17;
        Object v1_1;
        int v10_3;
        Object v1_7;
        int v3_8;
        int v3_12;
        int v3_2;
        int v13_5;
        int v3_16;
        int v7_5;
        Object v1_5 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_2 = 4000;
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v6.a = this;
                v1_1 = p22;
                v6.b = p22;
                v6.e = 1;
                v3_2 = this.q0("群公告", v6);
                if (v3_2 != v2_2) {
                    v10_1 = this;
                    if (v3_2 == 0) {
                        v6.a = v10_1;
                        v6.b = v1_1;
                        v6.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                            v3_7 = v1_1;
                            Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v6.a = v10_1;
                            v6.b = v3_7;
                            v6.e = 3;
                            v1_5 = v1_4.l0(4000, v6);
                            if (v1_5 != v2_2) {
                                Object v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                if (v1_6 != null) {
                                    v3_8 = v1_6;
                                    v1_7 = v3_7;
                                    if (v3_8 != 0) {
                                        v6.a = v10_1;
                                        v6.b = v1_7;
                                        v6.e = 9;
                                        v13_5 = v4_2;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v2_2) {
                                            v3_16 = v1_7;
                                            v6.a = v10_1;
                                            v6.b = v3_16;
                                            v6.e = 10;
                                            v4_4 = 2000;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                Object v1_24 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                v6.a = v10_1;
                                                v6.b = v3_16;
                                                v6.e = 11;
                                                v1_5 = v1_24.l0(v13_5, v6);
                                                if (v1_5 != v2_2) {
                                                    Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                    if (v1_25 != null) {
                                                        v7_5 = 0;
                                                        if (v1_25.H0(v3_16)) {
                                                            v6.a = v10_1;
                                                            v6.b = 0;
                                                            v6.e = 14;
                                                            if (kotlinx.coroutines.DelayKt.delay(v4_4, v6) != v2_2) {
                                                                v3_17 = v10_1;
                                                                v6.a = v7_5;
                                                                v6.e = 15;
                                                                v1_5 = v3_17.r0("完成", v6);
                                                                if (v1_5 != v2_2) {
                                                                    Object v1_31 = ((String) v1_5);
                                                                    if (v1_31 == null) {
                                                                        int v3_18 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "ID_POP_WINDOW_OK_BUTTON");
                                                                        Object v1_33 = com.yunke.rpa.api.By.a.X(v3_18);
                                                                        v6.e = 17;
                                                                        v1_5 = v1_33.l0(3000, v6);
                                                                        if (v1_5 != v2_2) {
                                                                            int v3_21 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                            if (v3_21 != 0) {
                                                                                v6.e = 21;
                                                                                v10_6 = v4_4;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_21, 0, 0, v6, 3, 0) != v2_2) {
                                                                                    v6.e = 22;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(v10_6, v6) != v2_2) {
                                                                                        Object v1_41 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                                                                        v6.e = 23;
                                                                                        if (v1_41.l0(5000, v6) != v2_2) {
                                                                                            v6.e = 24;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                                return 0;
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                int v3_27 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_CANCEL_BUTTON;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_27, "ID_POP_WINDOW_CANCEL_BUTTON");
                                                                                Object v1_46 = com.yunke.rpa.api.By.a.X(v3_27);
                                                                                v6.e = 18;
                                                                                v1_5 = v1_46.l0(1000, v6);
                                                                                if (v1_5 != v2_2) {
                                                                                    int v3_31 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                                    if (v3_31 == 0) {
                                                                                        v6.e = 20;
                                                                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                                            return "未找到公告发布确认弹窗";
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        v6.e = 19;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_31, 0, 0, v6, 3, 0) != v2_2) {
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        v6.a = v1_31;
                                                                        v6.e = 16;
                                                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                            return v1_31;
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.e = 13;
                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                return "群公告内容输入失败";
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.e = 12;
                                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                            return "群公告内容输入失败";
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.e = 8;
                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    Object v1_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("编辑").w0(1);
                                    v6.a = v10_1;
                                    v6.b = v3_7;
                                    v6.e = 4;
                                    v1_5 = v1_11.l0(2000, v6);
                                    if (v1_5 != v2_2) {
                                        v13_3 = v10_1;
                                        v10_3 = v3_7;
                                        int v3_10 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v3_10 == 0) {
                                            v6.a = v13_3;
                                            v6.b = v10_3;
                                            v6.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                v3_14 = v10_3;
                                                Object v1_18 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                v6.a = v13_3;
                                                v6.b = v3_14;
                                                v6.e = 7;
                                                v4_2 = 4000;
                                                v1_5 = v1_18.l0(4000, v6);
                                                if (v1_5 != v2_2) {
                                                    v3_8 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                    v1_7 = v3_14;
                                                    v10_1 = v13_3;
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            v6.a = v13_3;
                                            v6.b = v10_3;
                                            v6.e = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 3, 0) != v2_2) {
                                                v3_12 = v10_3;
                                                v10_4 = v13_3;
                                                v13_3 = v10_4;
                                                v10_3 = v3_12;
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return "未找到群公告入口";
                    }
                } else {
                    return v2_2;
                }
            case 1:
                int v3_1 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v3_2 = v1_5;
                v1_1 = v3_1;
                break;
            case 2:
                v3_7 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_7 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_7 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_12 = ((String) v6.b);
                v10_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v3_14 = ((String) v6.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v3_14 = ((String) v6.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                v3_16 = ((String) v6.b);
                int v13_9 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_1 = v13_9;
                v13_5 = 4000;
                break;
            case 10:
                v3_16 = ((String) v6.b);
                int v13_7 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_1 = v13_7;
                v13_5 = 4000;
                v4_4 = 2000;
                break;
            case 11:
                v3_16 = ((String) v6.b);
                int v4_10 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_1 = v4_10;
                v4_4 = 2000;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群公告内容输入失败";
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群公告内容输入失败";
            case 14:
                v3_17 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_4 = 2000;
                v7_5 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_4 = 2000;
                break;
            case 16:
                String v2_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v2_5;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_4 = 2000;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "未找到公告发布确认弹窗";
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_6 = 2000;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 23:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未找到群公告输入框";
    }

    private final Object G0(java.util.List p8, kotlin.coroutines.Continuation p9)
    {
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.K(com.yunke.helper.newScript.wechat.WechatGroupPicker.a, p8, 0, new com.yunke.helper.newScript.wechat.WechatAddGroupScript$u(this), p9, 2, 0);
    }

    private final Object H0(String p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$v)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$v(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$v) p21);
            int v3_18 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$v) p21).e;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$v) p21).e = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$v v6 = v2_1;
        Object v0_1;
        int v3_24;
        int v3_5;
        int v3_7;
        Object v1_42;
        int v8_1;
        int v8_6;
        int v3_1;
        Object v1_5 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v6.a = this;
                v1_42 = p20;
                v6.b = p20;
                v6.e = 1;
                v3_24 = this.q0("群聊名称", v6);
                if (v3_24 != v2_2) {
                    v8_6 = this;
                    if (v3_24 == 0) {
                        v6.a = v8_6;
                        v6.b = v1_42;
                        v6.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                            v3_1 = v1_42;
                            Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("修改群聊名称").w0(1);
                            v6.a = v8_6;
                            v6.b = v3_1;
                            v6.e = 3;
                            v1_5 = v1_4.l0(5000, v6);
                            if (v1_5 != v2_2) {
                                if (v1_5 != null) {
                                    Object v1_8 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                    v6.a = v8_6;
                                    v6.b = v3_1;
                                    v6.e = 5;
                                    v1_5 = v1_8.l0(5000, v6);
                                    if (v1_5 != v2_2) {
                                        int v10_4 = v3_1;
                                        int v11 = v8_6;
                                        int v3_4 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v3_4 != 0) {
                                            v6.a = v11;
                                            v6.b = v10_4;
                                            v6.e = 7;
                                            v0_1 = 0;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6, 3, 0) != v2_2) {
                                                v3_5 = v10_4;
                                                v8_1 = v11;
                                                v6.a = v8_1;
                                                v6.b = v3_5;
                                                v6.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                    Object v1_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                    v6.a = v8_1;
                                                    v6.b = v3_5;
                                                    v6.e = 9;
                                                    v1_5 = v1_16.l0(4000, v6);
                                                    if (v1_5 != v2_2) {
                                                        Object v1_17 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                        if (v1_17 != null) {
                                                            if (v1_17.H0(v3_5)) {
                                                                v6.a = v8_1;
                                                                v6.b = v0_1;
                                                                v6.e = 12;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                    v3_7 = v8_1;
                                                                    v6.a = v0_1;
                                                                    v6.e = 13;
                                                                    v1_5 = v3_7.r0("完成", v6);
                                                                    if (v1_5 != v2_2) {
                                                                        Object v1_23 = ((String) v1_5);
                                                                        if (v1_23 == null) {
                                                                            Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                                                            v6.e = 15;
                                                                            if (v1_27.l0(5000, v6) != v2_2) {
                                                                                v6.e = 16;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                    return v0_1;
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            v6.a = v1_23;
                                                                            v6.e = 14;
                                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                                return v1_23;
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                v6.a = v0_1;
                                                                v6.b = v0_1;
                                                                v6.e = 11;
                                                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                    return "群名输入失败";
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            v6.a = v0_1;
                                                            v6.b = v0_1;
                                                            v6.e = 10;
                                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                                return "群名输入失败";
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            v6.a = 0;
                                            v6.b = 0;
                                            v6.e = 6;
                                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                                return "未找到群名输入框";
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.e = 4;
                                    if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.g(v6) != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return "未找到群聊名称入口";
                    }
                } else {
                    return v2_2;
                }
            case 1:
                int v3_23 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v3_24 = v1_5;
                v1_42 = v3_23;
                break;
            case 2:
                v3_1 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v3_1 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
                v3_1 = ((String) v6.b);
                v8_6 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "未找到群名输入框";
            case 7:
                v3_5 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 8:
                v3_5 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 9:
                v3_5 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群名输入失败";
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "群名输入失败";
            case 12:
                v3_7 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 14:
                String v2_6 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v2_6;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_1 = 0;
                return v0_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未进入修改群聊名称页";
    }

    private final Object I0(com.yunke.common.net.entity.GroupSettingEntity p25, kotlin.coroutines.Continuation p26)
    {
        int v2_1;
        if (!(p26 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$w)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$w(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$w) p26);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$w) p26).m;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$w) p26).m = (v3_2 - -2147483648);
            }
        }
        int v11_0;
        java.util.Iterator v1_52;
        boolean v25_6;
        java.util.LinkedHashSet v9_2;
        com.yunke.common.net.request.GroupOperateLogsBody v0_73;
        int v11_4;
        java.util.Iterator v13_12;
        int v11_6;
        StringBuilder v26_2;
        StringBuilder v26_3;
        int v4_0;
        com.yunke.common.net.request.GroupOperateLogsBody v0_7;
        int v11_11;
        int v4_1;
        int v4_2;
        int v11_14;
        int v4_4;
        java.util.LinkedHashMap v14_4;
        int v4_5;
        int v8_5;
        int v11_20;
        com.yunke.common.net.request.GroupOperateLogsBody v0_17;
        int v4_11;
        java.util.Iterator v1_2;
        com.yunke.common.net.request.GroupOperateLogsBody v0_18;
        java.util.Iterator v1_3;
        com.yunke.common.net.request.GroupOperateLogsBody v0_19;
        int v11_23;
        java.util.Iterator v1_4;
        java.util.List v15_3;
        com.yunke.common.net.request.GroupOperateLogsBody v0_20;
        int v8_13;
        java.util.Iterator v1_6;
        int v8_14;
        int v11_27;
        int v8_15;
        int v4_17;
        boolean v12_1;
        int v10_9;
        java.util.Iterator v1_13;
        int v2_2;
        int v10_11;
        java.util.Iterator v1_16;
        int v8_25;
        java.util.Iterator v1_18;
        int v10_16;
        StringBuilder v21_0;
        java.util.Iterator v1_22;
        int v10_19;
        boolean v12_12;
        java.util.Iterator v1_25;
        String v5_4;
        boolean v12_16;
        java.util.Iterator v1_28;
        int v10_25;
        java.util.Iterator v1_30;
        com.yunke.common.net.request.GroupOperateLogsBody v0_46;
        java.util.Iterator v1_31;
        int v10_28;
        java.util.Iterator v1_33;
        java.util.Iterator v1_34;
        int v10_31;
        java.util.Iterator v1_36;
        java.util.Iterator v1_37;
        String v6_2;
        String v6_3;
        boolean v12_30;
        int v8_49;
        java.util.Iterator v1_41;
        int v22_1;
        boolean v12_32;
        boolean v12_33;
        int v10_42;
        java.util.Iterator v13_1;
        java.util.Iterator v13_2;
        StringBuilder v7_2;
        boolean v25_1;
        int v22_0;
        StringBuilder v7_4;
        boolean v25_2;
        java.util.Iterator v1_15 = v2_1.k;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_3 = "---";
        java.util.Iterator v13_0 = "更多功能";
        int v8_12 = "label";
        java.util.LinkedHashSet v9_0 = "发起群聊";
        switch (v2_1.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_15);
                this.h = 0;
                this.i = 0;
                this.j = 0;
                this.k.clear();
                this.l = 0;
                this.m.clear();
                this.n.clear();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发起群聊，请勿操作屏幕");
                v11_4 = 0;
                v4_2 = v2_1;
                v1_6 = "未找到发起群聊入口";
                v10_11 = 1;
                v2_2 = p25;
                v25_1 = this;
                if (v10_11 >= 3) {
                    v21_0 = v8_12;
                    v10_31 = v1_6;
                    v1_36 = v25_1;
                    if (v11_4 != 0) {
                        String v6_4;
                        com.yunke.common.net.request.GroupOperateLogsBody v0_59 = v2_2.getMembers();
                        if (v0_59 == null) {
                            v6_4 = 0;
                        } else {
                            v6_4 = new java.util.ArrayList();
                            com.yunke.common.net.request.GroupOperateLogsBody v0_60 = v0_59.iterator();
                            while (v0_60.hasNext()) {
                                StringBuilder v7_0 = v0_60.next();
                                int v8_2 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_0);
                                if ((v8_2.getType() == 6) || (v8_2.getType() == 4)) {
                                    int v8_3 = v8_2.getNickname();
                                    if ((v8_3 != 0) && (v8_3.length() != 0)) {
                                        v6_4.add(v7_0);
                                    }
                                }
                            }
                        }
                        if (v6_4 == null) {
                            v6_4 = kotlin.collections.CollectionsKt.emptyList();
                        }
                        StringBuilder v7_6;
                        com.yunke.common.net.request.GroupOperateLogsBody v0_61 = v2_2.getMembers();
                        if (v0_61 == null) {
                            v7_6 = 0;
                        } else {
                            v7_6 = new java.util.ArrayList();
                            com.yunke.common.net.request.GroupOperateLogsBody v0_62 = v0_61.iterator();
                            while (v0_62.hasNext()) {
                                int v8_0 = v0_62.next();
                                int v10_1 = ((com.yunke.common.net.entity.GroupFriendsEntity) v8_0);
                                if ((v10_1.getType() == 3) || (v10_1.getType() == 5)) {
                                    int v10_2 = v10_1.getNickname();
                                    if ((v10_2 != 0) && (v10_2.length() != 0)) {
                                        v7_6.add(v8_0);
                                    }
                                }
                            }
                        }
                        if (v7_6 == null) {
                            v7_6 = kotlin.collections.CollectionsKt.emptyList();
                        }
                        if ((!v6_4.isEmpty()) || (!v7_6.isEmpty())) {
                            v1_36.o.clear();
                            v13_12 = kotlin.collections.CollectionsKt.sortedWith(v7_6, new com.yunke.helper.newScript.wechat.WechatAddGroupScript$startPickerAndChoose$$inlined$sortedByDescending$1()).iterator();
                            v11_27 = v2_2;
                            v2_1 = v4_2;
                            v10_42 = v6_4;
                            v14_4 = new java.util.LinkedHashMap();
                            v6_3 = 40;
                            v12_33 = 0;
                            while (v13_12.hasNext()) {
                                com.yunke.common.net.request.GroupOperateLogsBody v0_82 = ((com.yunke.common.net.entity.GroupFriendsEntity) v13_12.next());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_82, "person");
                                v7_4 = v1_36.z0(v0_82);
                                if (!v1_36.o.contains(v7_4)) {
                                    if (v6_3 > null) {
                                        int v4_22 = ((Boolean) v14_4.get(v7_4));
                                        if (v4_22 == 0) {
                                            int v8_53 = v0_82.getNickname();
                                            v26_3 = v5_3;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_53, "person.nickname");
                                            String v5_10 = v0_82.getType();
                                            v2_1.a = v1_36;
                                            v2_1.b = v11_27;
                                            v2_1.c = v10_42;
                                            v2_1.d = v14_4;
                                            v2_1.e = v13_12;
                                            v2_1.f = v0_82;
                                            v2_1.g = v7_4;
                                            v2_1.h = v6_3;
                                            v2_1.i = v12_33;
                                            boolean v25_9 = v0_82;
                                            v2_1.m = 19;
                                            com.yunke.common.net.request.GroupOperateLogsBody v0_84 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.l(v8_53, v5_10, v9_0, v2_1);
                                            if (v0_84 != v3_1) {
                                                v1_52 = v0_84;
                                                v0_73 = v1_36;
                                                v4_17 = v12_33;
                                                v12_32 = v25_9;
                                                String v16_1;
                                                java.util.Iterator v1_66 = ((Boolean) v1_52).booleanValue();
                                                v14_4.put(v7_4, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_66));
                                                String v5_12 = v0_73.v();
                                                int v8_54 = v12_32.getNickname();
                                                boolean v25_10 = v1_66;
                                                java.util.Iterator v1_67 = v12_32.getType();
                                                if (!v25_10) {
                                                    v16_1 = "失败";
                                                } else {
                                                    v16_1 = "成功";
                                                }
                                                java.util.LinkedHashSet v17_1 = v2_1;
                                                int v2_6 = v16_1;
                                                String v16_2 = v4_17;
                                                int v4_27 = new StringBuilder();
                                                com.yunke.helper.newScript.wechat.WechatAddGroupScript$x v18_1 = v9_0;
                                                v4_27.append("---建群选人：");
                                                v4_27.append(v8_54);
                                                v4_27.append(" type=");
                                                v4_27.append(v1_67);
                                                v4_27.append(" 结果=");
                                                v4_27.append(v2_6);
                                                v4_27.append(" 剩余预算=");
                                                v4_27.append(v6_3);
                                                com.yunke.util.j.c(v5_12, v4_27.toString());
                                                if (!v25_10) {
                                                    java.util.Iterator v1_71 = v0_73.k;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_32, "person");
                                                    v1_71.add(v0_73.A0(v12_32, 2));
                                                    v5_3 = v26_3;
                                                    v1_36 = v0_73;
                                                    v12_33 = v16_2;
                                                    v2_1 = v17_1;
                                                    v9_0 = v18_1;
                                                } else {
                                                    v0_73.o.add(v7_4);
                                                    v6_3--;
                                                    v0_73.l = 1;
                                                    java.util.Iterator v1_73 = v0_73.k;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_32, "person");
                                                    v1_73.add(v0_73.A0(v12_32, 1));
                                                    v5_3 = v26_3;
                                                    v1_36 = v0_73;
                                                    v2_1 = v17_1;
                                                    v9_0 = v18_1;
                                                    v12_33 = 1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            if (v4_22.booleanValue()) {
                                                v1_36.l = 1;
                                            }
                                            int v4_29;
                                            if (!v4_22.booleanValue()) {
                                                v4_29 = 2;
                                            } else {
                                                v4_29 = 1;
                                            }
                                            v1_36.k.add(v1_36.A0(v0_82, v4_29));
                                        }
                                    } else {
                                        v1_36.m.add(v0_82);
                                    }
                                } else {
                                    v1_36.l = 1;
                                    v1_36.k.add(v1_36.A0(v0_82, 1));
                                }
                            }
                            v26_2 = v5_3;
                            v0_46 = v10_42.iterator();
                            v4_11 = v1_36;
                            v15_3 = v6_3;
                            v6_2 = v12_33;
                            while (v0_46.hasNext()) {
                                java.util.LinkedHashMap v14_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_46.next());
                                if (v15_3 > null) {
                                    v5_4 = v21_0;
                                    java.util.Iterator v1_56 = new java.util.LinkedHashSet();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_6, v5_4);
                                    StringBuilder v7_11 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$x(v4_11, v14_6, 0);
                                    v2_1.a = v4_11;
                                    v2_1.b = v11_27;
                                    v2_1.c = v0_46;
                                    v2_1.d = v14_6;
                                    v2_1.e = v1_56;
                                    v2_1.f = 0;
                                    v2_1.g = 0;
                                    v2_1.h = v15_3;
                                    v2_1.i = v6_2;
                                    v2_1.j = v15_3;
                                    v2_1.m = 20;
                                    java.util.LinkedHashSet v17_0 = v1_56;
                                    v1_15 = com.yunke.helper.newScript.wechat.WechatGroupPicker.a.j(v14_6, v15_3, "发起群聊", v17_0, v7_11, v2_1);
                                    if (v1_15 != v3_1) {
                                        v12_30 = v14_6;
                                        v7_2 = v15_3;
                                        v9_2 = v17_0;
                                        while(true) {
                                            java.util.Iterator v1_58 = ((Number) v1_15).intValue();
                                            int v8_48 = v4_11.v();
                                            int v10_43 = v12_30.getNickname();
                                            java.util.Iterator v13_16 = new StringBuilder();
                                            v13_16.append("---建群标签：");
                                            v13_16.append(v10_43);
                                            v13_16.append(" 申请=");
                                            v13_16.append(v15_3);
                                            v13_16.append(" 实勾=");
                                            v13_16.append(v1_58);
                                            com.yunke.util.j.c(v8_48, v13_16.toString());
                                            if (v1_58 > null) {
                                                String v6_7 = (v7_2 - v1_58);
                                                v4_11.l = 1;
                                                StringBuilder v7_12 = v4_11.k;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_30, v5_4);
                                                v7_12.add(v4_11.A0(v12_30, 1));
                                                StringBuilder v7_13 = v9_2.iterator();
                                                while (v7_13.hasNext()) {
                                                    java.util.LinkedHashSet v9_5 = ((String) v7_13.next());
                                                    int v10_48 = v4_11.o;
                                                    java.util.LinkedHashMap v14_9 = new StringBuilder();
                                                    v14_9.append("3:");
                                                    v14_9.append(v9_5);
                                                    v10_48.add(v14_9.toString());
                                                }
                                                if (v1_58 >= v15_3) {
                                                    v4_11.n.add(v12_30);
                                                }
                                                v21_0 = v5_4;
                                                v15_3 = v6_7;
                                                v6_2 = 1;
                                            } else {
                                                java.util.Iterator v1_62 = v4_11.k;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_30, v5_4);
                                                v1_62.add(v4_11.A0(v12_30, 3));
                                                v21_0 = v5_4;
                                                v15_3 = v7_2;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    java.util.Iterator v1_63 = v4_11.n;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_6, v21_0);
                                    v1_63.add(v14_6);
                                }
                            }
                            if (v6_2 != null) {
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                                com.yunke.common.net.request.GroupOperateLogsBody v0_72 = v4_11.v();
                                java.util.Iterator v1_49 = v11_27.getNickname();
                                String v5_6 = new StringBuilder();
                                v5_6.append("---建群失败：标签+人一个都没选中 group=");
                                v5_6.append(v1_49);
                                v5_6.append(v26_2);
                                com.yunke.util.j.c(v0_72, v5_6.toString());
                                v2_1.a = v4_11;
                                v8_15 = 0;
                                v2_1.b = 0;
                                v2_1.c = 0;
                                v2_1.d = 0;
                                v2_1.e = 0;
                                v2_1.f = 0;
                                v2_1.g = 0;
                                v2_1.m = 21;
                                if (v4_11.D0(v11_27, 2, v2_1) != v3_1) {
                                    v2_1.a = v8_15;
                                    v2_1.m = 22;
                                    if (v4_11.o0(v2_1) != v3_1) {
                                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未选中任何成员");
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            com.yunke.common.net.request.GroupOperateLogsBody v0_87 = v1_36.v();
                            String v6_8 = v2_2.getNickname();
                            StringBuilder v7_17 = new StringBuilder();
                            v7_17.append("---建群：无可选成员(仅下发type1/2或空昵称) group=");
                            v7_17.append(v6_8);
                            v7_17.append("---");
                            com.yunke.util.j.c(v0_87, v7_17.toString());
                            v4_2.a = v1_36;
                            v8_49 = 0;
                            v4_2.b = 0;
                            v4_2.c = 0;
                            v4_2.d = 0;
                            v4_2.m = 17;
                            if (v1_36.D0(v2_2, 2, v4_2) != v3_1) {
                                v2_1 = v4_2;
                                v2_1.a = v8_49;
                                v2_1.m = 18;
                                if (v1_36.o0(v2_1) != v3_1) {
                                    return new com.yunke.helper.newScript.core.StepResult$FailedSkip("无可选成员");
                                } else {
                                    return v3_1;
                                }
                            } else {
                                return v3_1;
                            }
                        }
                    } else {
                        com.yunke.common.net.request.GroupOperateLogsBody v0_8 = v1_36.v();
                        String v5_1 = new StringBuilder();
                        v5_1.append("---建群：入口链2轮仍失败---");
                        v5_1.append(v10_31);
                        com.yunke.util.j.c(v0_8, v5_1.toString());
                        v4_2.a = v1_36;
                        v4_2.b = v10_31;
                        v8_5 = 0;
                        v4_2.c = 0;
                        v4_2.d = 0;
                        v4_2.m = 15;
                        if (v1_36.D0(v2_2, 3, v4_2) != v3_1) {
                            v2_1 = v4_2;
                            v4_0 = v1_36;
                            v1_3 = v10_31;
                            v2_1.a = v1_3;
                            v2_1.b = v8_5;
                            v2_1.m = 16;
                            if (v4_0.o0(v2_1) != v3_1) {
                                return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v1_3);
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    if (v10_11 <= 1) {
                        v21_0 = v8_12;
                        v10_28 = v1_6;
                        v1_34 = v10_11;
                        v11_23 = v2_2;
                        v2_1 = v4_2;
                        v4_5 = v11_4;
                        v12_16 = v25_1;
                        com.yunke.common.net.request.GroupOperateLogsBody v0_32 = com.yunke.rpa.api.By.a.q("android.widget.Button").v(v13_0).w0(1);
                        v2_1.a = v12_16;
                        v2_1.b = v11_23;
                        v2_1.c = v10_28;
                        v2_1.d = 0;
                        v2_1.h = v4_5;
                        v2_1.i = v1_34;
                        v2_1.m = 3;
                        boolean v25_5 = v10_28;
                        int v22_2 = v11_23;
                        com.yunke.common.net.request.GroupOperateLogsBody v0_33 = v0_32.l0(2000, v2_1);
                        if (v0_33 != v3_1) {
                            v1_33 = v0_33;
                            v0_20 = v1_34;
                            v10_25 = v25_5;
                            v11_20 = v22_2;
                            v1_37 = ((com.yunke.rpa.uni.UiObject) v1_33);
                            if (v1_37 != null) {
                                v25_6 = v12_16;
                                v12_12 = v11_20;
                                v0_7 = v0_20;
                                v8_25 = v10_25;
                                v4_4 = v4_5;
                                if (v1_37 != null) {
                                    int v10_35 = v25_6;
                                    v2_1.a = v10_35;
                                    v2_1.b = v12_12;
                                    v2_1.c = v8_25;
                                    v2_1.d = v1_37;
                                    v2_1.h = v4_4;
                                    v2_1.i = v0_7;
                                    v2_1.m = 6;
                                    if (v1_37.z(1, 1, v2_1) != v3_1) {
                                        v10_19 = v1_37;
                                        v1_28 = v10_35;
                                        v11_14 = v8_25;
                                        v0_19 = v0_7;
                                        v2_1.a = v1_28;
                                        v2_1.b = v12_12;
                                        v2_1.c = v11_14;
                                        v2_1.d = v10_19;
                                        v2_1.h = v4_4;
                                        v2_1.i = v0_19;
                                        v2_1.m = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                            v4_1 = v4_4;
                                            v1_25 = v1_28;
                                            v0_18 = v0_19;
                                            v22_0 = v13_0;
                                            int v8_35 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发起群聊").w0(1);
                                            v2_1.a = v1_25;
                                            v2_1.b = v12_12;
                                            v2_1.c = v11_14;
                                            v2_1.d = v10_19;
                                            v2_1.h = v4_1;
                                            v2_1.i = v0_18;
                                            v2_1.m = 8;
                                            v25_2 = v0_18;
                                            v13_2 = v1_25;
                                            int v8_36 = v8_35.l0(3000, v2_1);
                                            if (v8_36 != v3_1) {
                                                v1_22 = v8_36;
                                                com.yunke.common.net.request.GroupOperateLogsBody v0_45 = v25_2;
                                                java.util.Iterator v1_39 = ((com.yunke.rpa.uni.UiObject) v1_22);
                                                if (v1_39 != null) {
                                                    v0_17 = v11_14;
                                                    v8_13 = v0_45;
                                                    v1_41 = v1_39;
                                                    v13_1 = v12_12;
                                                    v12_1 = v13_2;
                                                    if (v1_41 != null) {
                                                        v2_1.a = v12_1;
                                                        v2_1.b = v13_1;
                                                        v2_1.c = v0_17;
                                                        v2_1.d = 0;
                                                        v2_1.h = v4_1;
                                                        v2_1.i = v8_13;
                                                        v2_1.m = 12;
                                                        if (v1_41.z(1, 1, v2_1) != v3_1) {
                                                            v10_9 = v0_17;
                                                            v1_13 = v8_13;
                                                            v11_6 = v13_1;
                                                            v2_1.a = v12_1;
                                                            v2_1.b = v11_6;
                                                            v2_1.c = v10_9;
                                                            v2_1.h = v4_1;
                                                            v2_1.i = v1_13;
                                                            v2_1.m = 13;
                                                            if (kotlinx.coroutines.DelayKt.delay(2500, v2_1) != v3_1) {
                                                                v1_4 = v1_13;
                                                                com.yunke.common.net.request.GroupOperateLogsBody v0_57 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发起群聊").w0(1);
                                                                v2_1.a = v12_1;
                                                                v2_1.b = v11_6;
                                                                v2_1.c = v10_9;
                                                                v2_1.h = v4_1;
                                                                v2_1.i = v1_4;
                                                                v2_1.m = 14;
                                                                int v8_43 = v10_9;
                                                                java.util.Iterator v13_13 = v11_6;
                                                                com.yunke.common.net.request.GroupOperateLogsBody v0_58 = v0_57.l0(5000, v2_1);
                                                                if (v0_58 != v3_1) {
                                                                    v1_2 = v0_58;
                                                                    v0_7 = v1_4;
                                                                    v10_31 = v8_43;
                                                                    v11_0 = v13_13;
                                                                    if (v1_2 != null) {
                                                                        v4_2 = v2_1;
                                                                        v2_2 = v11_0;
                                                                        v1_36 = v12_1;
                                                                        v11_4 = 1;
                                                                    } else {
                                                                        java.util.Iterator v1_5 = v12_1.v();
                                                                        int v8_7 = new StringBuilder();
                                                                        v8_7.append("---建群：第");
                                                                        v8_7.append(v0_7);
                                                                        v8_7.append("轮点[发起群聊]后未进入选人页---");
                                                                        com.yunke.util.j.c(v1_5, v8_7.toString());
                                                                        v1_6 = "未进入发起群聊页";
                                                                        v4_2 = v2_1;
                                                                        v2_2 = v11_0;
                                                                        v11_4 = v4_1;
                                                                    }
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        com.yunke.common.net.request.GroupOperateLogsBody v0_15 = v12_1.v();
                                                        java.util.Iterator v1_8 = new StringBuilder();
                                                        v1_8.append("---建群：第");
                                                        v1_8.append(v8_13);
                                                        v1_8.append("轮弹窗里未找到[发起群聊]入口---");
                                                        com.yunke.util.j.c(v0_15, v1_8.toString());
                                                        v11_4 = v4_1;
                                                        v0_7 = v8_13;
                                                        v1_6 = "未找到发起群聊入口";
                                                        v4_2 = v2_1;
                                                        v2_2 = v13_1;
                                                    }
                                                } else {
                                                    v2_1.a = v13_2;
                                                    v2_1.b = v12_12;
                                                    v2_1.c = v11_14;
                                                    v2_1.d = 0;
                                                    v2_1.h = v4_1;
                                                    v2_1.i = v0_45;
                                                    v2_1.m = 9;
                                                    if (v10_19.z(1, 1, v2_1) != v3_1) {
                                                        v1_18 = v0_45;
                                                        v10_16 = v11_14;
                                                        v11_11 = v12_12;
                                                        v12_1 = v13_2;
                                                        v2_1.a = v12_1;
                                                        v2_1.b = v11_11;
                                                        v2_1.c = v10_16;
                                                        v2_1.h = v4_1;
                                                        v2_1.i = v1_18;
                                                        v2_1.m = 10;
                                                        v8_13 = v1_18;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                                            java.util.Iterator v1_44 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发起群聊").w0(1);
                                                            v2_1.a = v12_1;
                                                            v2_1.b = v11_11;
                                                            v2_1.c = v10_16;
                                                            v2_1.h = v4_1;
                                                            v2_1.i = v8_13;
                                                            v2_1.m = 11;
                                                            v0_17 = v10_16;
                                                            v13_1 = v11_11;
                                                            v1_16 = v1_44.l0(3000, v2_1);
                                                            if (v1_16 != v3_1) {
                                                                v1_41 = ((com.yunke.rpa.uni.UiObject) v1_16);
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    java.util.Iterator v1_10 = v25_6.v();
                                    int v8_10 = new StringBuilder();
                                    v8_10.append("---建群：第");
                                    v8_10.append(v0_7);
                                    v8_10.append("轮未找到首页[更多功能+]入口---");
                                    com.yunke.util.j.c(v1_10, v8_10.toString());
                                    v11_4 = v4_4;
                                    v22_0 = v13_0;
                                    v1_6 = "未找到发起群聊入口";
                                    v4_2 = v2_1;
                                    v2_2 = v12_12;
                                    v12_1 = v25_6;
                                }
                            } else {
                                v2_1.a = v12_16;
                                v2_1.b = v11_20;
                                v2_1.c = v10_25;
                                v2_1.h = v4_5;
                                v2_1.i = v0_20;
                                v2_1.m = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                    v1_31 = v0_20;
                                    v4_4 = v4_5;
                                    com.yunke.common.net.request.GroupOperateLogsBody v0_39 = com.yunke.rpa.api.By.a.q("android.widget.Button").v(v13_0).w0(1);
                                    v2_1.a = v12_16;
                                    v2_1.b = v11_20;
                                    v2_1.c = v10_25;
                                    v2_1.h = v4_4;
                                    v2_1.i = v1_31;
                                    v2_1.m = 5;
                                    v22_1 = v10_25;
                                    boolean v25_7 = v11_20;
                                    com.yunke.common.net.request.GroupOperateLogsBody v0_40 = v0_39.l0(2000, v2_1);
                                    if (v0_40 != v3_1) {
                                        v1_30 = v0_40;
                                        v0_7 = v1_31;
                                        v8_14 = v25_7;
                                        v1_37 = ((com.yunke.rpa.uni.UiObject) v1_30);
                                        v25_6 = v12_16;
                                        v12_12 = v8_14;
                                        v8_25 = v22_1;
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        boolean v12_25 = v25_1.v();
                        com.yunke.common.net.request.GroupOperateLogsBody v0_24 = new StringBuilder();
                        v21_0 = v8_12;
                        v0_24.append("---建群入口：第");
                        v0_24.append(v10_11);
                        v0_24.append("轮重试（回首页复位）上轮失败=");
                        v0_24.append(v1_6);
                        com.yunke.util.j.c(v12_25, v0_24.toString());
                        com.yunke.common.net.request.GroupOperateLogsBody v0_26 = v25_1;
                        v4_2.a = v0_26;
                        v4_2.b = v2_2;
                        v4_2.c = v1_6;
                        v4_2.d = 0;
                        v4_2.h = v11_4;
                        v4_2.i = v10_11;
                        v4_2.m = 1;
                        if (v0_26.o0(v4_2) != v3_1) {
                            v10_28 = v1_6;
                            v1_34 = v10_11;
                            v11_23 = v2_2;
                            v2_1 = v4_2;
                            v4_5 = v11_4;
                            v12_16 = v0_26;
                            v2_1.a = v12_16;
                            v2_1.b = v11_23;
                            v2_1.c = v10_28;
                            v2_1.h = v4_5;
                            v2_1.i = v1_34;
                            v2_1.m = 2;
                            if (com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a.b(v2_1) != v3_1) {
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    }
                }
            case 1:
                v1_34 = v2_1.i;
                v4_5 = v2_1.h;
                v10_28 = ((String) v2_1.c);
                v11_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                break;
            case 2:
                v1_34 = v2_1.i;
                v4_5 = v2_1.h;
                v10_28 = ((String) v2_1.c);
                v11_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                break;
            case 3:
                StringBuilder v21_11 = v1_15;
                java.util.Iterator v1_32 = v2_1.i;
                v4_5 = v2_1.h;
                v10_25 = ((String) v2_1.c);
                v11_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_11);
                v0_20 = v1_32;
                v1_33 = v21_11;
                v21_0 = "label";
                break;
            case 4:
                v1_31 = v2_1.i;
                v4_4 = v2_1.h;
                v10_25 = ((String) v2_1.c);
                v11_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                break;
            case 5:
                StringBuilder v21_9 = v1_15;
                java.util.Iterator v1_29 = v2_1.i;
                v4_4 = v2_1.h;
                int v10_23 = ((String) v2_1.c);
                int v11_18 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_9);
                v0_7 = v1_29;
                v22_1 = v10_23;
                v1_30 = v21_9;
                v21_0 = "label";
                v8_14 = v11_18;
                break;
            case 6:
                v4_4 = v2_1.h;
                v10_19 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v11_14 = ((String) v2_1.c);
                v12_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                boolean v25_4 = v2_1.i;
                v1_28 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v0_19 = v25_4;
                v21_0 = "label";
                break;
            case 7:
                v4_1 = v2_1.h;
                v10_19 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v11_14 = ((String) v2_1.c);
                v12_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                boolean v25_3 = v2_1.i;
                v1_25 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v0_18 = v25_3;
                v21_0 = "label";
                break;
            case 8:
                StringBuilder v21_6 = v1_15;
                v4_1 = v2_1.h;
                v10_19 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v11_14 = ((String) v2_1.c);
                v12_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v25_2 = v2_1.i;
                java.util.Iterator v1_21 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_6);
                v22_0 = "更多功能";
                v13_2 = v1_21;
                v1_22 = v21_6;
                v21_0 = "label";
                break;
            case 9:
                v1_18 = v2_1.i;
                v4_1 = v2_1.h;
                v10_16 = ((String) v2_1.c);
                v11_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                v22_0 = "更多功能";
                break;
            case 10:
                java.util.Iterator v1_17 = v2_1.i;
                v4_1 = v2_1.h;
                v10_16 = ((String) v2_1.c);
                v11_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                v22_0 = "更多功能";
                v8_13 = v1_17;
                break;
            case 11:
                StringBuilder v21_3 = v1_15;
                java.util.Iterator v1_14 = v2_1.i;
                v4_1 = v2_1.h;
                int v10_14 = ((String) v2_1.c);
                int v11_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_3);
                v8_13 = v1_14;
                v1_16 = v21_3;
                v21_0 = "label";
                v0_17 = v10_14;
                v22_0 = "更多功能";
                v13_1 = v11_9;
                break;
            case 12:
                v1_13 = v2_1.i;
                v4_1 = v2_1.h;
                v10_9 = ((String) v2_1.c);
                v11_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                v22_0 = "更多功能";
                break;
            case 13:
                v1_4 = v2_1.i;
                v4_1 = v2_1.h;
                v10_9 = ((String) v2_1.c);
                v11_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v21_0 = "label";
                v22_0 = "更多功能";
                break;
            case 14:
                StringBuilder v21_20 = v1_15;
                java.util.Iterator v1_74 = v2_1.i;
                v4_1 = v2_1.h;
                v10_31 = ((String) v2_1.c);
                v11_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_20);
                v0_7 = v1_74;
                v22_0 = "更多功能";
                v1_2 = v21_20;
                v21_0 = "label";
                break;
            case 15:
                v1_3 = ((String) v2_1.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v8_5 = 0;
                break;
            case 16:
                v1_3 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v1_3);
            case 17:
                v1_36 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v8_49 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_15);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("无可选成员");
            case 19:
                v4_17 = v2_1.i;
                v6_3 = v2_1.h;
                v7_4 = ((String) v2_1.g);
                v12_32 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_1.f);
                v13_12 = ((java.util.Iterator) v2_1.e);
                v14_4 = ((java.util.Map) v2_1.d);
                v10_42 = ((java.util.List) v2_1.c);
                v11_27 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                StringBuilder v21_15 = v1_15;
                java.util.Iterator v1_47 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v21_15);
                v0_73 = v1_47;
                v26_3 = "---";
                v1_52 = v21_15;
                v21_0 = "label";
                break;
            case 20:
                int v4_13 = v2_1.j;
                v6_2 = v2_1.i;
                v7_2 = v2_1.h;
                v9_2 = ((java.util.Set) v2_1.e);
                v12_30 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_1.d);
                java.util.Iterator v13_4 = ((java.util.Iterator) v2_1.c);
                java.util.LinkedHashMap v14_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                java.util.List v15_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v15_3 = v4_13;
                v4_11 = v15_2;
                v26_2 = "---";
                v5_4 = "label";
                v0_46 = v13_4;
                v11_27 = v14_2;
                break;
            case 21:
                v4_11 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_15);
                v8_15 = 0;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_15);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未选中任何成员");
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v10_11 = (v0_7 + 1);
        v25_1 = v12_1;
        v8_12 = v21_0;
        v13_0 = v22_0;
    }

    private final Object J0(com.yunke.common.net.entity.GroupSettingEntity p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$y)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$y(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$y) p19);
            StringBuilder v3_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$y) p19).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$y) p19).f = (v3_4 - -2147483648);
            }
        }
        int v4_8;
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_19;
        int v8_4;
        int v4_4;
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_15;
        Object v1_2;
        int v8_0;
        int v4_0;
        com.yunke.helper.newScript.wechat.WechatAddGroupScript v13_1;
        int v4_2;
        String v2_6;
        Object v1_1 = v2_1.d;
        StringBuilder v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                Object v1_56 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("完成").w0(1);
                v2_1.a = this;
                v4_0 = p18;
                v2_1.b = p18;
                v2_1.f = 1;
                v1_1 = v1_56.l0(3000, v2_1);
                if (v1_1 != v3_1) {
                    v13_1 = this;
                    v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if (v1_2 != null) {
                        if (v1_2 != null) {
                            com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_3;
                            int v8_1 = v13_1.v();
                            String v14 = v1_2.Q0();
                            StringBuilder v15_1 = new StringBuilder();
                            v15_1.append("---提交建群：完成按钮文本=");
                            v15_1.append(v14);
                            com.yunke.util.j.c(v8_1, v15_1.toString());
                            com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_2 = v1_2.Q0();
                            if (v5_2 == null) {
                                v5_3 = "";
                            } else {
                                v5_3 = v5_2.toString();
                                if (v5_3 == null) {
                                }
                            }
                            int v8_3 = 0;
                            com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_4 = kotlin.text.Regex.find$default(new kotlin.text.Regex("完成[（(](\\d+)[）)]"), v5_3, 0, 2, 0);
                            if (v5_4 != null) {
                                com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_5 = v5_4.getGroupValues();
                                if (v5_5 != null) {
                                    com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_7 = ((String) v5_5.get(1));
                                    if (v5_7 != null) {
                                        com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_8 = kotlin.text.StringsKt.toIntOrNull(v5_7);
                                        if (v5_8 != null) {
                                            v8_3 = v5_8.intValue();
                                        }
                                    }
                                }
                            }
                            if (v8_3 >= 2) {
                                v2_1.a = v13_1;
                                v2_1.b = v4_0;
                                v2_1.f = 7;
                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v1_2, v2_1) != v3_1) {
                                    v8_4 = v13_1;
                                    v2_1.a = v8_4;
                                    v2_1.b = v4_0;
                                    v2_1.f = 8;
                                    if (v8_4.v0(v2_1) != v3_1) {
                                        v2_1.a = v8_4;
                                        v2_1.b = v4_0;
                                        v2_1.f = 9;
                                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.q(v2_1) != v3_1) {
                                            v2_1.a = v8_4;
                                            v2_1.b = v4_0;
                                            v2_1.f = 10;
                                            if (v8_4.v0(v2_1) != v3_1) {
                                                Object v1_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发起群聊").w0(1);
                                                v2_1.a = v8_4;
                                                v2_1.b = v4_0;
                                                v2_1.f = 11;
                                                v1_1 = v1_17.l0(2000, v2_1);
                                                if (v1_1 != v3_1) {
                                                    v5_15 = v4_0;
                                                    v4_2 = v8_4;
                                                    if (v1_1 == null) {
                                                        Object v1_19 = com.yunke.rpa.api.By.a.A("信息");
                                                        v2_1.a = v4_2;
                                                        v2_1.b = v5_15;
                                                        v2_1.f = 14;
                                                        v1_1 = v1_19.l0(8000, v2_1);
                                                        if (v1_1 != v3_1) {
                                                            if (((com.yunke.rpa.uni.UiObject) v1_1) != null) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群聊创建成功");
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            } else {
                                                                com.yunke.util.j.c(v4_2.v(), "---建群失败：提交后未进入新群聊页---");
                                                                v2_1.a = v4_2;
                                                                v2_1.b = 0;
                                                                v2_1.f = 15;
                                                                if (v4_2.D0(v5_15, 4, v2_1) != v3_1) {
                                                                    v2_1.a = 0;
                                                                    v2_1.f = 16;
                                                                    if (v4_2.o0(v2_1) != v3_1) {
                                                                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("建群后未进入新群聊页");
                                                                    } else {
                                                                        return v3_1;
                                                                    }
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(v4_2.v(), "---建群失败：点完成后仍停留发起群聊页(点击被吞?)---");
                                                        v2_1.a = v4_2;
                                                        v2_1.b = 0;
                                                        v2_1.f = 12;
                                                        if (v4_2.D0(v5_15, 4, v2_1) != v3_1) {
                                                            v2_1.a = 0;
                                                            v2_1.f = 13;
                                                            if (v4_2.o0(v2_1) != v3_1) {
                                                                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("点完成后未离开发起群聊页");
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                Object v1_38 = v13_1.v();
                                com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_17 = new StringBuilder();
                                v5_17.append("---建群失败：完成按钮选中");
                                v5_17.append(v8_3);
                                v5_17.append("人不足2人---");
                                com.yunke.util.j.c(v1_38, v5_17.toString());
                                v2_1.a = v13_1;
                                v2_1.b = 0;
                                v2_1.c = v8_3;
                                v2_1.f = 5;
                                if (v13_1.D0(v4_0, 4, v2_1) != v3_1) {
                                    v4_4 = v8_3;
                                    v5_19 = v13_1;
                                    v2_1.a = 0;
                                    v2_1.c = v4_4;
                                    v2_1.f = 6;
                                    if (v5_19.o0(v2_1) != v3_1) {
                                        v2_6 = v4_4;
                                        StringBuilder v3_3 = new StringBuilder();
                                        v3_3.append("选中");
                                        v3_3.append(v2_6);
                                        v3_3.append("人不足2人，无法建群");
                                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v3_3.toString());
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            com.yunke.util.j.c(v13_1.v(), "---建群失败：未找到[完成]按钮(可能0选中)---");
                            v2_1.a = v13_1;
                            v2_1.b = 0;
                            v2_1.f = 3;
                            if (v13_1.D0(v4_0, 4, v2_1) != v3_1) {
                                v4_8 = v13_1;
                                v2_1.a = 0;
                                v2_1.f = 4;
                                if (v4_8.o0(v2_1) != v3_1) {
                                } else {
                                    return v3_1;
                                }
                            } else {
                                return v3_1;
                            }
                        }
                    } else {
                        Object v1_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("完成").w0(1);
                        v2_1.a = v13_1;
                        v2_1.b = v4_0;
                        v2_1.f = 2;
                        v1_1 = v1_6.l0(2000, v2_1);
                        if (v1_1 != v3_1) {
                            v8_0 = v13_1;
                            v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            v13_1 = v8_0;
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v13_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v8_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v4_4 = v2_1.c;
                v5_19 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v2_6 = v2_1.c;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_3 = new StringBuilder();
                v3_3.append("选中");
                v3_3.append(v2_6);
                v3_3.append("人不足2人，无法建群");
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v3_3.toString());
            case 7:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v8_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v8_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v8_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v4_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v8_4 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                int v4_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_24 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_15 = v4_11;
                v4_2 = v5_24;
                break;
            case 12:
                v4_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("点完成后未离开发起群聊页");
            case 14:
                int v4_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                com.yunke.helper.newScript.wechat.WechatAddGroupScript v5_22 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_15 = v4_6;
                v4_2 = v5_22;
                break;
            case 15:
                v4_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("建群后未进入新群聊页");
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到完成按钮");
    }

    public static final synthetic com.yunke.common.net.request.GroupOperateLogsBody O(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupFriendsEntity p1, int p2)
    {
        return p0.n0(p1, p2);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q0(p1, p2);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r0(p1, p2);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s0(p1, p2);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t0(p1, p2);
    }

    public static final synthetic boolean V(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0)
    {
        return p0.l;
    }

    public static final synthetic java.util.List W(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0)
    {
        return p0.k;
    }

    public static final synthetic com.yunke.common.net.entity.TaskEntity X(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0)
    {
        return p0.e;
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic com.yunke.common.net.request.GroupOperateLogsBody a0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupFriendsEntity p1, String p2)
    {
        return p0.x0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y0(p1);
    }

    public static final synthetic void c0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic com.yunke.common.net.request.GroupOperateLogsBody d0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupFriendsEntity p1, int p2)
    {
        return p0.A0(p1, p2);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B0(p1, p2);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.C0(p1, p2);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.D0(p1, p2, p3);
    }

    public static final synthetic void h0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, boolean p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic Object i0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.F0(p1, p2);
    }

    public static final synthetic Object j0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.G0(p1, p2);
    }

    public static final synthetic Object k0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.H0(p1, p2);
    }

    public static final synthetic Object l0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.I0(p1, p2);
    }

    public static final synthetic Object m0(com.yunke.helper.newScript.wechat.WechatAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J0(p1, p2);
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody n0(com.yunke.common.net.entity.GroupFriendsEntity p3, int p4)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(2);
        v0_1.setObjectId(Integer.valueOf(p3.getId()));
        v0_1.setNickname(p3.getNickname());
        v0_1.setSetAdminStatus(p4);
        return v0_1;
    }

    private final Object o0(kotlin.coroutines.Continuation p5)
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

    private final Object p0(com.yunke.common.net.entity.GroupSettingEntity p15, kotlin.coroutines.Continuation p16)
    {
        java.util.List v2_1;
        if (!(p16 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$a(this, p16);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$a) p16);
            java.util.List v3_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$a) p16).c;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$a) p16).c = (v3_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$a v10 = v2_1;
        java.util.List v0_5 = v10.a;
        Object v13 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_2 = v10.c;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            if ((!this.m.isEmpty()) || (!this.n.isEmpty())) {
                if (!this.m.isEmpty()) {
                    java.util.List v0_13 = this.m;
                    java.util.List v2_5 = new java.util.ArrayList();
                    java.util.List v0_14 = v0_13.iterator();
                    while (v0_14.hasNext()) {
                        com.yunke.common.net.request.GroupOperateLogsBody v4_3 = v0_14.next();
                        if (this.o.contains(this.z0(((com.yunke.common.net.entity.GroupFriendsEntity) v4_3)))) {
                            v2_5.add(v4_3);
                        }
                    }
                    if (!v2_5.isEmpty()) {
                        java.util.List v0_17 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        com.yunke.common.net.request.GroupOperateLogsBody v4_6 = new java.util.ArrayList();
                        java.util.List v5_7 = v2_5.iterator();
                        while (v5_7.hasNext()) {
                            String v6_3 = ((com.yunke.common.net.entity.GroupFriendsEntity) v5_7.next()).getNickname();
                            if (v6_3 != null) {
                                v4_6.add(v6_3);
                            }
                        }
                        java.util.List v5_9 = new StringBuilder();
                        v5_9.append("续拉剔除已在群(本地记录已选中)：");
                        v5_9.append(v4_6);
                        v0_17.f(v5_9.toString());
                        java.util.List v0_18 = v2_5.iterator();
                        while (v0_18.hasNext()) {
                            com.yunke.common.net.request.GroupOperateLogsBody v4_1 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_18.next());
                            this.l = 1;
                            this.k.add(this.A0(v4_1, 1));
                        }
                        this.m.removeAll(v2_5);
                    }
                }
                java.util.List v0_21 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                java.util.List v2_8 = this.m.size();
                com.yunke.common.net.request.GroupOperateLogsBody v4_11 = this.n.size();
                java.util.List v5_12 = new StringBuilder();
                v5_12.append("首批未选完，继续批次拉入：");
                v5_12.append(v2_8);
                v5_12.append("人+");
                v5_12.append(v4_11);
                v5_12.append("标签");
                v0_21.f(v5_12.toString());
                java.util.List v2_12 = this.n;
                java.util.List v5_13 = this.m;
                com.yunke.common.net.request.GroupOperateLogsBody v4_14 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$b(this, 0);
                com.yunke.helper.newScript.wechat.WechatAddGroupScript$e v7_2 = v5_13;
                java.util.List v5_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$c(this, p15, 0);
                int v8_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$d(this, 0);
                int v9_0 = v7_2;
                com.yunke.helper.newScript.wechat.WechatAddGroupScript$e v7_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$e(this, p15, 0);
                v10.c = 1;
                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.i(com.yunke.helper.newScript.wechat.WechatGroupPicker.a, p15, v2_12, v9_0, v4_14, v5_1, v8_1, v7_1, 0, 0, v10, 384, 0) == v13) {
                    return v13;
                }
            } else {
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_5);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object q0(String p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.wechat.WechatGroupPicker.a.m(p2, p3);
    }

    private final Object r0(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$f)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$f(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$f) p11);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$f) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$f) p11).d = (v1_2 - -2147483648);
            }
        }
        StringBuilder v11_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                StringBuilder v11_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(p10).w0(1);
                v0_2.a = p10;
                v0_2.d = 1;
                v11_2 = v11_6.l0(3000, v0_2);
                if (v11_2 != v1_1) {
                    StringBuilder v11_7 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v11_7 == null) {
                        StringBuilder v11_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p10).w0(1);
                        v0_2.a = p10;
                        v0_2.d = 4;
                        v11_2 = v11_11.l0(2000, v0_2);
                        if (v11_2 != v1_1) {
                            StringBuilder v11_12 = ((com.yunke.rpa.uni.UiObject) v11_2);
                            if (v11_12 == null) {
                                StringBuilder v11_14 = new StringBuilder();
                                v11_14.append("未找到");
                                v11_14.append(p10);
                                v11_14.append("按钮");
                                return v11_14.toString();
                            } else {
                                v0_2.a = 0;
                                v0_2.d = 5;
                                if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v11_12, v0_2) != v1_1) {
                                    v0_2.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                                        return 0;
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        v0_2.a = 0;
                        v0_2.d = 2;
                        if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v11_7, v0_2) != v1_1) {
                            v0_2.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                p10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    private final Object s0(com.yunke.common.net.entity.GroupSettingEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$g)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$g(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$g) p20);
            String v3_22 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$g) p20).e;
            if ((v3_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$g) p20).e = (v3_22 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$g v6 = v2_1;
        Object v1_44;
        String v3_1;
        String v2_5;
        String v3_15;
        String v3_16;
        String v4_0;
        String v4_8;
        String v3_26;
        String v3_9;
        Object v1_7 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v9 = "成功";
        int v13 = 2;
        java.util.List v14_1 = 0;
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                Object v1_46 = com.yunke.rpa.api.By.a.A("信息");
                v6.a = this;
                v6.b = p19;
                v6.e = 1;
                Object v1_47 = v1_46.l0(5000, v6);
                if (v1_47 != v2_2) {
                    v3_26 = v1_47;
                    v1_44 = p19;
                    v4_8 = this;
                    String v3_29 = ((com.yunke.rpa.uni.UiObject) v3_26);
                    if (v3_29 != null) {
                        v6.a = v4_8;
                        v6.b = v1_44;
                        v6.e = 4;
                        if (com.yunke.rpa.uni.UiObject.B(v3_29, 0, 0, v6, 3, 0) != v2_2) {
                            v3_1 = v1_44;
                            v4_0 = v4_8;
                            v6.a = v4_0;
                            v6.b = v3_1;
                            v6.e = 5;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                Object v1_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                v6.a = v4_0;
                                v6.b = v3_1;
                                v6.e = 6;
                                v1_7 = v1_6.l0(5000, v6);
                                if (v1_7 != v2_2) {
                                    if (v1_7 != null) {
                                        Object v1_8 = v3_1.getNickname();
                                        if ((v1_8 != null) && (v1_8.length() != 0)) {
                                            Object v1_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            StringBuilder v5_3 = v3_1.getNickname();
                                            String v7_2 = new StringBuilder();
                                            v7_2.append("准备设置群聊名称：");
                                            v7_2.append(v5_3);
                                            v1_11.f(v7_2.toString());
                                            Object v1_12 = v3_1.getNickname();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "group.nickname");
                                            v6.a = v4_0;
                                            v6.b = v3_1;
                                            v6.e = 9;
                                            v1_7 = v4_0.H0(v1_12, v6);
                                            if (v1_7 != v2_2) {
                                                String v7_3;
                                                Object v1_13 = ((String) v1_7);
                                                StringBuilder v5_7 = v4_0.v();
                                                if (v1_13 != null) {
                                                    v7_3 = v1_13;
                                                } else {
                                                    v7_3 = "成功";
                                                }
                                                Object v1_14;
                                                String v8_2 = v3_1.getNickname();
                                                StringBuilder v11_1 = new StringBuilder();
                                                v11_1.append("---建群配置：设置群名结果=");
                                                v11_1.append(v7_3);
                                                v11_1.append(" name=");
                                                v11_1.append(v8_2);
                                                com.yunke.util.j.c(v5_7, v11_1.toString());
                                                if (v1_13 != null) {
                                                    v1_14 = 2;
                                                } else {
                                                    v1_14 = 1;
                                                }
                                                v4_0.h = v1_14;
                                                Object v1_15 = v3_1.getAnnouncement();
                                                if ((v1_15 != null) && (v1_15.length() != 0)) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置群公告");
                                                    Object v1_19 = v3_1.getAnnouncement();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "group.announcement");
                                                    v6.a = v4_0;
                                                    v6.b = v3_1;
                                                    v6.e = 10;
                                                    v1_7 = v4_0.F0(v1_19, v6);
                                                    if (v1_7 != v2_2) {
                                                        Object v1_20 = ((String) v1_7);
                                                        StringBuilder v5_11 = v4_0.v();
                                                        if (v1_20 != null) {
                                                            v9 = v1_20;
                                                        }
                                                        String v7_7 = new StringBuilder();
                                                        v7_7.append("---建群配置：设置群公告结果=");
                                                        v7_7.append(v9);
                                                        com.yunke.util.j.c(v5_11, v7_7.toString());
                                                        if (v1_20 == null) {
                                                            v13 = 1;
                                                        }
                                                        v4_0.i = v13;
                                                        Object v1_21 = v3_1.getMembers();
                                                        if (v1_21 != null) {
                                                            v14_1 = new java.util.ArrayList();
                                                            Object v1_22 = v1_21.iterator();
                                                            while (v1_22.hasNext()) {
                                                                String v3_13 = v1_22.next();
                                                                StringBuilder v5_16 = ((com.yunke.common.net.entity.GroupFriendsEntity) v3_13);
                                                                if (v5_16.getAction() == 3) {
                                                                    StringBuilder v5_17 = v5_16.getNickname();
                                                                    if ((v5_17 != null) && (v5_17.length() != 0)) {
                                                                        v14_1.add(v3_13);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (v14_1 == null) {
                                                            v14_1 = kotlin.collections.CollectionsKt.emptyList();
                                                        }
                                                        if (v14_1.isEmpty()) {
                                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置群管理员");
                                                            Object v1_26 = v4_0.v();
                                                            String v3_7 = new java.util.ArrayList();
                                                            StringBuilder v5_12 = v14_1.iterator();
                                                            while (v5_12.hasNext()) {
                                                                String v7_13 = ((com.yunke.common.net.entity.GroupFriendsEntity) v5_12.next()).getNickname();
                                                                if (v7_13 != null) {
                                                                    v3_7.add(v7_13);
                                                                }
                                                            }
                                                            StringBuilder v5_14 = new StringBuilder();
                                                            v5_14.append("---建群配置：开始设置群管理员 ");
                                                            v5_14.append(v3_7);
                                                            com.yunke.util.j.c(v1_26, v5_14.toString());
                                                            v6.a = v4_0;
                                                            v6.b = v4_0;
                                                            v6.e = 11;
                                                            v1_7 = v4_0.G0(v14_1, v6);
                                                            if (v1_7 != v2_2) {
                                                                v2_5 = v4_0;
                                                                v3_9 = v2_5;
                                                                v2_5.j = ((Number) v1_7).intValue();
                                                                Object v1_30 = v3_9.v();
                                                                String v2_6 = v3_9.j;
                                                                String v3_11 = new StringBuilder();
                                                                v3_11.append("---建群配置：设置群管理员结果=");
                                                                v3_11.append(v2_6);
                                                                v3_11.append("(1成功2有失败)");
                                                                com.yunke.util.j.c(v1_30, v3_11.toString());
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                        }
                                    } else {
                                        v6.a = v4_0;
                                        v6.b = 0;
                                        v6.e = 7;
                                        if (v4_0.D0(v3_1, 1, v6) != v2_2) {
                                            v3_15 = v4_0;
                                            v6.a = 0;
                                            v6.e = 8;
                                            if (v3_15.o0(v6) != v2_2) {
                                                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未进入群信息页");
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        v6.a = v4_8;
                        v6.b = 0;
                        v6.e = 2;
                        if (v4_8.D0(v1_44, 1, v6) != v2_2) {
                            v3_16 = v4_8;
                            v6.a = 0;
                            v6.e = 3;
                            if (v3_16.o0(v6) != v2_2) {
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                String v3_25 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_8 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v3_26 = v1_7;
                v1_44 = v3_25;
                break;
            case 2:
                v3_16 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v3_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v3_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                v3_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 7:
                v3_15 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未进入群信息页");
            case 9:
                v3_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 10:
                v3_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v6.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 11:
                v2_5 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.b);
                v3_9 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$FailedSkip("未找到聊天信息入口");
    }

    private final Object t0(com.yunke.common.net.entity.GroupSettingEntity p5, kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$m)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$m(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$m) p6);
            StringBuilder v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$m) p6).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$m) p6).e = (v1_2 - -2147483648);
            }
        }
        int v6_6;
        int v6_1 = v0_2.c;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (!this.k.isEmpty()) {
                v6_6 = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.request.GroupOperateLogsBody[] {this.u0(p5, 1)}));
                v6_6.addAll(this.k);
                this.k.clear();
                v0_2.a = p5;
                v0_2.b = v6_6;
                v0_2.e = 1;
                if (this.B0(v6_6, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.Unit v5_5 = ((java.util.List) v0_2.b);
                String v0_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
                v6_6 = v5_5;
                p5 = v0_5;
            }
        }
        String v0_7 = com.yunke.helper.script.Script.a.n();
        kotlin.Unit v5_6 = p5.getNickname();
        int v6_8 = v6_6.size();
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("---新建群聊批次增量上报---group=");
        v1_4.append(v5_6);
        v1_4.append(" logs=");
        v1_4.append(v6_8);
        com.yunke.util.j.c(v0_7, v1_4.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody u0(com.yunke.common.net.entity.GroupSettingEntity p3, int p4)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(1);
        v0_1.setObjectId(Integer.valueOf(p3.getId()));
        v0_1.setCreateGroupStatus(p4);
        v0_1.setUpdateGroupNameStatus(this.h);
        v0_1.setUpdateAnnouncementStatus(this.i);
        v0_1.setSetAdminStatus(this.j);
        v0_1.setForbidRenameStatus(0);
        v0_1.setForbidAddContactStatus(0);
        return v0_1;
    }

    private final Object v0(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$n)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$n(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$n) p13);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$n) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$n) p13).d = (v1_2 - -2147483648);
            }
        }
        long v2_2;
        kotlin.Unit v13_4 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            kotlin.Unit v13_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("选择或创建群聊").w0(1);
            v0_3.a = this;
            v0_3.d = 1;
            v13_4 = v13_8.l0(2000, v0_3);
            if (v13_4 != v1_1) {
                v2_2 = this;
                if (((com.yunke.rpa.uni.UiObject) v13_4) != null) {
                    com.yunke.util.j.c(v2_2.v(), "---提交建群：检测到[选择或创建群聊]半屏(成员与已有群相同)，点[创建新群]---");
                    kotlin.Unit v13_14 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("创建新群").w0(1);
                    v0_3.a = v2_2;
                    v0_3.d = 2;
                    v13_4 = v13_14.l0(3000, v0_3);
                    if (v13_4 != v1_1) {
                        kotlin.Unit v13_16 = ((com.yunke.rpa.uni.UiObject) v13_4);
                        if (v13_16 == null) {
                            com.yunke.util.j.c(v2_2.v(), "---提交建群：半屏[创建新群]按钮未找到，back 关闭---");
                            com.yunke.rpa.api.By.a.f();
                            v0_3.a = 0;
                            v0_3.d = 5;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            v0_3.a = 0;
                            v0_3.d = 3;
                            if (com.yunke.helper.newScript.wechat.WechatGroupPicker.a.n(v13_16, v0_3) != v1_1) {
                                v0_3.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v2_0 == 2) {
                    v2_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v13_4);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_4);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v13_4);
                            return kotlin.Unit.INSTANCE;
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_4);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object w0(kotlin.coroutines.Continuation p5)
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

    private final com.yunke.common.net.request.GroupOperateLogsBody x0(com.yunke.common.net.entity.GroupFriendsEntity p3, String p4)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(2);
        v0_1.setObjectId(0);
        v0_1.setNickname(p4);
        v0_1.setParentId(Integer.valueOf(p3.getId()));
        v0_1.setAddMemberStatus(1);
        return v0_1;
    }

    private final Object y0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatAddGroupScript$o)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$o(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$o) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$o) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$o) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$p v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.newScript.core.StepResult$Success v7_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.wechat.WechatAddGroupScript$p v2_2 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$p(0);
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

    private final String z0(com.yunke.common.net.entity.GroupFriendsEntity p3)
    {
        String v0_0 = p3.getType();
        String v3_2 = p3.getNickname();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_0);
        v1_1.append(":");
        v1_1.append(v3_2);
        return v1_1.toString();
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        int v2_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并导航到主页", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_2 = new com.yunke.helper.newScript.core.ScriptStep$Loop("逐群创建群聊并配置", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$j(v1_1, this, 0), 0, new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k(this, 0), 0, new com.yunke.helper.newScript.wechat.WechatAddGroupScript$l(this, 0), 0, 3, 0, 0, 852, 0);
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
