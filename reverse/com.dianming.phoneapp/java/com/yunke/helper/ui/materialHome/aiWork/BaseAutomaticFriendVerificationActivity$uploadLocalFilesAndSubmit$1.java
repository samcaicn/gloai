package com.yunke.helper.ui.materialHome.aiWork;
final class BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity c;
    final synthetic com.lxj.xpopup.core.BasePopupView d;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel e;

    BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1, com.lxj.xpopup.core.BasePopupView p2, com.yunke.common.net.AutoMaticFriendVerificationModel p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1 v0_1 = new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        StringBuilder v1_3;
        StringBuilder v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_4 = this.a;
        try {
            if (v2_4 == null) {
                kotlin.ResultKt.throwOnFailure(p12);
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_17 = ((kotlinx.coroutines.CoroutineScope) this.b);
                try {
                    java.util.List v4_2 = this.c.getMNewsAdapter().getData();
                    this.b = v12_17;
                    this.a = 1;
                    java.util.List v2_3 = com.yunke.helper.utils.AddMaterialNewsUtil.a.i(v4_2, this);
                } catch (com.yunke.common.net.AutoMaticFriendVerificationModel v0_3) {
                    v1_3 = v12_17;
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_4 = v0_3;
                    com.yunke.common.net.AutoMaticFriendVerificationModel v0_4 = this.d;
                    if (v0_4 != null) {
                        v0_4.t();
                    }
                    com.yunke.common.net.AutoMaticFriendVerificationModel v0_5 = v12_4.getMessage();
                    java.util.List v2_1 = new StringBuilder();
                    v2_1.append("文件上传失败: ");
                    v2_1.append(v0_5);
                    com.yunke.helper.util.f.a(v2_1.toString());
                    com.yunke.common.net.AutoMaticFriendVerificationModel v0_8 = v1_3.getClass().getSimpleName();
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_5 = v12_4.getMessage();
                    StringBuilder v1_1 = new StringBuilder();
                    v1_1.append("文件上传异常: ");
                    v1_1.append(v12_5);
                    com.yunke.util.j.c(v0_8, v1_1.toString());
                }
                if (v2_3 != v1_2) {
                    v1_3 = v12_17;
                    p12 = v2_3;
                    if (((java.util.List) p12) == null) {
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_11 = this.d;
                        if (v12_11 != null) {
                            v12_11.t();
                        }
                        com.yunke.helper.util.f.a("文件上传失败");
                        com.yunke.util.j.c(v1_3.getClass().getSimpleName(), "文件上传失败");
                    } else {
                        com.yunke.common.net.AutoMaticFriendVerificationModel v0_10 = this.c;
                        java.util.List v2_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(((java.util.List) p12), 10));
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_14 = ((java.util.List) p12).iterator();
                        while (v12_14.hasNext()) {
                            v2_6.add(v0_10.convertMaterialMsgsEntityToContentModel(((com.yunke.common.net.entity.MaterialMsgsEntity) v12_14.next())));
                        }
                        java.util.List v4_4;
                        com.yunke.common.net.entity.FriendVerificationAssTemplateModel v3_9 = new com.yunke.common.net.entity.FriendVerificationAssTemplateModel(0, 0, 0, 0, 0, 31, 0);
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_15 = this.e;
                        com.yunke.common.net.AutoMaticFriendVerificationModel v0_11 = this.c;
                        if (v12_15 == null) {
                            v4_4 = 0;
                        } else {
                            v4_4 = v12_15.getId();
                        }
                        String v5_1;
                        v3_9.setAssId(v4_4);
                        java.util.List v4_5 = 0;
                        if (v12_15 == null) {
                            v5_1 = 0;
                        } else {
                            v5_1 = v12_15.getName();
                        }
                        String v5_3;
                        if (v5_1 == null) {
                            v5_3 = "默认自动打招呼模板";
                        } else {
                            if (v5_1.length() != 0) {
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_15);
                                v5_3 = v12_15.getName();
                            } else {
                            }
                        }
                        v3_9.setName(v5_3);
                        v3_9.setContents(v2_6);
                        java.util.List v2_7 = v0_11.getUpdatedWecoms();
                        if (v2_7 == null) {
                            if (v12_15 != null) {
                                v4_5 = v12_15.getWecoms();
                            }
                            if (v4_5 != null) {
                                v2_7 = v4_5;
                            } else {
                                v2_7 = kotlin.collections.CollectionsKt.emptyList();
                            }
                        }
                        v3_9.setWecoms(v2_7);
                        v3_9.setSendCardToWecom(v0_11.getCurrentSendCardToWecomState());
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v12_1 = this.d;
                        if (v12_1 != null) {
                            v12_1.t();
                        }
                        this.c.getViewModel().postUpdateOrCreateFineTune(v3_9, this.c.createAutoMaticFriendVerificationModel());
                    }
                } else {
                    return v1_2;
                }
            } else {
                if (v2_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_3 = ((kotlinx.coroutines.CoroutineScope) this.b);
                    kotlin.ResultKt.throwOnFailure(p12);
                }
            }
        } catch (com.yunke.common.net.AutoMaticFriendVerificationModel v0_3) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
