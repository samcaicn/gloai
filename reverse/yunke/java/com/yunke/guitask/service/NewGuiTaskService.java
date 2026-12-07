package com.yunke.guitask.service;
public final class NewGuiTaskService extends com.yunke.guitask.service.GuiTaskService {
    public final String t;
    public final kotlin.c u;

    public NewGuiTaskService()
    {
        this.t = "NewGuiTaskService";
        this.u = kotlin.d.a(com.yunke.guitask.service.NewGuiTaskService$chatApiService$2.INSTANCE);
        return;
    }

    public Object C(java.util.List p21, kotlin.coroutines.c p22)
    {
        String v3_1;
        com.yunke.guitask.window.AIWindowLogUtils v1_0 = this;
        com.yunke.guitask.window.AIWindowLogUtils v0_0 = p21;
        if (!(p22 instanceof com.yunke.guitask.service.NewGuiTaskService$fetchAiWithMessages$1)) {
            v3_1 = new com.yunke.guitask.service.NewGuiTaskService$fetchAiWithMessages$1(this, p22);
        } else {
            v3_1 = ((com.yunke.guitask.service.NewGuiTaskService$fetchAiWithMessages$1) p22);
            Object[] v4_7 = ((com.yunke.guitask.service.NewGuiTaskService$fetchAiWithMessages$1) p22).label;
            if ((v4_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.service.NewGuiTaskService$fetchAiWithMessages$1) p22).label = (v4_7 - -2147483648);
            }
        }
        com.yunke.guitask.window.AIWindowLogUtils v0_4;
        String v2_1 = v3_1.result;
        Object[] v4_4 = kotlin.coroutines.intrinsics.a.e();
        String v5_1 = v3_1.label;
        int v9 = 1;
        try {
            if (v5_1 == null) {
                String v2_18;
                kotlin.e.b(v2_1);
                if ((p21 == null) || (!p21.isEmpty())) {
                    String v2_17 = p21.iterator();
                    while (v2_17.hasNext()) {
                        String v5_5;
                        String v5_4 = ((com.yunke.guitask.api.BaseMessage) v2_17.next());
                        if (!(v5_4 instanceof com.yunke.guitask.api.d)) {
                            if (!(v5_4 instanceof com.yunke.guitask.api.MessageList)) {
                                v5_5 = 0;
                            } else {
                                v5_5 = kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.MessageList) v5_4).getRole(), "assistant");
                            }
                        } else {
                            v5_5 = kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.guitask.api.d) v5_4).getRole(), "assistant");
                        }
                        if (v5_5 != null) {
                            v2_18 = 0;
                        }
                    }
                    v2_18 = 1;
                }
                if (v2_18 == null) {
                    java.util.List v14;
                    Exception v12 = v0_0;
                    String v11_1 = com.yunke.guitask.config.GuiDoubaoModelConfigManager.a.d();
                    com.yunke.guitask.window.AIWindowLogUtils v0_23 = com.yunke.base.data.d.a;
                    String v2_21 = v0_23.l();
                    if (v2_21 == null) {
                        v14 = "";
                    } else {
                        String v2_22 = v2_21.getCompany();
                        if (v2_22 != null) {
                            v14 = v2_22;
                        } else {
                        }
                    }
                    com.yunke.guitask.api.MetaData v16_1;
                    com.yunke.guitask.window.AIWindowLogUtils v0_24 = v0_23.l();
                    if (v0_24 == null) {
                        v16_1 = "";
                    } else {
                        com.yunke.guitask.window.AIWindowLogUtils v0_25 = v0_24.getUserId();
                        if (v0_25 != null) {
                            v16_1 = v0_25;
                        } else {
                        }
                    }
                    boolean v10_0 = new com.yunke.guitask.api.c(v11_1, v12, 0, 0, new com.yunke.guitask.api.MetaData(v14, 0, v16_1, 0, 8, 0), 12, 0);
                    com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("等待AI响应");
                    com.yunke.guitask.window.AIWindowLogUtils v0_3 = v1_0.U();
                    v3_1.L$0 = v1_0;
                    v3_1.L$1 = v12;
                    v3_1.label = 2;
                    v2_1 = v0_3.b(v10_0, v3_1);
                    if (v2_1 != v4_4) {
                        v0_4 = v12;
                    } else {
                        return v4_4;
                    }
                } else {
                    v3_1.L$0 = this;
                    v3_1.L$1 = p21;
                    v3_1.label = 1;
                    if (com.yunke.guitask.config.GuiDoubaoModelConfigManager.a.g(v3_1) != v4_4) {
                    } else {
                        return v4_4;
                    }
                }
            } else {
                if (v5_1 == 1) {
                    v0_0 = ((java.util.List) v3_1.L$1);
                    v1_0 = ((com.yunke.guitask.service.NewGuiTaskService) v3_1.L$0);
                    kotlin.e.b(v2_1);
                } else {
                    if (v5_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_4 = ((java.util.List) v3_1.L$1);
                        v1_0 = ((com.yunke.guitask.service.NewGuiTaskService) v3_1.L$0);
                        kotlin.e.b(v2_1);
                    }
                }
            }
        } catch (com.yunke.guitask.window.AIWindowLogUtils v0_18) {
            String v3_9 = new Object[0];
            timber.log.Timber.a.v(v1_0.J()).f(v0_18, "chatCompletions 处理失败", v3_9);
            com.yunke.guitask.window.AIWindowLogUtils v1_6 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            com.yunke.guitask.window.AIWindowLogUtils v0_19 = v0_18.getMessage();
            String v2_15 = new StringBuilder();
            v2_15.append("请求失败: ");
            v2_15.append(v0_19);
            v1_6.d(v2_15.toString());
            return 0;
        }
        String v2_2 = ((com.yunke.guitask.api.GuiTaskResponse) v2_1);
        if (v2_2.getError() == null) {
            String v2_7;
            String v2_3 = v2_2.getChoices();
            if (v2_3 == null) {
                v2_7 = 0;
            } else {
                String v2_5 = ((com.yunke.guitask.api.Choice) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_3));
                if (v2_5 == null) {
                } else {
                    String v2_6 = v2_5.getMessage();
                    if (v2_6 == null) {
                    } else {
                        v2_7 = v2_6.getContent();
                    }
                }
            }
            if (v2_7 != null) {
                if (v2_7.length() != 0) {
                    v9 = 0;
                } else {
                }
            }
            if (v9 == 0) {
                String v3_5 = timber.log.Timber.a.v(v1_0.J());
                com.yunke.guitask.window.AIWindowLogUtils v0_8 = v0_4.size();
                Object[] v4_3 = new StringBuilder();
                v4_3.append("chatCompletions 响应完成，messages=");
                v4_3.append(v0_8);
                v4_3.append("，完整内容: ");
                v4_3.append(v2_7);
                Object[] v4_5 = new Object[0];
                v3_5.a(v4_3.toString(), v4_5);
                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().b("正在解析操作指令");
                return v2_7;
            } else {
                com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance().d("API返回空内容");
                return 0;
            }
        } else {
            com.yunke.guitask.window.AIWindowLogUtils v0_16;
            com.yunke.guitask.window.AIWindowLogUtils v0_15 = v2_2.getError();
            if (v0_15 == null) {
                v0_16 = "未知错误";
            } else {
                v0_16 = v0_15.getMessage();
                if (v0_16 == null) {
                }
            }
            String v2_10 = com.yunke.guitask.window.AIWindowLogUtils.Companion.getInstance();
            String v3_8 = new StringBuilder();
            v3_8.append("API错误: ");
            v3_8.append(v0_16);
            v2_10.d(v3_8.toString());
            return 0;
        }
    }

    public Class H()
    {
        return com.yunke.guitask.service.NewGuiTaskService;
    }

    public String J()
    {
        return this.t;
    }

    public final com.yunke.guitask.api.g U()
    {
        return ((com.yunke.guitask.api.g) this.u.getValue());
    }
}
