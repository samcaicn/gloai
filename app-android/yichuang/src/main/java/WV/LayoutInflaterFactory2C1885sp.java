package WV;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LayoutInflaterFactory2C1885sp implements LayoutInflater.Factory2 {
    public final C0301Lp a;

    public LayoutInflaterFactory2C1885sp(C0301Lp c0301Lp) {
        this.a = c0301Lp;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        C0482Sp f;
        boolean equals = C1694pp.class.getName().equals(str);
        C0301Lp c0301Lp = this.a;
        if (equals) {
            return new C1694pp(context, attributeSet, c0301Lp);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0892dK.D);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = AbstractComponentCallbacksC1117gp.class.isAssignableFrom(C0067Cp.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC1117gp A = resourceId != -1 ? c0301Lp.A(resourceId) : null;
                    if (A == null && string != null) {
                        C0508Tp c0508Tp = c0301Lp.c;
                        ArrayList arrayList = c0508Tp.a;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = (AbstractComponentCallbacksC1117gp) arrayList.get(size);
                                if (abstractComponentCallbacksC1117gp != null && string.equals(abstractComponentCallbacksC1117gp.z)) {
                                    A = abstractComponentCallbacksC1117gp;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = c0508Tp.b.values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        A = null;
                                        break;
                                    }
                                    C0482Sp c0482Sp = (C0482Sp) it.next();
                                    if (c0482Sp != null) {
                                        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
                                        if (string.equals(abstractComponentCallbacksC1117gp2.z)) {
                                            A = abstractComponentCallbacksC1117gp2;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (A == null && id != -1) {
                        A = c0301Lp.A(id);
                    }
                    if (A == null) {
                        C0067Cp E = c0301Lp.E();
                        context.getClassLoader();
                        A = E.a(attributeValue);
                        A.n = true;
                        A.x = resourceId != 0 ? resourceId : id;
                        A.y = id;
                        A.z = string;
                        A.o = true;
                        A.t = c0301Lp;
                        C1374kp c1374kp = c0301Lp.w;
                        A.u = c1374kp;
                        MainActivity mainActivity = c1374kp.b;
                        A.F = true;
                        if ((c1374kp != null ? c1374kp.a : null) != null) {
                            A.F = true;
                        }
                        f = c0301Lp.a(A);
                    } else if (!A.o) {
                        A.o = true;
                        A.t = c0301Lp;
                        C1374kp c1374kp2 = c0301Lp.w;
                        A.u = c1374kp2;
                        MainActivity mainActivity2 = c1374kp2.b;
                        A.F = true;
                        if ((c1374kp2 != null ? c1374kp2.a : null) != null) {
                            A.F = true;
                        }
                        f = c0301Lp.f(A);
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C0560Vp c0560Vp = AbstractC0586Wp.a;
                    new RuntimeException("Attempting to use <fragment> tag to add fragment " + A + " to container " + viewGroup);
                    AbstractC0586Wp.a(A).getClass();
                    A.G = viewGroup;
                    f.k();
                    f.j();
                    View view2 = A.H;
                    if (view2 != null) {
                        if (resourceId != 0) {
                            view2.setId(resourceId);
                        }
                        if (A.H.getTag() == null) {
                            A.H.setTag(string);
                        }
                        A.H.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1821rp(this, f));
                        return A.H;
                    }
                    throw new IllegalStateException(AbstractC1915tH.a("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}
