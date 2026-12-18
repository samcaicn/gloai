package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.livesdk.ad.b_.e;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;

/* compiled from: AndroidPermissionChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidPermissionChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "inputChecker", "(Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;)V", "consumer", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "checkAndroidSystemPermission", "getPermissionList", "", "", "enableVideo", "", "(Z)[Ljava/lang/String;", "onFailure", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "result", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AndroidPermissionChecker implements Checker<LinkCheckResult>, Consumer<LinkCheckResult> {
    private Consumer<LinkCheckResult> a;
    private final Checker<LinkCheckResult> b;

    public AndroidPermissionChecker(Checker<LinkCheckResult> checker) {
        Checker<LinkCheckResult> checker2 = (Checker) ZeusTransformUtils.wrapperContextForParams(checker, Checker.class, "com.byted.broadcast.lite");
        l.d(checker2, "inputChecker");
        this.b = checker2;
    }

    public static final /* synthetic */ Consumer a(AndroidPermissionChecker androidPermissionChecker) {
        Consumer<LinkCheckResult> consumer = androidPermissionChecker.a;
        if (consumer == null) {
            l.c("consumer");
        }
        return consumer;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        a(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<LinkCheckResult> consumer) {
        Consumer<LinkCheckResult> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        this.a = consumer2;
        this.b.a(linkCheckPermissionParams, (Consumer) ZeusTransformUtils.preCheckCast(this, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(LinkCheckPermissionParams linkCheckPermissionParams) {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            glide.b a2 = glide.a(activity).a((Runnable) ZeusTransformUtils.preCheckCast(new a(this, activity, linkCheckPermissionParams), Runnable.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ad.b_.f fVar = (com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.preCheckCast(new b(this, activity, linkCheckPermissionParams), com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite");
            e eVar = (e) ZeusTransformUtils.preCheckCast(new c(this, activity, linkCheckPermissionParams), e.class, "com.byted.broadcast.lite");
            String[] a3 = a(linkCheckPermissionParams.getD() == 1);
            a2.a(fVar, eVar, (String[]) Arrays.copyOf(a3, a3.length));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidPermissionChecker$checkAndroidSystemPermission$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ AndroidPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ LinkCheckPermissionParams c;

        a(AndroidPermissionChecker androidPermissionChecker, Activity activity, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.a = androidPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = linkCheckPermissionParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (l.a("SO-04J", Build.MODEL)) {
                this.b.recreate();
            }
        }
    }

    /* compiled from: AndroidPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u0007J%\u0010\b\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidPermissionChecker$checkAndroidSystemPermission$1$2", "Lcom/bytedance/android/livesdk/permission/interfaces/IPermissionRequestListener;", "onPermissionDenied", "", "permissions", "", "", "([Ljava/lang/String;)V", "onPermissionGrant", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.livesdk.ad.b_.f {
        final /* synthetic */ AndroidPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ LinkCheckPermissionParams c;

        b(AndroidPermissionChecker androidPermissionChecker, Activity activity, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.a = androidPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void a(String... strArr) {
            l.d(strArr, "permissions");
            Log.i("linkCheck", "checkAndroidSystemPermission success");
            AndroidPermissionChecker.a(this.a).onResult(this.c, null);
        }

        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void b(String... strArr) {
            l.d(strArr, "permissions");
            Log.i("linkCheck", "checkAndroidSystemPermission failure");
            AndroidPermissionChecker.a(this.a).onFailure(new BaseCheckException(this.c.getD(), this.c.getC(), BaseCheckException.a.AndroidPermission, "android permission denied."));
            boolean z = j.a(strArr, "android.permission.RECORD_AUDIO");
            boolean z2 = j.a(strArr, "android.permission.CAMERA");
            if (this.c.getD() != 1) {
                if (this.c.getD() == 2 && z) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audio_mic_permission, "string", "ttlive_interact_audio_mic_permission"));
                    return;
                }
                return;
            }
            if (z && z2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audio_camera_permission, "string", "ttlive_interact_audio_camera_permission"));
            } else if (z2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_permission, "string", "ttlive_interact_camera_permission"));
            } else if (z) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_mic_permission, "string", "ttlive_interact_video_mic_permission"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidPermissionChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onGoToSetting", "com/bytedance/android/live/liveinteract/plantform/permission/checker/AndroidPermissionChecker$checkAndroidSystemPermission$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements e {
        final /* synthetic */ AndroidPermissionChecker a;
        final /* synthetic */ Activity b;
        final /* synthetic */ LinkCheckPermissionParams c;

        c(AndroidPermissionChecker androidPermissionChecker, Activity activity, LinkCheckPermissionParams linkCheckPermissionParams) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            this.a = androidPermissionChecker;
            this.b = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.c = linkCheckPermissionParams;
        }

        @Override // com.bytedance.android.livesdk.ad.b_.e
        public final void a() {
            Log.i("linkCheck", "checkAndroidSystemPermission goToSettings");
            AndroidPermissionChecker.a(this.a).onFailure(new BaseCheckException(this.c.getD(), this.c.getC(), BaseCheckException.a.AndroidPermission, "android permission denied and go to settings."));
        }
    }

    private final String[] a(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.RECORD_AUDIO");
        if (z) {
            arrayList.add("android.permission.CAMERA");
        }
        Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return (String[]) array;
    }

    public void a(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        l.d(linkCheckPermissionParams, "params");
        a(linkCheckPermissionParams);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onFailure(BaseCheckException baseCheckException) {
        l.d(baseCheckException, "exception");
        Consumer<LinkCheckResult> consumer = this.a;
        if (consumer == null) {
            l.c("consumer");
        }
        consumer.onFailure(baseCheckException);
    }
}
