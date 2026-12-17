package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.jvm.internal.l;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J\"\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0086\u0002¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/bytedance/live/datacontext/MemberDelegate;", "V", "", "instance", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getValue", "thisRef", "Lcom/bytedance/live/datacontext/DataContext;", "property", "Lkotlin/reflect/KProperty;", "(Lcom/bytedance/live/datacontext/DataContext;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.MemberDelegate, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MemberDelegate<V> {
    private final V a;

    public MemberDelegate(V v) {
        this.a = v;
    }

    public final V a(DataContext dataContext, h<?> hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(dataContext, "thisRef");
        l.d(hVar2, "property");
        return this.a;
    }
}
