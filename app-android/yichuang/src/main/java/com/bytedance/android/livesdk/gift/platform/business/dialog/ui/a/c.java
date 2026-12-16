package com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BannerPanel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends b<BannerInRoom> {
    private ImageModel d;

    public c(BannerInRoom bannerInRoom) {
        super(3, bannerInRoom);
        this.d = bannerInRoom.getImage();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String m() {
        return ((BannerInRoom) ZeusTransformUtils.preCheckCast(y(), BannerInRoom.class, "com.byted.broadcast.lite")).getTitle();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public String o() {
        return ((BannerInRoom) ZeusTransformUtils.preCheckCast(y(), BannerInRoom.class, "com.byted.broadcast.lite")).getText();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public ImageModel r() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b
    public long s() {
        return ((BannerInRoom) ZeusTransformUtils.preCheckCast(y(), BannerInRoom.class, "com.byted.broadcast.lite")).getId();
    }
}
