package com.yunke.helper.ui.materialHome.windowReply;
public final class AddWindowNotificationReplyGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 8;
    private final int a;
    private com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter c;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter d;
    private com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter e;
    private final kotlin.Lazy f;
    private com.lxj.xpopup.core.BasePopupView g;
    private long h;
    private long i;

    static AddWindowNotificationReplyGroupActivity()
    {
        return;
    }

    public AddWindowNotificationReplyGroupActivity()
    {
        this.a = 1;
        this.f = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.h0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.k0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, String p1, String p2, String p3)
    {
        p0.Z(p1, p2, p3);
        return;
    }

    public static final synthetic Object M(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, java.util.List p1)
    {
        p0.addMaterialResult(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter O(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding P(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter Q(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter R(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView S(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel T(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        return p0.c0();
    }

    public static final synthetic void U(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, boolean p1)
    {
        p0.d0(p1);
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0)
    {
        p0.openFilePicker();
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, long p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, long p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void Y(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p0, int p1, int p2)
    {
        p0.swapItem(p1, p2);
        return;
    }

    private final void Z(String p6, String p7, String p8)
    {
        com.yunke.common.net.entity.MaterialMsgsEntity v0_0 = this.e;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        com.yunke.common.net.entity.MaterialMsgsEntity v0_6 = v0_0.getData();
        if ((v0_6 == null) || (!v0_6.isEmpty())) {
            com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = v0_6.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) v0_1.next()).getContent(), p7)) {
                    com.yunke.common.util.a.b(this, "内容重复");
                    return;
                }
            }
        }
        com.yunke.common.net.entity.MaterialMsgsEntity v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rv.setVisibility(0);
        com.yunke.common.net.entity.MaterialMsgsEntity v0_5 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_5.setType(p6);
        v0_5.setContent(p7);
        v0_5.setFileName(p8);
        v0_5.setLocalFilePath(p7);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "5")) {
            v0_5.setDesc(p8);
        }
        String v7_3 = new StringBuilder();
        v7_3.append("添加的entity：");
        v7_3.append(v0_5);
        com.yunke.util.LogUtils.a.c(v7_3.toString());
        android.widget.TextView v6_4 = this.e;
        if (v6_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v6_4 = 0;
        }
        v6_4.addData(v0_5);
        android.widget.TextView v6_5 = this.e;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v6_5 = 0;
        }
        v6_5.notifyDataSetChanged();
        android.widget.TextView v6_6 = this.b;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        android.widget.TextView v6_7 = v6_6.tvAddCount;
        String v7_5 = this.e;
        if (v7_5 != null) {
            v2 = v7_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v6_7.setText(String.valueOf((5 - v2.getData().size())));
        return;
    }

    private final Object a0(kotlin.coroutines.Continuation p17)
    {
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_1;
        if (!(p17 instanceof com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$addBtn$1)) {
            v2_1 = new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$addBtn$1(this, p17);
        } else {
            v2_1 = ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$addBtn$1) p17);
            int v3_7 = ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$addBtn$1) p17).j;
            if ((v3_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$addBtn$1) p17).j = (v3_7 - -2147483648);
            }
        }
        java.util.List v14_5;
        java.util.List v13_8;
        String v7_0;
        Object v1_23;
        String v7_1;
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_3;
        java.util.List v5_2;
        java.util.List v6_13;
        java.util.List v4_5;
        java.util.List v4_3;
        String v9_0;
        String v8_1;
        java.util.List v5_1;
        int v3_2;
        Object v1_1 = v2_1.h;
        int v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v4_0 = v2_1.j;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Object v1_11 = com.yunke.util.LogUtils.a;
            java.util.List v4_4 = this.c0().i().getValue();
            String v7_3 = new StringBuilder();
            v7_3.append("--viewModel.mType.value--");
            v7_3.append(v4_4);
            v1_11.c(v7_3.toString());
            java.util.List v4_8 = this.e;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v4_8 = 0;
            }
            if (v4_8.getData().size() != 0) {
                java.util.List v4_15;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c0().i().getValue(), "1")) {
                    v4_15 = "默认应答";
                } else {
                    java.util.List v4_16 = this.b;
                    if (v4_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_16 = 0;
                    }
                    v4_15 = v4_16.editGroupName.getText().toString();
                }
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.c0().i().getValue(), "1")) || ((v4_15.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_15, "默认应答")))) {
                    String v9_8 = this.b;
                    if (v9_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v9_8 = 0;
                    }
                    String v9_13;
                    String v9_12 = kotlin.text.StringsKt.toIntOrNull(v9_8.editStartIndexCount.getText().toString());
                    if (v9_12 == null) {
                        v9_13 = 0;
                    } else {
                        v9_13 = v9_12.intValue();
                    }
                    if (v9_13 > null) {
                        if (v9_13 < 60) {
                            String v12_6;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c0().i().getValue(), "2")) {
                                v12_6 = this.c0().c();
                            } else {
                                java.util.List v13_2 = new StringBuilder();
                                v13_2.append(com.yunke.login.l0.C().userId);
                                v13_2.append("default");
                                v12_6 = com.yunke.common.utils.r.a(v13_2.toString());
                            }
                            java.util.List v13_3 = this.b;
                            if (v13_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v13_3 = 0;
                            }
                            java.util.List v13_6 = v13_3.editSuffix.getText().toString();
                            java.util.List v14_0 = this.b;
                            if (v14_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v14_0 = 0;
                            }
                            String v10_2;
                            if (!v14_0.switchSuffix.isChecked()) {
                                v10_2 = "";
                            } else {
                                if (!android.text.TextUtils.isEmpty(v13_6)) {
                                    v10_2 = v13_6;
                                } else {
                                    v10_2 = "[此消息来自营销数智员工回复]";
                                }
                            }
                            java.util.List v13_7 = this.c0();
                            java.util.List v14_1 = this.d;
                            if (v14_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("accurateAdapter");
                                v14_1 = 0;
                            }
                            v13_8 = v13_7.f(v14_1.getData());
                            java.util.List v14_4 = this.c0();
                            String v15_0 = this.c;
                            if (v15_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fuzzAdapter");
                                v15_0 = 0;
                            }
                            v14_5 = v14_4.f(v15_0.getData());
                            String v15_4 = new StringBuilder();
                            v15_4.append("---accurateList--");
                            v15_4.append(v13_8);
                            v1_11.c(v15_4.toString());
                            java.util.List v6_3 = new StringBuilder();
                            v6_3.append("---fuzzList--");
                            v6_3.append(v14_5);
                            v1_11.c(v6_3.toString());
                            if (kotlin.collections.CollectionsKt.intersect(v13_8, kotlin.collections.CollectionsKt.toSet(v14_5)).isEmpty()) {
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.c0().i().getValue(), "1")) || ((!v13_8.isEmpty()) || (!v14_5.isEmpty()))) {
                                    Object v1_18 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0)).Z(1).S(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0)).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                                    this.g = v1_18;
                                    if (v1_18 != null) {
                                        v1_18.P();
                                    }
                                    Object v1_19 = this.c0();
                                    java.util.List v6_9 = this.e;
                                    if (v6_9 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                                        v6_9 = 0;
                                    }
                                    if (!v1_19.n(v6_9.getData())) {
                                        java.util.List v6_11 = this.e;
                                        if (v6_11 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                                            v6_11 = 0;
                                        }
                                        java.util.List v6_12 = v6_11.getData();
                                        v2_1.a = this;
                                        v2_1.b = v4_15;
                                        v2_1.c = v12_6;
                                        v2_1.d = v10_2;
                                        v2_1.e = v13_8;
                                        v2_1.f = v14_5;
                                        v2_1.g = v9_13;
                                        v2_1.j = 1;
                                        v1_1 = com.yunke.helper.utils.AddMaterialNewsUtil.a.i(v6_12, v2_1);
                                        if (v1_1 != v3_1) {
                                            v2_3 = this;
                                            v3_2 = v9_13;
                                            v7_0 = v10_2;
                                            v8_1 = v12_6;
                                            v5_1 = v13_8;
                                            v9_0 = v4_15;
                                            v4_3 = v14_5;
                                            v1_23 = ((java.util.List) v1_1);
                                            v14_5 = v4_3;
                                            v13_8 = v5_1;
                                            v6_13 = v7_0;
                                            v4_5 = v8_1;
                                            v5_2 = v9_0;
                                            v7_1 = v3_2;
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        Object v1_22 = this.e;
                                        if (v1_22 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                                            v1_22 = 0;
                                        }
                                        v1_23 = v1_22.getData();
                                        v2_3 = this;
                                        v5_2 = v4_15;
                                        v7_1 = v9_13;
                                        v6_13 = v10_2;
                                        v4_5 = v12_6;
                                    }
                                } else {
                                    com.yunke.common.util.a.b(this, "请设置关键词！");
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                com.yunke.common.util.a.b(this, "关键词重复，请重新输入！");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            com.yunke.common.util.a.b(this, "设置仅支持小于60分钟");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.common.util.a.b(this, "请设置延迟时间");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "名称异常");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                com.yunke.common.util.a.b(this, "请设置应答内容！");
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v3_2 = v2_1.g;
                v4_3 = ((java.util.List) v2_1.f);
                v5_1 = ((java.util.List) v2_1.e);
                v7_0 = ((String) v2_1.d);
                v8_1 = ((String) v2_1.c);
                v9_0 = ((String) v2_1.b);
                v2_3 = ((com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        String v8_4;
        if (v1_23 == null) {
            v8_4 = 0;
        } else {
            v8_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_23.size());
        }
        String v9_3 = new StringBuilder();
        v9_3.append("---materialData--");
        v9_3.append(v8_4);
        com.yunke.util.LogUtils.a.c(v9_3.toString());
        if ((v1_23 != null) && (!v1_23.isEmpty())) {
            com.yunke.helper.ui.task.TaskDataUtils.a.G(v2_3, v1_23);
            v2_3.c0().q(v4_5, v5_2, v6_13, v7_1, v2_3.c0().e(v13_8, v14_5), v2_3.c0().j(v1_23), v2_3.h, v2_3.i, v2_3.c0().d());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void addMaterialResult(java.util.List p6)
    {
        if (!p6.isEmpty()) {
            String v0_3;
            String v6_3 = ((com.luck.picture.lib.entity.LocalMedia) p6.get(0));
            String v1_2 = com.yunke.util.LogUtils.a;
            String v2_6 = v6_3.getFileName();
            int v3_1 = new StringBuilder();
            v3_1.append("fileLocalMedia: ");
            v3_1.append(v2_6);
            v1_2.c(v3_1.toString());
            String v2_1 = v6_3.getMimeType();
            int v3_3 = new StringBuilder();
            v3_3.append("fileLocalMedia.mimeType: ");
            v3_3.append(v2_1);
            v1_2.c(v3_3.toString());
            String v1_0 = v6_3.getMimeType();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            if (!kotlin.text.StringsKt.startsWith$default(v1_0, "video", 0, 2, 0)) {
                v0_3 = "2";
            } else {
                v0_3 = "3";
            }
            String v1_1 = v6_3.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "fileLocalMedia.realPath");
            String v6_1 = v6_3.getFileName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "fileLocalMedia.fileName");
            this.Z(v0_3, v1_1, v6_1);
        }
        return;
    }

    private final String b0(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("HH:mm").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel c0()
    {
        return ((com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel) this.f.getValue());
    }

    private final void d0(boolean p7)
    {
        android.widget.ImageView v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3_1;
        if (!p7) {
            v3_1 = 2131232004;
        } else {
            v3_1 = 2131232617;
        }
        v0_0.ivEdit.setImageResource(v3_1);
        android.widget.ImageView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_0;
        int v3_0 = 8;
        if (!p7) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_1.ivSuffixTitle.setVisibility(v5_0);
        android.widget.ImageView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v5_1;
        if (!p7) {
            v5_1 = 0;
        } else {
            v5_1 = 8;
        }
        v0_3.switchSuffix.setVisibility(v5_1);
        android.widget.ImageView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_2;
        if (!p7) {
            v5_2 = 8;
        } else {
            v5_2 = 0;
        }
        v0_5.ivMessage.setVisibility(v5_2);
        android.widget.ImageView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v5_3;
        if (!p7) {
            v5_3 = 8;
        } else {
            v5_3 = 0;
        }
        v0_7.ivKey.setVisibility(v5_3);
        android.widget.ImageView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v5_4;
        if (!p7) {
            v5_4 = 8;
        } else {
            v5_4 = 0;
        }
        v0_9.ivDateMessage.setVisibility(v5_4);
        android.widget.ImageView v0_11 = this.b;
        if (v0_11 != null) {
            v1 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p7) {
            v3_0 = 0;
        }
        v1.ivDelayMessage.setVisibility(v3_0);
        return;
    }

    private final void e0()
    {
        this.c = new com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLabelAdapter$1(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLabelAdapter$2(this), 0, 0, 12, 0);
        androidx.recyclerview.widget.RecyclerView v0_1 = this.b;
        String v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvFuzz;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.rvFuzz");
        this.i0(v0_2);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.rvFuzz;
        String v3_1 = this.c;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fuzzAdapter");
            v3_1 = 0;
        }
        v0_4.setAdapter(v3_1);
        this.d = new com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLabelAdapter$3(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLabelAdapter$4(this), 0, 0, 12, 0);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rvAccurate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "binding.rvAccurate");
        this.i0(v0_6);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.rvAccurate;
        String v1_3 = this.d;
        if (v1_3 != null) {
            v2_0 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("accurateAdapter");
        }
        v0_8.setAdapter(v2_0);
        return;
    }

    private final void f0()
    {
        this.e = new com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initNewsRv$1(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.b;
        String v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.rv;
        String v1_2 = this.e;
        if (v1_2 != null) {
            v2 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v0_4.setAdapter(v2);
        return;
    }

    private final void g0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initTitle$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        com.yunke.view.TitlebarUI v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setTitleClickListener(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initTitle$1(this));
        return;
    }

    private static final void h0(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6.c0().m().getValue(), Boolean.FALSE)) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initView$1$1(p6, 0), 3, 0);
        }
        return;
    }

    private final void i0(androidx.recyclerview.widget.RecyclerView p4)
    {
        int v0_1 = new com.google.android.flexbox.FlexboxLayoutManager(this);
        v0_1.setFlexDirection(0);
        v0_1.setFlexWrap(1);
        v0_1.setAlignItems(0);
        p4.setLayoutManager(v0_1);
        p4.setItemAnimator(0);
        return;
    }

    private final void initLiveData()
    {
        this.c0().l();
        this.c0().m().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$1(this)));
        this.c0().i().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$2(this)));
        this.c0().h().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$3(this)));
        this.c0().g().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$4(this)));
        this.c0().b().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$5(this)));
        this.c0().k().observe(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initLiveData$6(this)));
        return;
    }

    private final void j0(android.widget.TextView p4)
    {
        boolean[] v0_1 = new boolean[6];
        v0_1 = {0, 0, 0, 1, 1, 0};
        new m.b(this, new com.yunke.helper.ui.materialHome.windowReply.a(this, p4)).G("请选择时间").E(-16777216).x(android.graphics.Color.parseColor("#1D7BFF")).h(android.graphics.Color.parseColor("#1D7BFF")).H(v0_1).b().x();
        return;
    }

    private static final void k0(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p3, android.widget.TextView p4, java.util.Date p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "date");
        String v6_3 = p3.b0(p5);
        if (!android.text.TextUtils.isEmpty(v6_3)) {
            long v0_0 = p4.getId();
            String v1_0 = p3.b;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            if (v0_0 != v1_0.tvStartTime.getId()) {
                p3.i = p5.getTime();
            } else {
                p3.h = p5.getTime();
            }
            com.yunke.util.LogUtils v3_1 = com.yunke.util.LogUtils.a;
            long v0_4 = new StringBuilder();
            v0_4.append("time: ");
            v0_4.append(v6_3);
            v3_1.c(v0_4.toString());
            long v0_6 = p5.getTime();
            String v5_2 = new StringBuilder();
            v5_2.append("timeLong: ");
            v5_2.append(v0_6);
            v3_1.c(v5_2.toString());
            p4.setText(v6_3);
        }
        return;
    }

    private final void openFilePicker()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        int v1_1 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "buildRootUri(\"com.androi…ge.documents\", \"primary\")");
        v0_1.putExtra("android.provider.extra.INITIAL_URI", v1_1);
        this.startActivityForResult(v0_1, this.a);
        return;
    }

    private final void swapItem(int p6, int p7)
    {
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_0 = this.e;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_0.getItem(p6));
        int v7_1 = (p7 + p6);
        if (v7_1 >= 0) {
            int v3_0 = this.e;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v3_0 = 0;
            }
            if (v7_1 < v3_0.getData().size()) {
                int v3_3 = this.e;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_3 = 0;
                }
                int v3_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.getItem(v7_1));
                int v4 = this.e;
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v4 = 0;
                }
                v4.setData(p6, v3_5);
                int v3_6 = this.e;
                if (v3_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_6 = 0;
                }
                v3_6.setData(v7_1, v0_3);
                com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_1 = this.e;
                if (v0_1 != null) {
                    v1 = v0_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                }
                v1.notifyItemMoved(p6, v7_1);
            }
        }
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.windowReply.b v1_4;
        android.widget.TextView v0_0 = this.c0();
        com.yunke.helper.ui.materialHome.windowReply.b v1_1 = this.getIntent();
        long v2_0 = 0;
        if (v1_1 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_1.getExtras();
        }
        v0_0.extras(v1_4);
        this.g0();
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clAddMessage.setOnClickListener(this);
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvStartTime.setOnClickListener(this);
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvEndTime.setOnClickListener(this);
        android.widget.TextView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvStartIndexSetting.setOnClickListener(this);
        this.f0();
        this.e0();
        this.initLiveData();
        this.h = 0;
        this.i = 0;
        android.widget.TextView v0_9 = this.b;
        if (v0_9 != null) {
            v2_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v2_0.btn, 3000, new com.yunke.helper.ui.materialHome.windowReply.b(this));
        return;
    }

    protected void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        if ((p7 == this.a) && ((p8 == -1) && (p9 != null))) {
            String v7_12 = p9.getData();
            if (v7_12 != null) {
                String v8_2 = this.getContentResolver().getType(v7_12);
                com.yunke.util.LogUtils v9_1 = com.yunke.util.LogUtils.a;
                com.yunke.helper.utils.TaskPushFileUtils v0_2 = new StringBuilder();
                v0_2.append("---mimeType--");
                v0_2.append(v8_2);
                v9_1.c(v0_2.toString());
                if (!android.text.TextUtils.isEmpty(v8_2)) {
                    java.io.File v2 = com.blankj.utilcode.util.s1.g(v7_12);
                    com.yunke.helper.utils.TaskPushFileUtils v0_5 = com.yunke.helper.utils.TaskPushFileUtils.a;
                    String v7_2 = v0_5.e(this, v7_12);
                    if (v7_2 == null) {
                        String v7_3 = v2.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "file.name");
                        if (v8_2 == null) {
                            v8_2 = "";
                        }
                        v7_2 = v0_5.d(v7_3, v8_2);
                    }
                    String v3 = v7_2;
                    String v7_5 = new StringBuilder();
                    v7_5.append("fileNameFromUri: ");
                    v7_5.append(v3);
                    v9_1.c(v7_5.toString());
                    String v7_7 = v2.getAbsolutePath();
                    String v8_5 = new StringBuilder();
                    v8_5.append("Selected file: ");
                    v8_5.append(v7_7);
                    v9_1.c(v8_5.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "file");
                    if (v0_5.g(this, v2, v3, 52428800)) {
                        String v7_11 = v2.getAbsolutePath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "file.absolutePath");
                        this.Z("5", v7_11, v3);
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "无法识别文件，请重新获取");
                    return;
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p11)
    {
        String v1_0;
        android.widget.EditText v0_0 = 0;
        if (p11 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p11.getId());
        }
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_0 = this.b;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_2 = v2_0.tvStartTime.getId();
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_3 = this.b;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_5 = v2_3.tvEndTime.getId();
            if ((v1_0 == null) || (v1_0.intValue() != v2_5)) {
                com.yunke.helper.ui.function.FunctionUiHelper v11_2 = this.b;
                if (v11_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v11_2 = 0;
                }
                com.yunke.helper.ui.function.FunctionUiHelper v11_4 = v11_2.clAddMessage.getId();
                if ((v1_0 == null) || (v1_0.intValue() != v11_4)) {
                    com.yunke.helper.ui.function.FunctionUiHelper v11_9 = this.b;
                    if (v11_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v11_9 = 0;
                    }
                    com.yunke.helper.ui.function.FunctionUiHelper v11_11 = v11_9.tvStartIndexSetting.getId();
                    if ((v1_0 != null) && (v1_0.intValue() == v11_11)) {
                        String v1_4 = this.b;
                        if (v1_4 != null) {
                            v0_0 = v1_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        android.widget.EditText v0_3 = v0_0.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(this, v0_3);
                    }
                } else {
                    com.yunke.helper.ui.function.FunctionUiHelper v11_5 = this.e;
                    if (v11_5 != null) {
                        v0_0 = v11_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    }
                    if (v0_0.getData().size() < 5) {
                        com.yunke.helper.utils.AddMaterialNewsUtil.a.f(this, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$1(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$2(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$3(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$4(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$5(this), new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$6(this), 1);
                        return;
                    }
                }
                return;
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p11, "null cannot be cast to non-null type android.widget.TextView");
        this.j0(((android.widget.TextView) p11));
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.refreshNotificationReply(this);
        com.lxj.xpopup.core.BasePopupView v0_1 = this.g;
        if (v0_1 != null) {
            v0_1.t();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAddWindowNotificationReplyGroupBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…ationReplyGroupActivity))");
        this.b = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
