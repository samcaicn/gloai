package com.bytedance.android.livesdk.provideservices;

import com.bytedance.android.live.room.n;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StickerViewServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements n {
    public void a() {
        ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).hideStickerView();
    }

    public boolean b() {
        return ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isShowStickerView();
    }

    /* compiled from: StickerViewServiceImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements g.b<n> {
        public g.b.a<n> setup(g.b.a<n> aVar) {
            return aVar.a(new f()).a();
        }
    }
}
