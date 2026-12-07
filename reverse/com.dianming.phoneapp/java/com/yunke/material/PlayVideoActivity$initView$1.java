package com.yunke.material;
public final class PlayVideoActivity$initView$1 implements com.google.android.exoplayer2.o3$g {
    final synthetic com.yunke.material.PlayVideoActivity a;

    PlayVideoActivity$initView$1(com.yunke.material.PlayVideoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void d0(com.google.android.exoplayer2.k3 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "error");
        p4.f();
        if ((com.yunke.material.PlayVideoActivity.L(this.a)) || (!kotlin.text.StringsKt.endsWith(com.yunke.material.PlayVideoActivity.N(this.a), ".mp4", 1))) {
            com.google.android.exoplayer2.SimpleExoPlayer v4_1 = p4.f();
            com.google.android.exoplayer2.SimpleExoPlayer v0_4 = new StringBuilder();
            v0_4.append("播放失败: ");
            v0_4.append(v4_1);
            com.google.android.exoplayer2.SimpleExoPlayer v0_6 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.W(v0_4.toString(), v0_6);
            if (!com.yunke.material.PlayVideoActivity.O(this.a)) {
                com.yunke.material.PlayVideoActivity.Q(this.a, 1);
                com.google.android.exoplayer2.SimpleExoPlayer v4_6 = this.a;
                com.yunke.material.PlayVideoActivity.R(v4_6, com.yunke.material.PlayVideoActivity.N(v4_6));
            }
        } else {
            com.yunke.material.PlayVideoActivity.P(this.a, 1);
            com.google.android.exoplayer2.SimpleExoPlayer v4_8 = this.a;
            com.google.android.exoplayer2.SimpleExoPlayer v4_9 = com.yunke.material.PlayVideoActivity.K(v4_8, com.yunke.material.PlayVideoActivity.N(v4_8), 1);
            com.google.android.exoplayer2.SimpleExoPlayer v0_11 = com.yunke.material.PlayVideoActivity.M(this.a);
            if (v0_11 != null) {
                v0_11.stop();
            }
            com.google.android.exoplayer2.SimpleExoPlayer v0_14 = com.yunke.material.PlayVideoActivity.M(this.a);
            if (v0_14 != null) {
                v0_14.Z(v4_9);
            }
            com.google.android.exoplayer2.SimpleExoPlayer v4_11 = com.yunke.material.PlayVideoActivity.M(this.a);
            if (v4_11 != null) {
                v4_11.prepare();
                return;
            }
        }
        return;
    }
}
