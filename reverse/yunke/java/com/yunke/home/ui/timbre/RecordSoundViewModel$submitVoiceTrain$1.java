package com.yunke.home.ui.timbre;
final class RecordSoundViewModel$submitVoiceTrain$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $localFilePath;
    final synthetic String $speakId;
    int label;
    final synthetic com.yunke.home.ui.timbre.RecordSoundViewModel this$0;

    public RecordSoundViewModel$submitVoiceTrain$1(com.yunke.home.ui.timbre.RecordSoundViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$speakId = p2;
        this.$localFilePath = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.timbre.RecordSoundViewModel$submitVoiceTrain$1(this.this$0, this.$speakId, this.$localFilePath, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.RecordSoundViewModel$submitVoiceTrain$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.l v9_0;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_3 = this.label;
        String v4 = 0;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p13);
                com.yunke.home.ui.timbre.RecordSoundViewModel.b(this.this$0).setValue(com.yunke.home.ui.timbre.RecordSoundViewModel$a$c.a);
                String v13_2 = kotlinx.coroutines.x0.b();
                StringBuilder v1_2 = new com.yunke.home.ui.timbre.RecordSoundViewModel$submitVoiceTrain$1$1(this.$localFilePath, 0);
                this.label = 1;
                p13 = kotlinx.coroutines.g.e(v13_2, v1_2, this);
                if (p13 != v0_0) {
                    String v13_3 = ((String) p13);
                    if ((v13_3 != null) && (!kotlin.text.StringsKt__StringsKt.W(v13_3))) {
                        StringBuilder v1_6 = new StringBuilder();
                        v1_6.append("https://yk-livem-cdn.yunkecn.com/");
                        v1_6.append(v13_3);
                        String v7 = v1_6.toString();
                        try {
                            com.yunke.home.data.HomeRepository v5_1 = com.yunke.home.ui.timbre.RecordSoundViewModel.a(this.this$0);
                            String v13_5 = this.$speakId;
                        } catch (Exception v0_1) {
                            v9_0 = this;
                            String v13_6 = v0_1;
                            Object v12_8 = com.android.sdk.net.NetContext.Companion.get().createMessage(v13_6);
                            String v13_12 = com.yunke.home.ui.timbre.RecordSoundViewModel.b(v9_0.this$0);
                            if (v12_8 != null) {
                                if (v12_8.length() != 0) {
                                    v4 = v12_8.toString();
                                }
                            }
                            v13_12.setValue(new com.yunke.home.ui.timbre.RecordSoundViewModel$a$a(v4));
                        }
                        if (v13_5 == null) {
                            v13_5 = "";
                        }
                        String v6 = v13_5;
                        this.label = 2;
                        v9_0 = this;
                        if (com.yunke.home.data.HomeRepository.y0(v5_1, v6, v7, 0, this, 4, 0) != v0_0) {
                            com.yunke.home.ui.timbre.RecordSoundViewModel.b(v9_0.this$0).setValue(com.yunke.home.ui.timbre.RecordSoundViewModel$a$d.a);
                        } else {
                            return v0_0;
                        }
                    } else {
                        com.yunke.home.ui.timbre.RecordSoundViewModel.b(this.this$0).setValue(new com.yunke.home.ui.timbre.RecordSoundViewModel$a$a(0));
                        return kotlin.l.a;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_3 == 1) {
                    kotlin.e.b(p13);
                } else {
                    if (v1_3 != 2) {
                        Object v12_5 = new IllegalStateException;
                        v12_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v12_5;
                    } else {
                        kotlin.e.b(p13);
                        v9_0 = this;
                    }
                }
            }
        } catch (Exception) {
            v13_3 = 0;
        } catch (Exception v0_2) {
            v13_6 = v0_2;
            v9_0 = this;
        } catch (Exception v0_1) {
        }
        return kotlin.l.a;
    }
}
