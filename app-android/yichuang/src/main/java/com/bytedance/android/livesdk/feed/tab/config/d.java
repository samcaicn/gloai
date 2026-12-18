package com.bytedance.android.livesdk.feed.tab.config;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdk.feed.k_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TabNoFollowConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements c {
    String[] b;
    String[] m;
    private String n;
    String[] a = {"直播"};
    String[] c = {"live"};
    String[] d = {"live"};
    int[] e = {1};
    int[] f = {1};
    int[] g = {1};
    int[] h = {1};
    int[] i = {1001};
    int[] j = {0};
    boolean[] k = {false};
    int[] l = {0};

    public d() {
        this.n = "webcast-open.douyin.com";
        this.b = new String[]{"https://" + this.n + "/webcast/feed/"};
        this.m = new String[]{"https://" + this.n + "/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=3&sub_channel_id=0&sub_type=live_merge&tab_id=1&type=live"};
        INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
        if (iNetworkService != null) {
            this.n = iNetworkService.getHostDomain();
        }
        this.m = new String[]{"https://" + this.n + "/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=3&sub_channel_id=0&sub_type=live_merge&tab_id=1&type=live"};
        this.b = new String[]{"https://" + this.n + "/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=2&sub_channel_id=0&sub_type=live_merge&tab_id=1&type=live"};
        this.f[0] = 3;
    }

    @Override // com.bytedance.android.livesdk.feed.tab.config.c
    public List<f> a() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = 0; i < this.a.length; i++) {
            f fVar = new f();
            fVar.a(this.h[i]);
            fVar.d(this.c[i]);
            fVar.c(this.a[i]);
            fVar.a(this.b[i]);
            fVar.b(this.e[i]);
            fVar.c(this.f[i]);
            fVar.d(this.g[i]);
            fVar.e(this.i[i]);
            fVar.a(this.j[i]);
            fVar.b(this.m[i]);
            arrayList.add(fVar);
        }
        return arrayList;
    }
}
