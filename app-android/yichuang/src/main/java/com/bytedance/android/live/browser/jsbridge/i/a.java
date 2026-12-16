package com.bytedance.android.live.browser.jsbridge.i;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.util.Response;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.i.a;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EncryptedUploadMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends e<JSONObject, b> {

    /* renamed from: b, reason: collision with root package name */
    private Disposable f2714b;

    /* renamed from: c, reason: collision with root package name */
    private Fragment f2715c;
    private ProgressDialog d;
    private g e;
    private String f;
    private int i;
    private int j;
    private String k;
    private boolean l;
    private JSONObject m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private int g = 0;
    private String h = "upload_photo";
    private Uri r = null;

    /* renamed from: a, reason: collision with root package name */
    private final String f2713a = Environment.getExternalStorageDirectory().getPath() + "/DCIM/Camera";

    static /* synthetic */ Disposable a(a aVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        aVar.f2714b = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public a(Fragment fragment) {
        this.q = false;
        this.f2715c = fragment;
        if (Build.VERSION.SDK_INT == 29) {
            this.q = !Environment.isExternalStorageLegacy();
        } else if (Build.VERSION.SDK_INT > 29) {
            this.q = true;
        }
        try {
            com.bytedance.android.live.browser.offline.c.f2473a.a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getCacheDir().getCanonicalPath());
        } catch (IOException unused) {
        }
    }

    public void a(JSONObject jSONObject, final g gVar) throws Exception {
        this.e = gVar;
        String optString = jSONObject.optString("type");
        final JSONObject jSONObject2 = jSONObject.getJSONObject("args");
        if (jSONObject2 == null) {
            finishWithResult(new b(1, 4, "参数为空", new C0088a()));
            return;
        }
        int optInt = jSONObject2.optInt("action_type", 0);
        this.l = jSONObject2.optInt("disable_edit", 0) != 1;
        this.k = jSONObject2.optString("url");
        this.m = new JSONObject();
        int i = -1;
        if (jSONObject2.getJSONObject("params") != null) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("params");
            this.m = jSONObject3;
            i = jSONObject3.optInt("encrypt", -1);
        }
        if (TextUtils.isEmpty(this.k) || (!this.k.startsWith("https") && i == 1)) {
            finishWithResult(new b(1, 5, "加密情况下必须是https请求", new C0088a()));
            return;
        }
        if (TextUtils.equals("video", optString) && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            if (optInt == 0) {
                f.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.1
                    public void a(String... strArr) {
                        int optInt2 = jSONObject2.optInt("duration_limit", 10000) / 1000;
                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                        intent.putExtra("android.intent.extra.durationLimit", optInt2);
                        intent.putExtra("android.intent.extra.videoQuality", 1);
                        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                            a.this.finishWithFailure();
                        } else {
                            ZeusTransformUtils.startActivityForResult(a.this.f2715c, intent, 9001, "com.byted.broadcast.lite");
                        }
                    }

                    public void b(String... strArr) {
                        UIUtils.displayToastWithIcon((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_camera, "string", "ttlive_core_photo_error_no_camera"));
                        a.this.finishWithFailure();
                    }
                }, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"});
                return;
            } else {
                if (optInt == 1) {
                    f.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.3
                        public void a(String... strArr) {
                            Intent intent = new Intent("android.intent.action.GET_CONTENT");
                            if (jSONObject2.optInt("duration_limit", -1) != -1) {
                                a.this.finishWithResult(new b(1, 1, "本地视频不支持duration_limit参数", new C0088a()));
                            } else {
                                intent.setType("video/*");
                                if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                                    a.this.finishWithFailure();
                                } else {
                                    ZeusTransformUtils.startActivityForResult(a.this.f2715c, intent, 9002, "com.byted.broadcast.lite");
                                }
                            }
                        }

                        public void b(String... strArr) {
                            UIUtils.displayToastWithIcon((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_camera, "string", "ttlive_core_photo_error_no_camera"));
                            a.this.finishWithFailure();
                        }
                    }, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals("picture", optString)) {
            this.f = String.valueOf(System.currentTimeMillis());
            this.j = jSONObject2.optInt("min_width");
            this.i = jSONObject2.optInt("min_height");
            this.n = jSONObject2.optInt("aspect_x", 1);
            this.o = jSONObject2.optInt("aspect_y", 1);
            this.p = jSONObject2.optInt("max_length");
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (optInt == 0) {
                com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2715c, 40004, this.f2713a, h());
            } else if (optInt == 1) {
                com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2715c, 40003);
            }
        }
    }

    public void onTerminate() {
        Disposable disposable = this.f2714b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f2715c = null;
        this.e = null;
    }

    public void a(int i, int i2, Intent intent) {
        String path;
        if (9001 == i || 9002 == i) {
            if (-1 != i2) {
                finishWithResult(new b(1, 2, "取消操作", new C0088a()));
                return;
            }
            if (intent == null || intent.getData() == null) {
                b();
                return;
            }
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity == null) {
                b();
                return;
            }
            Uri data = intent.getData();
            Logger.d("EncryptedUploadMethod", "onActivityResult: uri=" + data.toString());
            if (TextUtils.equals("content", data.getScheme())) {
                path = ax.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), data);
            } else {
                path = intent.getData().getPath();
            }
            Logger.d("EncryptedUploadMethod", "onActivityResult: saveFile=" + path);
            if (TextUtils.isEmpty(path)) {
                b();
                return;
            }
            final File file = new File(path);
            if (!file.exists()) {
                b();
                return;
            }
            this.d = ProgressDialog.show(generatePluginActivity, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_live_record_uploading_title, "string", "ttlive_webview_live_record_uploading_title")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_live_record_uploading, "string", "ttlive_webview_live_record_uploading")), true, false);
            if (!file.exists()) {
                b();
                return;
            } else {
                f.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.4
                    public void a(String... strArr) {
                        a.this.a(file);
                    }

                    public void b(String... strArr) {
                        Logger.d("EncryptedUploadMethod", "onPermissionDenied: ");
                    }
                }, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                return;
            }
        }
        if (i != 40003) {
            if (i == 40004) {
                if (-1 != i2) {
                    finishWithResult(new b(1, 2, "取消操作", new C0088a()));
                    return;
                } else {
                    if (this.l) {
                        try {
                            a(c(), true);
                            return;
                        } catch (Exception e) {
                            j.b().a(6, e.getStackTrace());
                            return;
                        }
                    }
                    a(d());
                    return;
                }
            }
            if (i == 40002) {
                if (-1 != i2) {
                    finishWithResult(new b(1, 2, "取消操作", new C0088a()));
                    return;
                }
                final GeneratePluginActivity generatePluginActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (generatePluginActivity2 == null) {
                    j();
                    return;
                } else {
                    Single.fromCallable(new Callable() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$miC5aUcmJqFBRd7aNp0TwleqW-s
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            File b2;
                            b2 = a.this.b(generatePluginActivity2);
                            return b2;
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<File>(this, generatePluginActivity2) { // from class: com.bytedance.android.live.browser.jsbridge.i.a.5

                        /* renamed from: a, reason: collision with root package name */
                        final /* synthetic */ Activity f2727a;

                        /* renamed from: b, reason: collision with root package name */
                        final /* synthetic */ a f2728b;

                        {
                            Activity activity = (Activity) ZeusTransformUtils.wrapperContextForParams(generatePluginActivity2, Activity.class, "com.byted.broadcast.lite");
                            this.f2728b = this;
                            this.f2727a = ZeusTransformUtils.wrapperContext2Activity(activity, "com.byted.broadcast.lite");
                        }

                        public /* synthetic */ void onSuccess(Object obj) {
                            a((File) ZeusTransformUtils.preCheckCast(obj, File.class, "com.byted.broadcast.lite"));
                        }

                        public void onSubscribe(Disposable disposable) {
                            a.a(this.f2728b, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                        }

                        public void a(File file2) {
                            if (file2.exists()) {
                                if (!this.f2728b.a(file2.getAbsolutePath(), this.f2728b.j, this.f2728b.i)) {
                                    com.bytedance.android.live.core.utils.d.a(this.f2727a, this.f2728b.f2715c, 40003);
                                    return;
                                } else {
                                    this.f2728b.b(file2.getAbsolutePath());
                                    return;
                                }
                            }
                            UIUtils.displayToastWithIcon(this.f2727a, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                            this.f2728b.j();
                        }

                        public void onError(Throwable th) {
                            UIUtils.displayToastWithIcon(this.f2727a, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
                            this.f2728b.j();
                        }
                    });
                    return;
                }
            }
            return;
        }
        if (-1 != i2) {
            finishWithResult(new b(1, 2, "取消操作", new C0088a()));
            return;
        }
        if (intent == null || intent.getData() == null) {
            j();
            return;
        }
        GeneratePluginActivity generatePluginActivity3 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (generatePluginActivity3 == null) {
            j();
            return;
        }
        Uri data2 = intent.getData();
        String a2 = com.bytedance.android.live.core.utils.d.a((Context) generatePluginActivity3, data2);
        if (StringUtils.isEmpty(a2)) {
            UIUtils.displayToastWithIcon(generatePluginActivity3, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
            j();
            return;
        }
        File file2 = new File(a2);
        if (!file2.exists()) {
            UIUtils.displayToastWithIcon(generatePluginActivity3, ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_photo_error_no_photo, "string", "ttlive_photo_error_no_photo"));
            j();
        } else if (this.l) {
            a(data2, false);
        } else {
            a(file2.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ File b(Activity activity) throws Exception {
        return a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:38:0x0074
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    private java.io.File a(android.app.Activity r8) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.i.a.a(android.app.Activity):java.io.File");
    }

    private void a(String str) {
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (generatePluginActivity == null) {
            j();
        } else if (!a(str, this.j, this.i)) {
            com.bytedance.android.live.core.utils.d.a(generatePluginActivity, this.f2715c, 40003);
        } else {
            b(str);
        }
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
        intent.putExtra("aspectX", this.n);
        intent.putExtra("aspectY", this.o);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        Uri e2 = e();
        if (e2 != null) {
            this.r = e2;
            intent.putExtra("output", e2);
        }
        try {
            Fragment fragment = this.f2715c;
            if (fragment != null) {
                ZeusTransformUtils.startActivityForResult(fragment, intent, 40002, "com.byted.broadcast.lite");
            }
        } catch (Exception unused2) {
            UIUtils.displayToast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_picture_cannot_find_crop_app, "string", "ttlive_picture_cannot_find_crop_app"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EncryptedUploadMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> f2741a;

        /* renamed from: b, reason: collision with root package name */
        public String f2742b;

        public c(String str, com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
            this.f2741a = dVar;
            this.f2742b = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        final String absolutePath = file.getAbsolutePath();
        Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$ByZfTPXrJE8znRM-IOVVbAUrKzs
            public final void subscribe(ObservableEmitter observableEmitter) {
                a.this.a(absolutePath, observableEmitter);
            }
        }).flatMap(new AnonymousClass9(file)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<c>() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.6
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"));
            }

            public void a(c cVar) throws Exception {
                a.this.a((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(cVar.f2741a.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite"), absolutePath, cVar.f2742b);
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.7
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                Context context;
                if (a.this.f2715c != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f2715c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    o.a(context, th);
                }
                a.this.b();
            }
        }, new Action() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.8
            public void run() throws Exception {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        String str2 = null;
        try {
            str2 = "";
            if (BitmapUtils.saveBitmapToSD(e(str), this.f2713a, "firstFrame.temp")) {
                str2 = this.f2713a + File.separator + "firstFrame.temp";
            }
        } catch (Exception unused) {
        }
        observableEmitter2.onNext(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EncryptedUploadMethod.java */
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i.a$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass9 implements Function<String, ObservableSource<c>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f2733a;

        AnonymousClass9(File file) {
            this.f2733a = file;
        }

        public /* synthetic */ Object apply(Object obj) throws Exception {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public ObservableSource<c> a(final String str) throws Exception {
            final File file = this.f2733a;
            return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$9$AVSoEYKWokXv36q5h8l20tzs1kA
                public final void subscribe(ObservableEmitter observableEmitter) {
                    a.AnonymousClass9.this.a(file, str, observableEmitter);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(File file, String str, ObservableEmitter observableEmitter) throws Exception {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            a aVar = a.this;
            observableEmitter2.onNext(new c(str, aVar.b(aVar.k, file, a.this.m)));
        }
    }

    private void a() {
        ProgressDialog progressDialog = this.d;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.d.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.j jVar, String str, String str2) {
        a();
        try {
            C0088a c0088a = new C0088a();
            c0088a.f2735a = jVar.a();
            c0088a.f2736b = com.bytedance.android.live.browser.offline.c.f2473a.b(str);
            c0088a.f2737c = com.bytedance.android.live.browser.offline.c.f2473a.b(str2);
            b bVar = new b(1, 0, "成功", c0088a);
            this.e.a("H5_uploadVideoStatus", bVar);
            finishWithResult(bVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a();
        finishWithResult(new b(1, 1, "失败", new C0088a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EncryptedUploadMethod.java */
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0088a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("uri")
        String f2735a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("local_url")
        String f2736b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("local_img")
        String f2737c;

        C0088a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EncryptedUploadMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        int f2738a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName(NotificationCompat.CATEGORY_STATUS)
        int f2739b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("status_msg")
        String f2740c;

        @SerializedName("data")
        C0088a d;

        private b(int i, int i2, String str, C0088a c0088a) {
            this.f2738a = i;
            this.f2739b = i2;
            this.f2740c = str;
            this.d = c0088a;
        }
    }

    private Uri c() {
        File file = new File(d());
        if (!file.exists()) {
            try {
                File file2 = new File(this.f2713a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                j.b().a(6, e.getStackTrace());
            }
        }
        return TTLiveFileProvider.getUri((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getPackageName() + TTLiveFileProvider.NAME, file);
    }

    private String d() {
        return this.f2713a + "/" + h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        final File file = new File(str);
        if (!file.exists()) {
            j();
            return;
        }
        if (this.d == null) {
            ProgressDialog progressDialog = new ProgressDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.d = progressDialog;
            progressDialog.setMessage(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_uploading, "string", "ttlive_live_uploading")));
            this.d.setCancelable(false);
        }
        if (!this.d.isShowing()) {
            this.d.show();
        }
        Single.just(this.k).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$h_booDz30VaiwKX9OCpGJuBStqA
            public final Object apply(Object obj) {
                com.bytedance.android.live.network.response.d a2;
                a2 = a.this.a(file, (String) obj);
                return a2;
            }
        }).zipWith(Single.just(str).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$shWUHFTEuWqucsxSiBmdBubtnvY
            public final Object apply(Object obj) {
                Response f;
                f = a.this.f((String) obj);
                return f;
            }
        }), new BiFunction() { // from class: com.bytedance.android.live.browser.jsbridge.i.-$$Lambda$a$YvuntdvoqHwCd5HK8pR3I3XTQ8Y
            public final Object apply(Object obj, Object obj2) {
                com.bytedance.android.live.network.response.d a2;
                a2 = a.a((com.bytedance.android.live.network.response.d) obj, (Response) obj2);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>>() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.10
            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                a.a(a.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
                a.this.a((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite"), dVar.data == null ? "" : ((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite")).b());
            }

            public void onError(Throwable th) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f2715c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context != null) {
                    o.a(context, th);
                }
                if (file.length() > 0 || a.this.g >= 10) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_photo_upload_failed, "string", "ttlive_photo_upload_failed"));
                    a.this.j();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.bytedance.android.live.network.response.d a(File file, String str) throws Exception {
        return a(str, file, this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Response f(String str) throws Exception {
        return com.bytedance.android.annie.util.f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.live.network.response.d a(com.bytedance.android.live.network.response.d dVar, Response response) throws Exception {
        if (response.getIsSucceed()) {
            ((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite")).a(response.getMessage());
            return dVar;
        }
        throw new IOException(response.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public boolean a(String str, int i, int i2) {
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
            if (options.outWidth * options.outHeight > 20971520) {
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

    private Uri e() {
        if (!this.q) {
            return d(f());
        }
        return c(f());
    }

    private Uri c(String str) {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str);
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2715c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (generatePluginActivity == null) {
            return null;
        }
        return ZeusProviderTransform.insert(generatePluginActivity.getContentResolver(), uri, contentValues, "com.byted.broadcast.lite");
    }

    private String f() {
        return this.h + "_" + this.f + "crop";
    }

    private String g() {
        return this.f2713a + "/" + this.h + "_" + this.f + "_compress";
    }

    private String h() {
        return i() + ".jpeg";
    }

    private String i() {
        return this.h + "_" + this.f;
    }

    private Uri d(String str) {
        if (str == null) {
            str = "";
        }
        File file = new File(this.f2713a + "/" + str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.f2713a);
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
    public void j() {
        a();
        finishWithResult(new b(1, 1, "失败", new C0088a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.j jVar, String str) {
        a();
        C0088a c0088a = new C0088a();
        c0088a.f2735a = jVar == null ? null : jVar.a();
        c0088a.f2737c = com.bytedance.android.live.browser.offline.c.f2473a.b(str);
        finishWithResult(new b(1, 0, "成功", c0088a));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> a(java.lang.String r6, java.io.File r7, org.json.JSONObject r8) throws java.lang.Exception {
        /*
            r5 = this;
            int r0 = r5.p
            if (r0 <= 0) goto L7a
            long r0 = r7.length()
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 / r2
            int r2 = r5.p
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L7a
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 80
            java.lang.String r7 = r7.getAbsolutePath()
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r7)
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
            r7.compress(r2, r1, r0)
        L26:
            r2 = 10
            if (r1 <= r2) goto L3f
            int r2 = r0.size()
            int r2 = r2 / 1024
            int r3 = r5.p
            if (r2 <= r3) goto L3f
            r0.reset()
            int r1 = r1 + (-10)
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
            r7.compress(r2, r1, r0)
            goto L26
        L3f:
            java.io.File r7 = new java.io.File
            java.lang.String r1 = r5.g()
            r7.<init>(r1)
            r1 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
            r2.write(r0)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
            r2.flush()
            r2.close()
            goto L7a
        L5c:
            r6 = move-exception
            r1 = r2
            goto L71
        L5f:
            r0 = move-exception
            r1 = r2
            goto L65
        L62:
            r6 = move-exception
            goto L71
        L64:
            r0 = move-exception
        L65:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L7a
            r1.flush()
            r1.close()
            goto L7a
        L71:
            if (r1 == 0) goto L79
            r1.flush()
            r1.close()
        L79:
            throw r6
        L7a:
            com.bytedance.android.live.network.response.d r6 = r5.b(r6, r7, r8)
            java.lang.Object r8 = r6.data
            if (r8 == 0) goto L95
            java.lang.Object r8 = r6.data
            java.lang.Class<com.bytedance.android.live.base.model.user.j> r0 = com.bytedance.android.live.base.model.user.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r1)
            com.bytedance.android.live.base.model.user.j r8 = (com.bytedance.android.live.base.model.user.j) r8
            java.lang.String r7 = r7.getAbsolutePath()
            r8.a(r7)
        L95:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.i.a.a(java.lang.String, java.io.File, org.json.JSONObject):com.bytedance.android.live.network.response.d");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.bytedance.android.live.browser.jsbridge.i.a$2] */
    public com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> b(String str, File file, JSONObject jSONObject) throws Exception {
        IHostNetwork iHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), IHostNetwork.class, "com.byted.broadcast.lite");
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                buildUpon.appendQueryParameter(str2, String.valueOf(jSONObject.opt(str2)));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            multipartTypedOutput.writeTo(byteArrayOutputStream);
        } catch (IOException e) {
            Logger.e("EncryptedUploadMethod", "uploadFile", e);
        }
        String uri = buildUpon.build().toString();
        com.bytedance.android.live.core.b.a.b("EncryptedUploadMethod", uri);
        String str3 = new String(((HttpResponse) ZeusTransformUtils.preCheckCast(iHostNetwork.uploadFile(-1, uri, new ArrayList(1), multipartTypedOutput.mimeType(), byteArrayOutputStream.toByteArray(), multipartTypedOutput.length(), multipartTypedOutput.md5Stub()).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody());
        com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str3, new TypeToken<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>>() { // from class: com.bytedance.android.live.browser.jsbridge.i.a.2
        }.getType()), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
        if (dVar == null) {
            return new com.bytedance.android.live.network.response.d<>();
        }
        try {
            if (dVar.statusCode != 0) {
                dVar.error = (RequestError) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new JSONObject(str3).getJSONObject("data").toString(), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
            }
        } catch (JSONException e2) {
            Logger.e("EncryptedUploadMethod", "uploadFile", e2);
        }
        return dVar;
    }

    private Bitmap e(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime();
    }
}
