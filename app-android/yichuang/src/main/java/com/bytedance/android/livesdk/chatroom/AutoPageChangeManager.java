package com.bytedance.android.livesdk.chatroom;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.livesdk.chatroom.autopage.IAutoPageAdapter;
import com.bytedance.android.livesdk.chatroom.autopage.LiveEnterFailAutoPageAdapter;
import com.bytedance.android.livesdk.chatroom.autopage.LiveFinishedAutoPageAdapter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: AutoPageChangeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ\b\u0010\u0015\u001a\u00020\u0013H\u0007J\u0006\u0010\u0016\u001a\u00020\u0013J\u0018\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u000bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/AutoPageChangeManager;", "Landroidx/lifecycle/LifecycleObserver;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "mViewPager", "Lcom/bytedance/android/livesdk/widget/LiveVerticalViewPager;", "mPagerAdapter", "Landroidx/viewpager/widget/PagerAdapter;", "(Landroid/arch/lifecycle/LifecycleOwner;Lcom/bytedance/android/livesdk/widget/LiveVerticalViewPager;Landroid/support/v4/view/PagerAdapter;)V", "mAutoPageAdapters", "", "", "Lcom/bytedance/android/livesdk/chatroom/autopage/IAutoPageAdapter;", "mIsSlideUp", "", "mIsTriggerAutoChange", "mSaveReason", "isAutoPageChange", "notifyPageChange", "", "isSlideUp", "onDestroy", "reset", "triggerAutoPageChange", "", "bundle", "Landroid/os/Bundle;", "reason", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AutoPageChangeManager implements LifecycleObserver {
    public static final a a = new a(null);
    private Map<String, ? extends IAutoPageAdapter> b;
    private boolean c;
    private String d;
    private boolean e;
    private final LiveVerticalViewPager f;
    private final PagerAdapter g;

    public AutoPageChangeManager(LifecycleOwner lifecycleOwner, LiveVerticalViewPager liveVerticalViewPager, PagerAdapter pagerAdapter) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(lifecycleOwner2, "lifecycleOwner");
        this.f = liveVerticalViewPager;
        this.g = pagerAdapter;
        this.b = ak.a(new n[]{t.a("reason_enter_failed", new LiveEnterFailAutoPageAdapter()), t.a("reason_live_finish", new LiveFinishedAutoPageAdapter())});
        this.e = true;
        lifecycleOwner2.getLifecycle().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AutoPageChangeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/AutoPageChangeManager$Companion;", "", "()V", "REASON_ENTER_FAILED", "", "REASON_LIVE_FINISH", "RESULT_AUTO_PAGE_CHANGED", "", "RESULT_CANCEL", "RESULT_RETRY_UPPER_LIMIT", "RESULT_SLIDE_DOWN_FAILED", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final int a(Bundle bundle, String str) {
        l.d(str, "reason");
        IAutoPageAdapter iAutoPageAdapter = (IAutoPageAdapter) ZeusTransformUtils.preCheckCast(this.b.get(str), IAutoPageAdapter.class, "com.byted.broadcast.lite");
        if (iAutoPageAdapter != null) {
            if (this.f == null || this.g == null) {
                iAutoPageAdapter.a(bundle, 0);
            } else {
                if (!iAutoPageAdapter.a(bundle, this.e)) {
                    iAutoPageAdapter.a(bundle, 0);
                    return 0;
                }
                if (iAutoPageAdapter.b()) {
                    iAutoPageAdapter.a(bundle, 3);
                    return 3;
                }
                int currentItem = this.f.getCurrentItem();
                if (!this.f.canScrollVertically(1) || currentItem >= this.g.getCount() - 1) {
                    iAutoPageAdapter.a(bundle, 0);
                    return 0;
                }
                this.d = str;
                this.c = true;
                this.f.setCanScroll(false);
                int i = this.e ? 1 : 2;
                iAutoPageAdapter.a(bundle, i);
                if (iAutoPageAdapter.a() > 0) {
                    this.f.a(currentItem + 1, iAutoPageAdapter.a());
                } else {
                    this.f.a(currentItem + 1, false);
                }
                return i;
            }
        }
        return 0;
    }

    public final boolean a() {
        return this.c && l.a(this.d, "reason_enter_failed");
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final void b() {
        this.c = false;
        this.d = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<String, ? extends IAutoPageAdapter>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            ((IAutoPageAdapter) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IAutoPageAdapter.class, "com.byted.broadcast.lite")).c();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        b();
    }
}
