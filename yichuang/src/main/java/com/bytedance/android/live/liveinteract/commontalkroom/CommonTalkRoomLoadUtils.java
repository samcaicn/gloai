package com.bytedance.android.live.liveinteract.commontalkroom;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.e.k;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonTalkRoomLoadUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010!J\u0010\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020!H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0014H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R6\u0010\u001a\u001a(\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00140\u0014 \u001c*\u0014\u0012\u000e\b\u0001\u0012\n \u001c*\u0004\u0018\u00010\u00140\u0014\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/liveinteract/commontalkroom/CommonTalkRoomLoadUtils;", "", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mCallback", "Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;Landroid/arch/lifecycle/LifecycleOwner;)V", "getLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroid/arch/lifecycle/LifecycleOwner;)V", "getMCallback", "()Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;", "setMCallback", "(Lcom/bytedance/android/live/liveinteract/api/BaseLinkControlWidget$Callback;)V", "mCommonTalkRoomGuestWidget", "Lcom/bytedance/android/live/liveinteract/commontalkroom/CommonTalkRoomGuestWidget;", "mCurrentStyle", "", "mCurrentVer", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "seiVerList", "", "kotlin.jvm.PlatformType", "[Ljava/lang/Integer;", "getJsonObjectBySei", "Lorg/json/JSONObject;", "seiString", "", "onSei", "", "sei", "shouldHandle", "", "unloadCommonTalkRoom", "ver", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.commontalkroom.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonTalkRoomLoadUtils {

    /* renamed from: a, reason: collision with root package name */
    private int f5350a;

    /* renamed from: b, reason: collision with root package name */
    private int f5351b;

    /* renamed from: c, reason: collision with root package name */
    private CommonTalkRoomGuestWidget f5352c;
    private final Integer[] d;
    private Room e;
    private BaseLinkControlWidget.a f;
    private LifecycleOwner g;

    public CommonTalkRoomLoadUtils(Room room, BaseLinkControlWidget.a aVar, LifecycleOwner lifecycleOwner) {
        BaseLinkControlWidget.a aVar2 = (BaseLinkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, BaseLinkControlWidget.a.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(room, "mRoom");
        l.d(aVar2, "mCallback");
        l.d(lifecycleOwner2, "lifecycleOwner");
        this.e = room;
        this.f = aVar2;
        this.g = lifecycleOwner2;
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_COMMON_TALKROOM_SUPPORT_SEI_VERLIST;
        l.b(settingKey, "LiveConfigSettingKeys.LI…KROOM_SUPPORT_SEI_VERLIST");
        this.d = (Integer[]) settingKey.getValue();
    }

    public final void a(String str) {
        JSONObject b2;
        if (str == null || !c(str) || (b2 = b(str)) == null) {
            return;
        }
        try {
            if (b2.has("app_data")) {
                String string = b2.getString("app_data");
                l.b(string, "jsonObject.getString(\"app_data\")");
                JSONObject jSONObject = new JSONObject(new k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), ""));
                int optInt = jSONObject.optInt("ver");
                int optInt2 = jSONObject.optInt("style");
                Integer[] numArr = this.d;
                l.b(numArr, "seiVerList");
                if (!j.a(numArr, Integer.valueOf(optInt))) {
                    if (this.f5351b != optInt || this.f5350a != optInt2) {
                        this.f5351b = optInt;
                        this.f5350a = optInt2;
                        if (this.f5352c == null) {
                            Widget a2 = this.f.a(7);
                            if (!ZeusTransformUtils.instanceOf(a2, CommonTalkRoomGuestWidget.class)) {
                                a2 = null;
                            }
                            CommonTalkRoomGuestWidget commonTalkRoomGuestWidget = (CommonTalkRoomGuestWidget) ZeusTransformUtils.preCheckCast(a2, CommonTalkRoomGuestWidget.class, "com.byted.broadcast.lite");
                            this.f5352c = commonTalkRoomGuestWidget;
                            if (commonTalkRoomGuestWidget != null) {
                                commonTalkRoomGuestWidget.a();
                            }
                        }
                    }
                    CommonTalkRoomGuestWidget commonTalkRoomGuestWidget2 = this.f5352c;
                    if (commonTalkRoomGuestWidget2 != null) {
                        commonTalkRoomGuestWidget2.a(str);
                        return;
                    }
                    return;
                }
                a(optInt);
                return;
            }
            a(1);
        } catch (JSONException unused) {
        }
    }

    private final void a(int i) {
        CommonTalkRoomGuestWidget commonTalkRoomGuestWidget = this.f5352c;
        if (commonTalkRoomGuestWidget != null) {
            if (i != 5 && i != 8 && i != 10 && i != 11 && i != 12 && i != 13) {
                commonTalkRoomGuestWidget.b();
            }
            this.f.a((Widget) ZeusTransformUtils.preCheckCast(this.f5352c, Widget.class, "com.byted.broadcast.lite"));
            this.f5352c = (CommonTalkRoomGuestWidget) ZeusTransformUtils.preCheckCast((Object) null, CommonTalkRoomGuestWidget.class, "com.byted.broadcast.lite");
            this.f5351b = 0;
        }
    }

    private final JSONObject b(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("info") || !jSONObject.has("source") || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                return jSONObject;
            }
            Object obj = jSONObject.get("info");
            if (obj != null) {
                return (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            throw new u("null cannot be cast to non-null type org.json.JSONObject");
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("CommonTalkRoomLoadUtils", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
    }

    private final boolean c(String str) {
        return n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("app_data", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null);
    }
}
