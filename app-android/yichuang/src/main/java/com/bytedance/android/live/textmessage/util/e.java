package com.bytedance.android.live.textmessage.util;

import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;

/* compiled from: TextMessageComparator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e<T extends b> implements Comparator<T> {
    @Override // java.util.Comparator
    public /* synthetic */ int compare(Object obj, Object obj2) {
        return a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.preCheckCast(obj2, b.class, "com.byted.broadcast.lite"));
    }

    public int a(b bVar, b bVar2) {
        if (bVar == null) {
            return -1;
        }
        return (bVar2 != null && bVar.C() < bVar2.C()) ? -1 : 1;
    }
}
