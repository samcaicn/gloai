package com.bytedance.android.livesdk.commerce;

import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: ECCommerceRoomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public static boolean a() {
        return true;
    }

    public static boolean a(Room room) {
        if (room == null) {
            return false;
        }
        return room.hasCommerceGoods() || (room.getOwner() != null && room.getOwner().isWithCommercePermission());
    }

    public static boolean b(Room room) {
        if (room == null) {
            return false;
        }
        return room.isD3Room();
    }
}
