package com.bytedance.android.live.liveinteract.plantform.permission.model;

import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LinkCheckPermissionParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "", "context", "Landroid/content/Context;", "layout", "", "operateType", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;", "linkType", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "toUserId", "", "(Landroid/content/Context;ILcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;ILcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getLayout", "()I", "getLinkType", "getOperateType", "()Lcom/bytedance/android/live/liveinteract/plantform/permission/model/OperateType;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getToUserId", "()Ljava/lang/String;", "setToUserId", "(Ljava/lang/String;)V", "liveinteract-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.b_.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkCheckPermissionParams {
    private final Context a;
    private final int b;
    private final OperateType c;
    private final int d;
    private final Room e;
    private String f;

    public LinkCheckPermissionParams(Context context, int i, OperateType operateType, int i2, Room room, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(operateType, "operateType");
        l.d(room, "room");
        l.d(str, "toUserId");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = i;
        this.c = operateType;
        this.d = i2;
        this.e = room;
        this.f = str;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getA() {
        return this.a;
    }

    /* renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final OperateType getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final Room getE() {
        return this.e;
    }

    public /* synthetic */ LinkCheckPermissionParams(Context context, int i, OperateType operateType, int i2, Room room, String str, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, operateType, i2, room, (i3 & 32) != 0 ? "" : str);
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.f = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }
}
