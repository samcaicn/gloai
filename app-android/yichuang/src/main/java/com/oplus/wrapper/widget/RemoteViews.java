package com.oplus.wrapper.widget;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.RemoteViews;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RemoteViews {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface InteractionHandler {
        boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse);
    }

    private RemoteViews() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    static class InteractionHandlerImpl implements RemoteViews.InteractionHandler {
        private final InteractionHandler mInteractionHandler;

        public InteractionHandlerImpl(InteractionHandler interactionHandler) {
            this.mInteractionHandler = interactionHandler;
        }

        public boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
            return this.mInteractionHandler.onInteraction(view, pendingIntent, remoteResponse);
        }
    }

    public static boolean startPendingIntent(View view, PendingIntent pendingIntent, Pair<Intent, ActivityOptions> options) {
        return android.widget.RemoteViews.startPendingIntent(view, pendingIntent, options);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class RemoteResponse {
        private final RemoteViews.RemoteResponse mRemoteResponse;

        public RemoteResponse(RemoteViews.RemoteResponse remoteResponse) {
            this.mRemoteResponse = remoteResponse;
        }

        public Pair<Intent, ActivityOptions> getLaunchOptions(View view) {
            return this.mRemoteResponse.getLaunchOptions(view);
        }
    }
}
