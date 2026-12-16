package org.chromium.ui.base;

import J.N;
import WV.AN;
import WV.AW;
import WV.AbstractC0721ah;
import WV.AbstractC0763bK;
import WV.AbstractC1276jH;
import WV.AbstractC1455m4;
import WV.AbstractC1663pK;
import WV.BN;
import WV.C1670pR;
import WV.M00;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.StrictMode;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import org.chromium.ui.base.SelectFileDialog;
import org.chromium.ui.permissions.PermissionCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SelectFileDialog implements M00 {
    public static final String[] l;
    public static final String[] m;
    public long a;
    public String b;
    public ArrayList c;
    public ArrayList d;
    public boolean e;
    public boolean f;
    public Uri g;
    public WindowAndroid h;
    public boolean i;
    public boolean j;
    public boolean k;

    static {
        TimeUnit.HOURS.toMillis(1L);
        l = new String[]{".apng", ".bmp", ".gif", ".jpeg", ".jpg", ".png", ".tif", ".tiff", ".xcf", ".webp"};
        m = new String[]{".asf", ".avhcd", ".avi", ".divx", ".flv", ".mov", ".mp4", ".mpeg", ".mpg", ".swf", ".wmv", ".webm", ".mkv"};
    }

    public static void a(SelectFileDialog selectFileDialog, Context context) {
        selectFileDialog.getClass();
        String valueOf = String.valueOf(System.currentTimeMillis());
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            File file = new File(context.getFilesDir(), "images");
            if (!file.exists() && !file.mkdir()) {
                throw new IOException("Folder cannot be created.");
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            File.createTempFile(valueOf, ".jpg", file);
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    public static Intent b(SelectFileDialog selectFileDialog) {
        selectFileDialog.getClass();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.setFlags(3);
        intent.putExtra("output", selectFileDialog.g);
        C1670pR c = C1670pR.c();
        try {
            intent.setClipData(ClipData.newUri(AbstractC0721ah.a.getContentResolver(), "images", selectFileDialog.g));
            c.close();
            return intent;
        } catch (Throwable th) {
            try {
                c.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.ui.base.SelectFileDialog, java.lang.Object] */
    public static SelectFileDialog create(long j) {
        ?? obj = new Object();
        obj.a = j;
        return obj;
    }

    public static boolean f(ArrayList arrayList) {
        if (arrayList.size() != 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((String) obj).startsWith("image/")) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c(String str) {
        if (e(str) == this.d.size()) {
            return true;
        }
        return false;
    }

    public final boolean d(String str) {
        if (!this.d.isEmpty() && !this.d.contains("*/*") && e(str) <= 0) {
            return false;
        }
        return true;
    }

    public final int e(String str) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).startsWith(str)) {
                i++;
            }
        }
        return i;
    }

    public final void g() {
        boolean hasPermission = this.h.hasPermission("android.permission.CAMERA");
        if (this.i && hasPermission) {
            new AN(this, this.h, this).c(AbstractC1455m4.e);
        } else {
            h(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(android.content.Intent r26) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.base.SelectFileDialog.h(android.content.Intent):void");
    }

    public final void i() {
        long j = this.a;
        String[] strArr = new String[0];
        if (f(this.d)) {
            AbstractC1663pK.e(0, "Android.SelectFileDialogImgCount");
        }
        new BN(this, AbstractC0721ah.a.getContentResolver(), strArr).c(AbstractC1455m4.e);
        if (j != 0) {
            N.VJO(139, j, this);
        }
    }

    public final void j() {
        boolean z;
        if (AW.b.b("DisablePhotoPickerForVideoCapture") && this.e && c("video")) {
            z = false;
        } else {
            z = true;
        }
        if ((!this.e || !c("image")) && z) {
            f(this.d);
        }
    }

    public final void nativeDestroyed() {
        this.a = 0L;
    }

    public final void selectFile(String str, String[] strArr, boolean z, boolean z2, String str2, String str3, WindowAndroid windowAndroid) {
        String str4;
        boolean z3;
        int indexOf;
        if (AW.b.b("SelectFileOpenDocument")) {
            str4 = str;
        } else {
            str4 = "android.intent.action.GET_CONTENT";
        }
        this.b = str4;
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() != 0) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str5 = (String) obj;
                if (str5.length() != 0) {
                    if ((TextUtils.isEmpty(str5) && str5.length() < 3) || (indexOf = str5.indexOf(47)) <= 0 || indexOf >= str5.length() - 1) {
                        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str5);
                        if (!fileExtensionFromUrl.isEmpty()) {
                            str5 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
                            if (str5 == null) {
                                str5 = "application/octet-stream";
                            }
                        }
                    }
                    if (!str5.isEmpty() && !arrayList2.contains(str5)) {
                        arrayList2.add(str5);
                    }
                }
                str5 = "";
                if (!str5.isEmpty()) {
                    arrayList2.add(str5);
                }
            }
        }
        this.d = arrayList2;
        this.e = z;
        this.f = z2;
        this.h = windowAndroid;
        if (!"android.intent.action.OPEN_DOCUMENT".equals(this.b) && !"android.intent.action.OPEN_DOCUMENT_TREE".equals(this.b) && !"android.intent.action.CREATE_DOCUMENT".equals(this.b)) {
            WindowAndroid windowAndroid2 = this.h;
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            windowAndroid2.getClass();
            this.i = AbstractC1276jH.a(0, intent);
            WindowAndroid windowAndroid3 = this.h;
            Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
            windowAndroid3.getClass();
            this.j = AbstractC1276jH.a(0, intent2);
            WindowAndroid windowAndroid4 = this.h;
            Intent intent3 = new Intent("android.provider.MediaStore.RECORD_SOUND");
            windowAndroid4.getClass();
            this.k = AbstractC1276jH.a(0, intent3);
            ArrayList arrayList3 = new ArrayList();
            j();
            if (((this.i && d("image")) || (this.j && d("video"))) && !windowAndroid.hasPermission("android.permission.CAMERA")) {
                arrayList3.add("android.permission.CAMERA");
            }
            if (this.k && d("audio") && !windowAndroid.hasPermission("android.permission.RECORD_AUDIO")) {
                arrayList3.add("android.permission.RECORD_AUDIO");
            }
            if (arrayList3.isEmpty()) {
                g();
                return;
            } else {
                final String[] strArr2 = (String[]) arrayList3.toArray(new String[arrayList3.size()]);
                windowAndroid.g(strArr2, new PermissionCallback(strArr2) { // from class: WV.zN
                    @Override // org.chromium.ui.permissions.PermissionCallback
                    public final void a(int[] iArr, String[] strArr3) {
                        String[] strArr4 = SelectFileDialog.l;
                        SelectFileDialog selectFileDialog = SelectFileDialog.this;
                        for (int i2 : iArr) {
                            if (i2 == -1 && selectFileDialog.e) {
                                selectFileDialog.i();
                                return;
                            }
                        }
                        selectFileDialog.g();
                    }
                });
                return;
            }
        }
        Intent intent4 = new Intent(this.b);
        String str6 = "*/*";
        if ("android.intent.action.OPEN_DOCUMENT".equals(this.b)) {
            intent4.setType("*/*");
            ArrayList arrayList4 = this.d;
            int size2 = arrayList4.size();
            int i2 = 0;
            while (true) {
                if (i2 < size2) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    if (!MimeTypeMap.getSingleton().hasMimeType((String) obj2)) {
                        z3 = false;
                        break;
                    }
                } else {
                    z3 = true;
                    break;
                }
            }
            if (!this.d.isEmpty() && z3) {
                intent4.putExtra("android.intent.extra.MIME_TYPES", (String[]) this.d.toArray(new String[0]));
            }
            if (this.f) {
                intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            }
            intent4.addCategory("android.intent.category.OPENABLE");
        } else if ("android.intent.action.CREATE_DOCUMENT".equals(str)) {
            if (!this.d.isEmpty()) {
                str6 = (String) this.d.get(0);
            }
            intent4.setType(str6);
            if (!TextUtils.isEmpty(str3)) {
                intent4.putExtra("android.intent.extra.TITLE", str3);
            }
            intent4.addCategory("android.intent.category.OPENABLE");
        }
        if (!TextUtils.isEmpty(str2)) {
            intent4.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str2));
        }
        if (!this.h.h(intent4, this, Integer.valueOf(AbstractC0763bK.i0))) {
            i();
        }
    }
}
