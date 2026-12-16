package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: AppUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    public static void a(Activity activity, Fragment fragment, int i) {
        a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), fragment, i, (Runnable) null);
    }

    public static void a(Activity activity, final Fragment fragment, final int i, Runnable runnable) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Runnable runnable3 = new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$d$p4VvAw44En8KZyn0M7zcPpWL5As
            @Override // java.lang.Runnable
            public final void run() {
                d.a(activity2, runnable2, fragment, i);
            }
        };
        if (Build.VERSION.SDK_INT >= 29) {
            runnable3.run();
        } else {
            com.bytedance.android.livesdk.ad.f.a(activity2).a(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$d$h5xO7_BQw4NVxThIeR-Dw49R1vg
                @Override // java.lang.Runnable
                public final void run() {
                    d.a("android.permission.WRITE_EXTERNAL_STORAGE", "show", (String) null, (String) null);
                }
            }).b(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$d$-Y8tXJXHGwZETE_0bhq-DIlNw6Y
                @Override // java.lang.Runnable
                public final void run() {
                    d.a("android.permission.WRITE_EXTERNAL_STORAGE", "click", (String) null, "confirm");
                }
            }).a(new com.bytedance.android.livesdk.ad.b.f(runnable3, runnable2) { // from class: com.bytedance.android.live.core.utils.d.1

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Runnable f3646a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ Runnable f3647b;

                {
                    Runnable runnable4 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable3, Runnable.class, "com.byted.broadcast.lite");
                    Runnable runnable5 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                    this.f3646a = runnable4;
                    this.f3647b = runnable5;
                }

                public void a(String... strArr) {
                    this.f3646a.run();
                }

                public void b(String... strArr) {
                    d.a("android.permission.WRITE_EXTERNAL_STORAGE", "click", (String) null, "cancel");
                    Runnable runnable4 = this.f3647b;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                }
            }, new com.bytedance.android.livesdk.ad.b.e(runnable2) { // from class: com.bytedance.android.live.core.utils.d.2

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Runnable f3648a;

                {
                    this.f3648a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                }

                public void a() {
                    Runnable runnable4 = this.f3648a;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                }
            }, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Activity activity, Runnable runnable, Fragment fragment, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity2, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_sdcard, "string", "ttlive_core_photo_error_no_sdcard"));
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        try {
            if (fragment != null) {
                ZeusTransformUtils.startActivityForResult(fragment, intent, i, "com.byted.broadcast.lite");
            } else {
                ZeusTransformUtils.startActivityForResult(activity2, intent, i, "com.byted.broadcast.lite");
            }
        } catch (Exception unused) {
            UIUtils.displayToastWithIcon(activity2, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_gallery, "string", "ttlive_core_photo_error_no_gallery"));
            if (runnable2 != null) {
                runnable2.run();
            }
        }
    }

    public static void a(Activity activity, Fragment fragment, int i, String str, String str2) {
        a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), fragment, i, str, str2, null);
    }

    public static void a(Activity activity, Fragment fragment, int i, String str, String str2, Runnable runnable) {
        String[] strArr;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            UIUtils.displayToastWithIcon(activity2, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_sdcard, "string", "ttlive_core_photo_error_no_sdcard"));
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            strArr = new String[]{"android.permission.CAMERA"};
        } else {
            strArr = new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        com.bytedance.android.livesdk.ad.f.a(activity2).a(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$d$ijGFwW7vYKHKZcLQh7pMVtJJs0I
            @Override // java.lang.Runnable
            public final void run() {
                d.a("android.permission.CAMERA", "show", (String) null, (String) null);
            }
        }).b(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$d$ExyfFHhG91YcPxpJlAK2YWRSzzI
            @Override // java.lang.Runnable
            public final void run() {
                d.a("android.permission.CAMERA", "click", (String) null, "confirm");
            }
        }).a(new com.bytedance.android.livesdk.ad.b.f(str, str2, activity2, runnable2, fragment, i) { // from class: com.bytedance.android.live.core.utils.d.3

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f3649a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f3650b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Activity f3651c;
            final /* synthetic */ Runnable d;
            final /* synthetic */ Fragment e;
            final /* synthetic */ int f;

            {
                Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.f3651c = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
                this.d = runnable3;
                this.e = fragment;
                this.f = i;
            }

            public void a(String... strArr2) {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File file = new File(this.f3649a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.f3650b);
                try {
                    Uri uri = TTLiveFileProvider.getUri(this.f3651c, this.f3651c.getPackageName() + TTLiveFileProvider.NAME, file2);
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.addFlags(1);
                        intent.addFlags(2);
                    }
                    intent.putExtra("output", uri);
                    try {
                        Fragment fragment2 = this.e;
                        if (fragment2 != null) {
                            ZeusTransformUtils.startActivityForResult(fragment2, intent, this.f, "com.byted.broadcast.lite");
                        } else {
                            ZeusTransformUtils.startActivityForResult(this.f3651c, intent, this.f, "com.byted.broadcast.lite");
                        }
                    } catch (Exception unused) {
                        UIUtils.displayToastWithIcon(this.f3651c, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_camera, "string", "ttlive_core_photo_error_no_camera"));
                        Runnable runnable3 = this.d;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                } catch (Throwable unused2) {
                    Runnable runnable4 = this.d;
                    if (runnable4 != null) {
                        runnable4.run();
                    }
                }
            }

            public void b(String... strArr2) {
                d.a("android.permission.CAMERA", "click", (String) null, "cancel");
                Runnable runnable3 = this.d;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        }, new com.bytedance.android.livesdk.ad.b.e(runnable2) { // from class: com.bytedance.android.live.core.utils.d.4

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f3652a;

            {
                this.f3652a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
            }

            public void a() {
                Runnable runnable3 = this.f3652a;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        }, strArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r10 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r10 == null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri a(android.content.Context r9, java.lang.String r10) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            android.content.Context r9 = (android.content.Context) r9
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r10)
            r1 = 0
            if (r0 == 0) goto L12
            return r1
        L12:
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r5 = "_data= ?"
            r9 = 1
            java.lang.String[] r6 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r9 = 0
            r6[r9] = r10     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r10 = "_id"
            java.lang.String[] r4 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r7 = 0
            java.lang.String r8 = "com.byted.broadcast.lite"
            android.database.Cursor r10 = com.volcengine.zeus.transform.ZeusProviderTransform.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L59
            if (r0 == 0) goto L47
            java.lang.String r9 = r10.getString(r9)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L59
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L59
            long r2 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L59
            android.net.Uri r9 = android.content.ContentUris.withAppendedId(r0, r2)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L59
            if (r10 == 0) goto L46
            r10.close()
        L46:
            return r9
        L47:
            if (r10 == 0) goto L58
            goto L55
        L4a:
            r9 = move-exception
            goto L50
        L4c:
            r9 = move-exception
            goto L5b
        L4e:
            r9 = move-exception
            r10 = r1
        L50:
            r9.printStackTrace()     // Catch: java.lang.Throwable -> L59
            if (r10 == 0) goto L58
        L55:
            r10.close()
        L58:
            return r1
        L59:
            r9 = move-exception
            r1 = r10
        L5b:
            if (r1 == 0) goto L60
            r1.close()
        L60:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.d.a(android.content.Context, java.lang.String):android.net.Uri");
    }

    public static String a(Context context, Uri uri) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 29 && h.a() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_MIUI_STORAGE_LIMIT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            String b2 = b(context2, uri);
            if (TextUtils.isEmpty(b2)) {
                return null;
            }
            try {
                new FileInputStream(b2);
                return b2;
            } catch (FileNotFoundException unused) {
                Log.w("LiveSDK_AppUtil", "MIUI System FileNotFoundException.");
                return null;
            }
        }
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (StringUtils.isEmpty(scheme) || "file".equals(scheme)) {
            return uri.getPath();
        }
        if ("http".equals(scheme)) {
            return uri.toString();
        }
        if ("content".equals(scheme)) {
            File file = new File(a(context2), c(context2, uri));
            try {
                ParcelFileDescriptor openFileDescriptor = context2.getContentResolver().openFileDescriptor(uri, "r", null);
                if (openFileDescriptor == null) {
                    return null;
                }
                q.a(new FileInputStream(openFileDescriptor.getFileDescriptor()), file.getAbsolutePath());
                return file.getAbsolutePath();
            } catch (FileNotFoundException e) {
                Logger.e("LiveSDK_AppUtil", "bad uri" + uri.toString(), e);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r0 != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010d, code lost:
    
        if (r0 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010f, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011a, code lost:
    
        if (r0 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b8, code lost:
    
        if (r0 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ba, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c7, code lost:
    
        if (r0 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0060, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x006d, code lost:
    
        if (r0 != null) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(android.content.Context r14, android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.d.b(android.content.Context, android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r11 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        if (r11 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0039, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r11 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (r11 != null) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(android.content.Context r12, android.net.Uri r13) {
        /*
            java.lang.String r0 = ":"
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r1, r2)
            android.content.Context r12 = (android.content.Context) r12
            java.lang.String r1 = "_display_name"
            java.lang.String[] r9 = new java.lang.String[]{r1}
            java.lang.String r10 = ""
            r11 = 0
            android.content.ContentResolver r2 = r12.getContentResolver()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r8 = "com.byted.broadcast.lite"
            r3 = r13
            r4 = r9
            android.database.Cursor r11 = com.volcengine.zeus.transform.ZeusProviderTransform.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
            if (r2 == 0) goto L32
            int r2 = r11.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
            java.lang.String r10 = r11.getString(r2)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
        L32:
            if (r11 == 0) goto L37
            r11.close()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L46
        L37:
            if (r11 == 0) goto L49
        L39:
            r11.close()     // Catch: java.lang.Exception -> L3d
            goto L49
        L3d:
            goto L49
        L3f:
            r12 = move-exception
            if (r11 == 0) goto L45
            r11.close()     // Catch: java.lang.Exception -> L45
        L45:
            throw r12
        L46:
            if (r11 == 0) goto L49
            goto L39
        L49:
            boolean r2 = com.bytedance.common.utility.StringUtils.isEmpty(r10)
            if (r2 == 0) goto La4
            android.content.ContentResolver r2 = r12.getContentResolver()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            java.lang.String r5 = "_id= ?"
            java.lang.String r12 = r13.getLastPathSegment()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            int r13 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            r3 = 19
            r4 = 1
            if (r13 < r3) goto L72
            boolean r13 = com.bytedance.common.utility.StringUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            if (r13 != 0) goto L72
            boolean r13 = r12.contains(r0)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            if (r13 == 0) goto L72
            java.lang.String[] r12 = r12.split(r0)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            r12 = r12[r4]     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
        L72:
            java.lang.String[] r6 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            r13 = 0
            r6[r13] = r12     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            r7 = 0
            java.lang.String r8 = "com.byted.broadcast.lite"
            r4 = r9
            android.database.Cursor r11 = com.volcengine.zeus.transform.ZeusProviderTransform.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            boolean r12 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            if (r12 == 0) goto L8f
            int r12 = r11.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
            java.lang.String r10 = r11.getString(r12)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
        L8f:
            if (r11 == 0) goto L94
            r11.close()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> La1
        L94:
            if (r11 == 0) goto La4
        L96:
            r11.close()     // Catch: java.lang.Exception -> La4
            goto La4
        L9a:
            r12 = move-exception
            if (r11 == 0) goto La0
            r11.close()     // Catch: java.lang.Exception -> La0
        La0:
            throw r12
        La1:
            if (r11 == 0) goto La4
            goto L96
        La4:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.d.c(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static File b(Context context, String str) {
        File a2 = a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        File file = new File(a2, str);
        return (file.exists() || file.mkdir()) ? file : a2;
    }

    public static File a(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), true);
    }

    public static File a(Context context, boolean z) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b2 = (z && "mounted".equals(str) && c(context2)) ? b(context2) : null;
        if (b2 == null) {
            b2 = context2.getCacheDir();
        }
        if (b2 != null) {
            return b2;
        }
        String str2 = "/data/data/" + context2.getPackageName() + "/cache/";
        Log.w("LiveSDK_AppUtil", String.format("Can't define system cache directory! '%s' will be used.", str2));
        return new File(str2);
    }

    private static File b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageName()), "cache");
        if (!file.exists()) {
            if (!file.mkdirs()) {
                Log.w("LiveSDK_AppUtil", "Unable to create external cache directory");
                return null;
            }
            try {
                new File(file, ".nomedia").createNewFile();
            } catch (IOException unused) {
                Log.i("LiveSDK_AppUtil", "Can't create \".nomedia\" file in application external cache directory");
            }
        }
        return file;
    }

    private static boolean c(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static int a(Bitmap bitmap) {
        try {
            if (Build.VERSION.SDK_INT < 24) {
                return 0;
            }
            int attributeInt = new ExifInterface(new ByteArrayInputStream(b(bitmap))).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static byte[] b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void a(String str, String str2, String str3, String str4) {
        String str5;
        if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
            str5 = "system_position";
        } else if (str.equals("android.permission.READ_PHONE_STATE")) {
            str5 = NotificationCompat.CATEGORY_CALL;
        } else {
            str5 = (str.equals("android.permission.WRITE_EXTERNAL_STORAGE") || str.equals("android.permission.READ_EXTERNAL_STORAGE")) ? "save" : null;
        }
        if (TextUtils.isEmpty(str5)) {
        }
    }
}
