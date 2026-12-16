package org.chromium.components.content_capture;

import WV.AbstractC1960u;
import WV.C1053fq;
import WV.InterfaceC0266Kg;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OnscreenContentProvider {
    public static Boolean d;
    public long a;
    public final ArrayList b = new ArrayList();
    public WeakReference c;

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a0, code lost:
    
        if (WV.C0109Ef.d.c("dump-captured-content-to-logcat-for-testing") == false) goto L39;
     */
    /* JADX WARN: Type inference failed for: r10v3, types: [WV.hI, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OnscreenContentProvider(WV.C1299je r7, android.view.View r8, android.view.ViewStructure r9, org.chromium.content_public.browser.WebContents r10) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.components.content_capture.OnscreenContentProvider.<init>(WV.je, android.view.View, android.view.ViewStructure, org.chromium.content_public.browser.WebContents):void");
    }

    public static String[] a(C1053fq c1053fq, ContentCaptureFrame contentCaptureFrame) {
        ArrayList arrayList = new ArrayList();
        if (c1053fq != null) {
            int size = c1053fq.size();
            int i = 0;
            while (i < size) {
                Object obj = c1053fq.get(i);
                i++;
                arrayList.add(((ContentCaptureFrame) obj).d);
            }
        }
        if (contentCaptureFrame != null) {
            arrayList.add(contentCaptureFrame.d);
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, WV.fq, java.util.ArrayList] */
    public static C1053fq b(Object[] objArr) {
        ?? arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add((ContentCaptureFrame) obj);
        }
        return arrayList;
    }

    public final void didCaptureContent(Object[] objArr, ContentCaptureFrame contentCaptureFrame) {
        C1053fq b = b(objArr);
        String[] a = a(b, contentCaptureFrame);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.f(b, contentCaptureFrame);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", "Captured Content: " + contentCaptureFrame);
        }
    }

    public final void didRemoveContent(Object[] objArr, long[] jArr) {
        C1053fq b = b(objArr);
        String[] a = a(b, null);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.d(b, jArr);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", "Removed Content: " + AbstractC1960u.b(String.valueOf(b.get(0)), " ", Arrays.toString(jArr)));
        }
    }

    public final void didRemoveSession(Object[] objArr) {
        C1053fq b = b(objArr);
        String[] a = a(b, null);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.g(b);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", String.format(Locale.US, "Removed Session: %s", b.get(0)));
        }
    }

    public final void didUpdateContent(Object[] objArr, ContentCaptureFrame contentCaptureFrame) {
        C1053fq b = b(objArr);
        String[] a = a(b, contentCaptureFrame);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.a(b, contentCaptureFrame);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", "Updated Content: " + contentCaptureFrame);
        }
    }

    public final void didUpdateFavicon(ContentCaptureFrame contentCaptureFrame) {
        String[] a = a(null, contentCaptureFrame);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.e(contentCaptureFrame);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", "Updated Favicon: " + contentCaptureFrame.f);
        }
    }

    public final void didUpdateTitle(ContentCaptureFrame contentCaptureFrame) {
        String[] a = a(null, contentCaptureFrame);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0266Kg interfaceC0266Kg = (InterfaceC0266Kg) obj;
            if (interfaceC0266Kg.c(a)) {
                interfaceC0266Kg.b(contentCaptureFrame);
            }
        }
        if (d.booleanValue()) {
            Log.i("cr_ContentCapture", "Updated Title: " + contentCaptureFrame.e);
        }
    }

    public final int getOffsetY(WebContents webContents) {
        return (int) Math.floor(((WebContentsImpl) webContents).h.k);
    }

    public final boolean shouldCapture(String str) {
        String[] strArr = {str};
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((InterfaceC0266Kg) obj).c(strArr)) {
                return true;
            }
        }
        return false;
    }
}
