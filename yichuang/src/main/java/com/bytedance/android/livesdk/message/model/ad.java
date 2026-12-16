package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DecorationModifyMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ad extends i {

    @SerializedName("extra")
    String a;

    /* compiled from: DecorationModifyMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    class a {

        @SerializedName("deco_list")
        public List<RoomDecoration> a;

        @SerializedName("reserved_deco_list")
        public List<RoomDecoration> b;

        @SerializedName("version")
        public long c;
    }

    public ad() {
        this.type = MessageType.MODIFY_DECORATION;
    }

    public String a() {
        return this.a;
    }

    public List<RoomDecoration> a(Gson gson) {
        ArrayList arrayList = new ArrayList();
        try {
            a aVar = (a) ZeusTransformUtils.preCheckCast(gson.fromJson(a(), a.class), a.class, "com.byted.broadcast.lite");
            if (!CollectionUtils.isEmpty(aVar.a)) {
                arrayList.addAll(aVar.a);
            }
            if (!CollectionUtils.isEmpty(aVar.b) && 2114 >= aVar.c) {
                arrayList.addAll(aVar.b);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
