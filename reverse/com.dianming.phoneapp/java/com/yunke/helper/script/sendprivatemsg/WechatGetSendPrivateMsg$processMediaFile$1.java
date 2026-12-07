package com.yunke.helper.script.sendprivatemsg;
final class WechatGetSendPrivateMsg$processMediaFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    boolean a;
    Object b;
    int c;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a d;
    final synthetic com.yunke.rpa.uni.UiObject e;
    final synthetic com.yunke.rpa.uni.UiObject f;
    final synthetic com.yunke.rpa.uni.UiObject g;

    WechatGetSendPrivateMsg$processMediaFile$1(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$a p1, com.yunke.rpa.uni.UiObject p2, com.yunke.rpa.uni.UiObject p3, com.yunke.rpa.uni.UiObject p4, kotlin.coroutines.Continuation p5)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1(this.d, this.e, this.f, this.g, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        kotlin.NoWhenBranchMatchedException v0_36;
        kotlin.NoWhenBranchMatchedException v0_0;
        kotlin.NoWhenBranchMatchedException v0_6;
        kotlin.NoWhenBranchMatchedException v0_2;
        String v11_1;
        kotlin.NoWhenBranchMatchedException v0_7;
        kotlin.NoWhenBranchMatchedException v0_12;
        kotlin.NoWhenBranchMatchedException v0_35;
        com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1 v5_0 = this;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.util.WechatFileUtil$FileType v7 = 0;
        com.yunke.util.WechatFileUtil$FileType v8 = "";
        String v11_0 = "失败";
        switch (this.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(p17);
                kotlin.NoWhenBranchMatchedException v0_40 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1$WhenMappings.a[this.d.ordinal()];
                if (v0_40 == 1) {
                    Object v1_37 = this.e;
                    this.c = 1;
                    v0_36 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a.c(v1_37, this);
                    if (v0_36 != v6) {
                        kotlin.NoWhenBranchMatchedException v0_42 = ((Boolean) v0_36);
                        Object v1_38 = v0_42.booleanValue();
                        String v2_13 = com.yunke.helper.script.Script.a.n();
                        if (v1_38 != null) {
                            v11_0 = "成功";
                        }
                        Object v1_40 = new StringBuilder();
                        v1_40.append("文件保存操作");
                        v1_40.append(v11_0);
                        com.yunke.util.j.a(v2_13, v1_40.toString());
                        v0_2 = v0_42.booleanValue();
                        this.a = v0_2;
                        this.c = 4;
                        if (kotlinx.coroutines.DelayKt.delay(2000, this) != v6) {
                            v11_1 = v0_2;
                            kotlin.NoWhenBranchMatchedException v0_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            this.a = v11_1;
                            this.c = 5;
                            v0_7 = com.yunke.rpa.uni.BySelector.m0(v0_5, 0, this, 1, 0);
                            v5_0 = this;
                            if (v0_7 != v6) {
                                if (((com.yunke.rpa.uni.UiObject) v0_7) == null) {
                                    kotlin.NoWhenBranchMatchedException v0_9 = com.yunke.rpa.api.By.a;
                                    if (v0_9.q("android.widget.Button").n0("按住 说话").P(2000) == null) {
                                        v0_9.f();
                                    }
                                }
                                if (v11_1 != null) {
                                    kotlin.NoWhenBranchMatchedException v0_14 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg$processMediaFile$1$WhenMappings.a[v5_0.d.ordinal()];
                                    if (v0_14 == 1) {
                                        v0_12 = com.yunke.util.WechatFileUtil$FileType.c;
                                    } else {
                                        if (v0_14 == 2) {
                                            v0_12 = com.yunke.util.WechatFileUtil$FileType.a;
                                        } else {
                                            if (v0_14 != 3) {
                                                throw new kotlin.NoWhenBranchMatchedException();
                                            } else {
                                                v0_12 = com.yunke.util.WechatFileUtil$FileType.b;
                                            }
                                        }
                                    }
                                    v5_0.b = v0_12;
                                    v5_0.c = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v5_0) != v6) {
                                        v5_0.b = 0;
                                        v5_0.c = 7;
                                        v0_6 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a.C(v0_12, v5_0);
                                        if (v0_6 != v6) {
                                            kotlin.NoWhenBranchMatchedException v0_18 = ((kotlin.Pair) v0_6);
                                            if (v0_18 == null) {
                                                kotlin.NoWhenBranchMatchedException v0_20 = com.yunke.helper.script.Script.a.n();
                                                Object v1_18 = v5_0.d.d();
                                                String v2_5 = new StringBuilder();
                                                v2_5.append(v1_18);
                                                v2_5.append("上传失败");
                                                com.yunke.util.j.a(v0_20, v2_5.toString());
                                                return new kotlin.Pair("", v5_0.d.e());
                                            } else {
                                                Object v1_24 = ((String) v0_18.component1());
                                                kotlin.NoWhenBranchMatchedException v0_24 = ((String) v0_18.component2());
                                                if (v0_24 != null) {
                                                    if (!android.text.TextUtils.isEmpty(v0_24)) {
                                                        v7 = v0_24;
                                                    }
                                                    if (v7 != null) {
                                                        v8 = v7;
                                                    }
                                                }
                                                kotlin.NoWhenBranchMatchedException v0_26 = com.yunke.helper.script.Script.a.n();
                                                String v2_8 = v5_0.d.d();
                                                StringBuilder v3_3 = new StringBuilder();
                                                v3_3.append(v2_8);
                                                v3_3.append("上传完成 - 文件类型: ");
                                                v3_3.append(v1_24);
                                                v3_3.append(", 路径: ");
                                                v3_3.append(v8);
                                                com.yunke.util.j.a(v0_26, v3_3.toString());
                                                return new kotlin.Pair(v8, v5_0.d.e());
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    kotlin.NoWhenBranchMatchedException v0_30 = com.yunke.helper.script.Script.a.n();
                                    Object v1_30 = v5_0.d.d();
                                    String v2_11 = new StringBuilder();
                                    v2_11.append(v1_30);
                                    v2_11.append("保存失败");
                                    com.yunke.util.j.a(v0_30, v2_11.toString());
                                    return new kotlin.Pair("", v5_0.d.e());
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                    if (v0_40 == 2) {
                        Object v1_42 = this.e;
                        StringBuilder v3_5 = this.f;
                        com.yunke.rpa.uni.UiObject v4_1 = this.g;
                        this.c = 2;
                        v0_35 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a.d(v1_42, 1, v3_5, v4_1, this);
                        if (v0_35 != v6) {
                            kotlin.NoWhenBranchMatchedException v0_44 = ((Boolean) v0_35);
                            Object v1_43 = v0_44.booleanValue();
                            String v2_16 = com.yunke.helper.script.Script.a.n();
                            if (v1_43 != null) {
                                v11_0 = "成功";
                            }
                            Object v1_45 = new StringBuilder();
                            v1_45.append("图片保存操作");
                            v1_45.append(v11_0);
                            com.yunke.util.j.a(v2_16, v1_45.toString());
                            v0_2 = v0_44.booleanValue();
                        } else {
                        }
                    } else {
                        if (v0_40 != 3) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            Object v1_47 = this.e;
                            StringBuilder v3_7 = this.f;
                            com.yunke.rpa.uni.UiObject v4_2 = this.g;
                            this.c = 3;
                            v0_0 = com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a.d(v1_47, 0, v3_7, v4_2, this);
                            if (v0_0 != v6) {
                                kotlin.NoWhenBranchMatchedException v0_1 = ((Boolean) v0_0);
                                Object v1_0 = v0_1.booleanValue();
                                String v2_1 = com.yunke.helper.script.Script.a.n();
                                if (v1_0 != null) {
                                    v11_0 = "成功";
                                }
                                Object v1_2 = new StringBuilder();
                                v1_2.append("视频保存操作");
                                v1_2.append(v11_0);
                                com.yunke.util.j.a(v2_1, v1_2.toString());
                                v0_2 = v0_1.booleanValue();
                            } else {
                            }
                        }
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(p17);
                v0_36 = p17;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(p17);
                v0_35 = p17;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(p17);
                v0_0 = p17;
                break;
            case 4:
                v0_2 = this.a;
                kotlin.ResultKt.throwOnFailure(p17);
                break;
            case 5:
                kotlin.NoWhenBranchMatchedException v0_17 = this.a;
                kotlin.ResultKt.throwOnFailure(p17);
                v11_1 = v0_17;
                v0_7 = p17;
                break;
            case 6:
                v0_12 = ((com.yunke.util.WechatFileUtil$FileType) this.b);
                kotlin.ResultKt.throwOnFailure(p17);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(p17);
                v0_6 = p17;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v6;
    }
}
