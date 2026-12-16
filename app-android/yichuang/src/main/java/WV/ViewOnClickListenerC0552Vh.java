package WV;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import java.io.File;
import java.util.Map;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class ViewOnClickListenerC0552Vh implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ViewOnClickListenerC0552Vh(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        switch (this.a) {
            case 0:
                C0630Yh c0630Yh = (C0630Yh) this.b;
                C0656Zh.P(4);
                final C0656Zh c0656Zh = c0630Yh.b;
                c0656Zh.getClass();
                AlertDialog.Builder builder = new AlertDialog.Builder(c0656Zh.Z);
                builder.setMessage("This crash has already been reported to our crash system. Do you want to share more information, such as steps to reproduce the crash?");
                final C0293Lh c0293Lh = (C0293Lh) this.c;
                final int i = 0;
                builder.setPositiveButton("Provide more info", new DialogInterface.OnClickListener() { // from class: WV.Sh
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        int indexOf;
                        switch (i) {
                            case 0:
                                C0656Zh c0656Zh2 = (C0656Zh) c0656Zh;
                                c0656Zh2.getClass();
                                C0656Zh.P(5);
                                MainActivity mainActivity = c0656Zh2.Z;
                                Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("issues.chromium.org").path("/issues/new").appendQueryParameter("component", "1456456").appendQueryParameter("template", "1923373").appendQueryParameter("title", "User reported crash");
                                C0293Lh c0293Lh2 = c0293Lh;
                                Map map = c0293Lh2.g;
                                String str = (String) map.get("android-sdk-int");
                                String str2 = "";
                                if (str == null) {
                                    str = "";
                                }
                                String str3 = (String) map.get("ver");
                                if (str3 == null) {
                                    str3 = "";
                                }
                                Context context = AbstractC0721ah.a;
                                try {
                                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                                    String str4 = packageInfo.packageName + " (" + packageInfo.versionName + "/" + packageInfo.versionCode + ")";
                                    String str5 = (String) map.get("app-package-name");
                                    if (str5 == null) {
                                        str5 = "";
                                    }
                                    String str6 = (String) map.get("app-package-version-code");
                                    if (str6 != null) {
                                        str2 = str6;
                                    }
                                    Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("description", "Basic info:\n\n* Build fingerprint: " + Build.FINGERPRINT + "\n* Android API level: " + str + "\n* Crashed WebView version: " + str3 + "\n* DevTools version: " + str4 + "\n* Application: " + (str5 + " (" + str2 + ")") + "\n* If this app is available on Google Play, please include a URL:\n\nSteps to reproduce:\n\n1.\n2.\n3.\n\nExpected result:\n(What should have happened?)\n\n<Any additional comments, you want to share>\n\n---\n\n**DO NOT CHANGE BELOW THIS LINE**\n\n* Crash ID: http://crash/" + c0293Lh2.d + "\n* Instructions for triaging this report (Chromium members only): https://bit.ly/2SM1Y9t\n").appendQueryParameter("priority", "P3").appendQueryParameter("type", "BUG").appendQueryParameter("customFields", "1223084:Android").appendQueryParameter("hotlistIds", "5562135");
                                    String str7 = (String) map.get("ver");
                                    if (str7 != null && (indexOf = str7.indexOf(".")) != -1) {
                                        appendQueryParameter2.appendQueryParameter("foundIn", str7.substring(0, indexOf));
                                    }
                                    AbstractC0829cM.a(mainActivity, new Intent("android.intent.action.VIEW", appendQueryParameter2.build()), "Can't find a browser to open URL");
                                    return;
                                } catch (PackageManager.NameNotFoundException e) {
                                    throw new RuntimeException(e);
                                }
                            default:
                                C0630Yh c0630Yh2 = (C0630Yh) c0656Zh;
                                c0630Yh2.getClass();
                                C0656Zh.P(2);
                                c0630Yh2.a(c0293Lh.b);
                                return;
                        }
                    }
                });
                final int i2 = 0;
                builder.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: WV.Th
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        switch (i2) {
                            case 0:
                                C0656Zh.P(6);
                                dialogInterface.dismiss();
                                return;
                            default:
                                C0656Zh.P(3);
                                dialogInterface.dismiss();
                                return;
                        }
                    }
                });
                builder.create().show();
                return;
            case 1:
                final C0630Yh c0630Yh2 = (C0630Yh) this.b;
                C0656Zh c0656Zh2 = c0630Yh2.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) c0656Zh2.Z.getApplicationContext().getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z = !connectivityManager.isActiveNetworkMetered();
                } else {
                    z = false;
                }
                final C0293Lh c0293Lh2 = (C0293Lh) this.c;
                if (!z) {
                    final int i3 = 1;
                    AlertDialog.Builder positiveButton = new AlertDialog.Builder(c0656Zh2.Z).setTitle("Network Warning").setMessage("You are connected to a metered network or cellular data. Do you want to proceed?").setPositiveButton("Upload", new DialogInterface.OnClickListener() { // from class: WV.Sh
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i22) {
                            int indexOf;
                            switch (i3) {
                                case 0:
                                    C0656Zh c0656Zh22 = (C0656Zh) c0630Yh2;
                                    c0656Zh22.getClass();
                                    C0656Zh.P(5);
                                    MainActivity mainActivity = c0656Zh22.Z;
                                    Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("issues.chromium.org").path("/issues/new").appendQueryParameter("component", "1456456").appendQueryParameter("template", "1923373").appendQueryParameter("title", "User reported crash");
                                    C0293Lh c0293Lh22 = c0293Lh2;
                                    Map map = c0293Lh22.g;
                                    String str = (String) map.get("android-sdk-int");
                                    String str2 = "";
                                    if (str == null) {
                                        str = "";
                                    }
                                    String str3 = (String) map.get("ver");
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    Context context = AbstractC0721ah.a;
                                    try {
                                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                                        String str4 = packageInfo.packageName + " (" + packageInfo.versionName + "/" + packageInfo.versionCode + ")";
                                        String str5 = (String) map.get("app-package-name");
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        String str6 = (String) map.get("app-package-version-code");
                                        if (str6 != null) {
                                            str2 = str6;
                                        }
                                        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("description", "Basic info:\n\n* Build fingerprint: " + Build.FINGERPRINT + "\n* Android API level: " + str + "\n* Crashed WebView version: " + str3 + "\n* DevTools version: " + str4 + "\n* Application: " + (str5 + " (" + str2 + ")") + "\n* If this app is available on Google Play, please include a URL:\n\nSteps to reproduce:\n\n1.\n2.\n3.\n\nExpected result:\n(What should have happened?)\n\n<Any additional comments, you want to share>\n\n---\n\n**DO NOT CHANGE BELOW THIS LINE**\n\n* Crash ID: http://crash/" + c0293Lh22.d + "\n* Instructions for triaging this report (Chromium members only): https://bit.ly/2SM1Y9t\n").appendQueryParameter("priority", "P3").appendQueryParameter("type", "BUG").appendQueryParameter("customFields", "1223084:Android").appendQueryParameter("hotlistIds", "5562135");
                                        String str7 = (String) map.get("ver");
                                        if (str7 != null && (indexOf = str7.indexOf(".")) != -1) {
                                            appendQueryParameter2.appendQueryParameter("foundIn", str7.substring(0, indexOf));
                                        }
                                        AbstractC0829cM.a(mainActivity, new Intent("android.intent.action.VIEW", appendQueryParameter2.build()), "Can't find a browser to open URL");
                                        return;
                                    } catch (PackageManager.NameNotFoundException e) {
                                        throw new RuntimeException(e);
                                    }
                                default:
                                    C0630Yh c0630Yh22 = (C0630Yh) c0630Yh2;
                                    c0630Yh22.getClass();
                                    C0656Zh.P(2);
                                    c0630Yh22.a(c0293Lh2.b);
                                    return;
                            }
                        }
                    });
                    final int i4 = 1;
                    positiveButton.setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: WV.Th
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i32) {
                            switch (i4) {
                                case 0:
                                    C0656Zh.P(6);
                                    dialogInterface.dismiss();
                                    return;
                                default:
                                    C0656Zh.P(3);
                                    dialogInterface.dismiss();
                                    return;
                            }
                        }
                    }).create().show();
                    return;
                }
                C0656Zh.P(1);
                c0630Yh2.a(c0293Lh2.b);
                return;
            case 2:
                C0630Yh c0630Yh3 = (C0630Yh) this.b;
                C0656Zh.P(7);
                C0293Lh c0293Lh3 = (C0293Lh) this.c;
                c0293Lh3.f = true;
                File b = AbstractC1416lT.b();
                if (!b.mkdir() && !b.isDirectory()) {
                    b = null;
                }
                File file = new File(b, "crash_logs");
                if (!file.mkdir() && !file.isDirectory()) {
                    file = null;
                }
                File[] listFiles = file.listFiles();
                int length = listFiles.length;
                int i5 = 0;
                while (true) {
                    String str = c0293Lh3.b;
                    if (i5 < length) {
                        File file2 = listFiles[i5];
                        if (file2.isFile() && file2.getName().endsWith(".json") && file2.getName().contains(str)) {
                            AbstractC1451m00.a(c0293Lh3, file2);
                        } else {
                            i5++;
                        }
                    } else {
                        AbstractC1451m00.a(c0293Lh3, AbstractC1416lT.a(str));
                    }
                }
                new C0604Xh(c0630Yh3).c(AbstractC1455m4.e);
                return;
            default:
                ((C0656Zh) this.b).Z.startActivity((Intent) this.c);
                return;
        }
    }
}
