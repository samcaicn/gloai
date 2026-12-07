package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsg$processMediaFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    boolean a;
    int b;
    private synthetic Object c;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a d;
    final synthetic com.yunke.rpa.uni.UiObject e;

    WechatWorkGetSendPrivateMsg$processMediaFile$1(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a p1, com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1 v0_1 = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1(this.d, this.e, p5);
        v0_1.c = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        StringBuilder v4_4;
        Object v1_1;
        Object v1_5;
        StringBuilder v4_5;
        kotlin.NoWhenBranchMatchedException v0_45;
        kotlin.NoWhenBranchMatchedException v0_7;
        kotlin.NoWhenBranchMatchedException v0_6;
        Object v1_9;
        Object v1_3;
        kotlin.NoWhenBranchMatchedException v0_15;
        kotlin.NoWhenBranchMatchedException v0_14;
        kotlin.NoWhenBranchMatchedException v0_2;
        int v14_0;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.util.WechatFileUtil$FileType v7 = 0;
        Object v1_38 = "失败";
        com.yunke.util.WechatFileUtil$FileType v10 = "";
        switch (this.b) {
            case 0:
                kotlin.ResultKt.throwOnFailure(p18);
                v0_45 = ((kotlinx.coroutines.CoroutineScope) this.c);
                StringBuilder v4_8 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1$WhenMappings.a[this.d.ordinal()];
                if (v4_8 == 1) {
                    int v5_3 = this.e;
                    this.c = v0_45;
                    this.b = 1;
                    v4_5 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.x(v5_3, 1, this);
                    if (v4_5 != v6) {
                        StringBuilder v4_10 = ((Boolean) v4_5);
                        int v5_4 = v4_10.booleanValue();
                        int v14_2 = com.yunke.helper.script.Script.a.n();
                        if (v5_4 != 0) {
                            v1_38 = "成功";
                        }
                        String v2_15 = new StringBuilder();
                        v2_15.append("图片保存操作");
                        v2_15.append(v1_38);
                        com.yunke.util.j.a(v14_2, v2_15.toString());
                        v1_1 = v4_10.booleanValue();
                        v1_5 = v0_45;
                        v0_2 = v1_1;
                        this.c = v1_5;
                        this.a = v0_2;
                        this.b = 4;
                        if (kotlinx.coroutines.DelayKt.delay(2000, this) != v6) {
                            v14_0 = v0_2;
                            boolean v15 = v1_5;
                            kotlin.NoWhenBranchMatchedException v0_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            this.c = v15;
                            this.a = v14_0;
                            this.b = 5;
                            v0_7 = com.yunke.rpa.uni.BySelector.m0(v0_5, 0, this, 1, 0);
                            if (v0_7 != v6) {
                                v1_9 = v15;
                                if (((com.yunke.rpa.uni.UiObject) v0_7) != null) {
                                    if (v14_0 != 0) {
                                        kotlin.NoWhenBranchMatchedException v0_22 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1$WhenMappings.a[this.d.ordinal()];
                                        if (v0_22 == 1) {
                                            v0_14 = com.yunke.util.WechatFileUtil$FileType.a;
                                        } else {
                                            if (v0_22 == 2) {
                                                v0_14 = com.yunke.util.WechatFileUtil$FileType.b;
                                            } else {
                                                if (v0_22 != 3) {
                                                    throw new kotlin.NoWhenBranchMatchedException();
                                                } else {
                                                    v0_14 = com.yunke.util.WechatFileUtil$FileType.c;
                                                }
                                            }
                                        }
                                        this.c = v0_14;
                                        this.b = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, this) != v6) {
                                            this.c = 0;
                                            this.b = 8;
                                            v0_6 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.S(v0_14, this);
                                            if (v0_6 != v6) {
                                                kotlin.NoWhenBranchMatchedException v0_25 = ((kotlin.Pair) v0_6);
                                                if (v0_25 == null) {
                                                    kotlin.NoWhenBranchMatchedException v0_27 = com.yunke.helper.script.Script.a.n();
                                                    Object v1_18 = this.d.d();
                                                    String v2_6 = new StringBuilder();
                                                    v2_6.append(v1_18);
                                                    v2_6.append("上传失败");
                                                    com.yunke.util.j.a(v0_27, v2_6.toString());
                                                    return new kotlin.Pair("", this.d.e());
                                                } else {
                                                    Object v1_24 = ((String) v0_25.component1());
                                                    kotlin.NoWhenBranchMatchedException v0_31 = ((String) v0_25.component2());
                                                    if (v0_31 != null) {
                                                        if (!android.text.TextUtils.isEmpty(v0_31)) {
                                                            v7 = v0_31;
                                                        }
                                                        if (v7 != null) {
                                                            v10 = v7;
                                                        }
                                                    }
                                                    kotlin.NoWhenBranchMatchedException v0_34 = com.yunke.helper.script.Script.a.n();
                                                    String v2_9 = this.d.d();
                                                    StringBuilder v4_3 = new StringBuilder();
                                                    v4_3.append(v2_9);
                                                    v4_3.append("上传完成 - 文件类型: ");
                                                    v4_3.append(v1_24);
                                                    v4_3.append(", 路径: ");
                                                    v4_3.append(v10);
                                                    com.yunke.util.j.a(v0_34, v4_3.toString());
                                                    return new kotlin.Pair(v10, this.d.e());
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        kotlin.NoWhenBranchMatchedException v0_38 = com.yunke.helper.script.Script.a.n();
                                        Object v1_31 = this.d.d();
                                        String v2_12 = new StringBuilder();
                                        v2_12.append(v1_31);
                                        v2_12.append("保存失败");
                                        com.yunke.util.j.a(v0_38, v2_12.toString());
                                        return new kotlin.Pair("", this.d.e());
                                    }
                                } else {
                                    kotlin.NoWhenBranchMatchedException v0_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("按住 说话").w0(1);
                                    this.c = v1_9;
                                    this.a = v14_0;
                                    this.b = 6;
                                    v0_15 = com.yunke.rpa.uni.BySelector.m0(v0_13, 0, this, 1, 0);
                                    if (v0_15 != v6) {
                                        if (((com.yunke.rpa.uni.UiObject) v0_15) != null) {
                                        } else {
                                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.a.f());
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                    if (v4_8 == 2) {
                        int v5_6 = this.e;
                        this.c = v0_45;
                        this.b = 2;
                        v4_4 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.x(v5_6, 0, this);
                        if (v4_4 != v6) {
                            StringBuilder v4_12 = ((Boolean) v4_4);
                            int v5_7 = v4_12.booleanValue();
                            int v14_5 = com.yunke.helper.script.Script.a.n();
                            if (v5_7 != 0) {
                                v1_38 = "成功";
                            }
                            String v2_17 = new StringBuilder();
                            v2_17.append("视频保存操作");
                            v2_17.append(v1_38);
                            com.yunke.util.j.a(v14_5, v2_17.toString());
                            v1_1 = v4_12.booleanValue();
                        } else {
                        }
                    } else {
                        if (v4_8 != 3) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            this.c = v0_45;
                            this.b = 3;
                            v1_3 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a.w(this);
                            if (v1_3 != v6) {
                                v1_1 = ((Boolean) v1_3).booleanValue();
                            } else {
                            }
                        }
                    }
                }
            case 1:
                v0_45 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                v4_5 = p18;
                break;
            case 2:
                v0_45 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                v4_4 = p18;
                break;
            case 3:
                v0_45 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                v1_3 = p18;
                break;
            case 4:
                v0_2 = this.a;
                v1_5 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                break;
            case 5:
                kotlin.NoWhenBranchMatchedException v0_33 = this.a;
                v1_9 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                v14_0 = v0_33;
                v0_7 = p18;
                break;
            case 6:
                kotlin.NoWhenBranchMatchedException v0_20 = this.a;
                kotlin.ResultKt.throwOnFailure(p18);
                v14_0 = v0_20;
                v0_15 = p18;
                break;
            case 7:
                v0_14 = ((com.yunke.util.WechatFileUtil$FileType) this.c);
                kotlin.ResultKt.throwOnFailure(p18);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(p18);
                v0_6 = p18;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v6;
    }
}
