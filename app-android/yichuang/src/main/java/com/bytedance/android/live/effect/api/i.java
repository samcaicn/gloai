package com.bytedance.android.live.effect.api;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;

/* compiled from: ILiveStickerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface i {

    /* compiled from: ILiveStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(String str, Sticker sticker);

        void a(String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar);

        void b(String str, Sticker sticker);
    }

    /* compiled from: ILiveStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b extends a {
        void a(String str, int i, long j);
    }

    /* compiled from: ILiveStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a();

        void a(EffectChannelResponse effectChannelResponse);
    }

    /* compiled from: ILiveStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d extends c {
        void a(EffectChannelResponse effectChannelResponse, boolean z);
    }
}
