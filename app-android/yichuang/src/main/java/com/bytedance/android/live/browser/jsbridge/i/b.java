package com.bytedance.android.live.browser.jsbridge.i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.d;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;

/* compiled from: UploadPhotoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends e<a, C0089b> implements d.b {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.room.d f2749a;

    /* renamed from: b, reason: collision with root package name */
    private Fragment f2750b;

    /* renamed from: c, reason: collision with root package name */
    private Disposable f2751c;
    private int d;

    public /* synthetic */ void b() {
        d.b.-CC.$default$b(this);
    }

    static /* synthetic */ Disposable a(b bVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        bVar.f2751c = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public b(Fragment fragment) {
        this.f2750b = fragment;
    }

    public void a(a aVar, g gVar) throws Exception {
        this.d = aVar.e > 0 ? aVar.e : ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        com.bytedance.android.live.room.d createImagePicker = ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).createImagePicker((Activity) null, this.f2750b, "upload_photo_method", aVar.f2755a, aVar.f2756b, aVar.f2757c, aVar.d, this, (IEntranceContext) null);
        this.f2749a = createImagePicker;
        createImagePicker.c();
    }

    public void onTerminate() {
        Disposable disposable = this.f2751c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f2750b = null;
        this.f2749a.b();
    }

    public void a(final String str, String str2) {
        this.f2749a.a();
        File file = new File(str);
        if (!file.exists()) {
            c();
        } else {
            if (file.length() >= this.d) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_photo_picker_maxsize, "string", "ttlive_live_photo_picker_maxsize"), Integer.valueOf((this.d / 1024) / 1024)));
                return;
            }
            TypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
            ((UploadApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(UploadApi.class), UploadApi.class, "com.byted.broadcast.lite")).upload(multipartTypedOutput).compose(j.a()).subscribe(new SingleObserver<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j>>() { // from class: com.bytedance.android.live.browser.jsbridge.i.b.1
                public /* synthetic */ void onSuccess(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public void onSubscribe(Disposable disposable) {
                    b.a(b.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.user.j> dVar) {
                    ((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite")).a(str);
                    b.this.a((com.bytedance.android.live.base.model.user.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.user.j.class, "com.byted.broadcast.lite"), str);
                }

                public void onError(Throwable th) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.f2750b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context != null) {
                        o.a(context, th);
                    }
                    b.this.c();
                }
            });
        }
    }

    public void a() {
        c();
    }

    public void a(int i, int i2, Intent intent) {
        com.bytedance.android.live.room.d dVar = this.f2749a;
        if (dVar != null) {
            dVar.a(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.bytedance.android.live.room.d dVar = this.f2749a;
        if (dVar != null) {
            dVar.b();
            this.f2749a = null;
        }
        finishWithFailure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.j jVar, String str) {
        com.bytedance.android.live.room.d dVar = this.f2749a;
        if (dVar != null) {
            dVar.b();
            this.f2749a = null;
        }
        finishWithResult(new C0089b(jVar.a(), com.bytedance.android.live.browser.offline.c.f2473a.b(str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadPhotoMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("aspect_x")
        int f2755a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("aspect_y")
        int f2756b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("min_width")
        int f2757c;

        @SerializedName("min_height")
        int d;

        @SerializedName("max_size")
        int e;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadPhotoMethod.java */
    /* renamed from: com.bytedance.android.live.browser.jsbridge.i.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0089b {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("uri")
        String f2758a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("url")
        String f2759b;

        private C0089b(String str, String str2) {
            this.f2758a = str;
            this.f2759b = str2;
        }
    }
}
