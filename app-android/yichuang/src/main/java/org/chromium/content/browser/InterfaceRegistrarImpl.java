package org.chromium.content.browser;

import WV.AbstractC0122Es;
import WV.AbstractC1430lh;
import WV.C2084vw;
import WV.C2340zw;
import WV.H1;
import WV.InterfaceC2148ww;
import java.util.ArrayList;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InterfaceRegistrarImpl {
    public static boolean a;

    public static void a() {
        if (a) {
            return;
        }
        a = true;
        Object obj = new Object();
        if (C2084vw.b == null) {
            C2084vw.b = new C2084vw();
        }
        C2084vw.b.a.add(obj);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [WV.aD, WV.Es] */
    public static void createInterfaceRegistry(long j) {
        a();
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        C2340zw c = C2340zw.c(new AbstractC0122Es(new AbstractC0122Es(coreImpl, j)));
        C2084vw c2084vw = C2084vw.b;
        if (c2084vw != null) {
            ArrayList arrayList = c2084vw.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((InterfaceC2148ww) obj).a(c, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [WV.aD, WV.Es] */
    public static void createInterfaceRegistryForRenderFrameHost(long j, RenderFrameHost renderFrameHost) {
        a();
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        C2340zw c = C2340zw.c(new AbstractC0122Es(new AbstractC0122Es(coreImpl, j)));
        C2084vw c2084vw = C2084vw.c;
        if (c2084vw != null) {
            ArrayList arrayList = c2084vw.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((InterfaceC2148ww) obj).a(c, renderFrameHost);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.aD, WV.Es] */
    public static void createInterfaceRegistryForWebContents(long j, WebContents webContents) {
        a();
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        C2340zw.c(new AbstractC0122Es(new AbstractC0122Es(coreImpl, j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [WV.qw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [WV.aD, WV.Es] */
    public static void createInterfaceRegistryOnIOThread(long j) {
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        C2340zw.c(new AbstractC0122Es(new AbstractC0122Es(coreImpl, j))).b(H1.a, new Object());
    }
}
