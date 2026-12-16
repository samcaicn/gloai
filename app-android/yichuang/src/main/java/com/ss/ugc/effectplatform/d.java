package com.ss.ugc.effectplatform;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.sequences.h;
import kotlin.text.n;

/* compiled from: EffectPlatformEncryptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"decryptList", "", "", "Lcom/ss/ugc/effectplatform/IEffectPlatformEncryptor;", "contents", "effect_model_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EffectPlatformEncryptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "it", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends Lambda implements Function1<String, String> {
        final /* synthetic */ IEffectPlatformEncryptor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(IEffectPlatformEncryptor iEffectPlatformEncryptor) {
            super(1);
            this.a = (IEffectPlatformEncryptor) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformEncryptor, IEffectPlatformEncryptor.class, "com.byted.broadcast.lite");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ String invoke(String str) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final String a(String it) {
            l.d(it, "it");
            String a = this.a.a(it);
            return a != null ? a : "";
        }
    }

    public static final List<String> a(IEffectPlatformEncryptor iEffectPlatformEncryptor, List<String> list) {
        IEffectPlatformEncryptor decryptList = (IEffectPlatformEncryptor) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformEncryptor, IEffectPlatformEncryptor.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(decryptList, "$this$decryptList");
        if (list2 != null) {
            return h.g(h.a(h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new a(decryptList), Function1.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite")));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EffectPlatformEncryptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function1<String, Boolean> {
        public static final b a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean invoke(String str) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String it) {
            l.d(it, "it");
            return !n.a((CharSequence) ZeusTransformUtils.preCheckCast(it, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
