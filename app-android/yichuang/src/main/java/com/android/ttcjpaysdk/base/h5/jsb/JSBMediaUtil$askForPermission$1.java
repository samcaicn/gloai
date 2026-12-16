package com.android.ttcjpaysdk.base.h5.jsb;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"neverAskForPermission", "", "p", "", "activity", "Landroid/app/Activity;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class JSBMediaUtil$askForPermission$1 extends m implements Function2<String, Activity, Boolean> {
    public static final JSBMediaUtil$askForPermission$1 INSTANCE = new JSBMediaUtil$askForPermission$1();

    JSBMediaUtil$askForPermission$1() {
        super(2);
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(invoke((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (Activity) ZeusTransformUtils.preCheckCast(obj2, Activity.class, "com.byted.broadcast.lite")));
    }

    public final boolean invoke(String str, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(str, "p");
        l.d(activity2, "activity");
        return !ActivityCompat.shouldShowRequestPermissionRationale(activity2, str);
    }
}
