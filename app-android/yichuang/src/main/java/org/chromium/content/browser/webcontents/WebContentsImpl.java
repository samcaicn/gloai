package org.chromium.content.browser.webcontents;

import J.N;
import WV.C1403lG;
import WV.C1422lZ;
import WV.C1508mv;
import WV.C1550nZ;
import WV.C1867sX;
import WV.C2288z6;
import WV.DY;
import WV.EY;
import WV.FR;
import WV.H6;
import WV.InterfaceC1486mZ;
import WV.InterfaceC1614oZ;
import WV.InterfaceC1803rX;
import WV.P00;
import WV.Q00;
import WV.WK;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.chromium.android_webview.AwContents;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content.browser.RenderWidgetHostViewImpl;
import org.chromium.content.browser.framehost.RenderFrameHostDelegate;
import org.chromium.content.browser.framehost.RenderFrameHostImpl;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content_public.browser.ImageDownloadCallback;
import org.chromium.content_public.browser.JavaScriptCallback;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.content_public.browser.NavigationController;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.EventForwarder;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WebContentsImpl implements WebContents, InterfaceC1614oZ, RenderFrameHostDelegate, P00 {
    public final ArrayList a = new ArrayList();
    public long b;
    public NavigationController c;
    public WebContentsObserverProxy d;
    public SmartClipCallback e;
    public EventForwarder f;
    public Object g;
    public WK h;
    public H6 i;
    public String j;
    public boolean k;
    public RuntimeException l;
    public C1403lG m;
    public static final UUID n = UUID.randomUUID();
    public static final Parcelable.Creator CREATOR = new Object();

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class DanglingPointerException extends RuntimeException {
    }

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class SmartClipCallback {
        public final Handler a;

        public SmartClipCallback(Handler handler) {
            this.a = handler;
        }
    }

    public WebContentsImpl(long j, NavigationController navigationController) {
        this.b = j;
        this.c = navigationController;
    }

    public static void addRenderFrameHostToArray(RenderFrameHost[] renderFrameHostArr, int i, RenderFrameHost renderFrameHost) {
        renderFrameHostArr[i] = renderFrameHost;
    }

    public static void addToBitmapList(List list, Bitmap bitmap) {
        list.add(bitmap);
    }

    public static WebContentsImpl create(long j, NavigationController navigationController) {
        return new WebContentsImpl(j, navigationController);
    }

    public static List createBitmapList() {
        return new ArrayList();
    }

    public static RenderFrameHost[] createRenderFrameHostArray(int i) {
        return new RenderFrameHost[i];
    }

    public static Rect createSize(int i, int i2) {
        return new Rect(0, 0, i, i2);
    }

    public static void createSizeAndAddToList(List list, int i, int i2) {
        list.add(new Rect(0, 0, i, i2));
    }

    public static List createSizeList() {
        return new ArrayList();
    }

    private long getNativePointer() {
        return this.b;
    }

    public static void onEvaluateJavaScriptResult(String str, JavaScriptCallback javaScriptCallback) {
        javaScriptCallback.a(str);
    }

    public static void onSmartClipDataExtracted(String str, String str2, int i, int i2, int i3, int i4, SmartClipCallback smartClipCallback) {
        Rect rect = new Rect(i, i2, i3, i4);
        WebContentsImpl webContentsImpl = WebContentsImpl.this;
        rect.offset(0, (int) webContentsImpl.h.k);
        Bundle bundle = new Bundle();
        bundle.putString("url", webContentsImpl.s().b());
        bundle.putString("title", webContentsImpl.getTitle());
        bundle.putString("text", str);
        bundle.putString("html", str2);
        bundle.putParcelable("rect", rect);
        Message obtain = Message.obtain(smartClipCallback.a, 0);
        obtain.setData(bundle);
        obtain.sendToTarget();
    }

    public static void reportDanglingPtrToBrowserContext(Throwable th) {
        N.VOZ(2, new RuntimeException("Dangling pointer to BrowserContext in WebContents", th), false);
    }

    public final InterfaceC1803rX A(Class cls, InterfaceC1486mZ interfaceC1486mZ) {
        C1550nZ a;
        C1867sX c1867sX;
        if (this.k) {
            H6 h6 = this.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(cls);
                if (b == null && interfaceC1486mZ != null) {
                    InterfaceC1803rX interfaceC1803rX = (InterfaceC1803rX) interfaceC1486mZ.a(this);
                    c1867sX.a();
                    c1867sX.a.put(cls, interfaceC1803rX);
                    b = c1867sX.b(cls);
                }
                return (InterfaceC1803rX) cls.cast(b);
            }
        }
        return null;
    }

    public final RenderWidgetHostViewImpl B() {
        RenderWidgetHostViewImpl renderWidgetHostViewImpl;
        long j = this.b;
        if (j == 0 || (renderWidgetHostViewImpl = (RenderWidgetHostViewImpl) N.OJ(29, j)) == null || renderWidgetHostViewImpl.a == 0) {
            return null;
        }
        return renderWidgetHostViewImpl;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void C(Rect rect) {
        long j = this.b;
        if (j == 0) {
            return;
        }
        N.VIIIIJ(1, rect.top, rect.left, rect.bottom, rect.right, j);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final boolean F() {
        u();
        return N.ZJ(38, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final ViewAndroidDelegate H() {
        C1550nZ a;
        H6 h6 = this.i;
        if (h6 == null || (a = h6.a()) == null) {
            return null;
        }
        return a.b;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final EventForwarder I() {
        if (this.f == null) {
            u();
            EventForwarder eventForwarder = (EventForwarder) N.OJ(28, this.b);
            this.f = eventForwarder;
            eventForwarder.f = new C1422lZ(this);
        }
        return this.f;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void K(int i) {
        u();
        N.VIJ(27, i, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final WindowAndroid O() {
        u();
        return (WindowAndroid) N.OJ(31, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final boolean P() {
        u();
        return N.ZJ(30, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void Q(int i, int i2, int i3, int i4) {
        if (this.e == null) {
            return;
        }
        u();
        N.VIIIIJO(0, i, i2 - ((int) this.h.k), i3, i4, this.b, this.e);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void a() {
        u();
        N.VJ(77, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final RenderFrameHost b() {
        u();
        return (RenderFrameHost) N.OJ(27, this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [WV.EY] */
    /* JADX WARN: Type inference failed for: r3v15, types: [WV.WK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [WV.DY] */
    /* JADX WARN: Type inference failed for: r5v1, types: [WV.DY] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    @Override // org.chromium.content_public.browser.WebContents
    public final void c(String str, ViewAndroidDelegate viewAndroidDelegate, DY dy, WindowAndroid windowAndroid, H6 h6) {
        C1550nZ c1550nZ;
        this.j = str;
        H6 h62 = this.i;
        if (h62 != null) {
            c1550nZ = h62.a();
        } else {
            c1550nZ = new C1550nZ();
        }
        this.i = h6;
        AwContents awContents = (AwContents) ((WeakReference) h6.a).get();
        if (awContents != null) {
            awContents.n0 = c1550nZ;
            if (this.h == null) {
                ?? obj = new Object();
                obj.g = 1.0f;
                obj.h = 1.0f;
                obj.i = 1.0f;
                obj.j = 1.0f;
                this.h = obj;
            }
            this.k = true;
            u();
            this.i.a().b = viewAndroidDelegate;
            N.VJO(112, this.b, viewAndroidDelegate);
            u();
            N.VJO(111, this.b, windowAndroid);
            Q00.c(this).l(windowAndroid);
            WebContentsObserverProxy webContentsObserverProxy = this.d;
            if (webContentsObserverProxy != null) {
                webContentsObserverProxy.d(windowAndroid);
            }
            if (dy == 0) {
                dy = new Object();
            }
            EY.a(this).b(dy);
            if (windowAndroid != null) {
                this.h.j = windowAndroid.c.f;
            }
            GestureListenerManagerImpl.c(this);
            return;
        }
        throw new IllegalStateException("AwContents should be available at this time");
    }

    public final void clearNativePtr() {
        this.l = new RuntimeException("clearNativePtr");
        this.b = 0L;
        this.c = null;
        WebContentsObserverProxy webContentsObserverProxy = this.d;
        if (webContentsObserverProxy != null) {
            webContentsObserverProxy.webContentsDestroyed();
            this.d = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final boolean e() {
        u();
        return N.ZJ(39, this.b);
    }

    @Override // WV.InterfaceC0982ek
    public final void f(float f) {
        long j = this.b;
        if (j == 0) {
            return;
        }
        this.h.j = f;
        N.VJ(71, j);
    }

    @Override // org.chromium.content.browser.framehost.RenderFrameHostDelegate
    public final void g(RenderFrameHostImpl renderFrameHostImpl) {
        this.a.add(renderFrameHostImpl);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final String getTitle() {
        u();
        return (String) N.OJ(30, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final GURL h() {
        u();
        return (GURL) N.OJ(26, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void i(String str, C2288z6 c2288z6) {
        if (!z() && str != null) {
            N.VJOO(23, this.b, str, c2288z6);
        }
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final boolean isAudioMuted() {
        u();
        return N.ZJ(34, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final NavigationController k() {
        return this.c;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void m(MessagePayload messagePayload, String str, MessagePort[] messagePortArr) {
        if (messagePortArr != null) {
            for (MessagePort messagePort : messagePortArr) {
                if (!messagePort.c() && !messagePort.b()) {
                    if (messagePort.d()) {
                        throw new IllegalStateException("Port is already started");
                    }
                } else {
                    throw new IllegalStateException("Port is already closed or transferred");
                }
            }
        }
        if (str.equals("*")) {
            str = "";
        }
        N.VJOOOO(5, this.b, messagePayload, null, str, messagePortArr);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void n(FR fr) {
        boolean z;
        this.g = fr;
        long j = this.b;
        if (j == 0) {
            return;
        }
        if (fr != null) {
            z = true;
        } else {
            z = false;
        }
        N.VJZ(19, j, z);
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
        int i2;
        long j = this.b;
        if (j == 0) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        i2 = -90;
                    } else {
                        throw new IllegalStateException("Display.getRotation() shouldn't return that value");
                    }
                } else {
                    i2 = 180;
                }
            } else {
                i2 = 90;
            }
        } else {
            i2 = 0;
        }
        N.VIJ(26, i2, j);
    }

    public final void onDownloadImageFinished(ImageDownloadCallback imageDownloadCallback, int i, int i2, GURL gurl, List list, List list2) {
        imageDownloadCallback.a();
    }

    @Override // org.chromium.content.browser.framehost.RenderFrameHostDelegate
    public final void p(RenderFrameHostImpl renderFrameHostImpl) {
        this.a.remove(renderFrameHostImpl);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final GURL s() {
        u();
        return (GURL) N.OJ(32, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void setAudioMuted(boolean z) {
        u();
        N.VJZ(14, this.b, z);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void setSmartClipResultHandler(Handler handler) {
        if (handler == null) {
            this.e = null;
        } else {
            this.e = new SmartClipCallback(handler);
        }
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final float t() {
        u();
        return N.FJ(1, this.b);
    }

    public final void u() {
        if (this.b != 0) {
        } else {
            throw new IllegalStateException("Native WebContents already destroyed", this.l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Context v() {
        WindowAndroid O = O();
        if (O != null) {
            return (Context) O.d.get();
        }
        return null;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void w(int i) {
        SelectionPopupControllerImpl k;
        SelectionPopupControllerImpl k2;
        u();
        if (i == 2 && (k2 = SelectionPopupControllerImpl.k(this)) != null) {
            k2.restoreSelectionPopupsIfNecessary();
        }
        if (i == 0 && (k = SelectionPopupControllerImpl.k(this)) != null) {
            k.hidePopupsAndPreserveSelection();
        }
        N.VIJ(28, i, this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putLong("version", 0L);
        bundle.putParcelable("processguard", new ParcelUuid(n));
        bundle.putLong("webcontents", this.b);
        parcel.writeBundle(bundle);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final C1508mv x() {
        ImeAdapterImpl a = ImeAdapterImpl.a(this);
        if (a == null) {
            return null;
        }
        if (a.x == null) {
            a.x = new C1508mv(a);
        }
        return a.x;
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final void y() {
        u();
        N.VJ(67, this.b);
    }

    @Override // org.chromium.content_public.browser.WebContents
    public final boolean z() {
        long j = this.b;
        if (j != 0 && !N.ZJ(35, j)) {
            return false;
        }
        return true;
    }
}
