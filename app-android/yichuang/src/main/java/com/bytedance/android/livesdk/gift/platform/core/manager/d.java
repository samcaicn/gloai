package com.bytedance.android.livesdk.gift.platform.core.manager;

import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GiftFinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    private boolean c;
    private boolean d;
    private ConcurrentHashMap<Long, Integer> a = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Long, List<c>> b = new ConcurrentHashMap<>();
    private com.bytedance.android.live.gift.e e = new com.bytedance.android.live.gift.e() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.d.1
        public void a(List<GiftPage> list) {
            d.this.c = false;
            d.this.a();
        }

        public void a() {
            super.a();
            d.this.c = false;
        }
    };

    /* compiled from: GiftFinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(long j);

        void a(com.bytedance.android.livesdk.gift.model.c cVar);
    }

    public d(boolean z) {
        this.d = z;
    }

    public void a(c cVar) {
        b(cVar);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.c) {
            return;
        }
        Iterator<Map.Entry<Long, Integer>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (((Integer) ZeusTransformUtils.preCheckCast(entry.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() >= 3) {
                Iterator<c> it2 = a(((Long) ZeusTransformUtils.preCheckCast(entry.getKey(), Long.class, "com.byted.broadcast.lite")).longValue()).iterator();
                while (it2.hasNext()) {
                    c cVar = (c) ZeusTransformUtils.preCheckCast(it2.next(), c.class, "com.byted.broadcast.lite");
                    com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(cVar.a());
                    if (findGiftById == null) {
                        cVar.c().a(cVar.a());
                    } else {
                        cVar.c().a(findGiftById);
                    }
                }
                this.b.remove(entry.getKey());
                this.a.remove(entry.getKey());
            }
        }
        Iterator<Map.Entry<Long, List<c>>> it3 = this.b.entrySet().iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((List) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), List.class, "com.byted.broadcast.lite")).iterator();
            while (it4.hasNext()) {
                c cVar2 = (c) ZeusTransformUtils.preCheckCast(it4.next(), c.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.gift.model.c findGiftById2 = GiftManager.inst().findGiftById(cVar2.a());
                if (findGiftById2 != null) {
                    cVar2.c().a(findGiftById2);
                    it4.remove();
                }
            }
        }
        Iterator<Map.Entry<Long, Integer>> it5 = this.a.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it5.next(), Map.Entry.class, "com.byted.broadcast.lite");
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(entry2.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (intValue < 3) {
                long longValue = ((Long) ZeusTransformUtils.preCheckCast(entry2.getKey(), Long.class, "com.byted.broadcast.lite")).longValue();
                entry2.setValue(Integer.valueOf(intValue + 1));
                Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                GiftManager.inst().syncGiftList(this.e, longValue, 4, this.d, (currentRoom == null || currentRoom.getOwner() == null) ? "" : currentRoom.getOwner().getId());
                this.c = true;
                return;
            }
        }
    }

    private void b(c cVar) {
        List<c> list = (List) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(cVar.b())), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = new ArrayList<>();
            this.b.put(Long.valueOf(cVar.b()), list);
            this.a.put(Long.valueOf(cVar.b()), 0);
        }
        if (list.contains(cVar)) {
            return;
        }
        list.add(cVar);
    }

    private List<c> a(long j) {
        return (List) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(j)), List.class, "com.byted.broadcast.lite");
    }
}
