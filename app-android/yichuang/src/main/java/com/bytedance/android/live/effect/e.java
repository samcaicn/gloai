package com.bytedance.android.live.effect;

import com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyHelper;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyDialogFragment;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.template.BeautyFilterDialogTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: LiveEffectService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e implements com.bytedance.android.live.effect.api.h {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<BeautyFilterDialogTemplate, LiveBeautyFilterDialogFragment> f3966a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private LiveSmallItemBeautyDialogFragment f3967b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.android.live.effect.sticker.a.b f3968c;
    private LiveSmallItemBeautyHelper d;
    private g e;
    private ILiveMakeupsBeautyHelper f;
    private LiveSoundEffectHelper g;

    @Override // com.bytedance.android.live.effect.api.h
    public com.bytedance.android.live.effect.sticker.a.b a() {
        if (this.f3968c == null) {
            this.f3968c = new com.bytedance.android.live.effect.sticker.a.b();
        }
        return this.f3968c;
    }

    @Override // com.bytedance.android.live.effect.api.h
    public LiveSmallItemBeautyHelper b() {
        if (this.d == null) {
            this.d = new LiveSmallItemBeautyHelper();
        }
        return this.d;
    }

    @Override // com.bytedance.android.live.effect.api.h
    public ILiveMakeupsBeautyHelper c() {
        if (this.f == null) {
            this.f = new LiveMakeupsBeautyHelper();
        }
        return this.f;
    }

    @Override // com.bytedance.android.live.effect.api.h
    public g d() {
        if (this.e == null) {
            this.e = new g();
        }
        return this.e;
    }

    @Override // com.bytedance.android.live.effect.api.h
    public LiveSoundEffectHelper e() {
        if (this.g == null) {
            this.g = new LiveSoundEffectHelper();
        }
        return this.g;
    }

    @Override // com.bytedance.android.live.effect.api.h
    public void f() {
        LiveSmallItemBeautyDialogFragment liveSmallItemBeautyDialogFragment = this.f3967b;
        if (liveSmallItemBeautyDialogFragment != null) {
            if (liveSmallItemBeautyDialogFragment.isShowing()) {
                try {
                    this.f3967b.dismissAllowingStateLoss();
                } catch (Exception e) {
                    com.bytedance.android.live.core.b.a.b("LiveEffectService", e);
                }
            }
            this.f3967b = null;
        }
        Iterator<LiveBeautyFilterDialogFragment> it = this.f3966a.values().iterator();
        while (it.hasNext()) {
            LiveBeautyFilterDialogFragment liveBeautyFilterDialogFragment = (LiveBeautyFilterDialogFragment) ZeusTransformUtils.preCheckCast(it.next(), LiveBeautyFilterDialogFragment.class, "com.byted.broadcast.lite");
            if (liveBeautyFilterDialogFragment.isShowing()) {
                try {
                    liveBeautyFilterDialogFragment.dismissAllowingStateLoss();
                } catch (Exception e2) {
                    com.bytedance.android.live.core.b.a.b("LiveEffectService", e2);
                }
            }
        }
        this.f3966a.clear();
        com.bytedance.android.live.effect.sticker.a.b bVar = this.f3968c;
        if (bVar != null) {
            bVar.b();
        }
        LiveSmallItemBeautyHelper liveSmallItemBeautyHelper = this.d;
        if (liveSmallItemBeautyHelper != null) {
            liveSmallItemBeautyHelper.c();
            this.d = null;
        }
        ILiveMakeupsBeautyHelper iLiveMakeupsBeautyHelper = this.f;
        if (iLiveMakeupsBeautyHelper != null) {
            iLiveMakeupsBeautyHelper.b();
            this.f = null;
        }
        g gVar = this.e;
        if (gVar != null) {
            gVar.k();
            this.e = null;
        }
        LiveSoundEffectHelper liveSoundEffectHelper = this.g;
        if (liveSoundEffectHelper != null) {
            liveSoundEffectHelper.c();
            this.g = null;
        }
    }
}
