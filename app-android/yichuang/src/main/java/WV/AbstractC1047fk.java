package WV;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import java.util.List;
import java.util.WeakHashMap;
import org.chromium.ui.display.DisplayAndroidManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1047fk {
    public static final InterfaceC0982ek[] t = new InterfaceC0982ek[0];
    public final int b;
    public String c;
    public Insets e;
    public float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public int k;
    public float l;
    public Display.Mode m;
    public List n;
    public boolean o;
    public boolean q;
    public boolean r;
    public boolean s;
    public float p = 1.0f;
    public final WeakHashMap a = new WeakHashMap();
    public Rect d = new Rect();

    public AbstractC1047fk(int i) {
        this.b = i;
        if (Build.VERSION.SDK_INT >= 30) {
            this.e = Insets.of(0, 0, 0, 0);
        }
    }

    public static AbstractC1047fk a(Context context) {
        Display display;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                display = context.getDisplay();
            } catch (UnsupportedOperationException unused) {
                display = null;
            }
            if (display == null) {
                display = ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).getDisplay(0);
            }
        } else {
            display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        }
        DisplayAndroidManager a = DisplayAndroidManager.a();
        a.getClass();
        int displayId = display.getDisplayId();
        SparseArray sparseArray = a.c;
        AbstractC1047fk abstractC1047fk = (AbstractC1047fk) sparseArray.get(displayId);
        if (abstractC1047fk == null) {
            int displayId2 = display.getDisplayId();
            ZH zh = new ZH(display, DisplayAndroidManager.f);
            sparseArray.put(displayId2, zh);
            zh.f(display);
            return zh;
        }
        return abstractC1047fk;
    }

    public final InterfaceC0982ek[] b() {
        return (InterfaceC0982ek[]) this.a.keySet().toArray(t);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r25, android.graphics.Rect r26, android.graphics.Insets r27, java.lang.Float r28, java.lang.Float r29, java.lang.Float r30, java.lang.Integer r31, java.lang.Integer r32, java.lang.Integer r33, java.lang.Boolean r34, java.lang.Boolean r35, java.lang.Float r36, android.view.Display.Mode r37, java.util.List r38, java.lang.Boolean r39, java.lang.Float r40, java.lang.Boolean r41) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC1047fk.c(java.lang.String, android.graphics.Rect, android.graphics.Insets, java.lang.Float, java.lang.Float, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Boolean, java.lang.Float, android.view.Display$Mode, java.util.List, java.lang.Boolean, java.lang.Float, java.lang.Boolean):void");
    }
}
