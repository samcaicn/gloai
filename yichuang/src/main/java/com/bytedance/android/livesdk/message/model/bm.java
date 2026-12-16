package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo;
import com.bytedance.common.utility.Lists;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LinkMicArmiesMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bm extends i {
    public List<MvpListInfo> a;

    @SerializedName("user_armies_map")
    Map<String, a> b;

    @SerializedName("user_armies_list")
    List<a> c;

    /* compiled from: LinkMicArmiesMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("user_armies")
        List<C0172a> a;

        /* compiled from: LinkMicArmiesMessage.java */
        /* renamed from: com.bytedance.android.livesdk.message.model.bm$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static class C0172a {

            @SerializedName("open_id")
            public String a;

            @SerializedName("union_id")
            public String b;

            @SerializedName("score")
            public int c;

            @SerializedName("nickname")
            public String d;

            @SerializedName("avatar_thumb")
            public ImageModel e;
        }
    }

    public bm() {
        this.type = MessageType.LINK_MIC_ARMIES;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.a = new ArrayList();
        if (Lists.isEmpty(this.c)) {
            return;
        }
        Iterator<a> it = this.c.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            MvpListInfo mvpListInfo = new MvpListInfo();
            if (aVar != null) {
                ArrayList arrayList = new ArrayList();
                if (aVar.a != null) {
                    Iterator<a.C0172a> it2 = aVar.a.iterator();
                    while (it2.hasNext()) {
                        a.C0172a c0172a = (a.C0172a) ZeusTransformUtils.preCheckCast(it2.next(), a.C0172a.class, "com.byted.broadcast.lite");
                        MvpListInfo.MvpExtra mvpExtra = new MvpListInfo.MvpExtra();
                        mvpExtra.userId = c0172a.a;
                        mvpExtra.score = c0172a.c;
                        mvpExtra.nickname = c0172a.d;
                        mvpExtra.avatar = c0172a.e;
                        arrayList.add(mvpExtra);
                    }
                }
                mvpListInfo.rankList = arrayList;
                this.a.add(mvpListInfo);
            }
        }
    }
}
