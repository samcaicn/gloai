package com.bytedance.android.livesdk.customize;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.InternalFollowSyncContentConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.FollowToolUtil;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.Action;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: InternalFollowTool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J4\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J4\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00190\u0016H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002J\u001c\u0010\u001e\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0016J*\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0016J \u0010!\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/customize/InternalFollowTool;", "Lcom/bytedance/android/live/customize/IInternalFollowTool;", "()V", "getActionList", "", "Lcom/bytedance/android/uicomponent/modaldialog/Action;", "context", "Landroid/content/Context;", "ob", "Lio/reactivex/subjects/PublishSubject;", "", "logExtra", "", "", "getUnFollowDialogText", "Lio/reactivex/Observable;", "openUserId", "makeFollowByRoom", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "paramBuilder", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/user/FollowParams;", "makeUnFollowByRoom", "Lcom/bytedance/android/livesdk/user/UnFollowParams;", "sendLog", "", "key", "params", "shouldTreatAsFollowed", "followPair", "showFollowSyncDialog", "showToastWithFollowStateSyncCheck", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InternalFollowTool implements IInternalFollowTool {
    public InternalFollowTool() {
        e.a((Class<IService>) IInternalFollowTool.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void access$sendLog(InternalFollowTool internalFollowTool, String str, Map map) {
        internalFollowTool.sendLog(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public Observable<FollowPair> makeFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends com.bytedance.android.livesdk.user.b> paramBuilder) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(paramBuilder, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function1, "paramBuilder");
        return d.a(context2, room, function1);
    }

    public Observable<FollowPair> makeUnFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends j> paramBuilder) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(paramBuilder, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function1, "paramBuilder");
        return d.b(context2, room, function1);
    }

    public void showToastWithFollowStateSyncCheck(Context context, Room room, FollowPair followPair) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(room, "room");
        l.d(followPair, "followPair");
        d.a(context2, room, followPair);
    }

    public boolean shouldTreatAsFollowed(Room room, FollowPair followPair) {
        return d.a(room, followPair);
    }

    public Observable<Boolean> showFollowSyncDialog(Context context, Map<String, String> logExtra) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(logExtra, Map.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(map, "logExtra");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_inner_follow_sync_dialog, "layout", "ttlive_inner_follow_sync_dialog"), (ViewGroup) null, false, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        SettingKey<InternalFollowSyncContentConfig> settingKey = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
        l.b(settingKey, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
        InternalFollowSyncContentConfig internalFollowSyncContentConfig = (InternalFollowSyncContentConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), InternalFollowSyncContentConfig.class, "com.byted.broadcast.lite");
        l.b(textView, "contentTv");
        String a2 = internalFollowSyncContentConfig.getA();
        String appName = TTLiveSDKContext.getHostService().a().appName();
        l.b(appName, "TTLiveSDKContext.getHost…().appContext().appName()");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(n.a(a2, "{host}", appName, false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"));
        PublishSubject<Boolean> create = PublishSubject.create();
        l.b(create, "PublishSubject.create<Boolean>()");
        new b.a(context2).a(inflate).a(getActionList(context2, create, map)).b(false).c(false).a(false).k();
        sendLog("livesdk_relationships_authorization_popup_show", map);
        return (Observable) ZeusTransformUtils.preCheckCast(create, Observable.class, "com.byted.broadcast.lite");
    }

    public Observable<String> getUnFollowDialogText(String openUserId) {
        l.d(openUserId, "openUserId");
        Observable<String> just = Observable.just(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_un_follow_title, "string", "ttlive_live_profile_un_follow_title")));
        l.b(just, "Observable.just(ResUtil.…profile_un_follow_title))");
        return just;
    }

    private final List<com.bytedance.android.uicomponent.modaldialog.Action> getActionList(Context context, PublishSubject<Boolean> ob, Map<String, String> logExtra) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(logExtra, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.uicomponent.modaldialog.Action aVar = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_confirm_not_close, "string", "ttlive_confirm_not_close")));
        aVar.a((a.a) ZeusTransformUtils.preCheckCast(new a(this, map, ob), a.a.class, "com.byted.broadcast.lite"));
        com.bytedance.android.uicomponent.modaldialog.Action aVar2 = new com.bytedance.android.uicomponent.modaldialog.Action();
        aVar2.a(context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_confirm_close, "string", "ttlive_confirm_close")));
        aVar2.a((a.a) ZeusTransformUtils.preCheckCast(new b(this, map, ob), a.a.class, "com.byted.broadcast.lite"));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(aVar);
        arrayList.add(aVar2);
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InternalFollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/customize/InternalFollowTool$getActionList$1", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements a.a {
        final /* synthetic */ InternalFollowTool a;
        final /* synthetic */ Map b;
        final /* synthetic */ PublishSubject c;

        a(InternalFollowTool internalFollowTool, Map map, PublishSubject publishSubject) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = internalFollowTool;
            this.b = map2;
            this.c = publishSubject;
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            l.d(bVar, "dialog");
            bVar.dismiss();
            HashMap hashMap = new HashMap(this.b);
            hashMap.put("click_button", "cancel");
            InternalFollowTool.access$sendLog(this.a, "livesdk_relationships_authorization_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            this.c.onNext(false);
        }
    }

    /* compiled from: InternalFollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/customize/InternalFollowTool$getActionList$2", "Lcom/bytedance/android/uicomponent/modaldialog/Action$ActionListener;", "onAction", "", "dialog", "Lcom/bytedance/android/uicomponent/modaldialog/CommonAlertDialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements a.a {
        final /* synthetic */ InternalFollowTool a;
        final /* synthetic */ Map b;
        final /* synthetic */ PublishSubject c;

        b(InternalFollowTool internalFollowTool, Map map, PublishSubject publishSubject) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.a = internalFollowTool;
            this.b = map2;
            this.c = publishSubject;
        }

        public void onAction(com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog bVar) {
            l.d(bVar, "dialog");
            bVar.dismiss();
            HashMap hashMap = new HashMap(this.b);
            hashMap.put("click_button", "confirm");
            InternalFollowTool.access$sendLog(this.a, "livesdk_relationships_authorization_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            this.c.onNext(true);
        }
    }

    private final void sendLog(String key, Map<String, String> params) {
        h.a().a(key, (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class, LoginParams.class});
    }
}
