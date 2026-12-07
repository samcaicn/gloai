package com.yunke.helper.ui.newMain.aiHosting.repository;
public final class HostingSettingsRepository {
    private static final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$Companion a = None;
    public static final int b = 0;
    private static final long c = 20000;
    private static final long d = 60000;
    private static final java.util.Map e;
    private static final java.util.List f;

    static HostingSettingsRepository()
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.e = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("wechat", "key_auto_wechat_video_comment_setting"), kotlin.TuplesKt.to("tiktok", "key_auto_tiktok_video_comment_setting"), kotlin.TuplesKt.to("xhs", "key_auto_xhs_video_comment_setting")}));
        kotlin.Pair v2_2 = kotlin.TuplesKt.to("微信", Integer.valueOf(2131232177));
        kotlin.TuplesKt.to("抖音", Integer.valueOf(2131232173));
        kotlin.TuplesKt.to("小红书", Integer.valueOf(2131232181));
        kotlin.TuplesKt.to("TikTok", Integer.valueOf(2131232176));
        kotlin.TuplesKt.to("快手", Integer.valueOf(2131232174));
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.f = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {v2_2, kotlin.TuplesKt.to("企业微信", Integer.valueOf(2131232175))}));
        return;
    }

    public HostingSettingsRepository()
    {
        return;
    }

    public static final synthetic String a(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p0, com.yunke.repository.db.table.AppInstanceModel p1)
    {
        return p0.e(p1);
    }

    public static final synthetic okhttp3.MultipartBody$Part b(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p0, java.io.File p1, String p2)
    {
        return p0.h(p1, p2);
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.f;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel d(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p0, String p1)
    {
        return p0.w(p1);
    }

    private final String e(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        int v0 = p3.getErrorType();
        if (v0 == 1) {
            return "未登录";
        } else {
            if (v0 == 2) {
                return "获取失败";
            } else {
                return p3.getName();
            }
        }
    }

    private final okhttp3.MultipartBody$Part h(java.io.File p5, String p6)
    {
        return okhttp3.MultipartBody$Part.Companion.createFormData("file", p6, okhttp3.RequestBody.Companion.create(p5, okhttp3.MediaType.Companion.parse("*/*")));
    }

    private final com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel w(String p8)
    {
        int v8_3;
        switch (p8.hashCode()) {
            case -1789876998:
                if (p8.equals("TikTok")) {
                    v8_3 = com.yunke.helper.util.g.G("com.zhiliaoapp.musically");
                } else {
                    v8_3 = 0;
                }
                break;
            case 779763:
                if (p8.equals("微信")) {
                    v8_3 = com.yunke.helper.util.g.G("com.tencent.mm");
                } else {
                }
                break;
            case 786368:
                if (p8.equals("快手")) {
                    v8_3 = com.yunke.helper.util.g.G("com.smile.gifmaker");
                } else {
                }
                break;
            case 821277:
                if (p8.equals("抖音")) {
                    v8_3 = com.yunke.helper.util.g.G("com.ss.android.ugc.aweme");
                } else {
                }
                break;
            case 23672915:
                if (p8.equals("小红书")) {
                    v8_3 = com.yunke.helper.util.g.G("com.xingin.xhs");
                } else {
                }
                break;
            case 622516972:
                if (p8.equals("企业微信")) {
                    v8_3 = com.yunke.helper.util.g.G("com.tencent.wework");
                } else {
                }
                break;
            default:
        }
        int v1_0;
        if (v8_3 == 0) {
            v1_0 = "未安装";
        } else {
            v1_0 = "暂无";
        }
        int v8_13;
        if (v8_3 == 0) {
            v8_13 = 4;
        } else {
            v8_13 = 3;
        }
        return new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(-1, v1_0, "", 0, v8_13, 1);
    }

    public final Object A(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$selectAllValidAccounts$2(0), p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object B(String p5, int p6, int p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1) p8);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$1) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.YunkeStatusEntity v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.entity.YunkeStatusEntity v8_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$2(p5, p6, p7, 0);
            v0_2.c = 1;
            v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v8_3, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        com.yunke.entity.YunkeStatusEntity v8_4 = ((com.yunke.entity.YunkeStatusEntity) v8_1);
        if (v8_4 == null) {
            throw new java.io.IOException("设置请求超时");
        } else {
            return v8_4;
        }
    }

    public final Object C(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$startWork$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((com.yunke.entity.YunkeStatusEntity) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("开启托管请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object D(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$stopWork$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((com.yunke.entity.YunkeStatusEntity) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("关闭托管请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object E(int p4, boolean p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAccountSelect$2(p4, p5, 0), p6);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object F(String p13, String p14, int p15, String p16, com.yunke.repository.model.UpdateAgentBodyModel p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1 v1_1;
        if (!(p18 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1)) {
            v1_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1) p18);
            Object v2_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1) p18).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$1) p18).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.entity.DataEntity v0_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = v1_1.c;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$2 v5_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$2(p13, p14, p15, p16, p17, 0);
            v1_1.c = 1;
            v0_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_1, v1_1);
            if (v0_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        com.yunke.entity.DataEntity v0_2 = ((com.yunke.entity.DataEntity) v0_1);
        if (v0_2 == null) {
            throw new java.io.IOException("更新请求超时");
        } else {
            return v0_2;
        }
    }

    public final Object G(java.io.File p11, String p12, String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1 v0_2;
        if (!(p14 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1) p14);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1) p14).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$1) p14).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.YunkeGetDataEntity v14_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$entity$1 v4_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$uploadKnowledgeFile$entity$1(p13, this, p11, p12, 0);
            v0_2.c = 1;
            v14_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(60000, v4_1, v0_2);
            if (v14_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v14_1);
            }
        }
        com.yunke.entity.YunkeGetDataEntity v14_2 = ((com.yunke.entity.YunkeGetDataEntity) v14_1);
        if (v14_2 == null) {
            throw new java.io.IOException("文件上传超时");
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v14_2.getCode(), "10000")) {
                String v11_8 = v14_2.getData();
                if ((v11_8 != null) && (v11_8.length() != 0)) {
                    String v11_10 = v14_2.getData();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_10, "entity.data");
                    return v11_10;
                }
            }
            String v12_5 = v14_2.getMsg();
            if (v12_5 == null) {
                v12_5 = "文件上传失败，请重试";
            }
            throw new IllegalStateException(v12_5);
        }
    }

    public final Object f(String p5, com.yunke.repository.model.CreateAgentBodyModel p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$1) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.DataEntity v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.entity.DataEntity v7_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$2(p5, p6, 0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.entity.DataEntity v7_4 = ((com.yunke.entity.DataEntity) v7_1);
        if (v7_4 == null) {
            throw new java.io.IOException("创建请求超时");
        } else {
            return v7_4;
        }
    }

    public final Object g(com.yunke.common.net.request.hosting.CreateRobotBody p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$1) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$2(p5, 0);
            v0_2.c = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_5 = ((com.yunke.entity.YunkeStatusEntity) v6_1);
        if (v6_5 == null) {
            throw new java.io.IOException("保存请求超时");
        } else {
            return v6_5;
        }
    }

    public final Object i(String p11, String p12, int p13, String p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1 v0_2;
        if (!(p15 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1) p15);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1) p15).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$1) p15).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.DataEntity v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$2 v4_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$2(p11, p12, p13, p14, 0);
            v0_2.c = 1;
            v15_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v4_1, v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        com.yunke.entity.DataEntity v15_2 = ((com.yunke.entity.DataEntity) v15_1);
        if (v15_2 == null) {
            throw new java.io.IOException("详情请求超时");
        } else {
            return v15_2;
        }
    }

    public final Object j(kotlin.coroutines.Continuation p7)
    {
        java.util.ArrayList v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$1) p7);
            String v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$1) p7).c = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.EnterpriseEntity v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            java.util.Iterator v7_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$2(0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_6 = ((com.yunke.repository.model.GetALRoodModel) v7_1);
        if (v7_6 == null) {
            throw new java.io.IOException("百炼列表请求超时");
        } else {
            java.util.Iterator v7_9 = v7_6.getList();
            if (v7_9 == null) {
                v7_9 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.ArrayList v0_6 = new java.util.ArrayList();
            java.util.Iterator v7_10 = v7_9.iterator();
            while (v7_10.hasNext()) {
                com.yunke.common.net.entity.EnterpriseEntity v2_7;
                String v1_5 = ((com.yunke.repository.model.GetALRoodItemModel) v7_10.next());
                com.yunke.common.net.entity.EnterpriseEntity v2_2 = v1_5.getRobotId();
                if ((v2_2 != null) && (v2_2.length() != 0)) {
                    com.yunke.common.net.entity.EnterpriseEntity v2_4 = v1_5.getRobotName();
                    if ((v2_4 != null) && (v2_4.length() != 0)) {
                        v2_7 = new com.yunke.common.net.entity.EnterpriseEntity();
                        v2_7.setId(v1_5.getRobotId());
                        v2_7.setName(v1_5.getRobotName());
                    } else {
                        v2_7 = 0;
                    }
                }
                if (v2_7 != null) {
                    v0_6.add(v2_7);
                }
            }
            return v0_6;
        }
    }

    public final Object k(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getConfig$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("全局配置请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object l(String p5, int p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1) p8);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$1) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.EnterpriseBaseEntity v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (!kotlin.text.StringsKt.isBlank(p5)) {
                com.yunke.common.net.entity.EnterpriseBaseEntity v8_4 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeTwo$2(p5, p6, p7, 0);
                v0_2.c = 1;
                v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v8_4, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        com.yunke.common.net.entity.EnterpriseBaseEntity v8_5 = ((com.yunke.common.net.entity.EnterpriseBaseEntity) v8_1);
        if (v8_5 != null) {
            java.util.List v5_5 = v8_5.getAgents();
            if (v5_5 == null) {
                v5_5 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (v5_5 != null) {
                return v5_5;
            }
        }
        throw new java.io.IOException("数智员工列表请求超时");
    }

    public final Object m(String p5, String p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$1) p7).c = (v1_2 - -2147483648);
            }
        }
        java.util.List v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            java.util.List v7_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$2(p5, p6, 0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.List v7_4 = ((java.util.List) v7_1);
        if (v7_4 == null) {
            throw new java.io.IOException("数智员工列表请求超时");
        } else {
            return v7_4;
        }
    }

    public final Object n(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((java.util.List) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("任务列表请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object o(int p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.util.LogUtils v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$1) p6);
            int v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$1) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$1) p6).d = (v1_2 - -2147483648);
            }
        }
        java.util.List v6_1 = v0_2.b;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            java.util.List v6_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$2(p5, 0);
            v0_2.a = p5;
            v0_2.d = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        java.util.List v6_5 = ((com.yunke.entity.YunkePageListCountEntity) v6_1);
        if (v6_5 == null) {
            throw new java.io.IOException("工作日志请求超时");
        } else {
            java.util.List v6_7 = v6_5.getPageList();
            if (v6_7 == null) {
                v6_7 = kotlin.collections.CollectionsKt.emptyList();
            }
            int v1_3 = v6_7.size();
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("HostingLogRepo--getLogHistory page=");
            v2_5.append(p5);
            v2_5.append(" size=");
            v2_5.append(v1_3);
            v2_5.append(" dataNull=");
            v2_5.append(0);
            com.yunke.util.LogUtils.a.c(v2_5.toString());
            return v6_7;
        }
    }

    public final Object p(String p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$1) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (!kotlin.text.StringsKt.isBlank(p5)) {
                String v6_4 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListTwo$2(p5, 0);
                v0_2.c = 1;
                v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_4, v0_2);
                if (v6_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_6 = ((com.yunke.repository.model.GetEnterpriseAiListBaseModel) v6_1);
        if (v6_6 != null) {
            java.util.List v5_4 = v6_6.getItems();
            if (v5_4 == null) {
                v5_4 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (v5_4 != null) {
                return v5_4;
            }
        }
        throw new java.io.IOException("模型列表请求超时");
    }

    public final Object q(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getModelListV1$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((java.util.List) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("模型列表请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object r(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenGroups$2(this, 0), p4);
    }

    public final Object s(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getMultiOpenPlatforms$2(0), p4);
    }

    public final Object t(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$1) p7);
            String v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$1) p7).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.EnterpriseEntity v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            java.io.IOException v7_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getOtherEmployees$2(0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.io.IOException v7_6 = ((java.util.List) v7_1);
        if (v7_6 == null) {
            throw new java.io.IOException("自有员工列表请求超时");
        } else {
            String v0_6 = new java.util.ArrayList();
            java.io.IOException v7_9 = v7_6.iterator();
            while (v7_9.hasNext()) {
                com.yunke.common.net.entity.EnterpriseEntity v2_7;
                String v1_5 = ((com.yunke.repository.model.GetALRoodItemModel) v7_9.next());
                com.yunke.common.net.entity.EnterpriseEntity v2_2 = v1_5.getId();
                if ((v2_2 != null) && (v2_2.length() != 0)) {
                    com.yunke.common.net.entity.EnterpriseEntity v2_4 = v1_5.getRobotName();
                    if ((v2_4 != null) && (v2_4.length() != 0)) {
                        v2_7 = new com.yunke.common.net.entity.EnterpriseEntity();
                        v2_7.setId(v1_5.getId());
                        v2_7.setName(v1_5.getRobotName());
                    } else {
                        v2_7 = 0;
                    }
                }
                if (v2_7 != null) {
                    v0_6.add(v2_7);
                }
            }
            return v0_6;
        }
    }

    public final Object u(String p5, int p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$1) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.repository.model.GetEnterpriseBodyDetailsModel v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.repository.model.GetEnterpriseBodyDetailsModel v7_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$2(p5, p6, 0);
            v0_2.c = 1;
            v7_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v7_3, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.repository.model.GetEnterpriseBodyDetailsModel v7_4 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v7_1);
        if (v7_4 == null) {
            throw new java.io.IOException("机器人配置请求超时");
        } else {
            return v7_4;
        }
    }

    public final Object v(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$1(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$1) p5);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$1) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$1) p5).c = (v1_2 - -2147483648);
            }
        }
        java.io.IOException v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.io.IOException v5_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getWorkInfo$2(0);
            v0_2.c = 1;
            v5_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_3, v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.io.IOException v5_6 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v5_1);
        if (v5_6 == null) {
            throw new java.io.IOException("工作信息请求超时");
        } else {
            return v5_6;
        }
    }

    public final Object x(String p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.util.GsonUtils v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$1) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$1) p6).d = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$prefetchVideoCommentSetting$entity$1(p5, 0);
            v0_2.a = p5;
            v0_2.d = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_5 = ((com.yunke.entity.DataEntity) v6_1);
        if (v6_5 != null) {
            String v6_7 = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v6_5.getData());
            if (v6_7 != null) {
                com.yunke.common.utils.b0.s(((String) kotlin.collections.MapsKt.getValue(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository.e, p5)), com.yunke.util.GsonUtils.a.d(v6_7));
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object y(com.yunke.common.net.request.hosting.HostingAiReplyBody p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$1) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveAiReply$2(p5, 0);
            v0_2.c = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_5 = ((com.yunke.entity.YunkeStatusEntity) v6_1);
        if (v6_5 == null) {
            throw new java.io.IOException("保存请求超时");
        } else {
            return v6_5;
        }
    }

    public final Object z(String p11, String p12, int p13, String p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1 v0_2;
        if (!(p15 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1) p15);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1) p15).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$1) p15).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.entity.YunkeStatusEntity v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$2 v4_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$2(p11, p12, p13, p14, 0);
            v0_2.c = 1;
            v15_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v4_1, v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        com.yunke.entity.YunkeStatusEntity v15_2 = ((com.yunke.entity.YunkeStatusEntity) v15_1);
        if (v15_2 == null) {
            throw new java.io.IOException("保存请求超时");
        } else {
            return v15_2;
        }
    }
}
