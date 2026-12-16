package com.bytedance.android.livesdk.interactivity.api.comment.event;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.AudioChatResult;
import com.bytedance.android.livesdk.chatroom.model.Barrage;
import com.bytedance.android.livesdk.chatroom.model.ChatResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: RoomActions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aH\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002\u001aH\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002\u001aX\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002\u001a*\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017\u001a6\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00130\u00122\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u001a6\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00122\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"COMMENT_TYPE_AUDIO_ASR", "", "COMMENT_TYPE_DEFAULT", "COMMENT_TYPE_QUICK_COMMENT", "makeSendBarrageParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "content", "roomId", "", "requestId", "enterLiveSource", "makeSendMessageParams", "makeSendScreenChatParams", "style", "anchorId", "sendAudioMessage", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/AudioChatResult;", "duration", "multipart", "Lcom/bytedance/retrofit2/mime/TypedOutput;", "sendBarrage", "Lcom/bytedance/android/livesdk/chatroom/model/Barrage;", "sendTextMessage", "Lcom/bytedance/android/livesdk/chatroom/model/ChatResult;", "interactivity-api_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class b {
    private static final HashMap<String, String> c(String str, long j, String str2, String str3) {
        Map a = ak.a(new n[]{t.a("content", str), t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)), t.a("request_id", str2), t.a("enter_source", str3)});
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator it = a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return new HashMap<>(map);
    }

    private static final HashMap<String, String> d(String str, long j, String str2, String str3) {
        Map a = ak.a(new n[]{t.a("content", str), t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)), t.a("request_id", str2), t.a("enter_source", str3)});
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator it = a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return new HashMap<>(map);
    }

    public static final Observable<d<ChatResult>> a(String str, long j, String str2, String str3) {
        l.d(str, "content");
        Observable<d<ChatResult>> compose = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendTextMessage(c(str, j, str2, str3)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"));
        l.b(compose, "LiveClient.get().getServ…Util.rxSchedulerHelper())");
        return compose;
    }

    public static final Observable<d<AudioChatResult>> a(long j, long j2, TypedOutput typedOutput) {
        TypedOutput typedOutput2 = (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, "com.byted.broadcast.lite");
        l.d(typedOutput2, "multipart");
        Observable<d<AudioChatResult>> compose = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendAudioMessage(j, j2, typedOutput2).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"));
        l.b(compose, "LiveClient.get().getServ…Util.rxSchedulerHelper())");
        return compose;
    }

    public static final Observable<d<Barrage>> b(String str, long j, String str2, String str3) {
        l.d(str, "content");
        Observable<d<Barrage>> compose = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendBarrage(d(str, j, str2, str3)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"));
        l.b(compose, "LiveClient.get().getServ…Util.rxSchedulerHelper())");
        return compose;
    }
}
