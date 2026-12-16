package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LandscapeSwitchVideoQualityDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BB\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\u0010\u000eJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0010*\u0004\u0018\u00010\b0\bX\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\b0\b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeVideoQualityAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/chatroom/ui/LandscapeVideoQualityViewHolder;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "previousSelectQuality", "", "onSelectListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "curQualityName", "kotlin.jvm.PlatformType", "qualityNames", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onSelect", "selectedQuality", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeVideoQualityAdapter extends RecyclerView.Adapter<LandscapeVideoQualityViewHolder> {
    private String a;
    private final List<String> b;
    private final Context c;
    private final Room d;
    private final Function1<String, kotlin.ab> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeSwitchVideoQualityDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function1<String, kotlin.ab> {
        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "it");
            LandscapeVideoQualityAdapter.this.a(str);
        }
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((LandscapeVideoQualityViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, LandscapeVideoQualityViewHolder.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public LandscapeVideoQualityAdapter(Context context, Room room, String str, Function1<? super String, kotlin.ab> function1) {
        List l;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1<String, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(room, "room");
        kotlin.jvm.internal.l.d(function12, "onSelectListener");
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = room;
        this.e = function12;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            if (room.isMultiPullDataValid()) {
                StreamUrl streamUrl = room.getStreamUrl();
                kotlin.jvm.internal.l.b(streamUrl, "room.streamUrl");
                str = streamUrl.getMultiStreamDefaultQualityName();
            } else {
                StreamUrl streamUrl2 = room.getStreamUrl();
                kotlin.jvm.internal.l.b(streamUrl2, "room.streamUrl");
                str = streamUrl2.getDefaultQuality();
            }
        }
        this.a = str;
        if (room.isMultiPullDataValid()) {
            StreamUrl streamUrl3 = room.getStreamUrl();
            kotlin.jvm.internal.l.b(streamUrl3, "room.streamUrl");
            List qualityList = streamUrl3.getQualityList();
            kotlin.jvm.internal.l.b(qualityList, "room.streamUrl.qualityList");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(qualityList, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(it.next(), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).name);
            }
            l = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        } else {
            StreamUrl streamUrl4 = room.getStreamUrl();
            kotlin.jvm.internal.l.b(streamUrl4, "room.streamUrl");
            Set qualities = streamUrl4.getQualities();
            kotlin.jvm.internal.l.b(qualities, "room.streamUrl.qualities");
            l = kotlin.collections.s.l((Iterable) ZeusTransformUtils.preCheckCast(qualities, Iterable.class, "com.byted.broadcast.lite"));
        }
        this.b = kotlin.collections.s.i((Iterable) ZeusTransformUtils.preCheckCast(l, Iterable.class, "com.byted.broadcast.lite"));
    }

    public LandscapeVideoQualityViewHolder a(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.c), ZeusTransformUtils.mapRes(R.layout.ttlive_item_switch_video_quality_new, "layout", "ttlive_item_switch_video_quality_new"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(cont…ality_new, parent, false)");
        return new LandscapeVideoQualityViewHolder(inflate);
    }

    public int getItemCount() {
        return this.b.size();
    }

    public void a(LandscapeVideoQualityViewHolder landscapeVideoQualityViewHolder, int i) {
        kotlin.jvm.internal.l.d(landscapeVideoQualityViewHolder, "holder");
        String str = (String) ZeusTransformUtils.preCheckCast(this.b.get(i), String.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(str, "name");
        landscapeVideoQualityViewHolder.a(str, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"));
        if (kotlin.jvm.internal.l.a(str, this.a)) {
            landscapeVideoQualityViewHolder.a();
        } else {
            landscapeVideoQualityViewHolder.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        LiveCoreSDKData.Quality quality;
        Object obj;
        if (kotlin.jvm.internal.l.a(str, this.a)) {
            this.e.invoke(str);
            return;
        }
        this.a = str;
        Room room = this.d;
        if (!room.isMultiPullDataValid()) {
            room = null;
        }
        if (room != null) {
            StreamUrl streamUrl = room.getStreamUrl();
            kotlin.jvm.internal.l.b(streamUrl, "streamUrl");
            List qualityList = streamUrl.getQualityList();
            kotlin.jvm.internal.l.b(qualityList, "streamUrl.qualityList");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(qualityList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (kotlin.jvm.internal.l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).name, str)) {
                        break;
                    }
                }
            }
            quality = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
        } else {
            quality = null;
        }
        Room room2 = this.d;
        if (room2.isMultiPullDataValid()) {
            room2 = null;
        }
        String buildPullUrl = room2 != null ? room2.buildPullUrl(str) : null;
        Room room3 = this.d;
        if (room3.isMultiPullDataValid()) {
            room3 = null;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.ac(str, buildPullUrl, room3 != null ? room3.getSdkParams(str) : null, quality));
        AudienceVideoResolutionManager.a.b(str);
        notifyDataSetChanged();
        this.e.invoke(str);
    }
}
