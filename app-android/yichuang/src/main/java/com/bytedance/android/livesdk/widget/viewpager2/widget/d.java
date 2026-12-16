package com.bytedance.android.livesdk.widget.viewpager2.widget;

import android.view.View;
import com.bytedance.android.livesdk.widget.recyclerview.j;
import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: PageTransformerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class d extends LiveOuterViewPager2.e {
    private final j a;
    private LiveOuterViewPager2.g b;

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void a(int i) {
    }

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void b(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(j jVar) {
        this.a = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveOuterViewPager2.g a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterViewPager2.g gVar) {
        this.b = (LiveOuterViewPager2.g) ZeusTransformUtils.wrapperContextForParams(gVar, LiveOuterViewPager2.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void a(int i, float f, int i2) {
        if (this.b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.a.v(); i3++) {
            View i4 = this.a.i(i3);
            if (i4 == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.a.v())));
            }
            this.b.a(i4, (this.a.d(i4) - i) + f2);
        }
    }
}
