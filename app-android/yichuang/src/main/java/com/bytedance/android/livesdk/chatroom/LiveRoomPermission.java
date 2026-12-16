package com.bytedance.android.livesdk.chatroom;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: LiveRoomPermission.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0005R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission;", "", "id", "", IHostAction.BUNDLE_TITLE, "", "desc", "shortTitle", "type", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getDesc", "()Ljava/lang/String;", "getId", "()I", "getShortTitle", "getTitle", "getType", "getToastTextForNoQuantity", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRoomPermission {
    public static final Companion a = new Companion(null);
    private static final LiveRoomPermission g;
    private static final LiveRoomPermission h;
    private static final LiveRoomPermission i;
    private static final LiveRoomPermission j;
    private static final LiveRoomPermission k;
    private static final LiveRoomPermission l;
    private static final LiveRoomPermission m;
    private static final LiveRoomPermission n;
    private static final LiveRoomPermission o;
    private static final LiveRoomPermission p;
    private static final List<LiveRoomPermission> q;
    private static final List<LiveRoomPermission> r;
    private final int b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;

    private LiveRoomPermission(int i2, String str, String str2, String str3, @Companion.PermissionType int i3) {
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i3;
    }

    /* synthetic */ LiveRoomPermission(int i2, String str, String str2, String str3, int i3, int i4, kotlin.jvm.internal.g gVar) {
        this(i2, str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? str : str3, (i4 & 16) != 0 ? 0 : i3);
    }

    /* renamed from: getType, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* compiled from: LiveRoomPermission.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001/B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u0019J&\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00042\b\b\u0002\u0010*\u001a\u00020\u0019J\u0014\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0016\u0010.\u001a\u00020,2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u000e\u0010 \u001a\u00020!X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0019X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\r¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission$Companion;", "", "()V", "ALL", "", "Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission;", "getALL", "()Ljava/util/List;", "ALL_CONSIDERING_ANCHOR_AB", "", "getALL_CONSIDERING_ANCHOR_AB", "BAN_SEND_MESSAGE", "getBAN_SEND_MESSAGE", "()Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission;", "GIFT_VOTE", "getGIFT_VOTE", "MODIFY_BLOCK_WORDS", "getMODIFY_BLOCK_WORDS", "OPERATE_DENY_LIST", "getOPERATE_DENY_LIST", "OPERATE_LINK_GUEST", "getOPERATE_LINK_GUEST", "OPERATE_PLUGIN", "getOPERATE_PLUGIN", "PRIVILEGE_AGENT", "", "PROMPT", "getPROMPT", "SEND_BARRAGE", "getSEND_BARRAGE", "SEND_DANMUKU", "getSEND_DANMUKU", "TAG", "", "TYPE_NORMAL", "TYPE_SPECIAL", "WISH_LIST", "getWISH_LIST", "getPermissionById", "id", "getPermissionList", "privileges", "type", "hasAnyNormalManageButton", "", "permissions", "isAgentOfAdmin", "PermissionType", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {

        /* compiled from: LiveRoomPermission.kt */
        @Retention(RetentionPolicy.RUNTIME)
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/LiveRoomPermission$Companion$PermissionType;", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public @interface PermissionType {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveRoomPermission a() {
            return LiveRoomPermission.k;
        }
    }

    static {
        String str = null;
        String str2 = null;
        int i2 = 0;
        int i3 = 28;
        kotlin.jvm.internal.g gVar = null;
        LiveRoomPermission liveRoomPermission = new LiveRoomPermission(5, "禁言", str, str2, i2, i3, gVar);
        g = liveRoomPermission;
        String str3 = null;
        LiveRoomPermission liveRoomPermission2 = new LiveRoomPermission(6, "拉黑", null, str3, 0, 28, null);
        h = liveRoomPermission2;
        LiveRoomPermission liveRoomPermission3 = new LiveRoomPermission(11, "发弹幕", str, str2, i2, i3, gVar);
        i = liveRoomPermission3;
        String str4 = null;
        kotlin.jvm.internal.g gVar2 = null;
        LiveRoomPermission liveRoomPermission4 = new LiveRoomPermission(4, "设置屏蔽词", str3, str4, 0, 28, gVar2);
        j = liveRoomPermission4;
        LiveRoomPermission liveRoomPermission5 = new LiveRoomPermission(7, "操作连线嘉宾", null, null, 0, 28, null);
        k = liveRoomPermission5;
        LiveRoomPermission liveRoomPermission6 = new LiveRoomPermission(2, "提词", "直播中能向你发送消息，仅你可见", str4, 1, 8, gVar2);
        l = liveRoomPermission6;
        LiveRoomPermission liveRoomPermission7 = new LiveRoomPermission(9, "心愿单控制", "直播中能帮你创建、修改心愿单内容", "心愿单", 1);
        m = liveRoomPermission7;
        LiveRoomPermission liveRoomPermission8 = new LiveRoomPermission(8, "礼物投票控制", "直播中能帮你创建、结束礼物投票", "礼物投票", 1);
        n = liveRoomPermission8;
        LiveRoomPermission liveRoomPermission9 = new LiveRoomPermission(10, "小插件控制", "直播中能帮你开启、关闭小插件", "小插件", 1);
        o = liveRoomPermission9;
        LiveRoomPermission liveRoomPermission10 = new LiveRoomPermission(13, "发弹幕", "可通过管理员弹幕进行直播控场", "发弹幕", 1);
        p = liveRoomPermission10;
        List<LiveRoomPermission> c = s.c(new LiveRoomPermission[]{liveRoomPermission, liveRoomPermission2, liveRoomPermission3, liveRoomPermission4, liveRoomPermission5, liveRoomPermission10, liveRoomPermission6, liveRoomPermission7, liveRoomPermission8, liveRoomPermission9});
        q = c;
        List<LiveRoomPermission> d = s.d((Collection) ZeusTransformUtils.preCheckCast(c, Collection.class, "com.byted.broadcast.lite"));
        l.b(LiveSettingKeys.LIVE_TELEPROMPTER_ENABLED, "LiveSettingKeys.LIVE_TELEPROMPTER_ENABLED");
        if (!l.a((Boolean) ZeusTransformUtils.preCheckCast(r2.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            d.remove(liveRoomPermission6);
        }
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN;
        l.b(settingKey, "LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN");
        if (true ^ l.a((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            d.remove(liveRoomPermission10);
        } else {
            d.remove(liveRoomPermission3);
        }
        r = d;
    }
}
