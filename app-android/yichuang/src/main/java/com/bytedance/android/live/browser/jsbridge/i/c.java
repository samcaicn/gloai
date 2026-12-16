package com.bytedance.android.live.browser.jsbridge.i;

import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: UploadPhotoV2Method.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends e<a, b> {

    /* renamed from: a, reason: collision with root package name */
    private Fragment f2760a;
    private String d;
    private Disposable e;
    private ProgressDialog f;
    private a g;

    /* renamed from: c, reason: collision with root package name */
    private String f2762c = "upload_photo";
    private int h = 0;

    /* renamed from: b, reason: collision with root package name */
    private String f2761b = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera";

    static /* synthetic */ Disposable a(c cVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        cVar.e = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public c(Fragment fragment) {
        this.f2760a = fragment;
    }

    public void a(a aVar, g gVar) throws Exception {
        this.g = aVar;
        this.d = String.valueOf(System.currentTimeMillis());
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (aVar.f == 0) {
            com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2760a, 40004, this.f2761b, e());
        } else if (aVar.f == 1) {
            com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2760a, 40003);
        }
    }

    public void onTerminate() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f2760a = null;
        a();
    }

    private void a() {
        ProgressDialog progressDialog = this.f;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f.dismiss();
    }

    public void a(int i, int i2, Intent intent) {
        if (i == 40003) {
            if (i2 != -1 || intent == null || intent.getData() == null) {
                g();
                return;
            }
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity == null) {
                g();
                return;
            }
            Uri data = intent.getData();
            String a2 = com.bytedance.android.live.core.utils.d.a((Context) generatePluginActivity, data);
            if (StringUtils.isEmpty(a2)) {
                UIUtils.displayToastWithIcon(generatePluginActivity, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                g();
                return;
            } else if (!new File(a2).exists()) {
                UIUtils.displayToastWithIcon(generatePluginActivity, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                g();
                return;
            } else {
                if ("file".equals(data.getScheme())) {
                    data = com.bytedance.android.live.core.utils.d.a((Context) generatePluginActivity, a2);
                }
                a(data, false);
                return;
            }
        }
        if (i == 40004) {
            if (i2 != -1) {
                return;
            }
            try {
                a(b(), true);
                return;
            } catch (Exception e) {
                j.b().a(6, e.getStackTrace());
                return;
            }
        }
        if (i == 40002) {
            if (i2 != -1) {
                g();
                return;
            }
            GeneratePluginActivity generatePluginActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity2 == null) {
                g();
                return;
            }
            File file = new File(this.f2761b + "/" + d());
            if (file.exists()) {
                if (!a(file.getAbsolutePath(), this.g.f2768c, this.g.d)) {
                    com.bytedance.android.live.core.utils.d.a(generatePluginActivity2, this.f2760a, 40003);
                    return;
                } else {
                    a(file.getAbsolutePath());
                    return;
                }
            }
            UIUtils.displayToastWithIcon(generatePluginActivity2, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
            g();
        }
    }

    private Uri b() {
        File file = new File(this.f2761b + "/" + e());
        if (!file.exists()) {
            try {
                File file2 = new File(this.f2761b);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                j.b().a(6, e.getStackTrace());
            }
        }
        return TTLiveFileProvider.getUri((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getPackageName() + TTLiveFileProvider.NAME, file);
    }

    private void a(final String str) {
        final File file = new File(str);
        if (!file.exists()) {
            g();
            return;
        }
        if (file.length() >= this.g.e) {
            au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_photo_picker_maxsize, "string", "ttlive_live_photo_picker_maxsize"), Integer.valueOf((this.g.e / 1024) / 1024)));
            return;
        }
        if (this.f == null) {
            ProgressDialog progressDialog = new ProgressDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.f = progressDialog;
            progressDialog.setMessage(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_uploading_live_cover, "string", "ttlive_live_uploading_live_cover")));
            this.f.setCancelable(false);
        }
        if (!this.f.isShowing()) {
            this.f.show();
        }
        TypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
        ((com.bytedance.android.livesdk.utils.c.d) ZeusTransformUtils.preCheckCast(((UploadApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(UploadApi.class), UploadApi.class, "com.byted.broadcast.lite")).upload(multipartTypedOutput).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.livesdk.utils.c.e.a()), com.bytedance.android.livesdk.utils.c.d.class, "com.byted.broadcast.lite")).a(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$c$UnCHGYpfatFJQGiUhpUfb-49vvc
            public final Object apply(Object obj) {
                org.a.b a2;
                a2 = c.this.a(file, (Flowable) obj);
                return a2;
            }
        }).subscribe(new SingleObserver<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>>() { // from class: com.bytedance.android.live.browser.jsbridge.i.c.1
            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                c.a(c.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
                ((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite")).a(str);
                c.this.a((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite"), str);
            }

            public void onError(Throwable th) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.f2760a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    o.a(context, th);
                }
                if (file.length() > 0 || c.this.h >= 10) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_photo_upload_failed, "string", "ttlive_photo_upload_failed"));
                    c.this.g();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ org.a.b a(final File file, Flowable flowable) throws Exception {
        return flowable.flatMap(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$c$2U4ouyn0GsbuRrSYadRZZJF4JNU
            public final Object apply(Object obj) {
                org.a.b a2;
                a2 = c.this.a(file, (Throwable) obj);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ org.a.b a(File file, Throwable th) throws Exception {
        if (file.length() <= 0 && this.h <= 10) {
            Flowable.timer(500L, TimeUnit.MILLISECONDS);
        }
        return Flowable.error(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private boolean a(String str, int i, int i2) {
        FileInputStream fileInputStream;
        BitmapFactory.Options options;
        int i3;
        ?? r1 = 0;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (IOException unused) {
        }
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(fileInputStream, null, options);
            i3 = options.outWidth;
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            r1 = fileInputStream2;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
                r1 = fileInputStream2;
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            r1 = fileInputStream;
            if (r1 != 0) {
                try {
                    r1.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (i <= i3 && i2 <= options.outHeight) {
            if (options.outWidth * options.outHeight > 16777216) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_large, "string", "ttlive_picture_too_large"));
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
                return false;
            }
            fileInputStream.close();
            r1 = i3;
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_small, "string", "ttlive_picture_too_small"));
        try {
            fileInputStream.close();
        } catch (IOException unused4) {
        }
        return false;
    }

    private void a(Uri uri, boolean z) {
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        if (!z) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (Build.VERSION.SDK_INT >= 19 && !StringUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(":")) {
                    lastPathSegment = lastPathSegment.split(":")[1];
                }
                try {
                    uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(lastPathSegment));
                } catch (NumberFormatException unused) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("scale", true);
        intent.putExtra("aspectX", this.g.f2766a);
        intent.putExtra("aspectY", this.g.f2767b);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        Uri c2 = c();
        if (c2 != null) {
            intent.putExtra("output", c2);
        }
        try {
            Fragment fragment = this.f2760a;
            if (fragment != null) {
                ZeusTransformUtils.startActivityForResult(fragment, intent, 40002, "com.byted.broadcast.lite");
            }
        } catch (Exception unused2) {
            UIUtils.displayToast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2760a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_picture_cannot_find_crop_app, "string", "ttlive_picture_cannot_find_crop_app"));
        }
    }

    private Uri c() {
        return b(d());
    }

    private String d() {
        return this.f2762c + "_" + this.d + "crop";
    }

    private String e() {
        return f() + ".temp";
    }

    private String f() {
        return this.f2762c + "_" + this.d;
    }

    private Uri b(String str) {
        if (str == null) {
            str = "";
        }
        File file = new File(this.f2761b + "/" + str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.f2761b);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a();
        finishWithFailure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.j jVar, String str) {
        a();
        finishWithResult(new b(jVar.a(), com.bytedance.android.live.browser.offline.c.f2473a.b(str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadPhotoV2Method.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("aspect_x")
        int f2766a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("aspect_y")
        int f2767b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("min_width")
        int f2768c;

        @SerializedName("min_height")
        int d;

        @SerializedName("max_size")
        int e;

        @SerializedName("action_type")
        int f;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadPhotoV2Method.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("uri")
        String f2769a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("url")
        String f2770b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("image_data")
        String f2771c;

        private b(String str, String str2) {
            this.f2769a = str;
            this.f2770b = str2;
        }
    }
}
