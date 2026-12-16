package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* compiled from: LiveEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class y {
    private int a;
    private Room b;
    private com.bytedance.android.livesdk.message.model.i c;
    private Bundle d;
    private HashMap<String, String> e;

    public y(int i) {
        this.a = i;
    }

    public y(int i, Room room) {
        this.a = i;
        this.b = room;
    }

    public void a(Room room) {
        this.b = room;
    }

    public Room a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public void a(com.bytedance.android.livesdk.message.model.i iVar) {
        this.c = iVar;
    }

    public Bundle c() {
        return this.d;
    }

    public void a(Bundle bundle) {
        this.d = bundle;
    }

    public void a(HashMap<String, String> hashMap) {
        this.e = hashMap;
    }
}
