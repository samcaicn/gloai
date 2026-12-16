package org.chromium.content_public.browser;

import WV.InterfaceC0756bD;
import android.os.Handler;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface MessagePort {
    void a(InterfaceC0756bD interfaceC0756bD, Handler handler);

    boolean b();

    boolean c();

    void close();

    boolean d();

    void e(MessagePayload messagePayload, MessagePort[] messagePortArr);
}
