package com.bytedance.android.annie.service.scheme;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.service.IAnnieService;
import kotlin.Metadata;

/* compiled from: ISchemeHandlerService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/service/scheme/ISchemeHandlerService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "handle", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.p.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ISchemeHandlerService extends IAnnieService {
    boolean a(Context context, Uri uri);
}
