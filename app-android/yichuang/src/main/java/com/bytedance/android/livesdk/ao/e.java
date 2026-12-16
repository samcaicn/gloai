package com.bytedance.android.livesdk.ao;

import com.bytedance.android.live.base.model.ImageModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ToolbarMoreProperties.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface e {
    public static final c<Long> a = new c<>("gift_cycle_release_id", -1L);
    public static final c<Long> b = new c<>("gift_cycle_release_gift_id", -1L);
    public static final c<ImageModel> c = new c<>("gift_cycle_release_image", new ImageModel());
    public static final c<List<Long>> d = new c<>("gift_cycle_release_gift_ids", new ArrayList());
    public static final c<Long> e = new c<>("gift_cycle_release_time", -1L);
}
