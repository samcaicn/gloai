package WV;

import android.content.LocusId;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureContext;
import android.view.contentcapture.ContentCaptureSession;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0694aG extends AbstractC1455m4 {
    public static Boolean i;
    public final C1053fq g;
    public final C1597oI h;

    public AbstractC0694aG(C1053fq c1053fq, C1597oI c1597oI) {
        this.g = c1053fq;
        this.h = c1597oI;
        if (i == null) {
            i = Boolean.valueOf(C0109Ef.d.c("dump-captured-content-to-logcat-for-testing"));
        }
    }

    public static void k(String str) {
        if (i.booleanValue()) {
            Log.i("cr_ContentCapture", str);
        }
    }

    public static AutofillId l(C1533nI c1533nI, AbstractC0292Lg abstractC0292Lg) {
        C1019fI a = C1019fI.a();
        ContentCaptureSession contentCaptureSession = c1533nI.a;
        long j = abstractC0292Lg.a;
        a.getClass();
        ViewStructure newVirtualViewStructure = contentCaptureSession.newVirtualViewStructure(c1533nI.b, j);
        newVirtualViewStructure.setText(abstractC0292Lg.a());
        Rect rect = abstractC0292Lg.b;
        newVirtualViewStructure.setDimens(rect.left, rect.top, 0, 0, rect.width(), rect.height());
        C1019fI.a().getClass();
        c1533nI.a.notifyViewAppeared(newVirtualViewStructure);
        return newVirtualViewStructure.getAutofillId();
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        try {
            m();
        } catch (NullPointerException e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().startsWith("android.view.contentcapture.MainContentCaptureSession") && stackTraceElement.getMethodName().startsWith("sendEvent")) {
                    Log.e("cr_ContentCapture", "PlatformException", e);
                }
            }
            throw e;
        }
        return Boolean.TRUE;
    }

    @Override // WV.AbstractC1455m4
    public final /* bridge */ /* synthetic */ void g(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1533nI i() {
        C1597oI c1597oI = this.h;
        C1053fq c1053fq = this.g;
        if (c1053fq != null && !c1053fq.isEmpty()) {
            C1533nI c1533nI = c1597oI.a;
            for (int size = c1053fq.size() - 1; size >= 0; size--) {
                c1533nI = j(c1533nI, (ContentCaptureFrame) c1053fq.get(size));
                if (c1533nI == null) {
                    return c1533nI;
                }
            }
            return c1533nI;
        }
        return c1597oI.a;
    }

    public final C1533nI j(C1533nI c1533nI, ContentCaptureFrame contentCaptureFrame) {
        C1597oI c1597oI = this.h;
        C1533nI c1533nI2 = (C1533nI) c1597oI.a().get(Long.valueOf(contentCaptureFrame.a));
        if (c1533nI2 == null) {
            String str = contentCaptureFrame.d;
            if (!TextUtils.isEmpty(str)) {
                C1019fI a = C1019fI.a();
                ContentCaptureSession contentCaptureSession = c1533nI.a;
                a.getClass();
                Bundle bundle = new Bundle();
                String str2 = contentCaptureFrame.f;
                if (str2 != null) {
                    bundle.putCharSequence("favicon", str2);
                }
                C1533nI c1533nI3 = new C1533nI(contentCaptureSession.createContentCaptureSession(new ContentCaptureContext.Builder(new LocusId(str)).setExtras(bundle).build()), l(c1533nI, contentCaptureFrame));
                c1597oI.a().put(Long.valueOf(contentCaptureFrame.a), c1533nI3);
                return c1533nI3;
            }
        }
        return c1533nI2;
    }

    public abstract void m();
}
