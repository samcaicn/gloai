package com.oplus.favorite;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFavoriteFactory {
    public OplusFavoriteEngine setEngine(OplusFavoriteEngines engine) {
        switch (engine) {
            case TEDDY:
                return new OplusEngineTeddy();
            default:
                return new OplusEngineNone();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class OplusEngineNone extends OplusFavoriteEngine {
        private OplusEngineNone() {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onInit() {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onRelease() {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onLoadRule(Context context, String data, OplusFavoriteCallback callback) {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onProcessClick(View clickView, OplusFavoriteCallback callback) {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onProcessCrawl(View rootView, OplusFavoriteCallback callback, String param) {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onProcessSave(View rootView, OplusFavoriteCallback callback) {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onLogActivityInfo(Activity activity) {
        }

        @Override // com.oplus.favorite.OplusFavoriteEngine
        protected void onLogViewInfo(View view) {
        }

        @Override // com.oplus.favorite.IOplusFavoriteEngine
        public Handler getWorkHandler() {
            return null;
        }
    }
}
