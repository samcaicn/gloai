package com.ss.android.videoshop.api.stub;

import android.graphics.Rect;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.utils.VideoCommonUtils;

/* compiled from: DefaultAttachListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements com.ss.android.videoshop.api.a {
    @Override // com.ss.android.videoshop.api.a
    public void a(com.ss.android.videoshop.mediaview.d dVar) {
    }

    @Override // com.ss.android.videoshop.api.a
    public void b(com.ss.android.videoshop.mediaview.d dVar) {
        if (dVar.l()) {
            return;
        }
        VideoCommonUtils.setBusinessInfo(dVar.getPlayEntity(), "release_reason", "scroll_out");
        dVar.k();
        VideoLogger.v("DefaultAttachListener", "detachCurrent release simpleMediaView:" + hashCode());
    }

    @Override // com.ss.android.videoshop.api.a
    public void a(com.ss.android.videoshop.mediaview.d dVar, boolean z) {
        VideoLogger.v("DefaultAttachListener", "onScrollVisibilityChange visible:" + z + " simpleMediaView:" + hashCode());
        if (z || dVar.l()) {
            return;
        }
        Rect rect = new Rect();
        dVar.getGlobalVisibleRect(rect);
        VideoLogger.d("DefaultAttachListener", "onScrollVisibilityChange release simpleMediaView show:" + dVar.isShown() + " globalrect:" + rect.toShortString());
        VideoCommonUtils.setBusinessInfo(dVar.getPlayEntity(), "release_reason", "scroll_out");
        dVar.k();
    }
}
