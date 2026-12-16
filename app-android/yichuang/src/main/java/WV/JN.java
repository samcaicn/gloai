package WV;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseBooleanArray;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JN implements DN {
    public static final int[] d = {SJ.s, SJ.t};
    public final AlertDialog a;
    public final CN b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [WV.DW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.widget.ArrayAdapter, android.widget.ListAdapter, WV.EN] */
    public JN(Context context, CN cn, ArrayList arrayList, boolean z, int[] iArr) {
        this.b = cn;
        ListView listView = new ListView(context);
        listView.setCacheColorHint(0);
        if (DW.a == null) {
            DW.a = new Object();
        }
        DW.a.getClass();
        AlertDialog create = new AlertDialog.Builder(context).create();
        this.a = create;
        create.setView(listView);
        create.setCancelable(true);
        create.setInverseBackgroundForced(true);
        if (z) {
            create.setButton(-1, create.getContext().getString(R.string.ok), new FN(this, listView));
            create.setButton(-2, create.getContext().getString(R.string.cancel), new GN(this));
        }
        Context context2 = create.getContext();
        TypedArray obtainStyledAttributes = create.getContext().obtainStyledAttributes(AbstractC0827cK.c, d);
        int resourceId = obtainStyledAttributes.getResourceId(!z ? 1 : 0, 0);
        obtainStyledAttributes.recycle();
        ?? arrayAdapter = new ArrayAdapter(context2, resourceId, arrayList);
        arrayAdapter.a = new ArrayList(arrayList);
        arrayAdapter.b = true;
        int i = 0;
        while (true) {
            if (i >= arrayAdapter.a.size()) {
                break;
            }
            if (((ON) arrayAdapter.a.get(i)).b != 2) {
                arrayAdapter.b = false;
                break;
            }
            i++;
        }
        listView.setAdapter((ListAdapter) arrayAdapter);
        listView.setFocusableInTouchMode(true);
        if (z) {
            listView.setChoiceMode(2);
            for (int i2 : iArr) {
                listView.setItemChecked(i2, true);
            }
        } else {
            listView.setChoiceMode(1);
            listView.setOnItemClickListener(new HN(this, listView));
            if (iArr.length > 0) {
                listView.setSelection(iArr[0]);
                listView.setItemChecked(iArr[0], true);
            }
        }
        this.a.setOnCancelListener(new IN(this));
    }

    public static int[] c(ListView listView) {
        SparseBooleanArray checkedItemPositions = listView.getCheckedItemPositions();
        int i = 0;
        for (int i2 = 0; i2 < checkedItemPositions.size(); i2++) {
            if (checkedItemPositions.valueAt(i2)) {
                i++;
            }
        }
        int[] iArr = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < checkedItemPositions.size(); i4++) {
            if (checkedItemPositions.valueAt(i4)) {
                iArr[i3] = checkedItemPositions.keyAt(i4);
                i3++;
            }
        }
        return iArr;
    }

    @Override // WV.DN
    public final void a() {
        try {
            this.a.show();
            AbstractC0191Hj.a(6);
        } catch (WindowManager.BadTokenException unused) {
            d(null);
        }
    }

    @Override // WV.DN
    public final void b(boolean z) {
        AlertDialog alertDialog = this.a;
        if (z) {
            alertDialog.cancel();
            d(null);
        } else {
            this.c = true;
            alertDialog.cancel();
        }
    }

    public final void d(int[] iArr) {
        if (this.c) {
            return;
        }
        this.b.a(iArr);
        this.c = true;
    }
}
