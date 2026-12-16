package com.android.ttcjpaysdk.base.ktextension;

import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: SharedPrefExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/content/SharedPreferences$Editor;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class SharedPrefExtKt$putString$1 extends m implements Function1<SharedPreferences.Editor, ab> {
    final /* synthetic */ String $key;
    final /* synthetic */ String $value;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPrefExtKt$putString$1(String str, String str2) {
        super(1);
        this.$key = str;
        this.$value = str2;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((SharedPreferences.Editor) ZeusTransformUtils.preCheckCast(obj, SharedPreferences.Editor.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        l.d(editor2, "receiver$0");
        editor2.putString(this.$key, this.$value);
    }
}
