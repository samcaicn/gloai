package com.ss.avframework.a;

import android.media.MediaMuxer;
import android.os.Build;
import com.ss.avframework.utils.AVLog;
import java.io.IOException;

/* compiled from: SystemMediaRecorder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements a {
    private MediaMuxer a;
    private String b;
    private int c;

    public c(String str, int i) {
        this.b = str;
        this.c = i;
        try {
            if (Build.VERSION.SDK_INT >= 18) {
                this.a = new MediaMuxer(this.b, this.c);
            }
        } catch (IOException unused) {
            this.a = null;
        }
    }

    @Override // com.ss.avframework.a.a
    public void a() {
        MediaMuxer mediaMuxer = this.a;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.release();
            } catch (Exception e2) {
                AVLog.c("SystemMediaRecorder", e2.toString());
            }
            this.a = null;
        }
    }

    @Override // com.ss.avframework.a.a
    public int W_() {
        MediaMuxer mediaMuxer = this.a;
        if (mediaMuxer == null) {
            return 0;
        }
        try {
            mediaMuxer.stop();
            return 0;
        } catch (Exception e2) {
            AVLog.c("SystemMediaRecorder", e2.toString());
            return 0;
        }
    }
}
