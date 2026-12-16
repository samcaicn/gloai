package com.bytedance.ies.xelement;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: XElementInitializer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xelement/XElementInitializer;", "", "()V", "value", "Lcom/bytedance/ies/xelement/XElementConfig;", MetadataParser.ParserState.START_CONFIG, "getConfig", "()Lcom/bytedance/ies/xelement/XElementConfig;", "setConfig", "(Lcom/bytedance/ies/xelement/XElementConfig;)V", "localConfig", "Companion", "x-element-video_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XElementInitializer {
    public static final a a = new a(null);
    private static final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private XElementConfig b;

    private XElementInitializer() {
    }

    public /* synthetic */ XElementInitializer(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: XElementInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/ies/xelement/XElementInitializer$Companion;", "", "()V", "instance", "Lcom/bytedance/ies/xelement/XElementInitializer;", "getInstance", "()Lcom/bytedance/ies/xelement/XElementInitializer;", "instance$delegate", "Lkotlin/Lazy;", "x-element-video_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public final XElementInitializer a() {
            kotlin.g gVar = XElementInitializer.c;
            a aVar = XElementInitializer.a;
            return (XElementInitializer) ZeusTransformUtils.preCheckCast(gVar.a(), XElementInitializer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: XElementInitializer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/xelement/XElementInitializer;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<XElementInitializer> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final XElementInitializer invoke() {
            return new XElementInitializer(null);
        }
    }

    public final XElementConfig a() {
        XElementConfig xElementConfig = this.b;
        if (xElementConfig == null) {
            l.c("localConfig");
        }
        return xElementConfig;
    }
}
