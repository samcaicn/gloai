package com.yunke.home.ui.newai.document;
final class CreateDocumentFragment$submitCreate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic com.yunke.home.model.response.Dataset $dataset;
    final synthetic String $filePath;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.newai.document.CreateDocumentFragment this$0;

    public CreateDocumentFragment$submitCreate$1(com.yunke.home.ui.newai.document.CreateDocumentFragment p1, String p2, com.yunke.home.model.response.Dataset p3, String p4, java.util.List p5, boolean p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$contentType = p2;
        this.$dataset = p3;
        this.$title = p4;
        this.$tags = p5;
        this.$toVector = p6;
        this.$filePath = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1(this.this$0, this.$contentType, this.$dataset, this.$title, this.$tags, this.$toVector, this.$filePath, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment v0_24;
        String v2_4 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.newai.document.CreateDocumentFragment v0_26 = this.label;
        String v8 = 0;
        try {
            if (v0_26 == null) {
                kotlin.e.b(p17);
                this.this$0.showLoadingDialog("上传文件中...", 1);
                com.yunke.home.ui.newai.document.CreateDocumentFragment v0_22 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.newai.document.CreateDocumentViewModel v9_3 = new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$1(this.$filePath, 0);
                this.label = 1;
                v0_24 = kotlinx.coroutines.g.e(v0_22, v9_3, this);
                if (v0_24 != v2_4) {
                    com.yunke.home.ui.newai.document.CreateDocumentFragment v0_31 = ((String) v0_24);
                    Object v4_3 = com.yunke.home.ui.newai.document.CreateDocumentFragment.F(this.this$0);
                    if (v4_3 == null) {
                        v8 = v0_31;
                        if ((v8 != null) && (!kotlin.text.StringsKt__StringsKt.W(v8))) {
                            this.this$0.dismissLoadingDialog();
                            com.yunke.home.ui.newai.document.CreateDocumentFragment v0_3 = new StringBuilder();
                            v0_3.append("https://yk-livem-cdn.yunkecn.com/");
                            v0_3.append(v8);
                            String v13 = v0_3.toString();
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.M(this.this$0, v13);
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.L(this.this$0, this.$contentType);
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.G(this.this$0).c(this.$dataset.getId(), this.$title, this.$tags, v13, this.$toVector, this.$contentType);
                            return kotlin.l.a;
                        } else {
                            this.this$0.dismissLoadingDialog();
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.H(this.this$0, 0);
                            ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.this$0.getVb()).slBtn.setEnabled(1);
                            kotlin.l v1_2 = this.this$0.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v1_2, "文件上传失败，请重试");
                            return kotlin.l.a;
                        }
                    } else {
                        com.yunke.home.ui.newai.document.CreateDocumentFragment v5_2 = this.this$0;
                        try {
                            com.yunke.home.ui.newai.document.CreateDocumentViewModel v9_7 = kotlinx.coroutines.x0.b();
                            String v10_4 = new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1(v4_3, 0);
                            this.L$0 = v0_31;
                            this.L$1 = v5_2;
                            this.label = 2;
                        } catch (Exception) {
                            String v2_5 = v0_31;
                            com.yunke.home.ui.newai.document.CreateDocumentFragment v0_32 = v5_2;
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.K(v0_32, 0);
                            v8 = v2_5;
                        }
                        if (kotlinx.coroutines.g.e(v9_7, v10_4, this) != v2_4) {
                        } else {
                            return v2_4;
                        }
                    }
                } else {
                    return v2_4;
                }
            } else {
                if (v0_26 == 1) {
                    kotlin.e.b(p17);
                    v0_24 = p17;
                } else {
                    if (v0_26 == 2) {
                        v0_32 = ((com.yunke.home.ui.newai.document.CreateDocumentFragment) this.L$1);
                        v2_5 = ((String) this.L$0);
                        kotlin.e.b(p17);
                    } else {
                        if (v0_26 == 3) {
                            com.yunke.home.ui.newai.document.CreateDocumentFragment v0_30 = ((com.yunke.home.ui.newai.document.CreateDocumentFragment) this.L$0);
                            kotlin.e.b(p17);
                            com.yunke.home.ui.newai.document.CreateDocumentFragment.K(v0_30, 0);
                        } else {
                            if (v0_26 == 4) {
                                com.yunke.home.ui.newai.document.CreateDocumentFragment v0_19 = ((com.yunke.home.ui.newai.document.CreateDocumentFragment) this.L$1);
                                kotlin.l v1_4 = ((Throwable) this.L$0);
                                kotlin.e.b(p17);
                                com.yunke.home.ui.newai.document.CreateDocumentFragment.K(v0_19, 0);
                                com.yunke.home.ui.newai.document.CreateDocumentFragment v0_20 = v1_4;
                            } else {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }
            }
        } catch (com.yunke.home.ui.newai.document.CreateDocumentFragment v0_25) {
            String v10_2 = new Object[0];
            timber.log.Timber.a.t(v0_25, "submitCreate upload", v10_2);
            com.yunke.home.ui.newai.document.CreateDocumentFragment v0_28 = com.yunke.home.ui.newai.document.CreateDocumentFragment.F(this.this$0);
            if (v0_28 == null) {
            } else {
                Object v4_1 = this.this$0;
                try {
                    kotlinx.coroutines.h0 v6_2 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.newai.document.CreateDocumentViewModel v9_6 = new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1(v0_28, 0);
                    this.L$0 = v4_1;
                    this.label = 3;
                } catch (Exception) {
                    v0_30 = v4_1;
                }
                if (kotlinx.coroutines.g.e(v6_2, v9_6, this) != v2_4) {
                }
            }
        } catch (com.yunke.home.ui.newai.document.CreateDocumentFragment v0_20) {
            String v3_1 = com.yunke.home.ui.newai.document.CreateDocumentFragment.F(this.this$0);
            if (v3_1 != null) {
                com.yunke.home.ui.newai.document.CreateDocumentFragment v5_0 = this.this$0;
                try {
                    kotlinx.coroutines.h0 v6_1 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1 v7_1 = new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1(v3_1, 0);
                    this.L$0 = v0_20;
                    this.L$1 = v5_0;
                    this.label = 4;
                } catch (Exception) {
                    v1_4 = v0_20;
                    v0_19 = v5_0;
                }
                if (kotlinx.coroutines.g.e(v6_1, v7_1, this) != v2_4) {
                }
            }
        } catch (Exception) {
        } catch (Exception) {
        } catch (Exception) {
        }
        throw v0_20;
    }
}
