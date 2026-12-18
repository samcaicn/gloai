package com.bytedance.android.livesdk.broadcast;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.f;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.d;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.broadcast.api.OpenRoomRetrofitApi;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingModel;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingsContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleObserver;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CoverPickerActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\nH\u0014J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/CoverPickerActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "mImagePicker", "Lcom/bytedance/android/live/room/IImagePicker;", "mSubscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "mUploadingOriginDate", "", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onUploadAvatarFail", "e", "", "onUploadAvatarSuccess", "avatarUri", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CoverPickerActivity extends AppCompatActivity {
    public static final a a = new a(null);
    private d b;
    private final CompositeDisposable c = new CompositeDisposable();
    private String d;

    public static final /* synthetic */ d a(CoverPickerActivity coverPickerActivity) {
        return ((CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite")).b;
    }

    public static final /* synthetic */ void a(CoverPickerActivity coverPickerActivity, f fVar) {
        ((CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite")).a(fVar);
    }

    public static final /* synthetic */ void a(CoverPickerActivity coverPickerActivity, String str) {
        ((CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite")).d = str;
    }

    public static final /* synthetic */ void a(CoverPickerActivity coverPickerActivity, Throwable th) {
        ((CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite")).a(th);
    }

    public static final /* synthetic */ CompositeDisposable b(CoverPickerActivity coverPickerActivity) {
        return ((CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite")).c;
    }

    public void onCreate(Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        super.onCreate(savedInstanceState);
        setContentView((View) ZeusTransformUtils.preCheckCast(new FrameLayout((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite"));
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ZeusTransformUtils.preCheckCast(e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_TOB_GAME_PCIKER;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_TOB_GAME_PCIKER");
        d createImagePicker = iLiveSDKService.createImagePicker(activity, null, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"), 1, 1, 750, 750, (d.b) ZeusTransformUtils.preCheckCast(new b(this), d.b.class, "com.byted.broadcast.lite"), null);
        this.b = createImagePicker;
        if (createImagePicker != null) {
            createImagePicker.c();
        }
    }

    /* compiled from: CoverPickerActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/broadcast/CoverPickerActivity$onCreate$1", "Lcom/bytedance/android/live/room/IImagePicker$PickListener;", "onCanceled", "", "onPicked", "filePath", "", "originDate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements d.b {
        final /* synthetic */ CoverPickerActivity a;

        @Override // com.bytedance.android.live.room.d.b
        public /* synthetic */ void b() {
            d.b.CC.$default$b(this);
        }

        b(CoverPickerActivity coverPickerActivity) {
            this.a = (CoverPickerActivity) ZeusTransformUtils.wrapperContextForParams(coverPickerActivity, CoverPickerActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.room.d.b
        public void a(String str, String str2) {
            d a2 = CoverPickerActivity.a(this.a);
            if (a2 != null) {
                a2.a();
            }
            File file = new File(str);
            if (!file.exists()) {
                CoverPickerActivity.a(this.a, (Throwable) ZeusTransformUtils.preCheckCast(new Exception("avatar file don't exists in path " + str), Throwable.class, "com.byted.broadcast.lite"));
                return;
            }
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("file", (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedFile("multipart/form-data", file), TypedOutput.class, "com.byted.broadcast.lite"));
            ((OpenRoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(OpenRoomRetrofitApi.class), OpenRoomRetrofitApi.class, "com.byted.broadcast.lite")).uploadAvatar((TypedOutput) ZeusTransformUtils.preCheckCast(multipartTypedOutput, TypedOutput.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((SingleObserver) ZeusTransformUtils.preCheckCast(new a(str), SingleObserver.class, "com.byted.broadcast.lite"));
            CoverPickerActivity.a(this.a, str2);
        }

        /* compiled from: CoverPickerActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/broadcast/CoverPickerActivity$onCreate$1$onPicked$1", "Lio/reactivex/SingleObserver;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "onError", "", "e", "", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "onSuccess", "response", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements SingleObserver<com.bytedance.android.live.network.response.d<f>> {
            final /* synthetic */ String b;

            a(String str) {
                this.b = str;
            }

            public /* synthetic */ void onSuccess(Object obj) {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable d) {
                Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
                l.d(disposable, "d");
                CoverPickerActivity.b(b.this.a).add(disposable);
            }

            public void onError(Throwable e) {
                l.d(e, "e");
                CoverPickerActivity.a(b.this.a, e);
                com.bytedance.android.livesdk.log.h.a().a("livesdk_upload_cover_fail", new Object[0]);
            }

            public void a(com.bytedance.android.live.network.response.d<f> dVar) {
                l.d(dVar, "response");
                f fVar = dVar.data;
                l.b(fVar, "response.data");
                ((f) ZeusTransformUtils.preCheckCast(fVar, glide.class, "com.byted.broadcast.lite")).a(this.b);
                CoverPickerActivity.a(b.this.a, (f) ZeusTransformUtils.preCheckCast(dVar.data, glide.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // com.bytedance.android.live.room.d.b
        public void a() {
            this.a.finish();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        d dVar = this.b;
        if (dVar != null) {
            dVar.b();
        }
    }

    private final void a(Throwable th) {
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            str = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).a();
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            str = getString(ZeusTransformUtils.mapRes(R.string.ttlive_photo_upload_failed, "string", "ttlive_photo_upload_failed"));
        }
        this.d = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        d dVar = this.b;
        if (dVar != null) {
            dVar.b();
        }
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), str);
        finish();
    }

    private final void a(f fVar) {
        r<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        String a3;
        String str;
        PreSettingsContext a4;
        r<PreSettingModel> a5;
        PreSettingModel preSettingModel2;
        MutableLiveData<f> a6;
        d dVar = this.b;
        if (dVar != null) {
            dVar.b();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(fVar != null ? fVar.a() : null, CharSequence.class, "com.byted.broadcast.lite")) && (a4 = PreSettingsContext.b.a()) != null && (a5 = a4.a()) != null && (preSettingModel2 = (PreSettingModel) ZeusTransformUtils.preCheckCast(a5.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (a6 = preSettingModel2.a()) != null) {
            a6.postValue(fVar);
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", getIntent().getBooleanExtra("isGame", false) ? "game" : "video_live");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = this.d;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("shooting_date", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("current_date", String.valueOf(System.currentTimeMillis()));
        PreSettingsContext a7 = PreSettingsContext.b.a();
        if (a7 != null && (a2 = a7.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null) {
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            f fVar2 = (f) ZeusTransformUtils.preCheckCast(preSettingModel.a().getValue(), glide.class, "com.byted.broadcast.lite");
            if (fVar2 != null && (a3 = fVar2.a()) != null && (str = a3.toString()) != null) {
                str3 = str;
            }
            map2.put("cover_url", str3);
        }
        com.bytedance.android.livesdk.log.h.a().a("cover_modify_over", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().f("click").b("live").a("cover_edit")});
        finish();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        d dVar = this.b;
        if (dVar != null) {
            dVar.a(requestCode, resultCode, data);
        }
    }

    /* compiled from: CoverPickerActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/CoverPickerActivity$Companion;", "", "()V", "start", "", "ctx", "Landroid/content/Context;", "isGame", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Context context, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "ctx");
            ZeusTransformUtils.startActivity(context2, new Intent(context2, (Class<?>) CoverPickerActivity.class).putExtra("isGame", z), "com.byted.broadcast.lite");
        }
    }
}
