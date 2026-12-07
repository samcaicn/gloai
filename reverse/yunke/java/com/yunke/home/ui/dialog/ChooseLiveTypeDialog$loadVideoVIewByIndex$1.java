package com.yunke.home.ui.dialog;
final class ChooseLiveTypeDialog$loadVideoVIewByIndex$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $index;
    int label;
    final synthetic com.yunke.home.ui.dialog.ChooseLiveTypeDialog this$0;

    public ChooseLiveTypeDialog$loadVideoVIewByIndex$1(int p1, com.yunke.home.ui.dialog.ChooseLiveTypeDialog p2, kotlin.coroutines.c p3)
    {
        this.$index = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1(this.$index, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v10_14;
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v1_9 = this.label;
        String v8 = 0;
        if (v1_9 == null) {
            kotlin.e.b(p10);
            String v10_6 = this.$index;
            if (v10_6 == null) {
                String v10_24 = this.this$0.getContext().getExternalFilesDir("edit");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_24);
                String v10_32 = v10_24.getAbsolutePath();
                kotlinx.coroutines.h0 v1_12 = new StringBuilder();
                v1_12.append(v10_32);
                v1_12.append("/live_record_video_demo.mp4");
                String v10_48 = v1_12.toString();
                if (new java.io.File(v10_48).exists()) {
                    String v10_23 = com.bumptech.glide.Glide.with(this.this$0.getContext()).load(com.yunke.home.data.p.a.a(this.$index));
                    int v0_6 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.Q(this.this$0);
                    if (v0_6 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImage");
                        v0_6 = 0;
                    }
                    v10_23.into(v0_6);
                    String v10_26 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                    if (v10_26 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                        v10_26 = 0;
                    }
                    x.c.e(v10_26);
                    String v10_28 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                    if (v10_28 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                        v10_28 = 0;
                    }
                    x.c.r(v10_28);
                    v10_14 = "用录好的视频替摄像头拍摄开播";
                    kotlin.l v9_4 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.S(this.this$0);
                    if (v9_4 != null) {
                        v8 = v9_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                    }
                    v8.setText(v10_14);
                    return kotlin.l.a;
                } else {
                    kotlinx.coroutines.h0 v1_17 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$2 v2_4 = new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$1(this.this$0, v10_48, 0);
                    this.label = 1;
                    if (kotlinx.coroutines.g.e(v1_17, v2_4, this) != v0_0) {
                    }
                }
            } else {
                if (v10_6 == 1) {
                    String v10_53 = com.bumptech.glide.Glide.with(this.this$0.getContext()).load(com.yunke.home.data.p.a.a(this.$index));
                    int v0_18 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.Q(this.this$0);
                    if (v0_18 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImage");
                        v0_18 = 0;
                    }
                    v10_53.into(v0_18);
                    String v10_55 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                    if (v10_55 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                        v10_55 = 0;
                    }
                    x.c.e(v10_55);
                    String v10_57 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                    if (v10_57 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                        v10_57 = 0;
                    }
                    x.c.r(v10_57);
                    v10_14 = "真实摄像头拍摄+播放录制好的主播声音方式直播";
                } else {
                    if (v10_6 == 2) {
                        String v10_60 = this.this$0.getContext().getExternalFilesDir("edit");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_60);
                        String v10_61 = v10_60.getAbsolutePath();
                        kotlinx.coroutines.h0 v1_20 = new StringBuilder();
                        v1_20.append(v10_61);
                        v1_20.append("/live_green_video.mp4");
                        String v10_62 = v1_20.toString();
                        if (new java.io.File(v10_62).exists()) {
                            String v10_33 = com.bumptech.glide.Glide.with(this.this$0.getContext()).load(com.yunke.home.data.p.a.a(this.$index));
                            int v0_10 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.Q(this.this$0);
                            if (v0_10 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImage");
                                v0_10 = 0;
                            }
                            v10_33.into(v0_10);
                            String v10_35 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                            if (v10_35 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                                v10_35 = 0;
                            }
                            x.c.e(v10_35);
                            String v10_37 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                            if (v10_37 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                                v10_37 = 0;
                            }
                            x.c.r(v10_37);
                            v10_14 = "真实摄像头拍摄实景+小窗口播放录制视频的方式直播";
                        } else {
                            kotlinx.coroutines.h0 v1_0 = kotlinx.coroutines.x0.b();
                            com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$2 v2_1 = new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$2(this.this$0, v10_62, 0);
                            this.label = 2;
                            if (kotlinx.coroutines.g.e(v1_0, v2_1, this) != v0_0) {
                            }
                        }
                    } else {
                        if (v10_6 == 3) {
                            String v10_4 = this.this$0.getContext().getExternalFilesDir("edit");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_4);
                            String v10_5 = v10_4.getAbsolutePath();
                            kotlinx.coroutines.h0 v1_2 = new StringBuilder();
                            v1_2.append(v10_5);
                            v1_2.append("/live_green_video.mp4");
                            String v10_7 = v1_2.toString();
                            if (new java.io.File(v10_7).exists()) {
                                String v10_43 = com.bumptech.glide.Glide.with(this.this$0.getContext()).load(com.yunke.home.data.p.a.a(this.$index));
                                int v0_14 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.Q(this.this$0);
                                if (v0_14 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImage");
                                    v0_14 = 0;
                                }
                                v10_43.into(v0_14);
                                String v10_45 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                                if (v10_45 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                                    v10_45 = 0;
                                }
                                x.c.e(v10_45);
                                String v10_47 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                                if (v10_47 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                                    v10_47 = 0;
                                }
                                x.c.r(v10_47);
                                v10_14 = "前后景两个录播视频，如前景视频带绿幕可抠绿直播";
                            } else {
                                kotlinx.coroutines.h0 v1_6 = kotlinx.coroutines.x0.b();
                                com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$3 v3_1 = new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1$3(this.this$0, v10_7, 0);
                                this.label = 3;
                                if (kotlinx.coroutines.g.e(v1_6, v3_1, this) != v0_0) {
                                }
                            }
                        } else {
                            if (v10_6 == 4) {
                                String v10_10 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                                if (v10_10 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                                    v10_10 = 0;
                                }
                                x.c.r(v10_10);
                                String v10_12 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                                if (v10_12 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                                    v10_12 = 0;
                                }
                                x.c.e(v10_12);
                                v10_14 = "与百度慧播星联手打造AI全栈式数字人";
                            } else {
                                if (v10_6 == 5) {
                                    String v10_16 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.P(this.this$0);
                                    if (v10_16 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivImage");
                                        v10_16 = 0;
                                    }
                                    x.c.r(v10_16);
                                    String v10_18 = com.yunke.home.ui.dialog.ChooseLiveTypeDialog.R(this.this$0);
                                    if (v10_18 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivVideoImageCardView");
                                        v10_18 = 0;
                                    }
                                    x.c.e(v10_18);
                                    v10_14 = "自由搭建直播间布局，支持多种组件：视频、相机、图片等";
                                } else {
                                    return kotlin.l.a;
                                }
                            }
                        }
                    }
                }
            }
            return v0_0;
        } else {
            if (v1_9 == 1) {
                kotlin.e.b(p10);
            } else {
                if (v1_9 == 2) {
                    kotlin.e.b(p10);
                } else {
                    if (v1_9 != 3) {
                        kotlin.l v9_2 = new IllegalStateException;
                        v9_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v9_2;
                    } else {
                        kotlin.e.b(p10);
                    }
                }
            }
        }
    }
}
