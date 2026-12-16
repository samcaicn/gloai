package com.bytedance.android.livesdk.chatroom.authroutine.impl;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.authroutine.IAuthActionRoutine;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EmptyActionRoutine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/authroutine/impl/EmptyActionRoutine;", "Lcom/bytedance/android/livesdk/chatroom/authroutine/IAuthActionRoutine;", "()V", "prepareWidgetFinished", "", "context", "Landroid/content/Context;", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/WidgetManager;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.b.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EmptyActionRoutine implements IAuthActionRoutine {
    @Override // com.bytedance.android.livesdk.chatroom.authroutine.IAuthActionRoutine
    public void a(Context context, h hVar, RoomContext roomContext) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(hVar, "widgetManager");
        l.d(roomContext, "roomContext");
    }
}
