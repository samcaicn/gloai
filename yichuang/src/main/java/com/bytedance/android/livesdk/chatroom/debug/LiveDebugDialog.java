package com.bytedance.android.livesdk.chatroom.debug;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.uikit.dialog.b;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.debug.DebugAdapter;
import com.bytedance.android.livesdk.debug.DebugItem;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ew;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.depend.model.live.GameExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmClassMappingKt;

/* compiled from: LiveDebugDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "copyToClipBoard", "", "text", "", "getDebugItemList", "", "Lcom/bytedance/android/livesdk/debug/DebugItem;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "tryGetPluginVersionCode", "", "tryGetProcessName", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.debug.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDebugDialog extends DialogFragment {
    private HashMap a;

    public View a(int i2) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.a.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.a.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_debug_dialog, "layout", "ttlive_debug_dialog"), container, false, "com.byted.broadcast.lite");
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!com.bytedance.android.livesdk.utils.k.a()) {
            dismiss();
            return;
        }
        View a2 = a(ZeusTransformUtils.mapRes(R.id.ttlive_back, "id", "ttlive_back"));
        if (a2 != null) {
            a2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new z(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.qrcodeImg, "id", "qrcodeImg")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new aa(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ttlive_recyclerView, "id", "ttlive_recyclerView")), RecyclerView.class, "com.byted.broadcast.lite");
        if (recyclerView != null) {
            recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(new DebugAdapter(b()), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class z implements View.OnClickListener {
        z() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveDebugDialog.this.dismiss();
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class aa implements View.OnClickListener {
        aa() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                Class forName = ZeusTransformUtils.forName("com.bytedance.android.ttlivesdk.qrscan.QRScanUtil$Companion", "com.byted.broadcast.lite");
                Method declaredMethod = forName.getDeclaredMethod("startQRScan", Activity.class);
                kotlin.jvm.internal.l.b(forName, "qrClazz");
                declaredMethod.invoke(JvmClassMappingKt.getKotlinClass(forName).d(), (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
                LiveDebugDialog.this.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Window window;
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_CommonRightDialog, "style", "ttlive_CommonRightDialog"));
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.l.b(onCreateDialog, "super.onCreateDialog(savedInstanceState)");
        if (onCreateDialog != null && (window = onCreateDialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        return onCreateDialog;
    }

    private final List<DebugItem> b() {
        String str;
        String str2;
        Room currentRoom;
        List<DebugItem> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        list.add(new DebugItem("直播间显示Debug信息浮窗（下次生效）", false, (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(a.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_WEBVIEW_CONSOLE_JS_INJECT;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…WEBVIEW_CONSOLE_JS_INJECT");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…W_CONSOLE_JS_INJECT.value");
        list.add(new DebugItem("直播WebView注入vConsole", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(l.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("打开直播Settings配置", (View.OnClickListener) ZeusTransformUtils.preCheckCast(new s(), View.OnClickListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("打开直播JSBridge调试页面", (View.OnClickListener) ZeusTransformUtils.preCheckCast(new t(), View.OnClickListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("打开WebView", "", "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new u(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("Schema测试", "", "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new v(), DebugItem.a.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIVE_WEBVIEW_DEBUG_ENABLE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_WEBVIEW_DEBUG_ENABLE");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.LI…EBVIEW_DEBUG_ENABLE.value");
        list.add(new DebugItem("直播开启WebView调试", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(w.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey3 = LiveConfigSettingKeys.LIVE_WEBVIEW_OFFLINE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_WEBVIEW_OFFLINE_ENABLE");
        Object value3 = settingKey3.getValue();
        kotlin.jvm.internal.l.b(value3, "LiveConfigSettingKeys.LI…VIEW_OFFLINE_ENABLE.value");
        list.add(new DebugItem("直播开启WebView离线化(需要宿主同时开启)", ((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(x.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("直播间强制使用Http(下次进入直播间生效)", false, (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(y.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey4 = LiveConfigSettingKeys.LIVE_WS_MESSAGE_DECODE_UPLOAD_LARK_CLOUD;
        kotlin.jvm.internal.l.b(settingKey4, "LiveConfigSettingKeys.LI…_DECODE_UPLOAD_LARK_CLOUD");
        Object value4 = settingKey4.getValue();
        kotlin.jvm.internal.l.b(value4, "LiveConfigSettingKeys.LI…E_UPLOAD_LARK_CLOUD.value");
        list.add(new DebugItem("直播长连接消息解码后上传", ((Boolean) ZeusTransformUtils.preCheckCast(value4, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(b.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey5 = LiveConfigSettingKeys.LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM;
        kotlin.jvm.internal.l.b(settingKey5, "LiveConfigSettingKeys.LI…MESSAGE_FILTER_OTHER_ROOM");
        Object value5 = settingKey5.getValue();
        kotlin.jvm.internal.l.b(value5, "LiveConfigSettingKeys.LI…E_FILTER_OTHER_ROOM.value");
        list.add(new DebugItem("直播间消息过滤其他房间消息", ((Boolean) ZeusTransformUtils.preCheckCast(value5, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(c.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("弹出AlertDialog", (View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("关注同步授权Dialog（主播）", (View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("关注同步授权Dialog(观众,有状态检查)", (View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey6 = LiveConfigSettingKeys.SAAS_FOLLOW_AUTH_FREQ_DISABLE;
        kotlin.jvm.internal.l.b(settingKey6, "LiveConfigSettingKeys.SA…_FOLLOW_AUTH_FREQ_DISABLE");
        Object value6 = settingKey6.getValue();
        kotlin.jvm.internal.l.b(value6, "LiveConfigSettingKeys.SA…W_AUTH_FREQ_DISABLE.value");
        list.add(new DebugItem("关注同步授权频控屏蔽", ((Boolean) ZeusTransformUtils.preCheckCast(value6, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(g.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey7 = LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey7, "LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE");
        Object value7 = settingKey7.getValue();
        kotlin.jvm.internal.l.b(value7, "LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE.value");
        list.add(new DebugItem("Mock引导授权请求", ((Boolean) ZeusTransformUtils.preCheckCast(value7, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(h.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        SettingKey<Boolean> settingKey8 = LiveConfigSettingKeys.LIVE_AIRDROP_ENTRANCE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey8, "LiveConfigSettingKeys.LIVE_AIRDROP_ENTRANCE_ENABLE");
        Object value8 = settingKey8.getValue();
        kotlin.jvm.internal.l.b(value8, "LiveConfigSettingKeys.LI…ROP_ENTRANCE_ENABLE.value");
        list.add(new DebugItem("空投礼物入口开关(仅录屏直播间)", ((Boolean) ZeusTransformUtils.preCheckCast(value8, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(i.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite")));
        IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
        String openId = iAuthAbility.getOpenId();
        String accessToken = iAuthAbility.getAccessToken();
        com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
        if (mVar == null || (currentRoom = mVar.getCurrentRoom()) == null || (str = String.valueOf(currentRoom.getRoomId())) == null) {
            str = "";
        }
        list.add(new DebugItem(DefaultLivePlayerActivity.ROOM_ID, str, "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new j(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("token info", openId + "::" + accessToken, "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new k(), DebugItem.a.class, "com.byted.broadcast.lite")));
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || (str2 = appLog.getDid()) == null) {
            str2 = "";
        }
        list.add(new DebugItem("bd_did", str2, "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new m(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("appId&hostAppId", String.valueOf(TTLiveSDKContext.getHostService().a().appId()) + ":" + TTLiveSDKContext.getHostService().a().hostAppId(), "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new n(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("sdk_version", "2.1.1.4", "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new o(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("sdk_githash", "82173eb", "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new p(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("plugin_versionCode", String.valueOf(c()), "", (DebugItem.a) ZeusTransformUtils.preCheckCast(new q(), DebugItem.a.class, "com.byted.broadcast.lite")));
        list.add(new DebugItem("process", d(), "unknown", (DebugItem.a) ZeusTransformUtils.preCheckCast(new r(), DebugItem.a.class, "com.byted.broadcast.lite")));
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements CompoundButton.OnCheckedChangeListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.DEBUG_INFO_IN_ROOM, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements CompoundButton.OnCheckedChangeListener {
        public static final l a = new l();

        l() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_WEBVIEW_CONSOLE_JS_INJECT, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Fragment createLiveSettingFragment;
            ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
            if (saaSInternalService == null || (createLiveSettingFragment = saaSInternalService.createLiveSettingFragment()) == null) {
                return;
            }
            ((LinearLayout) ZeusTransformUtils.preCheckCast(LiveDebugDialog.this.a(ZeusTransformUtils.mapRes(R.id.debug_container, "id", "debug_container")), LinearLayout.class, "com.byted.broadcast.lite")).removeAllViews();
            LiveDebugDialog.this.getChildFragmentManager().beginTransaction().replace(ZeusTransformUtils.mapRes(R.id.debug_container, "id", "debug_container"), createLiveSettingFragment).commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TTLiveSDKContext.getHostService().f().openLiveBrowser("http://s3.bytecdn.cn/ies/webcast/pages/jsb/index.html#/", new Bundle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$5", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class u implements DebugItem.a {
        u() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            TTLiveSDKContext.getHostService().f().openLiveBrowser(str, new Bundle(), (Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$6", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v implements DebugItem.a {
        v() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).prepareRemoteDebug(str);
            if (((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str)) {
                LiveDebugDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w implements CompoundButton.OnCheckedChangeListener {
        public static final w a = new w();

        w() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_WEBVIEW_DEBUG_ENABLE, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class x implements CompoundButton.OnCheckedChangeListener {
        public static final x a = new x();

        x() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_WEBVIEW_OFFLINE_ENABLE, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y implements CompoundButton.OnCheckedChangeListener {
        public static final y a = new y();

        y() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_ROOM_MESSAGE_FORCE_HTTP, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements CompoundButton.OnCheckedChangeListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_WS_MESSAGE_DECODE_UPLOAD_LARK_CLOUD, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements CompoundButton.OnCheckedChangeListener {
        public static final c a = new c();

        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("aaaaaa", CharSequence.class, "com.byted.broadcast.lite"));
            textView.setTextColor(-1);
            new b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite")).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Map a = ak.a(new kotlin.n[]{kotlin.t.a("scene", "create"), kotlin.t.a("auth", "scope")});
            IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context, "context!!");
            iInternalFollowTool.showFollowSyncDialog(context, a).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.debug.b.e.1
                public /* synthetic */ void accept(Object obj) {
                    a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
                }

                public final void a(Boolean bool) {
                    kotlin.jvm.internal.l.b(bool, "it");
                    au.a(bool.booleanValue() ? "授权成功" : "授权失败");
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            com.bytedance.android.livesdk.user.XTFollowSyncUtils oVar = com.bytedance.android.livesdk.user.XTFollowSyncUtils.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveDebugDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context, "context!!");
            kotlin.jvm.internal.l.b(b, "userId");
            oVar.a(context, b).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.debug.b.f.1
                public /* synthetic */ void accept(Object obj) {
                    a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
                }

                public final void a(Boolean bool) {
                    kotlin.jvm.internal.l.b(bool, "it");
                    au.a(bool.booleanValue() ? "授权成功" : "授权失败");
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements CompoundButton.OnCheckedChangeListener {
        public static final g a = new g();

        g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.SAAS_FOLLOW_AUTH_FREQ_DISABLE, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements CompoundButton.OnCheckedChangeListener {
        public static final h a = new h();

        h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE, String.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "value", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements CompoundButton.OnCheckedChangeListener {
        public static final i a = new i();

        i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            kotlin.jvm.internal.l.d(compoundButton, "<anonymous parameter 0>");
            com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.LIVE_AIRDROP_ENTRANCE_ENABLE, String.valueOf(z));
            GameExtraInfo gameExtraInfo = new GameExtraInfo();
            gameExtraInfo.gameKind = 3;
            gameExtraInfo.kind = 2002;
            gameExtraInfo.gameId = 2000001L;
            if (z) {
                gameExtraInfo.status = 2;
            } else {
                gameExtraInfo.status = 0;
            }
            com.ss.ugc.live.b.a.c_.d a2 = ba.a();
            if (a2 != null) {
                a2.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(ew.a(gameExtraInfo), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), true);
            }
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$18", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements DebugItem.a {
        j() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            LiveDebugDialog.this.a(str);
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$19", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements DebugItem.a {
        k() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            LiveDebugDialog.this.a(str);
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$20", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements DebugItem.a {
        m() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            LiveDebugDialog.this.a(str);
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$21", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements DebugItem.a {
        n() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            LiveDebugDialog.this.a(str);
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$22", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements DebugItem.a {
        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
        }

        o() {
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$23", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p implements DebugItem.a {
        p() {
        }

        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
            LiveDebugDialog.this.a(str);
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$24", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q implements DebugItem.a {
        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
        }

        q() {
        }
    }

    /* compiled from: LiveDebugDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/debug/LiveDebugDialog$getDebugItemList$25", "Lcom/bytedance/android/livesdk/debug/DebugItem$OnEditTextSave;", "onSave", "", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.b$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r implements DebugItem.a {
        @Override // com.bytedance.android.livesdk.debug.DebugItem.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "text");
        }

        r() {
        }
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "text");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        ClipboardManager clipboardManager = (ClipboardManager) ZeusTransformUtils.preCheckCast(context != null ? context.getSystemService("clipboard") : null, ClipboardManager.class, "com.byted.broadcast.lite");
        ClipData newPlainText = ClipData.newPlainText((CharSequence) ZeusTransformUtils.preCheckCast("Label", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(newPlainText, "ClipData.newPlainText(\"Label\", text)");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
        au.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "已复制到剪切板");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int c() {
        /*
            r11 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.debug.b> r0 = com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = -1
            kotlin.o$a r3 = kotlin.o.a     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r0, r1)     // Catch: java.lang.Throwable -> L8d
            com.bytedance.android.livesdk.chatroom.debug.b r3 = (com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog) r3     // Catch: java.lang.Throwable -> L8d
            java.lang.String r3 = "com.bytedance.mira.Mira"
            java.lang.Class r3 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r3, r1)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r4 = "getInstalledPluginVersion"
            r5 = 1
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L8d
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r8 = 0
            r6[r8] = r7     // Catch: java.lang.Throwable -> L8d
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r6)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "com.ixigua.openliveplugin"
            r4[r8] = r6     // Catch: java.lang.Throwable -> L8d
            r6 = 0
            java.lang.Object r4 = r3.invoke(r6, r4)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Int"
            if (r4 == 0) goto L87
            java.lang.Class<java.lang.Integer> r9 = java.lang.Integer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r9, r1)     // Catch: java.lang.Throwable -> L8d
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L8d
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L8d
            if (r4 >= 0) goto L5f
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L5d
            java.lang.String r10 = "com.bytedance.android.openlive.plugin"
            r9[r8] = r10     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r9 = r3.invoke(r6, r9)     // Catch: java.lang.Throwable -> L5d
            if (r9 == 0) goto L57
            java.lang.Class<java.lang.Integer> r10 = java.lang.Integer.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch: java.lang.Throwable -> L5d
            int r4 = r9.intValue()     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L57:
            kotlin.u r3 = new kotlin.u     // Catch: java.lang.Throwable -> L5d
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L5d
            throw r3     // Catch: java.lang.Throwable -> L5d
        L5d:
            r3 = move-exception
            goto L8f
        L5f:
            if (r4 >= 0) goto L81
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L5d
            java.lang.String r9 = "com.ss.android.openliveplugin"
            r5[r8] = r9     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r3 = r3.invoke(r6, r5)     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L7b
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L5d
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L5d
            r4 = r3
            goto L81
        L7b:
            kotlin.u r3 = new kotlin.u     // Catch: java.lang.Throwable -> L5d
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L5d
            throw r3     // Catch: java.lang.Throwable -> L5d
        L81:
            kotlin.ab r3 = kotlin.ab.a     // Catch: java.lang.Throwable -> L5d
            kotlin.o.f(r3)     // Catch: java.lang.Throwable -> L5d
            goto L98
        L87:
            kotlin.u r3 = new kotlin.u     // Catch: java.lang.Throwable -> L8d
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L8d
            throw r3     // Catch: java.lang.Throwable -> L8d
        L8d:
            r3 = move-exception
            r4 = -1
        L8f:
            kotlin.o$a r5 = kotlin.o.a
            java.lang.Object r3 = kotlin.p.a(r3)
            kotlin.o.f(r3)
        L98:
            if (r4 != r2) goto Lb9
            kotlin.o$a r2 = kotlin.o.a     // Catch: java.lang.Throwable -> Laf
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r0, r1)     // Catch: java.lang.Throwable -> Laf
            com.bytedance.android.livesdk.chatroom.debug.b r0 = (com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog) r0     // Catch: java.lang.Throwable -> Laf
            com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils r0 = com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils.INSTANCE     // Catch: java.lang.Throwable -> Laf
            long r0 = r0.getPluginVersionCode()     // Catch: java.lang.Throwable -> Laf
            int r4 = (int) r0     // Catch: java.lang.Throwable -> Laf
            kotlin.ab r0 = kotlin.ab.a     // Catch: java.lang.Throwable -> Laf
            kotlin.o.f(r0)     // Catch: java.lang.Throwable -> Laf
            goto Lb9
        Laf:
            r0 = move-exception
            kotlin.o$a r1 = kotlin.o.a
            java.lang.Object r0 = kotlin.p.a(r0)
            kotlin.o.f(r0)
        Lb9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.debug.LiveDebugDialog.c():int");
    }

    private final String d() {
        String curProcessName = ProcessUtils.getCurProcessName((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (curProcessName == null) {
            curProcessName = "";
        }
        int a2 = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(curProcessName, CharSequence.class, "com.byted.broadcast.lite"), ":", 0, false, 6, (Object) null);
        if (a2 < 0) {
            return "main";
        }
        Objects.requireNonNull(curProcessName, "null cannot be cast to non-null type java.lang.String");
        String substring = curProcessName.substring(a2);
        kotlin.jvm.internal.l.c(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
