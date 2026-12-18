package com.bytedance.android.livesdk.chatroom.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.platform.depend.user.IUploadAvatarTaskCallback;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.message.model.dw;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RadioViewPresenter extends n<a> implements IUploadAvatarTaskCallback, com.ss.ugc.live.b.a.c_.g {
    private Context a;
    private Room b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private interface UploadCoverApi {
        @POST("/webcast/room/upload/image_with_risk/")
        Single<com.bytedance.android.live.network.response.d<Object>> upload(@Body TypedOutput typedOutput, @Query("room_id") long j, @Query("user_id") String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(by byVar);

        void a(String str);

        void b();

        void c();

        void d();
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.user.IUploadAvatarTaskCallback
    public void onCancel() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public RadioViewPresenter(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((RadioViewPresenter) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.ROOM_IMG_MESSAGE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), this);
        }
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.c.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, dw.class)) {
            dw dwVar = (dw) ZeusTransformUtils.preCheckCast(bVar2, dw.class, "com.byted.broadcast.lite");
            int i = (int) dwVar.a;
            if (i == 1) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(dwVar.b);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d();
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, by.class)) {
            by byVar = (by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite");
            if (this.b == null || !TextUtils.equals(byVar.a.getId(), this.b.getOwnerUserId())) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(byVar);
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.user.IUploadAvatarTaskCallback
    public void onUploadAvatarSuccess(com.bytedance.android.live.base.model.user.j jVar) {
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b();
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.user.IUploadAvatarTaskCallback
    public void onUploadAvatarFail(Throwable th) {
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c();
    }
}
