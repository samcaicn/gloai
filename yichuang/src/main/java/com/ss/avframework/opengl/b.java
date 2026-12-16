package com.ss.avframework.opengl;

import android.util.AndroidRuntimeException;
import com.ss.avframework.utils.AVLog;

/* compiled from: GLThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends com.ss.avframework.utils.f {
    public b(String str) {
        super(str);
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        GLThreadManager i = GLThreadManager.i();
        if (i != null) {
            i.g();
        }
        if (!GlUtil.b()) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            throw new AndroidRuntimeException("OpenGl thread created failed.");
        }
        AVLog.e("GLThread", "gl thread(" + getName() + ") is attached to opengl ...");
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        c.a();
        AVLog.e("GLThread", "gl thread(" + getName() + ") is runing ...");
        super.run();
        AVLog.e("GLThread", "gl thread(" + getName() + ") is exit ...");
        GlUtil.nativeDetachThreadToOpenGl();
        AVLog.e("GLThread", "gl thread(" + getName() + ") is exit done");
        GLThreadManager i = GLThreadManager.i();
        if (i != null) {
            i.h();
        }
        c.b();
    }
}
