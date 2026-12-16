package com.bytedance.android.live.browser.jsbridge.xbridge;

import com.bytedance.ies.xbridge.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: XCollections.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/xbridge/KeyIteratorImpl;", "Lcom/bytedance/ies/xbridge/XKeyIterator;", "origin", "", "", "(Ljava/util/Iterator;)V", "hasNextKey", "", "nextKey", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.j.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class KeyIteratorImpl implements l {

    /* renamed from: a, reason: collision with root package name */
    private final Iterator<String> f2812a;

    public KeyIteratorImpl(Iterator<String> it) {
        Iterator<String> it2 = (Iterator) ZeusTransformUtils.wrapperContextForParams(it, Iterator.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(it2, "origin");
        this.f2812a = it2;
    }

    public boolean a() {
        return this.f2812a.hasNext();
    }

    public String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.f2812a.next(), String.class, "com.byted.broadcast.lite");
    }
}
