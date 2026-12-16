package com.bytedance.android.livesdk.welfare;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.e;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.net.Api;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WelfareRedPacketWidget extends LiveRecyclableWidget {
    private static int a;

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        int b;
        if (this.dataCenter == null || this.dataCenter.b("data_room", (String) null) == null) {
            return;
        }
        i a2 = h.a().a(s.class);
        if ("event_welfare".equals(a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "") && TTLiveSDKContext.getHostService().g().d() && a != (b = e.a().b())) {
            a = b;
            String a3 = TTLiveSDKContext.getHostService().g().a(TTLiveSDKContext.getHostService().g().b());
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (room == null) {
                return;
            }
            ((y) ZeusTransformUtils.preCheckCast(((WelfareRedPacketService) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(WelfareRedPacketService.class), WelfareRedPacketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).queryWelfareRedPacket("XFLS_01", a3, room.getOwner().getId(), room.getId()).filter(new Predicate() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareRedPacketWidget$s-oQWiv5P23IZXlmkIGUcU_GBSI
                public final boolean test(Object obj) {
                    boolean b2;
                    b2 = WelfareRedPacketWidget.b((d) obj);
                    return b2;
                }
            }).flatMap(new Function() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareRedPacketWidget$6onDfay0axFKXCeGeTbyC5utWaA
                public final Object apply(Object obj) {
                    ObservableSource a4;
                    a4 = WelfareRedPacketWidget.a((d) obj);
                    return a4;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareRedPacketWidget$AYm4ejj5kPbCB-ULjmkB5RDCHlI
                public final void accept(Object obj) {
                    WelfareRedPacketWidget.this.a((com.bytedance.android.livesdk.official.sendpacket.a) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$WelfareRedPacketWidget$97xPp4uKoR9p0nKZdzqX0AC980I
                public final void accept(Object obj) {
                    WelfareRedPacketWidget.this.a((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(d dVar) throws Exception {
        return (dVar == null || dVar.data == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ObservableSource a(d dVar) throws Exception {
        return Observable.just(dVar.data).delay(((com.bytedance.android.livesdk.official.sendpacket.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.official.sendpacket.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.official.sendpacket.a aVar) throws Exception {
        if (aVar.a) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cQ.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (longValue > 0 && c.a(longValue, currentTimeMillis)) {
                return;
            }
        }
        a(TextUtils.isEmpty(aVar.c) ? "" : aVar.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        a("");
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http://") || str.startsWith(Api.SCHEMA_HTTPS)) {
            com.bytedance.android.live.browser.webview.b.d a2 = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildWebDialog(str).c(206).d(500).f(0).e(0).h(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"))).g(17).f(false).a();
            if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
                com.bytedance.android.livesdk.h.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2);
            }
        } else {
            ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).actionHandler().handle(this.context, str);
        }
        com.bytedance.android.livesdk.ao.b.cQ.setValue(Long.valueOf(System.currentTimeMillis()));
    }
}
