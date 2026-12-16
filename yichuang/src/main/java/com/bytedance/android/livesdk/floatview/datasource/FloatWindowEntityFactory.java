package com.bytedance.android.livesdk.floatview.datasource;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: FloatWindowEntityFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/datasource/FloatWindowEntityFactory;", "", "()V", "createInnerContextEntity", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "activity", "Landroid/app/Activity;", "extra", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "fragment", "Landroidx/fragment/app/DialogFragment;", "rootView", "Landroid/widget/FrameLayout;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowEntityFactory {
    public static final FloatWindowEntityFactory a = new FloatWindowEntityFactory();

    private FloatWindowEntityFactory() {
    }

    @JvmStatic
    public static final InnerContextEntity a(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        InnerContextEntity innerContextEntity = new InnerContextEntity(activity2);
        innerContextEntity.setDataSource(FloatWindowDataSourceFactory.a(innerFloatExtra));
        innerContextEntity.setMobParams(innerFloatExtra != null ? innerFloatExtra.getMobParams() : null);
        return innerContextEntity;
    }

    @JvmStatic
    public static final InnerContextEntity a(DialogFragment dialogFragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        l.d(dialogFragment, "fragment");
        InnerContextEntity innerContextEntity = new InnerContextEntity(dialogFragment, frameLayout);
        innerContextEntity.setDataSource(FloatWindowDataSourceFactory.a(innerFloatExtra));
        innerContextEntity.setMobParams(innerFloatExtra != null ? innerFloatExtra.getMobParams() : null);
        return innerContextEntity;
    }
}
