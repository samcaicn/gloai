package com.bytedance.android.livesdk.widget.viewpager2.widget;

import com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* compiled from: CompositeOnPageChangeCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class b extends LiveOuterViewPager2.e {
    private final List<LiveOuterViewPager2.e> a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i) {
        this.a = new ArrayList(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterViewPager2.e eVar) {
        this.a.add(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(LiveOuterViewPager2.e eVar) {
        this.a.remove(eVar);
    }

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void a(int i, float f, int i2) {
        try {
            Iterator<LiveOuterViewPager2.e> it = this.a.iterator();
            while (it.hasNext()) {
                ((LiveOuterViewPager2.e) ZeusTransformUtils.preCheckCast(it.next(), LiveOuterViewPager2.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void a(int i) {
        try {
            Iterator<LiveOuterViewPager2.e> it = this.a.iterator();
            while (it.hasNext()) {
                ((LiveOuterViewPager2.e) ZeusTransformUtils.preCheckCast(it.next(), LiveOuterViewPager2.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.viewpager2.widget.LiveOuterViewPager2.e
    public void b(int i) {
        try {
            Iterator<LiveOuterViewPager2.e> it = this.a.iterator();
            while (it.hasNext()) {
                ((LiveOuterViewPager2.e) ZeusTransformUtils.preCheckCast(it.next(), LiveOuterViewPager2.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i);
            }
        } catch (ConcurrentModificationException e) {
            a(e);
        }
    }

    private void a(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
