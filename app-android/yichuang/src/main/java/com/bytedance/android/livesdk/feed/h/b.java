package com.bytedance.android.livesdk.feed.h;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.NeedScrollList;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FixedRoomListProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends ILiveRoomListProvider implements NeedScrollList {
    private final List<Bundle> a;
    private final List<Room> b;

    public void alterSpecificItem(int i, FeedItem feedItem) {
    }

    public void loadMore(int i) {
    }

    public void updatePos(long j) {
    }

    public b(List<Room> list) {
        List<Room> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.b = new ArrayList();
        a(list2);
    }

    private void a(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a.clear();
        this.b.clear();
        if (Lists.isEmpty(list2)) {
            return;
        }
        this.b.addAll(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.a.add(ArgumentsBuilder.buildRoomArgs((Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, "com.byted.broadcast.lite")));
        }
    }

    public Bundle getRoomArgs(int i) {
        return (Bundle) ZeusTransformUtils.preCheckCast(this.a.get(i), Bundle.class, "com.byted.broadcast.lite");
    }

    public int size() {
        return this.a.size();
    }

    public void removeRoom(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            if (((Room) ZeusTransformUtils.preCheckCast(this.b.get(i), Room.class, "com.byted.broadcast.lite")).getId() == j) {
                this.a.remove(i);
                this.b.remove(i);
                dispatchChange();
                return;
            }
        }
    }

    public List<Room> getRoomList() {
        return this.b;
    }

    public void release() {
        super.release();
        this.a.clear();
        this.b.clear();
    }

    public int indexOf(Bundle bundle) {
        return this.a.indexOf(bundle);
    }
}
