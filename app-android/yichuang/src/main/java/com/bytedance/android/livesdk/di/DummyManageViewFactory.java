package com.bytedance.android.livesdk.di;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ModuleFallbacks.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/di/DummyManageViewFactory;", "Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;", "()V", "provider", "Landroid/view/View;", "viewType", "Lcom/bytedance/android/livesdk/roommanage/ManageViewType;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "panelHandle", "Lcom/bytedance/android/livesdk/roommanage/IPanelHandle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.di.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DummyManageViewFactory implements com.bytedance.android.livesdk.roommanage.g {
    public View a(com.bytedance.android.livesdk.roommanage.h hVar, Context context, Room room, com.bytedance.android.livesdk.roommanage.c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.roommanage.c cVar2 = (com.bytedance.android.livesdk.roommanage.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.roommanage.c.class, "com.byted.broadcast.lite");
        l.d(hVar, "viewType");
        l.d(context2, "context");
        l.d(cVar2, "panelHandle");
        return (View) ZeusTransformUtils.preCheckCast(new FrameLayout(context2), View.class, "com.byted.broadcast.lite");
    }
}
