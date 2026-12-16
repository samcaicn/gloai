package com.bytedance.android.livesdk.microom;

import android.view.View;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MicRoomBackupRoomWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001f\u0010\u0007\u001a\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomBackupRoomWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "mCoverView", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveRoundImageView;", "getLayoutId", "", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MicRoomBackupRoomWidget extends LiveRecyclableWidget {
    private LiveRoundImageView a;

    public void a_() {
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_mic_room_backup_widget, "layout", "ttlive_mic_room_backup_widget");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.backup_cover, "id", "backup_cover"));
        l.b(findViewById, "contentView.findViewById(R.id.backup_cover)");
        this.a = (LiveRoundImageView) ZeusTransformUtils.preCheckCast(findViewById, LiveRoundImageView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        OfficialChannelInfo officialChannelInfo;
        User user;
        ImageModel imageModel = null;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        LiveRoundImageView liveRoundImageView = this.a;
        if (liveRoundImageView == null) {
            l.c("mCoverView");
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(liveRoundImageView, ImageView.class, "com.byted.broadcast.lite");
        if (room != null && (officialChannelInfo = room.officialChannelInfo) != null && (user = officialChannelInfo.livingUser) != null) {
            imageModel = user.getAvatarLarge();
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, imageModel);
    }
}
