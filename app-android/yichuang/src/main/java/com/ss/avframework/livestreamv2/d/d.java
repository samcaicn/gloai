package com.ss.avframework.livestreamv2.d;

import android.content.Context;
import android.os.Handler;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IAudioFilterManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class d extends com.ss.avframework.livestreamv2.audioeffect.b {
    boolean a;

    public boolean c() {
        return true;
    }

    public void d() {
    }

    public void e() {
    }

    public com.ss.avframework.effect.a f() {
        return null;
    }

    public static d a(Context context, Handler handler, AudioDeviceModule audioDeviceModule, i iVar, e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (audioDeviceModule != null) {
            return new g(audioDeviceModule, handler, iVar, eVar2);
        }
        return new d() { // from class: com.ss.avframework.livestreamv2.d.d.1
        };
    }

    public boolean b() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
