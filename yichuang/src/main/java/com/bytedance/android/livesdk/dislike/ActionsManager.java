package com.bytedance.android.livesdk.dislike;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.dislike.action.DislikeAction;
import com.bytedance.android.livesdk.dislike.action.FollowAction;
import com.bytedance.android.livesdk.dislike.action.IMShareAction;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.action.PkFeedbackAction;
import com.bytedance.android.livesdk.dislike.action.ScreenRecordAction;
import com.bytedance.android.livesdk.dislike.action.UnfollowAction;
import com.bytedance.android.livesdk.dislike.layout.OptionDescVO;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: ActionsManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0010J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020 H\u0002J\n\u0010!\u001a\u0004\u0018\u00010\u0016H\u0002J\n\u0010\"\u001a\u0004\u0018\u00010\u0016H\u0002J\u0006\u0010#\u001a\u00020$R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR7\u0010\u000f\u001a(\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00070\u0007\u0018\u0001 \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00120\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/ActionsManager;", "", "iOptionsDialog", "Lcom/bytedance/android/livesdk/dislike/IOptionsDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterFrom", "", "(Lcom/bytedance/android/livesdk/dislike/IOptionsDialog;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "getEnterFrom", "()Ljava/lang/String;", "getIOptionsDialog", "()Lcom/bytedance/android/livesdk/dislike/IOptionsDialog;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "showList", "", "kotlin.jvm.PlatformType", "", "getShowList", "()Ljava/util/List;", "createDislikeItem", "Lcom/bytedance/android/livesdk/dislike/NormalItem;", "createFollowItem", "createIMContactItem", "Lcom/bytedance/android/livesdk/dislike/IMContactItem;", "contact", "Lcom/bytedance/android/live/base/model/user/ContactUser;", "createLiveFeedOptionsItem", "Lcom/bytedance/android/livesdk/dislike/Item;", "createPkFeedbackItem", "bottomOptionsDialog", "", "createRecordItem", "createReportItem", "dismissDialog", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ActionsManager {
    public static final a a = new a(null);
    private final List<String> b;
    private final IOptionsDialog c;
    private final Room d;
    private final String e;

    public ActionsManager(IOptionsDialog iOptionsDialog, Room room, String str) {
        IOptionsDialog iOptionsDialog2 = (IOptionsDialog) ZeusTransformUtils.wrapperContextForParams(iOptionsDialog, IOptionsDialog.class, "com.byted.broadcast.lite");
        l.d(str, "enterFrom");
        this.c = iOptionsDialog2;
        this.d = room;
        this.e = str;
        SettingKey<ReportConfig> settingKey = LiveSettingKeys.REPORT_CONFIG;
        l.b(settingKey, "LiveSettingKeys.REPORT_CONFIG");
        ReportConfig reportConfig = (ReportConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ReportConfig.class, "com.byted.broadcast.lite");
        this.b = reportConfig != null ? reportConfig.longPressShowList : null;
    }

    /* renamed from: c, reason: from getter */
    public final Room getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final List<Item> a() {
        NormalItem a2;
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        list.add(f());
        list.add(g());
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        SettingKey<Boolean> settingKey = LiveSettingKeys.PK_FEEDBACK_ENABLE;
        l.b(settingKey, "LiveSettingKeys.PK_FEEDBACK_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.PK_FEEDBACK_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && fVar == c.f.b) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), CharSequence.class, "com.byted.broadcast.lite");
            Room room = this.d;
            if (!TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(room != null ? room.getOwnerUserId() : null, CharSequence.class, "com.byted.broadcast.lite")) && (a2 = a(false)) != null) {
                list.add(a2);
            }
        }
        if (com.bytedance.android.livesdk.chatroom.record.h.a(false, this.d)) {
            list.add(e());
        }
        return s.d((Collection) ZeusTransformUtils.preCheckCast(s.h((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")), Collection.class, "com.byted.broadcast.lite"));
    }

    private final NormalItem e() {
        List<String> list = this.b;
        if (list == null || list.contains("screen_record")) {
            return new NormalItem(new OptionDescVO(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_option_record, "drawable", "ttlive_ic_option_record"), ZeusTransformUtils.mapRes(R.string.ttlive_dislike_dialog_record, "string", "ttlive_dislike_dialog_record")), (OptionAction) ZeusTransformUtils.preCheckCast(new ScreenRecordAction(this), OptionAction.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    private final NormalItem f() {
        User owner;
        List<String> list = this.b;
        if (list != null && !list.contains("dislike")) {
            return null;
        }
        Room room = this.d;
        Boolean valueOf = (room == null || (owner = room.getOwner()) == null) ? null : Boolean.valueOf(owner.isFollowing());
        if (valueOf == null || !valueOf.booleanValue()) {
            return new NormalItem(new OptionDescVO(ZeusTransformUtils.mapRes(R.drawable.ttlive_dislike, "drawable", "ttlive_dislike"), ZeusTransformUtils.mapRes(R.string.ttlive_no_interesting, "string", "ttlive_no_interesting")), (OptionAction) ZeusTransformUtils.preCheckCast(new DislikeAction(this), OptionAction.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    private final NormalItem g() {
        User owner;
        List<String> list = this.b;
        if (list != null && !list.contains("follow")) {
            return null;
        }
        Room room = this.d;
        if (room != null && (owner = room.getOwner()) != null) {
            Room room2 = this.d;
            r1 = Boolean.valueOf(owner.isFollowingByRoomAuth(room2 != null ? room2.getRoomAuthStatus() : null));
        }
        if (l.a(r1, true)) {
            return new NormalItem(new OptionDescVO(ZeusTransformUtils.mapRes(R.drawable.ttlive_mask_layer_unfollow, "drawable", "ttlive_mask_layer_unfollow"), ZeusTransformUtils.mapRes(R.string.ttlive_cancel_follow_broadcaster, "string", "ttlive_cancel_follow_broadcaster")), (OptionAction) ZeusTransformUtils.preCheckCast(new UnfollowAction(this), OptionAction.class, "com.byted.broadcast.lite"));
        }
        return new NormalItem(new OptionDescVO(ZeusTransformUtils.mapRes(R.drawable.ttlive_mask_layer_follow, "drawable", "ttlive_mask_layer_follow"), ZeusTransformUtils.mapRes(R.string.ttlive_follow_broadcaster, "string", "ttlive_follow_broadcaster")), (OptionAction) ZeusTransformUtils.preCheckCast(new FollowAction(this), OptionAction.class, "com.byted.broadcast.lite"));
    }

    public final IMContactItem a(com.bytedance.android.live.base.model.user.e eVar) {
        l.d(eVar, "contact");
        return new IMContactItem(eVar, new IMShareAction(this, eVar));
    }

    private final NormalItem a(boolean z) {
        int mapRes;
        List<String> list = this.b;
        if (list != null && !list.contains("pk_feedback")) {
            return null;
        }
        if (z) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_long_press_bottom_dialog_pk_feedback, "drawable", "ttlive_long_press_bottom_dialog_pk_feedback");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_dislike, "drawable", "ttlive_ic_pk_dislike");
        }
        return new NormalItem(new OptionDescVO(mapRes, ZeusTransformUtils.mapRes(R.string.ttlive_pk_abnormal_title, "string", "ttlive_pk_abnormal_title")), (OptionAction) ZeusTransformUtils.preCheckCast(new PkFeedbackAction(this), OptionAction.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        IOptionsDialog iOptionsDialog = this.c;
        if (iOptionsDialog != null) {
            iOptionsDialog.dismiss();
        }
    }

    /* compiled from: ActionsManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/ActionsManager$Companion;", "", "()V", "BLOCK_VIDEOS_CLICK_BACK", "", "CLICK_METHOD_BLANK", "CLICK_METHOD_BUTTON", "DISLIKE", "EXIT_TRANS_LAYER", "FOLLOW", "MESSAGE", "PK_FEEDBACK", "REPORT", "SCREEN_RECORD", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.dislike.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
