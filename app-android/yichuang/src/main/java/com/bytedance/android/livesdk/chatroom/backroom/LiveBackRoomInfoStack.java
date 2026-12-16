package com.bytedance.android.livesdk.chatroom.backroom;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveBackRoomStack;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: LiveBackRoomInfoStack.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/backroom/LiveBackRoomInfoStack;", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveBackRoomStack;", "()V", "mMultiBackSource", "", "", "mRoomInfo", "Ljava/util/Stack;", "Landroid/os/Bundle;", "mSingleBackSource", "peekRoomInfo", "popRoomInfo", "saveRoomInfo", "", "roomId", "", "source", "bundle", "sourceInMultiList", "", "sourceInSingleList", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBackRoomInfoStack implements ILiveBackRoomStack {
    private final List<String> a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<String> b = (List) ZeusTransformUtils.preCheckCast(s.d(new String[]{"all"}), List.class, "com.byted.broadcast.lite");
    private final Stack<Bundle> c = new Stack<>();

    public void saveRoomInfo(long roomId, String source, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putLong("live.intent.extra.ROOM_ID", roomId);
        bundle2.putInt("live.intent.extra.LAYER_LEVEL", this.c.size() + 1);
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("live_challenge", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(source, CharSequence.class, "com.byted.broadcast.lite"))) {
            Bundle bundle3 = new Bundle();
            if (bundle2.containsKey("live.intent.extra.ENTER_LIVE_EXTRA") && bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") != null) {
                bundle3.putAll(bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA"));
            }
            bundle3.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", "live_challenge_live_detail");
            bundle3.putLong("live.intent.extra.PRE_ROOM_ID", roomId);
            bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle3);
        } else if (bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA") != null) {
            Bundle bundle4 = bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle4.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && l.a("live_challenge_live_detail", bundle4.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE"))) {
                bundle4.remove("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE");
                bundle4.remove("live.intent.extra.PRE_ROOM_ID");
            }
        }
        if (a(source)) {
            this.c.clear();
            this.c.push(bundle2);
        } else if (b(source)) {
            this.c.push(bundle2);
        }
    }

    public Bundle peekRoomInfo() {
        if (this.c.empty()) {
            return null;
        }
        return (Bundle) ZeusTransformUtils.preCheckCast(this.c.peek(), Bundle.class, "com.byted.broadcast.lite");
    }

    public Bundle popRoomInfo() {
        if (this.c.isEmpty()) {
            return null;
        }
        return (Bundle) ZeusTransformUtils.preCheckCast(this.c.pop(), Bundle.class, "com.byted.broadcast.lite");
    }

    private final boolean a(String str) {
        return (!this.a.contains("all") && s.a((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite"), str)) || (this.a.contains("all") && !s.a((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite"), str));
    }

    private final boolean b(String str) {
        return (!this.b.contains("all") && s.a((Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite"), str)) || (this.b.contains("all") && !s.a((Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite"), str));
    }
}
