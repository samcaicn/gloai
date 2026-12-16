package WV;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Iterator;
import java.util.PriorityQueue;
import org.chromium.base.SysUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1865sV {
    public Toast a;
    public FrameLayout b;
    public int c;
    public CharSequence d;

    /* JADX WARN: Type inference failed for: r2v4, types: [WV.DW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [WV.sV, java.lang.Object] */
    public static C1865sV b(int i, Context context, String str) {
        C1801rV c1801rV = new C1801rV(context);
        c1801rV.b = str;
        c1801rV.c = i;
        Context context2 = c1801rV.a;
        TextView textView = (TextView) LayoutInflater.from(context2).inflate(YJ.u, (ViewGroup) null);
        CharSequence charSequence = c1801rV.b;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        ?? obj = new Object();
        if (SysUtils.a()) {
            obj.b = new FrameLayout(new ContextWrapper(context2));
        }
        if (DW.a == null) {
            DW.a = new Object();
        }
        DW.a.getClass();
        Toast toast = new Toast(context2);
        obj.a = toast;
        FrameLayout frameLayout = obj.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            if (textView != null) {
                frameLayout.addView(textView, -2, -2);
                toast.setView(frameLayout);
            } else {
                toast.setView(null);
            }
        } else {
            toast.setView(textView);
        }
        toast.setGravity(toast.getGravity(), toast.getXOffset(), toast.getYOffset());
        toast.setDuration(c1801rV.c);
        obj.c = 1;
        obj.d = c1801rV.b;
        return obj;
    }

    public final View a() {
        Toast toast = this.a;
        if (toast.getView() == null) {
            return null;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            return frameLayout.getChildAt(0);
        }
        return toast.getView();
    }

    public final void c() {
        if (AV.e == null) {
            AV.e = new AV();
        }
        AV av = AV.e;
        C1865sV c1865sV = av.d;
        if (c1865sV == null || (c1865sV != this && !TextUtils.equals(c1865sV.d, this.d))) {
            PriorityQueue priorityQueue = av.a;
            Iterator it = priorityQueue.iterator();
            while (it.hasNext()) {
                C1865sV c1865sV2 = (C1865sV) it.next();
                if (c1865sV2 == this || TextUtils.equals(c1865sV2.d, this.d)) {
                    return;
                }
            }
            priorityQueue.add(this);
            if (av.d == null) {
                C1865sV c1865sV3 = (C1865sV) priorityQueue.poll();
                av.d = c1865sV3;
                if (c1865sV3 != null) {
                    c1865sV3.a.show();
                    av.c.a(av.d);
                }
            }
        }
    }
}
