package com.bytedance.ies.xbridge.model.a.defaultimpl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultXReadableMapImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/ies/xbridge/model/collections/defaultimpl/DefaultXKeyIteratorImpl;", "Lcom/bytedance/ies/xbridge/XKeyIterator;", "origin", "", "", "(Ljava/util/Iterator;)V", "hasNextKey", "", "nextKey", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.a.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultXKeyIteratorImpl implements XKeyIterator {
    private final Iterator<String> a;

    public DefaultXKeyIteratorImpl(Iterator<String> it) {
        Iterator<String> it2 = (Iterator) ZeusTransformUtils.wrapperContextForParams(it, Iterator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(it2, "origin");
        this.a = it2;
    }

    @Override // com.bytedance.ies.xbridge.XKeyIterator
    public boolean a() {
        return this.a.hasNext();
    }

    @Override // com.bytedance.ies.xbridge.XKeyIterator
    public String b() {
        return (String) ZeusTransformUtils.preCheckCast(this.a.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
