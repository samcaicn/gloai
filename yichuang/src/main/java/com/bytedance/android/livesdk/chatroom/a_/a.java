package com.bytedance.android.livesdk.chatroom.a_;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.m.c;
import com.bytedance.android.livesdk.chatroom.f;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widget.l;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.feed.ILiveRoomList;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LiveDetailPagerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends l {
    private final ILiveRoomList a;
    private final ILiveRoomList.Listener b;
    private final Map<String, ILiveRoomPlayFragment> c;
    private final LiveVerticalViewPager d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FragmentManager fragmentManager, ILiveRoomList iLiveRoomList, LiveVerticalViewPager liveVerticalViewPager) {
        super(fragmentManager);
        ILiveRoomList iLiveRoomList2 = (ILiveRoomList) ZeusTransformUtils.wrapperContextForParams(iLiveRoomList, ILiveRoomList.class, "com.byted.broadcast.lite");
        ILiveRoomList.Listener listener = new ILiveRoomList.Listener() { // from class: com.bytedance.android.livesdk.chatroom.a_.-$$Lambda$GaFazmf3zrTwIXK-SsoWYEOkMpw
            public final void onChange() {
                a.this.notifyDataSetChanged();
            }
        };
        this.b = listener;
        this.c = new ArrayMap();
        this.a = iLiveRoomList2;
        iLiveRoomList2.addListener(listener);
        this.d = liveVerticalViewPager;
    }

    public void a() {
        this.a.removeListener(this.b);
    }

    public int getItemPosition(Object obj) {
        int indexOf = this.a.indexOf(((Fragment) ZeusTransformUtils.preCheckCast(obj, Fragment.class, "com.byted.broadcast.lite")).getArguments());
        if (indexOf < 0) {
            return -2;
        }
        return indexOf;
    }

    public Fragment a(int i) {
        f fVar = new f();
        Bundle roomArgs = this.a.getRoomArgs(i);
        b(roomArgs);
        fVar.getFragment().setArguments(roomArgs);
        return fVar.getFragment();
    }

    public int getCount() {
        return this.a.size();
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        ILiveRoomPlayFragment iLiveRoomPlayFragment = (ILiveRoomPlayFragment) ZeusTransformUtils.preCheckCast(super.instantiateItem(viewGroup, i), ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
        this.c.put(c(i), iLiveRoomPlayFragment);
        return iLiveRoomPlayFragment;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, ILiveRoomPlayFragment.class)) {
            ILiveRoomPlayFragment iLiveRoomPlayFragment = (ILiveRoomPlayFragment) ZeusTransformUtils.preCheckCast(obj, ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
            iLiveRoomPlayFragment.stopRoom();
            this.c.remove(a(iLiveRoomPlayFragment.getFragment().getArguments()));
        }
        super.destroyItem(viewGroup, i, obj);
    }

    public ILiveRoomPlayFragment b(int i) {
        return (ILiveRoomPlayFragment) ZeusTransformUtils.preCheckCast(this.c.get(c(i)), ILiveRoomPlayFragment.class, "com.byted.broadcast.lite");
    }

    public String c(int i) {
        return a(this.a.getRoomArgs(i));
    }

    private static String a(Bundle bundle) {
        String string = bundle.getString("live.intent.extra.item_id_for_view_pager", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
        String valueOf = String.valueOf(j);
        if (z) {
            valueOf = valueOf + "_pseudo";
        }
        bundle.putString("live.intent.extra.item_id_for_view_pager", valueOf);
        return valueOf;
    }

    private void b(Bundle bundle) {
        if (b.a()) {
            String b = h.b(bundle);
            if (!TextUtils.isEmpty(b)) {
                bundle.remove("live.intent.extra.PULL_STREAM_DATA");
                BundleCompat.putBinder(bundle, "live.intent.extra.PULL_STREAM_DATA", new c(b));
            }
            StreamUrl c = h.c(bundle);
            if (c != null) {
                bundle.remove("live.intent.extra.PULL_ORIGIN_STREAM_URL");
                BundleCompat.putBinder(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new c(c));
            }
            SparseArray<Bundle> d = h.d(bundle);
            if (d != null) {
                bundle.remove("live.intent.extra.MORE_BUNDLE");
                BundleCompat.putBinder(bundle, "live.intent.extra.MORE_BUNDLE", new c(d));
            }
            Bundle a = h.a(bundle);
            if (a != null) {
                bundle.remove("live.intent.extra.ENTER_LIVE_EXTRA");
                BundleCompat.putBinder(bundle, "live.intent.extra.ENTER_LIVE_EXTRA", new c(a));
            }
        }
    }
}
