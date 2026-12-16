package com.bytedance.android.live.browser.jsbridge.i;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import org.json.JSONObject;

/* compiled from: UploadVideoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends e<JSONObject, a> {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f2772a;

    /* renamed from: b, reason: collision with root package name */
    private Fragment f2773b;

    /* renamed from: c, reason: collision with root package name */
    private ProgressDialog f2774c;
    private g d;

    static /* synthetic */ Disposable a(d dVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        dVar.f2772a = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public d(Fragment fragment) {
        this.f2773b = fragment;
    }

    public void a(final JSONObject jSONObject, final g gVar) throws Exception {
        this.d = gVar;
        int optInt = jSONObject.optInt("action_type", 0);
        if (optInt == 0) {
            f.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.d.1
                public void a(String... strArr) {
                    int optInt2 = jSONObject.optInt("duration_limit", 10);
                    Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                    intent.putExtra("android.intent.extra.durationLimit", optInt2);
                    intent.putExtra("android.intent.extra.videoQuality", 1);
                    if (d.this.f2773b != null) {
                        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.f2773b.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                            d.this.finishWithFailure();
                        } else {
                            ZeusTransformUtils.startActivityForResult(d.this.f2773b, intent, 9001, "com.byted.broadcast.lite");
                        }
                    }
                }

                public void b(String... strArr) {
                    UIUtils.displayToastWithIcon((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_camera, "string", "ttlive_core_photo_error_no_camera"));
                    d.this.finishWithFailure();
                }
            }, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"});
        } else if (optInt == 1) {
            f.a((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.d.2
                public void a(String... strArr) {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.setType("video/*");
                    if (d.this.f2773b != null) {
                        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.f2773b.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                            d.this.finishWithFailure();
                        } else {
                            ZeusTransformUtils.startActivityForResult(d.this.f2773b, intent, 9002, "com.byted.broadcast.lite");
                        }
                    }
                }

                public void b(String... strArr) {
                    UIUtils.displayToastWithIcon((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_close_popup_textpage, "drawable", "ttlive_close_popup_textpage"), ZeusTransformUtils.mapRes(R.string.ttlive_core_photo_error_no_camera, "string", "ttlive_core_photo_error_no_camera"));
                    d.this.finishWithFailure();
                }
            }, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
        }
    }

    public void onTerminate() {
        Disposable disposable = this.f2772a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f2773b = null;
        this.d = null;
    }

    public void a(int i, int i2, Intent intent) {
        String path;
        if (9001 == i || 9002 == i) {
            if (-1 != i2 || intent == null || intent.getData() == null) {
                if (-1 != i2) {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", "resultCode error: " + i2);
                    com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 1, jSONObject);
                }
                a();
                return;
            }
            Fragment fragment = this.f2773b;
            if (fragment == null) {
                return;
            }
            GeneratePluginActivity generatePluginActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (generatePluginActivity == null) {
                a();
                return;
            }
            Uri data = intent.getData();
            Logger.d("RecordVideoMethod", "onActivityResult: uri=" + data.toString());
            if (TextUtils.equals("content", data.getScheme())) {
                path = ax.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2773b.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), data);
            } else {
                path = intent.getData().getPath();
            }
            Logger.d("RecordVideoMethod", "onActivityResult: saveFile=" + path);
            if (TextUtils.isEmpty(path)) {
                JSONObject jSONObject2 = new JSONObject();
                com.bytedance.android.live.core.monitor.a.a(jSONObject2, "error_msg", "file name is empty");
                com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 3, jSONObject2);
                a();
                return;
            }
            final File file = new File(path);
            if (!file.exists()) {
                JSONObject jSONObject3 = new JSONObject();
                com.bytedance.android.live.core.monitor.a.a(jSONObject3, "error_msg", "file not exist");
                com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 5, jSONObject3);
                a();
                return;
            }
            this.f2774c = ProgressDialog.show(generatePluginActivity, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_live_record_uploading_title, "string", "ttlive_webview_live_record_uploading_title")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_webview_live_record_uploading, "string", "ttlive_webview_live_record_uploading")), true, false);
            if (!file.exists()) {
                JSONObject jSONObject4 = new JSONObject();
                com.bytedance.android.live.core.monitor.a.a(jSONObject4, "error_msg", "file not exist");
                com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 7, jSONObject4);
                a();
                return;
            }
            f.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f2773b.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.i.d.3
                public void a(String... strArr) {
                    d.this.a(file);
                }

                public void b(String... strArr) {
                    Logger.d("RecordVideoMethod", "onPermissionDenied: ");
                    JSONObject jSONObject5 = new JSONObject();
                    com.bytedance.android.live.core.monitor.a.a(jSONObject5, "error_msg", "no permission");
                    com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 11, jSONObject5);
                }
            }, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        TypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
        final String absolutePath = file.getAbsolutePath();
        ((UploadApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(UploadApi.class), UploadApi.class, "com.byted.broadcast.lite")).upload(multipartTypedOutput).compose(j.a()).subscribe(new SingleObserver<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>>() { // from class: com.bytedance.android.live.browser.jsbridge.i.d.4
            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                d.a(d.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
                d.this.a((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite"), absolutePath);
            }

            public void onError(Throwable th) {
                Context context;
                if (d.this.f2773b != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.f2773b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    o.a(context, th);
                }
                JSONObject jSONObject = new JSONObject();
                com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.toString());
                com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 21, jSONObject);
                d.this.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.j jVar, String str) {
        ProgressDialog progressDialog = this.f2774c;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f2774c = null;
        }
        try {
            a aVar = new a(1, jVar.a(), com.bytedance.android.live.browser.offline.c.f2473a.b(str));
            g gVar = this.d;
            if (gVar != null) {
                gVar.a("H5_uploadVideoStatus", aVar);
            }
            finishWithResult(aVar);
        } catch (Exception e) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", e.toString());
            com.bytedance.android.live.core.monitor.f.a("ttlive_upload_video_error", 31, jSONObject);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        ProgressDialog progressDialog = this.f2774c;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f2774c = null;
        }
        finishWithFailure();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadVideoMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("code")
        int f2785a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("uri")
        String f2786b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("url")
        String f2787c;

        private a(int i, String str, String str2) {
            this.f2785a = i;
            this.f2786b = str;
            this.f2787c = str2;
        }
    }
}
