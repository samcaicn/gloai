package com.ss.avframework.livestreamv2.audioeffect;

import android.os.Handler;
import android.util.Log;
import com.ss.avframework.effect.NativeAudioCatcher;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: AudioCatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static a a;
    private final Handler b;
    private final HashMap<Integer, NativeAudioCatcher> c;

    public static void a(Handler handler) {
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.audioeffect.-$$Lambda$a$sm_73z0w2nctKCO3k_Y5xYa4Xg4
            @Override // java.lang.Runnable
            public final void run() {
                a.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b() {
        a aVar = a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (Thread.currentThread() != this.b.getLooper().getThread()) {
            this.b.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.audioeffect.-$$Lambda$a$hQsvLFiE7zQu8zxIkWKzFfNX9Ws
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.a();
                }
            });
            return;
        }
        Log.d("AudioCatcher", "stopped");
        Iterator<NativeAudioCatcher> it = this.c.values().iterator();
        while (it.hasNext()) {
            NativeAudioCatcher nativeAudioCatcher = (NativeAudioCatcher) ZeusTransformUtils.preCheckCast(it.next(), NativeAudioCatcher.class, "com.byted.broadcast.lite");
            if (nativeAudioCatcher.b() != 3) {
                nativeAudioCatcher.a();
            }
        }
        a = null;
        AVLog.e("AudioCatcher", "stop done.");
    }
}
