package com.bytedance.android.live.liveinteract.plantform.utils;

import android.text.TextUtils;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.model.k;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.avframework.livestreamv2.c.b.e.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* compiled from: CheckLinkIdUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private final String a = ",";
    private CompositeDisposable b = new CompositeDisposable();
    private List<String> c = new CopyOnWriteArrayList();
    private long d = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LINK_CHECK_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public void a(String str) {
        Room currentRoom;
        f user;
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LINK_CHECK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom()) != null && (user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user()) != null && TextUtils.equals(currentRoom.getOwnerUserId(), user.b())) {
            this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).checkLinkers(currentRoom.getId(), b(this.c), str).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$IVoswTaZWZe43JL7bMahZPxd15w
                public final void accept(Object obj) {
                    b.this.b((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$2YJ936z-FgkKN4bmFj9SpvPjOKk
                public final void accept(Object obj) {
                    b.this.b((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) throws Exception {
        if (dVar != null) {
            if (((k) ZeusTransformUtils.preCheckCast(dVar.data, k.class, "com.byted.broadcast.lite")).b > 1) {
                this.d = ((k) ZeusTransformUtils.preCheckCast(dVar.data, k.class, "com.byted.broadcast.lite")).b;
            }
            Observable.timer(this.d, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$ZeNyYnRbJLnt1d2SmFhhaqIJeOI
                public final void accept(Object obj) {
                    b.this.b((Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        a("check_linkers_timer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        Observable.timer(this.d, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$X4L0Zwlz5DZMeXRtjjWKBcX_M9Q
            public final void accept(Object obj) {
                b.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a("check_linkers_timer");
    }

    public void a(List<c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LINK_CHECK_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite")).b());
            }
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (!a(this.c, arrayList) && currentRoom != null) {
                this.b.add(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).checkLinkers(currentRoom.getId(), b(arrayList), "rtc_callback").compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$Mf7iwJKbBOL9goiDblEXoegdtxQ
                    public final void accept(Object obj) {
                        b.a((d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$b$61k_lRbnvN7RqxhD3OaTjksxMb4
                    public final void accept(Object obj) {
                        b.a((Throwable) obj);
                    }
                }));
            }
            this.c.clear();
            this.c.addAll(arrayList);
        }
    }

    public void a() {
        if (this.b.isDisposed()) {
            return;
        }
        this.b.dispose();
    }

    private boolean a(List<String> list, List<String> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (list3.size() != list4.size()) {
            return false;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            if (!list4.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                return false;
            }
        }
        return true;
    }

    private String b(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            sb.append(",");
        }
        String sb2 = sb.toString();
        return sb2.endsWith(",") ? sb2.substring(0, sb2.length() - 1) : sb2;
    }
}
