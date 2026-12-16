package com.bytedance.android.livesdk.feed.drawercategory.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedPageCallback;
import com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawercategory.vm.LiveDrawerTabViewModel;
import com.bytedance.android.livesdk.feed.k.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveDrawerPageAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020 H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020 H\u0016J\u0014\u0010%\u001a\u00020&2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110'R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerPageAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "drawerAction", "Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "tabViewModel", "Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;", "callBack", "Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;", "(Landroid/support/v4/app/FragmentManager;Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;)V", "getCallBack", "()Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;", "setCallBack", "(Lcom/bytedance/android/livesdk/feed/callback/ILiveDrawerFeedPageCallback;)V", "data", "", "Lcom/bytedance/android/livesdk/feed/model/ItemTab;", "getDrawerAction", "()Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "setDrawerAction", "(Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;)V", "fragmentMap", "Ljava/util/HashMap;", "", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/HashMap;", "getTabViewModel", "()Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;", "setTabViewModel", "(Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;)V", "getCount", "", "getItem", "position", "getPageTitle", "", "setData", "", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerPageAdapter extends FragmentPagerAdapter {
    private List<f> a;
    private HashMap<Long, Fragment> b;
    private IDrawerFeedAction c;
    private LiveDrawerTabViewModel d;
    private ILiveDrawerFeedPageCallback e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDrawerPageAdapter(FragmentManager fragmentManager, IDrawerFeedAction iDrawerFeedAction, LiveDrawerTabViewModel liveDrawerTabViewModel, ILiveDrawerFeedPageCallback iLiveDrawerFeedPageCallback) {
        super(fragmentManager);
        IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
        ILiveDrawerFeedPageCallback iLiveDrawerFeedPageCallback2 = (ILiveDrawerFeedPageCallback) ZeusTransformUtils.wrapperContextForParams(iLiveDrawerFeedPageCallback, ILiveDrawerFeedPageCallback.class, "com.byted.broadcast.lite");
        l.d(fragmentManager, "fm");
        l.d(iDrawerFeedAction2, "drawerAction");
        l.d(iLiveDrawerFeedPageCallback2, "callBack");
        this.c = iDrawerFeedAction2;
        this.d = liveDrawerTabViewModel;
        this.e = iLiveDrawerFeedPageCallback2;
        this.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.b = new HashMap<>();
    }

    public final void a(List<? extends f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "data");
        this.a.clear();
        this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    public Fragment getItem(int position) {
        if (position >= 0 && position < this.a.size()) {
            long h = ((f) ZeusTransformUtils.preCheckCast(this.a.get(position), f.class, "com.byted.broadcast.lite")).h();
            if (!this.b.containsKey(Long.valueOf(h))) {
                ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(h), new LiveDrawerFeedCategoryFragment((f) ZeusTransformUtils.preCheckCast(this.a.get(position), f.class, "com.byted.broadcast.lite"), this.c, this.d, this.e));
            }
            Fragment fragment = this.b.get(Long.valueOf(h));
            if (fragment == null) {
                l.a();
            }
            return (Fragment) ZeusTransformUtils.preCheckCast(fragment, Fragment.class, "com.byted.broadcast.lite");
        }
        return (Fragment) ZeusTransformUtils.preCheckCast(new LiveDrawerFeedCategoryFragment(new f(), this.c, this.d, this.e), Fragment.class, "com.byted.broadcast.lite");
    }

    public int getCount() {
        return this.a.size();
    }

    public CharSequence getPageTitle(int position) {
        return (CharSequence) ZeusTransformUtils.preCheckCast(((f) ZeusTransformUtils.preCheckCast(this.a.get(position), f.class, "com.byted.broadcast.lite")).e(), CharSequence.class, "com.byted.broadcast.lite");
    }
}
