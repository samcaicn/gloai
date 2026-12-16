package com.bytedance.android.live.core.utils;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DataCenterExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0006\u001a.\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000eH\u0086\b¢\u0006\u0002\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0011\u001a\f\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0006\u001a\f\u0010\u0013\u001a\u00020\u0011*\u0004\u0018\u00010\u0006\u001a\f\u0010\u0014\u001a\u00020\u0011*\u0004\u0018\u00010\u0006\u001a\f\u0010\u0015\u001a\u00020\u0011*\u0004\u0018\u00010\u0006\u001a\f\u0010\u0016\u001a\u00020\u0011*\u0004\u0018\u00010\u0006\u001a\u0014\u0010\u0017\u001a\u00020\u0011*\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0011\u001a\n\u0010\u0018\u001a\u00020\u0001*\u00020\u0006\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0019"}, d2 = {"EMPTY_ROOM", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getEMPTY_ROOM", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "common", "Lcom/bytedance/android/live/core/utils/DataCenterCommonFields;", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getLiveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getOrElse", "V", "key", "", "defaultValue", "Lkotlin/Function0;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isAnchor", "", "isBroadcastAudio", "isBroadcastGame", "isBroadcastScreenRecord", "isBroadcastThirdParty", "isBroadcastVideo", "isPortrait", "room", "livecore_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static final Room f3673a = new Room();

    public static final DataCenterCommonFields a(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "$this$common");
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        Object e = aVar.e("data_is_portrait");
        if (e == null) {
            e = true;
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(e, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object e2 = aVar.e("data_is_anchor");
        if (e2 == null) {
            e2 = false;
        }
        return new DataCenterCommonFields(room, booleanValue, ((Boolean) ZeusTransformUtils.preCheckCast(e2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
    }

    public static final Room b(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "$this$room");
        Object b2 = aVar.b("data_room", f3673a);
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_ROOM, EMPTY_ROOM)");
        return (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
    }

    public static final boolean c(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        Object b2 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_ANCHOR, false)");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = aVar.b("data_live_mode", LiveMode.VIDEO);
        kotlin.jvm.internal.l.b(b3, "get(WidgetConstant.DATA_LIVE_MODE, LiveMode.VIDEO)");
        return booleanValue && ((LiveMode) ZeusTransformUtils.preCheckCast(b3, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.VIDEO;
    }

    public static final boolean d(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        Object b2 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_ANCHOR, false)");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = aVar.b("data_live_mode", LiveMode.VIDEO);
        kotlin.jvm.internal.l.b(b3, "get(WidgetConstant.DATA_LIVE_MODE, LiveMode.VIDEO)");
        return booleanValue && ((LiveMode) ZeusTransformUtils.preCheckCast(b3, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.AUDIO;
    }

    public static final boolean e(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        Object b2 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_ANCHOR, false)");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = aVar.b("data_live_mode", LiveMode.VIDEO);
        kotlin.jvm.internal.l.b(b3, "get(WidgetConstant.DATA_LIVE_MODE, LiveMode.VIDEO)");
        return booleanValue && ((LiveMode) ZeusTransformUtils.preCheckCast(b3, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.SCREEN_RECORD;
    }

    public static final boolean f(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        Object b2 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_ANCHOR, false)");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Object b3 = aVar.b("data_live_mode", LiveMode.VIDEO);
        kotlin.jvm.internal.l.b(b3, "get(WidgetConstant.DATA_LIVE_MODE, LiveMode.VIDEO)");
        return booleanValue && ((LiveMode) ZeusTransformUtils.preCheckCast(b3, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.THIRD_PARTY;
    }

    public static /* synthetic */ boolean a(com.bytedance.ies.sdk.widgets.a aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return a(aVar, z);
    }

    public static final boolean a(com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        kotlin.jvm.internal.l.d(aVar, "$this$isPortrait");
        Object b2 = aVar.b("data_is_portrait", Boolean.valueOf(z));
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_PORTRAIT, defaultValue)");
        return ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static /* synthetic */ boolean b(com.bytedance.ies.sdk.widgets.a aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return b(aVar, z);
    }

    public static final boolean b(com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
        kotlin.jvm.internal.l.d(aVar, "$this$isAnchor");
        Object b2 = aVar.b("data_is_anchor", Boolean.valueOf(z));
        kotlin.jvm.internal.l.b(b2, "get(WidgetConstant.DATA_IS_ANCHOR, defaultValue)");
        return ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
