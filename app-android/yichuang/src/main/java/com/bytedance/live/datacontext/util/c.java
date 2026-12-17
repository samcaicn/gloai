package com.bytedance.live.datacontext.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Optional.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\u0007\u001a7\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u000b0\nH\u0086\b\u001aG\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\r*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\u00030\nH\u0086\b\u001a1\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00100\nH\u0086\b\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\r*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\r0\nH\u0086\b\u001a0\u0010\u0013\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0015H\u0086\b¢\u0006\u0002\u0010\u0016\"'\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017"}, d2 = {"value", "T", "", "Lcom/bytedance/live/datacontext/util/Optional;", "getValue", "(Lcom/bytedance/live/datacontext/util/Optional;)Ljava/lang/Object;", "asOptional", "(Ljava/lang/Object;)Lcom/bytedance/live/datacontext/util/Optional;", "filter", "predicate", "Lkotlin/Function1;", "", "flatMap", "U", "mapper", "ifPresent", "", "consumer", "map", "orElse", "other", "Lkotlin/Function0;", "(Lcom/bytedance/live/datacontext/util/Optional;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "datacontext_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    public static final <T> Optional<T> a(T t) {
        return (Optional) (t != null ? ZeusTransformUtils.preCheckCast(new Some(t), Optional.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(None.a, Optional.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static final <T> T a(Optional<? extends T> optional) {
        l.d(optional, "$this$value");
        if (ZeusTransformUtils.instanceOf(optional, Some.class)) {
            return (T) ((Some) ZeusTransformUtils.preCheckCast(optional, Some.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        return null;
    }
}
