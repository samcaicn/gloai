package WV;

import android.net.Uri;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.widget.Checkable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.chromium.components.content_capture.ContentCaptureFrame;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1084gI implements InterfaceC0266Kg {
    public C1597oI a;
    public final WeakReference b;

    public C1084gI(View view, ViewStructure viewStructure) {
        this.b = new WeakReference(view);
        if (viewStructure != null) {
            this.a = new C1597oI(view.getContentCaptureSession(), viewStructure.getAutofillId());
        }
    }

    @Override // WV.InterfaceC0266Kg
    public final void a(C1053fq c1053fq, ContentCaptureFrame contentCaptureFrame) {
        if (this.a == null) {
            return;
        }
        new QI(c1053fq, contentCaptureFrame, this.a).c(AbstractC1455m4.f);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.aG, WV.pV, WV.m4] */
    @Override // WV.InterfaceC0266Kg
    public final void b(ContentCaptureFrame contentCaptureFrame) {
        if (this.a == null) {
            return;
        }
        ?? abstractC0694aG = new AbstractC0694aG(null, this.a);
        abstractC0694aG.j = contentCaptureFrame;
        abstractC0694aG.c(AbstractC1455m4.f);
    }

    @Override // WV.InterfaceC0266Kg
    public final boolean c(String[] strArr) {
        C1034fX c1034fX = C1149hI.d.b;
        if (c1034fX != null) {
            HashSet hashSet = c1034fX.a;
            ArrayList arrayList = c1034fX.b;
            if (arrayList != null || hashSet != null) {
                for (String str : strArr) {
                    String host = Uri.parse(str).getHost();
                    if (host != null) {
                        if (hashSet == null || !hashSet.contains(host)) {
                            if (arrayList != null) {
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (((Pattern) obj).matcher(host).find()) {
                                        return true;
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // WV.InterfaceC0266Kg
    public final void d(C1053fq c1053fq, long[] jArr) {
        if (!c1053fq.isEmpty() && this.a != null) {
            new C0421Qg(c1053fq, jArr, this.a).c(AbstractC1455m4.f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, WV.fq, java.util.ArrayList] */
    @Override // WV.InterfaceC0266Kg
    public final void e(ContentCaptureFrame contentCaptureFrame) {
        if (this.a == null) {
            return;
        }
        ?? arrayList = new ArrayList(1);
        arrayList.add(contentCaptureFrame);
        new AbstractC0694aG(arrayList, this.a).c(AbstractC1455m4.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.InterfaceC0266Kg
    public final void f(C1053fq c1053fq, ContentCaptureFrame contentCaptureFrame) {
        ViewStructure newViewStructure;
        AutofillId autofillId;
        if (this.a == null) {
            View view = (View) this.b.get();
            if (view != 0) {
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                C1597oI c1597oI = null;
                if (contentCaptureSession != null && (autofillId = (newViewStructure = contentCaptureSession.newViewStructure(view)).getAutofillId()) != null) {
                    newViewStructure.setDimens(view.getLeft(), view.getTop(), 0, 0, view.getRight() - view.getLeft(), view.getBottom() - view.getTop());
                    newViewStructure.setVisibility(view.getVisibility());
                    newViewStructure.setEnabled(view.isEnabled());
                    newViewStructure.setClickable(view.isClickable());
                    newViewStructure.setFocusable(view.isFocusable());
                    newViewStructure.setFocused(view.isFocused());
                    newViewStructure.setAccessibilityFocused(view.isAccessibilityFocused());
                    newViewStructure.setSelected(view.isSelected());
                    newViewStructure.setActivated(view.isActivated());
                    newViewStructure.setLongClickable(view.isLongClickable());
                    if (view instanceof Checkable) {
                        newViewStructure.setCheckable(true);
                        if (((Checkable) view).isChecked()) {
                            newViewStructure.setChecked(true);
                        }
                    }
                    if (view.isOpaque()) {
                        newViewStructure.setOpaque(true);
                    }
                    if (view.isContextClickable()) {
                        newViewStructure.setContextClickable(true);
                    }
                    CharSequence accessibilityClassName = view.getAccessibilityClassName();
                    if (accessibilityClassName != null) {
                        newViewStructure.setClassName(accessibilityClassName.toString());
                    }
                    newViewStructure.setContentDescription(view.getContentDescription());
                    c1597oI = new C1597oI(contentCaptureSession, autofillId);
                }
                this.a = c1597oI;
                if (c1597oI == null) {
                    return;
                }
            } else {
                return;
            }
        }
        new QI(c1053fq, contentCaptureFrame, this.a).c(AbstractC1455m4.f);
    }

    @Override // WV.InterfaceC0266Kg
    public final void g(C1053fq c1053fq) {
        if (!c1053fq.isEmpty() && this.a != null) {
            new AbstractC0694aG(c1053fq, this.a).c(AbstractC1455m4.f);
        }
    }
}
