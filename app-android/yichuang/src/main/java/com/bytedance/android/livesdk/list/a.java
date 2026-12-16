package com.bytedance.android.livesdk.list;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: SingleRoomListProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends ILiveRoomListProvider {
    private Bundle a;
    private List<Room> b = new ArrayList();

    public void alterSpecificItem(int i, FeedItem feedItem) {
    }

    public int indexOf(Bundle bundle) {
        return 0;
    }

    public void loadMore(int i) {
    }

    public void removeRoom(long j) {
    }

    public int size() {
        return 1;
    }

    public a(Bundle bundle) {
        this.a = bundle == null ? new Bundle() : bundle;
    }

    public Bundle getRoomArgs(int i) {
        return this.a;
    }

    public List<Room> getRoomList() {
        return Collections.EMPTY_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addPreloadRooms(List<Room> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.clear();
        this.b.add(list2.get(0));
    }

    public List<Room> getPreloadRooms() {
        return this.b;
    }
}
