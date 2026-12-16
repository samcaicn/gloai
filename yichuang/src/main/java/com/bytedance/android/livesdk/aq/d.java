package com.bytedance.android.livesdk.aq;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.al.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UniqueResService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements com.bytedance.android.livesdk.ae.a {
    @Override // com.bytedance.android.livesdk.ae.a
    public String b() {
        return "https://aweme.snssdk.com/aweme/v1/fansclub/club/";
    }

    @Override // com.bytedance.android.livesdk.ae.a
    public int a() {
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_fans_club_entry, "drawable", "ttlive_ic_fans_club_entry");
    }

    /* compiled from: UniqueResService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<com.bytedance.android.livesdk.ae.a> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<com.bytedance.android.livesdk.ae.a> setup(g.b.a<com.bytedance.android.livesdk.ae.a> aVar) {
            return aVar.a(new d()).a();
        }
    }
}
