package WV;

import android.R;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0630Yh extends BaseExpandableListAdapter {
    public List a = new ArrayList();
    public final /* synthetic */ C0656Zh b;

    public C0630Yh(C0656Zh c0656Zh, TextView textView) {
        this.b = c0656Zh;
        registerDataSetObserver(new C0578Wh(this, textView));
    }

    public final void a(String str) {
        File file;
        MainActivity mainActivity = this.b.Z;
        File file2 = null;
        File[] g = new C0267Kh(AbstractC1416lT.b()).g(null);
        int length = g.length;
        int i = 0;
        while (true) {
            if (i < length) {
                file = g[i];
                if ((file.getName().contains(".dmp") || file.getName().contains(".skipped") || file.getName().contains(".forced")) && file.getName().split("\\.")[0].endsWith(str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                file = null;
                break;
            }
        }
        if (file == null) {
            Log.e("cr_CrashUploadUtil", "Could not find a crash dump with local ID " + str);
        } else {
            if (file.getName().contains(".up")) {
                AbstractC2269yp.a("Refusing to reset upload attempt state for a file that has already been successfully uploaded: ", file.getName(), "cr_CrashFileManager");
            } else {
                String path = file.getPath();
                int h = C0267Kh.h(path);
                if (h < 0) {
                    h = 0;
                }
                if (h > 0) {
                    path = path.replace(".try" + h, ".try0");
                }
                File file3 = new File(path.replace(".skipped", ".forced").replace(".dmp", ".forced"));
                if (file.renameTo(file3)) {
                    file2 = file3;
                }
            }
            if (file2 == null) {
                Log.e("cr_CrashUploadUtil", "Could not rename the file " + file.getName() + " for re-upload");
            } else {
                AbstractC0422Qh.a(mainActivity, false);
            }
        }
        new C0604Xh(this).c(AbstractC1455m4.e);
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        return this.a.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // android.widget.ExpandableListAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getChildView(int r7, int r8, boolean r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            r6 = this;
            r8 = 0
            if (r10 != 0) goto Lf
            WV.Zh r9 = r6.b
            android.view.LayoutInflater r9 = r9.i()
            int r10 = WV.YJ.s
            android.view.View r10 = r9.inflate(r10, r8)
        Lf:
            java.util.List r9 = r6.a
            java.lang.Object r7 = r9.get(r7)
            WV.Lh r7 = (WV.C0293Lh) r7
            int r9 = r7.a
            r11 = 2
            r0 = 1
            if (r9 != 0) goto L1f
        L1d:
            r9 = r8
            goto L35
        L1f:
            int r9 = WV.AbstractC2244yQ.c(r9)
            if (r9 == 0) goto L33
            if (r9 == r0) goto L30
            if (r9 == r11) goto L30
            r1 = 3
            if (r9 == r1) goto L2d
            goto L1d
        L2d:
            java.lang.String r9 = "Uploaded"
            goto L35
        L30:
            java.lang.String r9 = "Pending upload"
            goto L35
        L33:
            java.lang.String r9 = "Skipped upload"
        L35:
            int r1 = WV.WJ.z1
            android.view.View r1 = r10.findViewById(r1)
            int r2 = r7.a
            r3 = 4
            if (r2 != r3) goto L5f
            java.util.Date r8 = new java.util.Date
            long r4 = r7.e
            r8.<init>(r4)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = r7.d
            java.lang.String r4 = "\nID: "
            java.lang.String r8 = WV.AbstractC1960u.b(r8, r4, r2)
            WV.Uh r2 = new WV.Uh
            r2.<init>()
            r1.setOnLongClickListener(r2)
            WV.C0656Zh.N(r1, r9, r8)
            goto L62
        L5f:
            WV.C0656Zh.N(r1, r9, r8)
        L62:
            int r8 = WV.WJ.D
            android.view.View r8 = r10.findViewById(r8)
            android.widget.Button r8 = (android.widget.Button) r8
            int r9 = r7.a
            r1 = 0
            if (r9 != r3) goto L7c
            r8.setEnabled(r0)
            WV.Vh r9 = new WV.Vh
            r2 = 0
            r9.<init>(r2, r6, r7)
            r8.setOnClickListener(r9)
            goto L7f
        L7c:
            r8.setEnabled(r1)
        L7f:
            int r8 = WV.WJ.E
            android.view.View r8 = r10.findViewById(r8)
            android.widget.Button r8 = (android.widget.Button) r8
            int r9 = r7.a
            if (r9 == r0) goto L94
            if (r9 != r11) goto L8e
            goto L94
        L8e:
            r9 = 8
            r8.setVisibility(r9)
            goto La0
        L94:
            r8.setVisibility(r1)
            WV.Vh r9 = new WV.Vh
            r11 = 1
            r9.<init>(r11, r6, r7)
            r8.setOnClickListener(r9)
        La0:
            int r8 = WV.WJ.B
            android.view.View r8 = r10.findViewById(r8)
            android.widget.ImageButton r8 = (android.widget.ImageButton) r8
            WV.Vh r9 = new WV.Vh
            r11 = 2
            r9.<init>(r11, r6, r7)
            r8.setOnClickListener(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0630Yh.getChildView(int, int, boolean, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return this.a.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        return this.a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return ((C0293Lh) this.a.get(i)).b.hashCode();
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        C0656Zh c0656Zh = this.b;
        if (view == null) {
            view = c0656Zh.i().inflate(YJ.t, (ViewGroup) null);
        }
        C0293Lh c0293Lh = (C0293Lh) this.a.get(i);
        ImageView imageView = (ImageView) view.findViewById(WJ.C);
        String str = (String) c0293Lh.g.get("app-package-name");
        if (str == null) {
            imageView.setImageResource(R.drawable.sym_def_app_icon);
            str = "unknown app";
        } else {
            try {
                imageView.setImageDrawable(c0656Zh.Z.getPackageManager().getApplicationIcon(str));
            } catch (PackageManager.NameNotFoundException unused) {
                imageView.setImageResource(R.drawable.sym_def_app_icon);
            }
        }
        C0656Zh.N(view.findViewById(WJ.A), str, new Date(c0293Lh.c).toString());
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return true;
    }
}
