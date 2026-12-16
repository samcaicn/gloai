package WV;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.android_webview.variations.VariationsSeedLoader;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0349Nm implements InterfaceC1218iM {
    public static boolean b;
    public static final File c = UX.e();
    public final String a = AwBrowserProcess.b();

    @Override // WV.InterfaceC1218iM
    public final String a() {
        return "fast_variations_seed";
    }

    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object, java.lang.Runnable, WV.Mm] */
    @Override // WV.InterfaceC1218iM
    public final boolean b() {
        boolean z;
        Uri build;
        ParcelFileDescriptor openFileDescriptor;
        b = true;
        long time = new Date().getTime();
        File file = c;
        long lastModified = file.lastModified();
        long j = time - lastModified;
        if (file.exists() && j > 0) {
            Log.i("cr_FastVariationsSeed", "Seed file age - ".concat(String.format(Locale.US, "%02d:%02d:%02d (hh:mm:ss)", Integer.valueOf((int) (j / TimeUnit.HOURS.toMillis(1L))), Integer.valueOf(((int) (j / TimeUnit.MINUTES.toMillis(1L))) % 60), Integer.valueOf(((int) (j / 1000)) % 60))));
        }
        if (j <= BX.a && lastModified > 0) {
            boolean d = VariationsSeedLoader.d(file);
            if (d) {
                Log.i("cr_FastVariationsSeed", "Successfully parsed and loaded new seed!");
                AbstractC1663pK.h(0, 10, "Variations.SafeMode.LoadSafeSeed.Result");
                VariationsSeedLoader.c(file.lastModified());
                return d;
            }
            Log.i("cr_FastVariationsSeed", "Seed fetch not successful.");
            AbstractC1663pK.h(9, 10, "Variations.SafeMode.LoadSafeSeed.Result");
            return d;
        }
        String str = this.a;
        byte[] bArr = null;
        try {
            build = new Uri.Builder().scheme("content").authority(str + ".SafeModeVariationsSeedContentProvider").path("/safe-mode-seed-fetch-results").build();
            openFileDescriptor = AbstractC0721ah.a.getContentResolver().openFileDescriptor(build, "r", null);
        } catch (IOException e) {
            Log.w("cr_FastVariationsSeed", e.toString());
        }
        try {
            if (openFileDescriptor == null) {
                Log.e("cr_FastVariationsSeed", "Failed to query SafeMode seed from: '" + String.valueOf(build) + "'");
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
            } else {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(openFileDescriptor);
                try {
                    byte[] bArr2 = new byte[2048];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = autoCloseInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    autoCloseInputStream.close();
                    openFileDescriptor.close();
                    bArr = byteArray;
                } catch (Throwable th) {
                    try {
                        autoCloseInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            }
            if (bArr != null && bArr.length > 0) {
                int i = VariationsSeedLoader.g;
                if (!J.N.ZO(3, bArr)) {
                    UX.b("Failed reading seed as string");
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Log.i("cr_FastVariationsSeed", "Successfully parsed and loaded new seed!");
                    AbstractC1663pK.h(0, 10, "Variations.SafeMode.LoadSafeSeed.Result");
                    VariationsSeedLoader.c(file.lastModified());
                } else {
                    Log.i("cr_FastVariationsSeed", "Failure parsing and loading seed!");
                    AbstractC1663pK.h(9, 10, "Variations.SafeMode.LoadSafeSeed.Result");
                }
                if (z) {
                    ?? obj = new Object();
                    obj.a = bArr;
                    PostTask.c(0, obj);
                    return true;
                }
            }
            Log.e("cr_FastVariationsSeed", "Failed to fetch seed from ContentProvider.");
            return false;
        } catch (Throwable th2) {
            if (openFileDescriptor != null) {
                try {
                    openFileDescriptor.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }
}
