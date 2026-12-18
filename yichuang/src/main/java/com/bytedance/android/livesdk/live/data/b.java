package com.bytedance.android.livesdk.live.data;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdk.live.model.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: RoomStatsViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n {
    private final MutableLiveData<Map<String, e>> a = new MutableLiveData<>();

    public void a(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            this.a.setValue(new HashMap());
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                linkedList.add(Long.valueOf(room.getId()));
            }
        }
        ((RoomStatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomStatApi.class), RoomStatApi.class, "com.byted.broadcast.lite")).checkRoom(TextUtils.join(",", linkedList)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.live.a.-$$Lambda$b$d6m1WpVJdicvvdROhlq5-fyzSUo
            public final void accept(Object obj) {
                b.this.a((c) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.live.a.-$$Lambda$b$I_gpx5GjUwjm5i7yFdzrdXu8BtQ
            public final void accept(Object obj) {
                b.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar) throws Exception {
        if (Lists.isEmpty(cVar.b)) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator it = cVar.b.iterator();
        while (it.hasNext()) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite");
            hashMap.put(String.valueOf(eVar.a), eVar);
        }
        this.a.setValue(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        this.a.setValue(new HashMap());
    }
}
