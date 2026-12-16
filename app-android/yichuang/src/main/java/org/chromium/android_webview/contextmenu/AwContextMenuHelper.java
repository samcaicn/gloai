package org.chromium.android_webview.contextmenu;

import WV.AbstractC0763bK;
import WV.C0076Cy;
import WV.C0255Jv;
import WV.C1339kG;
import WV.C1403lG;
import WV.C1406lJ;
import WV.C1470mJ;
import WV.DialogC0785bg;
import WV.I7;
import WV.InterfaceC1598oJ;
import WV.J7;
import WV.K7;
import WV.L7;
import WV.N7;
import WV.P7;
import WV.PA;
import WV.PD;
import WV.Q6;
import WV.QA;
import WV.QD;
import WV.WJ;
import WV.YJ;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.chromium.components.embedder_support.contextmenu.ContextMenuParams;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;
import org.chromium.url.Parsed;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwContextMenuHelper {
    public final WebContents a;
    public P7 b;
    public I7 c;

    public AwContextMenuHelper(WebContents webContents) {
        this.a = webContents;
    }

    public static AwContextMenuHelper create(WebContents webContents) {
        return new AwContextMenuHelper(webContents);
    }

    public final void destroy() {
        dismissContextMenu();
    }

    public final void dismissContextMenu() {
        I7 i7 = this.c;
        if (i7 != null) {
            i7.a.dismiss();
            this.c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, android.content.DialogInterface$OnShowListener] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, WV.I7] */
    /* JADX WARN: Type inference failed for: r7v3, types: [WV.fJ, java.lang.Object] */
    public final void showContextMenu(ContextMenuParams contextMenuParams, View view) {
        String substring;
        GURL gurl = contextMenuParams.e;
        Parsed parsed = gurl.c;
        int i = parsed.a;
        int i2 = parsed.b;
        if (i2 <= 0) {
            substring = "";
        } else {
            substring = gurl.a.substring(i, i2 + i);
        }
        if (substring.equals("file")) {
            return;
        }
        WebContents webContents = this.a;
        final WindowAndroid O = webContents.O();
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && O != null && O.a().get() != 0 && this.c == null) {
            N7 n7 = new N7((Activity) O.a().get(), webContents);
            C0255Jv c0255Jv = O.d;
            P7 p7 = new P7((Context) c0255Jv.get(), n7, contextMenuParams);
            this.b = p7;
            final K7 k7 = new K7(this);
            final L7 l7 = new L7(this);
            ArrayList arrayList = new ArrayList();
            QA qa = new QA();
            qa.b(p7.a(1));
            int i3 = 0;
            qa.b(p7.a(0));
            qa.b(p7.a(2));
            arrayList.add(new Pair(Integer.valueOf(AbstractC0763bK.a0), qa));
            if (arrayList.isEmpty()) {
                Log.w("cr_AwContextMenuHelper", "Could not create items for context menu");
                return;
            }
            final ?? obj = new Object();
            this.c = obj;
            Context context = (Context) c0255Jv.get();
            View inflate = LayoutInflater.from(context).inflate(YJ.l, (ViewGroup) null);
            View inflate2 = ((ViewStub) inflate.findViewById(WJ.j)).inflate();
            DialogC0785bg dialogC0785bg = new DialogC0785bg(context, 0);
            dialogC0785bg.getWindow().getDecorView().setBackgroundDrawable(new ColorDrawable(0));
            dialogC0785bg.setContentView(inflate);
            obj.a = dialogC0785bg;
            dialogC0785bg.setOnShowListener(new Object());
            obj.a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: WV.E7
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    L7.this.run();
                }
            });
            String b = contextMenuParams.d.b();
            HashMap a = C1470mJ.a(J7.b);
            C1406lJ c1406lJ = J7.a;
            ?? obj2 = new Object();
            obj2.a = b;
            a.put(c1406lJ, obj2);
            PA pa = new PA(1, new C1470mJ(a));
            QA qa2 = new QA();
            qa2.b(pa);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList.get(i4);
                i4++;
                QA qa3 = (QA) ((Pair) obj3).second;
                ArrayList arrayList2 = qa2.b;
                int size2 = arrayList2.size();
                ArrayList arrayList3 = qa3.b;
                int size3 = arrayList3.size();
                while (i3 < size3) {
                    Object obj4 = arrayList3.get(i3);
                    i3++;
                    arrayList2.add(size2, obj4);
                    size2++;
                }
                qa3.b.size();
                C1403lG c1403lG = qa2.a;
                C1339kG a2 = Q6.a(c1403lG, c1403lG);
                while (a2.hasNext()) {
                    ((PD) a2.next()).a.notifyDataSetChanged();
                }
                i3 = 0;
            }
            QD qd = new QD(qa2);
            ListView listView = (ListView) inflate2.findViewById(WJ.w);
            obj.b = listView;
            listView.setAdapter((ListAdapter) qd);
            final int i5 = 0;
            qd.a(1, new C0076Cy(YJ.m), new InterfaceC1598oJ() { // from class: WV.F7
                @Override // WV.InterfaceC1598oJ
                public final void a(C1470mJ c1470mJ, Object obj5, Object obj6) {
                    int i6;
                    switch (i5) {
                        case 0:
                            TextView textView = (TextView) obj5;
                            AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj6;
                            C1406lJ c1406lJ2 = J7.a;
                            if (abstractC0955eJ == c1406lJ2) {
                                textView.setText((CharSequence) c1470mJ.c(c1406lJ2));
                                if (TextUtils.isEmpty((CharSequence) c1470mJ.c(c1406lJ2))) {
                                    i6 = 8;
                                } else {
                                    i6 = 0;
                                }
                                textView.setVisibility(i6);
                                return;
                            }
                            return;
                        default:
                            View view2 = (View) obj5;
                            AbstractC0955eJ abstractC0955eJ2 = (AbstractC0955eJ) obj6;
                            C1406lJ c1406lJ3 = O7.a;
                            if (abstractC0955eJ2 == c1406lJ3) {
                                ((TextView) view2).setText((CharSequence) c1470mJ.c(c1406lJ3));
                                return;
                            }
                            return;
                    }
                }
            });
            final int i6 = 1;
            qd.a(2, new C0076Cy(YJ.n), new InterfaceC1598oJ() { // from class: WV.F7
                @Override // WV.InterfaceC1598oJ
                public final void a(C1470mJ c1470mJ, Object obj5, Object obj6) {
                    int i62;
                    switch (i6) {
                        case 0:
                            TextView textView = (TextView) obj5;
                            AbstractC0955eJ abstractC0955eJ = (AbstractC0955eJ) obj6;
                            C1406lJ c1406lJ2 = J7.a;
                            if (abstractC0955eJ == c1406lJ2) {
                                textView.setText((CharSequence) c1470mJ.c(c1406lJ2));
                                if (TextUtils.isEmpty((CharSequence) c1470mJ.c(c1406lJ2))) {
                                    i62 = 8;
                                } else {
                                    i62 = 0;
                                }
                                textView.setVisibility(i62);
                                return;
                            }
                            return;
                        default:
                            View view2 = (View) obj5;
                            AbstractC0955eJ abstractC0955eJ2 = (AbstractC0955eJ) obj6;
                            C1406lJ c1406lJ3 = O7.a;
                            if (abstractC0955eJ2 == c1406lJ3) {
                                ((TextView) view2).setText((CharSequence) c1470mJ.c(c1406lJ3));
                                return;
                            }
                            return;
                    }
                }
            });
            obj.b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: WV.G7
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view2, int i7, long j) {
                    I7 i72 = I7.this;
                    int i8 = (int) j;
                    Activity activity = (Activity) O.a().get();
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        k7.a(Integer.valueOf(i8));
                        i72.a.dismiss();
                    }
                }
            });
            obj.a.show();
            return;
        }
        Log.w("cr_AwContextMenuHelper", "Could not create context menu");
    }
}
