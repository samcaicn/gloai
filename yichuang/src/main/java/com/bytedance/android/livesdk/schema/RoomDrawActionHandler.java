package com.bytedance.android.livesdk.schema;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.monitor.a;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.livesdk.chatroom.utils.q;
import com.bytedance.android.livesdk.schema.model.RoomDrawSchemaModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: RoomDrawActionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/schema/RoomDrawActionHandler;", "Lcom/bytedance/android/livesdk/schema/interfaces/ISchemaHandler;", "Lcom/bytedance/android/livesdk/schema/model/RoomDrawSchemaModel;", "()V", "canHandle", "", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "handle", "context", "Landroid/content/Context;", "model", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomDrawActionHandler implements com.bytedance.android.livesdk.schema.interfaces.d<RoomDrawSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public /* synthetic */ boolean handle(Context context, Uri uri, RoomDrawSchemaModel roomDrawSchemaModel) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri, (RoomDrawSchemaModel) ZeusTransformUtils.preCheckCast(roomDrawSchemaModel, RoomDrawSchemaModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.d
    public boolean canHandle(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        return kotlin.e.n.b(host, "webcast_room_draw", false, 2, (Object) null);
    }

    public boolean a(Context context, Uri uri, RoomDrawSchemaModel roomDrawSchemaModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("from_coin_task");
        HashMap hashMap = new HashMap();
        String queryParameter2 = uri.getQueryParameter("enter_from_merge");
        if (queryParameter2 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("enter_from_merge", queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter("enter_method");
        if (queryParameter3 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("enter_method", queryParameter3);
        }
        String queryParameter4 = uri.getQueryParameter(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID);
        if (queryParameter4 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID, queryParameter4);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.EXTRA_OPEN_GIFT_PANEL_PAGE_TYPE, String.valueOf(1));
        }
        String queryParameter5 = uri.getQueryParameter(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE);
        if (queryParameter5 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.ENTER_LIVE_POP_TYPE, queryParameter5);
        }
        String queryParameter6 = uri.getQueryParameter(ILiveRoomPlayFragment.FORCE_IS_DRAW);
        if (queryParameter6 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.FORCE_IS_DRAW, queryParameter6);
        }
        String queryParameter7 = uri.getQueryParameter(ILiveRoomPlayFragment.EXTRA_TASK_TOKEN);
        if (queryParameter7 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.EXTRA_TASK_TOKEN, queryParameter7);
        }
        String queryParameter8 = uri.getQueryParameter(ILiveRoomPlayFragment.EXTRA_TASK_TIMER_INTERVAL);
        if (queryParameter8 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.EXTRA_TASK_TIMER_INTERVAL, queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter(ILiveRoomPlayFragment.EXTRA_TASK_LEFT_TIMES);
        if (queryParameter9 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(ILiveRoomPlayFragment.EXTRA_TASK_LEFT_TIMES, queryParameter9);
        }
        if (queryParameter != null) {
            CoinTaskStatus coinTaskStatus = CoinTaskStatus.UNKNOWN;
            String queryParameter10 = uri.getQueryParameter("task_status");
            if (queryParameter10 != null) {
                coinTaskStatus = CoinTaskStatus.INSTANCE.from(queryParameter10);
            }
            q.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new com.bytedance.android.livesdk.chatroom.n.e("164001", coinTaskStatus), (ILiveCallback) ZeusTransformUtils.preCheckCast(new a(uri, context2), ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            q.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return true;
    }

    /* compiled from: RoomDrawActionHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/schema/RoomDrawActionHandler$handle$10", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "onFailed", "", "throwable", "", "onSuccess", "data", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.schema.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements ILiveCallback<OpenRoom> {
        final /* synthetic */ Uri a;
        final /* synthetic */ Context b;

        a(Uri uri, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = uri;
            this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.android.livesdkapi.service.ILiveCallback
        public /* synthetic */ void onSuccess(OpenRoom openRoom) {
            a((OpenRoom) ZeusTransformUtils.preCheckCast(openRoom, OpenRoom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(OpenRoom openRoom) {
            kotlin.jvm.internal.l.d(openRoom, "data");
            com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a(a.a.b, g.b.a, "金币任务进房成功", this.a.toString(), "RoomDrawActionHandler", (JSONObject) null, 32, (Object) null);
        }

        @Override // com.bytedance.android.livesdkapi.service.ILiveCallback
        public void onFailed(Throwable throwable) {
            kotlin.jvm.internal.l.d(throwable, "throwable");
            com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor.a(a.a.b, g.b.g, "金币任务进房获取房间信息失败", this.a.toString(), "RoomDrawActionHandler", (JSONObject) null, 32, (Object) null);
            UIToastUtil.a.a(this.b, "进入直播间失败，请稍后重试", 0, true);
        }
    }
}
