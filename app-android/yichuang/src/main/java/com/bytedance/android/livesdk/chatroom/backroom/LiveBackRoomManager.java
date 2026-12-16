package com.bytedance.android.livesdk.chatroom.backroom;

import android.app.Activity;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveBackRoomStack;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBackRoomManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bR*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/backroom/LiveBackRoomManager;", "", "()V", "mBackRoomStacks", "Ljava/util/HashMap;", "", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveBackRoomStack;", "Lkotlin/collections/HashMap;", "destroyBackRoomStack", "", "activity", "Landroid/app/Activity;", "getBackRoomStack", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBackRoomManager {
    public static final LiveBackRoomManager a = new LiveBackRoomManager();
    private static final HashMap<Integer, ILiveBackRoomStack> b = new HashMap<>();

    private LiveBackRoomManager() {
    }

    public final ILiveBackRoomStack a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        HashMap<Integer, ILiveBackRoomStack> hashMap = b;
        ILiveBackRoomStack iLiveBackRoomStack = (ILiveBackRoomStack) ZeusTransformUtils.preCheckCast(hashMap.get(Integer.valueOf(activity2 != null ? activity2.hashCode() : 0)), ILiveBackRoomStack.class, "com.byted.broadcast.lite");
        if (iLiveBackRoomStack == null) {
            iLiveBackRoomStack = (ILiveBackRoomStack) ZeusTransformUtils.preCheckCast(new LiveBackRoomInfoStack(), ILiveBackRoomStack.class, "com.byted.broadcast.lite");
        }
        l.b(iLiveBackRoomStack, "mBackRoomStacks[activity…: LiveBackRoomInfoStack()");
        if (((ILiveBackRoomStack) ZeusTransformUtils.preCheckCast(hashMap.get(Integer.valueOf(activity2 != null ? activity2.hashCode() : 0)), ILiveBackRoomStack.class, "com.byted.broadcast.lite")) == null) {
        }
        return iLiveBackRoomStack;
    }

    public final void b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || !activity2.isFinishing()) {
            return;
        }
        b.remove(Integer.valueOf(activity2.hashCode()));
    }
}
