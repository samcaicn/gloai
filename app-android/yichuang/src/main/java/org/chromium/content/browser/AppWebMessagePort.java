package org.chromium.content.browser;

import WV.F3;
import WV.G3;
import WV.H3;
import WV.InterfaceC0756bD;
import android.os.Handler;
import android.util.Pair;
import org.chromium.base.task.PostTask;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AppWebMessagePort implements MessagePort {
    public long a;
    public H3 b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;

    public AppWebMessagePort(long j) {
        this.a = j;
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final void a(InterfaceC0756bD interfaceC0756bD, Handler handler) {
        if (!this.c && !this.d) {
            this.e = true;
            PostTask.d(7, new F3(this, interfaceC0756bD, handler, 1));
            return;
        }
        throw new IllegalStateException("Port is already closed or transferred");
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final boolean b() {
        return this.d;
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final boolean c() {
        return this.c;
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final void close() {
        if (!this.d) {
            if (this.c) {
                return;
            }
            this.c = true;
            PostTask.d(7, new G3(this, 1));
            return;
        }
        throw new IllegalStateException("Port is already transferred");
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final boolean d() {
        return this.e;
    }

    @Override // org.chromium.content_public.browser.MessagePort
    public final void e(MessagePayload messagePayload, MessagePort[] messagePortArr) {
        if (!this.c && !this.d) {
            if (messagePortArr != null) {
                for (MessagePort messagePort : messagePortArr) {
                    if (!messagePort.equals(this)) {
                        if (!messagePort.c() && !messagePort.b()) {
                            if (!messagePort.d()) {
                                ((AppWebMessagePort) messagePort).d = true;
                            } else {
                                throw new IllegalStateException("Port is already started");
                            }
                        } else {
                            throw new IllegalStateException("Port is already closed or transferred");
                        }
                    } else {
                        throw new IllegalStateException("Source port cannot be transferred");
                    }
                }
            }
            this.e = true;
            PostTask.d(7, new F3(this, messagePayload, messagePortArr, 0));
            return;
        }
        throw new IllegalStateException("Port is already closed or transferred");
    }

    public final void finalize() {
        try {
            if (this.a == 0) {
                return;
            }
            PostTask.c(7, new G3(this, 0));
        } finally {
            super.finalize();
        }
    }

    public final long getNativeObj() {
        return this.a;
    }

    public final void nativeDestroyed() {
        this.a = 0L;
    }

    public final void onMessage(MessagePayload messagePayload, MessagePort[] messagePortArr) {
        H3 h3 = this.b;
        if (h3 != null) {
            h3.getClass();
            h3.sendMessage(h3.obtainMessage(1, Pair.create(messagePayload, messagePortArr)));
        } else if (messagePortArr != null) {
            for (MessagePort messagePort : messagePortArr) {
                messagePort.close();
            }
        }
    }

    public final void setTransferred() {
        this.d = true;
    }
}
