package com.bytedance.android.livesdk.chatroom.miniapp.util;

import android.app.Activity;
import android.os.Build;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MiniAppActivityExitHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/util/MiniAppActivityExitHelper;", "", "()V", "TAG", "", "exitApp", "", "activity", "Landroid/app/Activity;", "isFinishApp", "", "isRemoveTask", "isInHostStack", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.miniapp.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MiniAppActivityExitHelper {
    public static final MiniAppActivityExitHelper a = new MiniAppActivityExitHelper();

    private MiniAppActivityExitHelper() {
    }

    public final void a(Activity activity, boolean z, boolean z2, boolean z3) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (!z) {
            try {
                activity2.moveTaskToBack(true);
            } catch (Exception e) {
                a.e("ActivityExitHelper", "onActivityExit:" + e);
            }
            a.b("ActivityExitHelper", "moveTaskToBack activity:" + activity2);
            return;
        }
        if (z2 && !z3) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity2.finishAndRemoveTask();
            }
            a.b("ActivityExitHelper", "Activity finishAndRemoveTask activity::" + activity2);
            return;
        }
        activity2.finish();
        a.b("ActivityExitHelper", "Activity finish activity:" + activity2);
    }
}
