package com.bytedance.android.livesdk.feed.preview.di;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.openui.IPreview;
import com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent;
import com.bytedance.android.livesdk.feed.preview.IPreviewComponent;
import com.bytedance.android.livesdk.feed.preview.IPreviewFactory;
import com.bytedance.android.livesdk.feed.preview.LiveFeedPreview;
import com.bytedance.android.livesdk.feed.preview.LiveFeedRoomPlayComponent;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.ui.d;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;

/* compiled from: FeedPreviewModule.java */
@Module
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    @Provides
    public IPreviewFactory a() {
        return new IPreviewFactory() { // from class: com.bytedance.android.livesdk.feed.preview.di.a.1
            @Override // com.bytedance.android.livesdk.feed.preview.IPreviewFactory
            public IPreviewComponent a(RecyclerView recyclerView, com.bytedance.android.livesdk.feed.adapter.a aVar, BannerSwipeRefreshLayout bannerSwipeRefreshLayout, View view, IRenderView iRenderView, Lifecycle lifecycle, Activity activity, String str, d dVar, IFeedLiveParams iFeedLiveParams) {
                IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
                return new LiveFeedRoomPlayComponent(new BaseFeedRoomPlayComponent.a(this, recyclerView, aVar, bannerSwipeRefreshLayout, view, iRenderView2, lifecycle, activity2, str, dVar2) { // from class: com.bytedance.android.livesdk.feed.preview.di.a.1.1
                    final /* synthetic */ RecyclerView a;
                    final /* synthetic */ com.bytedance.android.livesdk.feed.adapter.a b;
                    final /* synthetic */ BannerSwipeRefreshLayout c;
                    final /* synthetic */ View d;
                    final /* synthetic */ IRenderView e;
                    final /* synthetic */ Lifecycle f;
                    final /* synthetic */ Activity g;
                    final /* synthetic */ String h;
                    final /* synthetic */ d i;
                    final /* synthetic */ AnonymousClass1 j;

                    {
                        IRenderView iRenderView3 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView2, IRenderView.class, "com.byted.broadcast.lite");
                        Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                        this.j = this;
                        this.e = iRenderView3;
                        this.f = lifecycle;
                        this.g = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
                        this.h = str;
                        this.i = dVar3;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public RecyclerView a() {
                        return this.a;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public com.bytedance.android.livesdk.feed.adapter.a b() {
                        return this.b;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public BannerSwipeRefreshLayout c() {
                        return this.c;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public View d() {
                        return this.d;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public IRenderView e() {
                        return this.e;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public Lifecycle f() {
                        return this.f;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public Activity g() {
                        return this.g;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public String h() {
                        return this.h;
                    }

                    @Override // com.bytedance.android.livesdk.feed.preview.BaseFeedRoomPlayComponent.a
                    public d i() {
                        return this.i;
                    }
                }, (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite"));
            }

            @Override // com.bytedance.android.livesdk.feed.preview.IPreviewFactory
            public IPreview a(Context context) {
                return new LiveFeedPreview((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null, 0);
            }
        };
    }
}
