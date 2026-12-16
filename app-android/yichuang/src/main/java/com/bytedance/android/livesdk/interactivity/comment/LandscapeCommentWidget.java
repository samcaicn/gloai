package com.bytedance.android.livesdk.interactivity.comment;

import android.view.View;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeCommentWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/LandscapeCommentWidget;", "Lcom/bytedance/android/livesdk/interactivity/comment/CommentWidget;", "()V", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeCommentWidget extends CommentWidget {
    @Override // com.bytedance.android.livesdk.interactivity.comment.CommentWidget
    public void a(Object[] objArr) {
        super.a(objArr);
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.CommentWidget
    public void b(Object[] objArr) {
        Boolean bool;
        super.b(objArr);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")) == null) {
            bool = false;
        }
        l.b(bool, "dataCenter?.get<Boolean>….DATA_IS_ANCHOR) ?: false");
        boolean booleanValue = bool.booleanValue();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        Room room = aVar2 != null ? (Room) ZeusTransformUtils.preCheckCast(aVar2.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        if (com.bytedance.android.livesdk.utils.b.b.a(booleanValue, room != null ? room.isMediaRoom() : false)) {
            int b = ay.b(158);
            if (b % 2 != 0) {
                b--;
            }
            UIUtils.updateLayout(this.contentView, b, -3);
            UIUtils.updateLayoutMargin(this.contentView, 0, 0, 0, 0);
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 0, ay.b(8), 0, 0);
            UIUtils.updateLayout(d(), -3, ay.b(38));
        }
    }
}
