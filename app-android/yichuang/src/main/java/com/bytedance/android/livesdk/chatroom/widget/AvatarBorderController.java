package com.bytedance.android.livesdk.chatroom.widget;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.et;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* compiled from: AvatarBorderController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\u0006\u0010\u0011\u001a\u00020\tJ\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/AvatarBorderController;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "anchorId", "", "onUpdateAvatarBorder", "Lkotlin/Function1;", "Lcom/bytedance/android/live/base/model/ImageModel;", "", "(Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAnchorId", "()Ljava/lang/String;", "getMessageManager", "()Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "getOnUpdateAvatarBorder", "()Lkotlin/jvm/functions/Function1;", "dispose", "onMessage", "msg", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.widget.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AvatarBorderController implements com.ss.ugc.live.b.a.c_.g {
    private final com.ss.ugc.live.b.a.c_.d a;
    private final String b;
    private final Function1<ImageModel, ab> c;

    public AvatarBorderController(com.ss.ugc.live.b.a.c_.d dVar, String str, Function1<? super ImageModel, ab> function1) {
        com.ss.ugc.live.b.a.c_.d dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        Function1<ImageModel, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(dVar2, "messageManager");
        kotlin.jvm.internal.l.d(str, "anchorId");
        kotlin.jvm.internal.l.d(function12, "onUpdateAvatarBorder");
        this.a = dVar2;
        this.b = str;
        this.c = function12;
        dVar2.a(MessageType.USER_PRIVILEGE_CHANGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "msg");
        if (ZeusTransformUtils.instanceOf(bVar2, et.class) && ((et) ZeusTransformUtils.preCheckCast(bVar2, et.class, "com.byted.broadcast.lite")).a == et.a.AvatarBorder.c && kotlin.jvm.internal.l.a(((et) ZeusTransformUtils.preCheckCast(bVar2, et.class, "com.byted.broadcast.lite")).b, this.b)) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_UNIFIED_HEADER_AND_BORDER_SIZE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…ED_HEADER_AND_BORDER_SIZE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…DER_AND_BORDER_SIZE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.c.invoke(((et) ZeusTransformUtils.preCheckCast(bVar2, et.class, "com.byted.broadcast.lite")).d);
            } else {
                this.c.invoke(((et) ZeusTransformUtils.preCheckCast(bVar2, et.class, "com.byted.broadcast.lite")).c);
            }
        }
    }

    public final void a() {
        this.a.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }
}
