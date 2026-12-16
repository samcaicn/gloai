package com.bytedance.android.livesdk.interactivity.comment.audio;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: AudioCommentApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH'¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/AudioCommentApi;", "", "updateAudioChatSwitch", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "roomId", "", "value", "", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface AudioCommentApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/room/audio_chat_setting_set/")
    Observable<com.bytedance.android.live.network.response.d<Object>> updateAudioChatSwitch(@Field("room_id") long roomId, @Field("action") int value);
}
