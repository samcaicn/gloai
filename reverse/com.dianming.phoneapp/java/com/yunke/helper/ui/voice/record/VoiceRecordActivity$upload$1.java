package com.yunke.helper.ui.voice.record;
final class VoiceRecordActivity$upload$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity c;

    VoiceRecordActivity$upload$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.common.net.request.VoiceBody v2_2;
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.VoiceBody v2_3 = this.b;
        com.yunke.helper.ui.voice.VoiceApi v7 = 0;
        try {
            if (v2_3 == null) {
                kotlin.ResultKt.throwOnFailure(p13);
                com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_8 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.common.net.request.VoiceBody v2_1 = new com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1$seconds$1(this.c, 0);
                this.b = 1;
                p13 = kotlinx.coroutines.BuildersKt.withContext(v13_8, v2_1, this);
                if (p13 != v1) {
                    v2_2 = ((Number) p13).intValue();
                    if (v2_2 >= 1) {
                        com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_24 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.M(this.c);
                        if (v13_24 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                            v13_24 = 0;
                        }
                        if (v13_24.exists()) {
                            com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_27 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.M(this.c);
                            if (v13_27 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                                v13_27 = 0;
                            }
                            if (v13_27.length() > 0) {
                                com.yunke.helper.ui.voice.VoiceApi v8_3 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.M(this.c);
                                if (v8_3 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                                    v8_3 = 0;
                                }
                                this.a = v2_2;
                                this.b = 2;
                                p13 = com.yunke.helper.ui.voice.VoiceApi.a.h(v8_3, this);
                                if (p13 != v1) {
                                    if (((String) p13) != null) {
                                        com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_36 = new com.yunke.common.net.request.VoiceBody().setId("").setVoiceType(1).setVoiceTime(com.yunke.helper.ui.VoiceUtils.h()).setVoiceLength(v2_2).setRemark("").setVoicePath(((String) p13)).setIsCollect(1);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_36, "VoiceBody()\n            …         .setIsCollect(1)");
                                        this.b = 3;
                                        p13 = com.yunke.helper.ui.voice.VoiceApi.a.g(v13_36, this);
                                        if (p13 != v1) {
                                            com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_7;
                                            if (((com.yunke.entity.YunkeDataEntity) p13) == null) {
                                                v13_7 = 0;
                                            } else {
                                                v13_7 = ((com.yunke.entity.YunkeDataEntity) p13).getCode();
                                            }
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_7, "10000")) {
                                                com.yunke.helper.ui.voice.record.VoiceRecordActivity.U(this.c, "保存失败，请重试");
                                                com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.c).setValue(com.yunke.helper.ui.voice.record.RecordState.c);
                                            } else {
                                                com.yunke.helper.ui.voice.record.VoiceRecordActivity v13_14 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.M(this.c);
                                                if (v13_14 != null) {
                                                    v7 = v13_14;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                                                }
                                                com.yunke.helper.ui.VoiceUtils.d(v7.getAbsolutePath());
                                                this.c.setResult(-1);
                                                this.c.finish();
                                            }
                                        } else {
                                            return v1;
                                        }
                                    } else {
                                        com.yunke.helper.ui.voice.record.VoiceRecordActivity.U(this.c, "文件上传失败，请重试");
                                        com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.c).setValue(com.yunke.helper.ui.voice.record.RecordState.c);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    return v1;
                                }
                            } else {
                            }
                        }
                    }
                    com.yunke.helper.ui.voice.record.VoiceRecordActivity.U(this.c, "说话时间过短");
                    com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.c).setValue(com.yunke.helper.ui.voice.record.RecordState.c);
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v1;
                }
            } else {
                if (v2_3 == 1) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if (v2_3 == 2) {
                        v2_2 = this.a;
                        kotlin.ResultKt.throwOnFailure(p13);
                    } else {
                        if (v2_3 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p13);
                        }
                    }
                }
            }
        } catch (Exception) {
            com.yunke.helper.ui.voice.record.VoiceRecordActivity.U(this.c, "当前网络异常");
            com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.c).setValue(com.yunke.helper.ui.voice.record.RecordState.c);
        }
        return kotlin.Unit.INSTANCE;
    }
}
