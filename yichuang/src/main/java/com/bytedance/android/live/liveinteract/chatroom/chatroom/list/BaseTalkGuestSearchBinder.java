package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: BaseTalkSearchViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkGuestSearchBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/BaseTalkGuestSearchViewHolder;", "callback", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/SearchCallback;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BaseTalkGuestSearchBinder extends c<SearchData, BaseTalkGuestSearchViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private final SearchCallback f4710a;

    public BaseTalkGuestSearchBinder(SearchCallback searchCallback) {
        SearchCallback searchCallback2 = (SearchCallback) ZeusTransformUtils.wrapperContextForParams(searchCallback, SearchCallback.class, "com.byted.broadcast.lite");
        l.d(searchCallback2, "callback");
        this.f4710a = searchCallback2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((BaseTalkGuestSearchViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, BaseTalkGuestSearchViewHolder.class, "com.byted.broadcast.lite"), (SearchData) ZeusTransformUtils.preCheckCast(obj, SearchData.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public BaseTalkGuestSearchViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_base_talk_invite_search_top, "layout", "ttlive_dialog_interact_base_talk_invite_search_top"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "view");
        return new BaseTalkGuestSearchViewHolder(inflate, this.f4710a);
    }

    public void a(BaseTalkGuestSearchViewHolder baseTalkGuestSearchViewHolder, SearchData searchData) {
        l.d(baseTalkGuestSearchViewHolder, "holder");
        l.d(searchData, "item");
        baseTalkGuestSearchViewHolder.a();
    }
}
