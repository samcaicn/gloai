package com.bytedance.android.live.effect;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.g.a;

/* compiled from: LiveTouchEventHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {
    public void a(com.bytedance.android.live.effect.g.a aVar) {
        if (aVar != null) {
            int a2 = aVar.a();
            a.C0105a b2 = aVar.b();
            switch (a2) {
                case TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_PROCESSING /* 201 */:
                    a(b2.f3986b, b2.f3987c, b2.f3985a);
                    return;
                case TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_FAILED /* 202 */:
                    b(b2.f3986b, b2.f3987c, b2.f3985a);
                    return;
                case TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_CANCELED /* 203 */:
                    a(b2.f3986b, b2.f3987c, b2.d, b2.e, b2.f);
                    return;
                case 204:
                    a(b2.f3986b, b2.f3987c);
                    return;
                case 205:
                    b(b2.g, b2.f);
                    return;
                case 206:
                    c(b2.f3986b, b2.f3987c);
                    return;
                default:
                    return;
            }
        }
    }

    public void a(float f, float f2, int i) {
        LiveEffectContext.f().b().d().a(f, f2, i);
    }

    public void b(float f, float f2, int i) {
        LiveEffectContext.f().b().d().b(f, f2, i);
    }

    public void a(float f, float f2, float f3, float f4, float f5) {
        LiveEffectContext.f().b().d().a(f, f2, f3, f4, f5);
    }

    public void a(float f, float f2) {
        LiveEffectContext.f().b().d().b(f, f2);
    }

    public void b(float f, float f2) {
        LiveEffectContext.f().b().d().c(f, f2);
    }

    public void c(float f, float f2) {
        LiveEffectContext.f().b().d().a(f, f2);
    }
}
