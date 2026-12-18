package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.x;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.ss.ugc.live.b.a.a_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: ShareAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u001f\u0010\u0018\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0096\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J2\u0010!\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u00132\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010$\u001a\u00020\u0015H\u0014J\"\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010#\u001a\u00020\u0011H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/action/instance/ShareAction;", "Lcom/bytedance/android/livesdk/action/BaseActionMethod;", "Ljava/lang/Void;", "()V", "mCurrentUser", "Lcom/bytedance/android/live/base/model/user/IUser;", "getMCurrentUser", "()Lcom/bytedance/android/live/base/model/user/IUser;", "setMCurrentUser", "(Lcom/bytedance/android/live/base/model/user/IUser;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getTargetId", "", "sharePlatform", "", "handleMiddleGroundShareMessage", "", "result", "Lcom/bytedance/android/livesdk/chatroom/model/ShareReportResult;", "invoke", "params", "", "", "isBroadcastAudio", "", "isAnchor", "room", "isBroadcastVideo", "logLiveShare", "platform", "shareType", "onTerminate", "reportShare", "roomId", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@ActionMethod("webcast_inroom_share")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShareAction extends BaseActionMethod<Void> {
    public h mCurrentUser;
    public Room mRoom;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LiveMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LiveMode.MEDIA.ordinal()] = 1;
        }
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    public final Room getMRoom() {
        Room room = this.mRoom;
        if (room == null) {
            l.c("mRoom");
        }
        return room;
    }

    public final void setMRoom(Room room) {
        l.d(room, "<set-?>");
        this.mRoom = room;
    }

    public final h getMCurrentUser() {
        h hVar = this.mCurrentUser;
        if (hVar == null) {
            l.c("mCurrentUser");
        }
        return hVar;
    }

    public final void setMCurrentUser(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        l.d(hVar2, "<set-?>");
        this.mCurrentUser = hVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (isBroadcastAudio(r2, r5) != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c8  */
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void invoke(java.util.Map<java.lang.String, java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.action.instance.ShareAction.invoke(java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportShare(long roomId, String sharePlatform, int shareType) {
        x a = new x().a("target_id", String.valueOf(getTargetId(sharePlatform))).a("share_type", String.valueOf(shareType));
        l.b(a, "GenerateApiMap()\n       …e\", shareType.toString())");
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendShare(roomId, a.a()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<d<ShareReportResult>>() { // from class: com.bytedance.android.livesdk.action.instance.ShareAction$reportShare$1
            public /* synthetic */ void accept(Object obj) {
                accept((d<ShareReportResult>) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public final void accept(d<ShareReportResult> dVar) {
                ShareAction.this.handleMiddleGroundShareMessage((ShareReportResult) ZeusTransformUtils.preCheckCast(dVar.data, ShareReportResult.class, "com.byted.broadcast.lite"));
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.action.instance.ShareAction$reportShare$2
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Throwable th) {
                j.b();
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    private final int getTargetId(String sharePlatform) {
        if (sharePlatform != null) {
            switch (sharePlatform.hashCode()) {
                case -791575966:
                    if (sharePlatform.equals(IHostShare.WEIXIN)) {
                        return 3;
                    }
                    break;
                case 3616:
                    if (sharePlatform.equals(IHostShare.QQ)) {
                        return 1;
                    }
                    break;
                case 108102557:
                    if (sharePlatform.equals(IHostShare.QZONE)) {
                        return 2;
                    }
                    break;
                case 113011944:
                    if (sharePlatform.equals(IHostShare.WEIBO)) {
                        return 5;
                    }
                    break;
                case 1355475581:
                    if (sharePlatform.equals(IHostShare.WEIXIN_MOMENT)) {
                        return 4;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleMiddleGroundShareMessage(ShareReportResult result) {
        com.ss.ugc.live.b.a.c_.d a;
        if (result == null || result.getDeltaIntimacy() <= 0 || (a = ba.a()) == null) {
            return;
        }
        Room room = this.mRoom;
        if (room == null) {
            l.c("mRoom");
        }
        long id = room.getId();
        Text displayText = result.getDisplayText();
        h hVar = this.mCurrentUser;
        if (hVar == null) {
            l.c("mCurrentUser");
        }
        a.a((b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.bl.b.a(id, displayText, (User) ZeusTransformUtils.preCheckCast(hVar, User.class, "com.byted.broadcast.lite")), b.class, "com.byted.broadcast.lite"), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLiveShare(Map<String, Object> params, String platform, String shareType) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        Map b = ak.b(new n[]{t.a("share_platform", platform), t.a("is_pyramid_sale", IHostAction.IBeautyValueChangeService.GENDER_MALE), t.a("type", shareType), t.a("share_type", shareType)});
        try {
            Object obj = map != null ? map.get("track_info") : null;
            if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
                obj = null;
            }
            JSONObject jSONObject = new JSONObject((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            Iterator<String> keys = jSONObject.keys();
            l.b(keys, "jsonObject.keys()");
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                l.b(str, "item");
                Object obj2 = jSONObject.get(str);
                if (!ZeusTransformUtils.instanceOf(obj2, String.class)) {
                    obj2 = null;
                }
                b.put(str, (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception unused) {
        }
        com.bytedance.android.livesdk.log.h.a().a("share", b, new Object[]{new s(), Room.class});
    }

    private final boolean isBroadcastVideo(boolean isAnchor, Room room) {
        return isAnchor && (room.isLiveTypeAudio() ? LiveMode.AUDIO : LiveMode.VIDEO) == LiveMode.VIDEO;
    }

    private final boolean isBroadcastAudio(boolean isAnchor, Room room) {
        return isAnchor && (room.isLiveTypeAudio() ? LiveMode.AUDIO : LiveMode.VIDEO) == LiveMode.AUDIO;
    }
}
