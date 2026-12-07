package com.yunke.home.ui.timbre;
final class RecordSoundActivity$observeSubmitState$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.RecordSoundActivity this$0;

    public RecordSoundActivity$observeSubmitState$1(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.timbre.RecordSoundViewModel$a) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.timbre.RecordSoundViewModel$a p6)
    {
        if (!(p6 instanceof com.yunke.home.ui.timbre.RecordSoundViewModel$a$b)) {
            if (!(p6 instanceof com.yunke.home.ui.timbre.RecordSoundViewModel$a$c)) {
                int v2_0 = 0;
                if (!(p6 instanceof com.yunke.home.ui.timbre.RecordSoundViewModel$a$d)) {
                    if ((p6 instanceof com.yunke.home.ui.timbre.RecordSoundViewModel$a$a)) {
                        com.android.lib.base.utils.l v0_2 = com.yunke.home.ui.timbre.RecordSoundActivity.z(this.this$0);
                        if (v0_2 != null) {
                            v0_2.dismiss();
                        }
                        com.yunke.home.ui.timbre.RecordSoundActivity.E(this.this$0, 0);
                        com.yunke.home.ui.timbre.RecordSoundActivity v3_0 = this.this$0;
                        int v6_2 = ((com.yunke.home.ui.timbre.RecordSoundViewModel$a$a) p6).a();
                        if (v6_2 == 0) {
                            v2_0 = this.this$0.getString(com.yunke.home.R$string.upload_audio_fail);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getString(...)");
                        } else {
                            if (v6_2.length() != 0) {
                                v2_0 = v6_2;
                            }
                            if (v2_0 == 0) {
                            }
                        }
                        com.android.lib.base.utils.l.a.d(v3_0, v2_0);
                    }
                } else {
                    int v6_5 = com.yunke.home.ui.timbre.RecordSoundActivity.z(this.this$0);
                    if (v6_5 != 0) {
                        v6_5.dismiss();
                    }
                    com.yunke.home.ui.timbre.RecordSoundActivity.E(this.this$0, 0);
                    int v6_8 = com.yunke.home.ui.timbre.RecordSoundActivity.y(this.this$0);
                    com.android.lib.base.utils.l v0_8 = com.yunke.home.ui.timbre.RecordSoundActivity.x(this.this$0);
                    com.yunke.home.ui.timbre.RecordSoundActivity.D(this.this$0, 0);
                    com.yunke.home.ui.timbre.RecordSoundActivity.C(this.this$0, 0);
                    com.yunke.home.ui.timbre.RecordSoundActivity.w(this.this$0, v6_8, v0_8);
                    com.android.lib.base.utils.l v0_9 = this.this$0;
                    int v2_3 = v0_9.getString(com.yunke.home.R$string.upload_audio_success);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getString(...)");
                    com.android.lib.base.utils.l.a.d(v0_9, v2_3);
                    this.this$0.finish();
                    return;
                }
            } else {
                int v6_11 = com.yunke.home.ui.timbre.RecordSoundActivity.z(this.this$0);
                if (v6_11 != 0) {
                    v6_11.dismiss();
                }
                int v6_12 = this.this$0;
                com.android.lib.base.utils.l v0_11 = new android.app.ProgressDialog(this.this$0);
                v0_11.setMessage(this.this$0.getString(com.yunke.home.R$string.upload_audio_uploading));
                v0_11.setCancelable(0);
                v0_11.show();
                com.yunke.home.ui.timbre.RecordSoundActivity.E(v6_12, v0_11);
                return;
            }
        }
        return;
    }
}
