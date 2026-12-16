package com.bytedance.android.live.j.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import kotlin.Metadata;

/* compiled from: ILiveSearchService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J,\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\b\u0010\u0017\u001a\u00020\u0012H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/search/api/ILiveSearchService;", "Lcom/bytedance/android/live/base/IService;", "createSearchInputView", "Landroid/view/View;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "createSearchResultFragment", "Landroidx/fragment/app/Fragment;", "inputContainer", "bundle", "Landroid/os/Bundle;", "searchCallback", "Lcom/bytedance/android/live/search/api/ISearchResultFragmentCallBack;", "getSearchSlideType", "", "shouldJumpToSearch", "", "roomId", "", "activity", "Landroid/app/Activity;", "supportSearch", "livesearchapi_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.j.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILiveSearchService extends IService {
    Fragment a(Context context, ViewGroup viewGroup, Bundle bundle, ISearchResultFragmentCallBack iSearchResultFragmentCallBack);

    boolean a();

    boolean a(long j, Activity activity);

    int b();
}
