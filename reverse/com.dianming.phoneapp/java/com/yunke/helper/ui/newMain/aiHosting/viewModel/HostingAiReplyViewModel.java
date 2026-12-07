package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingAiReplyViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$Companion h = None;
    public static final int i = 0;
    private static final String j = "10000";
    private static final java.util.List k;
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private com.yunke.common.net.request.hosting.HostingV2ConfigEntity f;
    private boolean g;

    static HostingAiReplyViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.h = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.i = 8;
        String v3 = "434q64";
        String v5 = "act7fa";
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.k = kotlin.collections.CollectionsKt.listOf(new String[] {"z769u2", "kdgb4d"}));
        return;
    }

    public HostingAiReplyViewModel()
    {
        void v0_1 = ;
v0_1.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        kotlinx.coroutines.flow.Flow v1_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0));
        v0_1.b = v1_1;
        v0_1.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_1);
        kotlinx.coroutines.flow.Flow v1_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_1.d = v1_5;
        v0_1.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v1_5);
        v0_1.r();
        return;
    }

    private final Object B(com.yunke.common.net.request.hosting.HostingV2ConfigEntity p32, String p33, int p34, kotlin.coroutines.Continuation p35)
    {
        String v2_1;
        if (!(p35 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$1)) {
            v2_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$1(this, p35);
        } else {
            v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$1) p35);
            Object v3_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$1) p35).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$1) p35).f = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v11_0;
        Object v4_1;
        Object v0_8;
        Object v4_2;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v6_1;
        Object v0_9 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v4_3 = v2_1.f;
        try {
            if (v4_3 == null) {
                kotlin.ResultKt.throwOnFailure(v0_9);
                v4_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue());
                Object v0_23 = this.a;
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v11_4 = new com.yunke.common.net.request.hosting.HostingAiReplyBody(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                v11_4.setWorkStart(p32.getWorkStart());
                v11_4.setWorkEnd(p32.getWorkEnd());
                v11_4.setIdleTime(p32.getIdleTime());
                int v12_14 = p32.getHostingFuncIds();
                if (v12_14 == 0) {
                    v12_14 = "";
                }
                int v12_16;
                v11_4.setHostingFuncIds(v12_14);
                if (!v4_1.v()) {
                    v12_16 = "0";
                } else {
                    v12_16 = "1";
                }
                v11_4.setOcclusionStatus(v12_16);
                int v12_17 = v4_1.x();
                boolean v13_6 = new java.util.ArrayList();
                int v12_18 = v12_17.iterator();
                while (v12_18.hasNext()) {
                    String v14_0 = v12_18.next();
                    if (((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) v14_0).j()) {
                        v13_6.add(v14_0);
                    }
                }
                v11_4.setPlatform(kotlin.collections.CollectionsKt.joinToString$default(v13_6, ",", 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$submitReply04$2$1$2.a, 30, 0));
                v11_4.setIntervalTime(p34);
                v11_4.setMsgReplyConfigs(kotlin.collections.CollectionsKt.toMutableList(v4_1.u()));
                v2_1.a = this;
                v2_1.b = v4_1;
                v2_1.f = 1;
                v0_9 = v0_23.y(v11_4, v2_1);
                if (v0_9 != v3_1) {
                    v11_0 = this;
                    Object v0_4 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v0_9));
                    v4_2 = v0_4;
                    v0_8 = v4_1;
                    if (!kotlin.Result.isSuccess-impl(v4_2)) {
                        if (kotlin.Result.exceptionOrNull-impl(v4_2) == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            Object v0_15 = v11_0.b;
                            do {
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v6_7 = v0_15.getValue();
                            } while(!v0_15.compareAndSet(v6_7, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v6_7), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3071, 0)));
                            Object v0_18 = v11_0.d;
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v6_10 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast("保存失败，请稍后重试");
                            v2_1.a = v4_2;
                            v2_1.b = 0;
                            v2_1.f = 5;
                            if (v0_18.send(v6_10, v2_1) != v3_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        int v12_2 = ((com.yunke.entity.YunkeStatusEntity) v4_2);
                        boolean v13_0 = v11_0.b;
                        do {
                            String v14_1 = v13_0.getValue();
                        } while(!v13_0.compareAndSet(v14_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v14_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3071, 0)));
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_2.getCode(), "10000")) {
                            Object v0_10 = v11_0.d;
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast v7_3 = kotlin.collections.CollectionsKt.listOf(new String[] {v12_2.getMessage(), v12_2.getMsg()})).iterator();
                            while (v7_3.hasNext()) {
                                int v12_6;
                                String v8_2 = v7_3.next();
                                int v12_4 = ((String) v8_2);
                                if ((v12_4 != 0) && (!kotlin.text.StringsKt.isBlank(v12_4))) {
                                    v12_6 = 0;
                                } else {
                                    v12_6 = 1;
                                }
                                if (v12_6 == 0) {
                                }
                                String v8_3 = ((String) v8_2);
                                if (v8_3 == null) {
                                    v8_3 = "保存失败";
                                }
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast v7_6 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast(v8_3);
                                v2_1.a = v11_0;
                                v2_1.b = v4_2;
                                v2_1.f = 4;
                                if (v0_10.send(v7_6, v2_1) != v3_1) {
                                    v6_1 = v11_0;
                                    v11_0 = v6_1;
                                }
                            }
                            v8_2 = 0;
                        } else {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v6_2 = v11_0.d;
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast v10_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast("保存成功");
                            v2_1.a = v11_0;
                            v2_1.b = v0_8;
                            v2_1.c = v4_2;
                            v2_1.f = 2;
                            if (v6_2.send(v10_1, v2_1) != v3_1) {
                                v6_1 = v11_0;
                                String v8_7 = v6_1.d;
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast v10_4 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$FinishAndReturn(v0_8.y(), v0_8.q());
                                v2_1.a = v6_1;
                                v2_1.b = v4_2;
                                v2_1.c = 0;
                                v2_1.f = 3;
                                if (v8_7.send(v10_4, v2_1) != v3_1) {
                                }
                            }
                        }
                    }
                }
            } else {
                if (v4_3 == 1) {
                    v4_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v2_1.b);
                    v11_0 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                } else {
                    if (v4_3 == 2) {
                        v4_2 = v2_1.c;
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v6_5 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v2_1.b);
                        String v8_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                        v0_8 = v6_5;
                        v6_1 = v8_6;
                    } else {
                        if ((v4_3 == 3) || (v4_3 == 4)) {
                            v4_2 = v2_1.b;
                            v6_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_9);
                        } else {
                            if (v4_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_9);
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        } catch (Object v0_6) {
            throw v0_6;
        } catch (Object v0_1) {
            v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        } catch (Object v0_2) {
            v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
        }
        return v3_1;
    }

    public static final synthetic void a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0, com.yunke.common.net.request.hosting.HostingV2ConfigEntity p1)
    {
        p0.g(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic void d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0, com.yunke.common.net.request.hosting.HostingV2ConfigEntity p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic Object f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0, com.yunke.common.net.request.hosting.HostingV2ConfigEntity p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.B(p1, p2, p3, p4);
    }

    private final void g(com.yunke.common.net.request.hosting.HostingV2ConfigEntity p19)
    {
        kotlinx.coroutines.flow.MutableStateFlow v1_3 = this.s(p19.getIntervalTime());
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v10_1 = ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval) v1_3.component1());
        String v11_1 = ((String) v1_3.component2());
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.b;
        do {
            boolean v2_0 = v1_1.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v3_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v2_0);
            boolean v15 = p19.isModify();
            String v4 = p19.getRobotId();
            String v5 = p19.getRobotName();
            String v7_0 = 0;
            if (kotlin.text.StringsKt.isBlank(v5)) {
                v5 = 0;
            }
            if (v5 == null) {
                v5 = "未设置";
            }
            String v6_1 = p19.getRobotDescription();
            int v8_0 = "";
            if (v6_1 == null) {
                v6_1 = "";
            }
            if (!kotlin.text.StringsKt.isBlank(v6_1)) {
                v7_0 = v6_1;
            }
            if (v7_0 == null) {
                v7_0 = "暂无描述";
            }
            String v6_2 = v7_0;
            String v7_1 = p19.getPlatform();
            if (v7_1 != null) {
                v8_0 = v7_1;
            }
        } while(!v1_1.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v3_1, v4, v5, v6_2, "", 0, this.h(v8_0), v10_1, v11_1, kotlin.jvm.internal.Intrinsics.areEqual(p19.getOcclusionStatus(), "1"), kotlin.collections.CollectionsKt.toList(p19.getMsgReplyConfigs()), 0, v15, 1040, 0)));
        return;
    }

    private final java.util.List h(String p15)
    {
        java.util.List v0_3 = new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("wechat", "微信", 2131231993, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.i(p15, "wechat", 1));
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("tiktok", "抖音", 2131231418, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, "tiktok", 0, 4, 0));
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("xhs", "小红书", 2131231997, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, "xhs", 0, 4, 0));
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("tki", "TikTok", 2131231446, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, "tki", 0, 4, 0));
        String v10_2 = "ks";
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel(v10_2, "快手", 2131231569, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, v10_2, 0, 4, 0));
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("qw", "企业微信", 2131232175, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, "qw", 0, 4, 0));
        String v12_2 = "whatsapp";
        new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel(v12_2, "WhatsApp", 2131232179, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.j(p15, v12_2, 0, 4, 0));
        String v10_5 = "wechatv";
        java.util.List v0_2 = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel[] {v0_3, new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel(v10_5, "微信视频号", 2131232178, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.i(p15, v10_5, 1))}));
        if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.k.contains(com.yunke.login.l0.C().companyCode)) {
            v0_2.add(new com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel("ajk", "安居客", 2131232184, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.i(p15, "ajk", 1)));
        }
        return this.w(v0_2, p15);
    }

    private static final boolean i(String p8, String p9, boolean p10)
    {
        if (!kotlin.text.StringsKt.isBlank(p8)) {
            int v8_3;
            if (p10 == 0) {
                v8_3 = kotlin.text.StringsKt.contains$default(p8, p9, 0, 2, 0);
            } else {
                int v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
                int v10_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
                int v8_2 = v8_1.iterator();
                while (v8_2.hasNext()) {
                    v10_3.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
                }
                v8_3 = v10_3.contains(p9);
            }
            if (v8_3 != 0) {
                return 1;
            }
        }
        return 0;
    }

    static synthetic boolean j(String p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 4) != 0) {
            p2 = 0;
        }
        return com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.i(p0, p1, p2);
    }

    private final void r()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$loadConfig$1(this, 0), 3, 0);
        return;
    }

    private final kotlin.Pair s(int p3)
    {
        if (p3 == 5) {
            return kotlin.TuplesKt.to(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.b, "");
        } else {
            if (p3 == 10) {
                return kotlin.TuplesKt.to(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.c, "");
            } else {
                if (p3 == 15) {
                    return kotlin.TuplesKt.to(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.d, "");
                } else {
                    if (p3 > null) {
                        return kotlin.TuplesKt.to(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.e, String.valueOf(p3));
                    } else {
                        return kotlin.TuplesKt.to(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.b, "");
                    }
                }
            }
        }
    }

    public static synthetic void u(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.t(p1, p2, p3, p4);
        return;
    }

    private final java.util.List w(java.util.List p8, String p9)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 v9_8 = kotlin.text.StringsKt.split$default(p9, new String[] {","}), 0, 0, 6, 0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1 v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_8, 10));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 v9_1 = v9_8.iterator();
        while (v9_1.hasNext()) {
            v0_2.add(kotlin.text.StringsKt.trim(((String) v9_1.next())).toString());
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 v9_3 = new java.util.ArrayList();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1 v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            Object v2_7 = v0_3.next();
            if (((String) v2_7).length() > 0) {
                v9_3.add(v2_7);
            }
        }
        if (!v9_3.isEmpty()) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 v9_4 = kotlin.collections.CollectionsKt.withIndex(v9_3);
            java.util.LinkedHashMap v1_3 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_4, 10)), 16));
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 v9_5 = v9_4.iterator();
            while (v9_5.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1 v0_12 = ((kotlin.collections.IndexedValue) v9_5.next());
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1 v0_15 = kotlin.TuplesKt.to(((String) v0_12.component2()), Integer.valueOf(v0_12.component1()));
                v1_3.put(v0_15.getFirst(), v0_15.getSecond());
            }
            return kotlin.collections.CollectionsKt.sortedWith(p8, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1(v1_3), p8));
        } else {
            return p8;
        }
    }

    private final Integer x(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState p8)
    {
        int v0_3 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$WhenMappings.a[p8.r().ordinal()];
        if (v0_3 == 1) {
            return Integer.valueOf(5);
        } else {
            if (v0_3 == 2) {
                return Integer.valueOf(10);
            } else {
                if (v0_3 == 3) {
                    return Integer.valueOf(15);
                } else {
                    if (v0_3 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        int v8_9 = kotlin.text.StringsKt.toIntOrNull(p8.s());
                        if ((v8_9 == 0) || (v8_9.intValue() <= 0)) {
                            v8_9 = 0;
                        }
                        if (v8_9 != 0) {
                            return v8_9;
                        } else {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$resolveIntervalMinutes$1(this, 0), 3, 0);
                            return 0;
                        }
                    }
                }
            }
        }
    }

    public final void A(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p20)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v8 = p20;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "interval");
        if (((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).t()) {
            kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
            while(true) {
                Object v4_3;
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v0_1;
                int v2_0 = v1_0.getValue();
                int v3_0 = v1_0;
                kotlinx.coroutines.flow.MutableStateFlow v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v2_0);
                if (v1_2.r() != v8) {
                    v0_1 = v3_0;
                    Object v18 = v2_0;
                    v1_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v1_2, 0, 0, 0, 0, 0, 0, v8, 0, 0, 0, 0, 0, 4031, 0);
                    v4_3 = v18;
                } else {
                    v4_3 = v2_0;
                    v0_1 = v3_0;
                }
                if (v0_1.compareAndSet(v4_3, v1_2)) {
                    break;
                }
                v8 = p20;
                v1_0 = v0_1;
            }
        }
        return;
    }

    public final void C(String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "platformId");
        if (((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).t()) {
            kotlinx.coroutines.flow.MutableStateFlow v2_0 = this.b;
            do {
                boolean v3_0 = v2_0.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v4_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v3_0);
                int v5_1 = v4_1.x().iterator();
                int v6_0 = 0;
                int v7_0 = 0;
                if (!v5_1.hasNext()) {
                    v7_0 = -1;
                } else {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) v5_1.next()).h(), p20)) {
                        v7_0++;
                        while (v5_1.hasNext()) {
                        }
                    }
                }
                if (v7_0 >= 0) {
                    int v5_2 = v4_1.x();
                    java.util.ArrayList v10_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_2, 10));
                    int v5_3 = v5_2.iterator();
                    while (v5_3.hasNext()) {
                        int v8_9 = v5_3.next();
                        int v9_1 = (v6_0 + 1);
                        if (v6_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel v11_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) v8_9);
                        if (v6_0 == v7_0) {
                            v11_2 = com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel.f(v11_2, 0, 0, 0, (v11_2.j() ^ 1), 7, 0);
                        }
                        v10_1.add(v11_2);
                        v6_0 = v9_1;
                    }
                    v4_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v4_1, 0, 0, 0, 0, 0, v10_1, 0, 0, 0, 0, 0, 0, 4063, 0);
                }
            } while(!v2_0.compareAndSet(v3_0, v4_1));
        }
        return;
    }

    public final void D(String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "input");
        if (((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).t()) {
            boolean v2_1 = new StringBuilder();
            boolean v3_0 = p21.length();
            int v4 = 0;
            while (v4 < v3_0) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v5_2 = p21.charAt(v4);
                if (Character.isDigit(v5_2)) {
                    v2_1.append(v5_2);
                }
                v4++;
            }
            String v13 = v2_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13, "filterTo(StringBuilder(), predicate).toString()");
            kotlinx.coroutines.flow.MutableStateFlow v1_2 = this.b;
            do {
                boolean v2_3 = v1_2.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v5_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v2_3);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1.s(), v13)) {
                    v5_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v5_1, 0, 0, 0, 0, 0, 0, 0, v13, 0, 0, 0, 0, 3967, 0);
                }
            } while(!v1_2.compareAndSet(v2_3, v5_1));
        }
        return;
    }

    public final String k()
    {
        String v0_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).u();
        if (v0_1.isEmpty()) {
            v0_1 = 0;
        }
        if (v0_1 == null) {
            return 0;
        } else {
            return com.yunke.util.GsonUtils.a.d(v0_1);
        }
    }

    public final String l()
    {
        if (!((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).v()) {
            return "0";
        } else {
            return "1";
        }
    }

    public final String m()
    {
        String v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).x();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        String v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            String v2_2 = v0_5.next();
            if (((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) v2_2).j()) {
                v1_1.add(v2_2);
            }
        }
        return kotlin.collections.CollectionsKt.joinToString$default(v1_1, ",", 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$currentPlatformIds$2.a, 30, 0);
    }

    public final String n()
    {
        String v0_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).y();
        if (kotlin.text.StringsKt.isBlank(v0_1)) {
            String v0_4 = this.f;
            if (v0_4 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_4.getRobotId();
            }
            if (v0_1 == null) {
                v0_1 = "";
            }
        }
        return v0_1;
    }

    public final String o()
    {
        String v0_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue()).w();
        if (v0_3 == null) {
            String v0_6 = this.f;
            if (v0_6 == null) {
                v0_3 = 0;
            } else {
                v0_3 = Integer.valueOf(v0_6.getRobotType()).toString();
            }
            if (v0_3 == null) {
                v0_3 = "";
            }
        }
        return v0_3;
    }

    public final kotlinx.coroutines.flow.Flow p()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow q()
    {
        return this.c;
    }

    public final void t(String p20, String p21, String p22, String p23)
    {
        String v2 = p20;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "robotId");
        String v3 = p21;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "name");
        String v6 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "robotType");
        if ((!kotlin.text.StringsKt.isBlank(p20)) && (!kotlin.text.StringsKt.isBlank(p21))) {
            kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
            while(true) {
                String v7_1;
                boolean v4_0 = v1_0.getValue();
                String v5_0 = v1_0;
                kotlinx.coroutines.flow.MutableStateFlow v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v4_0);
                if (p23 != null) {
                    if (kotlin.text.StringsKt.isBlank(p23)) {
                        v7_1 = "暂无描述";
                    } else {
                        v7_1 = p23;
                    }
                } else {
                    v7_1 = v1_2.p();
                }
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v0_5 = v5_0;
                if (v0_5.compareAndSet(v4_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v1_2, v2, v3, v7_1, "", v6, 0, 0, 0, 0, 0, 0, 0, 4064, 0))) {
                    break;
                }
                v2 = p20;
                v3 = p21;
                v6 = p22;
                v1_0 = v0_5;
            }
        }
        return;
    }

    public final void v(String p22, String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "occlusionStatus");
        if (!kotlin.text.StringsKt.isBlank(p22)) {
            java.util.List v3 = 0;
            if (p23 != null) {
                Object v0_2;
                if (kotlin.text.StringsKt.isBlank(p23)) {
                    v0_2 = 0;
                } else {
                    v0_2 = p23;
                }
                if (v0_2 != null) {
                    try {
                        Object v0_5 = kotlin.Result.constructor-impl(((java.util.List) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$onPlatformSettingChosen$configs$2$type$1().getType())));
                    } catch (Object v0_6) {
                        v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
                    }
                    if (!kotlin.Result.isFailure-impl(v0_5)) {
                        v3 = v0_5;
                    }
                    v3 = ((java.util.List) v3);
                }
            }
            Object v0_9 = this.b;
            do {
                int v16;
                com.google.gson.Gson v5_2 = v0_9.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v6_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v5_2);
                java.util.List v12 = this.h(p22);
                boolean v15 = kotlin.jvm.internal.Intrinsics.areEqual(p24, "1");
                if (v3 != null) {
                    v16 = v3;
                } else {
                    v16 = v6_1.u();
                }
            } while(!v0_9.compareAndSet(v5_2, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(v6_1, 0, 0, 0, 0, 0, v12, 0, 0, v15, v16, 0, 0, 3295, 0)));
        }
        return;
    }

    public final kotlin.Pair y()
    {
        kotlin.Pair v0_3 = this.b.getValue();
        if (!this.g) {
            v0_3 = 0;
        }
        kotlin.Pair v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v0_3);
        if (v0_4 == null) {
            return 0;
        } else {
            return kotlin.TuplesKt.to(v0_4.y(), v0_4.q());
        }
    }

    public final void z()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState v3_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) this.b.getValue());
        if (!v3_1.z()) {
            if (v3_1.t()) {
                com.yunke.common.net.request.hosting.HostingV2ConfigEntity v2_1 = this.f;
                if ((this.g) && (v2_1 != null)) {
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$4 v0_3 = this.x(v3_1);
                    if (v0_3 != null) {
                        int v4_1 = v0_3.intValue();
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$4 v0_4 = this.b;
                        do {
                            int v5_0 = v0_4.getValue();
                        } while(!v0_4.compareAndSet(v5_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState.n(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) v5_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 3071, 0)));
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$4(this, v2_1, v3_1, v4_1, 0), 3, 0);
                    }
                } else {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$2(this, 0), 3, 0);
                    return;
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$1(this, 0), 3, 0);
                return;
            }
        }
        return;
    }
}
