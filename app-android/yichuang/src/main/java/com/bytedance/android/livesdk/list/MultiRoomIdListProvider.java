package com.bytedance.android.livesdk.list;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.bl.e;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MultiRoomIdListProvider extends ILiveRoomListProvider implements LifecycleObserver {
    private List<Room> c;
    private Bundle e;
    private Disposable f;
    private String g;
    private Map<String, Room> h;
    private List<Long> a = new ArrayList();
    private List<Boolean> b = new ArrayList();
    private final List<Bundle> d = new ArrayList();
    private boolean i = true;
    private int j = -1;
    private List<Room> k = new ArrayList();

    public void alterSpecificItem(int i, FeedItem feedItem) {
    }

    public void loadMore(int i) {
    }

    public MultiRoomIdListProvider(Lifecycle lifecycle, long[] jArr, boolean[] zArr, final Bundle bundle) {
        this.g = "";
        this.e = bundle;
        for (long j : jArr) {
            this.a.add(Long.valueOf(j));
        }
        if (zArr != null && zArr.length == this.a.size()) {
            for (boolean z : zArr) {
                this.b.add(Boolean.valueOf(z));
            }
        }
        if (!TextUtils.isEmpty(bundle.getString("enter_method"))) {
            this.g = bundle.getString("enter_method");
        } else {
            Bundle a = h.a(bundle);
            if (a != null) {
                this.g = a.getString("enter_method", "");
            }
        }
        lifecycle.addObserver(this);
        if (jArr != null) {
            this.f = e.a().a(jArr).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.list.-$$Lambda$MultiRoomIdListProvider$Rwk9JYHvYFSNkxw1ImwCrrDvRUg
                public final void accept(Object obj) {
                    MultiRoomIdListProvider.this.a(bundle, (d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.list.-$$Lambda$MultiRoomIdListProvider$Xr29iYXynAGT7bufbXEcq1TNlUc
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b_.a.b("MultiRoomIdListProvider", (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        r4 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void a(android.os.Bundle r11, com.bytedance.android.live.network.response.d r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.list.MultiRoomIdListProvider.a(android.os.Bundle, com.bytedance.android.live.network.response.d):void");
    }

    private void a(List<Room> list, List<Boolean> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.d.clear();
        if (Lists.isEmpty(list3)) {
            return;
        }
        for (int i = 0; i < list3.size(); i++) {
            Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs((Room) ZeusTransformUtils.preCheckCast(list3.get(i), Room.class, "com.byted.broadcast.lite"));
            if (list4.size() == list3.size()) {
                buildRoomArgs.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", ((Boolean) ZeusTransformUtils.preCheckCast(list4.get(i), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }
            this.d.add(buildRoomArgs);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
            this.f = null;
        }
    }

    public void removeRoom(long j) {
        if (CollectionUtils.isEmpty(this.a) || this.a.size() == 1) {
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (((Long) ZeusTransformUtils.preCheckCast(this.a.get(i), Long.class, "com.byted.broadcast.lite")).longValue() == j) {
                this.a.remove(i);
                if (this.d.size() > i) {
                    this.d.remove(i);
                }
                List<Room> list = this.c;
                if (list != null && list.size() > i) {
                    this.c.remove(i);
                }
                dispatchChange();
                return;
            }
        }
    }

    public List<Room> getRoomList() {
        List<Room> list = this.c;
        return list != null ? list : new ArrayList();
    }

    public Bundle getRoomArgs(int i) {
        if (!CollectionUtils.isEmpty(this.d) && this.d.size() > i) {
            return (Bundle) ZeusTransformUtils.preCheckCast(this.d.get(i), Bundle.class, "com.byted.broadcast.lite");
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.e;
        if (bundle2 != null) {
            long j = bundle2.getLong("live.intent.extra.ROOM_ID");
            if (j > 0 && j == ((Long) ZeusTransformUtils.preCheckCast(this.a.get(i), Long.class, "com.byted.broadcast.lite")).longValue() && (this.i || this.j == i)) {
                bundle = new Bundle(this.e);
                this.i = false;
                this.j = i;
            }
        }
        if (i >= 0 && i < this.a.size()) {
            bundle.putLong("live.intent.extra.ROOM_ID", ((Long) ZeusTransformUtils.preCheckCast(this.a.get(i), Long.class, "com.byted.broadcast.lite")).longValue());
            bundle.putString("anchor_id", a(((Long) ZeusTransformUtils.preCheckCast(this.a.get(i), Long.class, "com.byted.broadcast.lite")).longValue()));
        }
        if (i >= 0 && i < this.b.size()) {
            bundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", ((Boolean) ZeusTransformUtils.preCheckCast(this.b.get(i), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        return bundle;
    }

    private String a(long j) {
        Room room;
        Map<String, Room> map = this.h;
        return (map == null || (room = (Room) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(j)), Room.class, "com.byted.broadcast.lite")) == null) ? "" : room.getOwnerUserId();
    }

    public int size() {
        return this.a.size();
    }

    public int indexOf(Bundle bundle) {
        List<Boolean> list = this.b;
        if (list != null && list.size() == this.a.size()) {
            long j = bundle.getLong("live.intent.extra.ROOM_ID");
            boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING");
            for (int i = 0; i < this.a.size(); i++) {
                if (j == ((Long) ZeusTransformUtils.preCheckCast(this.a.get(i), Long.class, "com.byted.broadcast.lite")).longValue() && z == ((Boolean) ZeusTransformUtils.preCheckCast(this.b.get(i), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    return i;
                }
            }
            return -1;
        }
        return this.a.indexOf(Long.valueOf(bundle.getLong("live.intent.extra.ROOM_ID")));
    }

    public long a(int i) {
        if (i < 0 || i >= this.a.size()) {
            return 0L;
        }
        return this.a.indexOf(Integer.valueOf(i));
    }

    public void addPreloadRooms(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.clear();
        this.k.addAll(list2);
    }

    public List<Room> getPreloadRooms() {
        return this.k;
    }
}
