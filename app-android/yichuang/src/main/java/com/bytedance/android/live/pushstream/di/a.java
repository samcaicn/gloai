package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.IStreamInHouseService;
import com.bytedance.android.live.pushstream.IStreamToBService;
import com.bytedance.android.live.pushstream.PushStreamService;
import com.bytedance.android.live.pushstream.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;

/* compiled from: Dagger_PushStreamComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements f {
    private javax.inject.a<IStreamInHouseService> a;
    private javax.inject.a<IStreamToBService> b;

    private a(C0019a c0019a) {
        a(c0019a);
    }

    public static f a() {
        return new C0019a().a();
    }

    private void a(C0019a c0019a) {
        this.a = DoubleCheck.provider(InHousePushStreamModuleFallback_ProvideInHousePushStreamServiceFactory.create(c0019a.a));
        this.b = DoubleCheck.provider(ToBPushStreamModule_ProvideToBPushStreamServiceFactory.create(c0019a.b));
    }

    @Override // com.bytedance.android.live.pushstream.di.f
    public void a(PushStreamService pushStreamService) {
        b(pushStreamService);
    }

    private PushStreamService b(PushStreamService pushStreamService) {
        j.a(pushStreamService, (IStreamInHouseService) ZeusTransformUtils.preCheckCast(this.a.get(), IStreamInHouseService.class, "com.byted.broadcast.lite"));
        j.a(pushStreamService, (IStreamToBService) ZeusTransformUtils.preCheckCast(this.b.get(), IStreamToBService.class, "com.byted.broadcast.lite"));
        return pushStreamService;
    }

    /* compiled from: Dagger_PushStreamComponent.java */
    /* renamed from: com.bytedance.android.live.pushstream.di.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0019a {
        private InHousePushStreamModuleFallback a;
        private ToBPushStreamModule b;

        private C0019a() {
        }

        public f a() {
            if (this.a == null) {
                this.a = new InHousePushStreamModuleFallback();
            }
            if (this.b == null) {
                this.b = new ToBPushStreamModule();
            }
            return new a(this);
        }
    }
}
