package com.bytedance.android.livesdk.banner.ad;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GameBannerWidget extends LiveRecyclableWidget {
    private boolean a;
    private Room b;
    private b c;

    public void a(Object... objArr) {
    }

    public void b(Object... objArr) {
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.a = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            ((y) ZeusTransformUtils.preCheckCast(inRoomBannerManager.a(Long.valueOf(this.b.getId())).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.banner.ad.-$$Lambda$GameBannerWidget$bSFS-aJx-t2Nn7amDjP9eyVsL1s
                public final void accept(Object obj) {
                    GameBannerWidget.this.a((InRoomBannerManager.Data) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InRoomBannerManager.Data data) throws Exception {
        a(data.getData());
    }

    public void a_() {
        this.c = null;
    }

    private void a(i iVar) {
        if (iVar == null || iVar.a() == null || iVar.a().b() == null || iVar.a().b().isEmpty()) {
            if (this.containerView != null) {
                this.containerView.removeAllViews();
                return;
            }
            return;
        }
        BannerInRoom bannerInRoom = (BannerInRoom) ZeusTransformUtils.preCheckCast(iVar.a().b().get(0), BannerInRoom.class, "com.byted.broadcast.lite");
        if (bannerInRoom == null || this.containerView == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.containerView.removeAllViews();
        if (this.c == null) {
            this.c = new b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        this.containerView.addView(this.c, new ViewGroup.LayoutParams(-1, an.a(58.0f)));
        this.c.a(bannerInRoom);
    }
}
