package com.yunke.helper.newScript.nodes;
public final class TiktokSelectNodes$MEDIA_PICKER_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokSelectNodes$MEDIA_PICKER_PAGE$1()
    {
        this.a = "素材选择页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b) p13);
            com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b) p13).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_8;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v11;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$b v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_4 = com.yunke.rpa.api.By.a.z("拍摄，按钮").d0("com.ss.android.yumme.video");
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_4.l0(3000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                Object v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_5 != null) {
                    com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_7 = v13_5.u0();
                    if (v1_7 != null) {
                        v4.a = v11;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                    v1_8 = v11;
                    v4.a = v1_8;
                    v4.d = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v4) != v0_1) {
                        v4.a = 0;
                        v4.d = 4;
                        Object v13_11 = v1_8.b(v4);
                        if (v13_11 != v0_1) {
                            return v13_11;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1 v1_5 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_5;
            } else {
                if (v1_1 == 2) {
                    v1_8 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        v1_8 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                            return v13_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p11)
    {
        IllegalStateException v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$a) p11);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$a) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$MEDIA_PICKER_PAGE$1$a) p11).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_4 = com.yunke.rpa.api.By.a.R0("所有照片").d0("com.ss.android.yumme.video");
            v0_2.d = 1;
            v11_1 = v11_4.l0(300, v0_2);
            if (v11_1 != v1_1) {
                Boolean v11_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a.R0("上传").d0("com.ss.android.yumme.video");
                v0_2.a = v11_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_4.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v11_5;
                    v11_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if ((v0_4 == null) && (((com.yunke.rpa.uni.UiObject) v11_1) == null)) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.c();
    }

    public String getName()
    {
        return this.a;
    }
}
