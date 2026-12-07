package com.yunke.helper.utils;
public final class AudioRecorderHelper {
    public static final int h = 8;
    private final java.io.File a;
    private final int b;
    private android.media.MediaRecorder c;
    private boolean d;
    private com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener e;
    private final android.os.Handler f;
    private Runnable g;

    static AudioRecorderHelper()
    {
        return;
    }

    public AudioRecorderHelper(java.io.File p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "outputFile");
        this.a = p2;
        this.b = p3;
        this.f = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public synthetic AudioRecorderHelper(java.io.File p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 55;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.helper.utils.AudioRecorderHelper p0)
    {
        com.yunke.helper.utils.AudioRecorderHelper.g(p0);
        return;
    }

    private static final void g(com.yunke.helper.utils.AudioRecorderHelper p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.d) {
            p1.h(1);
        }
        return;
    }

    public static synthetic void i(com.yunke.helper.utils.AudioRecorderHelper p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.h(p1);
        return;
    }

    public final int b()
    {
        return this.b;
    }

    public final java.io.File c()
    {
        return this.a;
    }

    public final float d()
    {
        float v1_0 = 0;
        try {
            if (this.d) {
                float v0_1 = this.c;
                if (v0_1 != 0) {
                    v1_0 = (((float) v0_1.getMaxAmplitude()) / 1191181824);
                }
            }
        } catch (Exception) {
        }
        return v1_0;
    }

    public final boolean e()
    {
        return this.d;
    }

    public final void f()
    {
        if (!this.d) {
            com.yunke.helper.utils.f v0_4 = new android.media.MediaRecorder();
            v0_4.setAudioSource(1);
            v0_4.setOutputFormat(1);
            v0_4.setAudioEncoder(1);
            v0_4.setOutputFile(this.a.getAbsolutePath());
            v0_4.prepare();
            v0_4.start();
            this.c = v0_4;
            this.d = 1;
            com.yunke.helper.utils.f v0_2 = new com.yunke.helper.utils.f(this);
            this.g = v0_2;
            android.os.Handler v1_0 = this.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            v1_0.postDelayed(v0_2, ((long) (this.b * 1000)));
            return;
        } else {
            return;
        }
    }

    public final void h(boolean p7)
    {
        if (this.d) {
            com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener v0_1 = this.g;
            if (v0_1 != null) {
                this.f.removeCallbacks(v0_1);
                this.g = 0;
            }
            com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener v0_2 = 0;
            try {
                String v2_5 = this.c;
            } catch (String v2_0) {
                String v2_1 = v2_0.getMessage();
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("stopRecording: ");
                v4_1.append(v2_1);
                k3.c.e("AudioRecorderHelper", v4_1.toString());
                this.c = 0;
                this.d = 0;
                v0_2 = this.e;
                if (v0_2 != null) {
                    v0_2.a(p7);
                }
            } catch (String v2_3) {
                this.c = 0;
                this.d = v0_2;
                com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener v0_3 = this.e;
                if (v0_3 != null) {
                    v0_3.a(p7);
                }
                throw v2_3;
            }
            if (v2_5 != null) {
                v2_5.stop();
                v2_5.release();
            }
            this.c = 0;
            this.d = 0;
            com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener v0_4 = this.e;
            if (v0_4 != null) {
                v0_4.a(p7);
                return;
            }
        }
        return;
    }

    public final void setOnRecordingListener(com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener p1)
    {
        this.e = p1;
        return;
    }
}
