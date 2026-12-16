package com.android.ttcjpaysdk.base.serverevent;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: ServerEventManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/android/ttcjpaysdk/base/serverevent/ServerEventManager;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class ServerEventManager$Companion$instance$2 extends m implements Function0<ServerEventManager> {
    public static final ServerEventManager$Companion$instance$2 INSTANCE = new ServerEventManager$Companion$instance$2();

    ServerEventManager$Companion$instance$2() {
        super(0);
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final ServerEventManager m18invoke() {
        return new ServerEventManager(null);
    }
}
