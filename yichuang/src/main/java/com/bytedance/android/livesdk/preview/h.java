package com.bytedance.android.livesdk.preview;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.feed.ILiveRoomList;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PreviewPagerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends b {
    private final Context a;
    private final ILiveRoomListProvider b;
    private final ILiveRoomList.Listener c;
    private final Map<String, LivePreviewCoverView> d;
    private LiveMetricsParams e;

    public h(Context context, ILiveRoomListProvider iLiveRoomListProvider, LiveMetricsParams liveMetricsParams) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveRoomList.Listener listener = new ILiveRoomList.Listener() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$jTF2eGeWqJYKvw0n_JNPzBzYeEk
            @Override // com.bytedance.android.livesdkapi.feed.ILiveRoomList.Listener
            public final void onChange() {
                h.this.notifyDataSetChanged();
            }
        };
        this.c = listener;
        this.d = new ArrayMap();
        this.e = null;
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = iLiveRoomListProvider;
        this.e = liveMetricsParams;
        iLiveRoomListProvider.addListener(listener);
    }

    public void a() {
        this.b.removeListener(this.c);
        this.d.clear();
    }

    public int getItemPosition(Object obj) {
        int indexOf;
        if (!ZeusTransformUtils.instanceOf(obj, LivePreviewCoverView.class) || (indexOf = this.b.indexOf(((LivePreviewCoverView) ZeusTransformUtils.preCheckCast(obj, LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getExtra())) < 0) {
            return -2;
        }
        return indexOf;
    }

    public int getCount() {
        return this.b.size();
    }

    @Override // com.bytedance.android.livesdk.preview.b
    public View a(int i) {
        LivePreviewCoverView livePreviewCoverView = new LivePreviewCoverView(this.a, this.e);
        livePreviewCoverView.setExtra(this.b.getRoomArgs(i));
        return livePreviewCoverView;
    }

    @Override // com.bytedance.android.livesdk.preview.b
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Object instantiateItem = super.instantiateItem(viewGroup, i);
        this.d.put(b(i), (LivePreviewCoverView) ZeusTransformUtils.preCheckCast(instantiateItem, LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return instantiateItem;
    }

    @Override // com.bytedance.android.livesdk.preview.b
    public void finishUpdate(ViewGroup viewGroup) {
        try {
            super.finishUpdate(viewGroup);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bytedance.android.livesdk.preview.b
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, LivePreviewCoverView.class)) {
            LivePreviewCoverView livePreviewCoverView = (LivePreviewCoverView) ZeusTransformUtils.preCheckCast(obj, LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            livePreviewCoverView.release();
            this.d.remove(a(livePreviewCoverView.getExtra()));
        }
        super.destroyItem(viewGroup, i, obj);
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
    }

    public LivePreviewCoverView c(int i) {
        return (LivePreviewCoverView) ZeusTransformUtils.preCheckCast(this.d.get(b(i)), LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.preview.b
    public String b(int i) {
        return a(this.b.getRoomArgs(i));
    }

    private static String a(Bundle bundle) {
        if (bundle == null) {
            return "-2";
        }
        String string = bundle.getString("live.intent.extra.item_id_for_view_pager", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        long j = bundle.getLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, -1L);
        boolean z = bundle.getBoolean(ILiveRoomPlayFragment.EXTRA_IS_PSEUDO_LIVING, false);
        String valueOf = String.valueOf(j);
        if (z) {
            valueOf = valueOf + "_pseudo";
        }
        bundle.putString("live.intent.extra.item_id_for_view_pager", valueOf);
        return valueOf;
    }

    public void a(ILivePreviewCoverView iLivePreviewCoverView) {
        ILivePreviewCoverView iLivePreviewCoverView2 = (ILivePreviewCoverView) ZeusTransformUtils.wrapperContextForParams(iLivePreviewCoverView, ILivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.d.isEmpty()) {
            return;
        }
        Iterator<String> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            LivePreviewCoverView livePreviewCoverView = (LivePreviewCoverView) ZeusTransformUtils.preCheckCast(this.d.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), LivePreviewCoverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePreviewCoverView != null && livePreviewCoverView != iLivePreviewCoverView2) {
                livePreviewCoverView.d();
            }
        }
    }
}
