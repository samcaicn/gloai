package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.livesdk.ad.b_.e;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AndroidCameraPermissionChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH\u0002J\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidCameraPermissionChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "", "isKtvCamera", "", "(Z)V", "()Z", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "consumer", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "checkAndroidSystemPermission", "getPermissionList", "", "", "()[Ljava/lang/String;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AndroidCameraPermissionChecker implements Checker<Object> {
    private final boolean a;

    public AndroidCameraPermissionChecker() {
        this(false, 1, null);
    }

    public AndroidCameraPermissionChecker(boolean z) {
        this.a = z;
    }

    public /* synthetic */ AndroidCameraPermissionChecker(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<Object> consumer) {
        Consumer<Object> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        b(linkCheckPermissionParams, consumer2);
    }

    private final void b(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<Object> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            glide.b a2 = glide.a(activity).a((Runnable) ZeusTransformUtils.preCheckCast(new a(this, activity, consumer2, linkCheckPermissionParams), Runnable.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ad.b_.f fVar = (com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.preCheckCast(new b(this, activity, consumer2, linkCheckPermissionParams), com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite");
            e eVar = (e) ZeusTransformUtils.preCheckCast(new c(this, activity, consumer2, linkCheckPermissionParams), e.class, "com.byted.broadcast.lite");
            String[] b2 = b();
            a2.a(fVar, eVar, (String[]) Arrays.copyOf(b2, b2.length));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidCameraPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidCameraPermissionChecker$checkAndroidSystemPermission$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ AndroidCameraPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ Consumer c;
        final /* synthetic */ LinkCheckPermissionParams d;

        a(AndroidCameraPermissionChecker androidCameraPermissionChecker, Activity activity, Consumer consumer, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
            this.a = androidCameraPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = consumer2;
            this.d = linkCheckPermissionParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (l.a("SO-04J", Build.MODEL)) {
                this.b.recreate();
            }
        }
    }

    /* compiled from: AndroidCameraPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u0007J%\u0010\b\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidCameraPermissionChecker$checkAndroidSystemPermission$1$2", "Lcom/bytedance/android/livesdk/permission/interfaces/IPermissionRequestListener;", "onPermissionDenied", "", "permissions", "", "", "([Ljava/lang/String;)V", "onPermissionGrant", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.livesdk.ad.b_.f {
        final /* synthetic */ AndroidCameraPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ Consumer c;
        final /* synthetic */ LinkCheckPermissionParams d;

        b(AndroidCameraPermissionChecker androidCameraPermissionChecker, Activity activity, Consumer consumer, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
            this.a = androidCameraPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = consumer2;
            this.d = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void a(String... strArr) {
            l.d(strArr, "permissions");
            com.bytedance.android.live.core.b_.a.c("ttlive_link", "checkAndroidSystemPermission success");
            this.c.onResult(this.d, null);
        }

        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void b(String... strArr) {
            l.d(strArr, "permissions");
            com.bytedance.android.live.core.b_.a.c("ttlive_link", "checkAndroidSystemPermission failure");
            this.c.onFailure(new BaseCheckException(this.d.getD(), this.d.getC(), BaseCheckException.a.AndroidPermission, "android permission denied."));
            if (this.a.getA()) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_ktv_camera_permission, "string", "ttlive_interact_ktv_camera_permission")));
            } else {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_permission, "string", "ttlive_interact_camera_permission")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidCameraPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onGoToSetting", "com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidCameraPermissionChecker$checkAndroidSystemPermission$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements e {
        final /* synthetic */ AndroidCameraPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ Consumer c;
        final /* synthetic */ LinkCheckPermissionParams d;

        c(AndroidCameraPermissionChecker androidCameraPermissionChecker, Activity activity, Consumer consumer, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
            this.a = androidCameraPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = consumer2;
            this.d = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livesdk.ad.b_.e
        public final void a() {
            com.bytedance.android.live.core.b_.a.c("ttlive_link", "checkAndroidSystemPermission goToSettings");
            this.c.onFailure(new BaseCheckException(this.d.getD(), this.d.getC(), BaseCheckException.a.AndroidPermission, "android permission denied and go to settings."));
        }
    }

    private final String[] b() {
        return new String[]{"android.permission.CAMERA"};
    }
}
