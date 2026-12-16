package WV;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0458Rr extends C0510Tr {
    public static final Object c = new Object();
    public static final C0458Rr d = new Object();

    public static AlertDialog c(Activity activity, int i, DialogInterfaceOnClickListenerC0165Gj dialogInterfaceOnClickListenerC0165Gj, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        AlertDialog.Builder builder = null;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC1940tg.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    string = resources.getString(R.string.ok);
                } else {
                    string = resources.getString(AbstractC0763bK.f4J);
                }
            } else {
                string = resources.getString(AbstractC0763bK.T);
            }
        } else {
            string = resources.getString(AbstractC0763bK.M);
        }
        if (string != null) {
            builder.setPositiveButton(string, dialogInterfaceOnClickListenerC0165Gj);
        }
        String c2 = AbstractC1940tg.c(activity, i);
        if (c2 != null) {
            builder.setTitle(c2);
        }
        Log.w("GoogleApiAvailability", AbstractC0657Zi.a(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void d(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        boolean z;
        try {
            z = activity instanceof MainActivity;
        } catch (NoClassDefFoundError unused) {
            z = false;
        }
        if (z) {
            C1374kp c1374kp = ((MainActivity) activity).r.a;
            WR wr = new WR();
            alertDialog.setOnCancelListener(null);
            alertDialog.setOnDismissListener(null);
            wr.l0 = alertDialog;
            if (onCancelListener != null) {
                wr.m0 = onCancelListener;
            }
            wr.i0 = false;
            wr.j0 = true;
            C0301Lp c0301Lp = c1374kp.d;
            c0301Lp.getClass();
            V9 v9 = new V9(c0301Lp);
            v9.o = true;
            v9.f(0, wr, str, 1);
            v9.e(false, true);
            return;
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC0193Hl dialogFragmentC0193Hl = new DialogFragmentC0193Hl();
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC0193Hl.a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC0193Hl.b = onCancelListener;
        }
        dialogFragmentC0193Hl.show(fragmentManager, str);
    }

    public final void e(Activity activity, InterfaceC0491Sy interfaceC0491Sy, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog c2 = c(activity, i, new DialogInterfaceOnClickListenerC0165Gj(1, super.a(i, activity, "d"), interfaceC0491Sy), onCancelListener);
        if (c2 == null) {
            return;
        }
        d(activity, c2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void f(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog c2 = c(googleApiActivity, i, new DialogInterfaceOnClickListenerC0165Gj(0, super.a(i, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (c2 == null) {
            return;
        }
        d(googleApiActivity, c2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:58:0x0227. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02dc  */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, WV.WF] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, WV.XF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(android.content.Context r19, int r20, android.app.PendingIntent r21) {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0458Rr.g(android.content.Context, int, android.app.PendingIntent):void");
    }
}
