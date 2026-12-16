package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Picture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.Layout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: TextLayoutWarmer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class u extends HandlerThread {
    private volatile Handler a;

    /* compiled from: TextLayoutWarmer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static u a = new u();
    }

    public static u a() {
        return a.a;
    }

    private u() {
        super("TextLayoutWarmer", 10);
        start();
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.a = new b(Looper.myLooper());
    }

    public void a(Layout layout) {
        if (this.a != null) {
            this.a.obtainMessage(0, new WeakReference(layout)).sendToTarget();
        }
    }

    /* compiled from: TextLayoutWarmer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class b extends Handler {
        private final Picture a;

        private b(Looper looper) {
            super(looper);
            Picture picture;
            try {
                picture = new Picture();
            } catch (RuntimeException unused) {
                picture = null;
            }
            this.a = picture;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Layout layout;
            if (this.a == null) {
                return;
            }
            try {
                if (message.what != 0 || (layout = (Layout) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(message.obj, WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), Layout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return;
                }
                layout.draw(this.a.beginRecording(layout.getWidth(), layout.getHeight()));
                this.a.endRecording();
            } catch (Exception unused) {
            }
        }
    }
}
