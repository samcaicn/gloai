package com.ss.android.videoshop.api;

import android.content.Context;
import android.content.Intent;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.videoshop.context.VideoContext;

/* compiled from: LifeCycleVideoHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface g {

    /* compiled from: LifeCycleVideoHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements g {
        @Override // com.ss.android.videoshop.api.g
        public void a(NetworkUtils.NetworkType networkType, VideoContext videoContext, Context context, Intent intent) {
        }

        @Override // com.ss.android.videoshop.api.g
        public void a(VideoContext videoContext, boolean z) {
        }

        @Override // com.ss.android.videoshop.api.g
        public void a(boolean z, int i, boolean z2) {
        }

        @Override // com.ss.android.videoshop.api.g
        public boolean a(VideoContext videoContext) {
            return false;
        }

        @Override // com.ss.android.videoshop.api.g
        public void b(VideoContext videoContext) {
        }

        @Override // com.ss.android.videoshop.api.g
        public void b(VideoContext videoContext, boolean z) {
        }

        @Override // com.ss.android.videoshop.api.g
        public boolean b(boolean z, int i, boolean z2) {
            return false;
        }

        @Override // com.ss.android.videoshop.api.g
        public void c(VideoContext videoContext) {
        }

        public void c(VideoContext videoContext, boolean z) {
        }
    }

    void a(NetworkUtils.NetworkType networkType, VideoContext videoContext, Context context, Intent intent);

    void a(VideoContext videoContext, boolean z);

    void a(boolean z, int i, boolean z2);

    boolean a(VideoContext videoContext);

    void b(VideoContext videoContext);

    void b(VideoContext videoContext, boolean z);

    boolean b(boolean z, int i, boolean z2);

    void c(VideoContext videoContext);
}
