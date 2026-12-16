package com.bytedance.android.livesdk.chatroom.utils;

import android.text.TextUtils;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveAdUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J,\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/LiveAdUtils;", "", "()V", "getIESLiveEffectAdTrackExtraServiceKey", "", "logExtra", "creativeID", "initLiveParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isCardShown", "Lcom/bytedance/android/livesdk/sharedpref/PluginProperty;", "", "key", "isFirstRemoveTransformWidget", "isFirstShowFoldTransformWidget", "isFirstShowUnFoldTransformWidget", "isSupportTransformWidget", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "transformWidgetFoldPopupShown", "transformWidgetUnFoldPopupShown", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveAdUtils {
    public static final LiveAdUtils a = new LiveAdUtils();

    private LiveAdUtils() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r3 != null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> a(com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
        /*
            r6 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = ""
            if (r7 == 0) goto L10
            java.lang.String r2 = r7.getMultiStreamData()
            if (r2 == 0) goto L10
            goto L11
        L10:
            r2 = r1
        L11:
            java.lang.String r3 = "stream_data"
            r0.put(r3, r2)
            r2 = 0
            if (r7 == 0) goto L4f
            com.bytedance.android.live.base.model.user.User r3 = r7.getOwner()
            if (r3 == 0) goto L4f
            com.bytedance.android.live.base.model.ImageModel r3 = r3.getAvatarThumb()
            if (r3 == 0) goto L4f
            java.util.List r3 = r3.mUrls
            if (r3 == 0) goto L4f
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L3c
            goto L3d
        L3c:
            r3 = r2
        L3d:
            if (r3 == 0) goto L4f
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L4f
            goto L50
        L4f:
            r3 = r1
        L50:
            java.lang.String r4 = "live_user_avatar"
            r0.put(r4, r3)
            if (r7 == 0) goto L64
            com.bytedance.android.live.base.model.user.User r3 = r7.getOwner()
            if (r3 == 0) goto L64
            java.lang.String r3 = r3.getNickName()
            if (r3 == 0) goto L64
            r1 = r3
        L64:
            java.lang.String r3 = "live_user_name"
            r0.put(r3, r1)
            if (r7 == 0) goto L73
            long r1 = r7.getId()
            java.lang.Long r2 = java.lang.Long.valueOf(r1)
        L73:
            java.lang.String r7 = java.lang.String.valueOf(r2)
            java.lang.String r1 = "live_room_id"
            r0.put(r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils.a(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }

    @JvmStatic
    public static final c<Boolean> a(String str) {
        l.d(str, "key");
        return new c<>("transform_widget_fold_pop_up_shown_" + str, false);
    }

    @JvmStatic
    public static final c<Boolean> b(String str) {
        l.d(str, "key");
        return new c<>("transform_widget_unfold_pop_up_shown_" + str, false);
    }

    @JvmStatic
    public static final c<Boolean> c(String str) {
        l.d(str, "key");
        return new c<>("is_first_remove_transform_widget_" + str, false);
    }

    @JvmStatic
    public static final c<Boolean> d(String str) {
        l.d(str, "key");
        return new c<>("is_first_show_unfold_transform_widget_" + str, true);
    }

    @JvmStatic
    public static final c<Boolean> e(String str) {
        l.d(str, "key");
        return new c<>("is_first_show_fold_transform_widget_" + str, true);
    }

    @JvmStatic
    public static final c<Boolean> f(String str) {
        l.d(str, "key");
        return new c<>("is_card_shown_" + str, false);
    }

    @JvmStatic
    public static final boolean a(LiveMode liveMode) {
        if (liveMode != null) {
            return liveMode == LiveMode.VIDEO || liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.AUDIO;
        }
        return false;
    }

    @JvmStatic
    public static final String a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            jSONObject.put("log_extra", str);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            jSONObject.put("creativeID", str2);
        }
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "extJson.toString()");
        return jSONObject2;
    }
}
