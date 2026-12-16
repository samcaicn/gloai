package com.android.ttcjpaysdk.base.h5.jsb;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class JSBMediaUtil$uploadMedia$1$1$file$2 extends m implements Function0<File> {
    final /* synthetic */ String $path;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSBMediaUtil$uploadMedia$1$1$file$2(String str) {
        super(0);
        this.$path = str;
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final File m15invoke() {
        String str = this.$path;
        if (str == null) {
            str = "";
        }
        return new File(str);
    }
}
