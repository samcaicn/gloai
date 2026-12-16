package com.bytedance.android.livesdk.official.sendpacket;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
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
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OfficialSendPacketWidget extends LiveRecyclableWidget {
    private com.bytedance.ies.e.a a;
    private Room b;
    private String c;

    public void a_() {
    }

    public void a(Object[] objArr) {
        this.a = com.bytedance.ies.e.a.a(this.context, "live_official_send_packet");
    }

    public void b(Object[] objArr) {
        if (this.dataCenter == null || this.dataCenter.b("data_room", (Object) null) == null) {
            return;
        }
        if (TTLiveSDKContext.getHostService().g().d()) {
            if (TTLiveSDKContext.getHostService() != null && TTLiveSDKContext.getHostService().g() != null) {
                if (this.a.b(TTLiveSDKContext.getHostService().g().b())) {
                    return;
                }
            }
        } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cJ.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        } else {
            ((y) ZeusTransformUtils.preCheckCast(Observable.timer(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$0yztXFDt-B-uNWykZlQRJFbDPb8
                public final void accept(Object obj) {
                    OfficialSendPacketWidget.this.a((Long) obj);
                }
            });
        }
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        ((y) ZeusTransformUtils.preCheckCast(((DouyinSendPacketService) ZeusTransformUtils.preCheckCast(h.k().b().a(DouyinSendPacketService.class), DouyinSendPacketService.class, "com.byted.broadcast.lite")).queryRedPacket(this.b.getId(), "D10001").filter(new Predicate() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$_9E1fn3KSPhlp-rPeRqw9aZOHFE
            public final boolean test(Object obj) {
                boolean d;
                d = OfficialSendPacketWidget.d((d) obj);
                return d;
            }
        }).flatMap(new Function() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$V64WTOFwhihFr8o69sXN3YO6Xqw
            public final Object apply(Object obj) {
                ObservableSource c;
                c = OfficialSendPacketWidget.this.c((d) obj);
                return c;
            }
        }).filter(new Predicate() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$ic1OxjsUdbT-1o2u1mKpx-rKxBI
            public final boolean test(Object obj) {
                boolean z;
                z = ((b) obj).b;
                return z;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$7CCDbH0N-LRAKGYwy1oeIRYkaJM
            public final void accept(Object obj) {
                OfficialSendPacketWidget.this.a((b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$xsV5HlX9r5ISVPZMg5c0vupawt8
            public final void accept(Object obj) {
                OfficialSendPacketWidget.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a("https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/package/index.html?web_bg_color=%2300FFFFFF&type=1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(d dVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (dVar != null && dVar.data != 0) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "openStatus", ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).a ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        } else {
            com.bytedance.android.live.core.c.a.a(jSONObject, "data", "null");
        }
        f.a("ttlive_dtask_send_packet", 0, jSONObject);
        return (dVar == null || dVar.data == 0 || !((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).a) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ObservableSource c(d dVar) throws Exception {
        if (Logger.debug()) {
            Logger.d("DouyinOfficialSendPacke", "get red packet data status: " + ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).a + " url: " + ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).c + " delayTime: " + ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).b);
        }
        this.c = ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).c;
        return Observable.just(dVar.data).delay(((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).b, TimeUnit.SECONDS).flatMap(new Function() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$SuYABIw-zxYODO4ZTpZtlEI-itA
            public final Object apply(Object obj) {
                ObservableSource a;
                a = OfficialSendPacketWidget.this.a((a) obj);
                return a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ObservableSource a(a aVar) throws Exception {
        return b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) throws Exception {
        if (Logger.debug()) {
            Logger.d("DouyinOfficialSendPacke", "show red packet dialog");
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = "https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/package/index.html?web_bg_color=%2300FFFFFF&type=1";
        }
        a(this.c);
        if (getDataCenter() != null) {
            getDataCenter().a("data_official_task_count", Long.valueOf(bVar.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        f.a("ttlive_dtask_udpate_official_all", 1, jSONObject);
        if (Logger.debug()) {
            Logger.e("DouyinOfficialSendPacke", "query red packet error: " + th.toString());
        }
    }

    private ObservableSource<b> b() {
        return ((DouyinSendPacketService) ZeusTransformUtils.preCheckCast(h.k().b().a(DouyinSendPacketService.class), DouyinSendPacketService.class, "com.byted.broadcast.lite")).queryTaskStatus("https://webcast-i.amemv.com/webcast/dtask/udpate_official/", this.b.getId()).filter(new Predicate() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$7jySwc5iuowUxq-7Ba8MS17hQTo
            public final boolean test(Object obj) {
                boolean b;
                b = OfficialSendPacketWidget.b((d) obj);
                return b;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.official.sendpacket.-$$Lambda$OfficialSendPacketWidget$_EvzPZtvqFKHn3ZLpf-V7WhLTKQ
            public final Object apply(Object obj) {
                b a;
                a = OfficialSendPacketWidget.a((d) obj);
                return a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(d dVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (dVar != null && dVar.data != 0) {
            com.bytedance.android.live.core.c.a.a(jSONObject, "left_task_count", ((b) ZeusTransformUtils.preCheckCast(dVar.data, b.class, "com.byted.broadcast.lite")).a);
            com.bytedance.android.live.core.c.a.a(jSONObject, "show_panel", ((b) ZeusTransformUtils.preCheckCast(dVar.data, b.class, "com.byted.broadcast.lite")).b ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        } else {
            com.bytedance.android.live.core.c.a.a(jSONObject, "data", "null");
        }
        f.a("ttlive_dtask_update_packet", 0, jSONObject);
        return (dVar == null || dVar.data == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b a(d dVar) throws Exception {
        return (b) ZeusTransformUtils.preCheckCast(dVar.data, b.class, "com.byted.broadcast.lite");
    }

    private void a(String str) {
        com.bytedance.android.live.browser.webview.b.d a = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str).c(274).d(500).f(0).e(0).h(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"))).g(17).f(false).a();
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) a);
        }
        if (TTLiveSDKContext.getHostService().g().d() && TTLiveSDKContext.getHostService() != null && TTLiveSDKContext.getHostService().g() != null) {
            this.a.b(TTLiveSDKContext.getHostService().g().b(), true);
        }
        com.bytedance.android.livesdk.ao.b.cJ.setValue(true);
    }
}
